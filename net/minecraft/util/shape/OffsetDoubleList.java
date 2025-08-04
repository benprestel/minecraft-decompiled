/*    */ package net.minecraft.util.shape;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.doubles.AbstractDoubleList;
/*    */ import it.unimi.dsi.fastutil.doubles.DoubleList;
/*    */ 
/*    */ public class OffsetDoubleList extends AbstractDoubleList {
/*    */   private final DoubleList oldList;
/*    */   private final double offset;
/*    */   
/*    */   public OffsetDoubleList(DoubleList oldList, double offset) {
/* 11 */     this.oldList = oldList;
/* 12 */     this.offset = offset;
/*    */   }
/*    */ 
/*    */   
/*    */   public double getDouble(int position) {
/* 17 */     return this.oldList.getDouble(position) + this.offset;
/*    */   }
/*    */   
/*    */   public int size() {
/* 21 */     return this.oldList.size();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\shape\OffsetDoubleList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */