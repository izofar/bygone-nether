package com.izofar.bygonenether.init;

import com.izofar.bygonenether.BygoneNether;
import com.izofar.bygonenether.platform.Platform;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public abstract class ModCreativeModeTabs {
    public static final Holder<CreativeModeTab> MOD_TAB = ModRegistry.register(Registries.CREATIVE_MODE_TAB, BygoneNether.MODID, () -> Platform.INSTANCE
            .creativeModeTabBuilder()
            .title(Component.translatable("itemGroup." + BygoneNether.MODID + "tab"))
            .icon(() -> new ItemStack(ModItems.WITHERED_DEBRIS))
            .displayItems((parameters, output) -> parameters
                    .holders()
                    .lookupOrThrow(Registries.ITEM)
                    .listElements()
                    .filter(holder -> holder.key().identifier().getNamespace().equals(BygoneNether.MODID))
                    .filter(holder -> !ModItems.isHiddenFromCreativeTab(holder.key()))
                    .forEach(holder -> output.accept(new ItemStack(holder))))
            .build());

    public static void register() {}
}
