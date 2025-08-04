/*    */ package net.minecraft.loot.condition;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class AllOfLootCondition extends AlternativeLootCondition {
/*    */   public static final MapCodec<AllOfLootCondition> CODEC = createCodec(AllOfLootCondition::new);
/*    */   public static final Codec<AllOfLootCondition> INLINE_CODEC = createInlineCodec(AllOfLootCondition::new);
/*    */   
/*    */   AllOfLootCondition(List<LootCondition> terms) {
/* 13 */     super(terms, Util.allOf(terms));
/*    */   }
/*    */   
/*    */   public static AllOfLootCondition create(List<LootCondition> terms) {
/* 17 */     return new AllOfLootCondition(List.copyOf(terms));
/*    */   }
/*    */ 
/*    */   
/*    */   public LootConditionType getType() {
/* 22 */     return LootConditionTypes.ALL_OF;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static class Builder
/*    */     extends AlternativeLootCondition.Builder
/*    */   {
/*    */     public Builder(LootCondition.Builder... builders) {
/* 31 */       super(builders);
/*    */     }
/*    */ 
/*    */     
/*    */     public Builder and(LootCondition.Builder builder) {
/* 36 */       add(builder);
/* 37 */       return this;
/*    */     }
/*    */ 
/*    */     
/*    */     protected LootCondition build(List<LootCondition> terms) {
/* 42 */       return new AllOfLootCondition(terms); } } public static Builder builder(LootCondition.Builder... terms) { return new Builder(terms); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\AllOfLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */