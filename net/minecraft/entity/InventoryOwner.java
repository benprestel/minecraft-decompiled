/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.inventory.SimpleInventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.storage.ReadView;
/*    */ import net.minecraft.storage.WriteView;
/*    */ 
/*    */ 
/*    */ public interface InventoryOwner
/*    */ {
/*    */   public static final String INVENTORY_KEY = "Inventory";
/*    */   
/*    */   static void pickUpItem(ServerWorld world, MobEntity entity, InventoryOwner inventoryOwner, ItemEntity item) {
/* 16 */     ItemStack itemStack = item.getStack();
/* 17 */     if (entity.canGather(world, itemStack)) {
/* 18 */       SimpleInventory simpleInventory = inventoryOwner.getInventory();
/* 19 */       boolean bl = simpleInventory.canInsert(itemStack);
/* 20 */       if (!bl) {
/*    */         return;
/*    */       }
/*    */       
/* 24 */       entity.triggerItemPickedUpByEntityCriteria(item);
/* 25 */       int i = itemStack.getCount();
/* 26 */       ItemStack itemStack2 = simpleInventory.addStack(itemStack);
/* 27 */       entity.sendPickup(item, i - itemStack2.getCount());
/* 28 */       if (itemStack2.isEmpty()) {
/* 29 */         item.discard();
/*    */       } else {
/* 31 */         itemStack.setCount(itemStack2.getCount());
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   default void readInventory(ReadView view) {
/* 37 */     view.getOptionalTypedListView("Inventory", ItemStack.CODEC).ifPresent(list -> getInventory().readDataList(list));
/*    */   }
/*    */   
/*    */   default void writeInventory(WriteView view) {
/* 41 */     getInventory().toDataList(view.getListAppender("Inventory", ItemStack.CODEC));
/*    */   }
/*    */   
/*    */   SimpleInventory getInventory();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\InventoryOwner.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */