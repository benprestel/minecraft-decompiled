/*     */ package net.minecraft.structure;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.StairsBlock;
/*     */ import net.minecraft.block.enums.StairShape;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.mob.WitchEntity;
/*     */ import net.minecraft.entity.passive.CatEntity;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class SwampHutGenerator extends ShiftableStructurePiece {
/*     */   private boolean hasWitch;
/*     */   
/*     */   public SwampHutGenerator(Random random, int x, int z) {
/*  27 */     super(StructurePieceType.SWAMP_HUT, x, 64, z, 7, 7, 9, getRandomHorizontalDirection(random));
/*     */   }
/*     */   private boolean hasCat;
/*     */   public SwampHutGenerator(NbtCompound nbt) {
/*  31 */     super(StructurePieceType.SWAMP_HUT, nbt);
/*  32 */     this.hasWitch = nbt.getBoolean("Witch", false);
/*  33 */     this.hasCat = nbt.getBoolean("Cat", false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  38 */     super.writeNbt(context, nbt);
/*  39 */     nbt.putBoolean("Witch", this.hasWitch);
/*  40 */     nbt.putBoolean("Cat", this.hasCat);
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
/*  53 */     if (!adjustToAverageHeight((WorldAccess)world, chunkBox, 0))
/*  54 */       return;  fillWithOutline(world, chunkBox, 1, 1, 1, 5, 1, 7, Blocks.SPRUCE_PLANKS.getDefaultState(), Blocks.SPRUCE_PLANKS.getDefaultState(), false);
/*  55 */     fillWithOutline(world, chunkBox, 1, 4, 2, 5, 4, 7, Blocks.SPRUCE_PLANKS.getDefaultState(), Blocks.SPRUCE_PLANKS.getDefaultState(), false);
/*  56 */     fillWithOutline(world, chunkBox, 2, 1, 0, 4, 1, 0, Blocks.SPRUCE_PLANKS.getDefaultState(), Blocks.SPRUCE_PLANKS.getDefaultState(), false);
/*  57 */     fillWithOutline(world, chunkBox, 2, 2, 2, 3, 3, 2, Blocks.SPRUCE_PLANKS.getDefaultState(), Blocks.SPRUCE_PLANKS.getDefaultState(), false);
/*  58 */     fillWithOutline(world, chunkBox, 1, 2, 3, 1, 3, 6, Blocks.SPRUCE_PLANKS.getDefaultState(), Blocks.SPRUCE_PLANKS.getDefaultState(), false);
/*  59 */     fillWithOutline(world, chunkBox, 5, 2, 3, 5, 3, 6, Blocks.SPRUCE_PLANKS.getDefaultState(), Blocks.SPRUCE_PLANKS.getDefaultState(), false);
/*  60 */     fillWithOutline(world, chunkBox, 2, 2, 7, 4, 3, 7, Blocks.SPRUCE_PLANKS.getDefaultState(), Blocks.SPRUCE_PLANKS.getDefaultState(), false);
/*  61 */     fillWithOutline(world, chunkBox, 1, 0, 2, 1, 3, 2, Blocks.OAK_LOG.getDefaultState(), Blocks.OAK_LOG.getDefaultState(), false);
/*  62 */     fillWithOutline(world, chunkBox, 5, 0, 2, 5, 3, 2, Blocks.OAK_LOG.getDefaultState(), Blocks.OAK_LOG.getDefaultState(), false);
/*  63 */     fillWithOutline(world, chunkBox, 1, 0, 7, 1, 3, 7, Blocks.OAK_LOG.getDefaultState(), Blocks.OAK_LOG.getDefaultState(), false);
/*  64 */     fillWithOutline(world, chunkBox, 5, 0, 7, 5, 3, 7, Blocks.OAK_LOG.getDefaultState(), Blocks.OAK_LOG.getDefaultState(), false);
/*  65 */     addBlock(world, Blocks.OAK_FENCE.getDefaultState(), 2, 3, 2, chunkBox);
/*  66 */     addBlock(world, Blocks.OAK_FENCE.getDefaultState(), 3, 3, 7, chunkBox);
/*  67 */     addBlock(world, Blocks.AIR.getDefaultState(), 1, 3, 4, chunkBox);
/*  68 */     addBlock(world, Blocks.AIR.getDefaultState(), 5, 3, 4, chunkBox);
/*  69 */     addBlock(world, Blocks.AIR.getDefaultState(), 5, 3, 5, chunkBox);
/*  70 */     addBlock(world, Blocks.POTTED_RED_MUSHROOM.getDefaultState(), 1, 3, 5, chunkBox);
/*  71 */     addBlock(world, Blocks.CRAFTING_TABLE.getDefaultState(), 3, 2, 6, chunkBox);
/*  72 */     addBlock(world, Blocks.CAULDRON.getDefaultState(), 4, 2, 6, chunkBox);
/*  73 */     addBlock(world, Blocks.OAK_FENCE.getDefaultState(), 1, 2, 1, chunkBox);
/*  74 */     addBlock(world, Blocks.OAK_FENCE.getDefaultState(), 5, 2, 1, chunkBox);
/*  75 */     BlockState blockState = (BlockState)Blocks.SPRUCE_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)Direction.NORTH);
/*  76 */     BlockState blockState2 = (BlockState)Blocks.SPRUCE_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)Direction.EAST);
/*  77 */     BlockState blockState3 = (BlockState)Blocks.SPRUCE_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)Direction.WEST);
/*  78 */     BlockState blockState4 = (BlockState)Blocks.SPRUCE_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)Direction.SOUTH);
/*  79 */     fillWithOutline(world, chunkBox, 0, 4, 1, 6, 4, 1, blockState, blockState, false);
/*  80 */     fillWithOutline(world, chunkBox, 0, 4, 2, 0, 4, 7, blockState2, blockState2, false);
/*  81 */     fillWithOutline(world, chunkBox, 6, 4, 2, 6, 4, 7, blockState3, blockState3, false);
/*  82 */     fillWithOutline(world, chunkBox, 0, 4, 8, 6, 4, 8, blockState4, blockState4, false);
/*  83 */     addBlock(world, (BlockState)blockState.with((Property)StairsBlock.SHAPE, (Comparable)StairShape.OUTER_RIGHT), 0, 4, 1, chunkBox);
/*  84 */     addBlock(world, (BlockState)blockState.with((Property)StairsBlock.SHAPE, (Comparable)StairShape.OUTER_LEFT), 6, 4, 1, chunkBox);
/*  85 */     addBlock(world, (BlockState)blockState4.with((Property)StairsBlock.SHAPE, (Comparable)StairShape.OUTER_LEFT), 0, 4, 8, chunkBox);
/*  86 */     addBlock(world, (BlockState)blockState4.with((Property)StairsBlock.SHAPE, (Comparable)StairShape.OUTER_RIGHT), 6, 4, 8, chunkBox);
/*     */     
/*  88 */     for (int i = 2; i <= 7; i += 5) {
/*  89 */       for (int j = 1; j <= 5; j += 4) {
/*  90 */         fillDownwards(world, Blocks.OAK_LOG.getDefaultState(), j, -1, i, chunkBox);
/*     */       }
/*     */     } 
/*     */     
/*  94 */     if (!this.hasWitch) {
/*  95 */       BlockPos.Mutable mutable = offsetPos(2, 2, 5);
/*  96 */       if (chunkBox.contains((Vec3i)mutable)) {
/*  97 */         this.hasWitch = true;
/*  98 */         WitchEntity witchEntity = (WitchEntity)EntityType.WITCH.create((World)world.toServerWorld(), SpawnReason.STRUCTURE);
/*  99 */         if (witchEntity != null) {
/* 100 */           witchEntity.setPersistent();
/* 101 */           witchEntity.refreshPositionAndAngles(mutable.getX() + 0.5D, mutable.getY(), mutable.getZ() + 0.5D, 0.0F, 0.0F);
/* 102 */           witchEntity.initialize((ServerWorldAccess)world, world.getLocalDifficulty((BlockPos)mutable), SpawnReason.STRUCTURE, null);
/* 103 */           world.spawnEntityAndPassengers((Entity)witchEntity);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 108 */     spawnCat((ServerWorldAccess)world, chunkBox);
/*     */   }
/*     */ 
/*     */   
/*     */   private void spawnCat(ServerWorldAccess world, BlockBox box) {
/* 113 */     if (!this.hasCat) {
/* 114 */       BlockPos.Mutable mutable = offsetPos(2, 2, 5);
/* 115 */       if (box.contains((Vec3i)mutable)) {
/* 116 */         this.hasCat = true;
/* 117 */         CatEntity catEntity = (CatEntity)EntityType.CAT.create((World)world.toServerWorld(), SpawnReason.STRUCTURE);
/* 118 */         if (catEntity != null) {
/* 119 */           catEntity.setPersistent();
/* 120 */           catEntity.refreshPositionAndAngles(mutable.getX() + 0.5D, mutable.getY(), mutable.getZ() + 0.5D, 0.0F, 0.0F);
/* 121 */           catEntity.initialize(world, world.getLocalDifficulty((BlockPos)mutable), SpawnReason.STRUCTURE, null);
/* 122 */           world.spawnEntityAndPassengers((Entity)catEntity);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\SwampHutGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */