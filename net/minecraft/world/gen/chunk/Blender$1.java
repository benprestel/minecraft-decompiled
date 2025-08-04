/*    */ package net.minecraft.world.gen.chunk;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*    */ import net.minecraft.world.biome.source.BiomeSupplier;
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
/*    */ class null
/*    */   extends Blender
/*    */ {
/*    */   null(Long2ObjectOpenHashMap<BlendingData> long2ObjectOpenHashMap, Long2ObjectOpenHashMap<BlendingData> long2ObjectOpenHashMap2) {
/*    */     super(long2ObjectOpenHashMap, long2ObjectOpenHashMap2);
/*    */   }
/*    */   
/*    */   public Blender.BlendResult calculate(int blockX, int blockZ) {
/* 39 */     return new Blender.BlendResult(1.0D, 0.0D);
/*    */   }
/*    */ 
/*    */   
/*    */   public double applyBlendDensity(DensityFunction.NoisePos pos, double density) {
/* 44 */     return density;
/*    */   }
/*    */ 
/*    */   
/*    */   public BiomeSupplier getBiomeSupplier(BiomeSupplier biomeSupplier) {
/* 49 */     return biomeSupplier;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\Blender$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */