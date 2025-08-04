/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ class null
/*    */   implements PacketCodec<ByteBuf, ImmutableBlockBox>
/*    */ {
/*    */   public ImmutableBlockBox decode(ByteBuf byteBuf) {
/* 11 */     return new ImmutableBlockBox(PacketByteBuf.readBlockPos(byteBuf), PacketByteBuf.readBlockPos(byteBuf));
/*    */   }
/*    */   
/*    */   public void encode(ByteBuf byteBuf, ImmutableBlockBox immutableBlockBox) {
/* 15 */     PacketByteBuf.writeBlockPos(byteBuf, immutableBlockBox.min());
/* 16 */     PacketByteBuf.writeBlockPos(byteBuf, immutableBlockBox.max());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\ImmutableBlockBox$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */