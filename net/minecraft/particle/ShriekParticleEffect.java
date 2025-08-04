/*    */ package net.minecraft.particle;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ public class ShriekParticleEffect implements ParticleEffect {
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.INT.fieldOf("delay").forGetter(())).apply((Applicative)instance, ShriekParticleEffect::new)); PACKET_CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, effect -> Integer.valueOf(effect.delay), ShriekParticleEffect::new);
/*    */   }
/*    */   
/*    */   public static final MapCodec<ShriekParticleEffect> CODEC;
/*    */   public static final PacketCodec<RegistryByteBuf, ShriekParticleEffect> PACKET_CODEC;
/*    */   private final int delay;
/*    */   
/*    */   public ShriekParticleEffect(int delay) {
/* 20 */     this.delay = delay;
/*    */   }
/*    */ 
/*    */   
/*    */   public ParticleType<ShriekParticleEffect> getType() {
/* 25 */     return ParticleTypes.SHRIEK;
/*    */   }
/*    */   
/*    */   public int getDelay() {
/* 29 */     return this.delay;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\particle\ShriekParticleEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */