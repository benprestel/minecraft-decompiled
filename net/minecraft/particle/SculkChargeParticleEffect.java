/*    */ package net.minecraft.particle;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ public final class SculkChargeParticleEffect extends Record implements ParticleEffect {
/*    */   private final float roll;
/*    */   
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.FLOAT.fieldOf("roll").forGetter(())).apply((Applicative)instance, SculkChargeParticleEffect::new)); PACKET_CODEC = PacketCodec.tuple(PacketCodecs.FLOAT, effect -> Float.valueOf(effect.roll), SculkChargeParticleEffect::new);
/*    */   } public static final MapCodec<SculkChargeParticleEffect> CODEC; public static final PacketCodec<RegistryByteBuf, SculkChargeParticleEffect> PACKET_CODEC; public float roll() {
/*    */     return this.roll;
/*    */   }
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/particle/SculkChargeParticleEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/particle/SculkChargeParticleEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   public ParticleType<SculkChargeParticleEffect> getType() {
/* 20 */     return ParticleTypes.SCULK_CHARGE;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/particle/SculkChargeParticleEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/particle/SculkChargeParticleEffect;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/particle/SculkChargeParticleEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/particle/SculkChargeParticleEffect;
/*    */   }
/*    */   
/*    */   public SculkChargeParticleEffect(float f) {
/*    */     this.roll = f;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\particle\SculkChargeParticleEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */