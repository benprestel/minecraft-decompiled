/*      */ package net.minecraft.world.gen.densityfunction;
/*      */ import com.mojang.datafixers.kinds.App;
/*      */ import com.mojang.datafixers.kinds.Applicative;
/*      */ import com.mojang.datafixers.util.Either;
/*      */ import com.mojang.datafixers.util.Function3;
/*      */ import com.mojang.datafixers.util.Function4;
/*      */ import com.mojang.datafixers.util.Function5;
/*      */ import com.mojang.datafixers.util.Function6;
/*      */ import com.mojang.serialization.Codec;
/*      */ import com.mojang.serialization.MapCodec;
/*      */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*      */ import it.unimi.dsi.fastutil.doubles.Double2DoubleFunction;
/*      */ import java.util.Arrays;
/*      */ import java.util.Optional;
/*      */ import java.util.function.BiFunction;
/*      */ import java.util.function.Function;
/*      */ import net.minecraft.registry.Registry;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.util.StringIdentifiable;
/*      */ import net.minecraft.util.dynamic.CodecHolder;
/*      */ import net.minecraft.util.function.ToFloatFunction;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
/*      */ import net.minecraft.util.math.noise.SimplexNoiseSampler;
/*      */ import net.minecraft.util.math.random.CheckedRandom;
/*      */ import net.minecraft.world.dimension.DimensionType;
/*      */ import org.slf4j.Logger;
/*      */ 
/*      */ public final class DensityFunctionTypes {
/*      */   private static final Codec<DensityFunction> DYNAMIC_RANGE;
/*      */   protected static final double MAX_CONSTANT_VALUE = 1000000.0D;
/*   33 */   static final Codec<Double> CONSTANT_RANGE = Codec.doubleRange(-1000000.0D, 1000000.0D); public static final Codec<DensityFunction> CODEC; static { DYNAMIC_RANGE = Registries.DENSITY_FUNCTION_TYPE.getCodec().dispatch(densityFunction -> densityFunction.getCodecHolder().codec(), Function.identity()); }
/*      */ 
/*      */   
/*      */   static
/*      */   {
/*   38 */     CODEC = Codec.either(CONSTANT_RANGE, DYNAMIC_RANGE).xmap(either -> (DensityFunction)either.map(DensityFunctionTypes::constant, Function.identity()), densityFunction -> {
/*      */           if (densityFunction instanceof Constant) {
/*      */             Constant constant = (Constant)densityFunction; return Either.left(Double.valueOf(constant.value()));
/*      */           } 
/*      */           return Either.right(densityFunction);
/*   43 */         }); } public static MapCodec<? extends DensityFunction> registerAndGetDefault(Registry<MapCodec<? extends DensityFunction>> registry) { register(registry, "blend_alpha", BlendAlpha.CODEC);
/*   44 */     register(registry, "blend_offset", BlendOffset.CODEC);
/*   45 */     register(registry, "beardifier", Beardifier.CODEC_HOLDER);
/*   46 */     register(registry, "old_blended_noise", InterpolatedNoiseSampler.CODEC);
/*      */     
/*   48 */     for (Wrapping.Type type : Wrapping.Type.values()) {
/*   49 */       register(registry, type.asString(), (CodecHolder)type.codec);
/*      */     }
/*      */     
/*   52 */     register(registry, "noise", (CodecHolder)Noise.CODEC_HOLDER);
/*   53 */     register(registry, "end_islands", (CodecHolder)EndIslands.CODEC_HOLDER);
/*   54 */     register(registry, "weird_scaled_sampler", (CodecHolder)WeirdScaledSampler.CODEC_HOLDER);
/*   55 */     register(registry, "shifted_noise", (CodecHolder)ShiftedNoise.CODEC_HOLDER);
/*   56 */     register(registry, "range_choice", (CodecHolder)RangeChoice.CODEC_HOLDER);
/*   57 */     register(registry, "shift_a", (CodecHolder)ShiftA.CODEC_HOLDER);
/*   58 */     register(registry, "shift_b", (CodecHolder)ShiftB.CODEC_HOLDER);
/*   59 */     register(registry, "shift", (CodecHolder)Shift.CODEC_HOLDER);
/*   60 */     register(registry, "blend_density", (CodecHolder)BlendDensity.CODEC_HOLDER);
/*   61 */     register(registry, "clamp", (CodecHolder)Clamp.CODEC_HOLDER);
/*      */     
/*   63 */     for (UnaryOperation.Type type2 : UnaryOperation.Type.values()) {
/*   64 */       register(registry, type2.asString(), (CodecHolder)type2.codecHolder);
/*      */     }
/*      */     
/*   67 */     for (BinaryOperationLike.Type type3 : BinaryOperationLike.Type.values()) {
/*   68 */       register(registry, type3.asString(), (CodecHolder)type3.codecHolder);
/*      */     }
/*      */     
/*   71 */     register(registry, "spline", (CodecHolder)Spline.CODEC_HOLDER);
/*   72 */     register(registry, "constant", (CodecHolder)Constant.CODEC_HOLDER);
/*   73 */     return register(registry, "y_clamped_gradient", (CodecHolder)YClampedGradient.CODEC_HOLDER); }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static MapCodec<? extends DensityFunction> register(Registry<MapCodec<? extends DensityFunction>> registry, String id, CodecHolder<? extends DensityFunction> codecHolder) {
/*   79 */     return (MapCodec<? extends DensityFunction>)Registry.register(registry, id, codecHolder.codec());
/*      */   }
/*      */   
/*      */   static <A, O> CodecHolder<O> holderOf(Codec<A> codec, Function<A, O> creator, Function<O, A> argumentGetter) {
/*   83 */     return CodecHolder.of(codec.fieldOf("argument").xmap(creator, argumentGetter));
/*      */   }
/*      */   
/*      */   static <O> CodecHolder<O> holderOf(Function<DensityFunction, O> creator, Function<O, DensityFunction> argumentGetter) {
/*   87 */     return holderOf(DensityFunction.FUNCTION_CODEC, creator, argumentGetter);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static <O> CodecHolder<O> holderOf(BiFunction<DensityFunction, DensityFunction, O> creator, Function<O, DensityFunction> argument1Getter, Function<O, DensityFunction> argument2Getter) {
/*   95 */     return CodecHolder.of(RecordCodecBuilder.mapCodec(instance -> instance.group((App)DensityFunction.FUNCTION_CODEC.fieldOf("argument1").forGetter(function), (App)DensityFunction.FUNCTION_CODEC.fieldOf("argument2").forGetter(function2)).apply((Applicative)instance, biFunction)));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static <O> CodecHolder<O> holderOf(MapCodec<O> mapCodec) {
/*  105 */     return CodecHolder.of(mapCodec);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static DensityFunction interpolated(DensityFunction inputFunction) {
/*  112 */     return new Wrapping(Wrapping.Type.INTERPOLATED, inputFunction);
/*      */   }
/*      */   
/*      */   public static DensityFunction flatCache(DensityFunction inputFunction) {
/*  116 */     return new Wrapping(Wrapping.Type.FLAT_CACHE, inputFunction);
/*      */   }
/*      */   
/*      */   public static DensityFunction cache2d(DensityFunction inputFunction) {
/*  120 */     return new Wrapping(Wrapping.Type.CACHE2D, inputFunction);
/*      */   }
/*      */   
/*      */   public static DensityFunction cacheOnce(DensityFunction inputFunction) {
/*  124 */     return new Wrapping(Wrapping.Type.CACHE_ONCE, inputFunction);
/*      */   }
/*      */   
/*      */   public static DensityFunction cacheAllInCell(DensityFunction inputFunction) {
/*  128 */     return new Wrapping(Wrapping.Type.CACHE_ALL_IN_CELL, inputFunction);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static DensityFunction noiseInRange(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters, @Deprecated double scaleXz, double scaleY, double min, double max) {
/*  134 */     return mapRange(new Noise(new DensityFunction.Noise(noiseParameters), scaleXz, scaleY), min, max);
/*      */   }
/*      */   
/*      */   public static DensityFunction noiseInRange(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters, double scaleY, double min, double max) {
/*  138 */     return noiseInRange(noiseParameters, 1.0D, scaleY, min, max);
/*      */   }
/*      */   
/*      */   public static DensityFunction noiseInRange(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters, double min, double max) {
/*  142 */     return noiseInRange(noiseParameters, 1.0D, 1.0D, min, max);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static DensityFunction shiftedNoise(DensityFunction shiftX, DensityFunction shiftZ, double xzScale, RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters) {
/*  148 */     return new ShiftedNoise(shiftX, zero(), shiftZ, xzScale, 0.0D, new DensityFunction.Noise(noiseParameters));
/*      */   }
/*      */   
/*      */   public static DensityFunction noise(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters) {
/*  152 */     return noise(noiseParameters, 1.0D, 1.0D);
/*      */   }
/*      */   
/*      */   public static DensityFunction noise(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters, double scaleXz, double scaleY) {
/*  156 */     return new Noise(new DensityFunction.Noise(noiseParameters), scaleXz, scaleY);
/*      */   }
/*      */   
/*      */   public static DensityFunction noise(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters, double scaleY) {
/*  160 */     return noise(noiseParameters, 1.0D, scaleY);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static DensityFunction rangeChoice(DensityFunction input, double minInclusive, double maxExclusive, DensityFunction whenInRange, DensityFunction whenOutOfRange) {
/*  166 */     return new RangeChoice(input, minInclusive, maxExclusive, whenInRange, whenOutOfRange);
/*      */   }
/*      */   
/*      */   public static DensityFunction shiftA(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters) {
/*  170 */     return new ShiftA(new DensityFunction.Noise(noiseParameters));
/*      */   }
/*      */   
/*      */   public static DensityFunction shiftB(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters) {
/*  174 */     return new ShiftB(new DensityFunction.Noise(noiseParameters));
/*      */   }
/*      */   
/*      */   public static DensityFunction shift(RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> noiseParameters) {
/*  178 */     return new Shift(new DensityFunction.Noise(noiseParameters));
/*      */   }
/*      */   
/*      */   public static DensityFunction blendDensity(DensityFunction input) {
/*  182 */     return new BlendDensity(input);
/*      */   }
/*      */   
/*      */   public static DensityFunction endIslands(long seed) {
/*  186 */     return new EndIslands(seed);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static DensityFunction weirdScaledSampler(DensityFunction input, RegistryEntry<DoublePerlinNoiseSampler.NoiseParameters> parameters, WeirdScaledSampler.RarityValueMapper mapper) {
/*  192 */     return new WeirdScaledSampler(input, new DensityFunction.Noise(parameters), mapper);
/*      */   }
/*      */   
/*      */   public static DensityFunction add(DensityFunction a, DensityFunction b) {
/*  196 */     return BinaryOperationLike.create(BinaryOperationLike.Type.ADD, a, b);
/*      */   }
/*      */   
/*      */   public static DensityFunction mul(DensityFunction a, DensityFunction b) {
/*  200 */     return BinaryOperationLike.create(BinaryOperationLike.Type.MUL, a, b);
/*      */   }
/*      */   
/*      */   public static DensityFunction min(DensityFunction a, DensityFunction b) {
/*  204 */     return BinaryOperationLike.create(BinaryOperationLike.Type.MIN, a, b);
/*      */   }
/*      */   
/*      */   public static DensityFunction max(DensityFunction a, DensityFunction b) {
/*  208 */     return BinaryOperationLike.create(BinaryOperationLike.Type.MAX, a, b);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static DensityFunction spline(net.minecraft.util.math.Spline<Spline.SplinePos, Spline.DensityFunctionWrapper> spline) {
/*  214 */     return new Spline(spline);
/*      */   }
/*      */   
/*      */   public static DensityFunction zero() {
/*  218 */     return Constant.ZERO;
/*      */   }
/*      */   
/*      */   public static DensityFunction constant(double density) {
/*  222 */     return new Constant(density);
/*      */   }
/*      */   
/*      */   public static DensityFunction yClampedGradient(int fromY, int toY, double fromValue, double toValue) {
/*  226 */     return new YClampedGradient(fromY, toY, fromValue, toValue);
/*      */   }
/*      */   
/*      */   public static DensityFunction unary(DensityFunction input, UnaryOperation.Type type) {
/*  230 */     return UnaryOperation.create(type, input);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static DensityFunction mapRange(DensityFunction function, double min, double max) {
/*  244 */     double d = (min + max) * 0.5D;
/*  245 */     double e = (max - min) * 0.5D;
/*  246 */     return add(constant(d), mul(constant(e), function));
/*      */   }
/*      */   
/*      */   public static DensityFunction blendAlpha() {
/*  250 */     return BlendAlpha.INSTANCE;
/*      */   }
/*      */   
/*      */   public static DensityFunction blendOffset() {
/*  254 */     return BlendOffset.INSTANCE;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static DensityFunction lerp(DensityFunction delta, DensityFunction start, DensityFunction end) {
/*  268 */     if (start instanceof Constant) { Constant constant = (Constant)start;
/*  269 */       return lerp(delta, constant.value, end); }
/*      */     
/*  271 */     DensityFunction densityFunction = cacheOnce(delta);
/*  272 */     DensityFunction densityFunction2 = add(mul(densityFunction, constant(-1.0D)), constant(1.0D));
/*  273 */     return add(mul(start, densityFunction2), mul(end, densityFunction));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static DensityFunction lerp(DensityFunction delta, double start, DensityFunction end) {
/*  287 */     return add(mul(delta, add(end, constant(-start))), constant(start));
/*      */   }
/*      */   
/*      */   protected enum Beardifier
/*      */     implements Beardifying {
/*      */     INSTANCE;
/*      */     
/*      */     public double sample(DensityFunction.NoisePos pos) {
/*  295 */       return 0.0D;
/*      */     }
/*      */ 
/*      */     
/*      */     public void fill(double[] densities, DensityFunction.EachApplier applier) {
/*  300 */       Arrays.fill(densities, 0.0D);
/*      */     }
/*      */ 
/*      */     
/*      */     public double minValue() {
/*  305 */       return 0.0D;
/*      */     }
/*      */ 
/*      */     
/*      */     public double maxValue() {
/*  310 */       return 0.0D;
/*      */     }
/*      */   }
/*      */   
/*      */   public static interface Beardifying
/*      */     extends DensityFunction.Base {
/*      */     public static final CodecHolder<DensityFunction> CODEC_HOLDER = CodecHolder.of(MapCodec.unit(DensityFunctionTypes.Beardifier.INSTANCE));
/*      */     
/*      */     default CodecHolder<? extends DensityFunction> getCodecHolder() {
/*  319 */       return CODEC_HOLDER;
/*      */     } } private static final class BinaryOperation extends Record implements BinaryOperationLike { private final DensityFunctionTypes.BinaryOperationLike.Type type; private final DensityFunction argument1; private final DensityFunction argument2; private final double minValue; private final double maxValue; BinaryOperation(DensityFunctionTypes.BinaryOperationLike.Type type, DensityFunction densityFunction, DensityFunction densityFunction2, double d, double e) {
/*      */       this.type = type;
/*      */       this.argument1 = densityFunction;
/*      */       this.argument2 = densityFunction2;
/*      */       this.minValue = d;
/*      */       this.maxValue = e;
/*      */     }
/*      */     public double sample(DensityFunction.NoisePos pos) {
/*  328 */       double d = this.argument1.sample(pos);
/*      */       
/*  330 */       switch (this.type.ordinal()) { default: throw new MatchException(null, null);case 0: case 1: return 
/*      */             
/*  332 */             (d == 0.0D) ? 0.0D : (d * this.argument2.sample(pos));
/*  333 */         case 2: return (d < this.argument2.minValue()) ? d : Math.min(d, this.argument2.sample(pos));
/*  334 */         case 3: break; }  return (d > this.argument2.maxValue()) ? d : Math.max(d, this.argument2.sample(pos));
/*      */     } public void fill(double[] densities, DensityFunction.EachApplier applier) {
/*      */       double[] ds;
/*      */       int j;
/*      */       double e;
/*      */       int i, k;
/*  340 */       this.argument1.fill(densities, applier);
/*  341 */       switch (this.type.ordinal()) {
/*      */         case 0:
/*  343 */           ds = new double[densities.length];
/*  344 */           this.argument2.fill(ds, applier);
/*      */           
/*  346 */           for (i = 0; i < densities.length; i++) {
/*  347 */             densities[i] = densities[i] + ds[i];
/*      */           }
/*      */           break;
/*      */         case 1:
/*  351 */           for (j = 0; j < densities.length; j++) {
/*  352 */             double d = densities[j];
/*  353 */             densities[j] = (d == 0.0D) ? 0.0D : (d * this.argument2.sample(applier.at(j)));
/*      */           } 
/*      */           break;
/*      */         case 2:
/*  357 */           e = this.argument2.minValue();
/*      */           
/*  359 */           for (k = 0; k < densities.length; k++) {
/*  360 */             double f = densities[k];
/*  361 */             densities[k] = (f < e) ? f : Math.min(f, this.argument2.sample(applier.at(k)));
/*      */           } 
/*      */           break;
/*      */         case 3:
/*  365 */           e = this.argument2.maxValue();
/*      */           
/*  367 */           for (k = 0; k < densities.length; k++) {
/*  368 */             double f = densities[k];
/*  369 */             densities[k] = (f > e) ? f : Math.max(f, this.argument2.sample(applier.at(k)));
/*      */           } 
/*      */           break;
/*      */       } 
/*      */     }
/*      */     
/*      */     public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) {
/*  376 */       return visitor.apply(DensityFunctionTypes.BinaryOperationLike.create(this.type, this.argument1.apply(visitor), this.argument2.apply(visitor)));
/*      */     } public double minValue() { return this.minValue; } public double maxValue() { return this.maxValue; } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BinaryOperation;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BinaryOperation; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BinaryOperation;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BinaryOperation; }
/*      */     public final boolean equals(Object object) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BinaryOperation;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BinaryOperation;
/*      */       //   0	8	1	object	Ljava/lang/Object; }
/*      */     public DensityFunctionTypes.BinaryOperationLike.Type type() { return this.type; }
/*      */     public DensityFunction argument1() { return this.argument1; }
/*      */     public DensityFunction argument2() {
/*      */       return this.argument2;
/*      */     } }
/*      */   static interface BinaryOperationLike extends DensityFunction { public static final Logger LOGGER = LogUtils.getLogger();
/*      */     static BinaryOperationLike create(Type type, DensityFunction argument1, DensityFunction argument2) {
/*  386 */       double d = argument1.minValue();
/*  387 */       double e = argument2.minValue();
/*  388 */       double f = argument1.maxValue();
/*  389 */       double g = argument2.maxValue();
/*  390 */       if (type == Type.MIN || type == Type.MAX) {
/*  391 */         boolean bl = (d >= g);
/*  392 */         boolean bl2 = (e >= f);
/*  393 */         if (bl || bl2) {
/*  394 */           LOGGER.warn("Creating a " + String.valueOf(type) + " function between two non-overlapping inputs: " + String.valueOf(argument1) + " and " + String.valueOf(argument2));
/*      */         }
/*      */       } 
/*  397 */       switch (type.ordinal()) { default: throw new MatchException(null, null);case 0: case 3: 
/*      */         case 2: 
/*  399 */         case 1: if (d > 0.0D && e > 0.0D); if (f < 0.0D && g < 0.0D); break; }  double h = Math.min(d * g, f * e);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  404 */       switch (type.ordinal()) { default: throw new MatchException(null, null);case 0: case 3: 
/*      */         case 2: 
/*  406 */         case 1: if (d > 0.0D && e > 0.0D); if (f < 0.0D && g < 0.0D); break; }  double i = Math.max(d * e, f * g);
/*      */ 
/*      */ 
/*      */       
/*  410 */       if (type == Type.MUL || type == Type.ADD) {
/*  411 */         if (argument1 instanceof DensityFunctionTypes.Constant) { DensityFunctionTypes.Constant constant = (DensityFunctionTypes.Constant)argument1;
/*      */           
/*  413 */           return new DensityFunctionTypes.LinearOperation((type == Type.ADD) ? DensityFunctionTypes.LinearOperation.SpecificType.ADD : DensityFunctionTypes.LinearOperation.SpecificType.MUL, argument2, h, i, constant.value); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  423 */         if (argument2 instanceof DensityFunctionTypes.Constant) { DensityFunctionTypes.Constant constant = (DensityFunctionTypes.Constant)argument2;
/*      */           
/*  425 */           return new DensityFunctionTypes.LinearOperation((type == Type.ADD) ? DensityFunctionTypes.LinearOperation.SpecificType.ADD : DensityFunctionTypes.LinearOperation.SpecificType.MUL, argument1, h, i, constant.value); }
/*      */       
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  436 */       return new DensityFunctionTypes.BinaryOperation(type, argument1, argument2, h, i);
/*      */     }
/*      */ 
/*      */     
/*      */     Type type();
/*      */     
/*      */     DensityFunction argument1();
/*      */     
/*      */     DensityFunction argument2();
/*      */     
/*      */     default CodecHolder<? extends DensityFunction> getCodecHolder() {
/*  447 */       return (CodecHolder)(type()).codecHolder;
/*      */     }
/*      */ 
/*      */     
/*      */     public enum Type
/*      */       implements StringIdentifiable
/*      */     {
/*      */       ADD("add"),
/*      */       MUL("mul"),
/*      */       MIN("min"),
/*      */       MAX("max");
/*      */       
/*      */       final CodecHolder<DensityFunctionTypes.BinaryOperationLike> codecHolder;
/*      */       
/*      */       private final String name;
/*      */       
/*      */       Type(String name) {
/*  464 */         this.codecHolder = DensityFunctionTypes.holderOf((densityFunction, densityFunction2) -> DensityFunctionTypes.BinaryOperationLike.create(this, densityFunction, densityFunction2), DensityFunctionTypes.BinaryOperationLike::argument1, DensityFunctionTypes.BinaryOperationLike::argument2); this.name = name;
/*      */       }
/*      */       
/*      */       public String asString()
/*      */       {
/*  469 */         return this.name; } } } public enum Type implements StringIdentifiable { ADD("add"), MUL("mul"), MIN("min"), MAX("max"); final CodecHolder<DensityFunctionTypes.BinaryOperationLike> codecHolder; private final String name; Type(String name) { this.codecHolder = DensityFunctionTypes.holderOf((densityFunction, densityFunction2) -> DensityFunctionTypes.BinaryOperationLike.create(this, densityFunction, densityFunction2), DensityFunctionTypes.BinaryOperationLike::argument1, DensityFunctionTypes.BinaryOperationLike::argument2); this.name = name; } public String asString() { return this.name; }
/*      */      }
/*      */ 
/*      */ 
/*      */   
/*      */   protected enum BlendAlpha
/*      */     implements DensityFunction.Base
/*      */   {
/*      */     INSTANCE;
/*      */     public static final CodecHolder<DensityFunction> CODEC = CodecHolder.of(MapCodec.unit(INSTANCE));
/*      */     
/*      */     public double sample(DensityFunction.NoisePos pos) {
/*  481 */       return 1.0D;
/*      */     }
/*      */ 
/*      */     
/*      */     public void fill(double[] densities, DensityFunction.EachApplier applier) {
/*  486 */       Arrays.fill(densities, 1.0D);
/*      */     }
/*      */ 
/*      */     
/*      */     public double minValue() {
/*  491 */       return 1.0D;
/*      */     }
/*      */ 
/*      */     
/*      */     public double maxValue() {
/*  496 */       return 1.0D;
/*      */     }
/*      */ 
/*      */     
/*      */     public CodecHolder<? extends DensityFunction> getCodecHolder() {
/*  501 */       return CODEC;
/*      */     }
/*      */     static {
/*      */     
/*      */     } }
/*      */   private static final class BlendDensity extends Record implements Positional { private final DensityFunction input; static final CodecHolder<BlendDensity> CODEC_HOLDER = DensityFunctionTypes.holderOf(BlendDensity::new, BlendDensity::input);
/*      */     BlendDensity(DensityFunction densityFunction) {
/*      */       this.input = densityFunction;
/*      */     }
/*      */     
/*      */     public double apply(DensityFunction.NoisePos pos, double density) {
/*  512 */       return pos.getBlender().applyBlendDensity(pos, density);
/*      */     }
/*      */ 
/*      */     
/*      */     public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) {
/*  517 */       return visitor.apply(new BlendDensity(this.input.apply(visitor)));
/*      */     }
/*      */ 
/*      */     
/*      */     public double minValue() {
/*  522 */       return Double.NEGATIVE_INFINITY;
/*      */     }
/*      */ 
/*      */     
/*      */     public double maxValue() {
/*  527 */       return Double.POSITIVE_INFINITY;
/*      */     }
/*      */ 
/*      */     
/*      */     public CodecHolder<? extends DensityFunction> getCodecHolder() {
/*  532 */       return (CodecHolder)CODEC_HOLDER;
/*      */     } public final String toString() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BlendDensity;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BlendDensity;
/*      */     } public final int hashCode() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BlendDensity;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BlendDensity;
/*      */     } public final boolean equals(Object object) {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BlendDensity;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$BlendDensity;
/*      */       //   0	8	1	object	Ljava/lang/Object;
/*      */     } public DensityFunction input() {
/*      */       return this.input;
/*      */     } } protected enum BlendOffset implements DensityFunction.Base { INSTANCE; public static final CodecHolder<DensityFunction> CODEC = CodecHolder.of(MapCodec.unit(INSTANCE));
/*      */     public double sample(DensityFunction.NoisePos pos) {
/*  543 */       return 0.0D;
/*      */     }
/*      */ 
/*      */     
/*      */     public void fill(double[] densities, DensityFunction.EachApplier applier) {
/*  548 */       Arrays.fill(densities, 0.0D);
/*      */     }
/*      */ 
/*      */     
/*      */     public double minValue() {
/*  553 */       return 0.0D;
/*      */     }
/*      */ 
/*      */     
/*      */     public double maxValue() {
/*  558 */       return 0.0D;
/*      */     }
/*      */ 
/*      */     
/*      */     public CodecHolder<? extends DensityFunction> getCodecHolder() {
/*  563 */       return CODEC;
/*      */     }
/*      */     static {
/*      */     
/*      */     } }
/*      */   protected static final class Clamp extends Record implements Unary { private final DensityFunction input; private final double minValue; private final double maxValue; private static final MapCodec<Clamp> CLAMP_CODEC;
/*  569 */     public static final CodecHolder<Clamp> CODEC_HOLDER = DensityFunctionTypes.holderOf(CLAMP_CODEC); static { CLAMP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DensityFunction.CODEC.fieldOf("input").forGetter(Clamp::input), (App)DensityFunctionTypes.CONSTANT_RANGE.fieldOf("min").forGetter(Clamp::minValue), (App)DensityFunctionTypes.CONSTANT_RANGE.fieldOf("max").forGetter(Clamp::maxValue)).apply((Applicative)instance, Clamp::new)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public double apply(double density) {
/*  580 */       return MathHelper.clamp(density, this.minValue, this.maxValue);
/*      */     }
/*      */ 
/*      */     
/*      */     public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) {
/*  585 */       return new Clamp(this.input.apply(visitor), this.minValue, this.maxValue);
/*      */     }
/*      */     
/*      */     public CodecHolder<? extends DensityFunction> getCodecHolder()
/*      */     {
/*  590 */       return (CodecHolder)CODEC_HOLDER;
/*      */     } protected Clamp(DensityFunction densityFunction, double d, double e) { this.input = densityFunction;
/*      */       this.minValue = d;
/*      */       this.maxValue = e; } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Clamp;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Clamp; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Clamp;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Clamp; } public final boolean equals(Object object) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Clamp;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Clamp;
/*      */       //   0	8	1	object	Ljava/lang/Object; }
/*      */     public DensityFunction input() { return this.input; }
/*      */     public double minValue() { return this.minValue; }
/*      */     public double maxValue() { return this.maxValue; } }
/*      */   private static final class Constant extends Record implements DensityFunction.Base { final double value; static final CodecHolder<Constant> CODEC_HOLDER = DensityFunctionTypes.holderOf(DensityFunctionTypes.CONSTANT_RANGE, Constant::new, Constant::value); static final Constant ZERO = new Constant(0.0D);
/*      */     Constant(double d) {
/*      */       this.value = d;
/*      */     }
/*      */     public double sample(DensityFunction.NoisePos pos) {
/*  602 */       return this.value;
/*      */     }
/*      */ 
/*      */     
/*      */     public void fill(double[] densities, DensityFunction.EachApplier applier) {
/*  607 */       Arrays.fill(densities, this.value);
/*      */     }
/*      */ 
/*      */     
/*      */     public double minValue() {
/*  612 */       return this.value;
/*      */     }
/*      */ 
/*      */     
/*      */     public double maxValue() {
/*  617 */       return this.value;
/*      */     }
/*      */ 
/*      */     
/*      */     public CodecHolder<? extends DensityFunction> getCodecHolder() {
/*  622 */       return (CodecHolder)CODEC_HOLDER;
/*      */     } public final String toString() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Constant;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Constant;
/*      */     } public final int hashCode() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Constant;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Constant;
/*      */     } public final boolean equals(Object object) {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Constant;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Constant;
/*      */       //   0	8	1	object	Ljava/lang/Object;
/*      */     } public double value() {
/*      */       return this.value;
/*      */     } } protected static final class EndIslands implements DensityFunction.Base { public static final CodecHolder<EndIslands> CODEC_HOLDER = CodecHolder.of(MapCodec.unit(new EndIslands(0L))); private static final float field_37677 = -0.9F; private final SimplexNoiseSampler sampler; public EndIslands(long seed) {
/*  632 */       CheckedRandom checkedRandom = new CheckedRandom(seed);
/*  633 */       checkedRandom.skip(17292);
/*  634 */       this.sampler = new SimplexNoiseSampler((Random)checkedRandom);
/*      */     }
/*      */     
/*      */     private static float sample(SimplexNoiseSampler sampler, int x, int z) {
/*  638 */       int i = x / 2;
/*  639 */       int j = z / 2;
/*  640 */       int k = x % 2;
/*  641 */       int l = z % 2;
/*  642 */       float f = 100.0F - MathHelper.sqrt((x * x + z * z)) * 8.0F;
/*  643 */       f = MathHelper.clamp(f, -100.0F, 80.0F);
/*      */       
/*  645 */       for (int m = -12; m <= 12; m++) {
/*  646 */         for (int n = -12; n <= 12; n++) {
/*  647 */           long o = (i + m);
/*  648 */           long p = (j + n);
/*  649 */           if (o * o + p * p > 4096L && sampler.sample(o, p) < -0.8999999761581421D) {
/*  650 */             float g = (MathHelper.abs((float)o) * 3439.0F + MathHelper.abs((float)p) * 147.0F) % 13.0F + 9.0F;
/*  651 */             float h = (k - m * 2);
/*  652 */             float q = (l - n * 2);
/*  653 */             float r = 100.0F - MathHelper.sqrt(h * h + q * q) * g;
/*  654 */             r = MathHelper.clamp(r, -100.0F, 80.0F);
/*  655 */             f = Math.max(f, r);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  660 */       return f;
/*      */     }
/*      */ 
/*      */     
/*      */     public double sample(DensityFunction.NoisePos pos) {
/*  665 */       return (sample(this.sampler, pos.blockX() / 8, pos.blockZ() / 8) - 8.0D) / 128.0D;
/*      */     }
/*      */ 
/*      */     
/*      */     public double minValue() {
/*  670 */       return -0.84375D;
/*      */     }
/*      */ 
/*      */     
/*      */     public double maxValue() {
/*  675 */       return 0.5625D;
/*      */     }
/*      */ 
/*      */     
/*      */     public CodecHolder<? extends DensityFunction> getCodecHolder() {
/*  680 */       return (CodecHolder)CODEC_HOLDER;
/*      */     } } private static final class LinearOperation extends Record implements Unary, BinaryOperationLike { private final SpecificType specificType; private final DensityFunction input; private final double minValue; private final double maxValue; private final double argument; LinearOperation(SpecificType specificType, DensityFunction densityFunction, double d, double e, double f) {
/*      */       this.specificType = specificType;
/*      */       this.input = densityFunction;
/*      */       this.minValue = d;
/*      */       this.maxValue = e;
/*      */       this.argument = f;
/*      */     }
/*      */     public DensityFunctionTypes.BinaryOperationLike.Type type() {
/*  689 */       return (this.specificType == SpecificType.MUL) ? DensityFunctionTypes.BinaryOperationLike.Type.MUL : DensityFunctionTypes.BinaryOperationLike.Type.ADD;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public DensityFunction argument1() {
/*  696 */       return DensityFunctionTypes.constant(this.argument);
/*      */     }
/*      */ 
/*      */     
/*      */     public DensityFunction argument2() {
/*  701 */       return this.input;
/*      */     }
/*      */ 
/*      */     
/*      */     public double apply(double density) {
/*  706 */       switch (this.specificType.ordinal()) { default: throw new MatchException(null, null);case 0: case 1: break; }  return 
/*      */         
/*  708 */         density + this.argument;
/*      */     }
/*      */     
/*      */     public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor)
/*      */     {
/*      */       double f, g;
/*  714 */       DensityFunction densityFunction = this.input.apply(visitor);
/*  715 */       double d = densityFunction.minValue();
/*  716 */       double e = densityFunction.maxValue();
/*      */ 
/*      */       
/*  719 */       if (this.specificType == SpecificType.ADD) {
/*  720 */         f = d + this.argument;
/*  721 */         g = e + this.argument;
/*  722 */       } else if (this.argument >= 0.0D) {
/*  723 */         f = d * this.argument;
/*  724 */         g = e * this.argument;
/*      */       } else {
/*  726 */         f = e * this.argument;
/*  727 */         g = d * this.argument;
/*      */       } 
/*      */       
/*  730 */       return new LinearOperation(this.specificType, densityFunction, f, g, this.argument);
/*      */     } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$LinearOperation;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$LinearOperation; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$LinearOperation;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$LinearOperation; } public final boolean equals(Object object) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$LinearOperation;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$LinearOperation;
/*      */       //   0	8	1	object	Ljava/lang/Object; } public SpecificType specificType() { return this.specificType; }
/*      */     public DensityFunction input() { return this.input; }
/*      */     public double minValue() { return this.minValue; }
/*      */     public double maxValue() { return this.maxValue; }
/*      */     public double argument() {
/*      */       return this.argument;
/*      */     }
/*      */     enum SpecificType {
/*      */       MUL, ADD; } }
/*      */   protected static final class Noise extends Record implements DensityFunction { private final DensityFunction.Noise noise; @Deprecated
/*  741 */     private final double xzScale; private final double yScale; public static final MapCodec<Noise> NOISE_CODEC; public static final CodecHolder<Noise> CODEC_HOLDER = DensityFunctionTypes.holderOf(NOISE_CODEC); static { NOISE_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DensityFunction.Noise.CODEC.fieldOf("noise").forGetter(Noise::noise), (App)Codec.DOUBLE.fieldOf("xz_scale").forGetter(Noise::xzScale), (App)Codec.DOUBLE.fieldOf("y_scale").forGetter(Noise::yScale)).apply((Applicative)instance, Noise::new)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public double sample(DensityFunction.NoisePos pos) {
/*  752 */       return this.noise.sample(pos.blockX() * this.xzScale, pos.blockY() * this.yScale, pos.blockZ() * this.xzScale);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fill(double[] densities, DensityFunction.EachApplier applier) {
/*  757 */       applier.fill(densities, this);
/*      */     }
/*      */ 
/*      */     
/*      */     public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) {
/*  762 */       return visitor.apply(new Noise(visitor.apply(this.noise), this.xzScale, this.yScale));
/*      */     }
/*      */ 
/*      */     
/*      */     public double minValue() {
/*  767 */       return -maxValue();
/*      */     }
/*      */ 
/*      */     
/*      */     public double maxValue() {
/*  772 */       return this.noise.getMaxValue();
/*      */     }
/*      */     
/*      */     public CodecHolder<? extends DensityFunction> getCodecHolder()
/*      */     {
/*  777 */       return (CodecHolder)CODEC_HOLDER;
/*      */     } protected Noise(DensityFunction.Noise noise, @Deprecated double d, double e) { this.noise = noise;
/*      */       this.xzScale = d;
/*      */       this.yScale = e; } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Noise;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Noise; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Noise;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Noise; }
/*      */     public final boolean equals(Object object) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Noise;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Noise;
/*      */       //   0	8	1	object	Ljava/lang/Object; }
/*      */     public DensityFunction.Noise noise() { return this.noise; }
/*      */     @Deprecated public double xzScale() { return this.xzScale; }
/*      */     public double yScale() { return this.yScale; } }
/*      */   static interface Offset extends DensityFunction { DensityFunction.Noise offsetNoise();
/*  786 */     default double minValue() { return -maxValue(); }
/*      */ 
/*      */ 
/*      */     
/*      */     default double maxValue() {
/*  791 */       return offsetNoise().getMaxValue() * 4.0D;
/*      */     }
/*      */     
/*      */     default double sample(double x, double y, double z) {
/*  795 */       return offsetNoise().sample(x * 0.25D, y * 0.25D, z * 0.25D) * 4.0D;
/*      */     }
/*      */ 
/*      */     
/*      */     default void fill(double[] densities, DensityFunction.EachApplier applier) {
/*  800 */       applier.fill(densities, this);
/*      */     } }
/*      */ 
/*      */   
/*      */   private static interface Positional
/*      */     extends DensityFunction {
/*      */     DensityFunction input();
/*      */     
/*      */     default double sample(DensityFunction.NoisePos pos) {
/*  809 */       return apply(pos, input().sample(pos));
/*      */     }
/*      */ 
/*      */     
/*      */     default void fill(double[] densities, DensityFunction.EachApplier applier) {
/*  814 */       input().fill(densities, applier);
/*      */       
/*  816 */       for (int i = 0; i < densities.length; i++)
/*  817 */         densities[i] = apply(applier.at(i), densities[i]); 
/*      */     }
/*      */     double apply(DensityFunction.NoisePos param1NoisePos, double param1Double); }
/*      */   
/*      */   private static final class RangeChoice extends Record implements DensityFunction { private final DensityFunction input;
/*      */     private final double minInclusive;
/*      */     private final double maxExclusive;
/*      */     private final DensityFunction whenInRange;
/*      */     private final DensityFunction whenOutOfRange;
/*      */     public static final MapCodec<RangeChoice> RANGE_CHOICE_CODEC;
/*  827 */     public static final CodecHolder<RangeChoice> CODEC_HOLDER = DensityFunctionTypes.holderOf(RANGE_CHOICE_CODEC); static { RANGE_CHOICE_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DensityFunction.FUNCTION_CODEC.fieldOf("input").forGetter(RangeChoice::input), (App)DensityFunctionTypes.CONSTANT_RANGE.fieldOf("min_inclusive").forGetter(RangeChoice::minInclusive), (App)DensityFunctionTypes.CONSTANT_RANGE.fieldOf("max_exclusive").forGetter(RangeChoice::maxExclusive), (App)DensityFunction.FUNCTION_CODEC.fieldOf("when_in_range").forGetter(RangeChoice::whenInRange), (App)DensityFunction.FUNCTION_CODEC.fieldOf("when_out_of_range").forGetter(RangeChoice::whenOutOfRange)).apply((Applicative)instance, RangeChoice::new)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public double sample(DensityFunction.NoisePos pos) {
/*  840 */       double d = this.input.sample(pos);
/*  841 */       return (d >= this.minInclusive && d < this.maxExclusive) ? this.whenInRange.sample(pos) : this.whenOutOfRange.sample(pos);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fill(double[] densities, DensityFunction.EachApplier applier) {
/*  846 */       this.input.fill(densities, applier);
/*      */       
/*  848 */       for (int i = 0; i < densities.length; i++) {
/*  849 */         double d = densities[i];
/*  850 */         if (d >= this.minInclusive && d < this.maxExclusive) {
/*  851 */           densities[i] = this.whenInRange.sample(applier.at(i));
/*      */         } else {
/*  853 */           densities[i] = this.whenOutOfRange.sample(applier.at(i));
/*      */         } 
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) {
/*  860 */       return visitor.apply(new RangeChoice(this.input.apply(visitor), this.minInclusive, this.maxExclusive, this.whenInRange.apply(visitor), this.whenOutOfRange.apply(visitor)));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public double minValue() {
/*  869 */       return Math.min(this.whenInRange.minValue(), this.whenOutOfRange.minValue());
/*      */     }
/*      */ 
/*      */     
/*      */     public double maxValue() {
/*  874 */       return Math.max(this.whenInRange.maxValue(), this.whenOutOfRange.maxValue());
/*      */     }
/*      */     
/*      */     public CodecHolder<? extends DensityFunction> getCodecHolder()
/*      */     {
/*  879 */       return (CodecHolder)CODEC_HOLDER;
/*      */     } RangeChoice(DensityFunction densityFunction, double d, double e, DensityFunction densityFunction2, DensityFunction densityFunction3) { this.input = densityFunction; this.minInclusive = d; this.maxExclusive = e; this.whenInRange = densityFunction2; this.whenOutOfRange = densityFunction3; } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$RangeChoice;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$RangeChoice; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$RangeChoice;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$RangeChoice; } public final boolean equals(Object object) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$RangeChoice;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$RangeChoice;
/*      */       //   0	8	1	object	Ljava/lang/Object; } public DensityFunction input() { return this.input; }
/*      */     public double minInclusive() { return this.minInclusive; }
/*      */     public double maxExclusive() { return this.maxExclusive; }
/*      */     public DensityFunction whenInRange() { return this.whenInRange; }
/*      */     public DensityFunction whenOutOfRange() { return this.whenOutOfRange; } }
/*      */   @Debug public static final class RegistryEntryHolder extends Record implements DensityFunction { private final RegistryEntry<DensityFunction> function;
/*      */     public RegistryEntryHolder(RegistryEntry<DensityFunction> registryEntry) { this.function = registryEntry; }
/*  887 */     public double sample(DensityFunction.NoisePos pos) { return ((DensityFunction)this.function.value()).sample(pos); }
/*      */ 
/*      */ 
/*      */     
/*      */     public void fill(double[] densities, DensityFunction.EachApplier applier) {
/*  892 */       ((DensityFunction)this.function.value()).fill(densities, applier);
/*      */     }
/*      */ 
/*      */     
/*      */     public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) {
/*  897 */       return visitor.apply(new RegistryEntryHolder((RegistryEntry<DensityFunction>)new RegistryEntry.Direct(((DensityFunction)this.function.value()).apply(visitor))));
/*      */     }
/*      */ 
/*      */     
/*      */     public double minValue() {
/*  902 */       return this.function.hasKeyAndValue() ? ((DensityFunction)this.function.value()).minValue() : Double.NEGATIVE_INFINITY;
/*      */     }
/*      */ 
/*      */     
/*      */     public double maxValue() {
/*  907 */       return this.function.hasKeyAndValue() ? ((DensityFunction)this.function.value()).maxValue() : Double.POSITIVE_INFINITY;
/*      */     }
/*      */     
/*      */     public CodecHolder<? extends DensityFunction> getCodecHolder()
/*      */     {
/*  912 */       throw new UnsupportedOperationException("Calling .codec() on HolderHolder"); } public final String toString() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$RegistryEntryHolder;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$RegistryEntryHolder;
/*      */     } public final int hashCode() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$RegistryEntryHolder;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$RegistryEntryHolder;
/*      */     } public final boolean equals(Object object) {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$RegistryEntryHolder;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$RegistryEntryHolder;
/*      */       //   0	8	1	object	Ljava/lang/Object;
/*      */     } public RegistryEntry<DensityFunction> function() {
/*      */       return this.function;
/*      */     } } protected static final class Shift extends Record implements Offset { private final DensityFunction.Noise offsetNoise; static final CodecHolder<Shift> CODEC_HOLDER = DensityFunctionTypes.holderOf(DensityFunction.Noise.CODEC, Shift::new, Shift::offsetNoise); protected Shift(DensityFunction.Noise noise) {
/*      */       this.offsetNoise = noise;
/*      */     } public double sample(DensityFunction.NoisePos pos) {
/*  923 */       return sample(pos.blockX(), pos.blockY(), pos.blockZ());
/*      */     }
/*      */ 
/*      */     
/*      */     public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) {
/*  928 */       return visitor.apply(new Shift(visitor.apply(this.offsetNoise)));
/*      */     }
/*      */     
/*      */     public CodecHolder<? extends DensityFunction> getCodecHolder()
/*      */     {
/*  933 */       return (CodecHolder)CODEC_HOLDER; } public final String toString() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Shift;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Shift;
/*      */     } public final int hashCode() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Shift;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Shift;
/*      */     } public final boolean equals(Object object) {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Shift;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Shift;
/*      */       //   0	8	1	object	Ljava/lang/Object;
/*      */     } public DensityFunction.Noise offsetNoise() {
/*      */       return this.offsetNoise;
/*      */     } } protected static final class ShiftA extends Record implements Offset { private final DensityFunction.Noise offsetNoise; static final CodecHolder<ShiftA> CODEC_HOLDER = DensityFunctionTypes.holderOf(DensityFunction.Noise.CODEC, ShiftA::new, ShiftA::offsetNoise); protected ShiftA(DensityFunction.Noise noise) {
/*      */       this.offsetNoise = noise;
/*      */     } public double sample(DensityFunction.NoisePos pos) {
/*  944 */       return sample(pos.blockX(), 0.0D, pos.blockZ());
/*      */     }
/*      */ 
/*      */     
/*      */     public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) {
/*  949 */       return visitor.apply(new ShiftA(visitor.apply(this.offsetNoise)));
/*      */     }
/*      */     
/*      */     public CodecHolder<? extends DensityFunction> getCodecHolder()
/*      */     {
/*  954 */       return (CodecHolder)CODEC_HOLDER; } public final String toString() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftA;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftA;
/*      */     } public final int hashCode() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftA;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftA;
/*      */     } public final boolean equals(Object object) {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftA;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftA;
/*      */       //   0	8	1	object	Ljava/lang/Object;
/*      */     } public DensityFunction.Noise offsetNoise() {
/*      */       return this.offsetNoise;
/*      */     } } protected static final class ShiftB extends Record implements Offset { private final DensityFunction.Noise offsetNoise; static final CodecHolder<ShiftB> CODEC_HOLDER = DensityFunctionTypes.holderOf(DensityFunction.Noise.CODEC, ShiftB::new, ShiftB::offsetNoise); protected ShiftB(DensityFunction.Noise noise) {
/*      */       this.offsetNoise = noise;
/*      */     } public double sample(DensityFunction.NoisePos pos) {
/*  965 */       return sample(pos.blockZ(), pos.blockX(), 0.0D);
/*      */     }
/*      */ 
/*      */     
/*      */     public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) {
/*  970 */       return visitor.apply(new ShiftB(visitor.apply(this.offsetNoise)));
/*      */     }
/*      */     
/*      */     public CodecHolder<? extends DensityFunction> getCodecHolder()
/*      */     {
/*  975 */       return (CodecHolder)CODEC_HOLDER; } public final String toString() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftB;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftB;
/*      */     } public final int hashCode() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftB;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftB;
/*      */     } public final boolean equals(Object object) {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftB;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftB;
/*      */       //   0	8	1	object	Ljava/lang/Object;
/*      */     } public DensityFunction.Noise offsetNoise() {
/*      */       return this.offsetNoise;
/*  983 */     } } protected static final class ShiftedNoise extends Record implements DensityFunction { private final DensityFunction shiftX; private final DensityFunction shiftY; private final DensityFunction shiftZ; private final double xzScale; private final double yScale; private final DensityFunction.Noise noise; private static final MapCodec<ShiftedNoise> SHIFTED_NOISE_CODEC; public static final CodecHolder<ShiftedNoise> CODEC_HOLDER = DensityFunctionTypes.holderOf(SHIFTED_NOISE_CODEC); static { SHIFTED_NOISE_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DensityFunction.FUNCTION_CODEC.fieldOf("shift_x").forGetter(ShiftedNoise::shiftX), (App)DensityFunction.FUNCTION_CODEC.fieldOf("shift_y").forGetter(ShiftedNoise::shiftY), (App)DensityFunction.FUNCTION_CODEC.fieldOf("shift_z").forGetter(ShiftedNoise::shiftZ), (App)Codec.DOUBLE.fieldOf("xz_scale").forGetter(ShiftedNoise::xzScale), (App)Codec.DOUBLE.fieldOf("y_scale").forGetter(ShiftedNoise::yScale), (App)DensityFunction.Noise.CODEC.fieldOf("noise").forGetter(ShiftedNoise::noise)).apply((Applicative)instance, ShiftedNoise::new)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public double sample(DensityFunction.NoisePos pos) {
/*  997 */       double d = pos.blockX() * this.xzScale + this.shiftX.sample(pos);
/*  998 */       double e = pos.blockY() * this.yScale + this.shiftY.sample(pos);
/*  999 */       double f = pos.blockZ() * this.xzScale + this.shiftZ.sample(pos);
/* 1000 */       return this.noise.sample(d, e, f);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fill(double[] densities, DensityFunction.EachApplier applier) {
/* 1005 */       applier.fill(densities, this);
/*      */     }
/*      */ 
/*      */     
/*      */     public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) {
/* 1010 */       return visitor.apply(new ShiftedNoise(this.shiftX
/*      */             
/* 1012 */             .apply(visitor), this.shiftY.apply(visitor), this.shiftZ.apply(visitor), this.xzScale, this.yScale, visitor.apply(this.noise)));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public double minValue() {
/* 1019 */       return -maxValue();
/*      */     }
/*      */ 
/*      */     
/*      */     public double maxValue() {
/* 1024 */       return this.noise.getMaxValue();
/*      */     }
/*      */     
/*      */     public CodecHolder<? extends DensityFunction> getCodecHolder()
/*      */     {
/* 1029 */       return (CodecHolder)CODEC_HOLDER;
/*      */     } protected ShiftedNoise(DensityFunction densityFunction, DensityFunction densityFunction2, DensityFunction densityFunction3, double d, double e, DensityFunction.Noise noise) { this.shiftX = densityFunction;
/*      */       this.shiftY = densityFunction2;
/*      */       this.shiftZ = densityFunction3;
/*      */       this.xzScale = d;
/*      */       this.yScale = e;
/*      */       this.noise = noise; } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftedNoise;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftedNoise; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftedNoise;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftedNoise; }
/*      */     public final boolean equals(Object object) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftedNoise;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$ShiftedNoise;
/*      */       //   0	8	1	object	Ljava/lang/Object; }
/*      */     public DensityFunction shiftX() { return this.shiftX; }
/*      */     public DensityFunction shiftY() { return this.shiftY; }
/*      */     public DensityFunction shiftZ() { return this.shiftZ; }
/*      */     public double xzScale() { return this.xzScale; }
/*      */     public double yScale() { return this.yScale; }
/*      */     public DensityFunction.Noise noise() { return this.noise; } }
/*      */   public static final class Spline extends Record implements DensityFunction { private final net.minecraft.util.math.Spline<SplinePos, DensityFunctionWrapper> spline; private static final Codec<net.minecraft.util.math.Spline<SplinePos, DensityFunctionWrapper>> SPLINE_CODEC = net.minecraft.util.math.Spline.createCodec(DensityFunctionWrapper.CODEC); private static final MapCodec<Spline> SPLINE_FUNCTION_CODEC = SPLINE_CODEC.fieldOf("spline").xmap(Spline::new, Spline::spline); public static final CodecHolder<Spline> CODEC_HOLDER = DensityFunctionTypes.holderOf(SPLINE_FUNCTION_CODEC);
/* 1044 */     public double sample(DensityFunction.NoisePos pos) { return this.spline.apply(new SplinePos(pos)); }
/*      */ 
/*      */ 
/*      */     
/*      */     public double minValue() {
/* 1049 */       return this.spline.min();
/*      */     }
/*      */ 
/*      */     
/*      */     public double maxValue() {
/* 1054 */       return this.spline.max();
/*      */     }
/*      */ 
/*      */     
/*      */     public void fill(double[] densities, DensityFunction.EachApplier applier) {
/* 1059 */       applier.fill(densities, this);
/*      */     }
/*      */ 
/*      */     
/*      */     public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) {
/* 1064 */       return visitor.apply(new Spline(this.spline.apply(densityFunctionWrapper -> densityFunctionWrapper.apply(densityFunctionVisitor))));
/*      */     }
/*      */     
/*      */     public CodecHolder<? extends DensityFunction> getCodecHolder()
/*      */     {
/* 1069 */       return (CodecHolder)CODEC_HOLDER;
/*      */     }
/*      */     public Spline(net.minecraft.util.math.Spline<SplinePos, DensityFunctionWrapper> spline) { this.spline = spline; }
/*      */     public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline; }
/*      */     public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline; }
/*      */     public final boolean equals(Object object) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline;
/*      */       //   0	8	1	object	Ljava/lang/Object; } public net.minecraft.util.math.Spline<SplinePos, DensityFunctionWrapper> spline() { return this.spline; } public static final class SplinePos extends Record {
/*      */       private final DensityFunction.NoisePos context; public SplinePos(DensityFunction.NoisePos noisePos) { this.context = noisePos; } public final String toString() { // Byte code:
/*      */         //   0: aload_0
/*      */         //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$SplinePos;)Ljava/lang/String;
/*      */         //   6: areturn
/*      */         // Local variable table:
/*      */         //   start	length	slot	name	descriptor
/*      */         //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$SplinePos; } public final int hashCode() { // Byte code:
/*      */         //   0: aload_0
/*      */         //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$SplinePos;)I
/*      */         //   6: ireturn
/*      */         // Local variable table:
/*      */         //   start	length	slot	name	descriptor
/*      */         //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$SplinePos; } public final boolean equals(Object object) { // Byte code:
/*      */         //   0: aload_0
/*      */         //   1: aload_1
/*      */         //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$SplinePos;Ljava/lang/Object;)Z
/*      */         //   7: ireturn
/*      */         // Local variable table:
/*      */         //   start	length	slot	name	descriptor
/*      */         //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$SplinePos;
/*      */         //   0	8	1	object	Ljava/lang/Object; } public DensityFunction.NoisePos context() { return this.context; }
/*      */     } public static final class DensityFunctionWrapper extends Record implements ToFloatFunction<SplinePos> {
/* 1077 */       private final RegistryEntry<DensityFunction> function; public String toString() { Optional<RegistryKey<DensityFunction>> optional = this.function.getKey();
/* 1078 */         if (optional.isPresent()) {
/* 1079 */           RegistryKey<DensityFunction> registryKey = optional.get();
/* 1080 */           if (registryKey == DensityFunctions.CONTINENTS_OVERWORLD) {
/* 1081 */             return "continents";
/*      */           }
/*      */           
/* 1084 */           if (registryKey == DensityFunctions.EROSION_OVERWORLD) {
/* 1085 */             return "erosion";
/*      */           }
/*      */           
/* 1088 */           if (registryKey == DensityFunctions.RIDGES_OVERWORLD) {
/* 1089 */             return "weirdness";
/*      */           }
/*      */           
/* 1092 */           if (registryKey == DensityFunctions.RIDGES_FOLDED_OVERWORLD) {
/* 1093 */             return "ridges";
/*      */           }
/*      */         } 
/*      */         
/* 1097 */         return "Coordinate[" + String.valueOf(this.function) + "]"; }
/*      */        public static final Codec<DensityFunctionWrapper> CODEC = DensityFunction.REGISTRY_ENTRY_CODEC.xmap(DensityFunctionWrapper::new, DensityFunctionWrapper::function); public DensityFunctionWrapper(RegistryEntry<DensityFunction> registryEntry) {
/*      */         this.function = registryEntry;
/*      */       } public float apply(DensityFunctionTypes.Spline.SplinePos splinePos) {
/* 1101 */         return (float)((DensityFunction)this.function.value()).sample(splinePos.context());
/*      */       }
/*      */ 
/*      */       
/*      */       public float min() {
/* 1106 */         return this.function.hasKeyAndValue() ? (float)((DensityFunction)this.function.value()).minValue() : Float.NEGATIVE_INFINITY;
/*      */       }
/*      */       
/*      */       public float max()
/*      */       {
/* 1111 */         return this.function.hasKeyAndValue() ? (float)((DensityFunction)this.function.value()).maxValue() : Float.POSITIVE_INFINITY;
/*      */       } public final int hashCode() { // Byte code:
/*      */         //   0: aload_0
/*      */         //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$DensityFunctionWrapper;)I
/*      */         //   6: ireturn
/*      */         // Local variable table:
/*      */         //   start	length	slot	name	descriptor
/*      */         //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$DensityFunctionWrapper; } public final boolean equals(Object object) {
/*      */         // Byte code:
/*      */         //   0: aload_0
/*      */         //   1: aload_1
/*      */         //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$DensityFunctionWrapper;Ljava/lang/Object;)Z
/*      */         //   7: ireturn
/*      */         // Local variable table:
/*      */         //   start	length	slot	name	descriptor
/*      */         //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$DensityFunctionWrapper;
/*      */         //   0	8	1	object	Ljava/lang/Object;
/*      */       }
/* 1115 */       public DensityFunctionWrapper apply(DensityFunction.DensityFunctionVisitor visitor) { return new DensityFunctionWrapper((RegistryEntry<DensityFunction>)new RegistryEntry.Direct(((DensityFunction)this.function.value()).apply(visitor))); } public RegistryEntry<DensityFunction> function() { return this.function; } } } public static final class DensityFunctionWrapper extends Record implements ToFloatFunction<Spline.SplinePos> { private final RegistryEntry<DensityFunction> function; public static final Codec<DensityFunctionWrapper> CODEC = DensityFunction.REGISTRY_ENTRY_CODEC.xmap(DensityFunctionWrapper::new, DensityFunctionWrapper::function); public DensityFunctionWrapper(RegistryEntry<DensityFunction> registryEntry) { this.function = registryEntry; } public String toString() { Optional<RegistryKey<DensityFunction>> optional = this.function.getKey(); if (optional.isPresent()) { RegistryKey<DensityFunction> registryKey = optional.get(); if (registryKey == DensityFunctions.CONTINENTS_OVERWORLD) return "continents";  if (registryKey == DensityFunctions.EROSION_OVERWORLD) return "erosion";  if (registryKey == DensityFunctions.RIDGES_OVERWORLD) return "weirdness";  if (registryKey == DensityFunctions.RIDGES_FOLDED_OVERWORLD) return "ridges";  }  return "Coordinate[" + String.valueOf(this.function) + "]"; } public float apply(DensityFunctionTypes.Spline.SplinePos splinePos) { return (float)((DensityFunction)this.function.value()).sample(splinePos.context()); } public float min() { return this.function.hasKeyAndValue() ? (float)((DensityFunction)this.function.value()).minValue() : Float.NEGATIVE_INFINITY; } public float max() { return this.function.hasKeyAndValue() ? (float)((DensityFunction)this.function.value()).maxValue() : Float.POSITIVE_INFINITY; } public DensityFunctionWrapper apply(DensityFunction.DensityFunctionVisitor visitor) { return new DensityFunctionWrapper((RegistryEntry<DensityFunction>)new RegistryEntry.Direct(((DensityFunction)this.function.value()).apply(visitor))); }
/*      */     
/*      */     public final int hashCode() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$DensityFunctionWrapper;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$DensityFunctionWrapper;
/*      */     }
/*      */     public final boolean equals(Object object) {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$DensityFunctionWrapper;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$DensityFunctionWrapper;
/*      */       //   0	8	1	object	Ljava/lang/Object;
/*      */     }
/*      */     public RegistryEntry<DensityFunction> function() {
/*      */       return this.function;
/*      */     } }
/*      */   private static interface Unary extends DensityFunction { DensityFunction input();
/*      */     default double sample(DensityFunction.NoisePos pos) {
/* 1128 */       return apply(input().sample(pos));
/*      */     }
/*      */ 
/*      */     
/*      */     default void fill(double[] densities, DensityFunction.EachApplier applier) {
/* 1133 */       input().fill(densities, applier);
/*      */       
/* 1135 */       for (int i = 0; i < densities.length; i++)
/* 1136 */         densities[i] = apply(densities[i]); 
/*      */     } double apply(double param1Double); }
/*      */   protected static final class UnaryOperation extends Record implements Unary { private final Type type; private final DensityFunction input; private final double minValue; private final double maxValue;
/*      */     protected UnaryOperation(Type type, DensityFunction densityFunction, double d, double e) {
/*      */       this.type = type;
/*      */       this.input = densityFunction;
/*      */       this.minValue = d;
/*      */       this.maxValue = e;
/*      */     }
/*      */     public static UnaryOperation create(Type type, DensityFunction input) {
/* 1146 */       double d = input.minValue();
/* 1147 */       double e = apply(type, d);
/* 1148 */       double f = apply(type, input.maxValue());
/* 1149 */       if (type == Type.ABS || type == Type.SQUARE)
/*      */       {
/* 1151 */         return new UnaryOperation(type, input, Math.max(0.0D, d), Math.max(e, f)); } 
/*      */       return new UnaryOperation(type, input, e, f);
/*      */     }
/*      */     private static double apply(Type type, double density) {
/* 1155 */       switch (type.ordinal()) { default: throw new MatchException(null, null);case 0: case 1: case 2: case 3: return 
/*      */ 
/*      */ 
/*      */             
/* 1159 */             (density > 0.0D) ? density : (density * 0.5D);
/* 1160 */         case 4: return (density > 0.0D) ? density : (density * 0.25D);
/*      */         case 5:
/* 1162 */           break; }  double d = MathHelper.clamp(density, -1.0D, 1.0D);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public double apply(double density) {
/* 1170 */       return apply(this.type, density);
/*      */     }
/*      */     
/*      */     public UnaryOperation apply(DensityFunction.DensityFunctionVisitor densityFunctionVisitor) {
/* 1174 */       return create(this.type, this.input.apply(densityFunctionVisitor));
/*      */     }
/*      */     
/*      */     public CodecHolder<? extends DensityFunction> getCodecHolder()
/*      */     {
/* 1179 */       return (CodecHolder)this.type.codecHolder;
/*      */     } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$UnaryOperation;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$UnaryOperation; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$UnaryOperation;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$UnaryOperation; } public final boolean equals(Object object) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$UnaryOperation;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$UnaryOperation;
/*      */       //   0	8	1	object	Ljava/lang/Object; }
/*      */     public Type type() { return this.type; }
/*      */     public DensityFunction input() { return this.input; }
/*      */     public double minValue() { return this.minValue; }
/*      */     public double maxValue() { return this.maxValue; }
/*      */     enum Type implements StringIdentifiable { ABS("abs"),
/*      */       SQUARE("square"),
/*      */       CUBE("cube"),
/*      */       HALF_NEGATIVE("half_negative"),
/*      */       QUARTER_NEGATIVE("quarter_negative"),
/*      */       SQUEEZE("squeeze"); private final String name; final CodecHolder<DensityFunctionTypes.UnaryOperation> codecHolder;
/*      */       Type(String name) {
/* 1192 */         this.codecHolder = DensityFunctionTypes.holderOf(input -> DensityFunctionTypes.UnaryOperation.create(this, input), DensityFunctionTypes.UnaryOperation::input);
/*      */ 
/*      */ 
/*      */         
/* 1196 */         this.name = name;
/*      */       }
/*      */       
/*      */       public String asString()
/*      */       {
/* 1201 */         return this.name; } } } enum Type implements StringIdentifiable { ABS("abs"), SQUARE("square"), CUBE("cube"), HALF_NEGATIVE("half_negative"), QUARTER_NEGATIVE("quarter_negative"), SQUEEZE("squeeze"); private final String name; final CodecHolder<DensityFunctionTypes.UnaryOperation> codecHolder; Type(String name) { this.codecHolder = DensityFunctionTypes.holderOf(input -> DensityFunctionTypes.UnaryOperation.create(this, input), DensityFunctionTypes.UnaryOperation::input); this.name = name; } public String asString() { return this.name; }
/*      */      }
/*      */ 
/*      */   
/*      */   protected static final class WeirdScaledSampler extends Record implements Positional {
/*      */     private final DensityFunction input;
/*      */     private final DensityFunction.Noise noise;
/*      */     private final RarityValueMapper rarityValueMapper;
/*      */     private static final MapCodec<WeirdScaledSampler> WEIRD_SCALED_SAMPLER_CODEC;
/* 1210 */     public static final CodecHolder<WeirdScaledSampler> CODEC_HOLDER = DensityFunctionTypes.holderOf(WEIRD_SCALED_SAMPLER_CODEC); static { WEIRD_SCALED_SAMPLER_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DensityFunction.FUNCTION_CODEC.fieldOf("input").forGetter(WeirdScaledSampler::input), (App)DensityFunction.Noise.CODEC.fieldOf("noise").forGetter(WeirdScaledSampler::noise), (App)RarityValueMapper.CODEC.fieldOf("rarity_value_mapper").forGetter(WeirdScaledSampler::rarityValueMapper)).apply((Applicative)instance, WeirdScaledSampler::new)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public double apply(DensityFunction.NoisePos pos, double density) {
/* 1223 */       double d = this.rarityValueMapper.scaleFunction.get(density);
/* 1224 */       return d * Math.abs(this.noise.sample(pos.blockX() / d, pos.blockY() / d, pos.blockZ() / d));
/*      */     }
/*      */ 
/*      */     
/*      */     public DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) {
/* 1229 */       return visitor.apply(new WeirdScaledSampler(this.input.apply(visitor), visitor.apply(this.noise), this.rarityValueMapper));
/*      */     }
/*      */ 
/*      */     
/*      */     public double minValue() {
/* 1234 */       return 0.0D;
/*      */     }
/*      */ 
/*      */     
/*      */     public double maxValue() {
/* 1239 */       return this.rarityValueMapper.maxValueMultiplier * this.noise.getMaxValue();
/*      */     }
/*      */     
/*      */     public CodecHolder<? extends DensityFunction> getCodecHolder()
/*      */     {
/* 1244 */       return (CodecHolder)CODEC_HOLDER;
/*      */     } protected WeirdScaledSampler(DensityFunction densityFunction, DensityFunction.Noise noise, RarityValueMapper rarityValueMapper) { this.input = densityFunction;
/*      */       this.noise = noise;
/*      */       this.rarityValueMapper = rarityValueMapper; } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$WeirdScaledSampler;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$WeirdScaledSampler; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$WeirdScaledSampler;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$WeirdScaledSampler; } public final boolean equals(Object object) {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$WeirdScaledSampler;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$WeirdScaledSampler;
/*      */       //   0	8	1	object	Ljava/lang/Object;
/*      */     } public DensityFunction input() {
/*      */       return this.input;
/*      */     } public DensityFunction.Noise noise() {
/*      */       return this.noise;
/*      */     } public RarityValueMapper rarityValueMapper() {
/*      */       return this.rarityValueMapper;
/*      */     }
/*      */     public enum RarityValueMapper implements StringIdentifiable { TYPE1("type_1", DensityFunctions.CaveScaler::scaleTunnels, 2.0D),
/*      */       TYPE2("type_2", DensityFunctions.CaveScaler::scaleCaves, 3.0D); public static final Codec<RarityValueMapper> CODEC = (Codec<RarityValueMapper>)StringIdentifiable.createCodec(RarityValueMapper::values); private final String name; final Double2DoubleFunction scaleFunction; final double maxValueMultiplier;
/*      */       RarityValueMapper(String name, Double2DoubleFunction scaleFunction, double maxValueMultiplier) {
/* 1259 */         this.name = name;
/* 1260 */         this.scaleFunction = scaleFunction;
/* 1261 */         this.maxValueMultiplier = maxValueMultiplier;
/*      */       }
/*      */       
/*      */       public String asString()
/*      */       {
/* 1266 */         return this.name; } static {  } } } public enum RarityValueMapper implements StringIdentifiable { TYPE1("type_1", DensityFunctions.CaveScaler::scaleTunnels, 2.0D), TYPE2("type_2", DensityFunctions.CaveScaler::scaleCaves, 3.0D); public static final Codec<RarityValueMapper> CODEC = (Codec<RarityValueMapper>)StringIdentifiable.createCodec(RarityValueMapper::values); private final String name; final Double2DoubleFunction scaleFunction; final double maxValueMultiplier; RarityValueMapper(String name, Double2DoubleFunction scaleFunction, double maxValueMultiplier) { this.name = name; this.scaleFunction = scaleFunction; this.maxValueMultiplier = maxValueMultiplier; } public String asString() { return this.name; }
/*      */ 
/*      */     
/*      */     static {
/*      */     
/*      */     } }
/*      */   
/*      */   public static interface Wrapper extends DensityFunction { DensityFunctionTypes.Wrapping.Type type();
/*      */     
/*      */     DensityFunction wrapped();
/*      */     
/*      */     default CodecHolder<? extends DensityFunction> getCodecHolder() {
/* 1278 */       return (CodecHolder)(type()).codec;
/*      */     }
/*      */ 
/*      */     
/*      */     default DensityFunction apply(DensityFunction.DensityFunctionVisitor visitor) {
/* 1283 */       return visitor.apply(new DensityFunctionTypes.Wrapping(type(), wrapped().apply(visitor)));
/*      */     } } protected static final class Wrapping extends Record implements Wrapper { private final Type type; private final DensityFunction wrapped;
/*      */     protected Wrapping(Type type, DensityFunction densityFunction) {
/*      */       this.type = type;
/*      */       this.wrapped = densityFunction;
/*      */     }
/*      */     public double sample(DensityFunction.NoisePos pos) {
/* 1290 */       return this.wrapped.sample(pos);
/*      */     }
/*      */ 
/*      */     
/*      */     public void fill(double[] densities, DensityFunction.EachApplier applier) {
/* 1295 */       this.wrapped.fill(densities, applier);
/*      */     }
/*      */ 
/*      */     
/*      */     public double minValue() {
/* 1300 */       return this.wrapped.minValue();
/*      */     }
/*      */     
/*      */     public double maxValue()
/*      */     {
/* 1305 */       return this.wrapped.maxValue();
/*      */     } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Wrapping;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Wrapping; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Wrapping;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Wrapping; } public final boolean equals(Object object) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Wrapping;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Wrapping;
/*      */       //   0	8	1	object	Ljava/lang/Object; } public Type type() {
/*      */       return this.type;
/*      */     } public DensityFunction wrapped() {
/*      */       return this.wrapped;
/*      */     }
/*      */     enum Type implements StringIdentifiable { INTERPOLATED("interpolated"),
/*      */       FLAT_CACHE("flat_cache"),
/*      */       CACHE2D("cache_2d"),
/*      */       CACHE_ONCE("cache_once"),
/*      */       CACHE_ALL_IN_CELL("cache_all_in_cell"); private final String name; final CodecHolder<DensityFunctionTypes.Wrapper> codec;
/*      */       Type(String name) {
/* 1317 */         this.codec = DensityFunctionTypes.holderOf(densityFunction -> new DensityFunctionTypes.Wrapping(this, densityFunction), DensityFunctionTypes.Wrapper::wrapped);
/*      */ 
/*      */ 
/*      */         
/* 1321 */         this.name = name;
/*      */       }
/*      */       
/*      */       public String asString()
/*      */       {
/* 1326 */         return this.name; } } } enum Type implements StringIdentifiable { INTERPOLATED("interpolated"), FLAT_CACHE("flat_cache"), CACHE2D("cache_2d"), CACHE_ONCE("cache_once"), CACHE_ALL_IN_CELL("cache_all_in_cell"); private final String name; final CodecHolder<DensityFunctionTypes.Wrapper> codec; Type(String name) { this.codec = DensityFunctionTypes.holderOf(densityFunction -> new DensityFunctionTypes.Wrapping(this, densityFunction), DensityFunctionTypes.Wrapper::wrapped); this.name = name; } public String asString() { return this.name; }
/*      */      }
/*      */   private static final class YClampedGradient extends Record implements DensityFunction.Base { private final int fromY;
/*      */     private final int toY;
/*      */     private final double fromValue;
/*      */     private final double toValue;
/*      */     private static final MapCodec<YClampedGradient> Y_CLAMPED_GRADIENT_CODEC;
/* 1333 */     public static final CodecHolder<YClampedGradient> CODEC_HOLDER = DensityFunctionTypes.holderOf(Y_CLAMPED_GRADIENT_CODEC); static { Y_CLAMPED_GRADIENT_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.intRange(DimensionType.MIN_HEIGHT * 2, DimensionType.MAX_COLUMN_HEIGHT * 2).fieldOf("from_y").forGetter(YClampedGradient::fromY), (App)Codec.intRange(DimensionType.MIN_HEIGHT * 2, DimensionType.MAX_COLUMN_HEIGHT * 2).fieldOf("to_y").forGetter(YClampedGradient::toY), (App)DensityFunctionTypes.CONSTANT_RANGE.fieldOf("from_value").forGetter(YClampedGradient::fromValue), (App)DensityFunctionTypes.CONSTANT_RANGE.fieldOf("to_value").forGetter(YClampedGradient::toValue)).apply((Applicative)instance, YClampedGradient::new)); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public double sample(DensityFunction.NoisePos pos) {
/* 1347 */       return MathHelper.clampedMap(pos.blockY(), this.fromY, this.toY, this.fromValue, this.toValue);
/*      */     }
/*      */ 
/*      */     
/*      */     public double minValue() {
/* 1352 */       return Math.min(this.fromValue, this.toValue);
/*      */     }
/*      */ 
/*      */     
/*      */     public double maxValue() {
/* 1357 */       return Math.max(this.fromValue, this.toValue);
/*      */     }
/*      */ 
/*      */     
/*      */     public CodecHolder<? extends DensityFunction> getCodecHolder() {
/* 1362 */       return (CodecHolder)CODEC_HOLDER;
/*      */     }
/*      */     
/*      */     YClampedGradient(int i, int j, double d, double e) {
/*      */       this.fromY = i;
/*      */       this.toY = j;
/*      */       this.fromValue = d;
/*      */       this.toValue = e;
/*      */     }
/*      */     
/*      */     public final String toString() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$YClampedGradient;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$YClampedGradient;
/*      */     }
/*      */     
/*      */     public final int hashCode() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$YClampedGradient;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$YClampedGradient;
/*      */     }
/*      */     
/*      */     public final boolean equals(Object object) {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$YClampedGradient;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$YClampedGradient;
/*      */       //   0	8	1	object	Ljava/lang/Object;
/*      */     }
/*      */     
/*      */     public int fromY() {
/*      */       return this.fromY;
/*      */     }
/*      */     
/*      */     public int toY() {
/*      */       return this.toY;
/*      */     }
/*      */     
/*      */     public double fromValue() {
/*      */       return this.fromValue;
/*      */     }
/*      */     
/*      */     public double toValue() {
/*      */       return this.toValue;
/*      */     } }
/*      */ 
/*      */   
/*      */   public static final class SplinePos extends Record {
/*      */     private final DensityFunction.NoisePos context;
/*      */     
/*      */     public SplinePos(DensityFunction.NoisePos noisePos) {
/*      */       this.context = noisePos;
/*      */     }
/*      */     
/*      */     public final String toString() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$SplinePos;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$SplinePos;
/*      */     }
/*      */     
/*      */     public final int hashCode() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$SplinePos;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$SplinePos;
/*      */     }
/*      */     
/*      */     public final boolean equals(Object object) {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$SplinePos;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/world/gen/densityfunction/DensityFunctionTypes$Spline$SplinePos;
/*      */       //   0	8	1	object	Ljava/lang/Object;
/*      */     }
/*      */     
/*      */     public DensityFunction.NoisePos context() {
/*      */       return this.context;
/*      */     }
/*      */   }
/*      */   
/*      */   enum SpecificType {
/*      */     MUL, ADD;
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\densityfunction\DensityFunctionTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */