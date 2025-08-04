/*    */ package net.minecraft.loot.function;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import net.minecraft.enchantment.Enchantment;
/*    */ import net.minecraft.enchantment.EnchantmentHelper;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.condition.LootCondition;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*    */ import net.minecraft.loot.provider.number.LootNumberProviderTypes;
/*    */ import net.minecraft.registry.DynamicRegistryManager;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.util.context.ContextParameter;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class EnchantWithLevelsLootFunction extends ConditionalLootFunction {
/*    */   static {
/* 26 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)LootNumberProviderTypes.CODEC.fieldOf("levels").forGetter(()), (App)RegistryCodecs.entryList(RegistryKeys.ENCHANTMENT).optionalFieldOf("options").forGetter(()))).apply((Applicative)instance, EnchantWithLevelsLootFunction::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<EnchantWithLevelsLootFunction> CODEC;
/*    */   
/*    */   private final LootNumberProvider levels;
/*    */   
/*    */   private final Optional<RegistryEntryList<Enchantment>> options;
/*    */ 
/*    */   
/*    */   EnchantWithLevelsLootFunction(List<LootCondition> conditions, LootNumberProvider levels, Optional<RegistryEntryList<Enchantment>> options) {
/* 39 */     super(conditions);
/* 40 */     this.levels = levels;
/* 41 */     this.options = options;
/*    */   }
/*    */ 
/*    */   
/*    */   public LootFunctionType<EnchantWithLevelsLootFunction> getType() {
/* 46 */     return LootFunctionTypes.ENCHANT_WITH_LEVELS;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 51 */     return this.levels.getAllowedParameters();
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack process(ItemStack stack, LootContext context) {
/* 56 */     Random random = context.getRandom();
/* 57 */     DynamicRegistryManager dynamicRegistryManager = context.getWorld().getRegistryManager();
/* 58 */     return EnchantmentHelper.enchant(random, stack, this.levels.nextInt(context), dynamicRegistryManager, this.options);
/*    */   }
/*    */ 
/*    */   
/*    */   public static class Builder
/*    */     extends ConditionalLootFunction.Builder<Builder>
/*    */   {
/*    */     private final LootNumberProvider levels;
/*    */     
/*    */     private Optional<RegistryEntryList<Enchantment>> options;
/*    */     
/*    */     public Builder(LootNumberProvider levels) {
/* 70 */       this.options = Optional.empty(); this.levels = levels;
/*    */     }
/*    */     
/*    */     protected Builder getThisBuilder() {
/* 74 */       return this;
/*    */     }
/*    */     
/*    */     public Builder options(RegistryEntryList<Enchantment> options) {
/* 78 */       this.options = Optional.of(options);
/* 79 */       return this;
/*    */     }
/*    */     
/*    */     public LootFunction build()
/*    */     {
/* 84 */       return new EnchantWithLevelsLootFunction(getConditions(), this.levels, this.options); } } public static Builder builder(RegistryWrapper.WrapperLookup registries, LootNumberProvider levels) { return (new Builder(levels)).options((RegistryEntryList<Enchantment>)registries.getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(EnchantmentTags.ON_RANDOM_LOOT)); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\EnchantWithLevelsLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */