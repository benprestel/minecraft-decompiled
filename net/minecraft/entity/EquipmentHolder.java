/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.EquippableComponent;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.loot.LootTable;
/*    */ import net.minecraft.loot.context.LootWorldContext;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface EquipmentHolder
/*    */ {
/*    */   void equipStack(EquipmentSlot paramEquipmentSlot, ItemStack paramItemStack);
/*    */   
/*    */   default void setEquipmentFromTable(EquipmentTable equipmentTable, LootWorldContext parameters) {
/* 22 */     setEquipmentFromTable(equipmentTable.lootTable(), parameters, equipmentTable.slotDropChances());
/*    */   } ItemStack getEquippedStack(EquipmentSlot paramEquipmentSlot);
/*    */   void setEquipmentDropChance(EquipmentSlot paramEquipmentSlot, float paramFloat);
/*    */   default void setEquipmentFromTable(RegistryKey<LootTable> lootTable, LootWorldContext parameters, Map<EquipmentSlot, Float> slotDropChances) {
/* 26 */     setEquipmentFromTable(lootTable, parameters, 0L, slotDropChances);
/*    */   }
/*    */   
/*    */   default void setEquipmentFromTable(RegistryKey<LootTable> lootTable, LootWorldContext parameters, long seed, Map<EquipmentSlot, Float> slotDropChances) {
/* 30 */     LootTable lootTable2 = parameters.getWorld().getServer().getReloadableRegistries().getLootTable(lootTable);
/* 31 */     if (lootTable2 == LootTable.EMPTY)
/* 32 */       return;  ObjectArrayList objectArrayList = lootTable2.generateLoot(parameters, seed);
/* 33 */     List<EquipmentSlot> list2 = new ArrayList<>();
/*    */     
/* 35 */     for (ItemStack itemStack : objectArrayList) {
/* 36 */       EquipmentSlot equipmentSlot = getSlotForStack(itemStack, list2);
/* 37 */       if (equipmentSlot != null) {
/* 38 */         ItemStack itemStack2 = equipmentSlot.split(itemStack);
/* 39 */         equipStack(equipmentSlot, itemStack2);
/* 40 */         Float float_ = slotDropChances.get(equipmentSlot);
/* 41 */         if (float_ != null) {
/* 42 */           setEquipmentDropChance(equipmentSlot, float_.floatValue());
/*    */         }
/*    */         
/* 45 */         list2.add(equipmentSlot);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   default EquipmentSlot getSlotForStack(ItemStack stack, List<EquipmentSlot> slotBlacklist) {
/* 53 */     if (stack.isEmpty()) {
/* 54 */       return null;
/*    */     }
/* 56 */     EquippableComponent equippableComponent = (EquippableComponent)stack.get(DataComponentTypes.EQUIPPABLE);
/* 57 */     if (equippableComponent != null) {
/* 58 */       EquipmentSlot equipmentSlot = equippableComponent.slot();
/* 59 */       if (!slotBlacklist.contains(equipmentSlot)) {
/* 60 */         return equipmentSlot;
/*    */       }
/* 62 */     } else if (!slotBlacklist.contains(EquipmentSlot.MAINHAND)) {
/* 63 */       return EquipmentSlot.MAINHAND;
/*    */     } 
/*    */     
/* 66 */     return null;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\EquipmentHolder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */