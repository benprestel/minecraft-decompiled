/*     */ package net.minecraft.world.gen.surfacebuilder;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.gen.chunk.BlockColumn;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   implements BlockColumn
/*     */ {
/*     */   null(SurfaceBuilder surfaceBuilder, Chunk chunk, BlockPos.Mutable mutable, ChunkPos chunkPos) {}
/*     */   
/*     */   public BlockState getState(int y) {
/*  89 */     return this.field_35294.getBlockState((BlockPos)this.field_35295.setY(y));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setState(int y, BlockState state) {
/*  94 */     HeightLimitView heightLimitView = this.field_35294.getHeightLimitView();
/*  95 */     if (heightLimitView.isInHeightLimit(y)) {
/*  96 */       this.field_35294.setBlockState((BlockPos)this.field_35295.setY(y), state);
/*  97 */       if (!state.getFluidState().isEmpty()) {
/*  98 */         this.field_35294.markBlockForPostProcessing((BlockPos)this.field_35295);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public String toString() {
/* 104 */     return "ChunkBlockColumn " + String.valueOf(this.field_35296);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\surfacebuilder\SurfaceBuilder$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */