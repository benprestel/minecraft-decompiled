/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.AbstractPlantStemBlock;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class TwistingVinesFeature extends Feature<TwistingVinesFeatureConfig> {
/*    */   public TwistingVinesFeature(Codec<TwistingVinesFeatureConfig> codec) {
/* 18 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<TwistingVinesFeatureConfig> context) {
/* 23 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 24 */     BlockPos blockPos = context.getOrigin();
/* 25 */     if (isNotSuitable((WorldAccess)structureWorldAccess, blockPos)) {
/* 26 */       return false;
/*    */     }
/* 28 */     Random random = context.getRandom();
/* 29 */     TwistingVinesFeatureConfig twistingVinesFeatureConfig = (TwistingVinesFeatureConfig)context.getConfig();
/* 30 */     int i = twistingVinesFeatureConfig.spreadWidth();
/* 31 */     int j = twistingVinesFeatureConfig.spreadHeight();
/* 32 */     int k = twistingVinesFeatureConfig.maxHeight();
/* 33 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*    */     
/* 35 */     for (int l = 0; l < i * i; l++) {
/* 36 */       mutable.set((Vec3i)blockPos).move(MathHelper.nextInt(random, -i, i), MathHelper.nextInt(random, -j, j), MathHelper.nextInt(random, -i, i));
/* 37 */       if (canGenerate((WorldAccess)structureWorldAccess, mutable) && !isNotSuitable((WorldAccess)structureWorldAccess, (BlockPos)mutable)) {
/* 38 */         int m = MathHelper.nextInt(random, 1, k);
/* 39 */         if (random.nextInt(6) == 0) {
/* 40 */           m *= 2;
/*    */         }
/*    */         
/* 43 */         if (random.nextInt(5) == 0) {
/* 44 */           m = 1;
/*    */         }
/*    */         
/* 47 */         int n = 17;
/* 48 */         int o = 25;
/* 49 */         generateVineColumn((WorldAccess)structureWorldAccess, random, mutable, m, 17, 25);
/*    */       } 
/*    */     } 
/*    */     
/* 53 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   private static boolean canGenerate(WorldAccess world, BlockPos.Mutable pos) {
/*    */     do {
/* 59 */       pos.move(0, -1, 0);
/* 60 */       if (world.isOutOfHeightLimit((BlockPos)pos)) {
/* 61 */         return false;
/*    */       }
/* 63 */     } while (world.getBlockState((BlockPos)pos).isAir());
/*    */     
/* 65 */     pos.move(0, 1, 0);
/* 66 */     return true;
/*    */   }
/*    */   
/*    */   public static void generateVineColumn(WorldAccess world, Random random, BlockPos.Mutable pos, int maxLength, int minAge, int maxAge) {
/* 70 */     for (int i = 1; i <= maxLength; i++) {
/* 71 */       if (world.isAir((BlockPos)pos)) {
/* 72 */         if (i == maxLength || !world.isAir(pos.up())) {
/* 73 */           world.setBlockState((BlockPos)pos, (BlockState)Blocks.TWISTING_VINES.getDefaultState().with((Property)AbstractPlantStemBlock.AGE, Integer.valueOf(MathHelper.nextInt(random, minAge, maxAge))), 2);
/*    */ 
/*    */           
/*    */           break;
/*    */         } 
/*    */         
/* 79 */         world.setBlockState((BlockPos)pos, Blocks.TWISTING_VINES_PLANT.getDefaultState(), 2);
/*    */       } 
/*    */       
/* 82 */       pos.move(Direction.UP);
/*    */     } 
/*    */   }
/*    */   
/*    */   private static boolean isNotSuitable(WorldAccess world, BlockPos pos) {
/* 87 */     if (!world.isAir(pos)) {
/* 88 */       return true;
/*    */     }
/* 90 */     BlockState blockState = world.getBlockState(pos.down());
/* 91 */     return (!blockState.isOf(Blocks.NETHERRACK) && !blockState.isOf(Blocks.WARPED_NYLIUM) && !blockState.isOf(Blocks.WARPED_WART_BLOCK));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\TwistingVinesFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */