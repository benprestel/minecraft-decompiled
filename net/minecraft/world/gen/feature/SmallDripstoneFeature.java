/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.DripstoneHelper;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class SmallDripstoneFeature extends Feature<SmallDripstoneFeatureConfig> {
/*    */   public SmallDripstoneFeature(Codec<SmallDripstoneFeatureConfig> codec) {
/* 14 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<SmallDripstoneFeatureConfig> context) {
/* 19 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 20 */     BlockPos blockPos = context.getOrigin();
/* 21 */     Random random = context.getRandom();
/* 22 */     SmallDripstoneFeatureConfig smallDripstoneFeatureConfig = (SmallDripstoneFeatureConfig)context.getConfig();
/* 23 */     Optional<Direction> optional = getDirection((WorldAccess)structureWorldAccess, blockPos, random);
/* 24 */     if (optional.isEmpty()) {
/* 25 */       return false;
/*    */     }
/* 27 */     BlockPos blockPos2 = blockPos.offset(((Direction)optional.get()).getOpposite());
/* 28 */     generateDripstoneBlocks((WorldAccess)structureWorldAccess, random, blockPos2, smallDripstoneFeatureConfig);
/* 29 */     int i = (random.nextFloat() < smallDripstoneFeatureConfig.chanceOfTallerDripstone && DripstoneHelper.canGenerate(structureWorldAccess.getBlockState(blockPos.offset(optional.get())))) ? 2 : 1;
/*    */ 
/*    */ 
/*    */     
/* 33 */     DripstoneHelper.generatePointedDripstone((WorldAccess)structureWorldAccess, blockPos, optional.get(), i, false);
/* 34 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   private static Optional<Direction> getDirection(WorldAccess world, BlockPos pos, Random random) {
/* 39 */     boolean bl = DripstoneHelper.canReplace(world.getBlockState(pos.up()));
/* 40 */     boolean bl2 = DripstoneHelper.canReplace(world.getBlockState(pos.down()));
/* 41 */     if (bl && bl2)
/* 42 */       return Optional.of(random.nextBoolean() ? Direction.DOWN : Direction.UP); 
/* 43 */     if (bl) {
/* 44 */       return Optional.of(Direction.DOWN);
/*    */     }
/* 46 */     return bl2 ? Optional.of(Direction.UP) : Optional.empty();
/*    */   }
/*    */ 
/*    */   
/*    */   private static void generateDripstoneBlocks(WorldAccess world, Random random, BlockPos pos, SmallDripstoneFeatureConfig config) {
/* 51 */     DripstoneHelper.generateDripstoneBlock(world, pos);
/*    */     
/* 53 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 54 */       if (random.nextFloat() > config.chanceOfDirectionalSpread)
/* 55 */         continue;  BlockPos blockPos = pos.offset(direction);
/* 56 */       DripstoneHelper.generateDripstoneBlock(world, blockPos);
/* 57 */       if (random.nextFloat() > config.chanceOfSpreadRadius2)
/* 58 */         continue;  BlockPos blockPos2 = blockPos.offset(Direction.random(random));
/* 59 */       DripstoneHelper.generateDripstoneBlock(world, blockPos2);
/* 60 */       if (random.nextFloat() > config.chanceOfSpreadRadius3)
/* 61 */         continue;  BlockPos blockPos3 = blockPos2.offset(Direction.random(random));
/* 62 */       DripstoneHelper.generateDripstoneBlock(world, blockPos3);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\SmallDripstoneFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */