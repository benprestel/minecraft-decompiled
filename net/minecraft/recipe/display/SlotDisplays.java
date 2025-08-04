/*    */ package net.minecraft.recipe.display;
/*    */ 
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public class SlotDisplays {
/*    */   public static SlotDisplay.Serializer<?> registerAndGetDefault(Registry<SlotDisplay.Serializer<?>> registries) {
/*  7 */     Registry.register(registries, "empty", SlotDisplay.EmptySlotDisplay.SERIALIZER);
/*  8 */     Registry.register(registries, "any_fuel", SlotDisplay.AnyFuelSlotDisplay.SERIALIZER);
/*  9 */     Registry.register(registries, "item", SlotDisplay.ItemSlotDisplay.SERIALIZER);
/* 10 */     Registry.register(registries, "item_stack", SlotDisplay.StackSlotDisplay.SERIALIZER);
/* 11 */     Registry.register(registries, "tag", SlotDisplay.TagSlotDisplay.SERIALIZER);
/* 12 */     Registry.register(registries, "smithing_trim", SlotDisplay.SmithingTrimSlotDisplay.SERIALIZER);
/* 13 */     Registry.register(registries, "with_remainder", SlotDisplay.WithRemainderSlotDisplay.SERIALIZER);
/* 14 */     return (SlotDisplay.Serializer)Registry.register(registries, "composite", SlotDisplay.CompositeSlotDisplay.SERIALIZER);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\SlotDisplays.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */