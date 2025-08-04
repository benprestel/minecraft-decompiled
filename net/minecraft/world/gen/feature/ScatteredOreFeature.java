/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class ScatteredOreFeature
/*    */   extends Feature<OreFeatureConfig> {
/*    */   ScatteredOreFeature(Codec<OreFeatureConfig> codec) {
/* 15 */     super(codec);
/*    */   }
/*    */   private static final int MAX_SPREAD = 7;
/*    */   
/*    */   public boolean generate(FeatureContext<OreFeatureConfig> context) {
/* 20 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 21 */     Random random = context.getRandom();
/* 22 */     OreFeatureConfig oreFeatureConfig = (OreFeatureConfig)context.getConfig();
/* 23 */     BlockPos blockPos = context.getOrigin();
/* 24 */     int i = random.nextInt(oreFeatureConfig.size + 1);
/* 25 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*    */     
/* 27 */     for (int j = 0; j < i; j++) {
/* 28 */       setPos(mutable, random, blockPos, Math.min(j, 7));
/* 29 */       BlockState blockState = structureWorldAccess.getBlockState((BlockPos)mutable);
/*    */       
/* 31 */       for (OreFeatureConfig.Target target : oreFeatureConfig.targets) {
/* 32 */         Objects.requireNonNull(structureWorldAccess); if (OreFeature.shouldPlace(blockState, structureWorldAccess::getBlockState, random, oreFeatureConfig, target, mutable)) {
/* 33 */           structureWorldAccess.setBlockState((BlockPos)mutable, target.state, 2);
/*    */           
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     } 
/* 39 */     return true;
/*    */   }
/*    */   
/*    */   private void setPos(BlockPos.Mutable mutable, Random random, BlockPos origin, int spread) {
/* 43 */     int i = getSpread(random, spread);
/* 44 */     int j = getSpread(random, spread);
/* 45 */     int k = getSpread(random, spread);
/* 46 */     mutable.set((Vec3i)origin, i, j, k);
/*    */   }
/*    */   
/*    */   private int getSpread(Random random, int spread) {
/* 50 */     return Math.round((random.nextFloat() - random.nextFloat()) * spread);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\ScatteredOreFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */