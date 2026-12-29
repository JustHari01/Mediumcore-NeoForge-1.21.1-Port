// Ported to NeoForge 1.21.1 by JustHari01 on 2026-12-29. See NOTICE.md.
package com.github.alexmodguy.mediumcore;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class MediumcoreTags {
    public static final TagKey<Item> RESTORES_MAX_HEALTH = TagKey.create(Registries.ITEM, ResourceLocation.parse("mediumcore:restores_max_health"));

}
