package net.purpule.testmod.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.purpule.testmod.TestMod;
import net.purpule.testmod.item.custom.MirrorItem;
import net.purpule.testmod.item.custom.StaffItem;
import net.purpule.testmod.item.custom.TrowelItem;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TestMod.MOD_ID);

    public static final DeferredItem<Item> Osmium = ITEMS.register("osmium",
            ()-> new Item(new Item.Properties().fireResistant()));
    public static final DeferredItem<Item> Osmium_Dust = ITEMS.register("osmium_dust",
            ()-> new Item(new Item.Properties().fireResistant()));
    public static final DeferredItem<Item> Lead_Ingot = ITEMS.register("lead_ingot",
            ()-> new Item(new Item.Properties()));
    public static final DeferredItem<Item> Raw_Lead = ITEMS.register("raw_lead",
            ()-> new Item(new Item.Properties()));
    public static final DeferredItem<Item> Geiger_Counter = ITEMS.register("geiger_counter",
            ()-> new Item(new Item.Properties()));
    public static final DeferredItem<Item> Lead_Nugget = ITEMS.register("lead_nugget",
            ()-> new Item(new Item.Properties()));

    public static final DeferredItem<Item> Mirror = ITEMS.register("mirror",
            ()-> new MirrorItem(new Item.Properties().durability(128)));

    public static final DeferredItem<Item> Trowel = ITEMS.register("trowel",
            ()-> new TrowelItem(new Item.Properties().fireResistant().durability(128)));

    public static final DeferredItem<Item> Staff = ITEMS.register("staff",
            ()-> new StaffItem(new Item.Properties().fireResistant().durability(128)));






    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);


    }

}

