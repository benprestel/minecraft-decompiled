/*    */ package net.minecraft.screen;
/*    */ 
/*    */ 
/*    */ public class ArrayPropertyDelegate
/*    */   implements PropertyDelegate
/*    */ {
/*    */   private final int[] data;
/*    */   
/*    */   public ArrayPropertyDelegate(int size) {
/* 10 */     this.data = new int[size];
/*    */   }
/*    */ 
/*    */   
/*    */   public int get(int index) {
/* 15 */     return this.data[index];
/*    */   }
/*    */ 
/*    */   
/*    */   public void set(int index, int value) {
/* 20 */     this.data[index] = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public int size() {
/* 25 */     return this.data.length;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\ArrayPropertyDelegate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */