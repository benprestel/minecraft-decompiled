/*    */ package net.minecraft.enchantment.effect.entity;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.random.Random;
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
/*    */ public final class PositionSource
/*    */   extends Record
/*    */ {
/*    */   private final SpawnParticlesEnchantmentEffect.PositionSourceType type;
/*    */   private final float offset;
/*    */   private final float scale;
/*    */   public static final MapCodec<PositionSource> CODEC;
/*    */   
/*    */   static {
/* 87 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SpawnParticlesEnchantmentEffect.PositionSourceType.CODEC.fieldOf("type").forGetter(PositionSource::type), (App)Codec.FLOAT.optionalFieldOf("offset", Float.valueOf(0.0F)).forGetter(PositionSource::offset), (App)Codecs.POSITIVE_FLOAT.optionalFieldOf("scale", Float.valueOf(1.0F)).forGetter(PositionSource::scale)).apply((Applicative)instance, PositionSource::new)).validate(source -> 
/*    */ 
/*    */         
/* 90 */         (source.type() == SpawnParticlesEnchantmentEffect.PositionSourceType.ENTITY_POSITION && source.scale() != 1.0F) ? DataResult.error(()) : DataResult.success(source));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public double getPosition(double entityPosition, double boundingBoxCenter, float boundingBoxSize, Random random) {
/* 96 */     return this.type.getCoordinate(entityPosition, boundingBoxCenter, boundingBoxSize * this.scale, random) + this.offset;
/*    */   }
/*    */   
/*    */   public PositionSource(SpawnParticlesEnchantmentEffect.PositionSourceType positionSourceType, float f, float g) {
/*    */     this.type = positionSourceType;
/*    */     this.offset = f;
/*    */     this.scale = g;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$PositionSource;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$PositionSource;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$PositionSource;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$PositionSource;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$PositionSource;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/enchantment/effect/entity/SpawnParticlesEnchantmentEffect$PositionSource;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public SpawnParticlesEnchantmentEffect.PositionSourceType type() {
/*    */     return this.type;
/*    */   }
/*    */   
/*    */   public float offset() {
/*    */     return this.offset;
/*    */   }
/*    */   
/*    */   public float scale() {
/*    */     return this.scale;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\enchantment\effect\entity\SpawnParticlesEnchantmentEffect$PositionSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */