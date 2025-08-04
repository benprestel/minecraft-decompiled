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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class PlayerInput
/*    */   extends Record
/*    */ {
/*    */   private final boolean forward;
/*    */   private final boolean backward;
/*    */   private final boolean left;
/*    */   private final boolean right;
/*    */   private final boolean jump;
/*    */   private final boolean sneak;
/*    */   private final boolean sprint;
/*    */   private static final byte FORWARD = 1;
/*    */   private static final byte BACKWARD = 2;
/*    */   private static final byte LEFT = 4;
/*    */   private static final byte RIGHT = 8;
/*    */   private static final byte JUMP = 16;
/*    */   private static final byte SNEAK = 32;
/*    */   private static final byte SPRINT = 64;
/*    */   
/* 36 */   public static final PacketCodec<PacketByteBuf, PlayerInput> PACKET_CODEC = new PacketCodec<PacketByteBuf, PlayerInput>() { public PlayerInput decode(PacketByteBuf packetByteBuf) { byte b = packetByteBuf.readByte(); boolean bl = ((b & 0x1) != 0); boolean bl2 = ((b & 0x2) != 0); boolean bl3 = ((b & 0x4) != 0); boolean bl4 = ((b & 0x8) != 0); boolean bl5 = ((b & 0x10) != 0); boolean bl6 = ((b & 0x20) != 0); boolean bl7 = ((b & 0x40) != 0); return new PlayerInput(bl, bl2, bl3, bl4, bl5, bl6, bl7); } public void encode(PacketByteBuf packetByteBuf, PlayerInput playerInput) { byte b = 0; b = (byte)(b | (playerInput.forward() ? 1 : 0)); b = (byte)(b | (playerInput.backward() ? 2 : 0)); b = (byte)(b | (playerInput.left() ? 4 : 0)); b = (byte)(b | (playerInput.right() ? 8 : 0)); b = (byte)(b | (playerInput.jump() ? 16 : 0)); b = (byte)(b | (playerInput.sneak() ? 32 : 0)); b = (byte)(b | (playerInput.sprint() ? 64 : 0)); packetByteBuf.writeByte(b); } }; public static PlayerInput DEFAULT = new PlayerInput(false, false, false, false, false, false, false);
/*    */   
/*    */   public PlayerInput(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7) {
/*    */     this.forward = bl;
/*    */     this.backward = bl2;
/*    */     this.left = bl3;
/*    */     this.right = bl4;
/*    */     this.jump = bl5;
/*    */     this.sneak = bl6;
/*    */     this.sprint = bl7;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/PlayerInput;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/PlayerInput;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/PlayerInput;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/PlayerInput;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/PlayerInput;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/PlayerInput;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public boolean forward() {
/*    */     return this.forward;
/*    */   }
/*    */   
/*    */   public boolean backward() {
/*    */     return this.backward;
/*    */   }
/*    */   
/*    */   public boolean left() {
/*    */     return this.left;
/*    */   }
/*    */   
/*    */   public boolean right() {
/*    */     return this.right;
/*    */   }
/*    */   
/*    */   public boolean jump() {
/*    */     return this.jump;
/*    */   }
/*    */   
/*    */   public boolean sneak() {
/*    */     return this.sneak;
/*    */   }
/*    */   
/*    */   public boolean sprint() {
/*    */     return this.sprint;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\PlayerInput.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */