/*     */ package net.minecraft.util.math;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Lists;
/*     */ import it.unimi.dsi.fastutil.floats.FloatArrayList;
/*     */ import it.unimi.dsi.fastutil.floats.FloatList;
/*     */ import java.util.List;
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
/*     */ public final class Builder<C, I extends ToFloatFunction<C>>
/*     */ {
/*     */   private final I locationFunction;
/*     */   private final ToFloatFunction<Float> amplifier;
/*     */   private final FloatList locations;
/*     */   private final List<Spline<C, I>> values;
/*     */   private final FloatList derivatives;
/*     */   
/*     */   protected Builder(I locationFunction) {
/*  98 */     this(locationFunction, ToFloatFunction.IDENTITY);
/*     */   }
/*     */   
/*     */   protected Builder(I locationFunction, ToFloatFunction<Float> amplifier) {
/* 102 */     this.locations = (FloatList)new FloatArrayList(); this.values = Lists.newArrayList(); this.derivatives = (FloatList)new FloatArrayList(); this.locationFunction = locationFunction;
/* 103 */     this.amplifier = amplifier;
/*     */   }
/*     */   
/*     */   public Builder<C, I> add(float location, float value) {
/* 107 */     return addPoint(location, new Spline.FixedFloatFunction<>(this.amplifier.apply(Float.valueOf(value))), 0.0F);
/*     */   }
/*     */   
/*     */   public Builder<C, I> add(float location, float value, float derivative) {
/* 111 */     return addPoint(location, new Spline.FixedFloatFunction<>(this.amplifier.apply(Float.valueOf(value))), derivative);
/*     */   }
/*     */   
/*     */   public Builder<C, I> add(float location, Spline<C, I> value) {
/* 115 */     return addPoint(location, value, 0.0F);
/*     */   }
/*     */   
/*     */   private Builder<C, I> addPoint(float location, Spline<C, I> value, float derivative) {
/* 119 */     if (!this.locations.isEmpty() && location <= this.locations.getFloat(this.locations.size() - 1)) {
/* 120 */       throw new IllegalArgumentException("Please register points in ascending order");
/*     */     }
/* 122 */     this.locations.add(location);
/* 123 */     this.values.add(value);
/* 124 */     this.derivatives.add(derivative);
/* 125 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Spline<C, I> build() {
/* 130 */     if (this.locations.isEmpty()) {
/* 131 */       throw new IllegalStateException("No elements added");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 307 */     return Spline.Implementation.build(this.locationFunction, this.locations.toFloatArray(), (List<Spline<C, I>>)ImmutableList.copyOf(this.values), this.derivatives.toFloatArray());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\Spline$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */