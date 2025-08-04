/*    */ package net.minecraft.loot.function;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.loot.condition.LootCondition;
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
/*    */ final class Joiner
/*    */   extends ConditionalLootFunction.Builder<ConditionalLootFunction.Joiner>
/*    */ {
/*    */   private final Function<List<LootCondition>, LootFunction> joiner;
/*    */   
/*    */   public Joiner(Function<List<LootCondition>, LootFunction> joiner) {
/* 76 */     this.joiner = joiner;
/*    */   }
/*    */   
/*    */   protected Joiner getThisBuilder() {
/* 80 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunction build() {
/* 85 */     return this.joiner.apply(getConditions());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\ConditionalLootFunction$Joiner.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */