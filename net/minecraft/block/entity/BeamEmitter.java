/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import java.util.List;
/*    */ 
/*    */ public interface BeamEmitter {
/*    */   List<BeamSegment> getBeamSegments();
/*    */   
/*    */   public static class BeamSegment {
/*    */     private final int color;
/*    */     private int height;
/*    */     
/*    */     public BeamSegment(int color) {
/* 13 */       this.color = color;
/* 14 */       this.height = 1;
/*    */     }
/*    */     
/*    */     public void increaseHeight() {
/* 18 */       this.height++;
/*    */     }
/*    */     
/*    */     public int getColor() {
/* 22 */       return this.color;
/*    */     }
/*    */     
/*    */     public int getHeight() {
/* 26 */       return this.height;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BeamEmitter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */