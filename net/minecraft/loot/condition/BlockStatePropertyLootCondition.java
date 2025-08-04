/*    */ package net.minecraft.loot.condition;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextParameters;
/*    */ import net.minecraft.predicate.StatePredicate;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public final class BlockStatePropertyLootCondition extends Record implements LootCondition {
/*    */   private final RegistryEntry<Block> block;
/*    */   private final Optional<StatePredicate> properties;
/*    */   public static final MapCodec<BlockStatePropertyLootCondition> CODEC;
/*    */   
/*    */   static {
/* 23 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Registries.BLOCK.getEntryCodec().fieldOf("block").forGetter(BlockStatePropertyLootCondition::block), (App)StatePredicate.CODEC.optionalFieldOf("properties").forGetter(BlockStatePropertyLootCondition::properties)).apply((Applicative)instance, BlockStatePropertyLootCondition::new)).validate(BlockStatePropertyLootCondition::validateHasProperties);
/*    */   }
/*    */ 
/*    */   
/*    */   private static DataResult<BlockStatePropertyLootCondition> validateHasProperties(BlockStatePropertyLootCondition condition) {
/* 28 */     return condition.properties()
/* 29 */       .flatMap(predicate -> predicate.findMissing(((Block)blockStatePropertyLootCondition.block().value()).getStateManager()))
/* 30 */       .map(property -> DataResult.error(()))
/* 31 */       .orElse(DataResult.success(condition));
/*    */   }
/*    */ 
/*    */   
/*    */   public LootConditionType getType() {
/* 36 */     return LootConditionTypes.BLOCK_STATE_PROPERTY;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 41 */     return Set.of(LootContextParameters.BLOCK_STATE);
/*    */   }
/*    */   
/*    */   public boolean test(LootContext lootContext) {
/* 45 */     BlockState blockState = (BlockState)lootContext.get(LootContextParameters.BLOCK_STATE);
/* 46 */     return (blockState != null && blockState.isOf(this.block) && (this.properties.isEmpty() || ((StatePredicate)this.properties.get()).test(blockState)));
/*    */   }
/*    */ 
/*    */   
/*    */   public static class Builder
/*    */     implements LootCondition.Builder
/*    */   {
/*    */     private final RegistryEntry<Block> block;
/*    */     
/*    */     private Optional<StatePredicate> propertyValues;
/*    */     
/*    */     public Builder(Block block) {
/* 58 */       this.propertyValues = Optional.empty(); this.block = (RegistryEntry<Block>)block.getRegistryEntry();
/*    */     }
/*    */     
/*    */     public Builder properties(StatePredicate.Builder builder) {
/* 62 */       this.propertyValues = builder.build();
/* 63 */       return this;
/*    */     }
/*    */ 
/*    */     
/*    */     public LootCondition build() {
/* 68 */       return new BlockStatePropertyLootCondition(this.block, this.propertyValues); } } public static Builder builder(Block block) { return new Builder(block); }
/*    */ 
/*    */   
/*    */   public BlockStatePropertyLootCondition(RegistryEntry<Block> registryEntry, Optional<StatePredicate> optional) {
/*    */     this.block = registryEntry;
/*    */     this.properties = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/condition/BlockStatePropertyLootCondition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/BlockStatePropertyLootCondition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/condition/BlockStatePropertyLootCondition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/BlockStatePropertyLootCondition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/condition/BlockStatePropertyLootCondition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/condition/BlockStatePropertyLootCondition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<Block> block() {
/*    */     return this.block;
/*    */   }
/*    */   
/*    */   public Optional<StatePredicate> properties() {
/*    */     return this.properties;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\BlockStatePropertyLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */