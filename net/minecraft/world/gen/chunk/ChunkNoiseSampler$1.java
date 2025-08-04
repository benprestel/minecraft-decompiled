/*    */ package net.minecraft.world.gen.chunk;
/*    */ 
/*    */ import net.minecraft.world.gen.densityfunction.DensityFunction;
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
/*    */   implements DensityFunction.EachApplier
/*    */ {
/*    */   null(ChunkNoiseSampler chunkNoiseSampler) {}
/*    */   
/*    */   public DensityFunction.NoisePos at(int index) {
/* 80 */     this.field_36595.startBlockY = (index + this.field_36595.minimumCellY) * this.field_36595.verticalCellBlockCount;
/* 81 */     this.field_36595.sampleUniqueIndex++;
/* 82 */     this.field_36595.cellBlockY = 0;
/* 83 */     this.field_36595.index = index;
/* 84 */     return this.field_36595;
/*    */   }
/*    */ 
/*    */   
/*    */   public void fill(double[] densities, DensityFunction densityFunction) {
/* 89 */     for (int i = 0; i < this.field_36595.verticalCellCount + 1; i++) {
/* 90 */       this.field_36595.startBlockY = (i + this.field_36595.minimumCellY) * this.field_36595.verticalCellBlockCount;
/* 91 */       this.field_36595.sampleUniqueIndex++;
/* 92 */       this.field_36595.cellBlockY = 0;
/* 93 */       this.field_36595.index = i;
/* 94 */       densities[i] = densityFunction.sample(this.field_36595);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\ChunkNoiseSampler$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */