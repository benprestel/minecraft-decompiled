/*    */ package net.minecraft.particle;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public final class TrailParticleEffect extends Record implements ParticleEffect {
/*    */   private final Vec3d target;
/*    */   private final int color;
/* 13 */   public static final PacketCodec<RegistryByteBuf, TrailParticleEffect> PACKET_CODEC = PacketCodec.tuple(Vec3d.PACKET_CODEC, TrailParticleEffect::target, PacketCodecs.INTEGER, TrailParticleEffect::color, PacketCodecs.VAR_INT, TrailParticleEffect::duration, TrailParticleEffect::new); private final int duration; public static final MapCodec<TrailParticleEffect> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Vec3d.CODEC.fieldOf("target").forGetter(TrailParticleEffect::target), (App)Codecs.RGB.fieldOf("color").forGetter(TrailParticleEffect::color), (App)Codecs.POSITIVE_INT.fieldOf("duration").forGetter(TrailParticleEffect::duration)).apply((Applicative)instance, TrailParticleEffect::new)); }
/*    */ 
/*    */ 
/*    */   
/*    */   public int duration() {
/*    */     return this.duration;
/*    */   }
/*    */ 
/*    */   
/*    */   public int color() {
/*    */     return this.color;
/*    */   }
/*    */ 
/*    */   
/*    */   public Vec3d target() {
/*    */     return this.target;
/*    */   }
/*    */   
/*    */   public ParticleType<TrailParticleEffect> getType() {
/* 32 */     return ParticleTypes.TRAIL;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/particle/TrailParticleEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/particle/TrailParticleEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/particle/TrailParticleEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/particle/TrailParticleEffect;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/particle/TrailParticleEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/particle/TrailParticleEffect;
/*    */   }
/*    */   
/*    */   public TrailParticleEffect(Vec3d vec3d, int i, int j) {
/*    */     this.target = vec3d;
/*    */     this.color = i;
/*    */     this.duration = j;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\particle\TrailParticleEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */