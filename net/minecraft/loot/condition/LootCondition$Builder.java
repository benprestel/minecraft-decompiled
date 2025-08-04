/*    */ package net.minecraft.loot.condition;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @FunctionalInterface
/*    */ public interface Builder
/*    */ {
/*    */   LootCondition build();
/*    */   
/*    */   default Builder invert() {
/* 29 */     return InvertedLootCondition.builder(this);
/*    */   }
/*    */   
/*    */   default AnyOfLootCondition.Builder or(Builder condition) {
/* 33 */     return AnyOfLootCondition.builder(new Builder[] { this, condition });
/*    */   }
/*    */   
/*    */   default AllOfLootCondition.Builder and(Builder condition) {
/* 37 */     return AllOfLootCondition.builder(new Builder[] { this, condition });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\LootCondition$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */