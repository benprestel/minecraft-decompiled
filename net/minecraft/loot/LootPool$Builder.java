/*     */ package net.minecraft.loot;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.util.List;
/*     */ import net.fabricmc.fabric.api.loot.v3.FabricLootPoolBuilder;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.condition.LootConditionConsumingBuilder;
/*     */ import net.minecraft.loot.entry.LootPoolEntry;
/*     */ import net.minecraft.loot.function.LootFunction;
/*     */ import net.minecraft.loot.function.LootFunctionConsumingBuilder;
/*     */ import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Builder
/*     */   implements LootFunctionConsumingBuilder<LootPool.Builder>, LootConditionConsumingBuilder<LootPool.Builder>, FabricLootPoolBuilder
/*     */ {
/*     */   private final ImmutableList.Builder<LootPoolEntry> entries = ImmutableList.builder();
/*     */   private final ImmutableList.Builder<LootCondition> conditions = ImmutableList.builder();
/*     */   private final ImmutableList.Builder<LootFunction> functions = ImmutableList.builder();
/*     */   private LootNumberProvider rolls = (LootNumberProvider)ConstantLootNumberProvider.create(1.0F);
/*     */   private LootNumberProvider bonusRollsRange = (LootNumberProvider)ConstantLootNumberProvider.create(0.0F);
/*     */   
/*     */   public Builder rolls(LootNumberProvider rolls) {
/* 132 */     this.rolls = rolls;
/* 133 */     return this;
/*     */   }
/*     */   
/*     */   public Builder getThisFunctionConsumingBuilder() {
/* 137 */     return this;
/*     */   }
/*     */   
/*     */   public Builder bonusRolls(LootNumberProvider bonusRolls) {
/* 141 */     this.bonusRollsRange = bonusRolls;
/* 142 */     return this;
/*     */   }
/*     */   
/*     */   public Builder with(LootPoolEntry.Builder<?> entry) {
/* 146 */     this.entries.add(entry.build());
/* 147 */     return this;
/*     */   }
/*     */   
/*     */   public Builder conditionally(LootCondition.Builder builder) {
/* 151 */     this.conditions.add(builder.build());
/* 152 */     return this;
/*     */   }
/*     */   
/*     */   public Builder apply(LootFunction.Builder builder) {
/* 156 */     this.functions.add(builder.build());
/* 157 */     return this;
/*     */   }
/*     */   
/*     */   public LootPool build() {
/* 161 */     return new LootPool((List<LootPoolEntry>)this.entries.build(), (List<LootCondition>)this.conditions.build(), (List<LootFunction>)this.functions.build(), this.rolls, this.bonusRollsRange);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\LootPool$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */