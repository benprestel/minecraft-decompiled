/*    */ package net.minecraft.entity.data;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.encoding.VarInts;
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
/*    */ class null
/*    */   implements PacketCodec<ByteBuf, Optional<BlockState>>
/*    */ {
/*    */   public void encode(ByteBuf byteBuf, Optional<BlockState> optional) {
/* 65 */     if (optional.isPresent()) {
/* 66 */       VarInts.write(byteBuf, Block.getRawIdFromState(optional.get()));
/*    */     } else {
/* 68 */       VarInts.write(byteBuf, 0);
/*    */     } 
/*    */   }
/*    */   
/*    */   public Optional<BlockState> decode(ByteBuf byteBuf) {
/* 73 */     int i = VarInts.read(byteBuf);
/* 74 */     return (i == 0) ? Optional.empty() : Optional.of(Block.getStateFromRawId(i));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\data\TrackedDataHandlerRegistry$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */