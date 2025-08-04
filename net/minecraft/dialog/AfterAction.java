/*    */ package net.minecraft.dialog;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum AfterAction
/*    */   implements StringIdentifiable
/*    */ {
/* 16 */   CLOSE(0, "close"), NONE(1, "none"), WAIT_FOR_RESPONSE(2, "wait_for_response"); public static final IntFunction<AfterAction> INDEX_MAPPER; public static final StringIdentifiable.EnumCodec<AfterAction> CODEC; static { INDEX_MAPPER = ValueLists.createIndexToValueFunction(afterAction -> afterAction.index, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO); CODEC = StringIdentifiable.createCodec(AfterAction::values);
/*    */ 
/*    */     
/* 19 */     PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, afterAction -> afterAction.index); }
/*    */   
/*    */   public static final PacketCodec<ByteBuf, AfterAction> PACKET_CODEC; private final int index; private final String id;
/*    */   
/*    */   AfterAction(int index, String id) {
/* 24 */     this.index = index;
/* 25 */     this.id = id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 30 */     return this.id;
/*    */   }
/*    */   
/*    */   public boolean canUnpause() {
/* 34 */     return (this == CLOSE || this == WAIT_FOR_RESPONSE);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\AfterAction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */