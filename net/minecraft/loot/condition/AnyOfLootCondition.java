/*    */ package net.minecraft.loot.condition;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class AnyOfLootCondition extends AlternativeLootCondition {
/*    */   public static final MapCodec<AnyOfLootCondition> CODEC = createCodec(AnyOfLootCondition::new);
/*    */   
/*    */   AnyOfLootCondition(List<LootCondition> terms) {
/* 11 */     super(terms, Util.anyOf(terms));
/*    */   }
/*    */ 
/*    */   
/*    */   public LootConditionType getType() {
/* 16 */     return LootConditionTypes.ANY_OF;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static class Builder
/*    */     extends AlternativeLootCondition.Builder
/*    */   {
/*    */     public Builder(LootCondition.Builder... builders) {
/* 25 */       super(builders);
/*    */     }
/*    */ 
/*    */     
/*    */     public Builder or(LootCondition.Builder builder) {
/* 30 */       add(builder);
/* 31 */       return this;
/*    */     }
/*    */ 
/*    */     
/*    */     protected LootCondition build(List<LootCondition> terms) {
/* 36 */       return new AnyOfLootCondition(terms); } } public static Builder builder(LootCondition.Builder... terms) { return new Builder(terms); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\AnyOfLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */