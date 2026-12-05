package net.exutic.evilfrenchmen.entity;

import net.exutic.evilfrenchmen.EvilFrenchmen;
import net.exutic.evilfrenchmen.entity.custom.FrenchmanEntity;
import net.exutic.evilfrenchmen.entity.custom.HaussmannEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static final ResourceKey<EntityType<?>> FRENCHMAN_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(EvilFrenchmen.MOD_ID, "frenchman"));
    public static final ResourceKey<EntityType<?>> HAUSSMANN_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(EvilFrenchmen.MOD_ID, "haussmann"));

    public static final EntityType<FrenchmanEntity> FRENCHMAN = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(EvilFrenchmen.MOD_ID, "frenchman"),
            EntityType.Builder.of(FrenchmanEntity::new, MobCategory.CREATURE).sized(1f, 2f).build(FRENCHMAN_KEY));
    public static final EntityType<HaussmannEntity> HAUSSMANN = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(EvilFrenchmen.MOD_ID, "haussmann"),
            EntityType.Builder.of(HaussmannEntity::new, MobCategory.CREATURE).sized(1f, 2f).build(HAUSSMANN_KEY));

    public static void registerModEntities() {
        EvilFrenchmen.LOGGER.info("Registering mod entities for " + EvilFrenchmen.MOD_ID);
    }
}
