package net.exutic.evilfrenchmen.item;

import net.exutic.evilfrenchmen.EvilFrenchmen;
import net.exutic.evilfrenchmen.entity.ModEntities;
import net.exutic.evilfrenchmen.food.ModFoods;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTabOutput;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.SpawnEggItem;

import java.util.function.Function;

public class ModItems {
    public static final Item GUM = registerItem("gum", Item::new);
    public static final Item POO = registerItem("poo", Item::new);
    public static final Item BROKEN_BOTTLE = registerItem("broken_bottle", Item::new);
    public static final Item DOUGH = registerItem("dough", Item::new);
    public static final Item FLOUR = registerItem("flour", Item::new);
    public static final Item SEA_SALT = registerItem("sea_salt", Item::new);
    public static final Item FRANC = registerItem("franc", Item::new);


    public static final Item HARD_TACK = registerItem("hard_tack", properties -> new Item(properties
            .food(ModFoods.HARD_TACK, ModFoods.HARD_TACK_CONSUMABLE)));
    public static final Item GRAPES = registerItem("grapes", properties -> new Item(properties
            .food(ModFoods.GRAPES)));
    public static final Item VERJUICE = registerItem("verjuice", properties -> new Item(properties
            .food(ModFoods.VERJUICE, ModFoods.VERJUICE_CONSUMABLE)));
    public static final Item PETIT_SALE = registerItem("petit_sale", properties -> new Item(properties
            .food(ModFoods.PETIT_SALE)));

    public static final Item FRENCHMAN_SPAWN_EGG = registerItem("frenchman_spawn_egg", properties -> new SpawnEggItem(properties
            .spawnEgg(ModEntities.FRENCHMAN)));
    public static final Item HAUSSMANN_SPAWN_EGG = registerItem("haussmann_spawn_egg", properties -> new SpawnEggItem(properties
            .spawnEgg(ModEntities.HAUSSMANN)));

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(EvilFrenchmen.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EvilFrenchmen.MOD_ID, name)))));
    }

    public static void registerModItems() {
        EvilFrenchmen.LOGGER.info("Registering mod items for " + EvilFrenchmen.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register((FabricCreativeModeTabOutput output) -> {
            output.accept(GUM);
            output.accept(POO);
            output.accept(BROKEN_BOTTLE);
        });
    }
}
