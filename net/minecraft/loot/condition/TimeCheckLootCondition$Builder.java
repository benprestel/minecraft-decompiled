/*    */ package net.minecraft.loot.condition;
/*    */ 
/*    */ import java.util.Optional;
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
/*    */ public class Builder
/*    */   implements LootCondition.Builder
/*    */ {
/*    */   private Optional<Long> period;
/*    */   private final BoundedIntUnaryOperator value;
/*    */   
/*    */   public Builder(BoundedIntUnaryOperator value) {
/* 51 */     this.period = Optional.empty(); this.value = value;
/*    */   }
/*    */   
/*    */   public Builder period(long period) {
/* 55 */     this.period = Optional.of(Long.valueOf(period));
/* 56 */     return this;
/*    */   }
/*    */   
/*    */   public TimeCheckLootCondition build() {
/* 60 */     return new TimeCheckLootCondition(this.period, this.value);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\TimeCheckLootCondition$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */