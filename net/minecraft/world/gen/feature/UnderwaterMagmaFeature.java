/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.Optional;
/*    */ import java.util.OptionalInt;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.util.math.BlockBox;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.TestableWorld;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.CaveSurface;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class UnderwaterMagmaFeature extends Feature<UnderwaterMagmaFeatureConfig> {
/*    */   public UnderwaterMagmaFeature(Codec<UnderwaterMagmaFeatureConfig> codec) {
/* 22 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<UnderwaterMagmaFeatureConfig> context) {
/* 27 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 28 */     BlockPos blockPos = context.getOrigin();
/* 29 */     UnderwaterMagmaFeatureConfig underwaterMagmaFeatureConfig = (UnderwaterMagmaFeatureConfig)context.getConfig();
/* 30 */     Random random = context.getRandom();
/* 31 */     OptionalInt optionalInt = getFloorHeight(structureWorldAccess, blockPos, underwaterMagmaFeatureConfig);
/* 32 */     if (optionalInt.isEmpty()) {
/* 33 */       return false;
/*    */     }
/* 35 */     BlockPos blockPos2 = blockPos.withY(optionalInt.getAsInt());
/*    */     
/* 37 */     Vec3i vec3i = new Vec3i(underwaterMagmaFeatureConfig.placementRadiusAroundFloor, underwaterMagmaFeatureConfig.placementRadiusAroundFloor, underwaterMagmaFeatureConfig.placementRadiusAroundFloor);
/*    */ 
/*    */ 
/*    */     
/* 41 */     BlockBox blockBox = BlockBox.create((Vec3i)blockPos2.subtract(vec3i), (Vec3i)blockPos2.add(vec3i));
/* 42 */     return 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 49 */       (BlockPos.stream(blockBox).filter(pos -> (random.nextFloat() < underwaterMagmaFeatureConfig.placementProbabilityPerValidPosition)).filter(pos -> isValidPosition(structureWorldAccess, pos)).mapToInt(pos -> { structureWorldAccess.setBlockState(pos, Blocks.MAGMA_BLOCK.getDefaultState(), 2); return 1; }).sum() > 0);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private static OptionalInt getFloorHeight(StructureWorldAccess world, BlockPos pos, UnderwaterMagmaFeatureConfig config) {
/* 55 */     Predicate<BlockState> predicate = state -> state.isOf(Blocks.WATER);
/* 56 */     Predicate<BlockState> predicate2 = state -> !state.isOf(Blocks.WATER);
/* 57 */     Optional<CaveSurface> optional = CaveSurface.create((TestableWorld)world, pos, config.floorSearchRange, predicate, predicate2);
/* 58 */     return optional.<OptionalInt>map(CaveSurface::getFloorHeight).orElseGet(OptionalInt::empty);
/*    */   }
/*    */   
/*    */   private boolean isValidPosition(StructureWorldAccess world, BlockPos pos) {
/* 62 */     if (isWaterOrAir((WorldAccess)world, pos) || isWaterOrAir((WorldAccess)world, pos.down()))
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 71 */       return false; } 
/*    */     for (Direction direction : Direction.Type.HORIZONTAL) {
/*    */       if (isWaterOrAir((WorldAccess)world, pos.offset(direction)))
/*    */         return false; 
/*    */     } 
/* 76 */     return true; } private boolean isWaterOrAir(WorldAccess world, BlockPos pos) { BlockState blockState = world.getBlockState(pos);
/* 77 */     return (blockState.isOf(Blocks.WATER) || blockState.isAir()); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\UnderwaterMagmaFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */