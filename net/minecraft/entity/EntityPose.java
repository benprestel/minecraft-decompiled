/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum EntityPose
/*    */ {
/*    */   STANDING(0),
/*    */   GLIDING(1),
/*    */   SLEEPING(2),
/*    */   SWIMMING(3),
/*    */   SPIN_ATTACK(4),
/*    */   CROUCHING(5),
/*    */   LONG_JUMPING(6),
/*    */   DYING(7),
/*    */   CROAKING(8),
/*    */   USING_TONGUE(9),
/*    */   SITTING(10),
/*    */   ROARING(11),
/*    */   SNIFFING(12),
/*    */   EMERGING(13),
/*    */   DIGGING(14),
/*    */   SLIDING(15),
/*    */   SHOOTING(16),
/*    */   INHALING(17);
/*    */   public static final IntFunction<EntityPose> INDEX_TO_VALUE;
/*    */   public static final PacketCodec<ByteBuf, EntityPose> PACKET_CODEC;
/*    */   private final int index;
/*    */   
/*    */   EntityPose(int index) {
/* 36 */     this.index = index;
/*    */   }
/*    */   
/*    */   public int getIndex() {
/* 40 */     return this.index;
/*    */   }
/*    */   
/*    */   static {
/*    */     INDEX_TO_VALUE = ValueLists.createIndexToValueFunction(EntityPose::getIndex, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*    */     PACKET_CODEC = PacketCodecs.indexed(INDEX_TO_VALUE, EntityPose::getIndex);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\EntityPose.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */