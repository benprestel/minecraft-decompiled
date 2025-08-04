/*     */ package net.minecraft.loot.function;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import net.minecraft.component.type.ItemEnchantmentsComponent;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.LootNumberProviderTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.context.ContextParameter;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ 
/*     */ public class SetEnchantmentsLootFunction extends ConditionalLootFunction {
/*     */   static {
/*  25 */     CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)Codec.unboundedMap(Enchantment.ENTRY_CODEC, LootNumberProviderTypes.CODEC).optionalFieldOf("enchantments", Map.of()).forGetter(()), (App)Codec.BOOL.fieldOf("add").orElse(Boolean.valueOf(false)).forGetter(()))).apply((Applicative)instance, SetEnchantmentsLootFunction::new));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final MapCodec<SetEnchantmentsLootFunction> CODEC;
/*     */ 
/*     */   
/*     */   private final Map<RegistryEntry<Enchantment>, LootNumberProvider> enchantments;
/*     */ 
/*     */   
/*     */   private final boolean add;
/*     */ 
/*     */   
/*     */   SetEnchantmentsLootFunction(List<LootCondition> conditions, Map<RegistryEntry<Enchantment>, LootNumberProvider> enchantments, boolean add) {
/*  40 */     super(conditions);
/*  41 */     this.enchantments = Map.copyOf(enchantments);
/*  42 */     this.add = add;
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunctionType<SetEnchantmentsLootFunction> getType() {
/*  47 */     return LootFunctionTypes.SET_ENCHANTMENTS;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Set<ContextParameter<?>> getAllowedParameters() {
/*  55 */     return (Set<ContextParameter<?>>)this.enchantments.values().stream().flatMap(numberProvider -> numberProvider.getAllowedParameters().stream()).collect(ImmutableSet.toImmutableSet());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack process(ItemStack stack, LootContext context) {
/*  61 */     if (stack.isOf(Items.BOOK)) {
/*  62 */       stack = stack.withItem((ItemConvertible)Items.ENCHANTED_BOOK);
/*     */     }
/*     */ 
/*     */     
/*  66 */     EnchantmentHelper.apply(stack, builder -> {
/*     */           if (this.add) {
/*     */             this.enchantments.forEach(());
/*     */           } else {
/*     */             this.enchantments.forEach(());
/*     */           } 
/*     */         });
/*     */ 
/*     */ 
/*     */     
/*  76 */     return stack;
/*     */   }
/*     */   
/*     */   public static class Builder extends ConditionalLootFunction.Builder<Builder> {
/*     */     private final ImmutableMap.Builder<RegistryEntry<Enchantment>, LootNumberProvider> enchantments;
/*     */     private final boolean add;
/*     */     
/*     */     public Builder() {
/*  84 */       this(false);
/*     */     }
/*     */     
/*     */     public Builder(boolean add) {
/*  88 */       this.enchantments = ImmutableMap.builder(); this.add = add;
/*     */     }
/*     */     
/*     */     protected Builder getThisBuilder() {
/*  92 */       return this;
/*     */     }
/*     */     
/*     */     public Builder enchantment(RegistryEntry<Enchantment> enchantment, LootNumberProvider level) {
/*  96 */       this.enchantments.put(enchantment, level);
/*  97 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public LootFunction build() {
/* 102 */       return new SetEnchantmentsLootFunction(getConditions(), (Map<RegistryEntry<Enchantment>, LootNumberProvider>)this.enchantments.build(), this.add);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetEnchantmentsLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */