/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.util.math.Box;
/*    */ 
/*    */ public interface Hopper extends Inventory {
/*    */   public static final Box INPUT_AREA_SHAPE = Block.createColumnShape(16.0D, 11.0D, 32.0D).getBoundingBoxes().get(0);
/*    */   
/*    */   default Box getInputAreaShape() {
/* 11 */     return INPUT_AREA_SHAPE;
/*    */   }
/*    */   
/*    */   double getHopperX();
/*    */   
/*    */   double getHopperY();
/*    */   
/*    */   double getHopperZ();
/*    */   
/*    */   boolean canBlockFromAbove();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\Hopper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */