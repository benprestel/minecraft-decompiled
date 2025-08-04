/*     */ package net.minecraft.loot.function;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class BinomialWithBonusCount
/*     */   extends Record
/*     */   implements ApplyBonusLootFunction.Formula
/*     */ {
/*     */   private final int extra;
/*     */   private final float probability;
/*     */   private static final Codec<BinomialWithBonusCount> CODEC;
/*  95 */   public static final ApplyBonusLootFunction.Type TYPE = new ApplyBonusLootFunction.Type(Identifier.ofVanilla("binomial_with_bonus_count"), (Codec)CODEC); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.INT.fieldOf("extra").forGetter(BinomialWithBonusCount::extra), (App)Codec.FLOAT.fieldOf("probability").forGetter(BinomialWithBonusCount::probability)).apply((Applicative)instance, BinomialWithBonusCount::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getValue(Random random, int initialCount, int enchantmentLevel) {
/* 105 */     for (int i = 0; i < enchantmentLevel + this.extra; i++) {
/* 106 */       if (random.nextFloat() < this.probability) {
/* 107 */         initialCount++;
/*     */       }
/*     */     } 
/*     */     
/* 111 */     return initialCount;
/*     */   }
/*     */ 
/*     */   
/*     */   public ApplyBonusLootFunction.Type getType() {
/* 116 */     return TYPE;
/*     */   }
/*     */   
/*     */   BinomialWithBonusCount(int extra, float probability) {
/*     */     this.extra = extra;
/*     */     this.probability = probability;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$BinomialWithBonusCount;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$BinomialWithBonusCount;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$BinomialWithBonusCount;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$BinomialWithBonusCount;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/function/ApplyBonusLootFunction$BinomialWithBonusCount;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/loot/function/ApplyBonusLootFunction$BinomialWithBonusCount;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public int extra() {
/*     */     return this.extra;
/*     */   }
/*     */   
/*     */   public float probability() {
/*     */     return this.probability;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\ApplyBonusLootFunction$BinomialWithBonusCount.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */