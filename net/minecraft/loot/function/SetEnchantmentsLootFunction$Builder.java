/*     */ package net.minecraft.loot.function;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import java.util.Map;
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
/*     */ public class Builder
/*     */   extends ConditionalLootFunction.Builder<SetEnchantmentsLootFunction.Builder>
/*     */ {
/*     */   private final ImmutableMap.Builder<RegistryEntry<Enchantment>, LootNumberProvider> enchantments;
/*     */   private final boolean add;
/*     */   
/*     */   public Builder() {
/*  84 */     this(false);
/*     */   }
/*     */   
/*     */   public Builder(boolean add) {
/*  88 */     this.enchantments = ImmutableMap.builder(); this.add = add;
/*     */   }
/*     */   
/*     */   protected Builder getThisBuilder() {
/*  92 */     return this;
/*     */   }
/*     */   
/*     */   public Builder enchantment(RegistryEntry<Enchantment> enchantment, LootNumberProvider level) {
/*  96 */     this.enchantments.put(enchantment, level);
/*  97 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunction build() {
/* 102 */     return new SetEnchantmentsLootFunction(getConditions(), (Map<RegistryEntry<Enchantment>, LootNumberProvider>)this.enchantments.build(), this.add);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetEnchantmentsLootFunction$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */