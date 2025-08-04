/*     */ package net.minecraft.world.gen.chunk;
/*     */ 
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunctionTypes;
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
/*     */ public class DensityInterpolator
/*     */   implements DensityFunctionTypes.Wrapper, ChunkNoiseSampler.ParentedNoiseType
/*     */ {
/*     */   double[][] startDensityBuffer;
/*     */   double[][] endDensityBuffer;
/*     */   private final DensityFunction delegate;
/*     */   private double x0y0z0;
/*     */   private double x0y0z1;
/*     */   private double x1y0z0;
/*     */   private double x1y0z1;
/*     */   private double x0y1z0;
/*     */   private double x0y1z1;
/*     */   private double x1y1z0;
/*     */   private double x1y1z1;
/*     */   private double x0z0;
/*     */   private double x1z0;
/*     */   private double x0z1;
/*     */   private double x1z1;
/*     */   private double z0;
/*     */   private double z1;
/*     */   private double result;
/*     */   
/*     */   DensityInterpolator(ChunkNoiseSampler chunkNoiseSampler, DensityFunction delegate) {
/* 735 */     this.delegate = delegate;
/* 736 */     this.startDensityBuffer = createBuffer(chunkNoiseSampler.verticalCellCount, chunkNoiseSampler.horizontalCellCount);
/* 737 */     this.endDensityBuffer = createBuffer(chunkNoiseSampler.verticalCellCount, chunkNoiseSampler.horizontalCellCount);
/* 738 */     chunkNoiseSampler.interpolators.add(this);
/*     */   }
/*     */   
/*     */   private double[][] createBuffer(int sizeZ, int sizeX) {
/* 742 */     int i = sizeX + 1;
/* 743 */     int j = sizeZ + 1;
/* 744 */     double[][] ds = new double[i][j];
/*     */     
/* 746 */     for (int k = 0; k < i; k++) {
/* 747 */       ds[k] = new double[j];
/*     */     }
/*     */     
/* 750 */     return ds;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void onSampledCellCorners(int cellY, int cellZ) {
/* 761 */     this.x0y0z0 = this.startDensityBuffer[cellZ][cellY];
/* 762 */     this.x0y0z1 = this.startDensityBuffer[cellZ + 1][cellY];
/* 763 */     this.x1y0z0 = this.endDensityBuffer[cellZ][cellY];
/* 764 */     this.x1y0z1 = this.endDensityBuffer[cellZ + 1][cellY];
/* 765 */     this.x0y1z0 = this.startDensityBuffer[cellZ][cellY + 1];
/* 766 */     this.x0y1z1 = this.startDensityBuffer[cellZ + 1][cellY + 1];
/* 767 */     this.x1y1z0 = this.endDensityBuffer[cellZ][cellY + 1];
/* 768 */     this.x1y1z1 = this.endDensityBuffer[cellZ + 1][cellY + 1];
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void interpolateY(double deltaY) {
/* 775 */     this.x0z0 = MathHelper.lerp(deltaY, this.x0y0z0, this.x0y1z0);
/* 776 */     this.x1z0 = MathHelper.lerp(deltaY, this.x1y0z0, this.x1y1z0);
/* 777 */     this.x0z1 = MathHelper.lerp(deltaY, this.x0y0z1, this.x0y1z1);
/* 778 */     this.x1z1 = MathHelper.lerp(deltaY, this.x1y0z1, this.x1y1z1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void interpolateX(double deltaX) {
/* 785 */     this.z0 = MathHelper.lerp(deltaX, this.x0z0, this.x1z0);
/* 786 */     this.z1 = MathHelper.lerp(deltaX, this.x0z1, this.x1z1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void interpolateZ(double deltaZ) {
/* 793 */     this.result = MathHelper.lerp(deltaZ, this.z0, this.z1);
/*     */   }
/*     */ 
/*     */   
/*     */   public double sample(DensityFunction.NoisePos pos) {
/* 798 */     if (pos != this.field_34622)
/* 799 */       return this.delegate.sample(pos); 
/* 800 */     if (!this.field_34622.isInInterpolationLoop) {
/* 801 */       throw new IllegalStateException("Trying to sample interpolator outside the interpolation loop");
/*     */     }
/* 803 */     if (this.field_34622.isSamplingForCaches)
/*     */     {
/* 805 */       return MathHelper.lerp3(this.field_34622.cellBlockX / this.field_34622.horizontalCellBlockCount, this.field_34622.cellBlockY / this.field_34622.verticalCellBlockCount, this.field_34622.cellBlockZ / this.field_34622.horizontalCellBlockCount, this.x0y0z0, this.x1y0z0, this.x0y1z0, this.x1y1z0, this.x0y0z1, this.x1y0z1, this.x0y1z1, this.x1y1z1);
/*     */     }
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
/* 817 */     return this.result;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void fill(double[] densities, DensityFunction.EachApplier applier) {
/* 823 */     if (this.field_34622.isSamplingForCaches) {
/* 824 */       applier.fill(densities, this); return;
/*     */     } 
/* 826 */     wrapped().fill(densities, applier);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public DensityFunction wrapped() {
/* 832 */     return this.delegate;
/*     */   }
/*     */   
/*     */   private void swapBuffers() {
/* 836 */     double[][] ds = this.startDensityBuffer;
/* 837 */     this.startDensityBuffer = this.endDensityBuffer;
/* 838 */     this.endDensityBuffer = ds;
/*     */   }
/*     */ 
/*     */   
/*     */   public DensityFunctionTypes.Wrapping.Type type() {
/* 843 */     return DensityFunctionTypes.Wrapping.Type.INTERPOLATED;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\ChunkNoiseSampler$DensityInterpolator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */