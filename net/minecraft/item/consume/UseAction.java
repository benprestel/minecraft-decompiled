/*    */ package net.minecraft.item.consume;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ 
/*    */ public enum UseAction
/*    */   implements StringIdentifiable {
/*    */   NONE(0, "none"),
/*    */   EAT(1, "eat"),
/*    */   DRINK(2, "drink"),
/*    */   BLOCK(3, "block"),
/*    */   BOW(4, "bow"),
/*    */   SPEAR(5, "spear"),
/*    */   CROSSBOW(6, "crossbow"),
/*    */   SPYGLASS(7, "spyglass"),
/*    */   TOOT_HORN(8, "toot_horn"),
/*    */   BRUSH(9, "brush"),
/*    */   BUNDLE(10, "bundle");
/*    */   private static final IntFunction<UseAction> BY_ID;
/*    */   public static final Codec<UseAction> CODEC;
/*    */   public static final PacketCodec<ByteBuf, UseAction> PACKET_CODEC;
/*    */   private final int id;
/*    */   private final String name;
/*    */   
/*    */   UseAction(int id, String name) {
/* 31 */     this.id = id;
/* 32 */     this.name = name;
/*    */   }
/*    */   
/*    */   public int getId() {
/* 36 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 41 */     return this.name;
/*    */   }
/*    */   
/*    */   static {
/*    */     BY_ID = ValueLists.createIndexToValueFunction(UseAction::getId, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*    */     CODEC = (Codec<UseAction>)StringIdentifiable.createCodec(UseAction::values);
/*    */     PACKET_CODEC = PacketCodecs.indexed(BY_ID, UseAction::getId);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\consume\UseAction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */