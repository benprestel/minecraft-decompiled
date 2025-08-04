/*    */ package net.minecraft.item.equipment;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public enum EquipmentType
/*    */   implements StringIdentifiable {
/*    */   HELMET(EquipmentSlot.HEAD, 11, "helmet"),
/*    */   CHESTPLATE(EquipmentSlot.CHEST, 16, "chestplate"),
/*    */   LEGGINGS(EquipmentSlot.LEGS, 15, "leggings"),
/*    */   BOOTS(EquipmentSlot.FEET, 13, "boots"),
/*    */   BODY(EquipmentSlot.BODY, 16, "body");
/*    */   public static final Codec<EquipmentType> CODEC;
/*    */   private final EquipmentSlot equipmentSlot;
/*    */   private final String name;
/*    */   private final int baseMaxDamage;
/*    */   
/*    */   EquipmentType(EquipmentSlot equipmentSlot, int baseMaxDamage, String name) {
/* 20 */     this.equipmentSlot = equipmentSlot;
/* 21 */     this.name = name;
/* 22 */     this.baseMaxDamage = baseMaxDamage;
/*    */   }
/*    */   
/*    */   public int getMaxDamage(int multiplier) {
/* 26 */     return this.baseMaxDamage * multiplier;
/*    */   }
/*    */   
/*    */   public EquipmentSlot getEquipmentSlot() {
/* 30 */     return this.equipmentSlot;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 34 */     return this.name;
/*    */   }
/*    */ 
/*    */   
/*    */   public String asString() {
/* 39 */     return this.name;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = StringIdentifiable.createBasicCodec(EquipmentType::values);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\equipment\EquipmentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */