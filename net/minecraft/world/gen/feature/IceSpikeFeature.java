/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.ModifiableWorld;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class IceSpikeFeature extends Feature<DefaultFeatureConfig> {
/*    */   public IceSpikeFeature(Codec<DefaultFeatureConfig> codec) {
/* 14 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/* 19 */     BlockPos blockPos = context.getOrigin();
/* 20 */     Random random = context.getRandom();
/* 21 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/*    */     
/* 23 */     while (structureWorldAccess.isAir(blockPos) && blockPos.getY() > structureWorldAccess.getBottomY() + 2) {
/* 24 */       blockPos = blockPos.down();
/*    */     }
/*    */     
/* 27 */     if (!structureWorldAccess.getBlockState(blockPos).isOf(Blocks.SNOW_BLOCK)) {
/* 28 */       return false;
/*    */     }
/* 30 */     blockPos = blockPos.up(random.nextInt(4));
/* 31 */     int i = random.nextInt(4) + 7;
/* 32 */     int j = i / 4 + random.nextInt(2);
/* 33 */     if (j > 1 && random.nextInt(60) == 0) {
/* 34 */       blockPos = blockPos.up(10 + random.nextInt(30));
/*    */     }
/*    */     int k;
/* 37 */     for (k = 0; k < i; k++) {
/* 38 */       float f = (1.0F - k / i) * j;
/* 39 */       int l = MathHelper.ceil(f);
/*    */       
/* 41 */       for (int m = -l; m <= l; m++) {
/* 42 */         float g = MathHelper.abs(m) - 0.25F;
/*    */         
/* 44 */         for (int n = -l; n <= l; n++) {
/* 45 */           float h = MathHelper.abs(n) - 0.25F;
/* 46 */           if (((m == 0 && n == 0) || g * g + h * h <= f * f) && ((m != -l && m != l && n != -l && n != l) || random.nextFloat() <= 0.75F)) {
/* 47 */             BlockState blockState = structureWorldAccess.getBlockState(blockPos.add(m, k, n));
/* 48 */             if (blockState.isAir() || isSoil(blockState) || blockState.isOf(Blocks.SNOW_BLOCK) || blockState.isOf(Blocks.ICE)) {
/* 49 */               setBlockState((ModifiableWorld)structureWorldAccess, blockPos.add(m, k, n), Blocks.PACKED_ICE.getDefaultState());
/*    */             }
/*    */             
/* 52 */             if (k != 0 && l > 1) {
/* 53 */               blockState = structureWorldAccess.getBlockState(blockPos.add(m, -k, n));
/* 54 */               if (blockState.isAir() || isSoil(blockState) || blockState.isOf(Blocks.SNOW_BLOCK) || blockState.isOf(Blocks.ICE)) {
/* 55 */                 setBlockState((ModifiableWorld)structureWorldAccess, blockPos.add(m, -k, n), Blocks.PACKED_ICE.getDefaultState());
/*    */               }
/*    */             } 
/*    */           } 
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 63 */     k = j - 1;
/* 64 */     if (k < 0) {
/* 65 */       k = 0;
/* 66 */     } else if (k > 1) {
/* 67 */       k = 1;
/*    */     } 
/*    */     
/* 70 */     for (int o = -k; o <= k; o++) {
/* 71 */       for (int l = -k; l <= k; l++) {
/* 72 */         BlockPos blockPos2 = blockPos.add(o, -1, l);
/* 73 */         int p = 50;
/* 74 */         if (Math.abs(o) == 1 && Math.abs(l) == 1) {
/* 75 */           p = random.nextInt(5);
/*    */         }
/*    */         
/* 78 */         while (blockPos2.getY() > 50) {
/* 79 */           BlockState blockState2 = structureWorldAccess.getBlockState(blockPos2);
/* 80 */           if (blockState2.isAir() || isSoil(blockState2) || blockState2.isOf(Blocks.SNOW_BLOCK) || blockState2.isOf(Blocks.ICE) || blockState2.isOf(Blocks.PACKED_ICE)) {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */             
/* 88 */             setBlockState((ModifiableWorld)structureWorldAccess, blockPos2, Blocks.PACKED_ICE.getDefaultState());
/* 89 */             blockPos2 = blockPos2.down();
/* 90 */             if (--p <= 0) {
/* 91 */               blockPos2 = blockPos2.down(random.nextInt(5) + 1);
/* 92 */               p = random.nextInt(5);
/*    */             } 
/*    */           } 
/*    */         } 
/*    */       } 
/*    */     } 
/* 98 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\IceSpikeFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */