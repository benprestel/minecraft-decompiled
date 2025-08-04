/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class GlowstoneBlobFeature
/*    */   extends Feature<DefaultFeatureConfig> {
/*    */   public GlowstoneBlobFeature(Codec<DefaultFeatureConfig> codec) {
/* 15 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/* 20 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 21 */     BlockPos blockPos = context.getOrigin();
/* 22 */     Random random = context.getRandom();
/* 23 */     if (!structureWorldAccess.isAir(blockPos)) {
/* 24 */       return false;
/*    */     }
/* 26 */     BlockState blockState = structureWorldAccess.getBlockState(blockPos.up());
/* 27 */     if (!blockState.isOf(Blocks.NETHERRACK) && !blockState.isOf(Blocks.BASALT) && !blockState.isOf(Blocks.BLACKSTONE)) {
/* 28 */       return false;
/*    */     }
/* 30 */     structureWorldAccess.setBlockState(blockPos, Blocks.GLOWSTONE.getDefaultState(), 2);
/*    */     
/* 32 */     for (int i = 0; i < 1500; i++) {
/* 33 */       BlockPos blockPos2 = blockPos.add(random.nextInt(8) - random.nextInt(8), -random.nextInt(12), random.nextInt(8) - random.nextInt(8));
/* 34 */       if (structureWorldAccess.getBlockState(blockPos2).isAir()) {
/* 35 */         int j = 0;
/*    */         
/* 37 */         for (Direction direction : Direction.values()) {
/* 38 */           if (structureWorldAccess.getBlockState(blockPos2.offset(direction)).isOf(Blocks.GLOWSTONE)) {
/* 39 */             j++;
/*    */           }
/*    */           
/* 42 */           if (j > 1) {
/*    */             break;
/*    */           }
/*    */         } 
/*    */         
/* 47 */         if (j == 1) {
/* 48 */           structureWorldAccess.setBlockState(blockPos2, Blocks.GLOWSTONE.getDefaultState(), 2);
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 53 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\GlowstoneBlobFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */