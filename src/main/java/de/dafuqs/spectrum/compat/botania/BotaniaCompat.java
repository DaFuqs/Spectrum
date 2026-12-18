package de.dafuqs.spectrum.compat.botania;

import de.dafuqs.fractal.api.*;
import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.api.interaction.*;
import de.dafuqs.spectrum.api.item_group.*;
import de.dafuqs.spectrum.compat.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.client.color.item.*;
import net.minecraft.resources.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;
import net.neoforged.bus.api.*;
import net.neoforged.fml.event.lifecycle.*;
import net.neoforged.neoforge.common.*;
import net.neoforged.neoforge.event.server.*;
import net.neoforged.neoforge.registries.*;
import org.violetmoon.botania.common.item.*;

import static de.dafuqs.spectrum.registries.SpectrumItems.*;

@SuppressWarnings("unused")
public class BotaniaCompat extends SpectrumIntegrationPacks.ModIntegrationPack {
	
	public static DeferredItem<Item> LEAST_BLACK_LOTUS = SpectrumItems.register("least_black_lotus", () -> new LeastBlackLotusItem(IS.of()));
	public static DeferredItem<Item> BLACKEST_LOTUS = SpectrumItems.register("blackest_lotus", () -> new BlackestLotusItem(IS.of()));
	
	@Override
	public void register(IEventBus modBus) {
		NeoForge.EVENT_BUS.addListener(BotaniaCompat::addItemsToSubTabs);
		// registering it late, since Botania might not have been initialized yet
		NeoForge.EVENT_BUS.addListener(BotaniaCompat::serverStarted);
	}
	
	@SubscribeEvent
	public static void serverStarted(ServerStartedEvent event) {
		ItemProviderRegistry.register(BotaniaItems.BLACK_HOLE_TALISMAN, new ItemProvider() {
			@Override
			public int getItemCount(Player player, ItemStack stack, Item requestedItem) {
				if (requestedItem instanceof BlockItem blockItem) {
					Block storedBlock = BlackHoleTalismanItem.getBlock(stack);
					if (blockItem.getBlock() == storedBlock) {
						return BlackHoleTalismanItem.getBlockCount(stack);
					}
				}
				return 0;
			}
			
			@Override
			public int provideItems(Player player, ItemStack stack, Item requestedItem, int amount) {
				if (requestedItem instanceof BlockItem blockItem) {
					Block storedBlock = BlackHoleTalismanItem.getBlock(stack);
					if (blockItem.getBlock() == storedBlock) {
						int storedAmount = BlackHoleTalismanItem.getBlockCount(stack);
						int amountToRemove = Math.min(storedAmount, amount);
						BlackHoleTalismanItem.setCount(stack, storedAmount - amountToRemove);
						return amountToRemove;
					}
				}
				return 0;
			}
		});
	}
	
	@SubscribeEvent
	public static void addItemsToSubTabs(CreativeSubTabEvent event) {
		ResourceLocation subGroupId = event.subGroup().getIdentifier();
		
		if (subGroupId.equals(ItemGroupIDs.SUBTAB_EQUIPMENT)) {
			event.getItemDisplayBuilder().accept(LEAST_BLACK_LOTUS);
			event.getItemDisplayBuilder().accept(BLACKEST_LOTUS);
		}
	}
	
	@Override
	public void registerClient(FMLClientSetupEvent event) {
	
	}
}