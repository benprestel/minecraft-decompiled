/*     */ package net.minecraft.loot.function;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.enchantment.Enchantments;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.LootNumberProviderTypes;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.context.ContextParameter;
/*     */ 
/*     */ public class EnchantedCountIncreaseLootFunction extends ConditionalLootFunction {
/*     */   public static final int DEFAULT_LIMIT = 0;
/*     */   
/*     */   static {
/*  29 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)Enchantment.ENTRY_CODEC.fieldOf("enchantment").forGetter(()), (App)LootNumberProviderTypes.CODEC.fieldOf("count").forGetter(()), (App)Codec.INT.optionalFieldOf("limit", Integer.valueOf(0)).forGetter(()))).apply((Applicative)instance, EnchantedCountIncreaseLootFunction::new));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final MapCodec<EnchantedCountIncreaseLootFunction> CODEC;
/*     */   
/*     */   private final RegistryEntry<Enchantment> enchantment;
/*     */   
/*     */   private final LootNumberProvider count;
/*     */   
/*     */   private final int limit;
/*     */ 
/*     */   
/*     */   EnchantedCountIncreaseLootFunction(List<LootCondition> conditions, RegistryEntry<Enchantment> enchantment, LootNumberProvider count, int limit) {
/*  44 */     super(conditions);
/*  45 */     this.enchantment = enchantment;
/*  46 */     this.count = count;
/*  47 */     this.limit = limit;
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunctionType<EnchantedCountIncreaseLootFunction> getType() {
/*  52 */     return LootFunctionTypes.ENCHANTED_COUNT_INCREASE;
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<ContextParameter<?>> getAllowedParameters() {
/*  57 */     return (Set<ContextParameter<?>>)Sets.union((Set)ImmutableSet.of(LootContextParameters.ATTACKING_ENTITY), this.count.getAllowedParameters());
/*     */   }
/*     */   
/*     */   private boolean hasLimit() {
/*  61 */     return (this.limit > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack process(ItemStack stack, LootContext context) {
/*  66 */     Entity entity = (Entity)context.get(LootContextParameters.ATTACKING_ENTITY);
/*  67 */     if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/*  68 */       int i = EnchantmentHelper.getEquipmentLevel(this.enchantment, livingEntity);
/*  69 */       if (i == 0) {
/*  70 */         return stack;
/*     */       }
/*     */       
/*  73 */       float f = i * this.count.nextFloat(context);
/*  74 */       stack.increment(Math.round(f));
/*  75 */       if (hasLimit()) {
/*  76 */         stack.capCount(this.limit);
/*     */       } }
/*     */ 
/*     */     
/*  80 */     return stack;
/*     */   }
/*     */   
/*     */   public static Builder builder(RegistryWrapper.WrapperLookup registries, LootNumberProvider count) {
/*  84 */     RegistryWrapper.Impl<Enchantment> impl = registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 109 */     return new Builder((RegistryEntry<Enchantment>)impl.getOrThrow(Enchantments.LOOTING), count); } public static class Builder extends ConditionalLootFunction.Builder<Builder> { public LootFunction build() { return new EnchantedCountIncreaseLootFunction(getConditions(), this.enchantment, this.count, this.limit); }
/*     */ 
/*     */     
/*     */     private final RegistryEntry<Enchantment> enchantment;
/*     */     private final LootNumberProvider count;
/*     */     private int limit;
/*     */     
/*     */     public Builder(RegistryEntry<Enchantment> enchantment, LootNumberProvider count) {
/*     */       this.limit = 0;
/*     */       this.enchantment = enchantment;
/*     */       this.count = count;
/*     */     }
/*     */     
/*     */     protected Builder getThisBuilder() {
/*     */       return this;
/*     */     }
/*     */     
/*     */     public Builder withLimit(int limit) {
/*     */       this.limit = limit;
/*     */       return this;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\EnchantedCountIncreaseLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */