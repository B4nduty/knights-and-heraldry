package banduty.knightsheraldry;

import banduty.knightsheraldry.datagen.*;
import banduty.stoneycore.datagen.MobGearDataProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class KnightsHeraldryFabricDatagen implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(ModRecipeProvider::new);
        pack.addProvider(ModItemTagProvider::new);
        pack.addProvider(ModModelProvider::new);
        pack.addProvider((FabricDataGenerator.Pack.Factory<KHAttachmentDefinitionsProvider>) KHAttachmentDefinitionsProvider::new);
        pack.addProvider((FabricDataGenerator.Pack.Factory<KHArmorDefinitionsProvider>) KHArmorDefinitionsProvider::new);
        pack.addProvider((FabricDataGenerator.Pack.Factory<KHWeaponDefinitionsProvider>) KHWeaponDefinitionsProvider::new);
        pack.addProvider((FabricDataGenerator.Pack.Factory<MobGearDataProvider>) KHMobGearProvider::new);
    }
}
