/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.SculkShriekerBlock;
/*    */ import net.minecraft.block.entity.SculkSpreadManager;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class SculkPatchFeature extends Feature<SculkPatchFeatureConfig> {
/*    */   public SculkPatchFeature(Codec<SculkPatchFeatureConfig> codec) {
/* 19 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<SculkPatchFeatureConfig> context) {
/* 24 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 25 */     BlockPos blockPos = context.getOrigin();
/* 26 */     if (!canGenerate((WorldAccess)structureWorldAccess, blockPos)) {
/* 27 */       return false;
/*    */     }
/* 29 */     SculkPatchFeatureConfig sculkPatchFeatureConfig = (SculkPatchFeatureConfig)context.getConfig();
/* 30 */     Random random = context.getRandom();
/* 31 */     SculkSpreadManager sculkSpreadManager = SculkSpreadManager.createWorldGen();
/* 32 */     int i = sculkPatchFeatureConfig.spreadRounds() + sculkPatchFeatureConfig.growthRounds();
/*    */     
/* 34 */     for (int j = 0; j < i; j++) {
/* 35 */       for (int m = 0; m < sculkPatchFeatureConfig.chargeCount(); m++) {
/* 36 */         sculkSpreadManager.spread(blockPos, sculkPatchFeatureConfig.amountPerCharge());
/*    */       }
/*    */       
/* 39 */       boolean bl = (j < sculkPatchFeatureConfig.spreadRounds());
/*    */       
/* 41 */       for (int n = 0; n < sculkPatchFeatureConfig.spreadAttempts(); n++) {
/* 42 */         sculkSpreadManager.tick((WorldAccess)structureWorldAccess, blockPos, random, bl);
/*    */       }
/*    */       
/* 45 */       sculkSpreadManager.clearCursors();
/*    */     } 
/*    */     
/* 48 */     BlockPos blockPos2 = blockPos.down();
/* 49 */     if (random.nextFloat() <= sculkPatchFeatureConfig.catalystChance() && structureWorldAccess.getBlockState(blockPos2).isFullCube((BlockView)structureWorldAccess, blockPos2))
/*    */     {
/* 51 */       structureWorldAccess.setBlockState(blockPos, Blocks.SCULK_CATALYST.getDefaultState(), 3);
/*    */     }
/*    */     
/* 54 */     int k = sculkPatchFeatureConfig.extraRareGrowths().get(random);
/*    */     
/* 56 */     for (int l = 0; l < k; l++) {
/* 57 */       BlockPos blockPos3 = blockPos.add(random.nextInt(5) - 2, 0, random.nextInt(5) - 2);
/* 58 */       if (structureWorldAccess.getBlockState(blockPos3).isAir() && structureWorldAccess.getBlockState(blockPos3.down()).isSideSolidFullSquare((BlockView)structureWorldAccess, blockPos3.down(), Direction.UP))
/*    */       {
/* 60 */         structureWorldAccess.setBlockState(blockPos3, (BlockState)Blocks.SCULK_SHRIEKER.getDefaultState().with((Property)SculkShriekerBlock.CAN_SUMMON, Boolean.valueOf(true)), 3);
/*    */       }
/*    */     } 
/*    */     
/* 64 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   private boolean canGenerate(WorldAccess world, BlockPos pos) {
/* 69 */     BlockState blockState = world.getBlockState(pos);
/* 70 */     if (blockState.getBlock() instanceof net.minecraft.block.SculkSpreadable) {
/* 71 */       return true;
/*    */     }
/* 73 */     if (blockState.isAir() || (blockState.isOf(Blocks.WATER) && blockState.getFluidState().isStill()))
/*    */     
/* 75 */     { Objects.requireNonNull(pos); return Direction.stream().map(pos::offset).anyMatch(pos2 -> worldAccess.getBlockState(pos2).isFullCube((BlockView)worldAccess, pos2)); }  return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\SculkPatchFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */