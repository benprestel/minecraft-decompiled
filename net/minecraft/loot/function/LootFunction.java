/*    */ package net.minecraft.loot.function;
/*    */ 
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextAware;
/*    */ 
/*    */ public interface LootFunction extends LootContextAware, BiFunction<ItemStack, LootContext, ItemStack> {
/*    */   LootFunctionType<? extends LootFunction> getType();
/*    */   
/*    */   static Consumer<ItemStack> apply(BiFunction<ItemStack, LootContext, ItemStack> itemApplier, Consumer<ItemStack> lootConsumer, LootContext context) {
/* 13 */     return stack -> consumer.accept(biFunction.apply(stack, lootContext));
/*    */   }
/*    */   
/*    */   public static interface Builder {
/*    */     LootFunction build();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\LootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */