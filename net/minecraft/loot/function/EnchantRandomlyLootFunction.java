/*     */ package net.minecraft.loot.function;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.registry.RegistryCodecs;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.EnchantmentTags;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class EnchantRandomlyLootFunction extends ConditionalLootFunction {
/*  30 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final MapCodec<EnchantRandomlyLootFunction> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)RegistryCodecs.entryList(RegistryKeys.ENCHANTMENT).optionalFieldOf("options").forGetter(()), (App)Codec.BOOL.optionalFieldOf("only_compatible", Boolean.valueOf(true)).forGetter(()))).apply((Applicative)instance, EnchantRandomlyLootFunction::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final Optional<RegistryEntryList<Enchantment>> options;
/*     */ 
/*     */   
/*     */   private final boolean onlyCompatible;
/*     */ 
/*     */ 
/*     */   
/*     */   EnchantRandomlyLootFunction(List<LootCondition> conditions, Optional<RegistryEntryList<Enchantment>> options, boolean onlyCompatible) {
/*  43 */     super(conditions);
/*  44 */     this.options = options;
/*  45 */     this.onlyCompatible = onlyCompatible;
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunctionType<EnchantRandomlyLootFunction> getType() {
/*  50 */     return LootFunctionTypes.ENCHANT_RANDOMLY;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack process(ItemStack stack, LootContext context) {
/*  55 */     Random random = context.getRandom();
/*  56 */     boolean bl = stack.isOf(Items.BOOK);
/*  57 */     boolean bl2 = (!bl && this.onlyCompatible);
/*     */ 
/*     */ 
/*     */     
/*  61 */     Stream<RegistryEntry<Enchantment>> stream = ((Stream<RegistryEntry<Enchantment>>)this.options.<Stream<RegistryEntry<Enchantment>>>map(RegistryEntryList::stream).orElseGet(() -> lootContext.getWorld().getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).streamEntries().map(Function.identity()))).filter(entry -> (!bl || ((Enchantment)entry.value()).isAcceptableItem(itemStack)));
/*  62 */     List<RegistryEntry<Enchantment>> list = stream.toList();
/*  63 */     Optional<RegistryEntry<Enchantment>> optional = Util.getRandomOrEmpty(list, random);
/*  64 */     if (optional.isEmpty()) {
/*  65 */       LOGGER.warn("Couldn't find a compatible enchantment for {}", stack);
/*  66 */       return stack;
/*     */     } 
/*  68 */     return addEnchantmentToStack(stack, optional.get(), random);
/*     */   }
/*     */ 
/*     */   
/*     */   private static ItemStack addEnchantmentToStack(ItemStack stack, RegistryEntry<Enchantment> enchantment, Random random) {
/*  73 */     int i = MathHelper.nextInt(random, ((Enchantment)enchantment.value()).getMinLevel(), ((Enchantment)enchantment.value()).getMaxLevel());
/*  74 */     if (stack.isOf(Items.BOOK)) {
/*  75 */       stack = new ItemStack((ItemConvertible)Items.ENCHANTED_BOOK);
/*     */     }
/*     */     
/*  78 */     stack.addEnchantment(enchantment, i);
/*  79 */     return stack;
/*     */   }
/*     */   
/*     */   public static Builder create() {
/*  83 */     return new Builder();
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Builder
/*     */     extends ConditionalLootFunction.Builder<Builder>
/*     */   {
/*     */     private Optional<RegistryEntryList<Enchantment>> options = Optional.empty();
/*     */     
/*     */     private boolean onlyCompatible = true;
/*     */     
/*     */     protected Builder getThisBuilder() {
/*  95 */       return this;
/*     */     }
/*     */     
/*     */     public Builder option(RegistryEntry<Enchantment> enchantment) {
/*  99 */       this.options = Optional.of(RegistryEntryList.of(new RegistryEntry[] { enchantment }));
/* 100 */       return this;
/*     */     }
/*     */     
/*     */     public Builder options(RegistryEntryList<Enchantment> options) {
/* 104 */       this.options = Optional.of(options);
/* 105 */       return this;
/*     */     }
/*     */     
/*     */     public Builder allowIncompatible() {
/* 109 */       this.onlyCompatible = false;
/* 110 */       return this;
/*     */     }
/*     */     
/*     */     public LootFunction build()
/*     */     {
/* 115 */       return new EnchantRandomlyLootFunction(getConditions(), this.options, this.onlyCompatible); } } public static Builder builder(RegistryWrapper.WrapperLookup registries) { return create().options((RegistryEntryList<Enchantment>)registries.getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(EnchantmentTags.ON_RANDOM_LOOT)); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\EnchantRandomlyLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */