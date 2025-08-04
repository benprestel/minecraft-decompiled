/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import net.minecraft.screen.PropertyDelegate;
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
/*    */   implements PropertyDelegate
/*    */ {
/*    */   null(BrewingStandBlockEntity brewingStandBlockEntity) {}
/*    */   
/*    */   public int get(int index) {
/* 49 */     switch (index) { case 0: case 1:  }  return 
/*    */ 
/*    */       
/* 52 */       0;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void set(int index, int value) {
/* 58 */     switch (index) {
/*    */       case 0:
/* 60 */         this.field_17382.brewTime = value;
/*    */         break;
/*    */       case 1:
/* 63 */         this.field_17382.fuel = value;
/*    */         break;
/*    */     } 
/*    */   }
/*    */   
/*    */   public int size() {
/* 69 */     return 2;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BrewingStandBlockEntity$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */