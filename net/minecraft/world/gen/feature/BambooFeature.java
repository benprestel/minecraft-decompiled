/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BambooBlock;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.enums.BambooLeaves;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.gen.ProbabilityConfig;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ 
/*    */ public class BambooFeature
/*    */   extends Feature<ProbabilityConfig>
/*    */ {
/*    */   private static final BlockState BAMBOO = (BlockState)((BlockState)((BlockState)Blocks.BAMBOO.getDefaultState().with((Property)BambooBlock.AGE, Integer.valueOf(1))).with((Property)BambooBlock.LEAVES, (Comparable)BambooLeaves.NONE)).with((Property)BambooBlock.STAGE, Integer.valueOf(0));
/*    */   private static final BlockState BAMBOO_TOP_1 = (BlockState)((BlockState)BAMBOO.with((Property)BambooBlock.LEAVES, (Comparable)BambooLeaves.LARGE)).with((Property)BambooBlock.STAGE, Integer.valueOf(1));
/*    */   private static final BlockState BAMBOO_TOP_2 = (BlockState)BAMBOO.with((Property)BambooBlock.LEAVES, (Comparable)BambooLeaves.LARGE);
/*    */   private static final BlockState BAMBOO_TOP_3 = (BlockState)BAMBOO.with((Property)BambooBlock.LEAVES, (Comparable)BambooLeaves.SMALL);
/*    */   
/*    */   public BambooFeature(Codec<ProbabilityConfig> codec) {
/* 28 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<ProbabilityConfig> context) {
/* 33 */     int i = 0;
/* 34 */     BlockPos blockPos = context.getOrigin();
/* 35 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 36 */     Random random = context.getRandom();
/* 37 */     ProbabilityConfig probabilityConfig = (ProbabilityConfig)context.getConfig();
/* 38 */     BlockPos.Mutable mutable = blockPos.mutableCopy();
/* 39 */     BlockPos.Mutable mutable2 = blockPos.mutableCopy();
/* 40 */     if (structureWorldAccess.isAir((BlockPos)mutable)) {
/* 41 */       if (Blocks.BAMBOO.getDefaultState().canPlaceAt((WorldView)structureWorldAccess, (BlockPos)mutable)) {
/* 42 */         int j = random.nextInt(12) + 5;
/* 43 */         if (random.nextFloat() < probabilityConfig.probability) {
/* 44 */           int m = random.nextInt(4) + 1;
/*    */           
/* 46 */           for (int l = blockPos.getX() - m; l <= blockPos.getX() + m; l++) {
/* 47 */             for (int n = blockPos.getZ() - m; n <= blockPos.getZ() + m; n++) {
/* 48 */               int i1 = l - blockPos.getX();
/* 49 */               int o = n - blockPos.getZ();
/* 50 */               if (i1 * i1 + o * o <= m * m) {
/* 51 */                 mutable2.set(l, structureWorldAccess.getTopY(Heightmap.Type.WORLD_SURFACE, l, n) - 1, n);
/* 52 */                 if (isSoil(structureWorldAccess.getBlockState((BlockPos)mutable2))) {
/* 53 */                   structureWorldAccess.setBlockState((BlockPos)mutable2, Blocks.PODZOL.getDefaultState(), 2);
/*    */                 }
/*    */               } 
/*    */             } 
/*    */           } 
/*    */         } 
/*    */         
/* 60 */         for (int k = 0; k < j && structureWorldAccess.isAir((BlockPos)mutable); k++) {
/* 61 */           structureWorldAccess.setBlockState((BlockPos)mutable, BAMBOO, 2);
/* 62 */           mutable.move(Direction.UP, 1);
/*    */         } 
/*    */         
/* 65 */         if (mutable.getY() - blockPos.getY() >= 3) {
/* 66 */           structureWorldAccess.setBlockState((BlockPos)mutable, BAMBOO_TOP_1, 2);
/* 67 */           structureWorldAccess.setBlockState((BlockPos)mutable.move(Direction.DOWN, 1), BAMBOO_TOP_2, 2);
/* 68 */           structureWorldAccess.setBlockState((BlockPos)mutable.move(Direction.DOWN, 1), BAMBOO_TOP_3, 2);
/*    */         } 
/*    */       } 
/*    */       
/* 72 */       i++;
/*    */     } 
/*    */     
/* 75 */     return (i > 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\BambooFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */