/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.ChestBlock;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.ChestBlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.mob.DrownedEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
/*     */ import net.minecraft.structure.processor.BlockRotStructureProcessor;
/*     */ import net.minecraft.structure.processor.StructureProcessor;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.structure.OceanRuinStructure;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Piece
/*     */   extends SimpleStructurePiece
/*     */ {
/*     */   private final OceanRuinStructure.BiomeTemperature biomeType;
/*     */   private final float integrity;
/*     */   private final boolean large;
/*     */   
/*     */   public Piece(StructureTemplateManager structureTemplateManager, Identifier template, BlockPos pos, BlockRotation rotation, float integrity, OceanRuinStructure.BiomeTemperature biomeType, boolean large) {
/* 235 */     super(StructurePieceType.OCEAN_TEMPLE, 0, structureTemplateManager, template, template.toString(), createPlacementData(rotation, integrity, biomeType), pos);
/* 236 */     this.integrity = integrity;
/* 237 */     this.biomeType = biomeType;
/* 238 */     this.large = large;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private Piece(StructureTemplateManager holder, NbtCompound nbt, BlockRotation rotation, float integrity, OceanRuinStructure.BiomeTemperature biomeType, boolean large) {
/* 244 */     super(StructurePieceType.OCEAN_TEMPLE, nbt, holder, identifier -> createPlacementData(blockRotation, f, biomeTemperature));
/* 245 */     this.integrity = integrity;
/* 246 */     this.biomeType = biomeType;
/* 247 */     this.large = large;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static StructurePlacementData createPlacementData(BlockRotation rotation, float integrity, OceanRuinStructure.BiomeTemperature temperature) {
/* 253 */     StructureProcessor structureProcessor = (temperature == OceanRuinStructure.BiomeTemperature.COLD) ? OceanRuinGenerator.SUSPICIOUS_GRAVEL_PROCESSOR : OceanRuinGenerator.SUSPICIOUS_SAND_PROCESSOR;
/* 254 */     return (new StructurePlacementData())
/* 255 */       .setRotation(rotation)
/* 256 */       .setMirror(BlockMirror.NONE)
/* 257 */       .addProcessor((StructureProcessor)new BlockRotStructureProcessor(integrity))
/* 258 */       .addProcessor((StructureProcessor)BlockIgnoreStructureProcessor.IGNORE_AIR_AND_STRUCTURE_BLOCKS)
/* 259 */       .addProcessor(structureProcessor);
/*     */   }
/*     */   
/*     */   public static Piece fromNbt(StructureTemplateManager structureTemplateManager, NbtCompound nbt) {
/* 263 */     BlockRotation blockRotation = nbt.get("Rot", BlockRotation.ENUM_NAME_CODEC).orElseThrow();
/* 264 */     float f = nbt.getFloat("Integrity", 0.0F);
/* 265 */     OceanRuinStructure.BiomeTemperature biomeTemperature = nbt.get("BiomeType", OceanRuinStructure.BiomeTemperature.ENUM_NAME_CODEC).orElseThrow();
/*     */ 
/*     */ 
/*     */     
/* 269 */     boolean bl = nbt.getBoolean("IsLarge", false);
/* 270 */     return new Piece(structureTemplateManager, nbt, blockRotation, f, biomeTemperature, bl);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeNbt(StructureContext context, NbtCompound nbt) {
/* 275 */     super.writeNbt(context, nbt);
/* 276 */     nbt.put("Rot", BlockRotation.ENUM_NAME_CODEC, this.placementData.getRotation());
/* 277 */     nbt.putFloat("Integrity", this.integrity);
/* 278 */     nbt.put("BiomeType", OceanRuinStructure.BiomeTemperature.ENUM_NAME_CODEC, this.biomeType);
/* 279 */     nbt.putBoolean("IsLarge", this.large);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox) {
/* 284 */     if ("chest".equals(metadata)) {
/* 285 */       world.setBlockState(pos, (BlockState)Blocks.CHEST.getDefaultState().with((Property)ChestBlock.WATERLOGGED, Boolean.valueOf(world.getFluidState(pos).isIn(FluidTags.WATER))), 2);
/*     */ 
/*     */       
/* 288 */       BlockEntity blockEntity = world.getBlockEntity(pos);
/* 289 */       if (blockEntity instanceof ChestBlockEntity) {
/* 290 */         ((ChestBlockEntity)blockEntity).setLootTable(this.large ? LootTables.UNDERWATER_RUIN_BIG_CHEST : LootTables.UNDERWATER_RUIN_SMALL_CHEST, random.nextLong());
/*     */       }
/*     */     }
/* 293 */     else if ("drowned".equals(metadata)) {
/* 294 */       DrownedEntity drownedEntity = (DrownedEntity)EntityType.DROWNED.create((World)world.toServerWorld(), SpawnReason.STRUCTURE);
/* 295 */       if (drownedEntity != null) {
/* 296 */         drownedEntity.setPersistent();
/* 297 */         drownedEntity.refreshPositionAndAngles(pos, 0.0F, 0.0F);
/* 298 */         drownedEntity.initialize(world, world.getLocalDifficulty(pos), SpawnReason.STRUCTURE, null);
/* 299 */         world.spawnEntityAndPassengers((Entity)drownedEntity);
/* 300 */         if (pos.getY() > world.getSeaLevel()) {
/* 301 */           world.setBlockState(pos, Blocks.AIR.getDefaultState(), 2);
/*     */         } else {
/* 303 */           world.setBlockState(pos, Blocks.WATER.getDefaultState(), 2);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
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
/*     */   public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/* 319 */     int i = world.getTopY(Heightmap.Type.OCEAN_FLOOR_WG, this.pos.getX(), this.pos.getZ());
/* 320 */     this.pos = new BlockPos(this.pos.getX(), i, this.pos.getZ());
/*     */     
/* 322 */     BlockPos blockPos = StructureTemplate.transformAround(new BlockPos(this.template.getSize().getX() - 1, 0, this.template.getSize().getZ() - 1), BlockMirror.NONE, this.placementData.getRotation(), BlockPos.ORIGIN).add((Vec3i)this.pos);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 328 */     this.pos = new BlockPos(this.pos.getX(), getGenerationY(this.pos, (BlockView)world, blockPos), this.pos.getZ());
/* 329 */     super.generate(world, structureAccessor, chunkGenerator, random, chunkBox, chunkPos, pivot);
/*     */   }
/*     */   
/*     */   private int getGenerationY(BlockPos start, BlockView world, BlockPos end) {
/* 333 */     int i = start.getY();
/* 334 */     int j = 512;
/* 335 */     int k = i - 1;
/* 336 */     int l = 0;
/*     */     
/* 338 */     for (BlockPos blockPos : BlockPos.iterate(start, end)) {
/* 339 */       int m = blockPos.getX();
/* 340 */       int n = blockPos.getZ();
/* 341 */       int o = start.getY() - 1;
/* 342 */       BlockPos.Mutable mutable = new BlockPos.Mutable(m, o, n);
/* 343 */       BlockState blockState = world.getBlockState((BlockPos)mutable);
/*     */       
/* 345 */       FluidState fluidState = world.getFluidState((BlockPos)mutable);
/* 346 */       for (; (blockState.isAir() || fluidState.isIn(FluidTags.WATER) || blockState.isIn(BlockTags.ICE)) && o > world.getBottomY() + 1; 
/* 347 */         fluidState = world.getFluidState((BlockPos)mutable)) {
/*     */         
/* 349 */         mutable.set(m, --o, n);
/* 350 */         blockState = world.getBlockState((BlockPos)mutable);
/*     */       } 
/*     */       
/* 353 */       j = Math.min(j, o);
/* 354 */       if (o < k - 2) {
/* 355 */         l++;
/*     */       }
/*     */     } 
/*     */     
/* 359 */     int p = Math.abs(start.getX() - end.getX());
/* 360 */     if (k - j > 2 && l > p - 2) {
/* 361 */       i = j + 1;
/*     */     }
/*     */     
/* 364 */     return i;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\OceanRuinGenerator$Piece.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */