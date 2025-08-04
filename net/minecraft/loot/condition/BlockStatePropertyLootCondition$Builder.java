/*    */ package net.minecraft.loot.condition;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.predicate.StatePredicate;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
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
/*    */   private final RegistryEntry<Block> block;
/*    */   private Optional<StatePredicate> propertyValues;
/*    */   
/*    */   public Builder(Block block) {
/* 58 */     this.propertyValues = Optional.empty(); this.block = (RegistryEntry<Block>)block.getRegistryEntry();
/*    */   }
/*    */   
/*    */   public Builder properties(StatePredicate.Builder builder) {
/* 62 */     this.propertyValues = builder.build();
/* 63 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootCondition build() {
/* 68 */     return new BlockStatePropertyLootCondition(this.block, this.propertyValues);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\BlockStatePropertyLootCondition$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */