package com.hreign.zombietannery;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ZombieTannery.MOD_ID);

    public static final DeferredItem<Item> ROTTEN_HIDE = ITEMS.registerSimpleItem("rotten_hide");
    public static final DeferredItem<Item> ROTTEN_LEATHER = ITEMS.registerSimpleItem("rotten_leather");
    public static final DeferredItem<Item> WET_ROTTEN_LEATHER = ITEMS.registerSimpleItem("wet_rotten_leather");

    private ModItems() {
    }
}
