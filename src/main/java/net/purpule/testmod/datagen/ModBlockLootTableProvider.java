package net.purpule.testmod.datagen;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.purpule.testmod.block.ModBlocks;
import net.purpule.testmod.item.ModItems;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    protected ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.FIR_LOG.get());
        dropSelf(ModBlocks.FIR_PLANKS.get());
        dropSelf(ModBlocks.STRIPPED_FIR_LOG.get());
        dropSelf(ModBlocks.STRIPPED_FIR_WOOD.get());
        dropSelf(ModBlocks.FIR_WOOD.get());
        dropSelf(ModBlocks.OSMIUM_BLOCK.get());
        dropSelf(ModBlocks.OSMIUM_DUST_BLOCK.get());
        dropSelf(ModBlocks.LEAD_BLOCK.get());
        dropSelf(ModBlocks.RAW_LEAD_BLOCK.get());

        add(ModBlocks.FIR_LEAVES.get(),
                block -> createLeavesDrops(block,
                        ModBlocks.FIR_SAPLING.get(), 0.05F));

        add(ModBlocks.OSMIUM_ORE_STONE.get(),
                block -> createOreDrop(ModBlocks.OSMIUM_ORE_STONE.get(), ModItems.Osmium_Dust.get()));

        add(ModBlocks.OSMIUM_ORE_DEEPSLATE.get(),
                block -> createMultipleOreDrops(ModBlocks.OSMIUM_ORE_DEEPSLATE.get(), ModItems.Osmium_Dust.get(), 2, 5));

        add(ModBlocks.LEAD_ORE.get(),
                block -> createOreDrop(ModBlocks.LEAD_ORE.get(), ModItems.Raw_Lead.get()));
    }
    protected LootTable.Builder createMultipleOreDrops(Block pBlock, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(pBlock,
                this.applyExplosionDecay(pBlock, LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                        .apply(ApplyBonusCount.addOreBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))));
    }
    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
