/*    */ package net.minecraft.loot.condition;
/*    */ 
/*    */ import java.util.function.Function;
/*    */ 
/*    */ public interface LootConditionConsumingBuilder<T extends LootConditionConsumingBuilder<T>> {
/*    */   T conditionally(LootCondition.Builder paramBuilder);
/*    */   
/*    */   default <E> T conditionally(Iterable<E> conditions, Function<E, LootCondition.Builder> toBuilderFunction) {
/*  9 */     T lootConditionConsumingBuilder = getThisConditionConsumingBuilder();
/*    */     
/* 11 */     for (E object : conditions) {
/* 12 */       lootConditionConsumingBuilder = lootConditionConsumingBuilder.conditionally(toBuilderFunction.apply(object));
/*    */     }
/*    */     
/* 15 */     return lootConditionConsumingBuilder;
/*    */   }
/*    */   
/*    */   T getThisConditionConsumingBuilder();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\LootConditionConsumingBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */