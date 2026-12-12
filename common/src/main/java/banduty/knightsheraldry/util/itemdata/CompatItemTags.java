package banduty.knightsheraldry.util.itemdata;

import banduty.knightsheraldry.items.KHItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Item tags owned by other mods that KH weapons should belong to. Shared by the Fabric and NeoForge tag providers.
 * Tags of an absent mod load harmlessly, so these are generated unconditionally.
 */
public final class CompatItemTags {
    private CompatItemTags() {}

    /**
     * Combat Skills 'n Spellbooks decides which skills a held item can use purely from its own
     * {@code combat_skills:*} item tags (it ignores Better Combat categories), so KH weapons must be listed there.
     */
    public static Map<TagKey<Item>, List<Supplier<Item>>> combatSkills() {
        Map<TagKey<Item>, List<Supplier<Item>>> map = new LinkedHashMap<>();
        map.put(combatSkills("swords"), List.of(
                KHItems.SWORD, KHItems.GILDED_SWORD, KHItems.V_SWORD, KHItems.GILDED_V_SWORD,
                KHItems.ARMING_SWORD, KHItems.GILDED_ARMING_SWORD,
                KHItems.BASTARD_SWORD, KHItems.GILDED_BASTARD_SWORD,
                KHItems.RAPIER, KHItems.GILDED_RAPIER, KHItems.ESTOC, KHItems.GILDED_ESTOC,
                KHItems.FALCHION, KHItems.GILDED_FALCHION, KHItems.SCIMITAR, KHItems.GILDED_SCIMITAR,
                KHItems.LONGSWORD, KHItems.GILDED_LONGSWORD, KHItems.V_LONGSWORD, KHItems.GILDED_V_LONGSWORD,
                KHItems.GREATSWORD, KHItems.GILDED_GREATSWORD, KHItems.CLAYMORE, KHItems.GILDED_CLAYMORE,
                KHItems.FLAMBERGE, KHItems.GILDED_FLAMBERGE, KHItems.ZWEIHANDER, KHItems.GILDED_ZWEIHANDER));
        map.put(combatSkills("daggers"), List.of(
                KHItems.DAGGER, KHItems.GILDED_DAGGER, KHItems.STILETTO, KHItems.GILDED_STILETTO));
        map.put(combatSkills("spears"), List.of(
                KHItems.SPEAR, KHItems.GILDED_SPEAR, KHItems.PIKE, KHItems.GILDED_PIKE,
                KHItems.PITCHFORK, KHItems.GILDED_PITCHFORK,
                KHItems.GLAIVE, KHItems.GILDED_GLAIVE, KHItems.CURVED_GLAIVE, KHItems.GILDED_CURVED_GLAIVE,
                KHItems.LANCE, KHItems.GILDED_LANCE, KHItems.WOODEN_LANCE,
                KHItems.WARDART, KHItems.GILDED_WARDART));
        map.put(combatSkills("axes"), List.of(
                KHItems.AXE, KHItems.GILDED_AXE, KHItems.BROAD_AXE, KHItems.GILDED_BROAD_AXE,
                KHItems.CROOKED_AXE, KHItems.GILDED_CROOKED_AXE, KHItems.STRAIGHT_CROOKED_AXE, KHItems.GILDED_STRAIGHT_CROOKED_AXE,
                KHItems.BARDICHE, KHItems.GILDED_BARDICHE,
                KHItems.HALBERD, KHItems.GILDED_HALBERD, KHItems.POLEAXE, KHItems.GILDED_POLEAXE,
                KHItems.BILLHOOK, KHItems.GILDED_BILLHOOK));
        map.put(combatSkills("maces"), List.of(
                KHItems.MACE, KHItems.GILDED_MACE, KHItems.SPIKED_MACE, KHItems.GILDED_SPIKED_MACE,
                KHItems.MORNING_STAR, KHItems.GILDED_MORNING_STAR,
                KHItems.FLAIL, KHItems.GILDED_FLAIL, KHItems.BALL_FLAIL, KHItems.GILDED_BALL_FLAIL));
        map.put(combatSkills("hammers"), List.of(
                KHItems.HAMMER, KHItems.GILDED_HAMMER, KHItems.WAR_HAMMER, KHItems.GILDED_WAR_HAMMER,
                KHItems.POLEHAMMER, KHItems.GILDED_POLEHAMMER, KHItems.BEC_DE_CORBIN, KHItems.GILDED_BEC_DE_CORBIN));
        map.put(combatSkills("shields"), List.of(
                KHItems.HEATER_SHIELD, KHItems.HEATER_SHIELD_REINFORCED, KHItems.GILDED_HEATER_SHIELD_REINFORCED,
                KHItems.BUCKLER, KHItems.GILDED_BUCKLER, KHItems.STUDDED_BUCKLER, KHItems.GILDED_STUDDED_BUCKLER));
        map.put(combatSkills("bows"), List.of(KHItems.LONGBOW));
        return map;
    }

    private static TagKey<Item> combatSkills(String path) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("combat_skills", path));
    }
}
