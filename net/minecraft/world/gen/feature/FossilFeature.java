/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.structure.StructurePlacementData;
/*    */ import net.minecraft.structure.StructureTemplate;
/*    */ import net.minecraft.structure.StructureTemplateManager;
/*    */ import net.minecraft.structure.processor.StructureProcessorList;
/*    */ import net.minecraft.util.BlockMirror;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.math.BlockBox;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.ServerWorldAccess;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ import org.apache.commons.lang3.mutable.MutableInt;
/*    */ 
/*    */ public class FossilFeature extends Feature<FossilFeatureConfig> {
/*    */   public FossilFeature(Codec<FossilFeatureConfig> codec) {
/* 25 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<FossilFeatureConfig> context) {
/* 30 */     Random random = context.getRandom();
/* 31 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 32 */     BlockPos blockPos = context.getOrigin();
/* 33 */     BlockRotation blockRotation = BlockRotation.random(random);
/* 34 */     FossilFeatureConfig fossilFeatureConfig = (FossilFeatureConfig)context.getConfig();
/* 35 */     int i = random.nextInt(fossilFeatureConfig.fossilStructures.size());
/* 36 */     StructureTemplateManager structureTemplateManager = structureWorldAccess.toServerWorld().getServer().getStructureTemplateManager();
/* 37 */     StructureTemplate structureTemplate = structureTemplateManager.getTemplateOrBlank(fossilFeatureConfig.fossilStructures.get(i));
/* 38 */     StructureTemplate structureTemplate2 = structureTemplateManager.getTemplateOrBlank(fossilFeatureConfig.overlayStructures.get(i));
/* 39 */     ChunkPos chunkPos = new ChunkPos(blockPos);
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 44 */     BlockBox blockBox = new BlockBox(chunkPos.getStartX() - 16, structureWorldAccess.getBottomY(), chunkPos.getStartZ() - 16, chunkPos.getEndX() + 16, structureWorldAccess.getTopYInclusive(), chunkPos.getEndZ() + 16);
/*    */ 
/*    */ 
/*    */     
/* 48 */     StructurePlacementData structurePlacementData = (new StructurePlacementData()).setRotation(blockRotation).setBoundingBox(blockBox).setRandom(random);
/* 49 */     Vec3i vec3i = structureTemplate.getRotatedSize(blockRotation);
/* 50 */     BlockPos blockPos2 = blockPos.add(-vec3i.getX() / 2, 0, -vec3i.getZ() / 2);
/* 51 */     int j = blockPos.getY();
/*    */     int k;
/* 53 */     for (k = 0; k < vec3i.getX(); k++) {
/* 54 */       for (int l = 0; l < vec3i.getZ(); l++) {
/* 55 */         j = Math.min(j, structureWorldAccess.getTopY(Heightmap.Type.OCEAN_FLOOR_WG, blockPos2.getX() + k, blockPos2.getZ() + l));
/*    */       }
/*    */     } 
/*    */     
/* 59 */     k = Math.max(j - 15 - random.nextInt(10), structureWorldAccess.getBottomY() + 10);
/* 60 */     BlockPos blockPos3 = structureTemplate.offsetByTransformedSize(blockPos2.withY(k), BlockMirror.NONE, blockRotation);
/* 61 */     if (getEmptyCorners(structureWorldAccess, structureTemplate.calculateBoundingBox(structurePlacementData, blockPos3)) > fossilFeatureConfig.maxEmptyCorners) {
/* 62 */       return false;
/*    */     }
/* 64 */     structurePlacementData.clearProcessors();
/* 65 */     Objects.requireNonNull(structurePlacementData); ((StructureProcessorList)fossilFeatureConfig.fossilProcessors.value()).getList().forEach(structurePlacementData::addProcessor);
/* 66 */     structureTemplate.place((ServerWorldAccess)structureWorldAccess, blockPos3, blockPos3, structurePlacementData, random, 260);
/* 67 */     structurePlacementData.clearProcessors();
/* 68 */     Objects.requireNonNull(structurePlacementData); ((StructureProcessorList)fossilFeatureConfig.overlayProcessors.value()).getList().forEach(structurePlacementData::addProcessor);
/* 69 */     structureTemplate2.place((ServerWorldAccess)structureWorldAccess, blockPos3, blockPos3, structurePlacementData, random, 260);
/* 70 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   private static int getEmptyCorners(StructureWorldAccess world, BlockBox box) {
/* 75 */     MutableInt mutableInt = new MutableInt(0);
/* 76 */     box.forEachVertex(pos -> {
/*    */           BlockState blockState = structureWorldAccess.getBlockState(pos);
/*    */           if (blockState.isAir() || blockState.isOf(Blocks.LAVA) || blockState.isOf(Blocks.WATER)) {
/*    */             mutableInt.add(1);
/*    */           }
/*    */         });
/* 82 */     return mutableInt.getValue().intValue();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\FossilFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */