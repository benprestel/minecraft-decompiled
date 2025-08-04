/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import java.util.Map;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.ChestBlockEntity;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
/*     */ import net.minecraft.structure.processor.StructureProcessor;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class IglooGenerator
/*     */ {
/*     */   public static final int OFFSET_Y = 90;
/*     */   static final Identifier TOP_TEMPLATE = Identifier.ofVanilla("igloo/top");
/*     */   private static final Identifier MIDDLE_TEMPLATE = Identifier.ofVanilla("igloo/middle");
/*     */   private static final Identifier BOTTOM_TEMPLATE = Identifier.ofVanilla("igloo/bottom");
/*     */   static final Map<Identifier, BlockPos> OFFSETS = (Map<Identifier, BlockPos>)ImmutableMap.of(TOP_TEMPLATE, new BlockPos(3, 5, 5), MIDDLE_TEMPLATE, new BlockPos(1, 3, 1), BOTTOM_TEMPLATE, new BlockPos(3, 6, 7));
/*     */   static final Map<Identifier, BlockPos> OFFSETS_FROM_TOP = (Map<Identifier, BlockPos>)ImmutableMap.of(TOP_TEMPLATE, BlockPos.ORIGIN, MIDDLE_TEMPLATE, new BlockPos(2, -3, 4), BOTTOM_TEMPLATE, new BlockPos(0, -3, -2));
/*     */   
/*     */   public static void addPieces(StructureTemplateManager manager, BlockPos pos, BlockRotation rotation, StructurePiecesHolder holder, Random random) {
/*  40 */     if (random.nextDouble() < 0.5D) {
/*  41 */       int i = random.nextInt(8) + 4;
/*  42 */       holder.addPiece(new Piece(manager, BOTTOM_TEMPLATE, pos, rotation, i * 3));
/*     */       
/*  44 */       for (int j = 0; j < i - 1; j++) {
/*  45 */         holder.addPiece(new Piece(manager, MIDDLE_TEMPLATE, pos, rotation, j * 3));
/*     */       }
/*     */     } 
/*     */     
/*  49 */     holder.addPiece(new Piece(manager, TOP_TEMPLATE, pos, rotation, 0));
/*     */   }
/*     */   
/*     */   public static class Piece
/*     */     extends SimpleStructurePiece {
/*     */     public Piece(StructureTemplateManager manager, Identifier identifier, BlockPos pos, BlockRotation rotation, int yOffset) {
/*  55 */       super(StructurePieceType.IGLOO, 0, manager, identifier, identifier.toString(), createPlacementData(rotation, identifier), getPosOffset(identifier, pos, yOffset));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Piece(StructureTemplateManager manager, NbtCompound nbt) {
/*  64 */       super(StructurePieceType.IGLOO, nbt, manager, identifier -> createPlacementData(nbtCompound.get("Rot", BlockRotation.ENUM_NAME_CODEC).orElseThrow(), identifier));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static StructurePlacementData createPlacementData(BlockRotation rotation, Identifier identifier) {
/*  70 */       return (new StructurePlacementData()).setRotation(rotation).setMirror(BlockMirror.NONE).setPosition(IglooGenerator.OFFSETS.get(identifier)).addProcessor((StructureProcessor)BlockIgnoreStructureProcessor.IGNORE_STRUCTURE_BLOCKS).setLiquidSettings(StructureLiquidSettings.IGNORE_WATERLOGGING);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private static BlockPos getPosOffset(Identifier identifier, BlockPos pos, int yOffset) {
/*  78 */       return pos.add((Vec3i)IglooGenerator.OFFSETS_FROM_TOP.get(identifier)).down(yOffset);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  83 */       super.writeNbt(context, nbt);
/*  84 */       nbt.put("Rot", BlockRotation.ENUM_NAME_CODEC, this.placementData.getRotation());
/*     */     }
/*     */ 
/*     */     
/*     */     protected void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox) {
/*  89 */       if (!"chest".equals(metadata))
/*  90 */         return;  world.setBlockState(pos, Blocks.AIR.getDefaultState(), 3);
/*  91 */       BlockEntity blockEntity = world.getBlockEntity(pos.down());
/*  92 */       if (blockEntity instanceof ChestBlockEntity) {
/*  93 */         ((ChestBlockEntity)blockEntity).setLootTable(LootTables.IGLOO_CHEST_CHEST, random.nextLong());
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/* 108 */       Identifier identifier = Identifier.of(this.templateIdString);
/* 109 */       StructurePlacementData structurePlacementData = createPlacementData(this.placementData.getRotation(), identifier);
/* 110 */       BlockPos blockPos = IglooGenerator.OFFSETS_FROM_TOP.get(identifier);
/* 111 */       BlockPos blockPos2 = this.pos.add((Vec3i)StructureTemplate.transform(structurePlacementData, new BlockPos(3 - blockPos.getX(), 0, -blockPos.getZ())));
/* 112 */       int i = world.getTopY(Heightmap.Type.WORLD_SURFACE_WG, blockPos2.getX(), blockPos2.getZ());
/* 113 */       BlockPos blockPos3 = this.pos;
/* 114 */       this.pos = this.pos.add(0, i - 90 - 1, 0);
/* 115 */       super.generate(world, structureAccessor, chunkGenerator, random, chunkBox, chunkPos, pivot);
/* 116 */       if (identifier.equals(IglooGenerator.TOP_TEMPLATE)) {
/* 117 */         BlockPos blockPos4 = this.pos.add((Vec3i)StructureTemplate.transform(structurePlacementData, new BlockPos(3, 0, 5)));
/* 118 */         BlockState blockState = world.getBlockState(blockPos4.down());
/* 119 */         if (!blockState.isAir() && !blockState.isOf(Blocks.LADDER)) {
/* 120 */           world.setBlockState(blockPos4, Blocks.SNOW_BLOCK.getDefaultState(), 3);
/*     */         }
/*     */       } 
/*     */       
/* 124 */       this.pos = blockPos3;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\IglooGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */