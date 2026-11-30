package de.dafuqs.spectrum.inventories;

import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.inventories.widgets.*;
import de.dafuqs.spectrum.inventories.widgets.ink.*;
import net.minecraft.client.gui.*;
import net.minecraft.network.chat.*;
import net.minecraft.resources.*;
import net.minecraft.world.entity.player.*;
import org.joml.*;

public class TintingStationScreen extends BaseInkScreen<TintingStationScreenHandler> {
	
	protected static final ResourceLocation BACKGROUND = SpectrumCommon.locate("textures/gui/container/tinting_station.png");
	
	protected InkListFlyoutWidget inkListWidget;
	
	public TintingStationScreen(TintingStationScreenHandler handler, Inventory playerInventory, Component title) {
		super(handler, playerInventory, title, BACKGROUND);
	}
	
	@Override
	protected void init() {
		super.init();
		
		this.colorSelectionWidget = new ColorSelectionWidget(getGuiLeft() + 81, getGuiTop() + 55, getGuiLeft() + 107, getGuiTop() + 25, this.menu.getBlockEntity());
		this.colorSelectionWidget.setChangedListener(this);
		addRenderableWidget(this.colorSelectionWidget);
		
		this.inkListWidget = new InkListFlyoutWidget(getGuiLeft() + 138, getGuiTop() + 40, font, () -> menu.getBlockEntity().getInkCapability());
		inkListWidget.setInkSlotPos(new Vector2i(getGuiLeft() + TintingStationScreenHandler.INK_SLOT_X, getGuiTop() + TintingStationScreenHandler.INK_SLOT_Y));
		inkListWidget.setPosition(getGuiLeft() - this.inkListWidget.getWidth(), getGuiTop() + 40);
		inkListWidget.setCondensed();
		addRenderableWidget(inkListWidget);
	}
	
	@Override
	protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
		inkListWidget.renderWidgetBeforeBackground(guiGraphics);
		guiGraphics.blit(background, getGuiLeft(), getGuiTop(), 0, 0, imageWidth, imageHeight);
	}
	
	@Override
	protected void renderTooltip(GuiGraphics guiGraphics, int x, int y) {
		super.renderTooltip(guiGraphics, x, y);
		
		if (this.inkListWidget.isHoveredOrFocused()) {
			guiGraphics.renderTooltip(this.font, this.inkListWidget.getTooltip().toCharSequence(this.minecraft), x, y);
		}
	}
	
}