/*    */ package net.minecraft.particle;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SimpleParticleType
/*    */   extends ParticleType<SimpleParticleType>
/*    */   implements ParticleEffect
/*    */ {
/*    */   private final MapCodec<SimpleParticleType> codec;
/*    */   private final PacketCodec<RegistryByteBuf, SimpleParticleType> packetCodec;
/*    */   
/*    */   protected SimpleParticleType(boolean alwaysShow) {
/* 19 */     super(alwaysShow); this.codec = MapCodec.unit(this::getType); this.packetCodec = PacketCodec.unit(this);
/*    */   }
/*    */   
/*    */   public SimpleParticleType getType() {
/* 23 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<SimpleParticleType> getCodec() {
/* 28 */     return this.codec;
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketCodec<RegistryByteBuf, SimpleParticleType> getPacketCodec() {
/* 33 */     return this.packetCodec;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\particle\SimpleParticleType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */