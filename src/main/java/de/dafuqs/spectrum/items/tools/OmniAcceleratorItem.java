package de.dafuqs.spectrum.items.tools;

import de.dafuqs.spectrum.api.ink.*;
import de.dafuqs.spectrum.api.ink.color.*;
import de.dafuqs.spectrum.api.interaction.*;
import de.dafuqs.spectrum.api.render.*;
import de.dafuqs.spectrum.helpers.*;
import de.dafuqs.spectrum.registries.*;
import net.minecraft.core.*;
import net.minecraft.core.component.*;
import net.minecraft.network.chat.*;
import net.minecraft.server.level.*;
import net.minecraft.sounds.*;
import net.minecraft.util.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.*;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.level.*;
import org.jspecify.annotations.*;

import java.util.*;

public class OmniAcceleratorItem extends BundleItem implements InkPowered, ExtendedItemBarProvider, SlotBackgroundEffectProvider {
	
	protected static final InkAmount COST = new InkAmount(InkColors.YELLOW, 20);
	
	public OmniAcceleratorItem(Properties settings) {
		super(settings);
	}
	
	public boolean hasAutofire(RegistryAccess registryAccess, ItemStack stack) {
		return SpectrumEnchantmentHelper.hasEnchantment(registryAccess, SpectrumEnchantmentKeys.RESONANCE, stack);
	}
	
	public int getChargeTime(RegistryAccess registryAccess, ItemStack stack) {
		return Math.max(1, 20 / (1 + SpectrumEnchantmentHelper.getLevel(registryAccess, Enchantments.QUICK_CHARGE, stack)));
	}
	
	public static float getProjectileSpeedMultiplier(RegistryAccess registryAccess, ItemStack stack) {
		return 1F + 0.5F * SpectrumEnchantmentHelper.getLevel(registryAccess, SpectrumEnchantmentKeys.SNIPING, stack);
	}
	
	@Override
	public InteractionResultHolder<ItemStack> use(Level world, Player user, InteractionHand hand) {
		return ItemUtils.startUsingInstantly(world, user, hand);
	}
	
	@Override
	public UseAnim getUseAnimation(ItemStack stack) {
		return UseAnim.BOW;
	}
	
	@Override
	public int getUseDuration(ItemStack stack, LivingEntity user) {
		return 72000;
	}
	
	@Override
	public void onUseTick(Level level, LivingEntity user, ItemStack stack, int remainingUseDuration) {
		if(hasAutofire(user.level().registryAccess(), stack)) {
			int chargeTime = getChargeTime(user.level().registryAccess(), stack);
			if (user instanceof ServerPlayer player && player.getTicksUsingItem() > 0 && player.getTicksUsingItem() % chargeTime == 0) {
				tryShoot(stack, level, player);
			}
			return;
		}
		
		super.onUseTick(level, user, stack, remainingUseDuration);
	}
	
	public void releaseUsing(ItemStack stack, Level level, LivingEntity entityLiving, int timeLeft) {
		if(!hasAutofire(entityLiving.level().registryAccess(), stack)) {
			int chargeTime = getChargeTime(entityLiving.level().registryAccess(), stack);
			if (entityLiving.getTicksUsingItem() >= chargeTime && entityLiving instanceof ServerPlayer player) {
				tryShoot(stack, level, player);
			}
		}
	}
	
	private static void tryShoot(ItemStack stack, Level level, ServerPlayer user) {
		Optional<ItemStack> shootStackOptional = getFirstStack(stack);
		if (shootStackOptional.isEmpty()) {
			level.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.DISPENSER_FAIL, SoundSource.PLAYERS, 1.0F, 1.0F);
			return;
		}
		
		if (!InkPowered.tryDrainEnergy(user, COST)) {
			level.playSound(null, user.getX(), user.getY(), user.getZ(), SpectrumSoundEvents.USE_FAIL, SoundSource.PLAYERS, 1.0F, 1.0F);
			return;
		}
		
		ItemStack shootStack = shootStackOptional.get();
		OmniAcceleratorProjectile projectile = OmniAcceleratorProjectile.get(shootStack);
		float speedMultiplier = getProjectileSpeedMultiplier(level.registryAccess(), stack);
		if (projectile.createProjectile(shootStack, user, level, stack, speedMultiplier) != null) {
			level.playSound(null, user.getX(), user.getY(), user.getZ(), projectile.getSoundEffect(), SoundSource.PLAYERS, 0.5F, 0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));
			if (!user.isCreative()) {
				decrementFirstItem(stack);
			}
		}
	}
	
	public static void decrementFirstItem(ItemStack acceleratorStack) {
		var comp = acceleratorStack.get(DataComponents.BUNDLE_CONTENTS);
		if (comp == null) return;
		
		var builder = new BundleContents.Mutable(BundleContents.EMPTY);
		var first = true;
		for (var stack : comp.itemsCopy()) {
			if (first) {
				stack.shrink(1);
				first = false;
			}
			if (!stack.isEmpty())
				builder.tryInsert(stack);
		}
		
		acceleratorStack.set(DataComponents.BUNDLE_CONTENTS, builder.toImmutable());
	}
	
	public static Optional<ItemStack> getFirstStack(ItemStack stack) {
		var contents = stack.getOrDefault(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY);
		return contents.isEmpty() ? Optional.empty() : Optional.of(contents.getItemUnsafe(0).copy());
	}
	
	@Override
	public List<InkColor> getUsedColors(ItemStack stack) {
		return List.of(COST.color());
	}
	
	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag type) {
		super.appendHoverText(stack, context, tooltip, type);
		addInkPoweredTooltip(stack, tooltip);
	}
	
	@Override
	public SlotEffect backgroundType(@Nullable Player player, ItemStack stack) {
		var usable = InkPowered.hasAvailableInk(player, COST);
		return usable ? SlotEffect.BORDER_FADE : SlotEffect.NONE;
	}
	
	@Override
	public int getBackgroundColor(@Nullable Player player, ItemStack stack, float tickDelta) {
		return InkColors.YELLOW_COLOR;
	}
	
	@Override
	public int barCount(ItemStack stack) {
		return 1;
	}
	
	@Override
	public boolean allowVanillaDurabilityBarRendering(@Nullable Player player, ItemStack stack) {
		if (player == null || player.getItemInHand(player.getUsedItemHand()) != stack)
			return true;
		
		return !player.isUsingItem();
	}
	
	@Override
	public ExtendedItemBarProvider.BarSignature getSignature(@Nullable Player player, ItemStack stack, int index) {
		if (player == null || !player.isUsingItem())
			return ExtendedItemBarProvider.PASS;
		
		var activeStack = player.getItemInHand(player.getUsedItemHand());
		if (activeStack != stack)
			return ExtendedItemBarProvider.PASS;
		
		var progress = Math.round(Mth.clampedLerp(0, 13, ((float) player.getTicksUsingItem() / getChargeTime(player.level().registryAccess(), stack))));
		return new ExtendedItemBarProvider.BarSignature(2, 13, 13, progress, 1, InkColors.YELLOW_COLOR, 2, ExtendedItemBarProvider.DEFAULT_BACKGROUND_COLOR);
	}
	
	@Override
	public boolean supportsEnchantment(ItemStack stack, Holder<Enchantment> enchantment) {
		return super.supportsEnchantment(stack, enchantment) || enchantment.is(Enchantments.QUICK_CHARGE);
	}
	
}
