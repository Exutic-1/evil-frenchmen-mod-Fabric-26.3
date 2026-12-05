package net.exutic.evilfrenchmen.datagen;


import net.exutic.evilfrenchmen.block.ModBlocks;
import net.exutic.evilfrenchmen.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.ints.UniformGenerator;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    protected ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super (packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        add(ModBlocks.NIGHT_SOIL, createOreDrop(ModBlocks.NIGHT_SOIL, ModItems.POO));
        add(ModBlocks.GARBAGE_HEAP, createGarbageDrops());
    }

    private LootPool.Builder garbagePool(Item item, int minDrops, int maxDrops) {
        return LootPool.lootPool()
                .setRolls(Holder.direct(new ConstantValue(1)))
                .add(LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(Holder.direct(new UniformGenerator(
                                Holder.direct(new ConstantValue(minDrops)),
                                Holder.direct(new ConstantValue(maxDrops))
                        )))));
    }

    public LootTable.Builder createGarbageDrops() {
        return LootTable.lootTable()
                .withPool(garbagePool(Items.BONE, 0, 1))
                .withPool(garbagePool(Items.FLINT, 0, 1))
                .withPool(garbagePool(Items.PAPER, 0, 1))
                .withPool(garbagePool(ModItems.BROKEN_BOTTLE, 0, 1));

    }
}
