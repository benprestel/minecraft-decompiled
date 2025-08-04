/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import net.minecraft.network.PacketByteBuf;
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
/*    */ class null
/*    */   implements PacketCodec<ByteBuf, ChunkPos>
/*    */ {
/*    */   public ChunkPos decode(ByteBuf byteBuf) {
/* 31 */     return PacketByteBuf.readChunkPos(byteBuf);
/*    */   }
/*    */   
/*    */   public void encode(ByteBuf byteBuf, ChunkPos chunkPos) {
/* 35 */     PacketByteBuf.writeChunkPos(byteBuf, chunkPos);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\ChunkPos$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */