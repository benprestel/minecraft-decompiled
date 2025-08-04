/*    */ package net.minecraft.loot.condition;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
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
/*    */ public abstract class Builder
/*    */   implements LootCondition.Builder
/*    */ {
/* 50 */   private final ImmutableList.Builder<LootCondition> terms = ImmutableList.builder(); protected Builder(LootCondition.Builder... terms) { for (LootCondition.Builder builder : terms) {
/* 51 */       this.terms.add(builder.build());
/*    */     } }
/*    */ 
/*    */   
/*    */   public void add(LootCondition.Builder builder) {
/* 56 */     this.terms.add(builder.build());
/*    */   }
/*    */ 
/*    */   
/*    */   public LootCondition build() {
/* 61 */     return build((List<LootCondition>)this.terms.build());
/*    */   }
/*    */   
/*    */   protected abstract LootCondition build(List<LootCondition> paramList);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\AlternativeLootCondition$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */