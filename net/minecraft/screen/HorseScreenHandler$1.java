/*    */ package net.minecraft.screen;
/*    */ 
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.passive.AbstractHorseEntity;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.registry.tag.EntityTypeTags;
/*    */ import net.minecraft.screen.slot.ArmorSlot;
/*    */ import net.minecraft.util.Identifier;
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
/*    */ class null
/*    */   extends ArmorSlot
/*    */ {
/*    */   null(HorseScreenHandler horseScreenHandler, Inventory inventory, LivingEntity livingEntity, EquipmentSlot equipmentSlot, int i, int j, int k, Identifier identifier, AbstractHorseEntity abstractHorseEntity) {
/* 31 */     super(inventory, livingEntity, equipmentSlot, i, j, k, identifier);
/*    */   }
/*    */   public boolean isEnabled() {
/* 34 */     return (this.field_56295.canUseSlot(EquipmentSlot.SADDLE) && this.field_56295.getType().isIn(EntityTypeTags.CAN_EQUIP_SADDLE));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\HorseScreenHandler$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */