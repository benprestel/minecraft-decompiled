/*     */ package net.minecraft.util.math;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.floats.FloatArrayList;
/*     */ import it.unimi.dsi.fastutil.floats.FloatList;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.IntStream;
/*     */ import net.minecraft.util.annotation.Debug;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.function.ToFloatFunction;
/*     */ import org.apache.commons.lang3.mutable.MutableObject;
/*     */ 
/*     */ public interface Spline<C, I extends ToFloatFunction<C>>
/*     */   extends ToFloatFunction<C> {
/*     */   static <C, I extends ToFloatFunction<C>> Codec<Spline<C, I>> createCodec(Codec<I> locationFunctionCodec) {
/*  27 */     MutableObject<Codec<Spline<C, I>>> mutableObject = new MutableObject();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  33 */     Codec<Serialized<C, I>> codec = RecordCodecBuilder.create(instance -> {
/*     */           Objects.requireNonNull(mutableObject);
/*     */ 
/*     */           
/*     */           return instance.group((App)Codec.FLOAT.fieldOf("location").forGetter(Serialized::location), (App)Codec.lazyInitialized(mutableObject::getValue).fieldOf("value").forGetter(Serialized::value), (App)Codec.FLOAT.fieldOf("derivative").forGetter(Serialized::derivative)).apply((Applicative)instance, ());
/*     */         });
/*     */ 
/*     */     
/*  41 */     Codec<Implementation<C, I>> codec2 = RecordCodecBuilder.create(instance -> instance.group((App)codec.fieldOf("coordinate").forGetter(Implementation::locationFunction), (App)Codecs.nonEmptyList(codec2.listOf()).fieldOf("points").forGetter(())).apply((Applicative)instance, ()));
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
/*  66 */     mutableObject.setValue(Codec.either((Codec)Codec.FLOAT, codec2).xmap(either -> (Spline)either.map(FixedFloatFunction::new, ()), spline -> {
/*     */             FixedFloatFunction<C, I> fixedFloatFunction = (FixedFloatFunction<C, I>)spline;
/*     */ 
/*     */ 
/*     */             
/*     */             return (spline instanceof FixedFloatFunction) ? Either.left(Float.valueOf(fixedFloatFunction.value())) : Either.right(spline);
/*     */           }));
/*     */ 
/*     */     
/*  75 */     return (Codec<Spline<C, I>>)mutableObject.getValue();
/*     */   }
/*     */   
/*     */   static <C, I extends ToFloatFunction<C>> Spline<C, I> fixedFloatFunction(float value) {
/*  79 */     return new FixedFloatFunction<>(value);
/*     */   }
/*     */   
/*     */   static <C, I extends ToFloatFunction<C>> Builder<C, I> builder(I locationFunction) {
/*  83 */     return new Builder<>(locationFunction);
/*     */   }
/*     */   
/*     */   static <C, I extends ToFloatFunction<C>> Builder<C, I> builder(I locationFunction, ToFloatFunction<Float> amplifier) {
/*  87 */     return new Builder<>(locationFunction, amplifier);
/*     */   }
/*     */   @Debug
/*     */   String getDebugString();
/*     */   Spline<C, I> apply(Visitor<I> paramVisitor);
/*     */   public static final class Builder<C, I extends ToFloatFunction<C>> { private final I locationFunction; private final ToFloatFunction<Float> amplifier;
/*     */     private final FloatList locations;
/*     */     private final List<Spline<C, I>> values;
/*     */     private final FloatList derivatives;
/*     */     
/*     */     protected Builder(I locationFunction) {
/*  98 */       this(locationFunction, ToFloatFunction.IDENTITY);
/*     */     }
/*     */     
/*     */     protected Builder(I locationFunction, ToFloatFunction<Float> amplifier) {
/* 102 */       this.locations = (FloatList)new FloatArrayList(); this.values = Lists.newArrayList(); this.derivatives = (FloatList)new FloatArrayList(); this.locationFunction = locationFunction;
/* 103 */       this.amplifier = amplifier;
/*     */     }
/*     */     
/*     */     public Builder<C, I> add(float location, float value) {
/* 107 */       return addPoint(location, new Spline.FixedFloatFunction<>(this.amplifier.apply(Float.valueOf(value))), 0.0F);
/*     */     }
/*     */     
/*     */     public Builder<C, I> add(float location, float value, float derivative) {
/* 111 */       return addPoint(location, new Spline.FixedFloatFunction<>(this.amplifier.apply(Float.valueOf(value))), derivative);
/*     */     }
/*     */     
/*     */     public Builder<C, I> add(float location, Spline<C, I> value) {
/* 115 */       return addPoint(location, value, 0.0F);
/*     */     }
/*     */     
/*     */     private Builder<C, I> addPoint(float location, Spline<C, I> value, float derivative) {
/* 119 */       if (!this.locations.isEmpty() && location <= this.locations.getFloat(this.locations.size() - 1)) {
/* 120 */         throw new IllegalArgumentException("Please register points in ascending order");
/*     */       }
/* 122 */       this.locations.add(location);
/* 123 */       this.values.add(value);
/* 124 */       this.derivatives.add(derivative);
/* 125 */       return this;
/*     */     }
/*     */     
/*     */     public Spline<C, I> build()
/*     */     {
/* 130 */       if (this.locations.isEmpty()) {
/* 131 */         throw new IllegalStateException("No elements added");
/*     */       }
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
/* 307 */       return Spline.Implementation.build(this.locationFunction, this.locations.toFloatArray(), (List<Spline<C, I>>)ImmutableList.copyOf(this.values), this.derivatives.toFloatArray()); } } @Debug public static final class FixedFloatFunction<C, I extends ToFloatFunction<C>> extends Record implements Spline<C, I> { private final float value; public FixedFloatFunction(float value) { this.value = value; } public float apply(C x) { return this.value; } public String getDebugString() { return String.format(Locale.ROOT, "k=%.3f", new Object[] { Float.valueOf(this.value) }); } public float min() { return this.value; } public float max() { return this.value; } public Spline<C, I> apply(Spline.Visitor<I> visitor) { return this; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/math/Spline$FixedFloatFunction;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/math/Spline$FixedFloatFunction;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/math/Spline$FixedFloatFunction<TC;TI;>; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/math/Spline$FixedFloatFunction;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/math/Spline$FixedFloatFunction;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/math/Spline$FixedFloatFunction<TC;TI;>; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/math/Spline$FixedFloatFunction;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/math/Spline$FixedFloatFunction;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/* 307 */       //   0	8	0	this	Lnet/minecraft/util/math/Spline$FixedFloatFunction<TC;TI;>; } public float value() { return this.value; } } @Debug public static final class Implementation<C, I extends ToFloatFunction<C>> extends Record implements Spline<C, I> { public Spline<C, I> apply(Spline.Visitor<I> visitor) { return build(visitor.visit(this.locationFunction), this.locations, values().stream().map(value -> value.apply(visitor)).toList(), this.derivatives); }
/*     */ 
/*     */     
/*     */     private final I locationFunction;
/*     */     final float[] locations;
/*     */     private final List<Spline<C, I>> values;
/*     */     private final float[] derivatives;
/*     */     private final float min;
/*     */     private final float max;
/*     */     
/*     */     public Implementation(I toFloatFunction, float[] fs, List<Spline<C, I>> list, float[] gs, float f, float g) {
/*     */       assertParametersValid(fs, list, gs);
/*     */       this.locationFunction = toFloatFunction;
/*     */       this.locations = fs;
/*     */       this.values = list;
/*     */       this.derivatives = gs;
/*     */       this.min = f;
/*     */       this.max = g;
/*     */     }
/*     */     
/*     */     static <C, I extends ToFloatFunction<C>> Implementation<C, I> build(I locationFunction, float[] locations, List<Spline<C, I>> values, float[] derivatives) {
/*     */       assertParametersValid(locations, values, derivatives);
/*     */       int i = locations.length - 1;
/*     */       float f = Float.POSITIVE_INFINITY;
/*     */       float g = Float.NEGATIVE_INFINITY;
/*     */       float h = locationFunction.min();
/*     */       float j = locationFunction.max();
/*     */       if (h < locations[0]) {
/*     */         float k = sampleOutsideRange(h, locations, ((Spline)values.get(0)).min(), derivatives, 0);
/*     */         float l = sampleOutsideRange(h, locations, ((Spline)values.get(0)).max(), derivatives, 0);
/*     */         f = Math.min(f, Math.min(k, l));
/*     */         g = Math.max(g, Math.max(k, l));
/*     */       } 
/*     */       if (j > locations[i]) {
/*     */         float k = sampleOutsideRange(j, locations, ((Spline)values.get(i)).min(), derivatives, i);
/*     */         float l = sampleOutsideRange(j, locations, ((Spline)values.get(i)).max(), derivatives, i);
/*     */         f = Math.min(f, Math.min(k, l));
/*     */         g = Math.max(g, Math.max(k, l));
/*     */       } 
/*     */       for (Spline<C, I> spline : values) {
/*     */         f = Math.min(f, spline.min());
/*     */         g = Math.max(g, spline.max());
/*     */       } 
/*     */       for (int m = 0; m < i; m++) {
/*     */         float l = locations[m];
/*     */         float n = locations[m + 1];
/*     */         float o = n - l;
/*     */         Spline<C, I> spline2 = values.get(m);
/*     */         Spline<C, I> spline3 = values.get(m + 1);
/*     */         float p = spline2.min();
/*     */         float q = spline2.max();
/*     */         float r = spline3.min();
/*     */         float s = spline3.max();
/*     */         float t = derivatives[m];
/*     */         float u = derivatives[m + 1];
/*     */         if (t != 0.0F || u != 0.0F) {
/*     */           float v = t * o;
/*     */           float w = u * o;
/*     */           float x = Math.min(p, r);
/*     */           float y = Math.max(q, s);
/*     */           float z = v - s + p;
/*     */           float aa = v - r + q;
/*     */           float ab = -w + r - q;
/*     */           float ac = -w + s - p;
/*     */           float ad = Math.min(z, ab);
/*     */           float ae = Math.max(aa, ac);
/*     */           f = Math.min(f, x + 0.25F * ad);
/*     */           g = Math.max(g, y + 0.25F * ae);
/*     */         } 
/*     */       } 
/*     */       return new Implementation<>(locationFunction, locations, values, derivatives, f, g);
/*     */     }
/*     */     
/*     */     private static float sampleOutsideRange(float point, float[] locations, float value, float[] derivatives, int i) {
/*     */       float f = derivatives[i];
/*     */       return (f == 0.0F) ? value : (value + f * (point - locations[i]));
/*     */     }
/*     */     
/*     */     private static <C, I extends ToFloatFunction<C>> void assertParametersValid(float[] locations, List<Spline<C, I>> values, float[] derivatives) {
/*     */       if (locations.length != values.size() || locations.length != derivatives.length)
/*     */         throw new IllegalArgumentException("All lengths must be equal, got: " + locations.length + " " + values.size() + " " + derivatives.length); 
/*     */       if (locations.length == 0)
/*     */         throw new IllegalArgumentException("Cannot create a multipoint spline with no points"); 
/*     */     }
/*     */     
/*     */     public float apply(C x) {
/*     */       float f = this.locationFunction.apply(x);
/*     */       int i = findRangeForLocation(this.locations, f);
/*     */       int j = this.locations.length - 1;
/*     */       if (i < 0)
/*     */         return sampleOutsideRange(f, this.locations, ((Spline)this.values.get(0)).apply(x), this.derivatives, 0); 
/*     */       if (i == j)
/*     */         return sampleOutsideRange(f, this.locations, ((Spline)this.values.get(j)).apply(x), this.derivatives, j); 
/*     */       float g = this.locations[i];
/*     */       float h = this.locations[i + 1];
/*     */       float k = (f - g) / (h - g);
/*     */       ToFloatFunction<C> toFloatFunction = this.values.get(i);
/*     */       ToFloatFunction<C> toFloatFunction2 = this.values.get(i + 1);
/*     */       float l = this.derivatives[i];
/*     */       float m = this.derivatives[i + 1];
/*     */       float n = toFloatFunction.apply(x);
/*     */       float o = toFloatFunction2.apply(x);
/*     */       float p = l * (h - g) - o - n;
/*     */       float q = -m * (h - g) + o - n;
/*     */       return MathHelper.lerp(k, n, o) + k * (1.0F - k) * MathHelper.lerp(k, p, q);
/*     */     }
/*     */     
/*     */     private static int findRangeForLocation(float[] locations, float x) {
/*     */       return MathHelper.binarySearch(0, locations.length, i -> (f < fs[i])) - 1;
/*     */     }
/*     */     
/*     */     @VisibleForTesting
/*     */     public String getDebugString() {
/*     */       return "Spline{coordinate=" + String.valueOf(this.locationFunction) + ", locations=" + format(this.locations) + ", derivatives=" + format(this.derivatives) + ", values=" + (String)this.values.stream().map(Spline::getDebugString).collect(Collectors.joining(", ", "[", "]")) + "}";
/*     */     }
/*     */     
/*     */     private String format(float[] values) {
/*     */       return "[" + (String)IntStream.range(0, values.length).mapToDouble(index -> fs[index]).<CharSequence>mapToObj(value -> String.format(Locale.ROOT, "%.3f", new Object[] { Double.valueOf(value) })).collect(Collectors.joining(", ")) + "]";
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/math/Spline$Implementation;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/math/Spline$Implementation;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/math/Spline$Implementation<TC;TI;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/math/Spline$Implementation;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/math/Spline$Implementation;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/math/Spline$Implementation<TC;TI;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/math/Spline$Implementation;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/math/Spline$Implementation;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/util/math/Spline$Implementation<TC;TI;>;
/*     */     }
/*     */     
/*     */     public I locationFunction() {
/*     */       return this.locationFunction;
/*     */     }
/*     */     
/*     */     public float[] locations() {
/*     */       return this.locations;
/*     */     }
/*     */     
/*     */     public List<Spline<C, I>> values() {
/*     */       return this.values;
/*     */     }
/*     */     
/*     */     public float[] derivatives() {
/*     */       return this.derivatives;
/*     */     }
/*     */     
/*     */     public float min() {
/*     */       return this.min;
/*     */     }
/*     */     
/*     */     public float max() {
/*     */       return this.max;
/*     */     } }
/*     */ 
/*     */   
/*     */   static final class Serialized<C, I extends ToFloatFunction<C>> extends Record {
/*     */     private final float location;
/*     */     private final Spline<C, I> value;
/*     */     private final float derivative;
/*     */     
/*     */     Serialized(float f, Spline<C, I> spline, float g) {
/*     */       this.location = f;
/*     */       this.value = spline;
/*     */       this.derivative = g;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/math/Spline$Serialized;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/math/Spline$Serialized;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/math/Spline$Serialized<TC;TI;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/math/Spline$Serialized;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/math/Spline$Serialized;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/math/Spline$Serialized<TC;TI;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/math/Spline$Serialized;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/math/Spline$Serialized;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/util/math/Spline$Serialized<TC;TI;>;
/*     */     }
/*     */     
/*     */     public float location() {
/*     */       return this.location;
/*     */     }
/*     */     
/*     */     public Spline<C, I> value() {
/*     */       return this.value;
/*     */     }
/*     */     
/*     */     public float derivative() {
/*     */       return this.derivative;
/*     */     }
/*     */   }
/*     */   
/*     */   public static interface Visitor<I> {
/*     */     I visit(I param1I);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\Spline.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */