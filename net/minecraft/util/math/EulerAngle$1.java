/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements PacketCodec<ByteBuf, EulerAngle>
/*    */ {
/*    */   public EulerAngle decode(ByteBuf byteBuf) {
/* 18 */     return new EulerAngle(byteBuf.readFloat(), byteBuf.readFloat(), byteBuf.readFloat());
/*    */   }
/*    */   
/*    */   public void encode(ByteBuf byteBuf, EulerAngle eulerAngle) {
/* 22 */     byteBuf.writeFloat(eulerAngle.pitch);
/* 23 */     byteBuf.writeFloat(eulerAngle.yaw);
/* 24 */     byteBuf.writeFloat(eulerAngle.roll);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\EulerAngle$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */