/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class BasaltPillarFeature extends Feature<DefaultFeatureConfig> {
/*    */   public BasaltPillarFeature(Codec<DefaultFeatureConfig> codec) {
/* 16 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/* 21 */     BlockPos blockPos = context.getOrigin();
/* 22 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 23 */     Random random = context.getRandom();
/* 24 */     if (!structureWorldAccess.isAir(blockPos) || structureWorldAccess.isAir(blockPos.up()))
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
/* 76 */       return false; }  BlockPos.Mutable mutable = blockPos.mutableCopy(); BlockPos.Mutable mutable2 = blockPos.mutableCopy(); boolean bl = true; boolean bl2 = true; boolean bl3 = true; boolean bl4 = true; while (structureWorldAccess.isAir((BlockPos)mutable)) { if (structureWorldAccess.isOutOfHeightLimit((BlockPos)mutable))
/*    */         return true;  structureWorldAccess.setBlockState((BlockPos)mutable, Blocks.BASALT.getDefaultState(), 2); bl = (bl && stopOrPlaceBasalt((WorldAccess)structureWorldAccess, random, (BlockPos)mutable2.set((Vec3i)mutable, Direction.NORTH))); bl2 = (bl2 && stopOrPlaceBasalt((WorldAccess)structureWorldAccess, random, (BlockPos)mutable2.set((Vec3i)mutable, Direction.SOUTH))); bl3 = (bl3 && stopOrPlaceBasalt((WorldAccess)structureWorldAccess, random, (BlockPos)mutable2.set((Vec3i)mutable, Direction.WEST))); bl4 = (bl4 && stopOrPlaceBasalt((WorldAccess)structureWorldAccess, random, (BlockPos)mutable2.set((Vec3i)mutable, Direction.EAST))); mutable.move(Direction.DOWN); }  mutable.move(Direction.UP); tryPlaceBasalt((WorldAccess)structureWorldAccess, random, (BlockPos)mutable2.set((Vec3i)mutable, Direction.NORTH)); tryPlaceBasalt((WorldAccess)structureWorldAccess, random, (BlockPos)mutable2.set((Vec3i)mutable, Direction.SOUTH)); tryPlaceBasalt((WorldAccess)structureWorldAccess, random, (BlockPos)mutable2.set((Vec3i)mutable, Direction.WEST)); tryPlaceBasalt((WorldAccess)structureWorldAccess, random, (BlockPos)mutable2.set((Vec3i)mutable, Direction.EAST)); mutable.move(Direction.DOWN); BlockPos.Mutable mutable3 = new BlockPos.Mutable(); for (int i = -3; i < 4; i++) { for (int j = -3; j < 4; j++) { int k = MathHelper.abs(i) * MathHelper.abs(j); if (random.nextInt(10) < 10 - k) { mutable3.set((Vec3i)mutable.add(i, 0, j)); int l = 3; while (structureWorldAccess.isAir((BlockPos)mutable2.set((Vec3i)mutable3, Direction.DOWN))) { mutable3.move(Direction.DOWN); if (--l <= 0)
/*    */               break;  }  if (!structureWorldAccess.isAir((BlockPos)mutable2.set((Vec3i)mutable3, Direction.DOWN)))
/*    */             structureWorldAccess.setBlockState((BlockPos)mutable3, Blocks.BASALT.getDefaultState(), 2);  }  }
/*    */        }
/* 81 */      return true; } private void tryPlaceBasalt(WorldAccess world, Random random, BlockPos pos) { if (random.nextBoolean()) {
/* 82 */       world.setBlockState(pos, Blocks.BASALT.getDefaultState(), 2);
/*    */     } }
/*    */ 
/*    */   
/*    */   private boolean stopOrPlaceBasalt(WorldAccess world, Random random, BlockPos pos) {
/* 87 */     if (random.nextInt(10) != 0) {
/* 88 */       world.setBlockState(pos, Blocks.BASALT.getDefaultState(), 2);
/* 89 */       return true;
/*    */     } 
/* 91 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\BasaltPillarFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */