/*    */ package net.minecraft.enchantment;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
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
/*    */ public final class Clamped
/*    */   extends Record
/*    */   implements EnchantmentLevelBasedValue
/*    */ {
/*    */   private final EnchantmentLevelBasedValue value;
/*    */   private final float min;
/*    */   private final float max;
/*    */   public static final MapCodec<Clamped> CODEC;
/*    */   
/*    */   static {
/* 58 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)EnchantmentLevelBasedValue.CODEC.fieldOf("value").forGetter(Clamped::value), (App)Codec.FLOAT.fieldOf("min").forGetter(Clamped::min), (App)Codec.FLOAT.fieldOf("max").forGetter(Clamped::max)).apply((Applicative)instance, Clamped::new)).validate(type -> (type.max <= type.min) ? DataResult.error(()) : DataResult.success(type));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public float getValue(int level) {
/* 66 */     return MathHelper.clamp(this.value.getValue(level), this.min, this.max);
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<Clamped> getCodec() {
/* 71 */     return CODEC;
/*    */   }
/*    */   
/*    */   public Clamped(EnchantmentLevelBasedValue enchantmentLevelBasedValue, float f, float g) {
/*    */     this.value = enchantmentLevelBasedValue;
/*    */     this.min = f;
/*    */     this.max = g;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Clamped;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Clamped;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Clamped;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Clamped;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Clamped;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/EnchantmentLevelBasedValue$Clamped;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public EnchantmentLevelBasedValue value() {
/*    */     return this.value;
/*    */   }
/*    */   
/*    */   public float min() {
/*    */     return this.min;
/*    */   }
/*    */   
/*    */   public float max() {
/*    */     return this.max;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\EnchantmentLevelBasedValue$Clamped.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */