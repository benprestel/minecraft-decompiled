/*     */ package net.minecraft.loot.function;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.context.ContextParameter;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ApplyBonusLootFunction
/*     */   extends ConditionalLootFunction
/*     */ {
/*  38 */   private static final Map<Identifier, Type> FACTORIES = (Map<Identifier, Type>)Stream.<Type>of(new Type[] { BinomialWithBonusCount.TYPE, OreDrops.TYPE, UniformBonusCount.TYPE }).collect(Collectors.toMap(Type::id, Function.identity())); private static final Codec<Type> TYPE_CODEC; private static final MapCodec<Formula> FORMULA_CODEC = Codecs.parameters("formula", "parameters", TYPE_CODEC, Formula::getType, Type::codec); public static final MapCodec<ApplyBonusLootFunction> CODEC; private final RegistryEntry<Enchantment> enchantment; private final Formula formula; static { CODEC = RecordCodecBuilder.mapCodec(instance -> addConditionsField(instance).and(instance.group((App)Enchantment.ENTRY_CODEC.fieldOf("enchantment").forGetter(()), (App)FORMULA_CODEC.forGetter(()))).apply((Applicative)instance, ApplyBonusLootFunction::new)); } static { TYPE_CODEC = Identifier.CODEC.comapFlatMap(id -> { Type type = FACTORIES.get(id); return (Function)((type != null) ? DataResult.success(type) : DataResult.error(())); }Type::id); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private ApplyBonusLootFunction(List<LootCondition> conditions, RegistryEntry<Enchantment> enchantment, Formula formula) {
/*  50 */     super(conditions);
/*  51 */     this.enchantment = enchantment;
/*  52 */     this.formula = formula;
/*     */   }
/*     */ 
/*     */   
/*     */   public LootFunctionType<ApplyBonusLootFunction> getType() {
/*  57 */     return LootFunctionTypes.APPLY_BONUS;
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<ContextParameter<?>> getAllowedParameters() {
/*  62 */     return Set.of(LootContextParameters.TOOL);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack process(ItemStack stack, LootContext context) {
/*  67 */     ItemStack itemStack = (ItemStack)context.get(LootContextParameters.TOOL);
/*  68 */     if (itemStack != null) {
/*  69 */       int i = EnchantmentHelper.getLevel(this.enchantment, itemStack);
/*  70 */       int j = this.formula.getValue(context.getRandom(), stack.getCount(), i);
/*  71 */       stack.setCount(j);
/*     */     } 
/*     */     
/*  74 */     return stack;
/*     */   }
/*     */   
/*     */   public static ConditionalLootFunction.Builder<?> binomialWithBonusCount(RegistryEntry<Enchantment> enchantment, float probability, int extra) {
/*  78 */     return builder(conditions -> new ApplyBonusLootFunction(conditions, registryEntry, new BinomialWithBonusCount(i, f)));
/*     */   }
/*     */   
/*     */   public static ConditionalLootFunction.Builder<?> oreDrops(RegistryEntry<Enchantment> enchantment) {
/*  82 */     return builder(conditions -> new ApplyBonusLootFunction(conditions, registryEntry, new OreDrops()));
/*     */   }
/*     */   private static final class Type extends Record {
/*     */     private final Identifier id;
/*     */     private final Codec<? extends ApplyBonusLootFunction.Formula> codec; Type(Identifier identifier, Codec<? extends ApplyBonusLootFunction.Formula> codec) { this.id = identifier; this.codec = codec; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$Type;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$Type; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$Type;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$Type; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$Type;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$Type;
/*  86 */       //   0	8	1	object	Ljava/lang/Object; } public Identifier id() { return this.id; } public Codec<? extends ApplyBonusLootFunction.Formula> codec() { return this.codec; } } public static ConditionalLootFunction.Builder<?> uniformBonusCount(RegistryEntry<Enchantment> enchantment) { return builder(conditions -> new ApplyBonusLootFunction(conditions, registryEntry, new UniformBonusCount(1))); }
/*     */ 
/*     */   
/*     */   private static final class BinomialWithBonusCount
/*     */     extends Record
/*     */     implements Formula {
/*     */     private final int extra;
/*     */     private final float probability;
/*     */     private static final Codec<BinomialWithBonusCount> CODEC;
/*  95 */     public static final ApplyBonusLootFunction.Type TYPE = new ApplyBonusLootFunction.Type(Identifier.ofVanilla("binomial_with_bonus_count"), (Codec)CODEC); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.INT.fieldOf("extra").forGetter(BinomialWithBonusCount::extra), (App)Codec.FLOAT.fieldOf("probability").forGetter(BinomialWithBonusCount::probability)).apply((Applicative)instance, BinomialWithBonusCount::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int getValue(Random random, int initialCount, int enchantmentLevel) {
/* 105 */       for (int i = 0; i < enchantmentLevel + this.extra; i++) {
/* 106 */         if (random.nextFloat() < this.probability) {
/* 107 */           initialCount++;
/*     */         }
/*     */       } 
/*     */       
/* 111 */       return initialCount;
/*     */     }
/*     */ 
/*     */     
/*     */     public ApplyBonusLootFunction.Type getType() {
/* 116 */       return TYPE;
/*     */     } BinomialWithBonusCount(int extra, float probability) {
/*     */       this.extra = extra;
/*     */       this.probability = probability;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$BinomialWithBonusCount;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$BinomialWithBonusCount;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$BinomialWithBonusCount;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$BinomialWithBonusCount;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$BinomialWithBonusCount;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$BinomialWithBonusCount;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public int extra() {
/*     */       return this.extra;
/*     */     } public float probability() {
/*     */       return this.probability;
/*     */     } } private static final class OreDrops extends Record implements Formula { public static final Codec<OreDrops> CODEC = Codec.unit(OreDrops::new); public static final ApplyBonusLootFunction.Type TYPE = new ApplyBonusLootFunction.Type(Identifier.ofVanilla("ore_drops"), (Codec)CODEC);
/*     */     public int getValue(Random random, int initialCount, int enchantmentLevel) {
/* 132 */       if (enchantmentLevel > 0) {
/* 133 */         int i = random.nextInt(enchantmentLevel + 2) - 1;
/* 134 */         if (i < 0) {
/* 135 */           i = 0;
/*     */         }
/*     */         
/* 138 */         return initialCount * (i + 1);
/*     */       } 
/* 140 */       return initialCount;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public ApplyBonusLootFunction.Type getType() {
/* 146 */       return TYPE;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$OreDrops;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$OreDrops;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$OreDrops;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$OreDrops;
/*     */     }
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$OreDrops;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$OreDrops;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } }
/* 155 */   private static final class UniformBonusCount extends Record implements Formula { private final int bonusMultiplier; public static final Codec<UniformBonusCount> CODEC; public static final ApplyBonusLootFunction.Type TYPE = new ApplyBonusLootFunction.Type(Identifier.ofVanilla("uniform_bonus_count"), (Codec)CODEC); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.INT.fieldOf("bonusMultiplier").forGetter(UniformBonusCount::bonusMultiplier)).apply((Applicative)instance, UniformBonusCount::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int getValue(Random random, int initialCount, int enchantmentLevel) {
/* 162 */       return initialCount + random.nextInt(this.bonusMultiplier * enchantmentLevel + 1);
/*     */     }
/*     */     
/*     */     public ApplyBonusLootFunction.Type getType()
/*     */     {
/* 167 */       return TYPE; } UniformBonusCount(int bonusMultiplier) { this.bonusMultiplier = bonusMultiplier; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$UniformBonusCount;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$UniformBonusCount; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$UniformBonusCount;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$UniformBonusCount; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$UniformBonusCount;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$UniformBonusCount;
/* 167 */       //   0	8	1	object	Ljava/lang/Object; } public int bonusMultiplier() { return this.bonusMultiplier; } } public static ConditionalLootFunction.Builder<?> uniformBonusCount(RegistryEntry<Enchantment> enchantment, int bonusMultiplier) { return builder(conditions -> new ApplyBonusLootFunction(conditions, registryEntry, new UniformBonusCount(i))); }
/*     */ 
/*     */   
/*     */   private static interface Formula {
/*     */     int getValue(Random param1Random, int param1Int1, int param1Int2);
/*     */     
/*     */     ApplyBonusLootFunction.Type getType();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\ApplyBonusLootFunction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */