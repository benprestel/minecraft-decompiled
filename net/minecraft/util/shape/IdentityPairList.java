/*    */ package net.minecraft.util.shape;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.doubles.DoubleList;
/*    */ 
/*    */ public class IdentityPairList implements PairList {
/*    */   private final DoubleList merged;
/*    */   
/*    */   public IdentityPairList(DoubleList values) {
/*  9 */     this.merged = values;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean forEachPair(PairList.Consumer predicate) {
/* 14 */     int i = this.merged.size() - 1;
/*    */     
/* 16 */     for (int j = 0; j < i; j++) {
/* 17 */       if (!predicate.merge(j, j, j)) {
/* 18 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 22 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public int size() {
/* 27 */     return this.merged.size();
/*    */   }
/*    */ 
/*    */   
/*    */   public DoubleList getPairs() {
/* 32 */     return this.merged;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\shape\IdentityPairList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */