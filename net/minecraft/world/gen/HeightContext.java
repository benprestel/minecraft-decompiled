/*    */ package net.minecraft.world.gen;
/*    */ 
/*    */ import net.minecraft.world.HeightLimitView;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*    */ 
/*    */ public class HeightContext {
/*    */   private final int minY;
/*    */   private final int height;
/*    */   
/*    */   public HeightContext(ChunkGenerator generator, HeightLimitView world) {
/* 11 */     this.minY = Math.max(world.getBottomY(), generator.getMinimumY());
/* 12 */     this.height = Math.min(world.getHeight(), generator.getWorldHeight());
/*    */   }
/*    */   
/*    */   public int getMinY() {
/* 16 */     return this.minY;
/*    */   }
/*    */   
/*    */   public int getHeight() {
/* 20 */     return this.height;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\HeightContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */