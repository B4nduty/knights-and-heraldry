package banduty.knightsheraldry.datagen;

import banduty.knightsheraldry.items.KHItems;
import banduty.knightsheraldry.items.armor.ArmorFamily;
import banduty.stoneycore.datagen.MobGearDataProvider;
import banduty.stoneycore.mobgear.data.MobGearSpec;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;

import java.util.List;

public class KHMobGearProvider extends MobGearDataProvider {
    private static final List<ResourceLocation> ZOMBIES = mobs(
            EntityType.ZOMBIE,
            EntityType.HUSK,
            EntityType.DROWNED,
            EntityType.ZOMBIE_VILLAGER
    );
    private static final List<ResourceLocation> SKELETONS = mobs(
            EntityType.SKELETON,
            EntityType.STRAY,
            EntityType.BOGGED
    );
    private static final List<ResourceLocation> ZOMBIES_SKELETONS = mobs(
            EntityType.ZOMBIE,
            EntityType.HUSK,
            EntityType.DROWNED,
            EntityType.ZOMBIE_VILLAGER,
            EntityType.SKELETON,
            EntityType.STRAY,
            EntityType.BOGGED
    );
    private static final List<ResourceLocation> UNDEAD_HORSES = mobs(
            EntityType.ZOMBIE_HORSE,
            EntityType.SKELETON_HORSE
    );

    public KHMobGearProvider(PackOutput packOutput) {
        super(packOutput);
    }

    @Override
    protected void addEntries() {
        addWeapons();
        addBaseArmor();
        addAttachments();
        addBarding();
        addCavalry();
    }

    private void addWeapons() {
        weapons(ZOMBIES,
                KHItems.DAGGER, KHItems.GILDED_DAGGER, KHItems.STILETTO, KHItems.GILDED_STILETTO, KHItems.RAPIER, KHItems.GILDED_RAPIER,
                KHItems.ESTOC, KHItems.GILDED_ESTOC,
                KHItems.SWORD, KHItems.GILDED_SWORD, KHItems.V_SWORD,  KHItems.GILDED_V_SWORD,
                KHItems.ARMING_SWORD,  KHItems.GILDED_ARMING_SWORD, KHItems.BASTARD_SWORD, KHItems.GILDED_BASTARD_SWORD,
                KHItems.AXE, KHItems.GILDED_AXE, KHItems.BROAD_AXE, KHItems.GILDED_BROAD_AXE, KHItems.CROOKED_AXE,
                KHItems.GILDED_CROOKED_AXE, KHItems.STRAIGHT_CROOKED_AXE, KHItems.GILDED_STRAIGHT_CROOKED_AXE,
                KHItems.MACE, KHItems.SPIKED_MACE, KHItems.GILDED_MACE, KHItems.GILDED_SPIKED_MACE,
                KHItems.FLAIL, KHItems.BALL_FLAIL, KHItems.GILDED_FLAIL, KHItems.GILDED_BALL_FLAIL,
                KHItems.HAMMER, KHItems.WAR_HAMMER, KHItems.GILDED_HAMMER, KHItems.GILDED_WAR_HAMMER,
                KHItems.LONGSWORD, KHItems.V_LONGSWORD, KHItems.GILDED_LONGSWORD, KHItems.GILDED_V_LONGSWORD,
                KHItems.FALCHION, KHItems.SCIMITAR, KHItems.GILDED_FALCHION, KHItems.GILDED_SCIMITAR,
                KHItems.PITCHFORK, KHItems.GILDED_PITCHFORK,
                KHItems.SPEAR, KHItems.GILDED_SPEAR,
                KHItems.PIKE, KHItems.GILDED_PIKE,
                KHItems.BILLHOOK, KHItems.GILDED_BILLHOOK,
                KHItems.GLAIVE, KHItems.CURVED_GLAIVE, KHItems.GILDED_GLAIVE, KHItems.GILDED_CURVED_GLAIVE,
                KHItems.HALBERD, KHItems.GILDED_HALBERD,
                KHItems.POLEAXE, KHItems.GILDED_POLEAXE,
                KHItems.POLEHAMMER, KHItems.BEC_DE_CORBIN, KHItems.GILDED_POLEHAMMER, KHItems.GILDED_BEC_DE_CORBIN,
                KHItems.MORNING_STAR, KHItems.GILDED_MORNING_STAR,
                KHItems.BARDICHE, KHItems.GILDED_BARDICHE,
                KHItems.GREATSWORD, KHItems.CLAYMORE, KHItems.FLAMBERGE, KHItems.ZWEIHANDER,
                KHItems.GILDED_GREATSWORD, KHItems.GILDED_CLAYMORE, KHItems.GILDED_FLAMBERGE, KHItems.GILDED_ZWEIHANDER,
                KHItems.WARDART, KHItems.GILDED_WARDART
        );
    }

    private void addBaseArmor() {
        armorSet(KHItems.QUILTED_COIF, KHItems.GAMBESON, KHItems.GAMBESON_BREECHES, KHItems.GAMBESON_BOOTS, SKELETONS);

        armorSet(KHItems.MAIL_COIF, KHItems.HAUBERK, KHItems.MAIL_BREECHES, KHItems.MAIL_BOOTS, ZOMBIES);

        armor(EquipmentSlot.CHEST, KHItems.ARMING_DOUBLET, ZOMBIES_SKELETONS);
        armor(EquipmentSlot.LEGS, KHItems.ARMING_HOSE, ZOMBIES_SKELETONS);
    }

    private void addBarding() {
        armor(EquipmentSlot.BODY, KHItems.HORSE_BARDING, UNDEAD_HORSES);
    }

    private void addAttachments() {
        attachments(EquipmentSlot.HEAD, ZOMBIES,
                ArmorFamily.allFamilies(
                        KHItems.BARBUTE,
                        KHItems.BASCINET,
                        KHItems.KETTLE_HELM,
                        KHItems.NASAL_HELM,
                        KHItems.VIKING_HELM,
                        KHItems.BURGONET,
                        KHItems.VISORLESS_SALLET,
                        KHItems.MORION,
                        KHItems.ARMET,
                        KHItems.ARMET_2,
                        KHItems.VISORED_BARBUTE,
                        KHItems.HOUNDSKULL,
                        KHItems.CAGE,
                        KHItems.VISORED_BASCINET,
                        KHItems.GREAT_HELM,
                        KHItems.GREAT_HELM_2,
                        KHItems.SALLET,
                        KHItems.BURGONET_FALLING_BUFFE,
                        KHItems.CLOSE_HELM,
                        KHItems.BLACK_SALLET,
                        KHItems.VISORED_MORION,
                        KHItems.SALLET_BEVOR,
                        KHItems.BLACK_SALLET_BEVOR,
                        KHItems.FROGMOUTH,
                        KHItems.GREAT_ARMET,
                        KHItems.GREAT_ARMET_2,
                        KHItems.GREAT_BASCINET,
                        KHItems.GREAT_HOUNDSKUL_BASCINET,
                        KHItems.MAXIMILLIAN_HELMET,
                        KHItems.SAVOYARD,
                        KHItems.CUIRASSIER_HELM,
                        KHItems.ARAGONESE_SALLET
                )
        );

        attachments(EquipmentSlot.HEAD, SKELETONS,
                ArmorFamily.allFamilies(
                        KHItems.BARBUTE,
                        KHItems.BASCINET,
                        KHItems.KETTLE_HELM,
                        KHItems.NASAL_HELM,
                        KHItems.VIKING_HELM,
                        KHItems.BURGONET,
                        KHItems.VISORLESS_SALLET,
                        KHItems.MORION
                )
        );

        attachments(EquipmentSlot.CHEST, ZOMBIES,
                ArmorFamily.allFamilies(
                        KHItems.MAIL_SPAULDERS,
                        KHItems.PLATE_SPAULDERS,
                        KHItems.PAULDRONS,
                        KHItems.PLATE_CUIRASS,
                        KHItems.MAXIMILLIAN_CUIRASS,
                        KHItems.XIIII_PLATE_CUIRASS,
                        KHItems.XIIII_PLATE_BREASTPLATE,
                        KHItems.PLACKART,
                        KHItems.TASSETS,
                        KHItems.LONG_TASSETS,
                        KHItems.GAUNTLET,
                        KHItems.PLATE_HARNESS
                )
        );

        attachments(EquipmentSlot.CHEST, SKELETONS,
                ArmorFamily.allFamilies(
                        KHItems.BRIGANDINE_SPAULDERS,
                        KHItems.BRIGANDINE,
                        KHItems.TASSETS,
                        KHItems.BRIGANDINE_HARNESS
                )
        );

        attachments(EquipmentSlot.CHEST, SKELETONS,
                KHItems.AVENTAIL,
                KHItems.CLOAK, KHItems.TORN_CLOAK
        );

        attachments(EquipmentSlot.LEGS, ZOMBIES,
                ArmorFamily.allFamilies(
                        KHItems.PLATE_CUISSES,
                        KHItems.GREAVES
                )
        );

        attachments(EquipmentSlot.LEGS, SKELETONS,
                ArmorFamily.allFamilies(
                        KHItems.BRIGANDINE_CUISSES,
                        KHItems.GREAVES
                )
        );

        attachments(EquipmentSlot.FEET, ZOMBIES_SKELETONS,
                ArmorFamily.allFamilies(
                        KHItems.SABATONS
                )
        );

        attachments(EquipmentSlot.HEAD, SKELETONS,
                KHItems.HOOD, KHItems.TORN_HOOD, KHItems.JESTER_HOOD
        );

        attachments(EquipmentSlot.HEAD, ZOMBIES,
                KHItems.CHAPERON, KHItems.GILDED_CHAPERON
        );

        attachments(EquipmentSlot.CHEST, ZOMBIES,
                KHItems.MAIL_GLOVES,
                KHItems.SURCOAT, KHItems.SURCOAT_SLEEVELESS
        );

        attachments(EquipmentSlot.CHEST, SKELETONS,
                KHItems.LEATHER_GLOVES,
                KHItems.CIVILIAN_SURCOAT, KHItems.GIORNEA
        );
    }

    private void addCavalry() {
        weapons(MobGearSpec.of(ZOMBIES).whenRiding(UNDEAD_HORSES, 20),
                KHItems.ESTOC, KHItems.GILDED_ESTOC,
                KHItems.ARMING_SWORD, KHItems.GILDED_ARMING_SWORD,
                KHItems.WARDART, KHItems.GILDED_WARDART
        );
    }
}