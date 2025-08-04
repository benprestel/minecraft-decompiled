/*    */ package net.minecraft.entity.player;
/*    */ 
/*    */ import net.minecraft.entity.EntityEquipment;
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.item.ItemStack;
/*    */ 
/*    */ public class PlayerEquipment extends EntityEquipment {
/*    */   private final PlayerEntity player;
/*    */   
/*    */   public PlayerEquipment(PlayerEntity player) {
/* 11 */     this.player = player;
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack put(EquipmentSlot slot, ItemStack stack) {
/* 16 */     return (slot == EquipmentSlot.MAINHAND) ? this.player.getInventory().setSelectedStack(stack) : super.put(slot, stack);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack get(EquipmentSlot slot) {
/* 21 */     return (slot == EquipmentSlot.MAINHAND) ? this.player.getInventory().getSelectedStack() : super.get(slot);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isEmpty() {
/* 26 */     return (this.player.getInventory().getSelectedStack().isEmpty() && super.isEmpty());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\player\PlayerEquipment.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */