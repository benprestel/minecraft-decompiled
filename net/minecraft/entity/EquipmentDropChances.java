/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class EquipmentDropChances extends Record {
/*    */   private final Map<EquipmentSlot, Float> byEquipment;
/*    */   public static final float DEFAULT_CHANCE = 0.085F;
/* 13 */   public static final EquipmentDropChances DEFAULT = new EquipmentDropChances(Util.mapEnum(EquipmentSlot.class, slot -> Float.valueOf(0.085F))); public static final float UNHARMED_DROP_THRESHOLD = 1.0F; public static final int GUARANTEED_DROP_CHANCE = 2; public static final Codec<EquipmentDropChances> CODEC = Codec.unboundedMap((Codec)EquipmentSlot.CODEC, Codecs.NON_NEGATIVE_FLOAT).xmap(EquipmentDropChances::getWithDefaultChances, EquipmentDropChances::getWithoutDefaultChances).xmap(EquipmentDropChances::new, EquipmentDropChances::byEquipment);
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static Map<EquipmentSlot, Float> getWithoutDefaultChances(Map<EquipmentSlot, Float> byEquipment) {
/* 19 */     Map<EquipmentSlot, Float> map = new HashMap<>(byEquipment);
/* 20 */     map.values().removeIf(chance -> (chance.floatValue() == 0.085F));
/* 21 */     return map;
/*    */   }
/*    */   
/*    */   private static Map<EquipmentSlot, Float> getWithDefaultChances(Map<EquipmentSlot, Float> byEquipment) {
/* 25 */     return Util.mapEnum(EquipmentSlot.class, slot -> (Float)map.getOrDefault(slot, Float.valueOf(0.085F)));
/*    */   }
/*    */   
/*    */   public EquipmentDropChances withGuaranteed(EquipmentSlot slot) {
/* 29 */     return withChance(slot, 2.0F);
/*    */   }
/*    */   
/*    */   public EquipmentDropChances withChance(EquipmentSlot slot, float chance) {
/* 33 */     if (chance < 0.0F) {
/* 34 */       throw new IllegalArgumentException("Tried to set invalid equipment chance " + chance + " for " + String.valueOf(slot));
/*    */     }
/* 36 */     return (get(slot) == chance) ? this : new EquipmentDropChances(Util.mapEnum(EquipmentSlot.class, slotx -> Float.valueOf((slotx == equipmentSlot) ? f : get(slotx))));
/*    */   }
/*    */ 
/*    */   
/*    */   public float get(EquipmentSlot slot) {
/* 41 */     return ((Float)this.byEquipment.getOrDefault(slot, Float.valueOf(0.085F))).floatValue();
/*    */   }
/*    */   
/*    */   public boolean dropsExactly(EquipmentSlot slot) {
/* 45 */     return (get(slot) > 1.0F);
/*    */   }
/*    */   
/*    */   public EquipmentDropChances(Map<EquipmentSlot, Float> map) {
/*    */     this.byEquipment = map;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/EquipmentDropChances;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/EquipmentDropChances;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/EquipmentDropChances;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/EquipmentDropChances;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/EquipmentDropChances;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/EquipmentDropChances;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Map<EquipmentSlot, Float> byEquipment() {
/*    */     return this.byEquipment;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\EquipmentDropChances.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */