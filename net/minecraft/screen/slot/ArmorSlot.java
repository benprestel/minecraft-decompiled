/*    */ package net.minecraft.screen.slot;
/*    */ 
/*    */ import net.minecraft.component.EnchantmentEffectComponentTypes;
/*    */ import net.minecraft.enchantment.EnchantmentHelper;
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.util.Identifier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ class ArmorSlot extends Slot {
/*    */   private final LivingEntity entity;
/*    */   private final EquipmentSlot equipmentSlot;
/*    */   @Nullable
/*    */   private final Identifier backgroundSprite;
/*    */   
/*    */   public ArmorSlot(Inventory inventory, LivingEntity entity, EquipmentSlot equipmentSlot, int index, int x, int y, @Nullable Identifier backgroundSprite) {
/* 20 */     super(inventory, index, x, y);
/* 21 */     this.entity = entity;
/* 22 */     this.equipmentSlot = equipmentSlot;
/* 23 */     this.backgroundSprite = backgroundSprite;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setStack(ItemStack stack, ItemStack previousStack) {
/* 28 */     this.entity.onEquipStack(this.equipmentSlot, previousStack, stack);
/* 29 */     super.setStack(stack, previousStack);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMaxItemCount() {
/* 34 */     return 1;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canInsert(ItemStack stack) {
/* 39 */     return this.entity.canEquip(stack, this.equipmentSlot);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isEnabled() {
/* 44 */     return this.entity.canUseSlot(this.equipmentSlot);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canTakeItems(PlayerEntity playerEntity) {
/* 49 */     ItemStack itemStack = getStack();
/* 50 */     if (!itemStack.isEmpty() && !playerEntity.isCreative() && EnchantmentHelper.hasAnyEnchantmentsWith(itemStack, EnchantmentEffectComponentTypes.PREVENT_ARMOR_CHANGE))
/*    */     {
/*    */       
/* 53 */       return false; } 
/* 54 */     return super.canTakeItems(playerEntity);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public Identifier getBackgroundSprite() {
/* 60 */     return this.backgroundSprite;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\slot\ArmorSlot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */