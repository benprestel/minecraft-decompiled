/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class DiskFeature extends Feature<DiskFeatureConfig> {
/*    */   public DiskFeature(Codec<DiskFeatureConfig> codec) {
/* 13 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<DiskFeatureConfig> context) {
/* 18 */     DiskFeatureConfig diskFeatureConfig = (DiskFeatureConfig)context.getConfig();
/* 19 */     BlockPos blockPos = context.getOrigin();
/* 20 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 21 */     Random random = context.getRandom();
/* 22 */     boolean bl = false;
/* 23 */     int i = blockPos.getY();
/* 24 */     int j = i + diskFeatureConfig.halfHeight();
/* 25 */     int k = i - diskFeatureConfig.halfHeight() - 1;
/* 26 */     int l = diskFeatureConfig.radius().get(random);
/* 27 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*    */     
/* 29 */     for (BlockPos blockPos2 : BlockPos.iterate(blockPos.add(-l, 0, -l), blockPos.add(l, 0, l))) {
/* 30 */       int m = blockPos2.getX() - blockPos.getX();
/* 31 */       int n = blockPos2.getZ() - blockPos.getZ();
/* 32 */       if (m * m + n * n > l * l)
/* 33 */         continue;  bl |= placeBlock(diskFeatureConfig, structureWorldAccess, random, j, k, mutable.set((Vec3i)blockPos2));
/*    */     } 
/*    */ 
/*    */     
/* 37 */     return bl;
/*    */   }
/*    */   
/*    */   protected boolean placeBlock(DiskFeatureConfig config, StructureWorldAccess world, Random random, int topY, int bottomY, BlockPos.Mutable pos) {
/* 41 */     boolean bl = false;
/* 42 */     boolean bl2 = false;
/*    */     
/* 44 */     for (int i = topY; i > bottomY; i--) {
/* 45 */       pos.setY(i);
/* 46 */       if (config.target().test(world, pos)) {
/* 47 */         BlockState blockState = config.stateProvider().getBlockState(world, random, (BlockPos)pos);
/* 48 */         world.setBlockState((BlockPos)pos, blockState, 2);
/* 49 */         if (!bl2) {
/* 50 */           markBlocksAboveForPostProcessing(world, (BlockPos)pos);
/*    */         }
/*    */         
/* 53 */         bl = true;
/* 54 */         bl2 = true;
/*    */       } else {
/* 56 */         bl2 = false;
/*    */       } 
/*    */     } 
/*    */     
/* 60 */     return bl;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\DiskFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */