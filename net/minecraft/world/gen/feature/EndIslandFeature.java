/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.ModifiableWorld;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class EndIslandFeature extends Feature<DefaultFeatureConfig> {
/*    */   public EndIslandFeature(Codec<DefaultFeatureConfig> codec) {
/* 13 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/* 18 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 19 */     Random random = context.getRandom();
/* 20 */     BlockPos blockPos = context.getOrigin();
/* 21 */     float f = random.nextInt(3) + 4.0F;
/*    */     
/* 23 */     for (int i = 0; f > 0.5F; i--) {
/* 24 */       for (int j = MathHelper.floor(-f); j <= MathHelper.ceil(f); j++) {
/* 25 */         for (int k = MathHelper.floor(-f); k <= MathHelper.ceil(f); k++) {
/* 26 */           if ((j * j + k * k) <= (f + 1.0F) * (f + 1.0F)) {
/* 27 */             setBlockState((ModifiableWorld)structureWorldAccess, blockPos.add(j, i, k), Blocks.END_STONE.getDefaultState());
/*    */           }
/*    */         } 
/*    */       } 
/*    */       
/* 32 */       f -= random.nextInt(2) + 0.5F;
/*    */     } 
/*    */     
/* 35 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\EndIslandFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */