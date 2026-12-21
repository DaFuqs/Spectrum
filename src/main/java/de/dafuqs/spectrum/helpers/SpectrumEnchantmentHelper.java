package de.dafuqs.spectrum.helpers;

import de.dafuqs.revelationary.api.advancements.*;
import de.dafuqs.spectrum.*;
import de.dafuqs.spectrum.registries.*;
import it.unimi.dsi.fastutil.objects.*;
import net.minecraft.core.*;
import net.minecraft.core.component.*;
import net.minecraft.core.registries.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.minecraft.util.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.*;
import org.jspecify.annotations.*;

import java.util.*;
import java.util.concurrent.atomic.*;

public class SpectrumEnchantmentHelper {
	
	public static Tuple<Boolean, ItemStack> addOrUpgradeEnchantment(HolderLookup.Provider registryLookup, ItemStack stack, ResourceKey<Enchantment> enchantmentKey, int level, boolean forceEvenIfNotApplicable, boolean allowEnchantmentConflicts) {
		Optional<Holder<Enchantment>> enchantmentHolder = getEntry(registryLookup, enchantmentKey);
		return enchantmentHolder.map(holder -> addOrUpgradeEnchantment(stack, holder, level, forceEvenIfNotApplicable, allowEnchantmentConflicts)).orElseGet(() -> new Tuple<>(false, stack));
	}
	
	public static Optional<ItemStack> addOrUpgradeEnchantmentOpt(HolderLookup.Provider registryLookup, ItemStack stack, ResourceKey<Enchantment> enchantmentKey, int level, boolean forceEvenIfNotApplicable, boolean allowEnchantmentConflicts) {
		Tuple<Boolean, ItemStack> result = addOrUpgradeEnchantment(registryLookup, stack, enchantmentKey, level, forceEvenIfNotApplicable, allowEnchantmentConflicts);
		return result.getA() ? Optional.of(result.getB()) : Optional.empty();
	}
	
	/**
	 * Adds an enchantment to an ItemStack. If the stack already has that enchantment, it gets upgraded instead
	 *
	 * @param stack                     the stack that receives the enchantments
	 * @param enchantment               the enchantment to add
	 * @param level                     the level of the enchantment
	 * @param forceEvenIfNotApplicable  add enchantments to the item, even if the item does usually not support that enchantment
	 * @param allowEnchantmentConflicts add enchantments to the item, even if there are enchantment conflicts
	 * @return the enchanted stack and a boolean if the enchanting was successful
	 */
	public static Tuple<Boolean, ItemStack> addOrUpgradeEnchantment(ItemStack stack, Holder<Enchantment> enchantment, int level, boolean forceEvenIfNotApplicable, boolean allowEnchantmentConflicts) {
		boolean isAcceptable = stack.supportsEnchantment(enchantment) || forceEvenIfNotApplicable;
		boolean isConflicting = !allowEnchantmentConflicts && !EnchantmentHelper.isEnchantmentCompatible(stack.getEnchantments().keySet(), enchantment);
		boolean isEnchantedBook = stack.is(Items.ENCHANTED_BOOK) || SpectrumEnchantmentHelper.isEnchantableBook(stack);
		
		// Can this enchant even go on that tool?
		if (!isAcceptable && !isEnchantedBook) {
			return new Tuple<>(false, stack);
		}
		
		// Are there any conflicting enchantments?
		if (isConflicting) {
			return new Tuple<>(false, stack);
		}
		
		// Convert enchantable books into enchanted books
		if (isEnchantedBook && !stack.is(Items.ENCHANTED_BOOK)) {
			ItemStack enchantedBookStack = new ItemStack(Items.ENCHANTED_BOOK, stack.getCount());
			enchantedBookStack.applyComponentsAndValidate(stack.getComponentsPatch());
			stack = enchantedBookStack;
		}
		
		// Is the existing enchantment the same or better than the new one?
		var builder = new ItemEnchantments.Mutable(EnchantmentHelper.getEnchantmentsForCrafting(stack));
		if (level <= builder.getLevel(enchantment)) {
			return new Tuple<>(false, stack);
		}
		
		// Add the enchantment
		builder.set(enchantment, level);
		EnchantmentHelper.setEnchantments(stack, builder.toImmutable());
		return new Tuple<>(true, stack);
	}
	
	/**
	 * Checks if a stack can be used as the source to create an enchanted book
	 *
	 * @param stack The stack to check
	 * @return true if it is a book that can be turned into an enchanted book by enchanting
	 */
	public static boolean isEnchantableBook(ItemStack stack) {
		return stack.is(SpectrumItemTags.ENCHANTABLE_BOOKS) || stack.getItem() instanceof BookItem;
	}
	
	public static ItemEnchantments collectHighestEnchantments(List<ItemStack> itemStacks) {
		var builder = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
		for (ItemStack itemStack : itemStacks) {
			for (var entry : EnchantmentHelper.getEnchantmentsForCrafting(itemStack).entrySet()) {
				builder.upgrade(entry.getKey(), entry.getIntValue());
			}
		}
		return builder.toImmutable();
	}
	
	public static boolean canCombineAny(ItemStack existingStack, ItemStack newStack) {
		var existingEnchantments = EnchantmentHelper.getEnchantmentsForCrafting(existingStack).keySet();
		var newEnchantments = EnchantmentHelper.getEnchantmentsForCrafting(newStack).keySet();
		return existingEnchantments.isEmpty()
				|| newEnchantments.stream().anyMatch(newEnchantment ->
				EnchantmentHelper.isEnchantmentCompatible(existingEnchantments, newEnchantment));
	}
	
	@SafeVarargs
	public static Tuple<ItemStack, Integer> removeEnchantments(HolderLookup.Provider registryLookup, ItemStack itemStack, ResourceKey<Enchantment>... enchantmentKeys) {
		if (!EnchantmentHelper.hasAnyEnchantments(itemStack)) {
			return new Tuple<>(itemStack, 0);
		}
		
		var wrapper = getRegistry(registryLookup).orElse(null);
		if (wrapper == null) {
			return new Tuple<>(itemStack, 0);
		}
		
		return removeEnchantments(itemStack, Arrays.stream(enchantmentKeys)
				.map(key -> wrapper.get(key).orElse(null))
				.filter(Objects::nonNull)
				.toList());
	}
	
	@SafeVarargs
	public static Tuple<ItemStack, Integer> removeEnchantments(ItemStack itemStack, Holder<Enchantment>... enchantments) {
		return removeEnchantments(itemStack, Arrays.stream(enchantments).toList());
	}
	
	/**
	 * Removes the enchantments on a stack of items / enchanted book
	 *
	 * @param itemStack    the stack
	 * @param enchantments the enchantments to remove
	 * @return The resulting stack & the count of enchants that were removed
	 */
	public static <T extends Holder<Enchantment>> Tuple<ItemStack, Integer> removeEnchantments(ItemStack itemStack, List<T> enchantments) {
		var removals = new AtomicInteger(0);
		var builder = new ItemEnchantments.Mutable(EnchantmentHelper.getEnchantmentsForCrafting(itemStack));
		enchantments.forEach(enchantment -> {
			if (builder.keySet().contains(enchantment)) {
				builder.set(enchantment, 0);
				removals.getAndIncrement();
			}
		});
		
		var component = builder.toImmutable();
		if (itemStack.is(Items.ENCHANTED_BOOK) && component.isEmpty()) {
			itemStack = new ItemStack(Items.BOOK, itemStack.getCount());
		}
		EnchantmentHelper.setEnchantments(itemStack, builder.toImmutable());
		
		return new Tuple<>(itemStack, removals.get());
	}
	
	public static ItemStack getEnchantedStack(HolderLookup.Provider lookup, Item item, Map<ResourceKey<Enchantment>, Integer> enchantments) {
		HolderLookup<Enchantment> wrapper = lookup.lookupOrThrow(Registries.ENCHANTMENT);
		ItemEnchantments.Mutable builder = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
		
		for (Map.Entry<ResourceKey<Enchantment>, Integer> e : enchantments.entrySet()) {
			builder.upgrade(wrapper.getOrThrow(e.getKey()), e.getValue());
		}
		ItemStack stack = item.getDefaultInstance();
		stack.set(DataComponents.ENCHANTMENTS, builder.toImmutable());
		
		return stack;
	}
	
	public static int getLevel(HolderLookup.@Nullable Provider provider, ResourceKey<Enchantment> enchantment, ItemStack stack) {
		if(provider == null) return 0; // TooltipContext.getRegistries() can be null - see https://github.com/DaFuqs/Spectrum/issues/960
		
		HolderLookup.RegistryLookup<Enchantment> lookup = provider.lookup(Registries.ENCHANTMENT).get();
		Optional<Holder.Reference<Enchantment>> ench = lookup.get(enchantment);
		return ench.isEmpty() ? 0 : stack.getEnchantmentLevel(ench.get());
	}
	
	public static int getTagLevel(HolderLookup.@Nullable Provider provider, ResourceKey<Enchantment> enchantment, ItemStack stack) {
		if(provider == null) return 0; // TooltipContext.getRegistries() can be null - see https://github.com/DaFuqs/Spectrum/issues/960
		
		HolderLookup.RegistryLookup<Enchantment> lookup = provider.lookup(Registries.ENCHANTMENT).get();
		Optional<Holder.Reference<Enchantment>> ench = lookup.get(enchantment);
		return ench.isEmpty() ? 0 : stack.getTagEnchantments().getLevel(ench.get());
	}
	
	public static boolean hasEnchantment(HolderLookup.Provider registryLookup, ResourceKey<Enchantment> enchantment, ItemStack stack) {
		return getLevel(registryLookup, enchantment, stack) > 0;
	}
	
	public static boolean hasEnchantment(HolderLookup.RegistryLookup<Enchantment> provider, TagKey<Enchantment> tag, ItemStack stack) {
		ItemEnchantments itemEnchantments = stack.getAllEnchantments(provider);
		for(Object2IntMap.Entry<Holder<Enchantment>> e : itemEnchantments.entrySet()) {
			if(e.getKey().is(tag)) {
				return true;
			}
		}
		return false;
	}
	
	public static Optional<HolderLookup.RegistryLookup<Enchantment>> getRegistry(HolderLookup.Provider registryLookup) {
		return registryLookup.lookup(Registries.ENCHANTMENT);
	}
	
	public static Optional<Holder<Enchantment>> getEntry(HolderLookup.Provider lookup, ResourceKey<Enchantment> key) {
		return getRegistry(lookup).flatMap(impl -> impl.get(key));
	}
	
	public static int getEquipmentLevel(HolderLookup.Provider lookup, ResourceKey<Enchantment> key, LivingEntity entity) {
		return getEntry(lookup, key).map(e -> EnchantmentHelper.getEnchantmentLevel(e, entity)).orElse(0);
	}
	
	public static boolean canEntityUse(@Nullable Entity entity, String idAsString) {
		if (entity instanceof Player playerEntity) {
			if (idAsString.contains("razing") || idAsString.contains("resonance") || idAsString.contains("voiding")) {
				idAsString += "_usage";
			}
			return AdvancementHelper.hasAdvancement(playerEntity, SpectrumCommon.locate("unlocks/enchantments/" + idAsString.substring(idAsString.indexOf(':') + 1)));
		} else {
			return false;
		}
	}
	
	public static ItemStack getEnchantedBookStackWith(Holder<Enchantment> enchant, int level) {
		var enchStack = new ItemStack(Items.ENCHANTED_BOOK);
		var builder = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
		builder.set(enchant, level);
		enchStack.set(DataComponents.STORED_ENCHANTMENTS, builder.toImmutable());
		return enchStack;
	}
	
}
