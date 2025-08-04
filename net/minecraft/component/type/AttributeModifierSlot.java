/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.function.IntFunction;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ 
/*    */ public enum AttributeModifierSlot implements StringIdentifiable, Iterable<EquipmentSlot> {
/* 16 */   ANY(0, "any", slot -> true), MAINHAND(1, "mainhand", EquipmentSlot.MAINHAND), OFFHAND(2, "offhand", EquipmentSlot.OFFHAND), HAND(2, "offhand", EquipmentSlot.OFFHAND),
/*    */ 
/*    */   
/* 19 */   FEET(4, "feet", EquipmentSlot.FEET), LEGS(5, "legs", EquipmentSlot.LEGS), CHEST(6, "chest", EquipmentSlot.CHEST), HEAD(7, "head", EquipmentSlot.HEAD), ARMOR(8, "armor", EquipmentSlot::isArmorSlot), BODY(9, "body", EquipmentSlot.BODY), SADDLE(10, "saddle", EquipmentSlot.SADDLE); public static final IntFunction<AttributeModifierSlot> ID_TO_VALUE; public static final Codec<AttributeModifierSlot> CODEC; public static final PacketCodec<ByteBuf, AttributeModifierSlot> PACKET_CODEC; private final int id; private final String name; private final Predicate<EquipmentSlot> slotPredicate; private final List<EquipmentSlot> slots; static { HAND = new AttributeModifierSlot("HAND", 3, 3, "hand", slot -> (slot.getType() == EquipmentSlot.Type.HAND)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   static {
/* 29 */     ID_TO_VALUE = ValueLists.createIndexToValueFunction(id -> id.id, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO); CODEC = (Codec<AttributeModifierSlot>)StringIdentifiable.createCodec(AttributeModifierSlot::values);
/*    */ 
/*    */     
/* 32 */     PACKET_CODEC = PacketCodecs.indexed(ID_TO_VALUE, id -> id.id);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   AttributeModifierSlot(int id, String name, Predicate<EquipmentSlot> slotPredicate) {
/* 39 */     this.id = id;
/* 40 */     this.name = name;
/* 41 */     this.slotPredicate = slotPredicate;
/* 42 */     this.slots = EquipmentSlot.VALUES.stream().filter(slotPredicate).toList();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static AttributeModifierSlot forEquipmentSlot(EquipmentSlot slot) {
/* 50 */     switch (null.field_51350[slot.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: case 4: case 5: case 6: case 7: case 8: break; }  return 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 58 */       SADDLE;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String asString() {
/* 64 */     return this.name;
/*    */   }
/*    */   
/*    */   public boolean matches(EquipmentSlot slot) {
/* 68 */     return this.slotPredicate.test(slot);
/*    */   }
/*    */   
/*    */   public List<EquipmentSlot> getSlots() {
/* 72 */     return this.slots;
/*    */   }
/*    */   
/*    */   public Iterator<EquipmentSlot> iterator() {
/* 76 */     return this.slots.iterator();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\AttributeModifierSlot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */