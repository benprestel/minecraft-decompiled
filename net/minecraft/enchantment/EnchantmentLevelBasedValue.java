/*     */ package net.minecraft.enchantment;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import net.minecraft.registry.Registry;
/*     */ 
/*     */ public interface EnchantmentLevelBasedValue {
/*     */   public static final Codec<EnchantmentLevelBasedValue> BASE_CODEC;
/*     */   public static final Codec<EnchantmentLevelBasedValue> CODEC;
/*     */   
/*     */   static {
/*  16 */     BASE_CODEC = Registries.ENCHANTMENT_LEVEL_BASED_VALUE_TYPE.getCodec().dispatch(EnchantmentLevelBasedValue::getCodec, codec -> codec); CODEC = Codec.either(Constant.CODEC, BASE_CODEC).xmap(either -> (EnchantmentLevelBasedValue)either.map((), ()), type -> {
/*     */           Constant constant = (Constant)type;
/*     */           return (type instanceof Constant) ? Either.left(constant) : Either.right(type);
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   static MapCodec<? extends EnchantmentLevelBasedValue> registerAndGetDefault(Registry<MapCodec<? extends EnchantmentLevelBasedValue>> registry) {
/*  24 */     Registry.register(registry, "clamped", Clamped.CODEC);
/*  25 */     Registry.register(registry, "fraction", Fraction.CODEC);
/*  26 */     Registry.register(registry, "levels_squared", LevelsSquared.CODEC);
/*  27 */     Registry.register(registry, "linear", Linear.CODEC);
/*  28 */     return (MapCodec<? extends EnchantmentLevelBasedValue>)Registry.register(registry, "lookup", Lookup.CODEC);
/*     */   }
/*     */   
/*     */   static Constant constant(float value) {
/*  32 */     return new Constant(value);
/*     */   }
/*     */   
/*     */   static Linear linear(float base, float perLevelAboveFirst) {
/*  36 */     return new Linear(base, perLevelAboveFirst);
/*     */   }
/*     */   
/*     */   static Linear linear(float base) {
/*  40 */     return linear(base, base);
/*     */   }
/*     */   
/*     */   static Lookup lookup(List<Float> values, EnchantmentLevelBasedValue fallback) {
/*  44 */     return new Lookup(values, fallback);
/*     */   }
/*     */   
/*     */   float getValue(int paramInt);
/*     */   
/*     */   MapCodec<? extends EnchantmentLevelBasedValue> getCodec();
/*     */   
/*     */   public static final class Clamped extends Record implements EnchantmentLevelBasedValue {
/*     */     private final EnchantmentLevelBasedValue value;
/*     */     private final float min;
/*     */     private final float max;
/*     */     public static final MapCodec<Clamped> CODEC;
/*     */     
/*     */     static {
/*  58 */       CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)EnchantmentLevelBasedValue.CODEC.fieldOf("value").forGetter(Clamped::value), (App)Codec.FLOAT.fieldOf("min").forGetter(Clamped::min), (App)Codec.FLOAT.fieldOf("max").forGetter(Clamped::max)).apply((Applicative)instance, Clamped::new)).validate(type -> (type.max <= type.min) ? DataResult.error(()) : DataResult.success(type));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public float getValue(int level) {
/*  66 */       return MathHelper.clamp(this.value.getValue(level), this.min, this.max);
/*     */     }
/*     */     
/*     */     public MapCodec<Clamped> getCodec()
/*     */     {
/*  71 */       return CODEC;
/*     */     } public Clamped(EnchantmentLevelBasedValue enchantmentLevelBasedValue, float f, float g) { this.value = enchantmentLevelBasedValue; this.min = f;
/*     */       this.max = g; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Clamped;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Clamped; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Clamped;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Clamped; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Clamped;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Clamped;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public EnchantmentLevelBasedValue value() { return this.value; }
/*     */     public float min() { return this.min; }
/*     */     public float max() { return this.max; } }
/*  79 */   public static final class Constant extends Record implements EnchantmentLevelBasedValue { private final float value; public static final Codec<Constant> CODEC = Codec.FLOAT.xmap(Constant::new, Constant::value); public static final MapCodec<Constant> TYPE_CODEC; static { TYPE_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.FLOAT.fieldOf("value").forGetter(Constant::value)).apply((Applicative)instance, Constant::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public float getValue(int level) {
/*  85 */       return this.value;
/*     */     }
/*     */     
/*     */     public MapCodec<Constant> getCodec()
/*     */     {
/*  90 */       return TYPE_CODEC;
/*     */     } public Constant(float f) { this.value = f; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Constant;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Constant; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Constant;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Constant; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Constant;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Constant;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public float value() { return this.value; } }
/*     */   public static final class Fraction extends Record implements EnchantmentLevelBasedValue { private final EnchantmentLevelBasedValue numerator; private final EnchantmentLevelBasedValue denominator; public static final MapCodec<Fraction> CODEC;
/*     */     static {
/*  96 */       CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)EnchantmentLevelBasedValue.CODEC.fieldOf("numerator").forGetter(Fraction::numerator), (App)EnchantmentLevelBasedValue.CODEC.fieldOf("denominator").forGetter(Fraction::denominator)).apply((Applicative)instance, Fraction::new));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public float getValue(int level) {
/* 105 */       float f = this.denominator.getValue(level);
/* 106 */       return (f == 0.0F) ? 0.0F : (this.numerator.getValue(level) / f);
/*     */     }
/*     */     
/*     */     public MapCodec<Fraction> getCodec()
/*     */     {
/* 111 */       return CODEC;
/*     */     } public Fraction(EnchantmentLevelBasedValue enchantmentLevelBasedValue, EnchantmentLevelBasedValue enchantmentLevelBasedValue2) { this.numerator = enchantmentLevelBasedValue; this.denominator = enchantmentLevelBasedValue2; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Fraction;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Fraction; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Fraction;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Fraction; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Fraction;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Fraction;
/*     */       //   0	8	1	object	Ljava/lang/Object; }
/*     */     public EnchantmentLevelBasedValue numerator() { return this.numerator; }
/*     */     public EnchantmentLevelBasedValue denominator() { return this.denominator; } }
/*     */   public static final class LevelsSquared extends Record implements EnchantmentLevelBasedValue { private final float added; public static final MapCodec<LevelsSquared> CODEC;
/* 117 */     static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.FLOAT.fieldOf("added").forGetter(LevelsSquared::added)).apply((Applicative)instance, LevelsSquared::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public float getValue(int level) {
/* 123 */       return MathHelper.square(level) + this.added;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public LevelsSquared(float f) {
/*     */       this.added = f;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$LevelsSquared;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$LevelsSquared;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$LevelsSquared;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$LevelsSquared;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$LevelsSquared;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$LevelsSquared;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public float added() {
/*     */       return this.added;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public MapCodec<LevelsSquared> getCodec() {
/* 168 */       return CODEC; } } public static final class Linear extends Record implements EnchantmentLevelBasedValue { private final float base; private final float perLevelAboveFirst; public static final MapCodec<Linear> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.FLOAT.fieldOf("base").forGetter(Linear::base), (App)Codec.FLOAT.fieldOf("per_level_above_first").forGetter(Linear::perLevelAboveFirst)).apply((Applicative)instance, Linear::new)); } public float getValue(int level) { return this.base + this.perLevelAboveFirst * (level - 1); } public MapCodec<Linear> getCodec() { return CODEC; } public Linear(float f, float g) { this.base = f; this.perLevelAboveFirst = g; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Linear;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Linear; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Linear;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Linear; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Linear;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Linear;
/* 168 */       //   0	8	1	object	Ljava/lang/Object; } public float base() { return this.base; } public float perLevelAboveFirst() { return this.perLevelAboveFirst; } } public static final class Lookup extends Record implements EnchantmentLevelBasedValue { public MapCodec<Lookup> getCodec() { return CODEC; }
/*     */ 
/*     */     
/*     */     private final List<Float> values;
/*     */     private final EnchantmentLevelBasedValue fallback;
/*     */     public static final MapCodec<Lookup> CODEC;
/*     */     
/*     */     static {
/*     */       CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.FLOAT.listOf().fieldOf("values").forGetter(Lookup::values), (App)EnchantmentLevelBasedValue.CODEC.fieldOf("fallback").forGetter(Lookup::fallback)).apply((Applicative)instance, Lookup::new));
/*     */     }
/*     */     
/*     */     public float getValue(int level) {
/*     */       return (level <= this.values.size()) ? ((Float)this.values.get(level - 1)).floatValue() : this.fallback.getValue(level);
/*     */     }
/*     */     
/*     */     public Lookup(List<Float> list, EnchantmentLevelBasedValue enchantmentLevelBasedValue) {
/*     */       this.values = list;
/*     */       this.fallback = enchantmentLevelBasedValue;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Lookup;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Lookup;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Lookup;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Lookup;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Lookup;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Lookup;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public List<Float> values() {
/*     */       return this.values;
/*     */     }
/*     */     
/*     */     public EnchantmentLevelBasedValue fallback() {
/*     */       return this.fallback;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\EnchantmentLevelBasedValue.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */