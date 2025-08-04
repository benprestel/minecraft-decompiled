/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.PaleMossCarpetBlock;
/*    */ import net.minecraft.block.TallPlantBlock;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class SimpleBlockFeature extends Feature<SimpleBlockFeatureConfig> {
/*    */   public SimpleBlockFeature(Codec<SimpleBlockFeatureConfig> codec) {
/* 14 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<SimpleBlockFeatureConfig> context) {
/* 19 */     SimpleBlockFeatureConfig simpleBlockFeatureConfig = (SimpleBlockFeatureConfig)context.getConfig();
/* 20 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 21 */     BlockPos blockPos = context.getOrigin();
/* 22 */     BlockState blockState = simpleBlockFeatureConfig.toPlace().get(context.getRandom(), blockPos);
/* 23 */     if (blockState.canPlaceAt((WorldView)structureWorldAccess, blockPos)) {
/* 24 */       if (blockState.getBlock() instanceof TallPlantBlock) {
/* 25 */         if (structureWorldAccess.isAir(blockPos.up()))
/*    */         
/*    */         { 
/*    */           
/* 29 */           TallPlantBlock.placeAt((WorldAccess)structureWorldAccess, blockState, blockPos, 2); } else { return false; } 
/* 30 */       } else if (blockState.getBlock() instanceof PaleMossCarpetBlock) {
/* 31 */         PaleMossCarpetBlock.placeAt((WorldAccess)structureWorldAccess, blockPos, structureWorldAccess.getRandom(), 2);
/*    */       } else {
/* 33 */         structureWorldAccess.setBlockState(blockPos, blockState, 2);
/*    */       } 
/*    */       
/* 36 */       if (simpleBlockFeatureConfig.scheduleTick()) {
/* 37 */         structureWorldAccess.scheduleBlockTick(blockPos, structureWorldAccess.getBlockState(blockPos).getBlock(), 1);
/*    */       }
/*    */       
/* 40 */       return true;
/*    */     } 
/* 42 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\SimpleBlockFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */