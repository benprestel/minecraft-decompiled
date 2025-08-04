/*    */ package net.minecraft.world.gen.chunk;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ 
/*    */ public final class VerticalBlockSample implements BlockColumn {
/*    */   private final int startY;
/*    */   private final BlockState[] states;
/*    */   
/*    */   public VerticalBlockSample(int startY, BlockState[] states) {
/* 11 */     this.startY = startY;
/* 12 */     this.states = states;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getState(int y) {
/* 17 */     int i = y - this.startY;
/* 18 */     return (i < 0 || i >= this.states.length) ? Blocks.AIR.getDefaultState() : this.states[i];
/*    */   }
/*    */ 
/*    */   
/*    */   public void setState(int y, BlockState state) {
/* 23 */     int i = y - this.startY;
/* 24 */     if (i < 0 || i >= this.states.length)
/*    */     {
/*    */       
/* 27 */       throw new IllegalArgumentException("Outside of column height: " + y);
/*    */     }
/*    */     this.states[i] = state;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\VerticalBlockSample.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */