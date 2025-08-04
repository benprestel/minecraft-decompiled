/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public abstract class HugeMushroomFeature extends Feature<HugeMushroomFeatureConfig> {
/*    */   public HugeMushroomFeature(Codec<HugeMushroomFeatureConfig> codec) {
/* 15 */     super(codec);
/*    */   }
/*    */   
/*    */   protected void generateStem(WorldAccess world, Random random, BlockPos pos, HugeMushroomFeatureConfig config, int height, BlockPos.Mutable mutablePos) {
/* 19 */     for (int i = 0; i < height; i++) {
/* 20 */       mutablePos.set((Vec3i)pos).move(Direction.UP, i);
/* 21 */       generateStem(world, mutablePos, config.stemProvider.get(random, pos));
/*    */     } 
/*    */   }
/*    */   
/*    */   protected void generateStem(WorldAccess world, BlockPos.Mutable pos, BlockState state) {
/* 26 */     BlockState blockState = world.getBlockState((BlockPos)pos);
/* 27 */     if (blockState.isAir() || blockState.isIn(BlockTags.REPLACEABLE_BY_MUSHROOMS)) {
/* 28 */       setBlockState((ModifiableWorld)world, (BlockPos)pos, state);
/*    */     }
/*    */   }
/*    */   
/*    */   protected int getHeight(Random random) {
/* 33 */     int i = random.nextInt(3) + 4;
/* 34 */     if (random.nextInt(12) == 0) {
/* 35 */       i *= 2;
/*    */     }
/*    */     
/* 38 */     return i;
/*    */   }
/*    */   
/*    */   protected boolean canGenerate(WorldAccess world, BlockPos pos, int height, BlockPos.Mutable mutablePos, HugeMushroomFeatureConfig config) {
/* 42 */     int i = pos.getY();
/* 43 */     if (i < world.getBottomY() + 1 || i + height + 1 > world.getTopYInclusive())
/*    */     {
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
/* 64 */       return false; }  BlockState blockState = world.getBlockState(pos.down()); if (!isSoil(blockState) && !blockState.isIn(BlockTags.MUSHROOM_GROW_BLOCK))
/*    */       return false;  for (int j = 0; j <= height; j++) { int k = getCapSize(-1, -1, config.foliageRadius, j); for (int l = -k; l <= k; l++) { for (int m = -k; m <= k; m++) {
/*    */           BlockState blockState2 = world.getBlockState((BlockPos)mutablePos.set((Vec3i)pos, l, j, m)); if (!blockState2.isAir() && !blockState2.isIn(BlockTags.LEAVES))
/*    */             return false; 
/*    */         }  }
/*    */        }
/* 70 */      return true; } public boolean generate(FeatureContext<HugeMushroomFeatureConfig> context) { StructureWorldAccess structureWorldAccess = context.getWorld();
/* 71 */     BlockPos blockPos = context.getOrigin();
/* 72 */     Random random = context.getRandom();
/* 73 */     HugeMushroomFeatureConfig hugeMushroomFeatureConfig = (HugeMushroomFeatureConfig)context.getConfig();
/* 74 */     int i = getHeight(random);
/* 75 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 76 */     if (!canGenerate((WorldAccess)structureWorldAccess, blockPos, i, mutable, hugeMushroomFeatureConfig)) {
/* 77 */       return false;
/*    */     }
/* 79 */     generateCap((WorldAccess)structureWorldAccess, random, blockPos, i, mutable, hugeMushroomFeatureConfig);
/* 80 */     generateStem((WorldAccess)structureWorldAccess, random, blockPos, hugeMushroomFeatureConfig, i, mutable);
/* 81 */     return true; }
/*    */ 
/*    */   
/*    */   protected abstract int getCapSize(int paramInt1, int paramInt2, int paramInt3, int paramInt4);
/*    */   
/*    */   protected abstract void generateCap(WorldAccess paramWorldAccess, Random paramRandom, BlockPos paramBlockPos, int paramInt, BlockPos.Mutable paramMutable, HugeMushroomFeatureConfig paramHugeMushroomFeatureConfig);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\HugeMushroomFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */