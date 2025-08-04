/*    */ package net.minecraft.particle;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ public abstract class ParticleType<T extends ParticleEffect> {
/*    */   private final boolean alwaysShow;
/*    */   
/*    */   protected ParticleType(boolean alwaysShow) {
/* 11 */     this.alwaysShow = alwaysShow;
/*    */   }
/*    */   
/*    */   public boolean shouldAlwaysSpawn() {
/* 15 */     return this.alwaysShow;
/*    */   }
/*    */   
/*    */   public abstract MapCodec<T> getCodec();
/*    */   
/*    */   public abstract PacketCodec<? super RegistryByteBuf, T> getPacketCodec();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\particle\ParticleType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */