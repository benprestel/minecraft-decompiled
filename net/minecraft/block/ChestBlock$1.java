/*    */ package net.minecraft.block;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.entity.ChestBlockEntity;
/*    */ import net.minecraft.inventory.DoubleInventory;
/*    */ import net.minecraft.inventory.Inventory;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements DoubleBlockProperties.PropertyRetriever<ChestBlockEntity, Optional<Inventory>>
/*    */ {
/*    */   public Optional<Inventory> getFromBoth(ChestBlockEntity chestBlockEntity, ChestBlockEntity chestBlockEntity2) {
/* 68 */     return (Optional)Optional.of(new DoubleInventory((Inventory)chestBlockEntity, (Inventory)chestBlockEntity2));
/*    */   }
/*    */   
/*    */   public Optional<Inventory> getFrom(ChestBlockEntity chestBlockEntity) {
/* 72 */     return (Optional)Optional.of(chestBlockEntity);
/*    */   }
/*    */   
/*    */   public Optional<Inventory> getFallback() {
/* 76 */     return Optional.empty();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ChestBlock$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */