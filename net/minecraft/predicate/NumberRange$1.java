/*    */ package net.minecraft.predicate;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.Optional;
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
/*    */   implements PacketCodec<B, R>
/*    */ {
/*    */   private static final int field_56292 = 1;
/*    */   public static final int field_56289 = 2;
/*    */   
/*    */   null(PacketCodec packetCodec, NumberRange.Factory factory) {}
/*    */   
/*    */   public R decode(B byteBuf) {
/* 56 */     byte b = byteBuf.readByte();
/* 57 */     Optional<T> optional = ((b & 0x1) != 0) ? Optional.<T>of((T)this.field_56290.decode(byteBuf)) : Optional.<T>empty();
/* 58 */     Optional<T> optional2 = ((b & 0x2) != 0) ? Optional.<T>of((T)this.field_56290.decode(byteBuf)) : Optional.<T>empty();
/* 59 */     return (R)this.field_56291.create(optional, optional2);
/*    */   }
/*    */   
/*    */   public void encode(B byteBuf, R numberRange) {
/* 63 */     Optional<T> optional = numberRange.min();
/* 64 */     Optional<T> optional2 = numberRange.max();
/* 65 */     byteBuf.writeByte((optional.isPresent() ? 1 : 0) | (optional2.isPresent() ? 2 : 0));
/* 66 */     optional.ifPresent(number -> packetCodec.encode(byteBuf, number));
/* 67 */     optional2.ifPresent(number -> packetCodec.encode(byteBuf, number));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\NumberRange$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */