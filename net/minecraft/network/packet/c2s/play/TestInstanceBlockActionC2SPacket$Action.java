/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.function.ValueLists;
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
/*    */ 
/*    */ public enum Action
/*    */ {
/* 63 */   INIT(0), QUERY(1), SET(2), RESET(3), SAVE(4), EXPORT(5), RUN(6); private static final IntFunction<Action> INDEX_MAPPER; static { INDEX_MAPPER = ValueLists.createIndexToValueFunction(action -> action.index, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*    */     
/* 65 */     CODEC = PacketCodecs.indexed(INDEX_MAPPER, action -> action.index); }
/*    */   
/*    */   public static final PacketCodec<ByteBuf, Action> CODEC; private final int index;
/*    */   Action(int index) {
/* 69 */     this.index = index;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\TestInstanceBlockActionC2SPacket$Action.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */