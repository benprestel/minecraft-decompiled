/*    */ package net.minecraft.item.equipment;
/*    */ 
/*    */ import com.google.common.collect.Maps;
/*    */ import java.util.Map;
/*    */ import net.minecraft.registry.tag.ItemTags;
/*    */ import net.minecraft.sound.SoundEvents;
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
/*    */ public interface ArmorMaterials
/*    */ {
/*    */   private static Map<EquipmentType, Integer> createDefenseMap(int bootsDefense, int leggingsDefense, int chestplateDefense, int helmetDefense, int bodyDefense) {
/* 36 */     return Maps.newEnumMap(Map.of(EquipmentType.BOOTS, 
/*    */           
/* 38 */           Integer.valueOf(bootsDefense), EquipmentType.LEGGINGS, 
/*    */           
/* 40 */           Integer.valueOf(leggingsDefense), EquipmentType.CHESTPLATE, 
/*    */           
/* 42 */           Integer.valueOf(chestplateDefense), EquipmentType.HELMET, 
/*    */           
/* 44 */           Integer.valueOf(helmetDefense), EquipmentType.BODY, 
/*    */           
/* 46 */           Integer.valueOf(bodyDefense))); } public static final ArmorMaterial LEATHER = new ArmorMaterial(5, createDefenseMap(1, 2, 3, 1, 3), 15, SoundEvents.ITEM_ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, ItemTags.REPAIRS_LEATHER_ARMOR, EquipmentAssetKeys.LEATHER), CHAIN = new ArmorMaterial(15, createDefenseMap(1, 4, 5, 2, 4), 12, SoundEvents.ITEM_ARMOR_EQUIP_CHAIN, 0.0F, 0.0F, ItemTags.REPAIRS_CHAIN_ARMOR, EquipmentAssetKeys.CHAINMAIL), IRON = new ArmorMaterial(15, createDefenseMap(2, 5, 6, 2, 5), 9, SoundEvents.ITEM_ARMOR_EQUIP_IRON, 0.0F, 0.0F, ItemTags.REPAIRS_IRON_ARMOR, EquipmentAssetKeys.IRON), GOLD = new ArmorMaterial(7, createDefenseMap(1, 3, 5, 2, 7), 25, SoundEvents.ITEM_ARMOR_EQUIP_GOLD, 0.0F, 0.0F, ItemTags.REPAIRS_GOLD_ARMOR, EquipmentAssetKeys.GOLD), DIAMOND = new ArmorMaterial(33, createDefenseMap(3, 6, 8, 3, 11), 10, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND, 2.0F, 0.0F, ItemTags.REPAIRS_DIAMOND_ARMOR, EquipmentAssetKeys.DIAMOND), TURTLE_SCUTE = new ArmorMaterial(25, createDefenseMap(2, 5, 6, 2, 5), 9, SoundEvents.ITEM_ARMOR_EQUIP_TURTLE, 0.0F, 0.0F, ItemTags.REPAIRS_TURTLE_HELMET, EquipmentAssetKeys.TURTLE_SCUTE), NETHERITE = new ArmorMaterial(37, createDefenseMap(3, 6, 8, 3, 11), 15, SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE, 3.0F, 0.1F, ItemTags.REPAIRS_NETHERITE_ARMOR, EquipmentAssetKeys.NETHERITE), ARMADILLO_SCUTE = new ArmorMaterial(4, createDefenseMap(3, 6, 8, 3, 11), 10, SoundEvents.ITEM_ARMOR_EQUIP_WOLF, 0.0F, 0.0F, ItemTags.REPAIRS_WOLF_ARMOR, EquipmentAssetKeys.ARMADILLO_SCUTE);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\equipment\ArmorMaterials.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */