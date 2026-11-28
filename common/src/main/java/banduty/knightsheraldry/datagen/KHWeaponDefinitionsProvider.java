package banduty.knightsheraldry.datagen;

import banduty.knightsheraldry.items.KHItems;
import banduty.knightsheraldry.util.GripUtil;
import banduty.knightsheraldry.sounds.KHSounds;
import banduty.stoneycore.combat.damagetype.SCDamageType;
import banduty.stoneycore.datagen.DefinitionsProvider;
import banduty.stoneycore.items.SCItems;
import net.minecraft.data.PackOutput;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.UseAnim;

public class KHWeaponDefinitionsProvider extends DefinitionsProvider.Weapon {
    public KHWeaponDefinitionsProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void generateDefinitions(WeaponConsumer consumer) {
        // Melee
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage(5f, 3f)
                                .bludgeoningDamage()
                                .piercingDamage(3f, 2f)
                                .levelRadii(1.8, 2.0)
                                .anim(3)
                                .pierceAnim(3)
                                .slashingDeflect(-0.5)
                                .piercingDeflect(-0.5)
                ).build(),
                KHItems.DAGGER.get(), KHItems.GILDED_DAGGER.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage()
                                .bludgeoningDamage()
                                .piercingDamage(4.0f, 6.0f)
                                .levelRadii(1.2, 2.0)
                                .piercingDeflect(-0.5)

                ).build(),
                KHItems.STILETTO.get(), KHItems.GILDED_STILETTO.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage(3.0f, 5.0f)
                                .bludgeoningDamage()
                                .piercingDamage(5.0f, 8.0f)
                                .levelRadii(3, 4.5)
                                .anim(3)
                                .pierceAnim(2, 3)

                ).build(),
                KHItems.RAPIER.get(), KHItems.GILDED_RAPIER.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage()
                                .bludgeoningDamage()
                                .piercingDamage(5.0f, 9.0f)
                                .levelRadii(2.0, 5.0)

                ).build(),
                KHItems.ESTOC.get(), KHItems.GILDED_ESTOC.get()
        );
        var estocTwoHanded = Builder.create().melee(
                MeleeBuilder.create()
                        .slashingDamage()
                        .bludgeoningDamage()
                        .piercingDamage(6.0f, 10.0f)
                        .levelRadii(3.5, 6.0)
                        .slashingDeflect(-0.1)
                        .bludgeoningDeflect(-0.25)
                        .piercingDeflect(-0.05)

        ).build();
        consumer.accept(GripUtil.twoHandedId(KHItems.ESTOC.get()), estocTwoHanded);
        consumer.accept(GripUtil.twoHandedId(KHItems.GILDED_ESTOC.get()), estocTwoHanded);
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage(5.0f, 8.0f, 4.0f)
                                .bludgeoningDamage(4.0f, 7.0f, 3.0f)
                                .piercingDamage(4.0f, 7.0f, 3.0f)
                                .levelRadii(1.0, 2.5, 3.5)
                                .anim(3)
                                .pierceAnim(3)
                                .blockCooldown(100)
                                .parryWindow(7)

                ).build(),
                KHItems.SWORD.get(), KHItems.GILDED_SWORD.get(), KHItems.V_SWORD.get(), KHItems.GILDED_V_SWORD.get(),
                KHItems.ARMING_SWORD.get(), KHItems.GILDED_ARMING_SWORD.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage(5.5f, 8.5f, 4.0f)
                                .bludgeoningDamage(4.0f, 7.0f, 3.0f)
                                .piercingDamage(4.0f, 7.0f, 3.0f)
                                .levelRadii(1.25, 2.75, 4.0)
                                .anim(3)
                                .pierceAnim(3)
                                .blockCooldown(100)
                                .parryWindow(7)

                ).build(),
                KHItems.BASTARD_SWORD.get(), KHItems.GILDED_BASTARD_SWORD.get()
        );
        var bastardSwordTwoHanded = Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage(6.5f, 10.5f, 5.0f)
                                .bludgeoningDamage(5.0f, 7.5f, 3.0f)
                                .piercingDamage(5.0f, 7.5f, 2.0f)
                                .levelRadii(2.75, 3.75, 4.5)
                                .anim(3)
                                .pierceAnim(2)
                                .blockCooldown(100)
                                .parryWindow(7)
                                .slashingDeflect(-0.1)
                                .bludgeoningDeflect(-0.25)
                                .piercingDeflect(-0.05)

                ).build();
        consumer.accept(GripUtil.twoHandedId(KHItems.BASTARD_SWORD.get()), bastardSwordTwoHanded);
        consumer.accept(GripUtil.twoHandedId(KHItems.GILDED_BASTARD_SWORD.get()), bastardSwordTwoHanded);
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage(0, 2.0f, 9.0f, 7.0f)
                                .bludgeoningDamage()
                                .piercingDamage()
                                .levelRadii(2.0, 2.5, 3.5, 4.0)
                                .blockCooldown(100)
                                .parryWindow(7)

                ).build(),
                KHItems.AXE.get(), KHItems.GILDED_AXE.get(), KHItems.BROAD_AXE.get(), KHItems.GILDED_BROAD_AXE.get(),
                KHItems.CROOKED_AXE.get(), KHItems.GILDED_CROOKED_AXE.get(), KHItems.STRAIGHT_CROOKED_AXE.get(),
                KHItems.GILDED_STRAIGHT_CROOKED_AXE.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage()
                                .bludgeoningDamage(0, 2.0f, 9.0f, 7.0f)
                                .piercingDamage()
                                .levelRadii(2.0, 3.0, 3.5, 4.0)
                                .blockCooldown(100)
                                .parryWindow(7)

                ).build(),
                KHItems.MACE.get(), KHItems.SPIKED_MACE.get(), KHItems.GILDED_MACE.get(), KHItems.GILDED_SPIKED_MACE.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage()
                                .bludgeoningDamage(0.0f, 5.0f, 10.0f, 1.0f)
                                .piercingDamage()
                                .levelRadii(2.0, 2.5, 3.5, 4.0)

                ).build(),
                KHItems.FLAIL.get(), KHItems.BALL_FLAIL.get(), KHItems.GILDED_FLAIL.get(), KHItems.GILDED_BALL_FLAIL.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage()
                                .bludgeoningDamage(0.0f, 3.0f, 15.0f)
                                .piercingDamage(0.0f, 1.0f, 13.0f)
                                .levelRadii(2.0, 3.5, 4.0)
                                .blockCooldown(100)
                                .parryWindow(7)

                ).build(),
                KHItems.HAMMER.get(), KHItems.WAR_HAMMER.get(), KHItems.GILDED_HAMMER.get(), KHItems.GILDED_WAR_HAMMER.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage(7.0f, 11.0f, 5.0f)
                                .bludgeoningDamage(5.0f, 7.5f, 3f)
                                .piercingDamage(4.0f, 6.0f, 2.0f)
                                .levelRadii(2.0, 4.0, 5.0)
                                .anim(3)
                                .pierceAnim(2)
                                .blockCooldown(100)
                                .parryWindow(7)
                                .slashingDeflect(-0.1)
                                .bludgeoningDeflect(-0.25)
                                .piercingDeflect(-0.05)

                ).build(),
                KHItems.LONGSWORD.get(), KHItems.V_LONGSWORD.get(), KHItems.GILDED_LONGSWORD.get(), KHItems.GILDED_V_LONGSWORD.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage(6.0f, 9.0f, 3.0f)
                                .bludgeoningDamage()
                                .piercingDamage()
                                .levelRadii(1.5, 3.5, 4.0)
                                .blockCooldown(100)
                                .parryWindow(7)

                ).build(),
                KHItems.FALCHION.get(), KHItems.SCIMITAR.get(), KHItems.GILDED_FALCHION.get(), KHItems.GILDED_SCIMITAR.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage()
                                .bludgeoningDamage()
                                .piercingDamage(0.0f, 3.0f, 11.0f, 7.0f)
                                .levelRadii(3.0, 5.0, 5.5, 6.0)
                                .blockCooldown(100)
                                .parryWindow(7)
                                .piercingDeflect(-0.25)

                ).build(),
                KHItems.PITCHFORK.get(), KHItems.GILDED_PITCHFORK.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage()
                                .bludgeoningDamage()
                                .piercingDamage(0.0f, 2.0f, 9.0f, 8.0f)
                                .levelRadii(4.0, 4.5, 6.0, 7.5)
                                .blockCooldown(100)
                                .parryWindow(7)
                                .piercingDeflect(-0.25)

                ).build(),
                KHItems.SPEAR.get(), KHItems.GILDED_SPEAR.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage()
                                .bludgeoningDamage()
                                .piercingDamage(0.0f, 6.0f, 9.0f, 8.0f)
                                .levelRadii(5.5, 7.5, 8.0, 8.5)
                                .blockCooldown(100)
                                .parryWindow(7)
                                .piercingDeflect(-0.25)

                ).build(),
                KHItems.PIKE.get(), KHItems.GILDED_PIKE.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage(0.0f, 5.0f, 8.0f, 2.5f)
                                .bludgeoningDamage()
                                .piercingDamage(0.0f, 6.5f, 10.0f, 3.0f)
                                .levelRadii(4.0, 5.0, 6.5, 7.0)
                                .anim(2)
                                .pierceAnim(2)
                                .blockCooldown(100)
                                .parryWindow(7)
                                .piercingDeflect(-0.25)

                ).build(),
                KHItems.BILLHOOK.get(), KHItems.GILDED_BILLHOOK.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage(0.0f, 6.5f, 10.0f, 3.0f)
                                .bludgeoningDamage()
                                .piercingDamage(0.0f, 5.0f, 8.0f, 2.5f)
                                .levelRadii(4.0, 5.0, 6.5, 7.0)
                                .anim(3)
                                .pierceAnim(1, 2)
                                .blockCooldown(100)
                                .parryWindow(7)
                                .slashingDeflect(-0.25)
                                .piercingDeflect(-0.1)

                ).build(),
                KHItems.GLAIVE.get(), KHItems.CURVED_GLAIVE.get(), KHItems.GILDED_GLAIVE.get(), KHItems.GILDED_CURVED_GLAIVE.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage(0.0f, 7.0f, 8.0f, 3.0f)
                                .bludgeoningDamage(0.0f, 4.0f, 6.0f, 4.0f)
                                .piercingDamage(0.0f, 7.0f, 8.0f, 3.0f)
                                .levelRadii(3.9, 4.0, 5.5, 7.0)
                                .anim(2)
                                .pierceAnim(2)
                                .blockCooldown(100)
                                .parryWindow(7)
                                .slashingDeflect(-0.1)
                                .bludgeoningDeflect(-0.25)
                                .piercingDeflect(-0.05)

                ).build(),
                KHItems.HALBERD.get(), KHItems.GILDED_HALBERD.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage(0.0f, 6.5f, 10.0f, 3.0f)
                                .bludgeoningDamage(0.0f, 5.0f, 7.5f, 2.5f)
                                .piercingDamage(0.0f, 4.0f, 6.0f, 2.0f)
                                .levelRadii(3.0, 4.0, 5.5, 6.0)
                                .anim(2)
                                .pierceAnim(2)
                                .blockCooldown(100)
                                .parryWindow(7)
                                .slashingDeflect(-0.1)
                                .bludgeoningDeflect(-0.25)
                                .piercingDeflect(-0.05)

                ).build(),
                KHItems.POLEAXE.get(), KHItems.GILDED_POLEAXE.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage()
                                .bludgeoningDamage(0.0f, 7.0f, 10.5f, 3.5f)
                                .piercingDamage(0.0f, 5.0f, 7.5f, 2.5f)
                                .levelRadii(3.0, 4.0, 5.5, 6.0)
                                .blockCooldown(100)
                                .parryWindow(7)
                                .slashingDeflect(-0.1)
                                .bludgeoningDeflect(-0.25)
                                .piercingDeflect(-0.05)

                ).build(),
                KHItems.POLEHAMMER.get(), KHItems.BEC_DE_CORBIN.get(), KHItems.GILDED_POLEHAMMER.get(), KHItems.GILDED_BEC_DE_CORBIN.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage()
                                .bludgeoningDamage(0.0f, 6.0f, 13.0f, 6.0f)
                                .piercingDamage()
                                .levelRadii(2.5, 3.0, 5.5, 6.0)
                                .blockCooldown(100)
                                .parryWindow(7)
                                .bludgeoningDeflect(-0.5)

                ).build(),
                KHItems.MORNING_STAR.get(), KHItems.GILDED_MORNING_STAR.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage(0.0f, 6.0f, 13.0f, 6.0f)
                                .bludgeoningDamage()
                                .piercingDamage()
                                .levelRadii(2.5, 3.0, 5.5, 6.0)
                                .blockCooldown(100)
                                .parryWindow(7)
                                .slashingDeflect(-0.5)

                ).build(),
                KHItems.BARDICHE.get(), KHItems.GILDED_BARDICHE.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage(11.0f, 13.0f, 9.0f)
                                .bludgeoningDamage()
                                .piercingDamage(9.0f, 11.0f, 7.0f)
                                .levelRadii(1.0, 3.0, 5.0)
                                .anim(3)
                                .pierceAnim(2)
                                .knockback(0.3)
                                .blockCooldown(100)
                                .parryWindow(7)
                                .slashingDeflect(-0.25)
                                .piercingDeflect(-0.1)

                ).build(),
                KHItems.GREATSWORD.get(), KHItems.CLAYMORE.get(), KHItems.FLAMBERGE.get(), KHItems.ZWEIHANDER.get(),
                KHItems.GILDED_GREATSWORD.get(), KHItems.GILDED_CLAYMORE.get(), KHItems.GILDED_FLAMBERGE.get(), KHItems.GILDED_ZWEIHANDER.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .slashingDamage()
                                .bludgeoningDamage()
                                .piercingDamage(0.0f, 6.0f, 5.0f)
                                .levelRadii(3.5, 4.5, 5.0)
                                .piercingDeflect(-0.25)

                ).build(),
                KHItems.WARDART.get(), KHItems.GILDED_WARDART.get()
        );

        // Shield
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .blockingEnabled(true)

                ).build(),
                KHItems.HEATER_SHIELD.get(), KHItems.HEATER_SHIELD_REINFORCED.get(), KHItems.GILDED_HEATER_SHIELD_REINFORCED.get()
        );
        consumer.accept(Builder.create().melee(
                        MeleeBuilder.create()
                                .blockCooldown(20)
                                .parryWindow(20)
                                .blockingEnabled(true)

                ).build(),
                KHItems.BUCKLER.get(), KHItems.STUDDED_BUCKLER.get(), KHItems.GILDED_BUCKLER.get(), KHItems.GILDED_STUDDED_BUCKLER.get()
        );

        // Ranged Weapon
        consumer.accept(Builder.create().ranged(
                        RangedBuilder.create("bow")
                                .projectile(14, SCDamageType.PIERCING, 3.7f, 1)
                                .maxUseTime(72000)
                                .rechargeTime(60)
                                .needsFlintAndSteel(false)
                                .useAnim(UseAnim.BOW)
                                .soundEvent(SoundEvents.ARROW_SHOOT)

                ).build(),
                KHItems.LONGBOW.get()
        );
        consumer.accept(Builder.create().ranged(
                        RangedBuilder.create("crossbow")
                                .projectile(16, SCDamageType.PIERCING, 4f, 1)
                                .maxUseTime(72000)
                                .rechargeTime(100)
                                .needsFlintAndSteel(false)
                                .useAnim(UseAnim.CROSSBOW)
                                .soundEvent(SoundEvents.CROSSBOW_SHOOT)

                ).build(),
                KHItems.HEAVY_CROSSBOW.get()
        );
        consumer.accept(Builder.create().ranged(
                        RangedBuilder.create("musket")
                                .projectile(21, SCDamageType.BLUDGEONING, 5.9f, 2)
                                .maxUseTime(1)
                                .rechargeTime(300)
                                .needsFlintAndSteel(false)
                                .useAnim(UseAnim.BOW)
                                .soundEvent(KHSounds.ARQUEBUS_CLOSE.get())
                                .ammoRequirement("item1", SCItems.BLACK_POWDER.get(), 1)
                                .ammoRequirement("item2", 1, Items.IRON_NUGGET, Items.GRAVEL)
                                .ammoRequirement("item3", 1, Items.PAPER, Items.SHORT_GRASS)

                ).build(),
                KHItems.ARQUEBUS.get()
        );
        consumer.accept(Builder.create().ranged(
                        RangedBuilder.create("musket")
                                .projectile(26, SCDamageType.BLUDGEONING, 4.3f, 2.5f)
                                .maxUseTime(1)
                                .rechargeTime(300)
                                .needsFlintAndSteel(true)
                                .useAnim(UseAnim.BOW)
                                .soundEvent(KHSounds.ARQUEBUS_CLOSE.get())
                                .ammoRequirement("item1", SCItems.BLACK_POWDER.get(), 2)
                                .ammoRequirement("item2", 1, Items.IRON_NUGGET, Items.GRAVEL)
                                .ammoRequirement("item3", 1, Items.PAPER, Items.SHORT_GRASS)

                ).build(),
                KHItems.HANDGONNE.get()
        );

        // Weapons
        consumer.accept(Builder.create().ammo(-0.2).build(), KHItems.BODKIN_ARROW.get());
        consumer.accept(Builder.create().ammo(0.05).build(), KHItems.SWALLOWTAIL_ARROW.get());
    }
}