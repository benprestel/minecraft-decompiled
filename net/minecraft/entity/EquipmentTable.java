/*    */ package net.minecraft.entity;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.loot.LootTable;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ 
/*    */ public final class EquipmentTable extends Record {
/*    */   private final RegistryKey<LootTable> lootTable;
/*    */   private final Map<EquipmentSlot, Float> slotDropChances;
/*    */   public static final Codec<Map<EquipmentSlot, Float>> SLOT_DROP_CHANCES_CODEC;
/*    */   public static final Codec<EquipmentTable> CODEC;
/*    */   
/*    */   static {
/* 21 */     SLOT_DROP_CHANCES_CODEC = Codec.either((Codec)Codec.FLOAT, (Codec)Codec.unboundedMap((Codec)EquipmentSlot.CODEC, (Codec)Codec.FLOAT)).xmap(either -> (Map)either.map(EquipmentTable::createSlotDropChances, Function.identity()), map -> { boolean bl = (map.values().stream().distinct().count() == 1L); boolean bl2 = map.keySet().containsAll(EquipmentSlot.VALUES); return (Function)((bl && bl2) ? Either.left(map.values().stream().findFirst().orElse(Float.valueOf(0.0F))) : Either.right(map)); }); CODEC = RecordCodecBuilder.create(instance -> instance.group((App)LootTable.TABLE_KEY.fieldOf("loot_table").forGetter(EquipmentTable::lootTable), (App)SLOT_DROP_CHANCES_CODEC.optionalFieldOf("slot_drop_chances", Map.of()).forGetter(EquipmentTable::slotDropChances)).apply((Applicative)instance, EquipmentTable::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public EquipmentTable(RegistryKey<LootTable> lootTable, float slotDropChances) {
/* 29 */     this(lootTable, createSlotDropChances(slotDropChances));
/*    */   }
/*    */   
/*    */   private static Map<EquipmentSlot, Float> createSlotDropChances(float dropChance) {
/* 33 */     return createSlotDropChances(List.of(EquipmentSlot.values()), dropChance);
/*    */   }
/*    */   
/*    */   private static Map<EquipmentSlot, Float> createSlotDropChances(List<EquipmentSlot> slots, float dropChance) {
/* 37 */     Map<EquipmentSlot, Float> map = Maps.newHashMap();
/*    */     
/* 39 */     for (EquipmentSlot equipmentSlot : slots) {
/* 40 */       map.put(equipmentSlot, Float.valueOf(dropChance));
/*    */     }
/*    */     
/* 43 */     return map;
/*    */   }
/*    */   
/*    */   public EquipmentTable(RegistryKey<LootTable> registryKey, Map<EquipmentSlot, Float> map) {
/*    */     this.lootTable = registryKey;
/*    */     this.slotDropChances = map;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/EquipmentTable;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/EquipmentTable;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/EquipmentTable;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/EquipmentTable;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/EquipmentTable;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/EquipmentTable;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryKey<LootTable> lootTable() {
/*    */     return this.lootTable;
/*    */   }
/*    */   
/*    */   public Map<EquipmentSlot, Float> slotDropChances() {
/*    */     return this.slotDropChances;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\EquipmentTable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */