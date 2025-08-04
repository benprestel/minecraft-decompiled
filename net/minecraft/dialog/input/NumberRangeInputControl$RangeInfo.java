/*    */ package net.minecraft.dialog.input;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class RangeInfo
/*    */   extends Record
/*    */ {
/*    */   private final float start;
/*    */   private final float end;
/*    */   private final Optional<Float> initial;
/*    */   private final Optional<Float> step;
/*    */   public static final MapCodec<RangeInfo> CODEC;
/*    */   
/*    */   static {
/* 36 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.FLOAT.fieldOf("start").forGetter(RangeInfo::start), (App)Codec.FLOAT.fieldOf("end").forGetter(RangeInfo::end), (App)Codec.FLOAT.optionalFieldOf("initial").forGetter(RangeInfo::initial), (App)Codecs.POSITIVE_FLOAT.optionalFieldOf("step").forGetter(RangeInfo::step)).apply((Applicative)instance, RangeInfo::new)).validate(rangeInfo -> {
/*    */           if (rangeInfo.initial.isPresent()) {
/*    */             double d = ((Float)rangeInfo.initial.get()).floatValue();
/*    */             double e = Math.min(rangeInfo.start, rangeInfo.end);
/*    */             double f = Math.max(rangeInfo.start, rangeInfo.end);
/*    */             if (d < e || d > f) {
/*    */               return DataResult.error(());
/*    */             }
/*    */           } 
/*    */           return DataResult.success(rangeInfo);
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public float sliderProgressToValue(float sliderProgress) {
/* 58 */     float f = MathHelper.lerp(sliderProgress, this.start, this.end);
/* 59 */     if (this.step.isEmpty()) {
/* 60 */       return f;
/*    */     }
/* 62 */     float g = ((Float)this.step.get()).floatValue();
/* 63 */     float h = getInitialValue();
/* 64 */     float i = f - h;
/* 65 */     int j = Math.round(i / g);
/* 66 */     float k = h + j * g;
/* 67 */     if (!isValueOutOfRange(k)) {
/* 68 */       return k;
/*    */     }
/* 70 */     int l = j - MathHelper.sign(j);
/* 71 */     return h + l * g;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private boolean isValueOutOfRange(float value) {
/* 77 */     float f = valueToSliderProgress(value);
/* 78 */     return (f < 0.0D || f > 1.0D);
/*    */   }
/*    */   
/*    */   private float getInitialValue() {
/* 82 */     return this.initial.isPresent() ? ((Float)this.initial.get()).floatValue() : ((this.start + this.end) / 2.0F);
/*    */   }
/*    */   
/*    */   public float getInitialSliderProgress() {
/* 86 */     float f = getInitialValue();
/* 87 */     return valueToSliderProgress(f);
/*    */   }
/*    */   
/*    */   private float valueToSliderProgress(float value) {
/* 91 */     return (this.start == this.end) ? 0.5F : MathHelper.getLerpProgress(value, this.start, this.end);
/*    */   }
/*    */   
/*    */   public RangeInfo(float f, float g, Optional<Float> optional, Optional<Float> optional2) {
/*    */     this.start = f;
/*    */     this.end = g;
/*    */     this.initial = optional;
/*    */     this.step = optional2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/input/NumberRangeInputControl$RangeInfo;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/input/NumberRangeInputControl$RangeInfo;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/input/NumberRangeInputControl$RangeInfo;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/input/NumberRangeInputControl$RangeInfo;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/input/NumberRangeInputControl$RangeInfo;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/dialog/input/NumberRangeInputControl$RangeInfo;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public float start() {
/*    */     return this.start;
/*    */   }
/*    */   
/*    */   public float end() {
/*    */     return this.end;
/*    */   }
/*    */   
/*    */   public Optional<Float> initial() {
/*    */     return this.initial;
/*    */   }
/*    */   
/*    */   public Optional<Float> step() {
/*    */     return this.step;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\input\NumberRangeInputControl$RangeInfo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */