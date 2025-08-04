/*     */ package net.minecraft.util.math;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.IntStream;
/*     */ import net.minecraft.util.annotation.Debug;
/*     */ import net.minecraft.util.function.ToFloatFunction;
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
/*     */ @Debug
/*     */ public final class Implementation<C, I extends ToFloatFunction<C>>
/*     */   extends Record
/*     */   implements Spline<C, I>
/*     */ {
/*     */   private final I locationFunction;
/*     */   final float[] locations;
/*     */   private final List<Spline<C, I>> values;
/*     */   private final float[] derivatives;
/*     */   private final float min;
/*     */   private final float max;
/*     */   
/*     */   public Implementation(I toFloatFunction, float[] fs, List<Spline<C, I>> list, float[] gs, float f, float g) {
/* 172 */     assertParametersValid(fs, list, gs);
/* 173 */     this.locationFunction = toFloatFunction; this.locations = fs; this.values = list; this.derivatives = gs; this.min = f; this.max = g;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <C, I extends ToFloatFunction<C>> Implementation<C, I> build(I locationFunction, float[] locations, List<Spline<C, I>> values, float[] derivatives) {
/* 184 */     assertParametersValid(locations, values, derivatives);
/* 185 */     int i = locations.length - 1;
/* 186 */     float f = Float.POSITIVE_INFINITY;
/* 187 */     float g = Float.NEGATIVE_INFINITY;
/* 188 */     float h = locationFunction.min();
/* 189 */     float j = locationFunction.max();
/* 190 */     if (h < locations[0]) {
/* 191 */       float k = sampleOutsideRange(h, locations, ((Spline)values.get(0)).min(), derivatives, 0);
/* 192 */       float l = sampleOutsideRange(h, locations, ((Spline)values.get(0)).max(), derivatives, 0);
/* 193 */       f = Math.min(f, Math.min(k, l));
/* 194 */       g = Math.max(g, Math.max(k, l));
/*     */     } 
/*     */     
/* 197 */     if (j > locations[i]) {
/* 198 */       float k = sampleOutsideRange(j, locations, ((Spline)values.get(i)).min(), derivatives, i);
/* 199 */       float l = sampleOutsideRange(j, locations, ((Spline)values.get(i)).max(), derivatives, i);
/* 200 */       f = Math.min(f, Math.min(k, l));
/* 201 */       g = Math.max(g, Math.max(k, l));
/*     */     } 
/*     */     
/* 204 */     for (Spline<C, I> spline : values) {
/* 205 */       f = Math.min(f, spline.min());
/* 206 */       g = Math.max(g, spline.max());
/*     */     } 
/*     */     
/* 209 */     for (int m = 0; m < i; m++) {
/* 210 */       float l = locations[m];
/* 211 */       float n = locations[m + 1];
/* 212 */       float o = n - l;
/* 213 */       Spline<C, I> spline2 = values.get(m);
/* 214 */       Spline<C, I> spline3 = values.get(m + 1);
/* 215 */       float p = spline2.min();
/* 216 */       float q = spline2.max();
/* 217 */       float r = spline3.min();
/* 218 */       float s = spline3.max();
/* 219 */       float t = derivatives[m];
/* 220 */       float u = derivatives[m + 1];
/* 221 */       if (t != 0.0F || u != 0.0F) {
/* 222 */         float v = t * o;
/* 223 */         float w = u * o;
/* 224 */         float x = Math.min(p, r);
/* 225 */         float y = Math.max(q, s);
/* 226 */         float z = v - s + p;
/* 227 */         float aa = v - r + q;
/* 228 */         float ab = -w + r - q;
/* 229 */         float ac = -w + s - p;
/* 230 */         float ad = Math.min(z, ab);
/* 231 */         float ae = Math.max(aa, ac);
/* 232 */         f = Math.min(f, x + 0.25F * ad);
/* 233 */         g = Math.max(g, y + 0.25F * ae);
/*     */       } 
/*     */     } 
/*     */     
/* 237 */     return new Implementation<>(locationFunction, locations, values, derivatives, f, g);
/*     */   }
/*     */   
/*     */   private static float sampleOutsideRange(float point, float[] locations, float value, float[] derivatives, int i) {
/* 241 */     float f = derivatives[i];
/* 242 */     return (f == 0.0F) ? value : (value + f * (point - locations[i]));
/*     */   }
/*     */   
/*     */   private static <C, I extends ToFloatFunction<C>> void assertParametersValid(float[] locations, List<Spline<C, I>> values, float[] derivatives) {
/* 246 */     if (locations.length != values.size() || locations.length != derivatives.length)
/* 247 */       throw new IllegalArgumentException("All lengths must be equal, got: " + locations.length + " " + values.size() + " " + derivatives.length); 
/* 248 */     if (locations.length == 0) {
/* 249 */       throw new IllegalArgumentException("Cannot create a multipoint spline with no points");
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public float apply(C x) {
/* 255 */     float f = this.locationFunction.apply(x);
/* 256 */     int i = findRangeForLocation(this.locations, f);
/* 257 */     int j = this.locations.length - 1;
/* 258 */     if (i < 0)
/* 259 */       return sampleOutsideRange(f, this.locations, ((Spline)this.values.get(0)).apply(x), this.derivatives, 0); 
/* 260 */     if (i == j) {
/* 261 */       return sampleOutsideRange(f, this.locations, ((Spline)this.values.get(j)).apply(x), this.derivatives, j);
/*     */     }
/* 263 */     float g = this.locations[i];
/* 264 */     float h = this.locations[i + 1];
/* 265 */     float k = (f - g) / (h - g);
/* 266 */     ToFloatFunction<C> toFloatFunction = this.values.get(i);
/* 267 */     ToFloatFunction<C> toFloatFunction2 = this.values.get(i + 1);
/* 268 */     float l = this.derivatives[i];
/* 269 */     float m = this.derivatives[i + 1];
/* 270 */     float n = toFloatFunction.apply(x);
/* 271 */     float o = toFloatFunction2.apply(x);
/* 272 */     float p = l * (h - g) - o - n;
/* 273 */     float q = -m * (h - g) + o - n;
/* 274 */     return MathHelper.lerp(k, n, o) + k * (1.0F - k) * MathHelper.lerp(k, p, q);
/*     */   }
/*     */ 
/*     */   
/*     */   private static int findRangeForLocation(float[] locations, float x) {
/* 279 */     return MathHelper.binarySearch(0, locations.length, i -> (f < fs[i])) - 1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   public String getDebugString() {
/* 286 */     return "Spline{coordinate=" + String.valueOf(this.locationFunction) + ", locations=" + format(this.locations) + ", derivatives=" + format(this.derivatives) + ", values=" + (String)this.values.stream().map(Spline::getDebugString).collect(Collectors.joining(", ", "[", "]")) + "}";
/*     */   }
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
/*     */   private String format(float[] values) {
/* 300 */     return "[" + (String)IntStream.range(0, values.length).mapToDouble(index -> fs[index]).<CharSequence>mapToObj(value -> String.format(Locale.ROOT, "%.3f", new Object[] { Double.valueOf(value) })).collect(Collectors.joining(", ")) + "]";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Spline<C, I> apply(Spline.Visitor<I> visitor) {
/* 307 */     return build(visitor.visit(this.locationFunction), this.locations, values().stream().map(value -> value.apply(visitor)).toList(), this.derivatives);
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/math/Spline$Implementation;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/util/math/Spline$Implementation;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	7	0	this	Lnet/minecraft/util/math/Spline$Implementation<TC;TI;>;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/math/Spline$Implementation;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/util/math/Spline$Implementation;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	7	0	this	Lnet/minecraft/util/math/Spline$Implementation<TC;TI;>;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/math/Spline$Implementation;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/util/math/Spline$Implementation;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */     // Local variable type table:
/*     */     //   start	length	slot	name	signature
/*     */     //   0	8	0	this	Lnet/minecraft/util/math/Spline$Implementation<TC;TI;>;
/*     */   }
/*     */   
/*     */   public I locationFunction() {
/*     */     return this.locationFunction;
/*     */   }
/*     */   
/*     */   public float[] locations() {
/*     */     return this.locations;
/*     */   }
/*     */   
/*     */   public List<Spline<C, I>> values() {
/*     */     return this.values;
/*     */   }
/*     */   
/*     */   public float[] derivatives() {
/*     */     return this.derivatives;
/*     */   }
/*     */   
/*     */   public float min() {
/*     */     return this.min;
/*     */   }
/*     */   
/*     */   public float max() {
/*     */     return this.max;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\Spline$Implementation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */