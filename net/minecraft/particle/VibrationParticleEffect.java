/*    */ package net.minecraft.particle;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.world.event.PositionSource;
/*    */ 
/*    */ public class VibrationParticleEffect implements ParticleEffect {
/*    */   private static final Codec<PositionSource> POSITION_SOURCE_CODEC;
/*    */   
/* 17 */   static { POSITION_SOURCE_CODEC = PositionSource.CODEC.validate(positionSource -> (positionSource instanceof net.minecraft.world.event.EntityPositionSource) ? DataResult.error(()) : DataResult.success(positionSource));
/*    */ 
/*    */ 
/*    */     
/* 21 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)POSITION_SOURCE_CODEC.fieldOf("destination").forGetter(VibrationParticleEffect::getVibration), (App)Codec.INT.fieldOf("arrival_in_ticks").forGetter(VibrationParticleEffect::getArrivalInTicks)).apply((Applicative)instance, VibrationParticleEffect::new)); } public static final MapCodec<VibrationParticleEffect> CODEC; public static final PacketCodec<RegistryByteBuf, VibrationParticleEffect> PACKET_CODEC = PacketCodec.tuple(PositionSource.PACKET_CODEC, VibrationParticleEffect::getVibration, PacketCodecs.VAR_INT, VibrationParticleEffect::getArrivalInTicks, VibrationParticleEffect::new);
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private final PositionSource destination;
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private final int arrivalInTicks;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public VibrationParticleEffect(PositionSource destination, int arrivalInTicks) {
/* 38 */     this.destination = destination;
/* 39 */     this.arrivalInTicks = arrivalInTicks;
/*    */   }
/*    */ 
/*    */   
/*    */   public ParticleType<VibrationParticleEffect> getType() {
/* 44 */     return ParticleTypes.VIBRATION;
/*    */   }
/*    */   
/*    */   public PositionSource getVibration() {
/* 48 */     return this.destination;
/*    */   }
/*    */   
/*    */   public int getArrivalInTicks() {
/* 52 */     return this.arrivalInTicks;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\particle\VibrationParticleEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */