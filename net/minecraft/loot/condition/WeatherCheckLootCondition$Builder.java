/*    */ package net.minecraft.loot.condition;
/*    */ 
/*    */ import java.util.Optional;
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
/*    */   private Optional<Boolean> raining = Optional.empty();
/*    */   private Optional<Boolean> thundering = Optional.empty();
/*    */   
/*    */   public Builder raining(boolean raining) {
/* 40 */     this.raining = Optional.of(Boolean.valueOf(raining));
/* 41 */     return this;
/*    */   }
/*    */   
/*    */   public Builder thundering(boolean thundering) {
/* 45 */     this.thundering = Optional.of(Boolean.valueOf(thundering));
/* 46 */     return this;
/*    */   }
/*    */   
/*    */   public WeatherCheckLootCondition build() {
/* 50 */     return new WeatherCheckLootCondition(this.raining, this.thundering);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\WeatherCheckLootCondition$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */