/*     */ package net.minecraft.entity;
/*     */ 
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.List;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public enum EquipmentSlot
/*     */   implements StringIdentifiable
/*     */ {
/*     */   public static final int NO_MAX_COUNT = 0;
/*     */   public static final List<EquipmentSlot> VALUES;
/*     */   public static final IntFunction<EquipmentSlot> FROM_INDEX;
/*     */   public static final StringIdentifiable.EnumCodec<EquipmentSlot> CODEC;
/*     */   public static final PacketCodec<ByteBuf, EquipmentSlot> PACKET_CODEC;
/*  40 */   MAINHAND(Type.HAND, 0, 0, "mainhand"), OFFHAND(Type.HAND, 1, 5, "offhand"), FEET(Type.HUMANOID_ARMOR, 0, 1, 1, "feet"), LEGS(Type.HUMANOID_ARMOR, 1, 1, 2, "legs"), CHEST(Type.HUMANOID_ARMOR, 2, 1, 3, "chest"), HEAD(Type.HUMANOID_ARMOR, 3, 1, 4, "head"), BODY(Type.ANIMAL_ARMOR, 0, 1, 6, "body"), SADDLE(Type.SADDLE, 0, 1, 7, "saddle"); static { VALUES = List.of(values()); FROM_INDEX = ValueLists.createIndexToValueFunction(slot -> slot.index, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO); CODEC = StringIdentifiable.createCodec(EquipmentSlot::values);
/*     */ 
/*     */     
/*  43 */     PACKET_CODEC = PacketCodecs.indexed(FROM_INDEX, slot -> slot.index); }
/*     */   
/*     */   private final Type type; private final int entityId;
/*     */   private final int maxCount;
/*     */   private final int index;
/*     */   private final String name;
/*     */   
/*     */   EquipmentSlot(Type type, int entityId, int maxCount, int index, String name) {
/*  51 */     this.type = type;
/*  52 */     this.entityId = entityId;
/*  53 */     this.maxCount = maxCount;
/*  54 */     this.index = index;
/*  55 */     this.name = name;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Type getType() {
/*  70 */     return this.type;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getEntitySlotId() {
/*  85 */     return this.entityId;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getOffsetEntitySlotId(int offset) {
/*  92 */     return offset + this.entityId;
/*     */   }
/*     */   
/*     */   public ItemStack split(ItemStack stack) {
/*  96 */     return (this.maxCount > 0) ? stack.split(this.maxCount) : stack;
/*     */   }
/*     */   
/*     */   public int getIndex() {
/* 100 */     return this.index;
/*     */   }
/*     */   
/*     */   public int getOffsetIndex(int offset) {
/* 104 */     return this.index + offset;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 113 */     return this.name;
/*     */   }
/*     */   
/*     */   public boolean isArmorSlot() {
/* 117 */     return (this.type == Type.HUMANOID_ARMOR || this.type == Type.ANIMAL_ARMOR);
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 122 */     return this.name;
/*     */   }
/*     */   
/*     */   public boolean increasesDroppedExperience() {
/* 126 */     return (this.type != Type.SADDLE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static EquipmentSlot byName(String name) {
/* 136 */     EquipmentSlot equipmentSlot = (EquipmentSlot)CODEC.byId(name);
/* 137 */     if (equipmentSlot != null) {
/* 138 */       return equipmentSlot;
/*     */     }
/* 140 */     throw new IllegalArgumentException("Invalid slot '" + name + "'");
/*     */   }
/*     */   
/*     */   public enum Type {
/*     */     HAND, HUMANOID_ARMOR, ANIMAL_ARMOR, SADDLE;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\EquipmentSlot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */