package de.dafuqs.spectrum.api.ink;

import de.dafuqs.spectrum.api.ink.capability.*;
import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.api.ink.storage.*;
import de.dafuqs.spectrum.registries.*;
import it.unimi.dsi.fastutil.objects.*;

import javax.annotation.*;
import java.util.*;

public class InkTransferHelper {
	
	/**
	 * Transfers Ink from storages with lots of Ink to storages with less.
	 * When called repeatedly (like every tick) the values of all storages will equalize, limited by their max storage.
	 * Don't forget to mark your stuff dirty, like with InkStorageBlockEntity.setInkDirty()!
	 * @param capabilities The InkCapabilities to run an equalization tick on
	 */
	public static final double DEFAULT_PRESSURE_FACTOR = 0.02;
	
	public static void equalizeInk(List<InkCapability> capabilities) {
		equalizeInk(capabilities, DEFAULT_PRESSURE_FACTOR);
	}
	
	/**
	 * @param pressureFactor share of the difference to the average that is moved per color and storage in one call.
	 *                       Scale it up when calling less often than every tick.
	 */
	public static void equalizeInk(List<InkCapability> capabilities, double pressureFactor) {
		equalize(capabilities, null, pressureFactor);
	}
	
	public static void equalizeInk(InkCapability capability1, InkCapability capability2, @Nullable InkColor color) {
		equalize(List.of(capability1, capability2), color, DEFAULT_PRESSURE_FACTOR);
	}
	
	public static void equalizeInk(InkCapability capability1, InkCapability capability2) {
		equalize(List.of(capability1, capability2), null, DEFAULT_PRESSURE_FACTOR);
	}
	
	private static void equalize(List<InkCapability> capabilities, @Nullable InkColor onlyColor, double pressureFactor) {
		int capacity = capabilities.size();
		if (capacity == 0) {
			return;
		}
		
		InkStorage[] storages = new InkStorage[capacity];
		InkCapability[] caps = new InkCapability[capacity];
		Set<InkStorage> seen = new ReferenceOpenHashSet<>(capacity);
		int count = 0;
		for (InkCapability cap : capabilities) {
			InkStorage storage = cap.getStorage();
			if (seen.add(storage)) {
				storages[count] = storage;
				caps[count] = cap;
				count++;
			}
		}
		
		int[] members = new int[count];
		long[] energy = new long[count];
		boolean[] dirty = new boolean[count];
		
		if (onlyColor != null) {
			equalizeColor(storages, caps, count, onlyColor, pressureFactor, members, energy, dirty);
		} else {
			for (InkColor color : SpectrumRegistries.INK_COLOR) {
				equalizeColor(storages, caps, count, color, pressureFactor, members, energy, dirty);
			}
		}
		
		for (int i = 0; i < count; i++) {
			if (dirty[i]) {
				caps[i].markDirty();
			}
		}
	}
	
	private static void equalizeColor(InkStorage[] storages, InkCapability[] caps, int count, InkColor color, double pressureFactor, int[] members, long[] energy, boolean[] dirty) {
		int size = 0;
		long total = 0;
		for (int i = 0; i < count; i++) {
			if (storages[i].accepts(color)) {
				long e = storages[i].getEnergy(color);
				members[size] = i;
				energy[size] = e;
				total += e;
				size++;
			}
		}
		
		// nothing to move when no member holds this color
		if (size < 2 || total <= 0) {
			return;
		}
		
		double avg = (double) total / size;
		
		for (int s = 0; s < size; s++) {
			int sourceIndex = members[s];
			InkCapability sourceCapability = caps[sourceIndex];
			InkStorage sourceStorage = storages[sourceIndex];
			double diff = avg - energy[s];
			
			if (diff > 0) { // Needs ink
				if (!sourceCapability.canFill()) continue;
				
				long remainingNeed = (long) Math.ceil(diff * pressureFactor);
				
				for (int o = 0; o < size; o++) {
					if (o == s) continue;
					int otherIndex = members[o];
					InkCapability otherCapability = caps[otherIndex];
					if (!otherCapability.canDrain(false)) continue;
					
					InkStorage otherStorage = storages[otherIndex];
					long available = energy[o];
					if (available <= 0) continue;
					
					long room = sourceStorage.getRoom(color);
					if (room <= 0) break;
					
					long toTransfer = Math.min(Math.min(available, remainingNeed), room);
					if (toTransfer > 0) {
						long drained = otherStorage.drainEnergy(color, toTransfer);
						sourceStorage.addEnergy(color, drained);
						energy[o] = otherStorage.getEnergy(color);
						energy[s] = sourceStorage.getEnergy(color);
						dirty[otherIndex] = true;
						dirty[sourceIndex] = true;
						
						remainingNeed -= drained;
						if (remainingNeed <= 0) break;
					}
				}
				
			} else if (diff < 0) { // Has excess
				if (!sourceCapability.canDrain(false)) continue;
				
				long remainingExcess = (long) Math.ceil(-diff * pressureFactor);
				
				for (int d = 0; d < size; d++) {
					if (d == s) continue;
					int destinationIndex = members[d];
					InkCapability destinationCapability = caps[destinationIndex];
					if (!destinationCapability.canFill()) continue;
					
					InkStorage destinationStorage = storages[destinationIndex];
					long room = destinationStorage.getRoom(color);
					if (room <= 0) continue;
					
					long toTransfer = Math.min(room, remainingExcess);
					if (toTransfer > 0) {
						long drained = sourceStorage.drainEnergy(color, toTransfer);
						destinationStorage.addEnergy(color, drained);
						energy[s] = sourceStorage.getEnergy(color);
						energy[d] = destinationStorage.getEnergy(color);
						dirty[destinationIndex] = true;
						dirty[sourceIndex] = true;
						
						remainingExcess -= drained;
						if (remainingExcess <= 0) break;
					}
				}
			}
		}
	}
	
}
