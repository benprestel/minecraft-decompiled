/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Block;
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
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
/*     */ import net.minecraft.structure.processor.BlockRotStructureProcessor;
/*     */ import net.minecraft.structure.processor.CappedStructureProcessor;
/*     */ import net.minecraft.structure.processor.RuleStructureProcessor;
/*     */ import net.minecraft.structure.processor.StructureProcessor;
/*     */ import net.minecraft.structure.processor.StructureProcessorRule;
/*     */ import net.minecraft.structure.rule.AlwaysTruePosRuleTest;
/*     */ import net.minecraft.structure.rule.AlwaysTrueRuleTest;
/*     */ import net.minecraft.structure.rule.BlockMatchRuleTest;
/*     */ import net.minecraft.structure.rule.PosRuleTest;
/*     */ import net.minecraft.structure.rule.RuleTest;
/*     */ import net.minecraft.structure.rule.blockentity.AppendLootRuleBlockEntityModifier;
/*     */ import net.minecraft.structure.rule.blockentity.RuleBlockEntityModifier;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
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
/*     */ public class OceanRuinGenerator
/*     */ {
/*     */   static final StructureProcessor SUSPICIOUS_SAND_PROCESSOR = createArchaeologyStructureProcessor(Blocks.SAND, Blocks.SUSPICIOUS_SAND, LootTables.OCEAN_RUIN_WARM_ARCHAEOLOGY);
/*     */   static final StructureProcessor SUSPICIOUS_GRAVEL_PROCESSOR = createArchaeologyStructureProcessor(Blocks.GRAVEL, Blocks.SUSPICIOUS_GRAVEL, LootTables.OCEAN_RUIN_COLD_ARCHAEOLOGY);
/*     */   private static final Identifier[] WARM_RUINS = new Identifier[] { Identifier.ofVanilla("underwater_ruin/warm_1"), Identifier.ofVanilla("underwater_ruin/warm_2"), Identifier.ofVanilla("underwater_ruin/warm_3"), Identifier.ofVanilla("underwater_ruin/warm_4"), Identifier.ofVanilla("underwater_ruin/warm_5"), Identifier.ofVanilla("underwater_ruin/warm_6"), Identifier.ofVanilla("underwater_ruin/warm_7"), Identifier.ofVanilla("underwater_ruin/warm_8") };
/*     */   private static final Identifier[] BRICK_RUINS = new Identifier[] { Identifier.ofVanilla("underwater_ruin/brick_1"), Identifier.ofVanilla("underwater_ruin/brick_2"), Identifier.ofVanilla("underwater_ruin/brick_3"), Identifier.ofVanilla("underwater_ruin/brick_4"), Identifier.ofVanilla("underwater_ruin/brick_5"), Identifier.ofVanilla("underwater_ruin/brick_6"), Identifier.ofVanilla("underwater_ruin/brick_7"), Identifier.ofVanilla("underwater_ruin/brick_8") };
/*     */   private static final Identifier[] CRACKED_RUINS = new Identifier[] { Identifier.ofVanilla("underwater_ruin/cracked_1"), Identifier.ofVanilla("underwater_ruin/cracked_2"), Identifier.ofVanilla("underwater_ruin/cracked_3"), Identifier.ofVanilla("underwater_ruin/cracked_4"), Identifier.ofVanilla("underwater_ruin/cracked_5"), Identifier.ofVanilla("underwater_ruin/cracked_6"), Identifier.ofVanilla("underwater_ruin/cracked_7"), Identifier.ofVanilla("underwater_ruin/cracked_8") };
/*     */   private static final Identifier[] MOSSY_RUINS = new Identifier[] { Identifier.ofVanilla("underwater_ruin/mossy_1"), Identifier.ofVanilla("underwater_ruin/mossy_2"), Identifier.ofVanilla("underwater_ruin/mossy_3"), Identifier.ofVanilla("underwater_ruin/mossy_4"), Identifier.ofVanilla("underwater_ruin/mossy_5"), Identifier.ofVanilla("underwater_ruin/mossy_6"), Identifier.ofVanilla("underwater_ruin/mossy_7"), Identifier.ofVanilla("underwater_ruin/mossy_8") };
/*     */   private static final Identifier[] BIG_BRICK_RUINS = new Identifier[] { Identifier.ofVanilla("underwater_ruin/big_brick_1"), Identifier.ofVanilla("underwater_ruin/big_brick_2"), Identifier.ofVanilla("underwater_ruin/big_brick_3"), Identifier.ofVanilla("underwater_ruin/big_brick_8") };
/*     */   private static final Identifier[] BIG_MOSSY_RUINS = new Identifier[] { Identifier.ofVanilla("underwater_ruin/big_mossy_1"), Identifier.ofVanilla("underwater_ruin/big_mossy_2"), Identifier.ofVanilla("underwater_ruin/big_mossy_3"), Identifier.ofVanilla("underwater_ruin/big_mossy_8") };
/*     */   private static final Identifier[] BIG_CRACKED_RUINS = new Identifier[] { Identifier.ofVanilla("underwater_ruin/big_cracked_1"), Identifier.ofVanilla("underwater_ruin/big_cracked_2"), Identifier.ofVanilla("underwater_ruin/big_cracked_3"), Identifier.ofVanilla("underwater_ruin/big_cracked_8") };
/*     */   private static final Identifier[] BIG_WARM_RUINS = new Identifier[] { Identifier.ofVanilla("underwater_ruin/big_warm_4"), Identifier.ofVanilla("underwater_ruin/big_warm_5"), Identifier.ofVanilla("underwater_ruin/big_warm_6"), Identifier.ofVanilla("underwater_ruin/big_warm_7") };
/*     */   
/*     */   private static StructureProcessor createArchaeologyStructureProcessor(Block baseBlock, Block suspiciousBlock, RegistryKey<LootTable> lootTable) {
/* 122 */     return (StructureProcessor)new CappedStructureProcessor((StructureProcessor)new RuleStructureProcessor(
/*     */           
/* 124 */           List.of(new StructureProcessorRule((RuleTest)new BlockMatchRuleTest(baseBlock), (RuleTest)AlwaysTrueRuleTest.INSTANCE, (PosRuleTest)AlwaysTruePosRuleTest.INSTANCE, suspiciousBlock
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 129 */               .getDefaultState(), (RuleBlockEntityModifier)new AppendLootRuleBlockEntityModifier(lootTable)))), 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 134 */         (IntProvider)ConstantIntProvider.create(5));
/*     */   }
/*     */ 
/*     */   
/*     */   private static Identifier getRandomWarmRuin(Random random) {
/* 139 */     return (Identifier)Util.getRandom((Object[])WARM_RUINS, random);
/*     */   }
/*     */   
/*     */   private static Identifier getRandomBigWarmRuin(Random random) {
/* 143 */     return (Identifier)Util.getRandom((Object[])BIG_WARM_RUINS, random);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void addPieces(StructureTemplateManager manager, BlockPos pos, BlockRotation rotation, StructurePiecesHolder holder, Random random, OceanRuinStructure structure) {
/* 149 */     boolean bl = (random.nextFloat() <= structure.largeProbability);
/* 150 */     float f = bl ? 0.9F : 0.8F;
/* 151 */     addPieces(manager, pos, rotation, holder, random, structure, bl, f);
/* 152 */     if (bl && random.nextFloat() <= structure.clusterProbability) {
/* 153 */       addCluster(manager, random, rotation, pos, structure, holder);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addCluster(StructureTemplateManager manager, Random random, BlockRotation rotation, BlockPos pos, OceanRuinStructure structure, StructurePiecesHolder pieces) {
/* 160 */     BlockPos blockPos = new BlockPos(pos.getX(), 90, pos.getZ());
/* 161 */     BlockPos blockPos2 = StructureTemplate.transformAround(new BlockPos(15, 0, 15), BlockMirror.NONE, rotation, BlockPos.ORIGIN).add((Vec3i)blockPos);
/* 162 */     BlockBox blockBox = BlockBox.create((Vec3i)blockPos, (Vec3i)blockPos2);
/* 163 */     BlockPos blockPos3 = new BlockPos(Math.min(blockPos.getX(), blockPos2.getX()), blockPos.getY(), Math.min(blockPos.getZ(), blockPos2.getZ()));
/* 164 */     List<BlockPos> list = getRoomPositions(random, blockPos3);
/* 165 */     int i = MathHelper.nextInt(random, 4, 8);
/*     */     
/* 167 */     for (int j = 0; j < i; j++) {
/* 168 */       if (!list.isEmpty()) {
/* 169 */         int k = random.nextInt(list.size());
/* 170 */         BlockPos blockPos4 = list.remove(k);
/* 171 */         BlockRotation blockRotation = BlockRotation.random(random);
/* 172 */         BlockPos blockPos5 = StructureTemplate.transformAround(new BlockPos(5, 0, 6), BlockMirror.NONE, blockRotation, BlockPos.ORIGIN).add((Vec3i)blockPos4);
/* 173 */         BlockBox blockBox2 = BlockBox.create((Vec3i)blockPos4, (Vec3i)blockPos5);
/* 174 */         if (!blockBox2.intersects(blockBox)) {
/* 175 */           addPieces(manager, blockPos4, blockRotation, pieces, random, structure, false, 0.8F);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private static List<BlockPos> getRoomPositions(Random random, BlockPos pos) {
/* 182 */     List<BlockPos> list = Lists.newArrayList();
/* 183 */     list.add(pos.add(-16 + MathHelper.nextInt(random, 1, 8), 0, 16 + MathHelper.nextInt(random, 1, 7)));
/* 184 */     list.add(pos.add(-16 + MathHelper.nextInt(random, 1, 8), 0, MathHelper.nextInt(random, 1, 7)));
/* 185 */     list.add(pos.add(-16 + MathHelper.nextInt(random, 1, 8), 0, -16 + MathHelper.nextInt(random, 4, 8)));
/* 186 */     list.add(pos.add(MathHelper.nextInt(random, 1, 7), 0, 16 + MathHelper.nextInt(random, 1, 7)));
/* 187 */     list.add(pos.add(MathHelper.nextInt(random, 1, 7), 0, -16 + MathHelper.nextInt(random, 4, 6)));
/* 188 */     list.add(pos.add(16 + MathHelper.nextInt(random, 1, 7), 0, 16 + MathHelper.nextInt(random, 3, 8)));
/* 189 */     list.add(pos.add(16 + MathHelper.nextInt(random, 1, 7), 0, MathHelper.nextInt(random, 1, 7)));
/* 190 */     list.add(pos.add(16 + MathHelper.nextInt(random, 1, 7), 0, -16 + MathHelper.nextInt(random, 4, 8)));
/* 191 */     return list;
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
/*     */   private static void addPieces(StructureTemplateManager manager, BlockPos pos, BlockRotation rotation, StructurePiecesHolder holder, Random random, OceanRuinStructure structure, boolean large, float integrity) {
/*     */     Identifier identifier;
/* 204 */     switch (null.field_31619[structure.biomeTemperature.ordinal()]) {
/*     */       
/*     */       default:
/* 207 */         identifier = large ? getRandomBigWarmRuin(random) : getRandomWarmRuin(random);
/* 208 */         holder.addPiece(new Piece(manager, identifier, pos, rotation, integrity, structure.biomeTemperature, large)); return;
/*     */       case 2:
/*     */         break;
/* 211 */     }  Identifier[] identifiers = large ? BIG_BRICK_RUINS : BRICK_RUINS;
/* 212 */     Identifier[] identifiers2 = large ? BIG_CRACKED_RUINS : CRACKED_RUINS;
/* 213 */     Identifier[] identifiers3 = large ? BIG_MOSSY_RUINS : MOSSY_RUINS;
/* 214 */     int i = random.nextInt(identifiers.length);
/* 215 */     holder.addPiece(new Piece(manager, identifiers[i], pos, rotation, integrity, structure.biomeTemperature, large));
/* 216 */     holder.addPiece(new Piece(manager, identifiers2[i], pos, rotation, 0.7F, structure.biomeTemperature, large));
/* 217 */     holder.addPiece(new Piece(manager, identifiers3[i], pos, rotation, 0.5F, structure.biomeTemperature, large));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Piece
/*     */     extends SimpleStructurePiece
/*     */   {
/*     */     private final OceanRuinStructure.BiomeTemperature biomeType;
/*     */ 
/*     */     
/*     */     private final float integrity;
/*     */ 
/*     */     
/*     */     private final boolean large;
/*     */ 
/*     */     
/*     */     public Piece(StructureTemplateManager structureTemplateManager, Identifier template, BlockPos pos, BlockRotation rotation, float integrity, OceanRuinStructure.BiomeTemperature biomeType, boolean large) {
/* 235 */       super(StructurePieceType.OCEAN_TEMPLE, 0, structureTemplateManager, template, template.toString(), createPlacementData(rotation, integrity, biomeType), pos);
/* 236 */       this.integrity = integrity;
/* 237 */       this.biomeType = biomeType;
/* 238 */       this.large = large;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private Piece(StructureTemplateManager holder, NbtCompound nbt, BlockRotation rotation, float integrity, OceanRuinStructure.BiomeTemperature biomeType, boolean large) {
/* 244 */       super(StructurePieceType.OCEAN_TEMPLE, nbt, holder, identifier -> createPlacementData(blockRotation, f, biomeTemperature));
/* 245 */       this.integrity = integrity;
/* 246 */       this.biomeType = biomeType;
/* 247 */       this.large = large;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private static StructurePlacementData createPlacementData(BlockRotation rotation, float integrity, OceanRuinStructure.BiomeTemperature temperature) {
/* 253 */       StructureProcessor structureProcessor = (temperature == OceanRuinStructure.BiomeTemperature.COLD) ? OceanRuinGenerator.SUSPICIOUS_GRAVEL_PROCESSOR : OceanRuinGenerator.SUSPICIOUS_SAND_PROCESSOR;
/* 254 */       return (new StructurePlacementData())
/* 255 */         .setRotation(rotation)
/* 256 */         .setMirror(BlockMirror.NONE)
/* 257 */         .addProcessor((StructureProcessor)new BlockRotStructureProcessor(integrity))
/* 258 */         .addProcessor((StructureProcessor)BlockIgnoreStructureProcessor.IGNORE_AIR_AND_STRUCTURE_BLOCKS)
/* 259 */         .addProcessor(structureProcessor);
/*     */     }
/*     */     
/*     */     public static Piece fromNbt(StructureTemplateManager structureTemplateManager, NbtCompound nbt) {
/* 263 */       BlockRotation blockRotation = nbt.get("Rot", BlockRotation.ENUM_NAME_CODEC).orElseThrow();
/* 264 */       float f = nbt.getFloat("Integrity", 0.0F);
/* 265 */       OceanRuinStructure.BiomeTemperature biomeTemperature = nbt.get("BiomeType", OceanRuinStructure.BiomeTemperature.ENUM_NAME_CODEC).orElseThrow();
/*     */ 
/*     */ 
/*     */       
/* 269 */       boolean bl = nbt.getBoolean("IsLarge", false);
/* 270 */       return new Piece(structureTemplateManager, nbt, blockRotation, f, biomeTemperature, bl);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void writeNbt(StructureContext context, NbtCompound nbt) {
/* 275 */       super.writeNbt(context, nbt);
/* 276 */       nbt.put("Rot", BlockRotation.ENUM_NAME_CODEC, this.placementData.getRotation());
/* 277 */       nbt.putFloat("Integrity", this.integrity);
/* 278 */       nbt.put("BiomeType", OceanRuinStructure.BiomeTemperature.ENUM_NAME_CODEC, this.biomeType);
/* 279 */       nbt.putBoolean("IsLarge", this.large);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox) {
/* 284 */       if ("chest".equals(metadata)) {
/* 285 */         world.setBlockState(pos, (BlockState)Blocks.CHEST.getDefaultState().with((Property)ChestBlock.WATERLOGGED, Boolean.valueOf(world.getFluidState(pos).isIn(FluidTags.WATER))), 2);
/*     */ 
/*     */         
/* 288 */         BlockEntity blockEntity = world.getBlockEntity(pos);
/* 289 */         if (blockEntity instanceof ChestBlockEntity) {
/* 290 */           ((ChestBlockEntity)blockEntity).setLootTable(this.large ? LootTables.UNDERWATER_RUIN_BIG_CHEST : LootTables.UNDERWATER_RUIN_SMALL_CHEST, random.nextLong());
/*     */         }
/*     */       }
/* 293 */       else if ("drowned".equals(metadata)) {
/* 294 */         DrownedEntity drownedEntity = (DrownedEntity)EntityType.DROWNED.create((World)world.toServerWorld(), SpawnReason.STRUCTURE);
/* 295 */         if (drownedEntity != null) {
/* 296 */           drownedEntity.setPersistent();
/* 297 */           drownedEntity.refreshPositionAndAngles(pos, 0.0F, 0.0F);
/* 298 */           drownedEntity.initialize(world, world.getLocalDifficulty(pos), SpawnReason.STRUCTURE, null);
/* 299 */           world.spawnEntityAndPassengers((Entity)drownedEntity);
/* 300 */           if (pos.getY() > world.getSeaLevel()) {
/* 301 */             world.setBlockState(pos, Blocks.AIR.getDefaultState(), 2);
/*     */           } else {
/* 303 */             world.setBlockState(pos, Blocks.WATER.getDefaultState(), 2);
/*     */           } 
/*     */         } 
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
/*     */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/* 319 */       int i = world.getTopY(Heightmap.Type.OCEAN_FLOOR_WG, this.pos.getX(), this.pos.getZ());
/* 320 */       this.pos = new BlockPos(this.pos.getX(), i, this.pos.getZ());
/*     */       
/* 322 */       BlockPos blockPos = StructureTemplate.transformAround(new BlockPos(this.template.getSize().getX() - 1, 0, this.template.getSize().getZ() - 1), BlockMirror.NONE, this.placementData.getRotation(), BlockPos.ORIGIN).add((Vec3i)this.pos);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 328 */       this.pos = new BlockPos(this.pos.getX(), getGenerationY(this.pos, (BlockView)world, blockPos), this.pos.getZ());
/* 329 */       super.generate(world, structureAccessor, chunkGenerator, random, chunkBox, chunkPos, pivot);
/*     */     }
/*     */     
/*     */     private int getGenerationY(BlockPos start, BlockView world, BlockPos end) {
/* 333 */       int i = start.getY();
/* 334 */       int j = 512;
/* 335 */       int k = i - 1;
/* 336 */       int l = 0;
/*     */       
/* 338 */       for (BlockPos blockPos : BlockPos.iterate(start, end)) {
/* 339 */         int m = blockPos.getX();
/* 340 */         int n = blockPos.getZ();
/* 341 */         int o = start.getY() - 1;
/* 342 */         BlockPos.Mutable mutable = new BlockPos.Mutable(m, o, n);
/* 343 */         BlockState blockState = world.getBlockState((BlockPos)mutable);
/*     */         
/* 345 */         FluidState fluidState = world.getFluidState((BlockPos)mutable);
/* 346 */         for (; (blockState.isAir() || fluidState.isIn(FluidTags.WATER) || blockState.isIn(BlockTags.ICE)) && o > world.getBottomY() + 1; 
/* 347 */           fluidState = world.getFluidState((BlockPos)mutable)) {
/*     */           
/* 349 */           mutable.set(m, --o, n);
/* 350 */           blockState = world.getBlockState((BlockPos)mutable);
/*     */         } 
/*     */         
/* 353 */         j = Math.min(j, o);
/* 354 */         if (o < k - 2) {
/* 355 */           l++;
/*     */         }
/*     */       } 
/*     */       
/* 359 */       int p = Math.abs(start.getX() - end.getX());
/* 360 */       if (k - j > 2 && l > p - 2) {
/* 361 */         i = j + 1;
/*     */       }
/*     */       
/* 364 */       return i;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\OceanRuinGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */