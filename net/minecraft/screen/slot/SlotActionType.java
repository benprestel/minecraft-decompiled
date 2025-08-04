/*    */ package net.minecraft.screen.slot;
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
/*    */ public enum SlotActionType
/*    */ {
/*    */   PICKUP(0),
/*    */   QUICK_MOVE(1),
/*    */   SWAP(2),
/*    */   CLONE(3),
/*    */   THROW(4),
/*    */   QUICK_CRAFT(5),
/*    */   PICKUP_ALL(6);
/*    */   private static final IntFunction<SlotActionType> INDEX_MAPPER;
/*    */   public static final PacketCodec<ByteBuf, SlotActionType> PACKET_CODEC;
/*    */   private final int index;
/*    */   
/*    */   SlotActionType(int index) {
/* 54 */     this.index = index;
/*    */   }
/*    */   
/*    */   public int getIndex() {
/* 58 */     return this.index;
/*    */   }
/*    */   
/*    */   static {
/*    */     INDEX_MAPPER = ValueLists.createIndexToValueFunction(SlotActionType::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*    */     PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, SlotActionType::getIndex);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\slot\SlotActionType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */