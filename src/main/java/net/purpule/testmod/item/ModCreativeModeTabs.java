package net.purpule.testmod.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.purpule.testmod.TestMod;
import net.purpule.testmod.block.ModBlocks;
import net.purpule.testmod.item.custom.MirrorItem;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
    DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TestMod.MOD_ID);

    public static final Supplier<CreativeModeTab> TIMECRAFT_UTILS_TAB = CREATIVE_MODE_TAB.register("timecraft_utils_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.Osmium.get()))
                    .title(Component.translatable("creativetab.purpuletest.timecraft_utils"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.Osmium);
                        output.accept(ModItems.Osmium_Dust);
                        output.accept(ModBlocks.OSMIUM_BLOCK);
                        output.accept(ModBlocks.OSMIUM_ORE_DEEPSLATE);
                        output.accept(ModBlocks.OSMIUM_ORE_STONE);
                        output.accept(ModBlocks.LEAD_BLOCK);
                        output.accept(ModBlocks.RAW_LEAD_BLOCK);
                        output.accept(ModBlocks.LEAD_ORE);
                        output.accept(ModItems.Geiger_Counter);
                        output.accept(ModItems.Lead_Ingot);
                        output.accept(ModItems.Lead_Nugget);
                        output.accept(ModItems.Raw_Lead);
                        output.accept(ModBlocks.OSMIUM_DUST_BLOCK);
                        output.accept(ModBlocks.FIR_LEAVES);
                        output.accept(ModItems.Mirror);
                        output.accept(ModItems.Trowel);
                        output.accept(ModItems.Staff);
                        output.accept(ModBlocks.FIR_PLANKS);
                        output.accept(ModBlocks.FIR_LOG);
                        output.accept(ModBlocks.FIR_WOOD);
                        output.accept(ModBlocks.STRIPPED_FIR_WOOD);
                        output.accept(ModBlocks.STRIPPED_FIR_LOG);
                        output.accept(ModBlocks.FIR_SAPLING);



                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }


}
