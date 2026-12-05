package net.exutic.evilfrenchmen.tabs;

import net.exutic.evilfrenchmen.EvilFrenchmen;
import net.exutic.evilfrenchmen.block.ModBlocks;
import net.exutic.evilfrenchmen.item.ModItems;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class EvilFrenchmenTabs {
    public static final ResourceKey<CreativeModeTab> EVIL_FRENCHMEN_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(),
            Identifier.fromNamespaceAndPath(EvilFrenchmen.MOD_ID, "evil_frenchmen_tab")
    );

    public static final CreativeModeTab EVIL_FRENCHMEN_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(ModItems.GUM))
            .title(Component.translatable("creativeTab.evil-frenchmen"))
            .displayItems((params, output) -> {
                output.accept(ModItems.GUM);
                output.accept(ModItems.POO);
                output.accept(ModItems.BROKEN_BOTTLE);
                output.accept(ModItems.HARD_TACK);
                output.accept(ModItems.GRAPES);
                output.accept(ModItems.VERJUICE);
                output.accept(ModItems.DOUGH);
                output.accept(ModItems.FLOUR);
                output.accept(ModItems.SEA_SALT);
                output.accept(ModItems.FRENCHMAN_SPAWN_EGG);
                output.accept(ModItems.HAUSSMANN_SPAWN_EGG);
                output.accept(ModItems.PETIT_SALE);
                output.accept(ModItems.FRANC);

                output.accept(ModBlocks.NIGHT_SOIL);
                output.accept(ModBlocks.GARBAGE_HEAP);
            })
            .build();

    public static void registerTabs() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, EVIL_FRENCHMEN_TAB_KEY, EVIL_FRENCHMEN_TAB);
    }
}