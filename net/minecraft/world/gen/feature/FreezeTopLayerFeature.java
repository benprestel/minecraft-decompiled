/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.SnowyBlock;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class FreezeTopLayerFeature extends Feature<DefaultFeatureConfig> {
/*    */   public FreezeTopLayerFeature(Codec<DefaultFeatureConfig> codec) {
/* 17 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/* 22 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 23 */     BlockPos blockPos = context.getOrigin();
/* 24 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 25 */     BlockPos.Mutable mutable2 = new BlockPos.Mutable();
/*    */     
/* 27 */     for (int i = 0; i < 16; i++) {
/* 28 */       for (int j = 0; j < 16; j++) {
/* 29 */         int k = blockPos.getX() + i;
/* 30 */         int l = blockPos.getZ() + j;
/* 31 */         int m = structureWorldAccess.getTopY(Heightmap.Type.MOTION_BLOCKING, k, l);
/* 32 */         mutable.set(k, m, l);
/* 33 */         mutable2.set((Vec3i)mutable).move(Direction.DOWN, 1);
/* 34 */         Biome biome = (Biome)structureWorldAccess.getBiome((BlockPos)mutable).value();
/* 35 */         if (biome.canSetIce((WorldView)structureWorldAccess, (BlockPos)mutable2, false)) {
/* 36 */           structureWorldAccess.setBlockState((BlockPos)mutable2, Blocks.ICE.getDefaultState(), 2);
/*    */         }
/*    */         
/* 39 */         if (biome.canSetSnow((WorldView)structureWorldAccess, (BlockPos)mutable)) {
/* 40 */           structureWorldAccess.setBlockState((BlockPos)mutable, Blocks.SNOW.getDefaultState(), 2);
/* 41 */           BlockState blockState = structureWorldAccess.getBlockState((BlockPos)mutable2);
/* 42 */           if (blockState.contains((Property)SnowyBlock.SNOWY)) {
/* 43 */             structureWorldAccess.setBlockState((BlockPos)mutable2, (BlockState)blockState.with((Property)SnowyBlock.SNOWY, Boolean.valueOf(true)), 2);
/*    */           }
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 49 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\FreezeTopLayerFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */