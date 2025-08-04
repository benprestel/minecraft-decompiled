/*   */ package net.minecraft.enchantment.effect;
/*   */ 
/*   */ import com.mojang.serialization.Codec;
/*   */ 
/*   */ public final class DamageImmunityEnchantmentEffect
/*   */   extends Record
/*   */ {
/* 8 */   public static final DamageImmunityEnchantmentEffect INSTANCE = new DamageImmunityEnchantmentEffect(); public static final Codec<DamageImmunityEnchantmentEffect> CODEC = Codec.unit(() -> INSTANCE);
/*   */   
/*   */   public final String toString() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/DamageImmunityEnchantmentEffect;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/DamageImmunityEnchantmentEffect;
/*   */   }
/*   */   
/*   */   public final int hashCode() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/DamageImmunityEnchantmentEffect;)I
/*   */     //   6: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/DamageImmunityEnchantmentEffect;
/*   */   }
/*   */   
/*   */   public final boolean equals(Object object) {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/DamageImmunityEnchantmentEffect;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/DamageImmunityEnchantmentEffect;
/*   */     //   0	8	1	object	Ljava/lang/Object;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\DamageImmunityEnchantmentEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */