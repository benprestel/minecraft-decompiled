/*     */ package net.minecraft.world.chunk;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.fluid.FluidState;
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
/*     */ class BlockStateCounter
/*     */   implements PalettedContainer.Counter<BlockState>
/*     */ {
/*     */   public int nonEmptyBlockCount;
/*     */   public int randomTickableBlockCount;
/*     */   public int nonEmptyFluidCount;
/*     */   
/*     */   BlockStateCounter(ChunkSection chunkSection) {}
/*     */   
/*     */   public void accept(BlockState blockState, int i) {
/* 126 */     FluidState fluidState = blockState.getFluidState();
/* 127 */     if (!blockState.isAir()) {
/* 128 */       this.nonEmptyBlockCount += i;
/* 129 */       if (blockState.hasRandomTicks()) {
/* 130 */         this.randomTickableBlockCount += i;
/*     */       }
/*     */     } 
/*     */     
/* 134 */     if (!fluidState.isEmpty()) {
/* 135 */       this.nonEmptyBlockCount += i;
/* 136 */       if (fluidState.hasRandomTicks())
/* 137 */         this.nonEmptyFluidCount += i; 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ChunkSection$BlockStateCounter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */