/*    */ package net.minecraft.world.gen;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.math.random.RandomSplitter;
/*    */ import net.minecraft.world.gen.chunk.ChunkNoiseSampler;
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
/*    */ public final class OreVeinSampler
/*    */ {
/*    */   private static final float DENSITY_THRESHOLD = 0.4F;
/*    */   private static final int MAX_DENSITY_INTRUSION = 20;
/*    */   private static final double LIMINAL_DENSITY_REDUCTION = 0.2D;
/*    */   private static final float BLOCK_GENERATION_CHANCE = 0.7F;
/*    */   private static final float MIN_ORE_CHANCE = 0.1F;
/*    */   private static final float MAX_ORE_CHANCE = 0.3F;
/*    */   private static final float DENSITY_FOR_MAX_ORE_CHANCE = 0.6F;
/*    */   private static final float RAW_ORE_BLOCK_CHANCE = 0.02F;
/*    */   private static final float VEIN_GAP_THRESHOLD = -0.3F;
/*    */   
/*    */   protected static ChunkNoiseSampler.BlockStateSampler create(DensityFunction veinToggle, DensityFunction veinRidged, DensityFunction veinGap, RandomSplitter randomDeriver) {
/* 43 */     BlockState blockState = null;
/* 44 */     return pos -> {
/*    */         double d = densityFunction.sample(pos);
/*    */         int i = pos.blockY();
/*    */         VeinType veinType = (d > 0.0D) ? VeinType.COPPER : VeinType.IRON;
/*    */         double e = Math.abs(d);
/*    */         int j = veinType.maxY - i;
/*    */         int k = i - veinType.minY;
/*    */         if (k < 0 || j < 0) {
/*    */           return blockState;
/*    */         }
/*    */         int l = Math.min(j, k);
/*    */         double f = MathHelper.clampedMap(l, 0.0D, 20.0D, -0.2D, 0.0D);
/*    */         if (e + f < 0.4000000059604645D)
/*    */           return blockState; 
/*    */         Random random = randomSplitter.split(pos.blockX(), i, pos.blockZ());
/*    */         if (random.nextFloat() > 0.7F)
/*    */           return blockState; 
/*    */         if (densityFunction2.sample(pos) >= 0.0D)
/*    */           return blockState; 
/*    */         double g = MathHelper.clampedMap(e, 0.4000000059604645D, 0.6000000238418579D, 0.10000000149011612D, 0.30000001192092896D);
/* 64 */         return (random.nextFloat() < g && densityFunction3.sample(pos) > -0.30000001192092896D) ? ((random.nextFloat() < 0.02F) ? veinType.rawOreBlock : veinType.ore) : veinType.stone;
/*    */       };
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected enum VeinType
/*    */   {
/*    */     COPPER((String)Blocks.COPPER_ORE.getDefaultState(), Blocks.RAW_COPPER_BLOCK.getDefaultState(), Blocks.GRANITE.getDefaultState(), 0, 50),
/*    */     IRON((String)Blocks.DEEPSLATE_IRON_ORE.getDefaultState(), Blocks.RAW_IRON_BLOCK.getDefaultState(), Blocks.TUFF.getDefaultState(), -60, -8);
/*    */ 
/*    */     
/*    */     final BlockState ore;
/*    */     
/*    */     final BlockState rawOreBlock;
/*    */     
/*    */     final BlockState stone;
/*    */     
/*    */     protected final int minY;
/*    */     
/*    */     protected final int maxY;
/*    */ 
/*    */     
/*    */     VeinType(BlockState ore, BlockState rawOreBlock, BlockState stone, int minY, int maxY) {
/* 88 */       this.ore = ore;
/* 89 */       this.rawOreBlock = rawOreBlock;
/* 90 */       this.stone = stone;
/* 91 */       this.minY = minY;
/* 92 */       this.maxY = maxY;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\OreVeinSampler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */