package com.ottobarn.cones.item;

import com.ottobarn.cones.Cones;
import net.minecraft.item.Food;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Cones.MOD_ID);

    // Define the food properties for your item
    public static final Food SPLIFF_FOOD = new Food.Builder()
            .hunger(0)                              // restores 1 full drumstick
            .saturation(10F)                       // a bit of saturation
            .effect(() -> new EffectInstance(Effects.HUNGER, 600, 0), 1.0F) // 30 sec Hunger effect, 100% chance
            .effect(() -> new EffectInstance(Effects.NAUSEA, 100, 0), 0.8F)
            .effect(() -> new EffectInstance(Effects.REGENERATION, 400, 0), 0.5F)
            .setAlwaysEdible()                      // can always be eaten
            .build();

    public static final RegistryObject<Item> MYSTISPLIFF_LIT = ITEMS.register("mystispliff_lit",
            () -> new Item(new Item.Properties()
                    .group(ItemGroup.BREWING)
                    .food(SPLIFF_FOOD)
            ));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
