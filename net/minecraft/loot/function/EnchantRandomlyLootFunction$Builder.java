/*     */ package net.minecraft.loot.function;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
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
/*     */   extends ConditionalLootFunction.Builder<EnchantRandomlyLootFunction.Builder>
/*     */ {
/*     */   private Optional<RegistryEntryList<Enchantment>> options = Optional.empty();
/*     */   private boolean onlyCompatible = true;
/*     */   
/*     */   protected Builder getThisBuilder() {
/*  95 */     return this;
/*     */   }
/*     */   
/*     */   public Builder option(RegistryEntry<Enchantment> enchantment) {
/*  99 */     this.options = Optional.of(RegistryEntryList.of(new RegistryEntry[] { enchantment }));
/* 100 */     return this;
/*     */   }
/*     */   
/*     */   public Builder options(RegistryEntryList<Enchantment> options) {
/* 104 */     this.options = Optional.of(options);
/* 105 */     return this;
/*     */   }
/*     */   
/*     */   public Builder allowIncompatible() {
/* 109 */     this.onlyCompatible = false;
/* 110 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunction build() {
/* 115 */     return new EnchantRandomlyLootFunction(getConditions(), this.options, this.onlyCompatible);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\EnchantRandomlyLootFunction$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */