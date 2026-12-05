package net.exutic.evilfrenchmen;

import net.exutic.evilfrenchmen.block.ModBlocks;
import net.exutic.evilfrenchmen.entity.ModEntities;
import net.exutic.evilfrenchmen.entity.custom.FrenchmanEntity;
import net.exutic.evilfrenchmen.entity.custom.HaussmannEntity;
import net.exutic.evilfrenchmen.item.ModItems;
import net.exutic.evilfrenchmen.tabs.EvilFrenchmenTabs;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EvilFrenchmen implements ModInitializer {
	public static final String MOD_ID = "evil-frenchmen";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		EvilFrenchmenTabs.registerTabs();
		ModEntities.registerModEntities();
		ModBlocks.RegisterModBlocks();

		FabricDefaultAttributeRegistry.register(ModEntities.FRENCHMAN, FrenchmanEntity.createAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.HAUSSMANN, HaussmannEntity.createAttributes());
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
