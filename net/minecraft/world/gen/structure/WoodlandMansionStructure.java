/*    */ package net.minecraft.world.gen.structure;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.List;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.structure.StructurePiecesCollector;
/*    */ import net.minecraft.structure.StructurePiecesList;
/*    */ import net.minecraft.structure.WoodlandMansionGenerator;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.math.BlockBox;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.StructureAccessor;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*    */ 
/*    */ public class WoodlandMansionStructure extends Structure {
/*    */   public WoodlandMansionStructure(Structure.Config config) {
/* 25 */     super(config);
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) {
/* 30 */     BlockRotation blockRotation = BlockRotation.random((Random)context.random());
/* 31 */     BlockPos blockPos = getShiftedPos(context, blockRotation);
/* 32 */     if (blockPos.getY() < 60)
/* 33 */       return Optional.empty(); 
/* 34 */     return Optional.of(new Structure.StructurePosition(blockPos, collector -> addPieces(collector, context, blockPos, blockRotation)));
/*    */   }
/*    */   public static final MapCodec<WoodlandMansionStructure> CODEC = createCodec(WoodlandMansionStructure::new);
/*    */   private void addPieces(StructurePiecesCollector collector, Structure.Context context, BlockPos pos, BlockRotation rotation) {
/* 38 */     List<WoodlandMansionGenerator.Piece> list = Lists.newLinkedList();
/* 39 */     WoodlandMansionGenerator.addPieces(context.structureTemplateManager(), pos, rotation, list, (Random)context.random());
/* 40 */     Objects.requireNonNull(collector); list.forEach(collector::addPiece);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void postPlace(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox box, ChunkPos chunkPos, StructurePiecesList pieces) {
/* 53 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 54 */     int i = world.getBottomY();
/* 55 */     BlockBox blockBox = pieces.getBoundingBox();
/* 56 */     int j = blockBox.getMinY();
/*    */     
/* 58 */     for (int k = box.getMinX(); k <= box.getMaxX(); k++) {
/* 59 */       for (int l = box.getMinZ(); l <= box.getMaxZ(); l++) {
/* 60 */         mutable.set(k, j, l);
/* 61 */         if (!world.isAir((BlockPos)mutable) && blockBox.contains((Vec3i)mutable) && pieces.contains((BlockPos)mutable))
/* 62 */           for (int m = j - 1; m > i; ) {
/* 63 */             mutable.setY(m);
/* 64 */             if (world.isAir((BlockPos)mutable) || world.getBlockState((BlockPos)mutable).isLiquid()) {
/*    */ 
/*    */ 
/*    */               
/* 68 */               world.setBlockState((BlockPos)mutable, Blocks.COBBLESTONE.getDefaultState(), 2);
/*    */               m--;
/*    */             } 
/*    */           }  
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public StructureType<?> getType() {
/* 77 */     return StructureType.WOODLAND_MANSION;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\WoodlandMansionStructure.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */