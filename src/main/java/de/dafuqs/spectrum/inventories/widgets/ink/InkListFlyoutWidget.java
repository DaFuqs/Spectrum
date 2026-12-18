package de.dafuqs.spectrum.inventories.widgets.ink;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.api.ink.capability.*;
import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.api.ink.storage.*;
import de.dafuqs.spectrum.helpers.*;
import net.minecraft.client.gui.*;
import net.minecraft.network.chat.*;
import net.minecraft.resources.*;
import org.joml.*;
import org.jspecify.annotations.*;

import java.lang.Math;
import java.util.*;
import java.util.function.*;

public class InkListFlyoutWidget extends InkListWidget {
	
	protected static final ResourceLocation BACKGROUND_SPRITE = SpectrumCommon.locate("widget/ink_list");
	protected static final ResourceLocation INK_SLOT_SPRITE = SpectrumCommon.locate("slot/ink");
	protected static final ResourceLocation INK_SPRITE = SpectrumCommon.locate("widget/ink_text");
	protected static final ResourceLocation SPLASH_SPRITE = SpectrumCommon.locate("splash");
	protected static final int TITLE_HEIGHT = 18;
	protected static final int PADDING = 7;
	
	protected final boolean tomfoolery;
	protected final Font font;
	protected @Nullable Vector2i inkSlotPos;
	
	public InkListFlyoutWidget(int x, int y, Font font, Supplier<InkCapability> inkCapability) {
		super(x, y, inkCapability, 4, 1);
		this.font = font;
		this.tomfoolery = inkCapability.get().getStorage().getCurrentTotal() == 621;
	}
	
	public void setInkSlotPos(Vector2i inkSlotPos) {
		this.inkSlotPos = inkSlotPos.add(-1, -1);
	}
	
	public void renderWidgetBeforeBackground(GuiGraphics guiGraphics) {
		int backgroundStartX = this.getX() - PADDING;
		int backgroundStartY = this.getY() - PADDING - TITLE_HEIGHT;
		guiGraphics.blitSprite(SPLASH_SPRITE, 100, 100, 0, 0, backgroundStartX - 20, backgroundStartY - 40, 100, 100);
	}
	
	@Override
	protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
		// We first collect the colors we need to draw
		// this widget does skip ink colors that the player has no access to yet
		InkStorage inkStorage = inkCapability.get().getStorage();
		List<InkColor> inkColorAmountsOverZero = new ArrayList<>();
		for (InkColor color : colors) {
			long amount = inkStorage.getEnergy(color);
			if(amount > 0) {
				inkColorAmountsOverZero.add(color);
			}
		}
		
		int prevWidth = getWidth();
		int newWidth = Math.max(45, inkColorAmountsOverZero.size() * (widthPerColor + spaceBetweenColors) + 2);
		setWidth(newWidth);
		setX(getX() + prevWidth - newWidth);
		
		int backgroundStartX = this.getX() - PADDING;
		int backgroundStartY = this.getY() - PADDING - TITLE_HEIGHT;
		int backgroundWidth = this.getWidth() + PADDING;
		
		// background and title
		// we exceed the widgets size here so the mouseover still only shows up when hovering the gauges
		guiGraphics.blitSprite(BACKGROUND_SPRITE, backgroundStartX, backgroundStartY, backgroundWidth, this.getHeight() + TITLE_HEIGHT + PADDING + PADDING);
		
		if(tomfoolery) {
			guiGraphics.blitSprite(INK_SPRITE, this.getX() - PADDING + 4, this.getY() - PADDING - 12, 40, 14);
		} else {
			guiGraphics.drawString(this.font, Component.translatable("ink.spectrum"), backgroundStartX + 7, this.getY() - PADDING - 7, RenderHelper.SPECTRUM_CONTAINER_TEXT_COLOR, false);
		}
		
		if(inkSlotPos != null) {
			guiGraphics.blitSprite(INK_SLOT_SPRITE, inkSlotPos.x, inkSlotPos.y, 18, 18);
		}
		
		// foreground bars
		int x = getX();
		int y = getY();
		
		int inkListWidth = inkColorAmountsOverZero.size() * (6 + (condensed ? 1 : 0));
		int xOffset = Math.max(0, (this.getWidth() - inkListWidth) / 2);
		x += xOffset;
		
		drawLines(guiGraphics, inkStorage, inkColorAmountsOverZero, x, y);
	}
	
}
