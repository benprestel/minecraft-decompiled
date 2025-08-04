/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum MapPostProcessingComponent
/*    */ {
/*    */   LOCK(0),
/*    */   SCALE(1);
/*    */   public static final IntFunction<MapPostProcessingComponent> ID_TO_VALUE;
/*    */   public static final PacketCodec<ByteBuf, MapPostProcessingComponent> PACKET_CODEC;
/*    */   private final int id;
/*    */   
/*    */   MapPostProcessingComponent(int id) {
/* 20 */     this.id = id;
/*    */   }
/*    */   
/*    */   public int getId() {
/* 24 */     return this.id;
/*    */   }
/*    */   
/*    */   static {
/*    */     ID_TO_VALUE = ValueLists.createIndexToValueFunction(MapPostProcessingComponent::getId, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*    */     PACKET_CODEC = PacketCodecs.indexed(ID_TO_VALUE, MapPostProcessingComponent::getId);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\MapPostProcessingComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */