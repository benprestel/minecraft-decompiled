/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.Set;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*    */ 
/*    */ public class WaterloggedVegetationPatchFeature extends VegetationPatchFeature {
/*    */   public WaterloggedVegetationPatchFeature(Codec<VegetationPatchFeatureConfig> codec) {
/* 19 */     super(codec);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected Set<BlockPos> placeGroundAndGetPositions(StructureWorldAccess world, VegetationPatchFeatureConfig config, Random random, BlockPos pos, Predicate<BlockState> replaceable, int radiusX, int radiusZ) {
/* 26 */     Set<BlockPos> set = super.placeGroundAndGetPositions(world, config, random, pos, replaceable, radiusX, radiusZ);
/* 27 */     Set<BlockPos> set2 = new HashSet<>();
/* 28 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*    */     
/* 30 */     for (BlockPos blockPos : set) {
/* 31 */       if (!isSolidBlockAroundPos(world, set, blockPos, mutable)) {
/* 32 */         set2.add(blockPos);
/*    */       }
/*    */     } 
/*    */     
/* 36 */     for (BlockPos blockPos : set2) {
/* 37 */       world.setBlockState(blockPos, Blocks.WATER.getDefaultState(), 2);
/*    */     }
/*    */     
/* 40 */     return set2;
/*    */   }
/*    */   
/*    */   private static boolean isSolidBlockAroundPos(StructureWorldAccess world, Set<BlockPos> positions, BlockPos pos, BlockPos.Mutable mutablePos) {
/* 44 */     return (isSolidBlockSide(world, pos, mutablePos, Direction.NORTH) || 
/* 45 */       isSolidBlockSide(world, pos, mutablePos, Direction.EAST) || 
/* 46 */       isSolidBlockSide(world, pos, mutablePos, Direction.SOUTH) || 
/* 47 */       isSolidBlockSide(world, pos, mutablePos, Direction.WEST) || 
/* 48 */       isSolidBlockSide(world, pos, mutablePos, Direction.DOWN));
/*    */   }
/*    */   
/*    */   private static boolean isSolidBlockSide(StructureWorldAccess world, BlockPos pos, BlockPos.Mutable mutablePos, Direction direction) {
/* 52 */     mutablePos.set((Vec3i)pos, direction);
/* 53 */     return !world.getBlockState((BlockPos)mutablePos).isSideSolidFullSquare((BlockView)world, (BlockPos)mutablePos, direction.getOpposite());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected boolean generateVegetationFeature(StructureWorldAccess world, VegetationPatchFeatureConfig config, ChunkGenerator generator, Random random, BlockPos pos) {
/* 60 */     if (super.generateVegetationFeature(world, config, generator, random, pos.down())) {
/* 61 */       BlockState blockState = world.getBlockState(pos);
/* 62 */       if (blockState.contains((Property)Properties.WATERLOGGED) && !((Boolean)blockState.get((Property)Properties.WATERLOGGED)).booleanValue()) {
/* 63 */         world.setBlockState(pos, (BlockState)blockState.with((Property)Properties.WATERLOGGED, Boolean.valueOf(true)), 2);
/*    */       }
/*    */       
/* 66 */       return true;
/*    */     } 
/* 68 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\WaterloggedVegetationPatchFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */