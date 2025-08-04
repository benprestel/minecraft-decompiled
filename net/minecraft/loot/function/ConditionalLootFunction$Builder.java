/*    */ package net.minecraft.loot.function;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.List;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.condition.LootConditionConsumingBuilder;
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
/*    */ public abstract class Builder<T extends ConditionalLootFunction.Builder<T>>
/*    */   implements LootFunction.Builder, LootConditionConsumingBuilder<T>
/*    */ {
/*    */   private final ImmutableList.Builder<LootCondition> conditionList = ImmutableList.builder();
/*    */   
/*    */   public T conditionally(LootCondition.Builder builder) {
/* 57 */     this.conditionList.add(builder.build());
/* 58 */     return getThisBuilder();
/*    */   }
/*    */   
/*    */   public final T getThisConditionConsumingBuilder() {
/* 62 */     return getThisBuilder();
/*    */   }
/*    */   
/*    */   protected abstract T getThisBuilder();
/*    */   
/*    */   protected List<LootCondition> getConditions() {
/* 68 */     return (List<LootCondition>)this.conditionList.build();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\ConditionalLootFunction$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */