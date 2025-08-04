/*    */ package net.minecraft.structure;
/*    */ 
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
/*    */ import net.minecraft.structure.processor.StructureProcessor;
/*    */ import net.minecraft.util.BlockMirror;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.BlockBox;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.ServerWorldAccess;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.StructureAccessor;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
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
/*    */ 
/*    */ 
/*    */ public class NetherFossilGenerator
/*    */ {
/*    */   private static final Identifier[] FOSSILS = new Identifier[] { 
/*    */       Identifier.ofVanilla("nether_fossils/fossil_1"), Identifier.ofVanilla("nether_fossils/fossil_2"), Identifier.ofVanilla("nether_fossils/fossil_3"), Identifier.ofVanilla("nether_fossils/fossil_4"), Identifier.ofVanilla("nether_fossils/fossil_5"), Identifier.ofVanilla("nether_fossils/fossil_6"), Identifier.ofVanilla("nether_fossils/fossil_7"), Identifier.ofVanilla("nether_fossils/fossil_8"), Identifier.ofVanilla("nether_fossils/fossil_9"), Identifier.ofVanilla("nether_fossils/fossil_10"), 
/*    */       Identifier.ofVanilla("nether_fossils/fossil_11"), Identifier.ofVanilla("nether_fossils/fossil_12"), Identifier.ofVanilla("nether_fossils/fossil_13"), Identifier.ofVanilla("nether_fossils/fossil_14") };
/*    */   
/*    */   public static void addPieces(StructureTemplateManager manager, StructurePiecesHolder holder, Random random, BlockPos pos) {
/* 39 */     BlockRotation blockRotation = BlockRotation.random(random);
/* 40 */     holder.addPiece(new Piece(manager, (Identifier)Util.getRandom((Object[])FOSSILS, random), pos, blockRotation));
/*    */   }
/*    */   
/*    */   public static class Piece extends SimpleStructurePiece {
/*    */     public Piece(StructureTemplateManager manager, Identifier template, BlockPos pos, BlockRotation rotation) {
/* 45 */       super(StructurePieceType.NETHER_FOSSIL, 0, manager, template, template.toString(), createPlacementData(rotation), pos);
/*    */     }
/*    */     
/*    */     public Piece(StructureTemplateManager manager, NbtCompound nbt) {
/* 49 */       super(StructurePieceType.NETHER_FOSSIL, nbt, manager, id -> createPlacementData(nbtCompound.get("Rot", BlockRotation.ENUM_NAME_CODEC).orElseThrow()));
/*    */     }
/*    */ 
/*    */     
/*    */     private static StructurePlacementData createPlacementData(BlockRotation rotation) {
/* 54 */       return (new StructurePlacementData()).setRotation(rotation).setMirror(BlockMirror.NONE).addProcessor((StructureProcessor)BlockIgnoreStructureProcessor.IGNORE_AIR_AND_STRUCTURE_BLOCKS);
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/* 61 */       super.writeNbt(context, nbt);
/* 62 */       nbt.put("Rot", BlockRotation.ENUM_NAME_CODEC, this.placementData.getRotation());
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     protected void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox) {}
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/* 79 */       BlockBox blockBox = this.template.calculateBoundingBox(this.placementData, this.pos);
/* 80 */       chunkBox.encompass(blockBox);
/* 81 */       super.generate(world, structureAccessor, chunkGenerator, random, chunkBox, chunkPos, pivot);
/* 82 */       generateDriedGhast(world, random, blockBox, chunkBox);
/*    */     }
/*    */     
/*    */     private void generateDriedGhast(StructureWorldAccess world, Random random, BlockBox box, BlockBox chunkBox) {
/* 86 */       Random random2 = Random.create(world.getSeed()).nextSplitter().split(box.getCenter());
/* 87 */       if (random2.nextFloat() < 0.5F) {
/* 88 */         int i = box.getMinX() + random2.nextInt(box.getBlockCountX());
/* 89 */         int j = box.getMinY();
/* 90 */         int k = box.getMinZ() + random2.nextInt(box.getBlockCountZ());
/* 91 */         BlockPos blockPos = new BlockPos(i, j, k);
/* 92 */         if (world.getBlockState(blockPos).isAir() && chunkBox.contains((Vec3i)blockPos))
/* 93 */           world.setBlockState(blockPos, Blocks.DRIED_GHAST.getDefaultState().rotate(BlockRotation.random(random2)), 2); 
/*    */       } 
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\NetherFossilGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */