package de.dafuqs.spectrum.compat.botania;

import net.minecraft.*;
import net.minecraft.core.*;
import net.minecraft.network.chat.*;
import net.minecraft.world.entity.item.*;
import net.minecraft.world.item.*;
import org.violetmoon.botania.api.item.*;
import org.violetmoon.botania.api.mana.*;
import org.violetmoon.botania.common.handler.*;
import org.violetmoon.botania.common.helper.*;
import org.violetmoon.botania.network.clientbound.*;
import org.violetmoon.botania.xplat.*;

import java.util.*;

public class LeastBlackLotusItem extends Item implements ManaDissolvable {
	
	private static final int MANA = 1;
	
	public LeastBlackLotusItem(Properties settings) {
		super(settings);
	}
	
	@Override
	public void onDissolveTick(ManaPool manaPool, ItemEntity itemEntity) {
		if (manaPool.isFull() || manaPool.getCurrentMana() == 0) {
			return;
		}
		
		BlockPos pos = manaPool.getManaReceiverPos();
		if (!itemEntity.level().isClientSide()) {
			manaPool.receiveMana(MANA);
			EntityHelper.shrinkItem(itemEntity);
			XplatAbstractions.instance().sendToTracking(itemEntity, new BlackLotusDissolveEffectPacket(pos));
		}
		
		itemEntity.playSound(BotaniaSounds.BLACK_LOTUS, 1F, 0.5F);
	}

	@Override
	public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag type) {
		super.appendHoverText(stack, context, tooltip, type);
		
		tooltip.add(Component.translatable("item.spectrum.least_black_lotus.tooltip").withStyle(ChatFormatting.GRAY));
	}
	
}
