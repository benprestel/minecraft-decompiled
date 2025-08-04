/*    */ package net.minecraft.loot.condition;
/*    */ 
/*    */ import java.util.List;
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
/*    */ public class Builder
/*    */   extends AlternativeLootCondition.Builder
/*    */ {
/*    */   public Builder(LootCondition.Builder... builders) {
/* 25 */     super(builders);
/*    */   }
/*    */ 
/*    */   
/*    */   public Builder or(LootCondition.Builder builder) {
/* 30 */     add(builder);
/* 31 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   protected LootCondition build(List<LootCondition> terms) {
/* 36 */     return new AnyOfLootCondition(terms);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\AnyOfLootCondition$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */