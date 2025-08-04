/*    */ package net.minecraft.loot.condition;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.operator.BoundedIntUnaryOperator;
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
/*    */ 
/*    */ public class Builder
/*    */   implements LootCondition.Builder
/*    */ {
/*    */   private final ImmutableMap.Builder<String, BoundedIntUnaryOperator> scores;
/*    */   private final LootContext.EntityTarget target;
/*    */   
/*    */   public Builder(LootContext.EntityTarget target) {
/* 78 */     this.scores = ImmutableMap.builder(); this.target = target;
/*    */   }
/*    */   
/*    */   public Builder score(String name, BoundedIntUnaryOperator value) {
/* 82 */     this.scores.put(name, value);
/* 83 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootCondition build() {
/* 88 */     return new EntityScoresLootCondition((Map<String, BoundedIntUnaryOperator>)this.scores.build(), this.target);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\EntityScoresLootCondition$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */