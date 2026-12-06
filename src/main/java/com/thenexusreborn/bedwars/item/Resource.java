package com.thenexusreborn.bedwars.item;

import com.stardevllc.minecraft.registry.PluginRegister;
import com.stardevllc.minecraft.smaterial.SMaterial;
import com.stardevllc.registry.IRegister;
import com.stardevllc.registry.IRegistry;
import com.stardevllc.registry.holder.RegistryHolder;
import com.stardevllc.starcore.ItemBuilders;
import com.stardevllc.stargenerators.StarGenerators;
import com.stardevllc.stargenerators.model.ItemEntry;
import com.thenexusreborn.bedwars.NexusBedWarsPlugin;

public final class Resource {
    public static final IRegistry<ItemEntry> REGISTRY = StarGenerators.ITEMS.createChild("Resources");
    
    private static final IRegister<ItemEntry> REGISTERER = PluginRegister.create(REGISTRY, NexusBedWarsPlugin.getPlugin(NexusBedWarsPlugin.class));
    
    public static final RegistryHolder<ItemEntry> IRON = REGISTERER.register("iron", new ItemEntry(ItemBuilders.of(SMaterial.IRON_INGOT), ItemEntry.Flag.PERSISTENT, ItemEntry.Flag.INVULNERABLE));
    public static final RegistryHolder<ItemEntry> GOLD = REGISTERER.register("gold", new ItemEntry(ItemBuilders.of(SMaterial.GOLD_INGOT), ItemEntry.Flag.PERSISTENT, ItemEntry.Flag.INVULNERABLE));
    public static final RegistryHolder<ItemEntry> DIAMOND = REGISTERER.register("diamond", new ItemEntry(ItemBuilders.of(SMaterial.DIAMOND), ItemEntry.Flag.PERSISTENT, ItemEntry.Flag.INVULNERABLE));
    public static final RegistryHolder<ItemEntry> EMERALD = REGISTERER.register("emerald", new ItemEntry(ItemBuilders.of(SMaterial.EMERALD), ItemEntry.Flag.PERSISTENT, ItemEntry.Flag.INVULNERABLE));
    
    static {
        REGISTRY.freeze();
    }
}