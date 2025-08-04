/*    */ package net.minecraft.entity.attribute;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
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
/*    */ public enum Operation
/*    */   implements StringIdentifiable
/*    */ {
/*    */   ADD_VALUE("add_value", 0),
/*    */   ADD_MULTIPLIED_BASE("add_multiplied_base", 1),
/*    */   ADD_MULTIPLIED_TOTAL("add_multiplied_total", 2);
/*    */   public static final IntFunction<Operation> ID_TO_VALUE;
/*    */   public static final PacketCodec<ByteBuf, Operation> PACKET_CODEC;
/*    */   public static final Codec<Operation> CODEC;
/*    */   private final String name;
/*    */   private final int id;
/*    */   
/*    */   Operation(String name, int id) {
/* 70 */     this.name = name;
/* 71 */     this.id = id;
/*    */   }
/*    */   
/*    */   public int getId() {
/* 75 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 80 */     return this.name;
/*    */   }
/*    */   
/*    */   static {
/*    */     ID_TO_VALUE = ValueLists.createIndexToValueFunction(Operation::getId, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*    */     PACKET_CODEC = PacketCodecs.indexed(ID_TO_VALUE, Operation::getId);
/*    */     CODEC = (Codec<Operation>)StringIdentifiable.createCodec(Operation::values);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\attribute\EntityAttributeModifier$Operation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */