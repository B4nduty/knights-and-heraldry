package banduty.knightsheraldry.datagen;

import banduty.knightsheraldry.KnightsHeraldry;
import banduty.knightsheraldry.items.KHItems;
import banduty.knightsheraldry.items.armor.ArmorFamily;
import banduty.knightsheraldry.items.armor.ArmorVariant;
import banduty.stoneycore.datagen.CraftmanAnvilRecipeJsonBuilder;
import banduty.stoneycore.items.SCItems;
import banduty.stoneycore.data.SCDataComponents;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void buildRecipes(RecipeOutput exporter) {
        // Gambeson Set
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, KHItems.QUILTED_COIF.get())
                .pattern("LLL")
                .pattern("LWL")
                .pattern("S S")
                .define('L', Items.LEATHER)
                .define('W', ItemTags.WOOL)
                .define('S', Items.STRING)
                .unlockedBy(getHasName(Items.LEATHER), has(Items.LEATHER))
                .unlockedBy(getHasName(Items.STRING), has(Items.STRING))
                .unlockedBy("has_wool", has(ItemTags.WOOL))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.QUILTED_COIF.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, KHItems.GAMBESON.get())
                .pattern("L L")
                .pattern("LWL")
                .pattern("LLL")
                .define('L', Items.LEATHER)
                .define('W', ItemTags.WOOL)
                .unlockedBy(getHasName(Items.LEATHER), has(Items.LEATHER))
                .unlockedBy("has_wool", has(ItemTags.WOOL))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.GAMBESON.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, KHItems.GAMBESON_BREECHES.get())
                .pattern("LWL")
                .pattern("L L")
                .pattern("L L")
                .define('L', Items.LEATHER)
                .define('W', ItemTags.WOOL)
                .unlockedBy(getHasName(Items.LEATHER), has(Items.LEATHER))
                .unlockedBy("has_wool", has(ItemTags.WOOL))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.GAMBESON_BREECHES.get())));

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, KHItems.GAMBESON_BOOTS.get())
                .pattern("   ")
                .pattern("SWS")
                .pattern("L L")
                .define('L', Items.LEATHER)
                .define('W', ItemTags.WOOL)
                .define('S', Items.STRING)
                .unlockedBy(getHasName(Items.LEATHER), has(Items.LEATHER))
                .unlockedBy(getHasName(Items.STRING), has(Items.STRING))
                .unlockedBy("has_wool", has(ItemTags.WOOL))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.GAMBESON_BOOTS.get())));

        // Arming Set
        ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, KHItems.ARMING_DOUBLET.get())
                .requires(KHItems.GAMBESON.get())
                .requires(Items.CHAIN, 2)
                .unlockedBy(getHasName(KHItems.GAMBESON.get()), has(KHItems.GAMBESON.get()))
                .unlockedBy(getHasName(Items.CHAIN), has(Items.CHAIN))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.ARMING_DOUBLET.get())));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, KHItems.ARMING_HOSE.get())
                .requires(KHItems.GAMBESON_BREECHES.get())
                .requires(Items.CHAIN, 2)
                .unlockedBy(getHasName(KHItems.GAMBESON_BREECHES.get()), has(KHItems.GAMBESON_BREECHES.get()))
                .unlockedBy(getHasName(Items.CHAIN), has(Items.CHAIN))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.ARMING_HOSE.get())));

        // Plume
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, KHItems.TRI_PLUME.get())
                .requires(KHItems.PLUME.get())
                .requires(KHItems.PLUME.get())
                .requires(KHItems.PLUME.get())
                .unlockedBy(getHasName(KHItems.PLUME.get()), has(KHItems.PLUME.get()))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.TRI_PLUME.get())));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, KHItems.FLUFFY_PLUME.get())
                .requires(KHItems.PLUME.get())
                .requires(KHItems.PLUME.get())
                .requires(KHItems.PLUME.get())
                .requires(KHItems.PLUME.get())
                .requires(KHItems.PLUME.get())
                .unlockedBy(getHasName(KHItems.PLUME.get()), has(KHItems.PLUME.get()))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.FLUFFY_PLUME.get())));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, KHItems.FLUFFY_PLUME.get())
                .requires(KHItems.TRI_PLUME.get())
                .requires(KHItems.PLUME.get())
                .requires(KHItems.PLUME.get())
                .unlockedBy(getHasName(KHItems.TRI_PLUME.get()), has(KHItems.TRI_PLUME.get()))
                .unlockedBy(getHasName(KHItems.PLUME.get()), has(KHItems.PLUME.get()))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.FLUFFY_PLUME.get()) + "_2"));

        // Surcoat
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, KHItems.SURCOAT.get())
                .pattern("WWW")
                .pattern("WLW")
                .pattern("W W")
                .define('L', Items.LEATHER)
                .define('W', ItemTags.WOOL)
                .unlockedBy(getHasName(Items.LEATHER), has(Items.LEATHER))
                .unlockedBy("has_wool", has(ItemTags.WOOL))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.SURCOAT.get())));

        // Surcoat Sleeveless
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, KHItems.SURCOAT_SLEEVELESS.get())
                .pattern("W W")
                .pattern("WLW")
                .pattern("WWW")
                .define('L', Items.LEATHER)
                .define('W', ItemTags.WOOL)
                .unlockedBy(getHasName(Items.LEATHER), has(Items.LEATHER))
                .unlockedBy("has_wool", has(ItemTags.WOOL))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.SURCOAT_SLEEVELESS.get())));

        // Civilian Surcoat
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, KHItems.CIVILIAN_SURCOAT.get())
                .pattern("WWW")
                .pattern("WSW")
                .pattern("W W")
                .define('S', Items.STRING)
                .define('W', ItemTags.WOOL)
                .unlockedBy(getHasName(Items.STRING), has(Items.STRING))
                .unlockedBy("has_wool", has(ItemTags.WOOL))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.CIVILIAN_SURCOAT.get())));

        // Giornea
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, KHItems.GIORNEA.get())
                .pattern("WDW")
                .pattern("WLW")
                .pattern("WGW")
                .define('L', Items.LEATHER)
                .define('D', Items.BROWN_DYE)
                .define('G', Items.GOLD_INGOT)
                .define('W', ItemTags.WOOL)
                .unlockedBy(getHasName(Items.LEATHER), has(Items.LEATHER))
                .unlockedBy(getHasName(Items.BROWN_DYE), has(Items.BROWN_DYE))
                .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                .unlockedBy("has_wool", has(ItemTags.WOOL))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.GIORNEA.get())));

        // Cloak
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, KHItems.CLOAK.get())
                .pattern("WWW")
                .pattern("WLW")
                .pattern("WWW")
                .define('L', Items.LEATHER)
                .define('W', ItemTags.WOOL)
                .unlockedBy(getHasName(Items.LEATHER), has(Items.LEATHER))
                .unlockedBy("has_wool", has(ItemTags.WOOL))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.CLOAK.get())));

        // Torn Cloak
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, KHItems.TORN_CLOAK.get())
                .requires(KHItems.CLOAK.get())
                .requires(Items.SHEARS)
                .unlockedBy(getHasName(KHItems.CLOAK.get()), has(KHItems.CLOAK.get()))
                .unlockedBy(getHasName(Items.SHEARS), has(Items.SHEARS))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.TORN_CLOAK.get())));

        // Hood
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, KHItems.HOOD.get())
                .pattern("WWW")
                .pattern("W W")
                .pattern(" W ")
                .define('W', ItemTags.WOOL)
                .unlockedBy("has_wool", has(ItemTags.WOOL))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.HOOD.get())));

        // Torn Hood
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, KHItems.TORN_HOOD.get())
                .requires(KHItems.HOOD.get())
                .requires(Items.SHEARS)
                .unlockedBy(getHasName(KHItems.HOOD.get()), has(KHItems.HOOD.get()))
                .unlockedBy(getHasName(Items.SHEARS), has(Items.SHEARS))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.TORN_HOOD.get())));

        // Jester Hood
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, KHItems.JESTER_HOOD.get())
                .pattern("FWF")
                .pattern("WLW")
                .pattern(" W ")
                .define('F', Items.FEATHER)
                .define('L', Items.LEATHER)
                .define('W', ItemTags.WOOL)
                .unlockedBy(getHasName(Items.FEATHER), has(Items.FEATHER))
                .unlockedBy(getHasName(Items.LEATHER), has(Items.LEATHER))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.JESTER_HOOD.get())));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, KHItems.JESTER_HOOD.get())
                .requires(KHItems.HOOD.get())
                .requires(Items.FEATHER, 2)
                .requires(Items.LEATHER)
                .unlockedBy(getHasName(KHItems.HOOD.get()), has(KHItems.HOOD.get()))
                .unlockedBy(getHasName(Items.FEATHER), has(Items.FEATHER))
                .unlockedBy(getHasName(Items.LEATHER), has(Items.LEATHER))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, getSimpleRecipeName(KHItems.JESTER_HOOD.get()) + "_2"));

        // Dagger Head
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.DAGGER_HEAD.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_DAGGER.get()));
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.DAGGER.get(), false, finished(new ItemStack(KHItems.DAGGER_HEAD.get())), new ItemStack(Items.STICK));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_DAGGER.get(), false, new ItemStack(KHItems.DAGGER.get()), new ItemStack(Items.GOLD_INGOT));

        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.STILETTO_HEAD.get(), unfinished(new ItemStack(KHItems.DAGGER_HEAD.get())));
        createCraftmanAnvilRecipeO(exporter, 7, 0.25f, KHItems.STILETTO.get(), false, finished(new ItemStack(KHItems.STILETTO_HEAD.get())), new ItemStack(Items.STICK));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_STILETTO.get(), false, new ItemStack(KHItems.STILETTO.get()), new ItemStack(Items.GOLD_INGOT));

        // Sword Head
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.SWORD_HEAD.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_SWORD.get()));
        createCraftmanAnvilRecipeO(exporter, 5, 0.5f, KHItems.SWORD.get(), false, finished(new ItemStack(KHItems.SWORD_HEAD.get())), new ItemStack(Items.STICK));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_SWORD.get(), false, new ItemStack(KHItems.SWORD.get()), new ItemStack(Items.GOLD_INGOT));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_V_SWORD.get(), false, new ItemStack(KHItems.V_SWORD.get()), new ItemStack(Items.GOLD_INGOT));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_ARMING_SWORD.get(), false, new ItemStack(KHItems.ARMING_SWORD.get()), new ItemStack(Items.GOLD_INGOT));
        createWeaponCycle(exporter, 3, 1.0f, KHItems.SWORD.get(), KHItems.V_SWORD.get(), KHItems.ARMING_SWORD.get());
        createWeaponCycle(exporter, 3, 1.0f, KHItems.GILDED_SWORD.get(), KHItems.GILDED_V_SWORD.get(), KHItems.GILDED_ARMING_SWORD.get());
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.GLAIVE.get(), false, finished(new ItemStack(KHItems.SWORD_HEAD.get())), new ItemStack(Items.STICK), new ItemStack(Items.STICK));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_GLAIVE.get(), false, new ItemStack(KHItems.GLAIVE.get()), new ItemStack(Items.GOLD_INGOT));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_CURVED_GLAIVE.get(), false, new ItemStack(KHItems.CURVED_GLAIVE.get()), new ItemStack(Items.GOLD_INGOT));
        createWeaponCycle(exporter, 3, 1.0f, KHItems.GLAIVE.get(), KHItems.CURVED_GLAIVE.get());
        createWeaponCycle(exporter, 3, 1.0f, KHItems.GILDED_GLAIVE.get(), KHItems.GILDED_CURVED_GLAIVE.get());

        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.BASTARD_SWORD.get(), false, new ItemStack(KHItems.SWORD.get()), new ItemStack(SCItems.HOT_IRON.get()));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_BASTARD_SWORD.get(), false, new ItemStack(KHItems.BASTARD_SWORD.get()), new ItemStack(Items.GOLD_INGOT));

        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.FALCHION_HEAD.get(), unfinished(new ItemStack(KHItems.SWORD_HEAD.get())));
        createCraftmanAnvilRecipeO(exporter, 5, 0.5f, KHItems.FALCHION.get(), false, finished(new ItemStack(KHItems.FALCHION_HEAD.get())), new ItemStack(Items.STICK));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_FALCHION.get(), false, new ItemStack(KHItems.FALCHION.get()), new ItemStack(Items.GOLD_INGOT));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_SCIMITAR.get(), false, new ItemStack(KHItems.SCIMITAR.get()), new ItemStack(Items.GOLD_INGOT));
        createWeaponCycle(exporter, 3, 1.0f, KHItems.FALCHION.get(), KHItems.SCIMITAR.get());
        createWeaponCycle(exporter, 3, 1.0f, KHItems.GILDED_FALCHION.get(), KHItems.GILDED_SCIMITAR.get());

        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.RAPIER_HEAD.get(), unfinished(new ItemStack(KHItems.FALCHION_HEAD.get())));
        createCraftmanAnvilRecipeO(exporter, 7, 0.25f, KHItems.RAPIER.get(), false, finished(new ItemStack(KHItems.RAPIER_HEAD.get())), new ItemStack(Items.STICK));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_RAPIER.get(), false, new ItemStack(KHItems.RAPIER.get()), new ItemStack(Items.GOLD_INGOT));

        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.ESTOC.get(), false, new ItemStack(KHItems.RAPIER.get()));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_ESTOC.get(), false, new ItemStack(KHItems.ESTOC.get()), new ItemStack(Items.GOLD_INGOT));

        // Axe Head
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.AXE_HEAD.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_AXE.get()));
        createCraftmanAnvilRecipeO(exporter, 5, 0.5f, KHItems.AXE.get(), false, finished(new ItemStack(KHItems.AXE_HEAD.get())), new ItemStack(Items.STICK));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_AXE.get(), false, new ItemStack(KHItems.AXE.get()), new ItemStack(Items.GOLD_INGOT));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_BROAD_AXE.get(), false, new ItemStack(KHItems.BROAD_AXE.get()), new ItemStack(Items.GOLD_INGOT));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_CROOKED_AXE.get(), false, new ItemStack(KHItems.CROOKED_AXE.get()), new ItemStack(Items.GOLD_INGOT));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_STRAIGHT_CROOKED_AXE.get(), false, new ItemStack(KHItems.STRAIGHT_CROOKED_AXE.get()), new ItemStack(Items.GOLD_INGOT));
        createWeaponCycle(exporter, 3, 1.0f, KHItems.AXE.get(), KHItems.BROAD_AXE.get(), KHItems.CROOKED_AXE.get(), KHItems.STRAIGHT_CROOKED_AXE.get());
        createWeaponCycle(exporter, 3, 1.0f, KHItems.GILDED_AXE.get(), KHItems.GILDED_BROAD_AXE.get(), KHItems.GILDED_CROOKED_AXE.get(), KHItems.GILDED_STRAIGHT_CROOKED_AXE.get());
        createCraftmanAnvilRecipeO(exporter, 5, 0.5f, KHItems.BARDICHE.get(), false, finished(new ItemStack(KHItems.AXE_HEAD.get())), new ItemStack(Items.STICK), new ItemStack(Items.STICK));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_BARDICHE.get(), false, new ItemStack(KHItems.BARDICHE.get()), new ItemStack(Items.GOLD_INGOT));

        // Hammer Head
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.HAMMER_HEAD.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_HAMMER.get()));
        createCraftmanAnvilRecipeO(exporter, 5, 0.5f, KHItems.HAMMER.get(), false, finished(new ItemStack(KHItems.HAMMER_HEAD.get())), new ItemStack(Items.STICK));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_HAMMER.get(), false, new ItemStack(KHItems.HAMMER.get()), new ItemStack(Items.GOLD_INGOT));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_WAR_HAMMER.get(), false, new ItemStack(KHItems.WAR_HAMMER.get()), new ItemStack(Items.GOLD_INGOT));
        createWeaponCycle(exporter, 3, 1.0f, KHItems.HAMMER.get(), KHItems.WAR_HAMMER.get());
        createWeaponCycle(exporter, 3, 1.0f, KHItems.GILDED_HAMMER.get(), KHItems.GILDED_WAR_HAMMER.get());
        createCraftmanAnvilRecipeO(exporter, 7, 0.25f, KHItems.POLEHAMMER.get(), false, finished(new ItemStack(KHItems.HAMMER_HEAD.get())), new ItemStack(Items.STICK), new ItemStack(Items.STICK));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_POLEHAMMER.get(), false, new ItemStack(KHItems.POLEHAMMER.get()), new ItemStack(Items.GOLD_INGOT));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_BEC_DE_CORBIN.get(), false, new ItemStack(KHItems.BEC_DE_CORBIN.get()), new ItemStack(Items.GOLD_INGOT));
        createWeaponCycle(exporter, 3, 1.0f, KHItems.POLEHAMMER.get(), KHItems.BEC_DE_CORBIN.get());
        createWeaponCycle(exporter, 3, 1.0f, KHItems.GILDED_POLEHAMMER.get(), KHItems.GILDED_BEC_DE_CORBIN.get());

        // Mace Head
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.MACE_HEAD.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_MACE.get()));
        createCraftmanAnvilRecipeO(exporter, 5, 0.5f, KHItems.MACE.get(), false, finished(new ItemStack(KHItems.MACE_HEAD.get())), new ItemStack(Items.STICK));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_MACE.get(), false, new ItemStack(KHItems.MACE.get()), new ItemStack(Items.GOLD_INGOT));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_SPIKED_MACE.get(), false, new ItemStack(KHItems.SPIKED_MACE.get()), new ItemStack(Items.GOLD_INGOT));
        createWeaponCycle(exporter, 3, 1.0f, KHItems.MACE.get(), KHItems.SPIKED_MACE.get());
        createWeaponCycle(exporter, 3, 1.0f, KHItems.GILDED_MACE.get(), KHItems.GILDED_SPIKED_MACE.get());
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.FLAIL.get(), false, finished(new ItemStack(KHItems.MACE_HEAD.get())), new ItemStack(Items.STICK), new ItemStack(Items.CHAIN));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_FLAIL.get(), false, new ItemStack(KHItems.FLAIL.get()), new ItemStack(Items.GOLD_INGOT));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_BALL_FLAIL.get(), false, new ItemStack(KHItems.BALL_FLAIL.get()), new ItemStack(Items.GOLD_INGOT));
        createWeaponCycle(exporter, 3, 1.0f, KHItems.FLAIL.get(), KHItems.BALL_FLAIL.get());
        createWeaponCycle(exporter, 3, 1.0f, KHItems.GILDED_FLAIL.get(), KHItems.GILDED_BALL_FLAIL.get());
        createCraftmanAnvilRecipeO(exporter, 7, 0.25f, KHItems.MORNING_STAR.get(), false, finished(new ItemStack(KHItems.MACE_HEAD.get())), new ItemStack(Items.STICK), new ItemStack(Items.STICK));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_MORNING_STAR.get(), false, new ItemStack(KHItems.MORNING_STAR.get()), new ItemStack(Items.GOLD_INGOT));

        // Halberd Head
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.HALBERD_HEAD.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_HALBERD.get()));
        CraftmanAnvilRecipeJsonBuilder.create(new ItemStack(KHItems.HALBERD.get()))
                .hitTimes(5)
                .chance(0.5f)
                .pattern("HSS")
                .defineFinished('H', new ItemStack(KHItems.HALBERD_HEAD.get()))
                .define('S', new ItemStack(Items.STICK))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, "craftmananvil/halberd_1"));
        CraftmanAnvilRecipeJsonBuilder.create(new ItemStack(KHItems.HALBERD.get()))
                .hitTimes(5)
                .chance(0.5f)
                .pattern("SSH")
                .defineFinished('H', new ItemStack(KHItems.HALBERD_HEAD.get()))
                .define('S', new ItemStack(Items.STICK))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, "craftmananvil/halberd_2"));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_HALBERD.get(), false, new ItemStack(KHItems.HALBERD.get()), new ItemStack(Items.GOLD_INGOT));
        CraftmanAnvilRecipeJsonBuilder.create(new ItemStack(KHItems.POLEAXE.get()))
                .hitTimes(5)
                .chance(0.5f)
                .pattern("H  ",
                        " SS")
                .defineFinished('H', new ItemStack(KHItems.HALBERD_HEAD.get()))
                .define('S', new ItemStack(Items.STICK))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, "craftmananvil/poleaxe_1"));
        CraftmanAnvilRecipeJsonBuilder.create(new ItemStack(KHItems.POLEAXE.get()))
                .hitTimes(5)
                .chance(0.5f)
                .pattern("  H",
                        "SS ")
                .defineFinished('H', new ItemStack(KHItems.HALBERD_HEAD.get()))
                .define('S', new ItemStack(Items.STICK))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, "craftmananvil/poleaxe_2"));
        CraftmanAnvilRecipeJsonBuilder.create(new ItemStack(KHItems.POLEAXE.get()))
                .hitTimes(5)
                .chance(0.5f)
                .pattern(" SS",
                        "H  ")
                .defineFinished('H', new ItemStack(KHItems.HALBERD_HEAD.get()))
                .define('S', new ItemStack(Items.STICK))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, "craftmananvil/poleaxe_3"));
        CraftmanAnvilRecipeJsonBuilder.create(new ItemStack(KHItems.POLEAXE.get()))
                .hitTimes(5)
                .chance(0.5f)
                .pattern("SS ",
                        "  H")
                .defineFinished('H', new ItemStack(KHItems.HALBERD_HEAD.get()))
                .define('S', new ItemStack(Items.STICK))
                .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, "craftmananvil/poleaxe_4"));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_POLEAXE.get(), false, new ItemStack(KHItems.POLEAXE.get()), new ItemStack(Items.GOLD_INGOT));

        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.BILLHOOK_HEAD.get(), unfinished(new ItemStack(KHItems.HALBERD_HEAD.get())));
        createCraftmanAnvilRecipeO(exporter, 5, 0.5f, KHItems.BILLHOOK.get(), false, finished(new ItemStack(KHItems.BILLHOOK_HEAD.get())), new ItemStack(Items.STICK), new ItemStack(Items.STICK));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_BILLHOOK.get(), false, new ItemStack(KHItems.BILLHOOK.get()), new ItemStack(Items.GOLD_INGOT));

        // Longsword Head
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.LONGSWORD_HEAD.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_LONGSWORD.get()));
        createCraftmanAnvilRecipeO(exporter, 7, 0.25f, KHItems.LONGSWORD.get(), false, finished(new ItemStack(KHItems.LONGSWORD_HEAD.get())), new ItemStack(Items.STICK));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_LONGSWORD.get(), false, new ItemStack(KHItems.LONGSWORD.get()), new ItemStack(Items.GOLD_INGOT));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_V_LONGSWORD.get(), false, new ItemStack(KHItems.V_LONGSWORD.get()), new ItemStack(Items.GOLD_INGOT));
        createWeaponCycle(exporter, 3, 1.0f, KHItems.LONGSWORD.get(), KHItems.V_LONGSWORD.get());
        createWeaponCycle(exporter, 3, 1.0f, KHItems.GILDED_LONGSWORD.get(), KHItems.GILDED_V_LONGSWORD.get());

        // Greatsword Head
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.GREATSWORD_HEAD.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_GREATSWORD.get()));
        createCraftmanAnvilRecipeO(exporter, 7, 0.25f, KHItems.GREATSWORD.get(), false, finished(new ItemStack(KHItems.GREATSWORD_HEAD.get())), new ItemStack(Items.STICK));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_GREATSWORD.get(), false, new ItemStack(KHItems.GREATSWORD.get()), new ItemStack(Items.GOLD_INGOT, 2));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_CLAYMORE.get(), false, new ItemStack(KHItems.CLAYMORE.get()), new ItemStack(Items.GOLD_INGOT, 2));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_FLAMBERGE.get(), false, new ItemStack(KHItems.FLAMBERGE.get()), new ItemStack(Items.GOLD_INGOT, 2));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_ZWEIHANDER.get(), false, new ItemStack(KHItems.ZWEIHANDER.get()), new ItemStack(Items.GOLD_INGOT, 2));
        createWeaponCycle(exporter, 3, 1.0f, KHItems.GREATSWORD.get(), KHItems.CLAYMORE.get(), KHItems.FLAMBERGE.get(), KHItems.ZWEIHANDER.get());
        createWeaponCycle(exporter, 3, 1.0f, KHItems.GILDED_GREATSWORD.get(), KHItems.GILDED_CLAYMORE.get(), KHItems.GILDED_FLAMBERGE.get(), KHItems.GILDED_ZWEIHANDER.get());

        // Spear Head
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.SPEAR_HEAD.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_SPEAR.get()));
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.SPEAR.get(), false, finished(new ItemStack(KHItems.SPEAR_HEAD.get())), new ItemStack(Items.STICK), new ItemStack(Items.STICK));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_SPEAR.get(), false, new ItemStack(KHItems.SPEAR.get()), new ItemStack(Items.GOLD_INGOT, 2));
        createCraftmanAnvilRecipeO(exporter, 5, 0.5f, KHItems.LANCE.get(), false, finished(new ItemStack(KHItems.SPEAR_HEAD.get())), ItemTags.LOGS);
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_LANCE.get(), false, new ItemStack(KHItems.LANCE.get()), new ItemStack(Items.GOLD_INGOT, 2));
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.PIKE.get(), false, finished(new ItemStack(KHItems.SPEAR_HEAD.get())), ItemTags.LOGS, ItemTags.LOGS);
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_PIKE.get(), false, new ItemStack(KHItems.PIKE.get()), new ItemStack(Items.GOLD_INGOT, 2));
        createCraftmanAnvilRecipeO(exporter, 5, 0.5f, KHItems.WARDART.get(), false, finished(new ItemStack(KHItems.SPEAR_HEAD.get())),
                new ItemStack(Items.STICK), new ItemStack(Items.STICK), new ItemStack(Items.FEATHER), new ItemStack(Items.FEATHER));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_WARDART.get(), false, new ItemStack(KHItems.WARDART.get()), new ItemStack(Items.GOLD_INGOT, 2));

        // Pitchfork Head
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.PITCHFORK_HEAD.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_PITCHFORK.get()));
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.PITCHFORK.get(), false, finished(new ItemStack(KHItems.PITCHFORK_HEAD.get())), new ItemStack(Items.STICK), new ItemStack(Items.STICK));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_PITCHFORK.get(), false, new ItemStack(KHItems.PITCHFORK.get()), new ItemStack(Items.GOLD_INGOT, 2));

        // Heater Shield
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.HEATER_SHIELD.get(), false, new ItemStack(KHItems.MANUSCRIPT_HEATER_SHIELD.get()), ItemTags.LOGS, ItemTags.LOGS);
        createCraftmanAnvilRecipeO(exporter, 5, 0.75f, KHItems.HEATER_SHIELD_REINFORCED.get(), false, new ItemStack(KHItems.HEATER_SHIELD.get()), new ItemStack(Items.IRON_INGOT, 2));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_HEATER_SHIELD_REINFORCED.get(), false, new ItemStack(KHItems.HEATER_SHIELD_REINFORCED.get()), new ItemStack(Items.GOLD_INGOT, 2));

        // Buckler Shield
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.BUCKLER.get(), false, new ItemStack(KHItems.MANUSCRIPT_BUCKLER.get()), ItemTags.LOGS, new ItemStack(Items.GOLD_INGOT));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_BUCKLER.get(), false, new ItemStack(KHItems.BUCKLER.get()), new ItemStack(Items.GOLD_INGOT, 2));
        createCraftmanAnvilRecipeO(exporter, 3, 1.0f, KHItems.GILDED_STUDDED_BUCKLER.get(), false, new ItemStack(KHItems.STUDDED_BUCKLER.get()), new ItemStack(Items.GOLD_INGOT, 2));
        createWeaponCycle(exporter, 3, 1.0f, KHItems.BUCKLER.get(), KHItems.STUDDED_BUCKLER.get());
        createWeaponCycle(exporter, 3, 1.0f, KHItems.GILDED_BUCKLER.get(), KHItems.GILDED_STUDDED_BUCKLER.get());

        // Visor
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.VISOR.get(), new ItemStack(SCItems.HOT_IRON.get()),
                new ItemStack(KHItems.MANUSCRIPT_VISOR.get()), new ItemStack(Items.SAND));

        // Bevor
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.BEVOR.get(), new ItemStack(SCItems.HOT_IRON.get()),
                new ItemStack(KHItems.MANUSCRIPT_BEVOR.get()), new ItemStack(Items.SAND));

        // Falling Buffe
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.FALLING_BUFFE.get(), new ItemStack(SCItems.HOT_IRON.get()),
                new ItemStack(KHItems.MANUSCRIPT_FALLING_BUFFE.get()), new ItemStack(Items.SAND));

        // Barbute Piece
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.BARBUTE_PIECE.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_BARBUTE.get()));
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.BARBUTE.get(), new ItemStack(KHItems.BARBUTE_PIECE.get()), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 5, 0.75f, KHItems.VISORED_BARBUTE.get(), unfinished(new ItemStack(KHItems.BARBUTE.get())), new ItemStack(KHItems.VISOR.get()));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.BARBUTE.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.BARBUTE.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.VISORED_BARBUTE.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.VISORED_BARBUTE.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.BARBUTE.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.BARBUTE.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.VISORED_BARBUTE.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.VISORED_BARBUTE.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Bascinet Piece
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.BASCINET_PIECE.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_BASCINET.get()));
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.BASCINET.get(), new ItemStack(KHItems.BASCINET_PIECE.get()), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 5, 0.75f, KHItems.VISORED_BASCINET.get(), unfinished(new ItemStack(KHItems.BASCINET.get())), new ItemStack(KHItems.VISOR.get()));
        createCraftmanAnvilRecipe(exporter, 7, 0.25f, KHItems.GREAT_BASCINET.get(), unfinished(new ItemStack(KHItems.VISORED_BASCINET.get())), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(Items.SAND));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.BASCINET.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.BASCINET.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.VISORED_BASCINET.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.VISORED_BASCINET.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.GREAT_BASCINET.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.GREAT_BASCINET.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.BASCINET.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.BASCINET.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.VISORED_BASCINET.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.VISORED_BASCINET.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.GREAT_BASCINET.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.GREAT_BASCINET.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Kettle Piece
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.KETTLE_PIECE.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_KETTLE.get()));
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.KETTLE_HELM.get(), new ItemStack(KHItems.KETTLE_PIECE.get()), new ItemStack(Items.SAND));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.KETTLE_HELM.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.KETTLE_HELM.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.KETTLE_HELM.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.KETTLE_HELM.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Nasal Piece
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.NASAL_PIECE.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_NASAL.get()));
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.NASAL_HELM.get(), new ItemStack(KHItems.NASAL_PIECE.get()), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.VIKING_HELM.get(), new ItemStack(KHItems.NASAL_PIECE.get()), new ItemStack(Items.SAND), new ItemStack(SCItems.HOT_IRON.get()));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.NASAL_HELM.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.NASAL_HELM.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.VIKING_HELM.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.VIKING_HELM.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.NASAL_HELM.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.NASAL_HELM.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.VIKING_HELM.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.VIKING_HELM.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Burgonet Piece
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.BURGONET_PIECE.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_BURGONET.get()));
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.BURGONET.get(), new ItemStack(KHItems.BURGONET_PIECE.get()), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 5, 0.5f, KHItems.BURGONET_FALLING_BUFFE.get(), unfinished(new ItemStack(KHItems.BURGONET.get())), new ItemStack(KHItems.FALLING_BUFFE.get()));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.BURGONET.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.BURGONET.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.BURGONET_FALLING_BUFFE.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.BURGONET_FALLING_BUFFE.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.BURGONET.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.BURGONET.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.BURGONET_FALLING_BUFFE.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.BURGONET_FALLING_BUFFE.get())), new ItemStack(Items.HONEYCOMB, 4));

        createCraftmanAnvilRecipe(exporter, 10, 0.25f, KHItems.SAVOYARD.get(), unfinished(new ItemStack(KHItems.BURGONET.get())), new ItemStack(KHItems.VISOR.get()), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.SAVOYARD.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.SAVOYARD.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.SAVOYARD.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.SAVOYARD.get())), new ItemStack(Items.HONEYCOMB, 4));

        createCraftmanAnvilRecipe(exporter, 10, 0.25f, KHItems.CUIRASSIER_HELM.get(), unfinished(new ItemStack(KHItems.BURGONET.get())), new ItemStack(SCItems.HOT_IRON.get(), 2), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.CUIRASSIER_HELM.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.CUIRASSIER_HELM.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.CUIRASSIER_HELM.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.CUIRASSIER_HELM.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Sallet Piece
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.SALLET_PIECE.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_SALLET.get()));
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.VISORLESS_SALLET.get(), new ItemStack(KHItems.SALLET_PIECE.get()), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 5, 0.75f, KHItems.SALLET.get(), unfinished(new ItemStack(KHItems.VISORLESS_SALLET.get())), new ItemStack(KHItems.VISOR.get()));
        createCraftmanAnvilRecipe(exporter, 7, 0.5f, KHItems.SALLET_BEVOR.get(), unfinished(new ItemStack(KHItems.SALLET.get())), new ItemStack(KHItems.BEVOR.get()));
        createCraftmanAnvilRecipe(exporter, 10, 0.25f, KHItems.ARAGONESE_SALLET.get(), unfinished(new ItemStack(KHItems.SALLET_BEVOR.get())), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 5, 0.75f, KHItems.BLACK_SALLET.get(), unfinished(new ItemStack(KHItems.VISORLESS_SALLET.get())), new ItemStack(KHItems.VISOR.get()), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 7, 0.5f, KHItems.BLACK_SALLET_BEVOR.get(), unfinished(new ItemStack(KHItems.BLACK_SALLET.get())), new ItemStack(KHItems.BEVOR.get()));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.VISORLESS_SALLET.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.VISORLESS_SALLET.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.SALLET.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.SALLET.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.SALLET_BEVOR.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.SALLET_BEVOR.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.ARAGONESE_SALLET.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.ARAGONESE_SALLET.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.BLACK_SALLET.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.BLACK_SALLET.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.BLACK_SALLET_BEVOR.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.BLACK_SALLET_BEVOR.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.VISORLESS_SALLET.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.VISORLESS_SALLET.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.SALLET.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.SALLET.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.SALLET_BEVOR.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.SALLET_BEVOR.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.ARAGONESE_SALLET.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.ARAGONESE_SALLET.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.BLACK_SALLET.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.BLACK_SALLET.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.BLACK_SALLET_BEVOR.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.BLACK_SALLET_BEVOR.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Morion Piece
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.MORION_PIECE.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_MORION.get()));
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.MORION.get(), new ItemStack(KHItems.MORION_PIECE.get()), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 5, 0.75f, KHItems.VISORED_MORION.get(), unfinished(new ItemStack(KHItems.MORION.get())), new ItemStack(KHItems.VISOR.get()));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.MORION.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.MORION.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.VISORED_MORION.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.VISORED_MORION.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.MORION.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.MORION.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.VISORED_MORION.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.VISORED_MORION.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Armet Piece
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.ARMET_PIECE.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_ARMET.get()));
        createCraftmanAnvilRecipe(exporter, 5, 0.5f, KHItems.ARMET.get(), new ItemStack(KHItems.ARMET_PIECE.get()), new ItemStack(Items.SAND));
        createWeaponCycle(exporter, 3, 1.0f, KHItems.ARMET.get(), KHItems.ARMET_2.get());
        createCraftmanAnvilRecipe(exporter, 7, 0.25f, KHItems.GREAT_ARMET.get(), unfinished(new ItemStack(KHItems.ARMET.get())), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 7, 0.25f, KHItems.GREAT_ARMET_2.get(), unfinished(new ItemStack(KHItems.ARMET_2.get())), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(Items.SAND));
        createWeaponCycle(exporter, 3, 1.0f, KHItems.GREAT_ARMET.get(), KHItems.GREAT_ARMET_2.get());

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.ARMET.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.ARMET.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.ARMET_2.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.ARMET_2.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createWeaponCycle(exporter, 3, 1.0f, KHItems.ARMET.get(ArmorVariant.GOLDEN).get(), KHItems.ARMET_2.get(ArmorVariant.GOLDEN).get());
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.GREAT_ARMET.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.GREAT_ARMET.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.GREAT_ARMET_2.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.GREAT_ARMET_2.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createWeaponCycle(exporter, 3, 1.0f, KHItems.GREAT_ARMET.get(ArmorVariant.GOLDEN).get(), KHItems.GREAT_ARMET_2.get(ArmorVariant.GOLDEN).get());

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.ARMET.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.ARMET.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.ARMET_2.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.ARMET_2.get())), new ItemStack(Items.HONEYCOMB, 4));
        createWeaponCycle(exporter, 3, 1.0f, KHItems.ARMET.get(ArmorVariant.DARK).get(), KHItems.ARMET_2.get(ArmorVariant.DARK).get());
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.GREAT_ARMET.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.GREAT_ARMET.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.GREAT_ARMET_2.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.GREAT_ARMET_2.get())), new ItemStack(Items.HONEYCOMB, 4));
        createWeaponCycle(exporter, 3, 1.0f, KHItems.GREAT_ARMET.get(ArmorVariant.DARK).get(), KHItems.GREAT_ARMET_2.get(ArmorVariant.DARK).get());

        // Cage Piece
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.CAGE_PIECE.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_CAGE.get()));
        createCraftmanAnvilRecipe(exporter, 5, 0.5f, KHItems.CAGE.get(), new ItemStack(KHItems.CAGE_PIECE.get()), new ItemStack(Items.SAND));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.CAGE.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.CAGE.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.CAGE.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.CAGE.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Great Helmet Piece
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.GREAT_HELMET_PIECE.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_GREAT_HELMET.get()));
        createCraftmanAnvilRecipe(exporter, 5, 0.5f, KHItems.GREAT_HELM.get(), new ItemStack(KHItems.GREAT_HELMET_PIECE.get()), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.GREAT_HELM_2.get(), unfinished(new ItemStack(KHItems.GREAT_HELM.get())), new ItemStack(Items.GOLD_INGOT));
        createCraftmanAnvilRecipe(exporter, 5, 0.5f, KHItems.HOUNDSKULL.get(), new ItemStack(KHItems.GREAT_HELMET_PIECE.get()), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 7, 0.25f, KHItems.GREAT_HOUNDSKUL_BASCINET.get(), unfinished(new ItemStack(KHItems.HOUNDSKULL.get())), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(Items.SAND));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.GREAT_HELM.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.GREAT_HELM.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.GREAT_HELM_2.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.GREAT_HELM_2.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.HOUNDSKULL.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.HOUNDSKULL.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.GREAT_HOUNDSKUL_BASCINET.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.GREAT_HOUNDSKUL_BASCINET.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.GREAT_HELM.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.GREAT_HELM.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.GREAT_HELM_2.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.GREAT_HELM_2.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.HOUNDSKULL.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.HOUNDSKULL.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.GREAT_HOUNDSKUL_BASCINET.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.GREAT_HOUNDSKUL_BASCINET.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Close Helmet Piece
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.CLOSE_HELMET_PIECE.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_CLOSE_HELMET.get()));
        createCraftmanAnvilRecipe(exporter, 5, 0.5f, KHItems.CLOSE_HELM.get(), new ItemStack(KHItems.CLOSE_HELMET_PIECE.get()), new ItemStack(Items.SAND));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.CLOSE_HELM.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.CLOSE_HELM.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.CLOSE_HELM.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.CLOSE_HELM.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Frogmouth Piece
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.FROGMOUTH_PIECE.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_FROGMOUTH.get()));
        createCraftmanAnvilRecipe(exporter, 7, 0.25f, KHItems.FROGMOUTH.get(), new ItemStack(KHItems.FROGMOUTH_PIECE.get()), new ItemStack(Items.SAND));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.FROGMOUTH.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.FROGMOUTH.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.FROGMOUTH.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.FROGMOUTH.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Maximilian Piece
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.MAXIMILIAN_PIECE.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_MAXIMILIAN.get()));
        createCraftmanAnvilRecipe(exporter, 7, 0.25f, KHItems.MAXIMILLIAN_HELMET.get(), new ItemStack(KHItems.MAXIMILIAN_PIECE.get()), new ItemStack(Items.SAND));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.MAXIMILLIAN_HELMET.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.MAXIMILLIAN_HELMET.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.MAXIMILLIAN_HELMET.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.MAXIMILLIAN_HELMET.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Aventail
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.AVENTAIL.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_AVENTAIL.get()), new ItemStack(Items.SAND));

        // Cuirass Piece
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.CUIRASS_PIECE.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_CUIRASS.get()), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 5, 0.5f, KHItems.BRIGANDINE.get(), new ItemStack(KHItems.CUIRASS_PIECE.get()), new ItemStack(Items.LEATHER));
        createCraftmanAnvilRecipe(exporter, 7, 0.25f, KHItems.PLATE_CUIRASS.get(), new ItemStack(KHItems.CUIRASS_PIECE.get()), new ItemStack(SCItems.HOT_IRON.get()));
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.MAXIMILLIAN_CUIRASS.get(), unfinished(new ItemStack(KHItems.PLATE_CUIRASS.get())));
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.XIIII_PLATE_CUIRASS.get(), unfinished(new ItemStack(KHItems.MAXIMILLIAN_CUIRASS.get())));
        createCraftmanAnvilRecipe(exporter, 3, 0.75f, KHItems.XIIII_PLATE_BREASTPLATE.get(), new ItemStack(KHItems.CUIRASS_PIECE.get()));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.BRIGANDINE.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.BRIGANDINE.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.PLATE_CUIRASS.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.PLATE_CUIRASS.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.MAXIMILLIAN_CUIRASS.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.MAXIMILLIAN_CUIRASS.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.XIIII_PLATE_CUIRASS.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.XIIII_PLATE_CUIRASS.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.XIIII_PLATE_BREASTPLATE.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.XIIII_PLATE_BREASTPLATE.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.BRIGANDINE.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.BRIGANDINE.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.PLATE_CUIRASS.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.PLATE_CUIRASS.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.MAXIMILLIAN_CUIRASS.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.MAXIMILLIAN_CUIRASS.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.XIIII_PLATE_CUIRASS.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.XIIII_PLATE_CUIRASS.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.XIIII_PLATE_BREASTPLATE.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.XIIII_PLATE_BREASTPLATE.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Plackart
        createCraftmanAnvilRecipe(exporter, 5, 0.5f, KHItems.PLACKART.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_PLACKART.get()), new ItemStack(Items.SAND));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.PLACKART.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.PLACKART.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.PLACKART.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.PLACKART.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Tassets
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.TASSETS.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_TASSETS.get()), new ItemStack(Items.SAND));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.TASSETS.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.TASSETS.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.TASSETS.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.TASSETS.get())), new ItemStack(Items.HONEYCOMB, 4));

        createCraftmanAnvilRecipe(exporter, 10, 0.25f, KHItems.LONG_TASSETS.get(), unfinished(new ItemStack(KHItems.TASSETS.get())), new ItemStack(SCItems.HOT_IRON.get(), 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.LONG_TASSETS.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.LONG_TASSETS.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.LONG_TASSETS.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.LONG_TASSETS.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Rim Guards
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.RIM_GUARDS.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_RIM_GUARDS.get()), new ItemStack(Items.SAND));

        // Besagews
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.BESAGEWS.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_BESAGEWS.get()), new ItemStack(Items.SAND));

        // Spaulders
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.SPAULDERS_PIECE.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_SPAULDERS.get()), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.MAIL_SPAULDERS.get(), new ItemStack(KHItems.SPAULDERS_PIECE.get()), new ItemStack(Items.CHAIN));
        createCraftmanAnvilRecipe(exporter, 5, 0.5f, KHItems.BRIGANDINE_SPAULDERS.get(), new ItemStack(KHItems.SPAULDERS_PIECE.get()), new ItemStack(Items.LEATHER));
        createCraftmanAnvilRecipe(exporter, 7, 0.25f, KHItems.PLATE_SPAULDERS.get(), new ItemStack(KHItems.SPAULDERS_PIECE.get()), new ItemStack(SCItems.HOT_IRON.get()));
        createCraftmanAnvilRecipe(exporter, 10, 0.25f, KHItems.PAULDRONS.get(), new ItemStack(KHItems.SPAULDERS_PIECE.get()), new ItemStack(SCItems.HOT_IRON.get(), 2));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.MAIL_SPAULDERS.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.MAIL_SPAULDERS.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.BRIGANDINE_SPAULDERS.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.BRIGANDINE_SPAULDERS.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.PLATE_SPAULDERS.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.PLATE_SPAULDERS.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.PAULDRONS.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.PAULDRONS.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.BRIGANDINE_SPAULDERS.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.BRIGANDINE_SPAULDERS.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.PLATE_SPAULDERS.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.PLATE_SPAULDERS.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.PAULDRONS.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.PAULDRONS.get())), new ItemStack(Items.HONEYCOMB, 4));

        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.MAIL_SPAULDERS.get(ArmorVariant.PLAIN, ArmorVariant.BESAGEWS).get(), false, finished(new ItemStack(KHItems.MAIL_SPAULDERS.get())), KHItems.BESAGEWS.get());
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.MAIL_SPAULDERS.get(ArmorVariant.GOLDEN, ArmorVariant.BESAGEWS).get(), false, finished(new ItemStack(KHItems.MAIL_SPAULDERS.get(ArmorVariant.GOLDEN).get())), KHItems.BESAGEWS.get());
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.BRIGANDINE_SPAULDERS.get(ArmorVariant.PLAIN, ArmorVariant.BESAGEWS).get(), false, finished(new ItemStack(KHItems.BRIGANDINE_SPAULDERS.get())), KHItems.BESAGEWS.get());
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.BRIGANDINE_SPAULDERS.get(ArmorVariant.DARK, ArmorVariant.BESAGEWS).get(), false, finished(new ItemStack(KHItems.BRIGANDINE_SPAULDERS.get(ArmorVariant.DARK).get())), KHItems.BESAGEWS.get());
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.BRIGANDINE_SPAULDERS.get(ArmorVariant.GOLDEN, ArmorVariant.BESAGEWS).get(), false, finished(new ItemStack(KHItems.BRIGANDINE_SPAULDERS.get(ArmorVariant.GOLDEN).get())), KHItems.BESAGEWS.get());
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.PLATE_SPAULDERS.get(ArmorVariant.PLAIN, ArmorVariant.BESAGEWS).get(), false, finished(new ItemStack(KHItems.PLATE_SPAULDERS.get())), KHItems.BESAGEWS.get());
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.PLATE_SPAULDERS.get(ArmorVariant.DARK, ArmorVariant.BESAGEWS).get(), false, finished(new ItemStack(KHItems.PLATE_SPAULDERS.get(ArmorVariant.DARK).get())), KHItems.BESAGEWS.get());
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.PLATE_SPAULDERS.get(ArmorVariant.GOLDEN, ArmorVariant.BESAGEWS).get(), false, finished(new ItemStack(KHItems.PLATE_SPAULDERS.get(ArmorVariant.GOLDEN).get())), KHItems.BESAGEWS.get());

        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.PAULDRONS.get(ArmorVariant.PLAIN, ArmorVariant.BESAGEWS).get(), false, finished(new ItemStack(KHItems.PAULDRONS.get())), KHItems.BESAGEWS.get());
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.PAULDRONS.get(ArmorVariant.DARK, ArmorVariant.BESAGEWS).get(), false, finished(new ItemStack(KHItems.PAULDRONS.get(ArmorVariant.DARK).get())), KHItems.BESAGEWS.get());
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.PAULDRONS.get(ArmorVariant.GOLDEN, ArmorVariant.BESAGEWS).get(), false, finished(new ItemStack(KHItems.PAULDRONS.get(ArmorVariant.GOLDEN).get())), KHItems.BESAGEWS.get());

        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.PAULDRONS.get(ArmorVariant.PLAIN, ArmorVariant.RIMMED).get(), false, finished(new ItemStack(KHItems.PAULDRONS.get())), KHItems.RIM_GUARDS.get());
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.PAULDRONS.get(ArmorVariant.DARK, ArmorVariant.RIMMED).get(), false, finished(new ItemStack(KHItems.PAULDRONS.get(ArmorVariant.DARK).get())), KHItems.RIM_GUARDS.get());
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.PAULDRONS.get(ArmorVariant.GOLDEN, ArmorVariant.RIMMED).get(), false, finished(new ItemStack(KHItems.PAULDRONS.get(ArmorVariant.GOLDEN).get())), KHItems.RIM_GUARDS.get());

        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.PAULDRONS.get(ArmorVariant.PLAIN, ArmorVariant.BESAGEWS, ArmorVariant.RIMMED).get(), false, finished(new ItemStack(KHItems.PAULDRONS.get())), KHItems.BESAGEWS.get(), KHItems.RIM_GUARDS.get());
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.PAULDRONS.get(ArmorVariant.DARK, ArmorVariant.BESAGEWS, ArmorVariant.RIMMED).get(), false, finished(new ItemStack(KHItems.PAULDRONS.get(ArmorVariant.DARK).get())), KHItems.BESAGEWS.get(), KHItems.RIM_GUARDS.get());
        createCraftmanAnvilRecipeO(exporter, 3, 0.9f, KHItems.PAULDRONS.get(ArmorVariant.GOLDEN, ArmorVariant.BESAGEWS, ArmorVariant.RIMMED).get(), false, finished(new ItemStack(KHItems.PAULDRONS.get(ArmorVariant.GOLDEN).get())), KHItems.BESAGEWS.get(), KHItems.RIM_GUARDS.get());

        createCraftmanAnvilRecipeIgnited(exporter, 3, 0.9f, KHItems.PAULDRONS.get(ArmorVariant.PLAIN, ArmorVariant.BESAGEWS, ArmorVariant.RIMMED).get(), false, "craftmananvil/pauldrons_besagews_rimmed_add_rim_guards", finished(new ItemStack(KHItems.PAULDRONS.get(ArmorVariant.PLAIN, ArmorVariant.BESAGEWS).get())), KHItems.RIM_GUARDS.get());
        createCraftmanAnvilRecipeIgnited(exporter, 3, 0.9f, KHItems.PAULDRONS.get(ArmorVariant.DARK, ArmorVariant.BESAGEWS, ArmorVariant.RIMMED).get(), false, "darcraftmananvil/dark_pauldrons_besagews_rimmed_add_rim_guards", finished(new ItemStack(KHItems.PAULDRONS.get(ArmorVariant.DARK, ArmorVariant.BESAGEWS).get())), KHItems.RIM_GUARDS.get());
        createCraftmanAnvilRecipeIgnited(exporter, 3, 0.9f, KHItems.PAULDRONS.get(ArmorVariant.GOLDEN, ArmorVariant.BESAGEWS, ArmorVariant.RIMMED).get(), false, "craftmananvil/golden_pauldrons_besagews_rimmed_add_rim_guards", finished(new ItemStack(KHItems.PAULDRONS.get(ArmorVariant.GOLDEN, ArmorVariant.BESAGEWS).get())), KHItems.RIM_GUARDS.get());

        createCraftmanAnvilRecipeIgnited(exporter, 3, 0.9f, KHItems.PAULDRONS.get(ArmorVariant.PLAIN, ArmorVariant.BESAGEWS, ArmorVariant.RIMMED).get(), false, "craftmananvil/pauldrons_besagews_rimmed_add_besagews", finished(new ItemStack(KHItems.PAULDRONS.get(ArmorVariant.PLAIN, ArmorVariant.RIMMED).get())), KHItems.BESAGEWS.get());
        createCraftmanAnvilRecipeIgnited(exporter, 3, 0.9f, KHItems.PAULDRONS.get(ArmorVariant.DARK, ArmorVariant.BESAGEWS, ArmorVariant.RIMMED).get(), false, "craftmananvil/dark_pauldrons_besagews_rimmed_add_besagews", finished(new ItemStack(KHItems.PAULDRONS.get(ArmorVariant.DARK, ArmorVariant.RIMMED).get())), KHItems.BESAGEWS.get());
        createCraftmanAnvilRecipeIgnited(exporter, 3, 0.9f, KHItems.PAULDRONS.get(ArmorVariant.GOLDEN, ArmorVariant.BESAGEWS, ArmorVariant.RIMMED).get(), false, "craftmananvil/golden_pauldrons_besagews_rimmed_add_besagews", finished(new ItemStack(KHItems.PAULDRONS.get(ArmorVariant.GOLDEN, ArmorVariant.RIMMED).get())), KHItems.BESAGEWS.get());

        // Harness Piece
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.HARNESS_PIECE.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_HARNESS.get()));
        createCraftmanAnvilRecipe(exporter, 5, 0.5f, KHItems.GAUNTLET.get(), new ItemStack(KHItems.HARNESS_PIECE.get()), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 5, 0.5f, KHItems.BRIGANDINE_HARNESS.get(), unfinished(new ItemStack(KHItems.GAUNTLET.get())), new ItemStack(Items.LEATHER), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 7, 0.25f, KHItems.PLATE_HARNESS.get(), unfinished(new ItemStack(KHItems.GAUNTLET.get())), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(Items.SAND));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.GAUNTLET.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.GAUNTLET.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.BRIGANDINE_HARNESS.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.BRIGANDINE_HARNESS.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.PLATE_HARNESS.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.PLATE_HARNESS.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.GAUNTLET.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.GAUNTLET.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.BRIGANDINE_HARNESS.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.BRIGANDINE_HARNESS.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.PLATE_HARNESS.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.PLATE_HARNESS.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Cuisses
        createCraftmanAnvilRecipe(exporter, 3, 0.75f, KHItems.BRIGANDINE_CUISSES.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_CUISSES.get()), new ItemStack(Items.LEATHER), new ItemStack(Items.SAND));
        createCraftmanAnvilRecipe(exporter, 5, 0.5f, KHItems.PLATE_CUISSES.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_CUISSES.get()), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(Items.SAND));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.BRIGANDINE_CUISSES.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.BRIGANDINE_CUISSES.get())), new ItemStack(Items.GOLD_INGOT, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.PLATE_CUISSES.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.PLATE_CUISSES.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.BRIGANDINE_CUISSES.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.BRIGANDINE_CUISSES.get())), new ItemStack(Items.HONEYCOMB, 4));
        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.PLATE_CUISSES.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.PLATE_CUISSES.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Greaves
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.GREAVES.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_GREAVES.get()), new ItemStack(Items.SAND));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.GREAVES.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.GREAVES.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.GREAVES.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.GREAVES.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Sabatons
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.SABATONS.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_SABATONS.get()), new ItemStack(Items.SAND));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.SABATONS.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.SABATONS.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.SABATONS.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.SABATONS.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Barding
        createCraftmanAnvilRecipe(exporter, 9, 0.25f, KHItems.HORSE_BARDING.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_BARDING.get()), new ItemStack(Items.SAND));

        createCraftmanAnvilRecipe(exporter, 7, 0.7f, KHItems.HORSE_BARDING.get(ArmorVariant.GOLDEN).get(), unfinished(new ItemStack(KHItems.HORSE_BARDING.get())), new ItemStack(Items.GOLD_INGOT, 4));

        createCraftmanAnvilRecipe(exporter, 7, 0.85f, KHItems.HORSE_BARDING.get(ArmorVariant.DARK).get(), unfinished(new ItemStack(KHItems.HORSE_BARDING.get())), new ItemStack(Items.HONEYCOMB, 4));

        // Swallowtail
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.SWALLOWTAIL_ARROW.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_SWALLOWTAIL.get()), new ItemStack(Items.SAND), new ItemStack(Items.FEATHER), new ItemStack(Items.STICK));

        // Bodkin
        createCraftmanAnvilRecipe(exporter, 5, 0.5f, KHItems.BODKIN_ARROW.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_BODKIN.get()), new ItemStack(Items.SAND), new ItemStack(Items.FEATHER), new ItemStack(Items.STICK));

        // Broadhead
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.BROADHEAD_ARROW.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_BROADHEAD.get()), new ItemStack(Items.SAND), new ItemStack(Items.FEATHER), new ItemStack(Items.STICK));

        // Cloth
        createCraftmanAnvilRecipe(exporter, 3, 0.9f, KHItems.CLOTH_ARROW.get(), new ItemStack(SCItems.HOT_IRON.get()), new ItemStack(KHItems.MANUSCRIPT_CLOTH.get()), new ItemStack(Items.SAND), new ItemStack(Items.FEATHER), new ItemStack(Items.STICK), ItemTags.WOOL);

        // Helmet Decoration
        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.PLUME.get(), new ItemStack(Items.FEATHER));
        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.TORSE.get(), new ItemStack(Items.LEATHER, 2), new ItemStack(Items.STRING, 4));

        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.TEUTONIC_SNAKES.get(), new ItemStack(SCItems.HOT_IRON.get(), 2), new ItemStack(Items.GOLD_INGOT, 2));
        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.TEUTONIC_BLACK_SNAKES.get(), unfinished(new ItemStack(KHItems.TEUTONIC_SNAKES.get())), new ItemStack(Items.BLACK_DYE, 2));

        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.GOLD_HORNS.get(), unfinished(new ItemStack(KHItems.TEUTONIC_SNAKES.get())));
        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.BLACK_HORNS.get(), unfinished(new ItemStack(KHItems.GOLD_HORNS.get())), new ItemStack(Items.BLACK_DYE, 2));

        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.TEUTONIC_GOLD_WINGS.get(), unfinished(new ItemStack(KHItems.GOLD_HORNS.get())));
        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.TEUTONIC_BLACK_WINGS.get(), unfinished(new ItemStack(KHItems.TEUTONIC_GOLD_WINGS.get())), new ItemStack(Items.BLACK_DYE, 2), new ItemStack(Items.FEATHER, 2));
        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.TEUTONIC_WINGS_SHARP_ENDS.get(), unfinished(new ItemStack(KHItems.TEUTONIC_BLACK_WINGS.get())), new ItemStack(SCItems.HOT_IRON.get()));
        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.TEUTONIC_WINGS_BALL_ENDS.get(), unfinished(new ItemStack(KHItems.TEUTONIC_WINGS_SHARP_ENDS.get())), new ItemStack(Items.GOLD_INGOT));

        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.DRAGON.get(), unfinished(new ItemStack(KHItems.TEUTONIC_GOLD_WINGS.get())));

        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.LION.get(), unfinished(new ItemStack(KHItems.DRAGON.get())));

        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.SNAKE.get(), unfinished(new ItemStack(KHItems.LION.get())));

        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.UNICORN.get(), unfinished(new ItemStack(KHItems.SNAKE.get())));

        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.STAG.get(), unfinished(new ItemStack(KHItems.UNICORN.get())));

        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.BOAR.get(), unfinished(new ItemStack(KHItems.STAG.get())));

        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.EAGLE.get(), unfinished(new ItemStack(KHItems.BOAR.get())));

        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.PEGASUS.get(), unfinished(new ItemStack(KHItems.EAGLE.get())));

        // Chaperon
        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.CHAPERON.get(), itemTagWC(ItemTags.WOOL, 5));
        createCraftmanAnvilRecipe(exporter, 3, 1.0f, KHItems.GILDED_CHAPERON.get(), new ItemStack(KHItems.CHAPERON.get()), new ItemStack(Items.GOLD_INGOT));

        // Manuscripts
        // Weapons
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_DAGGER.get(),
                KHItems.DAGGER_HEAD.get(), KHItems.DAGGER.get(), KHItems.GILDED_DAGGER.get(),
                KHItems.STILETTO_HEAD.get(), KHItems.STILETTO.get(), KHItems.GILDED_STILETTO.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_SWORD.get(),
                KHItems.SWORD_HEAD.get(), KHItems.SWORD.get(), KHItems.GILDED_SWORD.get(),
                KHItems.V_SWORD.get(), KHItems.GILDED_V_SWORD.get(), KHItems.ARMING_SWORD.get(), KHItems.GILDED_ARMING_SWORD.get(),
                KHItems.GLAIVE.get(), KHItems.GILDED_GLAIVE.get(), KHItems.CURVED_GLAIVE.get(), KHItems.GILDED_CURVED_GLAIVE.get(),
                KHItems.BASTARD_SWORD.get(), KHItems.GILDED_BASTARD_SWORD.get(),
                KHItems.FALCHION_HEAD.get(), KHItems.FALCHION.get(), KHItems.GILDED_FALCHION.get(),
                KHItems.SCIMITAR.get(), KHItems.GILDED_SCIMITAR.get(),
                KHItems.RAPIER_HEAD.get(), KHItems.RAPIER.get(), KHItems.GILDED_RAPIER.get(),
                KHItems.ESTOC.get(), KHItems.GILDED_ESTOC.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_AXE.get(),
                KHItems.AXE_HEAD.get(), KHItems.AXE.get(), KHItems.GILDED_AXE.get(),
                KHItems.BROAD_AXE.get(), KHItems.GILDED_BROAD_AXE.get(),
                KHItems.CROOKED_AXE.get(), KHItems.GILDED_CROOKED_AXE.get(),
                KHItems.STRAIGHT_CROOKED_AXE.get(), KHItems.GILDED_STRAIGHT_CROOKED_AXE.get(),
                KHItems.BARDICHE.get(), KHItems.GILDED_BARDICHE.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_HAMMER.get(),
                KHItems.HAMMER_HEAD.get(), KHItems.HAMMER.get(), KHItems.GILDED_HAMMER.get(),
                KHItems.WAR_HAMMER.get(), KHItems.GILDED_WAR_HAMMER.get(),
                KHItems.POLEHAMMER.get(), KHItems.GILDED_POLEHAMMER.get(),
                KHItems.BEC_DE_CORBIN.get(), KHItems.GILDED_BEC_DE_CORBIN.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_MACE.get(),
                KHItems.MACE_HEAD.get(), KHItems.MACE.get(), KHItems.GILDED_MACE.get(),
                KHItems.SPIKED_MACE.get(), KHItems.GILDED_SPIKED_MACE.get(),
                KHItems.FLAIL.get(), KHItems.GILDED_FLAIL.get(), KHItems.BALL_FLAIL.get(), KHItems.GILDED_BALL_FLAIL.get(),
                KHItems.MORNING_STAR.get(), KHItems.GILDED_MORNING_STAR.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_HALBERD.get(),
                KHItems.HALBERD_HEAD.get(), KHItems.HALBERD.get(), KHItems.GILDED_HALBERD.get(),
                KHItems.POLEAXE.get(), KHItems.GILDED_POLEAXE.get(),
                KHItems.BILLHOOK_HEAD.get(), KHItems.BILLHOOK.get(), KHItems.GILDED_BILLHOOK.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_LONGSWORD.get(),
                KHItems.LONGSWORD_HEAD.get(), KHItems.LONGSWORD.get(), KHItems.GILDED_LONGSWORD.get(),
                KHItems.V_LONGSWORD.get(), KHItems.GILDED_V_LONGSWORD.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_GREATSWORD.get(),
                KHItems.GREATSWORD_HEAD.get(), KHItems.GREATSWORD.get(), KHItems.GILDED_GREATSWORD.get(),
                KHItems.CLAYMORE.get(), KHItems.GILDED_CLAYMORE.get(),
                KHItems.FLAMBERGE.get(), KHItems.GILDED_FLAMBERGE.get(),
                KHItems.ZWEIHANDER.get(), KHItems.GILDED_ZWEIHANDER.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_SPEAR.get(),
                KHItems.SPEAR_HEAD.get(), KHItems.SPEAR.get(), KHItems.GILDED_SPEAR.get(),
                KHItems.LANCE.get(), KHItems.GILDED_LANCE.get(),
                KHItems.PIKE.get(), KHItems.GILDED_PIKE.get(),
                KHItems.WARDART.get(), KHItems.GILDED_WARDART.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_PITCHFORK.get(),
                KHItems.PITCHFORK_HEAD.get(), KHItems.PITCHFORK.get(), KHItems.GILDED_PITCHFORK.get());

        // Shields
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_HEATER_SHIELD.get(),
                KHItems.HEATER_SHIELD.get(), KHItems.HEATER_SHIELD_REINFORCED.get(), KHItems.GILDED_HEATER_SHIELD_REINFORCED.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_BUCKLER.get(),
                KHItems.BUCKLER.get(), KHItems.GILDED_BUCKLER.get(), KHItems.STUDDED_BUCKLER.get(), KHItems.GILDED_STUDDED_BUCKLER.get());

        // Helmets
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_BARBUTE.get(),
                KHItems.BARBUTE_PIECE.get(), KHItems.BARBUTE, KHItems.VISORED_BARBUTE);
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_BASCINET.get(),
                KHItems.BASCINET_PIECE.get(), KHItems.BASCINET, KHItems.VISORED_BASCINET, KHItems.GREAT_BASCINET);
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_KETTLE.get(),
                KHItems.KETTLE_PIECE.get(), KHItems.KETTLE_HELM);
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_NASAL.get(),
                KHItems.NASAL_PIECE.get(), KHItems.NASAL_HELM, KHItems.VIKING_HELM);
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_BURGONET.get(),
                KHItems.BURGONET_PIECE.get(), KHItems.BURGONET, KHItems.BURGONET_FALLING_BUFFE, KHItems.SAVOYARD, KHItems.CUIRASSIER_HELM);
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_SALLET.get(),
                KHItems.SALLET_PIECE.get(), KHItems.VISORLESS_SALLET, KHItems.SALLET, KHItems.SALLET_BEVOR,
                KHItems.ARAGONESE_SALLET, KHItems.BLACK_SALLET, KHItems.BLACK_SALLET_BEVOR);
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_MORION.get(),
                KHItems.MORION_PIECE.get(), KHItems.MORION, KHItems.VISORED_MORION);
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_ARMET.get(),
                KHItems.ARMET_PIECE.get(), KHItems.ARMET, KHItems.ARMET_2, KHItems.GREAT_ARMET, KHItems.GREAT_ARMET_2);
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_CAGE.get(),
                KHItems.CAGE_PIECE.get(), KHItems.CAGE);
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_GREAT_HELMET.get(),
                KHItems.GREAT_HELMET_PIECE.get(), KHItems.GREAT_HELM, KHItems.GREAT_HELM_2, KHItems.HOUNDSKULL, KHItems.GREAT_HOUNDSKUL_BASCINET);
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_CLOSE_HELMET.get(),
                KHItems.CLOSE_HELMET_PIECE.get(), KHItems.CLOSE_HELM);
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_FROGMOUTH.get(),
                KHItems.FROGMOUTH_PIECE.get(), KHItems.FROGMOUTH);
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_MAXIMILIAN.get(),
                KHItems.MAXIMILIAN_PIECE.get(), KHItems.MAXIMILLIAN_HELMET);

        // Helmet
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_VISOR.get(), KHItems.VISOR.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_FALLING_BUFFE.get(), KHItems.FALLING_BUFFE.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_BEVOR.get(), KHItems.BEVOR.get());

        // Body armor
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_AVENTAIL.get(), KHItems.AVENTAIL.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_CUIRASS.get(),
                KHItems.CUIRASS_PIECE.get(), KHItems.BRIGANDINE, KHItems.PLATE_CUIRASS, KHItems.MAXIMILLIAN_CUIRASS,
                KHItems.XIIII_PLATE_CUIRASS, KHItems.XIIII_PLATE_BREASTPLATE);
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_PLACKART.get(), KHItems.PLACKART);
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_TASSETS.get(), KHItems.TASSETS, KHItems.LONG_TASSETS);
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_RIM_GUARDS.get(), KHItems.RIM_GUARDS.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_BESAGEWS.get(), KHItems.BESAGEWS.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_SPAULDERS.get(),
                KHItems.SPAULDERS_PIECE.get(), KHItems.MAIL_SPAULDERS, KHItems.BRIGANDINE_SPAULDERS, KHItems.PLATE_SPAULDERS, KHItems.PAULDRONS);
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_HARNESS.get(),
                KHItems.HARNESS_PIECE.get(), KHItems.GAUNTLET, KHItems.BRIGANDINE_HARNESS, KHItems.PLATE_HARNESS);

        // Leg armor
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_CUISSES.get(), KHItems.BRIGANDINE_CUISSES, KHItems.PLATE_CUISSES);
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_GREAVES.get(), KHItems.GREAVES);

        // Feet armor
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_SABATONS.get(), KHItems.SABATONS);

        // Barding
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_BARDING.get(), KHItems.HORSE_BARDING);

        // Arrows
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_SWALLOWTAIL.get(), KHItems.SWALLOWTAIL_ARROW.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_BODKIN.get(), KHItems.BODKIN_ARROW.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_BROADHEAD.get(), KHItems.BROADHEAD_ARROW.get());
        createManuscriptRecipes(exporter, KHItems.MANUSCRIPT_CLOTH.get(), KHItems.CLOTH_ARROW.get());
    }

    private record Unfinished(ItemStack stack) {
    }

    private static Unfinished unfinished(ItemStack stack) {
        return new Unfinished(stack);
    }

    private record Finished(ItemStack stack) {
    }

    private static Finished finished(ItemStack stack) {
        return new Finished(stack);
    }

    private record ItemTagWC(TagKey<Item> tagKey, int count) {
    }

    private static ItemTagWC itemTagWC(TagKey<Item> tagKey, int count) {
        return new ItemTagWC(tagKey, count);
    }

    private void createCraftmanAnvilRecipe(RecipeOutput exporter, int hitTime, float chance, Item output, Object... requiress) {
        createCraftmanAnvilRecipeIgnited(exporter, hitTime, chance, output, true, "", requiress);
    }

    private void createCraftmanAnvilRecipeO(RecipeOutput exporter, int hitTime, float chance, Item output, boolean outputIgnited, Object... requiress) {
        createCraftmanAnvilRecipeIgnited(exporter, hitTime, chance, output, outputIgnited, "", requiress);
    }

    private void createCraftmanAnvilRecipeIgnited(RecipeOutput exporter, int hitTime, float chance, Item output, boolean outputIgnited, String path, Object... requiress) {
        ItemStack resultStack = new ItemStack(output);
        if (outputIgnited) {
            resultStack.set(SCDataComponents.IGNITED.get(), true);

            if (path.isEmpty()) path = "craftmananvil/" + BuiltInRegistries.ITEM.getKey(output).getPath();

            float experience = Math.round(hitTime / (chance * 10) * 10f) / 10f;

            StackCookingRecipeBuilder.campfire(
                            Ingredient.of(output),
                            RecipeCategory.COMBAT,
                            resultStack,
                            experience,
                            hitTime * 90
                    ).unlockedBy(getHasName(output), has(output))
                    .save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, path + "_campfire"));
        }

        CraftmanAnvilRecipeJsonBuilder builder = CraftmanAnvilRecipeJsonBuilder.create(resultStack)
                .hitTimes(hitTime)
                .chance(chance);

        for (Object requires : requiress) {
            if (requires instanceof Unfinished(ItemStack itemStack)) {
                int count = itemStack.getCount();
                for (int i = 0; i < count; i++) {
                    ItemStack singleStack = itemStack.copy();
                    singleStack.setCount(1);
                    builder.requiresUnfinished(singleStack);
                }
            } else if (requires instanceof Finished(ItemStack itemStack)) {
                int count = itemStack.getCount();
                for (int i = 0; i < count; i++) {
                    ItemStack singleStack = itemStack.copy();
                    singleStack.setCount(1);
                    builder.requiresFinished(singleStack);
                }
            } else if (requires instanceof ItemStack itemStack) {
                int count = itemStack.getCount();
                for (int i = 0; i < count; i++) {
                    ItemStack singleStack = itemStack.copy();
                    singleStack.setCount(1);
                    builder.requires(singleStack);
                }
            } else if (requires instanceof ItemTagWC(TagKey<Item> itemTag, int count)) {
                builder.requires(itemTag, count);
            } else if (requires instanceof Item item) {
                builder.requires(new ItemStack(item));
            } else if (requires instanceof TagKey) {
                @SuppressWarnings("unchecked")
                TagKey<Item> itemTag = (TagKey<Item>) requires;
                builder.requires(itemTag, 1);
            } else {
                System.out.println("Unhandled type: " + requires.getClass().getName());
            }
        }

        if (path.isEmpty()) path = "craftmananvil/" + BuiltInRegistries.ITEM.getKey(output).getPath();

        builder.save(exporter, ResourceLocation.fromNamespaceAndPath(KnightsHeraldry.MOD_ID, path));
    }

    private void createManuscriptRecipes(RecipeOutput exporter, Item manuscript, Object... sources) {
        String manuscriptName = BuiltInRegistries.ITEM.getKey(manuscript).getPath();
        Set<Item> seen = new LinkedHashSet<>();

        for (Object source : sources) {
            if (source instanceof ArmorFamily family) {
                for (Supplier<Item> variant : family.list()) seen.add(variant.get());
            } else if (source instanceof Item item) {
                seen.add(item);
            } else {
                throw new IllegalArgumentException("Unsupported manuscript source: " + source);
            }
        }

        for (Item item : seen) {
            String itemName = BuiltInRegistries.ITEM.getKey(item).getPath();
            Object ingredient = itemName.endsWith("_head") ? finished(new ItemStack(item)) : new ItemStack(item);

            createCraftmanAnvilRecipeIgnited(exporter, 10, 1.0f, manuscript, false,
                    "craftmananvil/" + manuscriptName + "_from_" + itemName,
                    ingredient, new ItemStack(Items.SAND), new ItemStack(Items.PAPER));
        }
    }

    private void createWeaponCycle(RecipeOutput exporter, int hitTime, float chance, Item... weapons) {
        for (int i = 0; i < weapons.length; i++) {
            Item current = weapons[i];
            Item next = weapons[(i + 1) % weapons.length];

            String path = "upgrade_" + BuiltInRegistries.ITEM.getKey(current).getPath() + "_to_" + BuiltInRegistries.ITEM.getKey(next).getPath();

            createCraftmanAnvilRecipeIgnited(exporter, hitTime, chance, next, false, path, current);
        }
    }
}