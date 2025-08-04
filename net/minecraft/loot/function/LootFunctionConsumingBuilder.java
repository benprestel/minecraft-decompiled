/*    */ package net.minecraft.loot.function;
/*    */ 
/*    */ import java.util.Arrays;
/*    */ import java.util.function.Function;
/*    */ 
/*    */ public interface LootFunctionConsumingBuilder<T extends LootFunctionConsumingBuilder<T>> {
/*    */   T apply(LootFunction.Builder paramBuilder);
/*    */   
/*    */   default <E> T apply(Iterable<E> functions, Function<E, LootFunction.Builder> toBuilderFunction) {
/* 10 */     T lootFunctionConsumingBuilder = getThisFunctionConsumingBuilder();
/*    */     
/* 12 */     for (E object : functions) {
/* 13 */       lootFunctionConsumingBuilder = lootFunctionConsumingBuilder.apply(toBuilderFunction.apply(object));
/*    */     }
/*    */     
/* 16 */     return lootFunctionConsumingBuilder;
/*    */   }
/*    */   
/*    */   default <E> T apply(E[] functions, Function<E, LootFunction.Builder> toBuilderFunction) {
/* 20 */     return apply(Arrays.asList(functions), toBuilderFunction);
/*    */   }
/*    */   
/*    */   T getThisFunctionConsumingBuilder();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\LootFunctionConsumingBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */