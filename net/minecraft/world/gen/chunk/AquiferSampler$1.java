/*    */ package net.minecraft.world.gen.chunk;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */   implements AquiferSampler
/*    */ {
/*    */   null(AquiferSampler.FluidLevelSampler fluidLevelSampler) {}
/*    */   
/*    */   @Nullable
/*    */   public BlockState apply(DensityFunction.NoisePos pos, double density) {
/* 37 */     return (density > 0.0D) ? null : this.field_34577.getFluidLevel(pos.blockX(), pos.blockY(), pos.blockZ()).getBlockState(pos.blockY());
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean needsFluidTick() {
/* 42 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\AquiferSampler$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */