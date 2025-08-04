/*    */ package net.minecraft.network;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import io.netty.buffer.ByteBufUtil;
/*    */ import io.netty.util.ReferenceCounted;
/*    */ 
/*    */ public final class OpaqueByteBufHolder
/*    */   extends Record
/*    */   implements ReferenceCounted {
/*    */   private final ByteBuf contents;
/*    */   
/*    */   public OpaqueByteBufHolder(ByteBuf buf) {
/* 13 */     this.contents = ByteBufUtil.ensureAccessible(buf);
/*    */   }
/*    */   
/*    */   public static Object pack(Object buf) {
/* 17 */     if (buf instanceof ByteBuf) { ByteBuf byteBuf = (ByteBuf)buf; return new OpaqueByteBufHolder(byteBuf); }  return buf;
/*    */   }
/*    */   
/*    */   public static Object unpack(Object holder) {
/* 21 */     if (holder instanceof OpaqueByteBufHolder) { OpaqueByteBufHolder opaqueByteBufHolder = (OpaqueByteBufHolder)holder; return ByteBufUtil.ensureAccessible(opaqueByteBufHolder.contents); }  return holder;
/*    */   }
/*    */ 
/*    */   
/*    */   public int refCnt() {
/* 26 */     return this.contents.refCnt();
/*    */   }
/*    */   
/*    */   public OpaqueByteBufHolder retain() {
/* 30 */     this.contents.retain();
/* 31 */     return this;
/*    */   }
/*    */   
/*    */   public OpaqueByteBufHolder retain(int i) {
/* 35 */     this.contents.retain(i);
/* 36 */     return this;
/*    */   }
/*    */   
/*    */   public OpaqueByteBufHolder touch() {
/* 40 */     this.contents.touch();
/* 41 */     return this;
/*    */   }
/*    */   
/*    */   public OpaqueByteBufHolder touch(Object object) {
/* 45 */     this.contents.touch(object);
/* 46 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean release() {
/* 51 */     return this.contents.release();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean release(int count) {
/* 56 */     return this.contents.release(count);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/OpaqueByteBufHolder;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/OpaqueByteBufHolder;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/OpaqueByteBufHolder;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/OpaqueByteBufHolder;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/OpaqueByteBufHolder;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/OpaqueByteBufHolder;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public ByteBuf contents() {
/*    */     return this.contents;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\OpaqueByteBufHolder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */