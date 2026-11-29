package de.dafuqs.spectrum.inventories.widgets.ink;

import de.dafuqs.revelationary.api.advancements.*;
import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.api.ink.capability.*;
import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.api.ink.storage.*;
import de.dafuqs.spectrum.helpers.*;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.narration.*;
import net.minecraft.network.chat.*;
import net.minecraft.resources.*;
import org.joml.*;
import org.jspecify.annotations.*;

import java.lang.Math;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class InkListWidget extends AbstractWidget {
	
	protected static final int CHART_HEIGHT = 40;
	private static final float BACKGROUND_TINT_STRENGTH = 0.5F;
	protected static final ResourceLocation BACKGROUND_SPRITE = SpectrumCommon.locate("widget/stacked_ink_bar");
	
	protected final int widthPerColor;
	protected final int spaceBetweenColors;
	protected final Collection<InkColor> colors;
	protected final Supplier<InkCapability> inkCapability;
	
	protected boolean condensed = false;
	
	public InkListWidget(int x, int y, Supplier<InkCapability> inkCapability) {
		this(x, y, inkCapability, 4, 2);
	}
	
	public InkListWidget(int x, int y, Supplier<InkCapability> inkCapability, Collection<InkColor> colors) {
		this(x, y, inkCapability, 4, 2, colors);
	}
	
	public InkListWidget(int x, int y, Supplier<InkCapability> inkCapability, int widthPerColor, int spaceBetweenColors) {
		this(x, y, inkCapability, widthPerColor, spaceBetweenColors, inkCapability.get().getStorage().acceptedColors());
	}
	
	public InkListWidget(int x, int y, Supplier<InkCapability> inkCapability, int widthPerColor, int spaceBetweenColors, Collection<InkColor> colors) {
		super(x, y, colors.size() * (widthPerColor + spaceBetweenColors) - spaceBetweenColors, CHART_HEIGHT, Component.empty());
		this.widthPerColor = widthPerColor;
		this.spaceBetweenColors = spaceBetweenColors;
		this.inkCapability = inkCapability;
		this.colors = colors;
	}
	
	public void setCondensed() {
		this.condensed = true;
	}
	
	@Override
	protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {

	}
	
	@Override
	protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
		InkStorage inkStorage = inkCapability.get().getStorage();
		drawLines(guiGraphics, inkStorage, colors, getX(), getY());
	}
	
	protected void drawLines(GuiGraphics guiGraphics, InkStorage inkStorage, Collection<InkColor> colors, int x, int y) {
		long maxPerColor = inkStorage.getMaxPerColor();
		int currentX = x;
		
		List<InkColor> usableColors = new ArrayList<>();
		List<InkColor> available = colors.stream().toList();
		for (InkColor color : InkColors.ordered()) {
			if (available.contains(color)) {
				usableColors.add(color);
			}
		}
		
		for (InkColor color : usableColors) {
			Vector3f colorVecTint = color.getColorVec(BACKGROUND_TINT_STRENGTH);
			guiGraphics.blitSprite(BACKGROUND_SPRITE, currentX - 1, y - 1, 6, 42);
			guiGraphics.setColor(colorVecTint.x, colorVecTint.y, colorVecTint.z, 1.0F);
			guiGraphics.blitSprite(BACKGROUND_SPRITE, 6, 42, 1, 1, currentX, y, 4, 40);
			guiGraphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);
			
			long amount = inkStorage.getEnergy(color);
			if (amount > 0) {
				int h = Math.max(1, (int) Math.floor(((float) amount / ((float) maxPerColor / CHART_HEIGHT))));
				RenderHelper.fillQuad(guiGraphics.pose(), currentX, y + CHART_HEIGHT - h, h, widthPerColor, color.getColorVec());
			}
			
			currentX = currentX + widthPerColor + spaceBetweenColors + (condensed ? 0 : 1);
		}
	}
	
	@Nullable
	public Tooltip getTooltip() {
		return inkCapability.get().getStorage().getWidgetTooltip();
	}
	
}
