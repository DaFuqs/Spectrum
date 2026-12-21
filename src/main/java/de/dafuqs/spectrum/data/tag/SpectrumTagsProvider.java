package de.dafuqs.spectrum.data.tag;

import de.dafuqs.spectrum.*;
import net.minecraft.core.*;
import net.minecraft.data.*;
import net.minecraft.data.tags.*;
import net.minecraft.resources.*;
import net.minecraft.tags.*;
import net.neoforged.neoforge.common.data.*;

import java.util.concurrent.*;
import java.util.function.*;

abstract class SpectrumTagsProvider<T> extends TagsProvider<T> {
	
	protected SpectrumTagsProvider(
			PackOutput output,
			CompletableFuture<HolderLookup.Provider> lookupProvider,
			ExistingFileHelper existingFileHelper,
			ResourceKey<? extends Registry<T>> registryKey
	) {
		super(output, registryKey, lookupProvider, SpectrumCommon.MOD_ID, existingFileHelper);
	}
	
	protected final TagKey<T> tag(String id) {
		return TagKey.create(registryKey, ResourceLocation.parse(id));
	}
	
	protected final void addTag(TagKey<T> tag, Consumer<TagAppender<T>> entries) {
		addTag(tag, false, entries);
	}
	
	protected final void addTag(TagKey<T> tag, boolean replace, Consumer<TagAppender<T>> entries) {
		TagAppender<T> appender = tag(tag);
		if (replace) {
			appender.replace();
		}
		entries.accept(appender);
	}
	
}
