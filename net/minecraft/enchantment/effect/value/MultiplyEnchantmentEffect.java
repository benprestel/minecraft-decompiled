/*    */ package net.minecraft.enchantment.effect.value;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.enchantment.EnchantmentLevelBasedValue;
/*    */ 
/*    */ public final class MultiplyEnchantmentEffect extends Record implements EnchantmentValueEffect {
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)EnchantmentLevelBasedValue.CODEC.fieldOf("factor").forGetter(MultiplyEnchantmentEffect::factor)).apply((Applicative)instance, MultiplyEnchantmentEffect::new));
/*    */   }
/*    */   private final EnchantmentLevelBasedValue factor;
/*    */   public static final MapCodec<MultiplyEnchantmentEffect> CODEC;
/*    */   
/*    */   public float apply(int level, Random random, float inputValue) {
/* 17 */     return inputValue * this.factor.getValue(level);
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<MultiplyEnchantmentEffect> getCodec() {
/* 22 */     return CODEC;
/*    */   }
/*    */   
/*    */   public MultiplyEnchantmentEffect(EnchantmentLevelBasedValue enchantmentLevelBasedValue) {
/*    */     this.factor = enchantmentLevelBasedValue;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/value/MultiplyEnchantmentEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/value/MultiplyEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/value/MultiplyEnchantmentEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/value/MultiplyEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/value/MultiplyEnchantmentEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/value/MultiplyEnchantmentEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public EnchantmentLevelBasedValue factor() {
/*    */     return this.factor;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\value\MultiplyEnchantmentEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */