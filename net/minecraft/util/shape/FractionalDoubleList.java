/*    */ package net.minecraft.util.shape;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.doubles.AbstractDoubleList;
/*    */ 
/*    */ public class FractionalDoubleList extends AbstractDoubleList {
/*    */   private final int sectionCount;
/*    */   
/*    */   public FractionalDoubleList(int sectionCount) {
/*  9 */     if (sectionCount <= 0) {
/* 10 */       throw new IllegalArgumentException("Need at least 1 part");
/*    */     }
/* 12 */     this.sectionCount = sectionCount;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public double getDouble(int position) {
/* 18 */     return position / this.sectionCount;
/*    */   }
/*    */   
/*    */   public int size() {
/* 22 */     return this.sectionCount + 1;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\shape\FractionalDoubleList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */