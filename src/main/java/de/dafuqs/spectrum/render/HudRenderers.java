package de.dafuqs.spectrum.render;

import com.mojang.blaze3d.platform.*;
import com.mojang.blaze3d.systems.*;
import com.mojang.blaze3d.vertex.*;
import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.api.block.*;
import de.dafuqs.spectrum.api.ink.capability.*;
import de.dafuqs.spectrum.attachment_types.*;
import de.dafuqs.spectrum.inventories.widgets.ink.*;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.network.chat.*;
import net.minecraft.resources.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.gui.*;
import org.jspecify.annotations.*;

import java.util.*;


public class HudRenderers {
	
	private static final Component MISSING_INK_TEXT = Component.translatable("item.spectrum.constructors_staff.tooltip.missing_ink");
	private static final Component NONE_TEXT = Component.translatable("item.spectrum.constructors_staff.tooltip.none_in_inventory");
	
	// AZURE DIKE
	public static final ResourceLocation AZURE_DIKE_OVERLAY_ID = SpectrumCommon.locate("azure_dike");
	
	// BUILDING STAFFS
	public static final ResourceLocation STAFF_OVERLAY_ID = SpectrumCommon.locate("staff_overlay");
	private static @Nullable ItemStack itemStackToRender;
	private static int amount;
	private static boolean missingInk;
	
	// PAINTBRUSH INFO
	public static final ResourceLocation PAINTBRUSH_INFO_OVERLAY_ID = SpectrumCommon.locate("paintbrush_info");
	public static @Nullable InkCapability hoveredCapability = null;
	public static @Nullable PaintbrushHoverInfo paintbrushHoverInfo = null;
	
	public static void register(RegisterGuiLayersEvent event) {
		event.registerAbove(VanillaGuiLayers.PLAYER_HEALTH, AZURE_DIKE_OVERLAY_ID, new AzureDikeLayer());
		event.registerAbove(VanillaGuiLayers.CROSSHAIR, PAINTBRUSH_INFO_OVERLAY_ID, new PaintbrushInfoLayer());
		event.registerAbove(VanillaGuiLayers.CROSSHAIR, STAFF_OVERLAY_ID, new StaffInfoLayer());
	}
	
	private static class PaintbrushInfoLayer implements LayeredDraw.Layer {
		
		protected static final ResourceLocation SPLASH_SPRITE = SpectrumCommon.locate("splash");
	
		@Override
		public void render(GuiGraphics drawContext, DeltaTracker deltaTracker) {
			if(hoveredCapability != null) {
				float partialTick = deltaTracker.getGameTimeDeltaPartialTick(true);
				Minecraft client = Minecraft.getInstance();
				GuiGraphics guiGraphics = new GuiGraphics(client, drawContext.bufferSource());
				PoseStack poseStack = guiGraphics.pose();
				
				poseStack.pushPose();
				int x = drawContext.guiWidth() / 2;
				int y = drawContext.guiHeight() / 2;
				poseStack.translate(x, y, 0);
				guiGraphics.blitSprite(SPLASH_SPRITE, 8, -50, 100, 100);
				InkPieWidget inkPieWidget = new InkPieWidget(30, -21, () -> hoveredCapability).setThickOutline();
				inkPieWidget.render(guiGraphics, 0, 0, partialTick);
				StackedInkBarWidget stackedInkBarWidget = new StackedInkBarWidget(80, -21, () -> hoveredCapability).setThickOutline();
				stackedInkBarWidget.render(guiGraphics, 0, 0, partialTick);
				poseStack.popPose();
			}
			if(paintbrushHoverInfo != null) {
				List<Component> info = paintbrushHoverInfo.getPaintbrushHoverInfo(Minecraft.getInstance().player.isCreative() && Minecraft.getInstance().options.advancedItemTooltips);
				if(!info.isEmpty()) {
					Minecraft client = Minecraft.getInstance();
					Window window = client.getWindow();
					int x = window.getGuiScaledWidth() / 2 + 3;
					int y = window.getGuiScaledHeight() / 2 + (hoveredCapability == null ? 3 : 46);
					
					var textRenderer = client.font;
					for(Component c : info) {
						drawContext.drawString(textRenderer, c, x + 18, y, 0xDDDDDD, false);
						y += textRenderer.lineHeight + 2;
					}
				}
			}
		}
	}
	
	private static final int SPECTRUM$_DIKE_HEARTS_PER_ROW = 10;
	private static final int SPECTRUM$_DIKE_PER_ROW = 20;
	
	private static class AzureDikeLayer implements LayeredDraw.Layer {
		
		@Override
		public void render(GuiGraphics drawContext, DeltaTracker deltaTracker) {
			var minecraft = Minecraft.getInstance();
			Player cameraPlayer = minecraft.player;
			
			if (minecraft.options.hideGui || minecraft.gameMode == null || !minecraft.gameMode.canHurtPlayer() || cameraPlayer == null) {
				return;
			}
			
			int x = drawContext.guiWidth() / 2 - 91;
			int y = drawContext.guiHeight() - minecraft.gui.leftHeight;
			
			AzureDikeAttachmentType azureDikeAttachment = cameraPlayer.getData(AzureDikeAttachmentType.ATTACHMENT_TYPE);
			int maxCharges = (int) Math.ceil(azureDikeAttachment.getMaxCharges());
			if (maxCharges > 0) {
				int charges = (int) Math.ceil(azureDikeAttachment.getCurrentCharges());
				
				boolean blink = false;
				if (cameraPlayer.getLastDamageSource() != null) {
					blink = (cameraPlayer.level().getGameTime() >> 2) % 2 == 0;
				}
				
				int totalDikeCanisters = (maxCharges - 1) / SPECTRUM$_DIKE_PER_ROW;
				int filledDikeCanisters = (charges - 1) / SPECTRUM$_DIKE_PER_ROW;
				int displayedDike = (charges - 1) % SPECTRUM$_DIKE_PER_ROW + 1;
				int dikeHeartOutlinesThisRow = totalDikeCanisters > filledDikeCanisters ? SPECTRUM$_DIKE_HEARTS_PER_ROW : (((maxCharges - 1) % SPECTRUM$_DIKE_PER_ROW / 2) + 1);
				
				boolean renderBackRow = filledDikeCanisters > 0;
				boolean hasArmor = cameraPlayer.getArmorValue() > 0;
				
				ResourceLocation texture = AzureDikeAttachmentType.AZURE_DIKE_BAR_TEXTURE;
				
				y += hasArmor ? -10 : 0;
				
				RenderSystem.enableBlend();
				
				// back row
				if (renderBackRow) {
					for (int i = displayedDike / 2; i < 10; i++) {
						drawContext.blit(texture, x + i * 8, y, 36, 9, 9, 9, 256, 256); // "back row" icon
					}
				}
				
				// outline
				for (int i = 0; i < dikeHeartOutlinesThisRow; i++) {
					if (renderBackRow) {
						if (blink) {
							drawContext.blit(texture, x + i * 8, y, 54, 9, 9, 9, 256, 256); // background
						} else {
							drawContext.blit(texture, x + i * 8, y, 45, 9, 9, 9, 256, 256); // background
						}
					} else {
						if (blink) {
							drawContext.blit(texture, x + i * 8, y, 9, 9, 9, 9, 256, 256); // background
						} else {
							drawContext.blit(texture, x + i * 8, y, 0, 9, 9, 9, 256, 256); // background
						}
					}
				}
				
				// hearts
				for (int i = 0; i < displayedDike; i += 2) {
					if (i + 1 < displayedDike) {
						drawContext.blit(texture, x + i * 4, y, 18, 9, 9, 9, 256, 256); // full charge icon
					} else {
						drawContext.blit(texture, x + i * 4, y, 27, 9, 9, 9, 256, 256); // half charge icon
					}
				}
				
				// canisters
				for (int i = 0; i < filledDikeCanisters; i++) {
					drawContext.blit(texture, x + i * 6, y - 9, 0, 0, 9, 9, 256, 256); // full canisters
				}
				for (int i = filledDikeCanisters; i < totalDikeCanisters; i++) {
					drawContext.blit(texture, x + i * 6, y - 9, 9, 0, 9, 9, 256, 256); // empty canisters
				}
				
				RenderSystem.disableBlend();
			}
		}
	}
	
	private static class StaffInfoLayer implements LayeredDraw.Layer {
		
		@Override
		public void render(GuiGraphics drawContext, DeltaTracker deltaTracker) {
			Minecraft client = Minecraft.getInstance();
			if (amount > -1 && itemStackToRender != null) {
				// Render the item stack next to the cursor
				Window window = Minecraft.getInstance().getWindow();
				int x = window.getGuiScaledWidth() / 2 + 3;
				int y = window.getGuiScaledHeight() / 2 + 3;
				
				var poseStack = drawContext.pose();
				poseStack.pushPose();
				poseStack.scale(0.5F, 0.5F, 1F);
				
				var textRenderer = client.font;
				poseStack.pushPose();
				poseStack.scale(2F, 2F, 1F);
				drawContext.renderItem(itemStackToRender, x + 8, y + 8);
				poseStack.popPose();
				poseStack.scale(2F, 2F, 1F);
				drawContext.drawString(textRenderer, itemStackToRender.getHoverName(), x + 26, y + 8, 0xFFFFFF, false);
				if (amount == 0) {
					drawContext.drawString(textRenderer, NONE_TEXT, x + 26, y + 19, 0xDDDDDD, false);
				} else if (missingInk) {
					drawContext.drawString(textRenderer, MISSING_INK_TEXT, x + 26, y + 19, 0xDDDDDD, false);
				} else {
					drawContext.drawString(textRenderer, amount + "x", x + 26, y + 19, 0xDDDDDD, false);
				}
				poseStack.popPose();
			}
		}
	}
	
	public static void setItemStackToRender(ItemStack itemStack, int amount, boolean missingInk) {
		HudRenderers.itemStackToRender = itemStack;
		HudRenderers.amount = amount;
		HudRenderers.missingInk = missingInk;
	}
	
	public static void clearItemStackOverlay() {
		HudRenderers.amount = -1;
	}
	
}
