/*    */ package net.minecraft.util;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements PacketCodec<PacketByteBuf, PlayerInput>
/*    */ {
/*    */   public void encode(PacketByteBuf packetByteBuf, PlayerInput playerInput) {
/* 16 */     byte b = 0;
/* 17 */     b = (byte)(b | (playerInput.forward() ? 1 : 0));
/* 18 */     b = (byte)(b | (playerInput.backward() ? 2 : 0));
/* 19 */     b = (byte)(b | (playerInput.left() ? 4 : 0));
/* 20 */     b = (byte)(b | (playerInput.right() ? 8 : 0));
/* 21 */     b = (byte)(b | (playerInput.jump() ? 16 : 0));
/* 22 */     b = (byte)(b | (playerInput.sneak() ? 32 : 0));
/* 23 */     b = (byte)(b | (playerInput.sprint() ? 64 : 0));
/* 24 */     packetByteBuf.writeByte(b);
/*    */   }
/*    */   
/*    */   public PlayerInput decode(PacketByteBuf packetByteBuf) {
/* 28 */     byte b = packetByteBuf.readByte();
/* 29 */     boolean bl = ((b & 0x1) != 0);
/* 30 */     boolean bl2 = ((b & 0x2) != 0);
/* 31 */     boolean bl3 = ((b & 0x4) != 0);
/* 32 */     boolean bl4 = ((b & 0x8) != 0);
/* 33 */     boolean bl5 = ((b & 0x10) != 0);
/* 34 */     boolean bl6 = ((b & 0x20) != 0);
/* 35 */     boolean bl7 = ((b & 0x40) != 0);
/* 36 */     return new PlayerInput(bl, bl2, bl3, bl4, bl5, bl6, bl7);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\PlayerInput$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */