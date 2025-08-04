/*    */ package net.minecraft.block.dispenser;
/*    */ 
/*    */ import net.minecraft.util.math.BlockPointer;
/*    */ 
/*    */ public abstract class FallibleItemDispenserBehavior
/*    */   extends ItemDispenserBehavior {
/*    */   private boolean success = true;
/*    */   
/*    */   public boolean isSuccess() {
/* 10 */     return this.success;
/*    */   }
/*    */   
/*    */   public void setSuccess(boolean success) {
/* 14 */     this.success = success;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void playSound(BlockPointer pointer) {
/* 19 */     pointer.world().syncWorldEvent(isSuccess() ? 1000 : 1001, pointer.pos(), 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\dispenser\FallibleItemDispenserBehavior.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */