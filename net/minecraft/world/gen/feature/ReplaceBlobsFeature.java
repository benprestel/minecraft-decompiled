/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.ModifiableWorld;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ReplaceBlobsFeature extends Feature<ReplaceBlobsFeatureConfig> {
/*    */   public ReplaceBlobsFeature(Codec<ReplaceBlobsFeatureConfig> codec) {
/* 16 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<ReplaceBlobsFeatureConfig> context) {
/* 21 */     ReplaceBlobsFeatureConfig replaceBlobsFeatureConfig = (ReplaceBlobsFeatureConfig)context.getConfig();
/* 22 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 23 */     Random random = context.getRandom();
/* 24 */     Block block = replaceBlobsFeatureConfig.target.getBlock();
/*    */     
/* 26 */     BlockPos blockPos = moveDownToTarget((WorldAccess)structureWorldAccess, context.getOrigin().mutableCopy().clamp(Direction.Axis.Y, structureWorldAccess.getBottomY() + 1, structureWorldAccess.getTopYInclusive()), block);
/*    */ 
/*    */ 
/*    */     
/* 30 */     if (blockPos == null) {
/* 31 */       return false;
/*    */     }
/* 33 */     int i = replaceBlobsFeatureConfig.getRadius().get(random);
/* 34 */     int j = replaceBlobsFeatureConfig.getRadius().get(random);
/* 35 */     int k = replaceBlobsFeatureConfig.getRadius().get(random);
/* 36 */     int l = Math.max(i, Math.max(j, k));
/* 37 */     boolean bl = false;
/*    */     
/* 39 */     for (BlockPos blockPos2 : BlockPos.iterateOutwards(blockPos, i, j, k)) {
/* 40 */       if (blockPos2.getManhattanDistance((Vec3i)blockPos) > l) {
/*    */         break;
/*    */       }
/*    */       
/* 44 */       BlockState blockState = structureWorldAccess.getBlockState(blockPos2);
/* 45 */       if (blockState.isOf(block)) {
/* 46 */         setBlockState((ModifiableWorld)structureWorldAccess, blockPos2, replaceBlobsFeatureConfig.state);
/* 47 */         bl = true;
/*    */       } 
/*    */     } 
/*    */     
/* 51 */     return bl;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   private static BlockPos moveDownToTarget(WorldAccess world, BlockPos.Mutable mutablePos, Block target) {
/* 57 */     while (mutablePos.getY() > world.getBottomY() + 1) {
/* 58 */       BlockState blockState = world.getBlockState((BlockPos)mutablePos);
/* 59 */       if (blockState.isOf(target)) {
/* 60 */         return (BlockPos)mutablePos;
/*    */       }
/*    */       
/* 63 */       mutablePos.move(Direction.DOWN);
/*    */     } 
/*    */     
/* 66 */     return null;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\ReplaceBlobsFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */