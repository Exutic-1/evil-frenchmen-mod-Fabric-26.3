package net.exutic.evilfrenchmen;

import net.exutic.evilfrenchmen.datagen.ModBlockLootTableProvider;
import net.exutic.evilfrenchmen.datagen.ModBlockTagsProvider;
import net.exutic.evilfrenchmen.datagen.ModModelProvider;
import net.exutic.evilfrenchmen.datagen.ModRecipeProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class EvilFrenchmenDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        var pack = fabricDataGenerator.createPack();

		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModRecipeProvider::new);
		pack.addProvider(ModBlockTagsProvider::new);
		pack.addProvider(ModBlockLootTableProvider::new);
	}
}
