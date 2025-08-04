/*    */ package net.minecraft.enchantment.effect.value;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.enchantment.EnchantmentLevelBasedValue;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public final class RemoveBinomialEnchantmentEffect extends Record implements EnchantmentValueEffect {
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)EnchantmentLevelBasedValue.CODEC.fieldOf("chance").forGetter(RemoveBinomialEnchantmentEffect::chance)).apply((Applicative)instance, RemoveBinomialEnchantmentEffect::new));
/*    */   }
/*    */   private final EnchantmentLevelBasedValue chance;
/*    */   public static final MapCodec<RemoveBinomialEnchantmentEffect> CODEC;
/*    */   
/*    */   public float apply(int level, Random random, float inputValue) {
/* 17 */     float f = this.chance.getValue(level);
/* 18 */     int i = 0;
/*    */     
/* 20 */     for (int j = 0; j < inputValue; j++) {
/* 21 */       if (random.nextFloat() < f) {
/* 22 */         i++;
/*    */       }
/*    */     } 
/*    */     
/* 26 */     return inputValue - i;
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<RemoveBinomialEnchantmentEffect> getCodec() {
/* 31 */     return CODEC;
/*    */   }
/*    */   
/*    */   public RemoveBinomialEnchantmentEffect(EnchantmentLevelBasedValue enchantmentLevelBasedValue) {
/*    */     this.chance = enchantmentLevelBasedValue;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/value/RemoveBinomialEnchantmentEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/value/RemoveBinomialEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/value/RemoveBinomialEnchantmentEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/value/RemoveBinomialEnchantmentEffect;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/value/RemoveBinomialEnchantmentEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/value/RemoveBinomialEnchantmentEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public EnchantmentLevelBasedValue chance() {
/*    */     return this.chance;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\value\RemoveBinomialEnchantmentEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */