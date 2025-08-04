/*    */ package net.minecraft.entity.attribute;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public final class EntityAttributeModifier extends Record {
/*    */   private final Identifier id;
/*    */   private final double value;
/* 16 */   public static final Codec<EntityAttributeModifier> CODEC = MAP_CODEC.codec(); private final Operation operation; public static final MapCodec<EntityAttributeModifier> MAP_CODEC; public static final PacketCodec<ByteBuf, EntityAttributeModifier> PACKET_CODEC = PacketCodec.tuple(Identifier.PACKET_CODEC, EntityAttributeModifier::id, PacketCodecs.DOUBLE, EntityAttributeModifier::value, Operation.PACKET_CODEC, EntityAttributeModifier::operation, EntityAttributeModifier::new); static { MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Identifier.CODEC.fieldOf("id").forGetter(EntityAttributeModifier::id), (App)Codec.DOUBLE.fieldOf("amount").forGetter(EntityAttributeModifier::value), (App)Operation.CODEC.fieldOf("operation").forGetter(EntityAttributeModifier::operation)).apply((Applicative)instance, EntityAttributeModifier::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Operation operation() {
/*    */     return this.operation;
/*    */   }
/*    */ 
/*    */   
/*    */   public double value() {
/*    */     return this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   public Identifier id() {
/*    */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/attribute/EntityAttributeModifier;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/attribute/EntityAttributeModifier;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */ 
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/attribute/EntityAttributeModifier;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/attribute/EntityAttributeModifier;
/*    */   }
/*    */ 
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/attribute/EntityAttributeModifier;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/attribute/EntityAttributeModifier;
/*    */   }
/*    */ 
/*    */   
/*    */   public enum Operation
/*    */     implements StringIdentifiable
/*    */   {
/*    */     ADD_VALUE("add_value", 0),
/*    */     ADD_MULTIPLIED_BASE("add_multiplied_base", 1),
/*    */     ADD_MULTIPLIED_TOTAL("add_multiplied_total", 2);
/*    */     
/*    */     public static final IntFunction<Operation> ID_TO_VALUE = ValueLists.createIndexToValueFunction(Operation::getId, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*    */     
/*    */     public static final PacketCodec<ByteBuf, Operation> PACKET_CODEC = PacketCodecs.indexed(ID_TO_VALUE, Operation::getId);
/*    */     
/*    */     public static final Codec<Operation> CODEC = (Codec<Operation>)StringIdentifiable.createCodec(Operation::values);
/*    */     
/*    */     private final String name;
/*    */     
/*    */     private final int id;
/*    */ 
/*    */     
/*    */     Operation(String name, int id) {
/* 70 */       this.name = name;
/* 71 */       this.id = id;
/*    */     }
/*    */     
/*    */     public int getId() {
/* 75 */       return this.id;
/*    */     }
/*    */     static {
/*    */     
/*    */     }
/* 80 */     public String asString() { return this.name; } } public boolean idMatches(Identifier id) { return id.equals(this.id); }
/*    */ 
/*    */   
/*    */   public EntityAttributeModifier(Identifier identifier, double d, Operation operation) {
/*    */     this.id = identifier;
/*    */     this.value = d;
/*    */     this.operation = operation;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\attribute\EntityAttributeModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */