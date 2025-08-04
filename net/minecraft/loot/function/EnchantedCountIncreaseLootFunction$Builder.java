/*     */ package net.minecraft.loot.function;
/*     */ 
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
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
/*     */   extends ConditionalLootFunction.Builder<EnchantedCountIncreaseLootFunction.Builder>
/*     */ {
/*     */   private final RegistryEntry<Enchantment> enchantment;
/*     */   private final LootNumberProvider count;
/*     */   private int limit;
/*     */   
/*     */   public Builder(RegistryEntry<Enchantment> enchantment, LootNumberProvider count) {
/*  94 */     this.limit = 0; this.enchantment = enchantment;
/*  95 */     this.count = count;
/*     */   }
/*     */   
/*     */   protected Builder getThisBuilder() {
/*  99 */     return this;
/*     */   }
/*     */   
/*     */   public Builder withLimit(int limit) {
/* 103 */     this.limit = limit;
/* 104 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunction build() {
/* 109 */     return new EnchantedCountIncreaseLootFunction(getConditions(), this.enchantment, this.count, this.limit);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\EnchantedCountIncreaseLootFunction$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */