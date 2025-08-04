/*    */ package net.minecraft.loot.function;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.enchantment.Enchantment;
/*    */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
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
/*    */   extends ConditionalLootFunction.Builder<EnchantWithLevelsLootFunction.Builder>
/*    */ {
/*    */   private final LootNumberProvider levels;
/*    */   private Optional<RegistryEntryList<Enchantment>> options;
/*    */   
/*    */   public Builder(LootNumberProvider levels) {
/* 70 */     this.options = Optional.empty(); this.levels = levels;
/*    */   }
/*    */   
/*    */   protected Builder getThisBuilder() {
/* 74 */     return this;
/*    */   }
/*    */   
/*    */   public Builder options(RegistryEntryList<Enchantment> options) {
/* 78 */     this.options = Optional.of(options);
/* 79 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunction build() {
/* 84 */     return new EnchantWithLevelsLootFunction(getConditions(), this.levels, this.options);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\EnchantWithLevelsLootFunction$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */