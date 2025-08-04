/*    */ package net.minecraft.world.gen.structure;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectListIterator;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.block.entity.BrushableBlockEntity;
/*    */ import net.minecraft.loot.LootTables;
/*    */ import net.minecraft.structure.DesertTempleGenerator;
/*    */ import net.minecraft.structure.StructurePiece;
/*    */ import net.minecraft.structure.StructurePiecesList;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.collection.SortedArraySet;
/*    */ import net.minecraft.util.math.BlockBox;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.StructureAccessor;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*    */ 
/*    */ public class DesertPyramidStructure extends BasicTempleStructure {
/*    */   public DesertPyramidStructure(Structure.Config config) {
/* 28 */     super(DesertTempleGenerator::new, 21, 21, config);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<DesertPyramidStructure> CODEC = createCodec(DesertPyramidStructure::new);
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void postPlace(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox box, ChunkPos chunkPos, StructurePiecesList pieces) {
/* 41 */     SortedArraySet sortedArraySet = SortedArraySet.create(Vec3i::compareTo);
/*    */     
/* 43 */     for (StructurePiece structurePiece : pieces.pieces()) {
/* 44 */       if (structurePiece instanceof DesertTempleGenerator) { DesertTempleGenerator desertTempleGenerator = (DesertTempleGenerator)structurePiece;
/* 45 */         sortedArraySet.addAll(desertTempleGenerator.getPotentialSuspiciousSandPositions());
/* 46 */         placeSuspiciousSand(box, world, desertTempleGenerator.getBasementMarkerPos()); }
/*    */     
/*    */     } 
/*    */     
/* 50 */     ObjectArrayList<BlockPos> objectArrayList = new ObjectArrayList(sortedArraySet.stream().toList());
/* 51 */     Random random2 = Random.create(world.getSeed()).nextSplitter().split(pieces.getBoundingBox().getCenter());
/* 52 */     Util.shuffle((List)objectArrayList, random2);
/* 53 */     int i = Math.min(sortedArraySet.size(), random2.nextBetweenExclusive(5, 8));
/*    */     
/* 55 */     for (ObjectListIterator<BlockPos> objectListIterator = objectArrayList.iterator(); objectListIterator.hasNext(); ) { BlockPos blockPos = objectListIterator.next();
/* 56 */       if (i > 0) {
/* 57 */         i--;
/* 58 */         placeSuspiciousSand(box, world, blockPos); continue;
/* 59 */       }  if (box.contains((Vec3i)blockPos)) {
/* 60 */         world.setBlockState(blockPos, Blocks.SAND.getDefaultState(), 2);
/*    */       } }
/*    */   
/*    */   }
/*    */   
/*    */   private static void placeSuspiciousSand(BlockBox box, StructureWorldAccess world, BlockPos pos) {
/* 66 */     if (box.contains((Vec3i)pos)) {
/* 67 */       world.setBlockState(pos, Blocks.SUSPICIOUS_SAND.getDefaultState(), 2);
/*    */       
/* 69 */       world.getBlockEntity(pos, BlockEntityType.BRUSHABLE_BLOCK).ifPresent(blockEntity -> blockEntity.setLootTable(LootTables.DESERT_PYRAMID_ARCHAEOLOGY, blockPos.asLong()));
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public StructureType<?> getType() {
/* 75 */     return StructureType.DESERT_PYRAMID;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\DesertPyramidStructure.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */