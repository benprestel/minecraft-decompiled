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
/*    */ public class BlueIceFeature
/*    */   extends Feature<DefaultFeatureConfig> {
/*    */   public BlueIceFeature(Codec<DefaultFeatureConfig> codec) {
/* 15 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/* 20 */     BlockPos blockPos = context.getOrigin();
/* 21 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 22 */     Random random = context.getRandom();
/* 23 */     if (blockPos.getY() > structureWorldAccess.getSeaLevel() - 1)
/* 24 */       return false; 
/* 25 */     if (!structureWorldAccess.getBlockState(blockPos).isOf(Blocks.WATER) && !structureWorldAccess.getBlockState(blockPos.down()).isOf(Blocks.WATER)) {
/* 26 */       return false;
/*    */     }
/* 28 */     boolean bl = false;
/*    */     
/* 30 */     for (Direction direction : Direction.values()) {
/* 31 */       if (direction != Direction.DOWN && structureWorldAccess.getBlockState(blockPos.offset(direction)).isOf(Blocks.PACKED_ICE)) {
/* 32 */         bl = true;
/*    */         
/*    */         break;
/*    */       } 
/*    */     } 
/* 37 */     if (!bl) {
/* 38 */       return false;
/*    */     }
/* 40 */     structureWorldAccess.setBlockState(blockPos, Blocks.BLUE_ICE.getDefaultState(), 2);
/*    */     
/* 42 */     for (int i = 0; i < 200; i++) {
/* 43 */       int j = random.nextInt(5) - random.nextInt(6);
/* 44 */       int k = 3;
/* 45 */       if (j < 2) {
/* 46 */         k += j / 2;
/*    */       }
/*    */       
/* 49 */       if (k >= 1) {
/* 50 */         BlockPos blockPos2 = blockPos.add(random.nextInt(k) - random.nextInt(k), j, random.nextInt(k) - random.nextInt(k));
/* 51 */         BlockState blockState = structureWorldAccess.getBlockState(blockPos2);
/* 52 */         if (blockState.isAir() || blockState.isOf(Blocks.WATER) || blockState.isOf(Blocks.PACKED_ICE) || blockState.isOf(Blocks.ICE)) {
/* 53 */           for (Direction direction2 : Direction.values()) {
/* 54 */             BlockState blockState2 = structureWorldAccess.getBlockState(blockPos2.offset(direction2));
/* 55 */             if (blockState2.isOf(Blocks.BLUE_ICE)) {
/* 56 */               structureWorldAccess.setBlockState(blockPos2, Blocks.BLUE_ICE.getDefaultState(), 2);
/*    */               
/*    */               break;
/*    */             } 
/*    */           } 
/*    */         }
/*    */       } 
/*    */     } 
/* 64 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\BlueIceFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */