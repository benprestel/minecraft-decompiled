/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.ServerWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class EndPlatformFeature extends Feature<DefaultFeatureConfig> {
/*    */   public EndPlatformFeature(Codec<DefaultFeatureConfig> codec) {
/* 12 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/* 17 */     generate((ServerWorldAccess)context.getWorld(), context.getOrigin(), false);
/* 18 */     return true;
/*    */   }
/*    */   
/*    */   public static void generate(ServerWorldAccess world, BlockPos pos, boolean breakBlocks) {
/* 22 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*    */     
/* 24 */     for (int i = -2; i <= 2; i++) {
/* 25 */       for (int j = -2; j <= 2; j++) {
/* 26 */         for (int k = -1; k < 3; k++) {
/* 27 */           BlockPos.Mutable mutable1 = mutable.set((Vec3i)pos).move(j, k, i);
/* 28 */           Block block = (k == -1) ? Blocks.OBSIDIAN : Blocks.AIR;
/* 29 */           if (!world.getBlockState((BlockPos)mutable1).isOf(block)) {
/* 30 */             if (breakBlocks) {
/* 31 */               world.breakBlock((BlockPos)mutable1, true, null);
/*    */             }
/*    */             
/* 34 */             world.setBlockState((BlockPos)mutable1, block.getDefaultState(), 3);
/*    */           } 
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\EndPlatformFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */