/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.DispenserBlock;
/*     */ import net.minecraft.block.HorizontalFacingBlock;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.ChestBlockEntity;
/*     */ import net.minecraft.block.entity.DispenserBlockEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public abstract class StructurePiece
/*     */ {
/*     */   protected static final BlockState AIR = Blocks.CAVE_AIR.getDefaultState();
/*     */   protected BlockBox boundingBox;
/*     */   @Nullable
/*     */   private Direction facing;
/*     */   private BlockMirror mirror;
/*     */   private BlockRotation rotation;
/*     */   protected int chainLength;
/*     */   private final StructurePieceType type;
/*     */   private static final Set<Block> BLOCKS_NEEDING_POST_PROCESSING = (Set<Block>)ImmutableSet.builder().add(Blocks.NETHER_BRICK_FENCE).add(Blocks.TORCH).add(Blocks.WALL_TORCH).add(Blocks.OAK_FENCE).add(Blocks.SPRUCE_FENCE).add(Blocks.DARK_OAK_FENCE).add(Blocks.PALE_OAK_FENCE).add(Blocks.ACACIA_FENCE).add(Blocks.BIRCH_FENCE).add(Blocks.JUNGLE_FENCE).add(Blocks.LADDER).add(Blocks.IRON_BARS).build();
/*     */   
/*     */   protected StructurePiece(StructurePieceType type, int length, BlockBox boundingBox) {
/*  61 */     this.type = type;
/*  62 */     this.chainLength = length;
/*  63 */     this.boundingBox = boundingBox;
/*     */   }
/*     */   
/*     */   public StructurePiece(StructurePieceType type, NbtCompound nbt) {
/*  67 */     this(type, nbt.getInt("GD", 0), nbt.get("BB", BlockBox.CODEC).orElseThrow());
/*  68 */     int i = nbt.getInt("O", 0);
/*  69 */     setOrientation((i == -1) ? null : Direction.fromHorizontalQuarterTurns(i));
/*     */   }
/*     */   
/*     */   protected static BlockBox createBox(int x, int y, int z, Direction orientation, int width, int height, int depth) {
/*  73 */     if (orientation.getAxis() == Direction.Axis.Z)
/*  74 */       return new BlockBox(x, y, z, x + width - 1, y + height - 1, z + depth - 1); 
/*  75 */     return new BlockBox(x, y, z, x + depth - 1, y + height - 1, z + width - 1);
/*     */   }
/*     */   
/*     */   protected static Direction getRandomHorizontalDirection(Random random) {
/*  79 */     return Direction.Type.HORIZONTAL.random(random);
/*     */   }
/*     */   
/*     */   public final NbtCompound toNbt(StructureContext context) {
/*  83 */     NbtCompound nbtCompound = new NbtCompound();
/*  84 */     nbtCompound.putString("id", Registries.STRUCTURE_PIECE.getId(getType()).toString());
/*  85 */     nbtCompound.put("BB", BlockBox.CODEC, this.boundingBox);
/*  86 */     Direction direction = getFacing();
/*  87 */     nbtCompound.putInt("O", (direction == null) ? -1 : direction.getHorizontalQuarterTurns());
/*  88 */     nbtCompound.putInt("GD", this.chainLength);
/*  89 */     writeNbt(context, nbtCompound);
/*  90 */     return nbtCompound;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void fillOpenings(StructurePiece start, StructurePiecesHolder holder, Random random) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockBox getBoundingBox() {
/* 109 */     return this.boundingBox;
/*     */   }
/*     */   
/*     */   public int getChainLength() {
/* 113 */     return this.chainLength;
/*     */   }
/*     */   
/*     */   public void setChainLength(int chainLength) {
/* 117 */     this.chainLength = chainLength;
/*     */   }
/*     */   
/*     */   public boolean intersectsChunk(ChunkPos pos, int offset) {
/* 121 */     int i = pos.getStartX();
/* 122 */     int j = pos.getStartZ();
/* 123 */     return this.boundingBox.intersectsXZ(i - offset, j - offset, i + 15 + offset, j + 15 + offset);
/*     */   }
/*     */   
/*     */   public BlockPos getCenter() {
/* 127 */     return new BlockPos((Vec3i)this.boundingBox.getCenter());
/*     */   }
/*     */   
/*     */   protected BlockPos.Mutable offsetPos(int x, int y, int z) {
/* 131 */     return new BlockPos.Mutable(applyXTransform(x, z), applyYTransform(y), applyZTransform(x, z));
/*     */   }
/*     */   
/*     */   protected int applyXTransform(int x, int z) {
/* 135 */     Direction direction = getFacing();
/* 136 */     if (direction == null) {
/* 137 */       return x;
/*     */     }
/* 139 */     switch (null.field_15318[direction.ordinal()]) {
/*     */       case 1:
/*     */       case 2:
/* 142 */         return this.boundingBox.getMinX() + x;
/*     */       case 3:
/* 144 */         return this.boundingBox.getMaxX() - z;
/*     */       case 4:
/* 146 */         return this.boundingBox.getMinX() + z;
/*     */     } 
/* 148 */     return x;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int applyYTransform(int y) {
/* 154 */     return (getFacing() == null) ? y : (y + this.boundingBox.getMinY());
/*     */   }
/*     */   
/*     */   protected int applyZTransform(int x, int z) {
/* 158 */     Direction direction = getFacing();
/* 159 */     if (direction == null) {
/* 160 */       return z;
/*     */     }
/* 162 */     switch (null.field_15318[direction.ordinal()]) {
/*     */       case 1:
/* 164 */         return this.boundingBox.getMaxZ() - z;
/*     */       case 2:
/* 166 */         return this.boundingBox.getMinZ() + z;
/*     */       case 3:
/*     */       case 4:
/* 169 */         return this.boundingBox.getMinZ() + x;
/*     */     } 
/* 171 */     return z;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void addBlock(StructureWorldAccess world, BlockState block, int x, int y, int z, BlockBox box) {
/* 177 */     BlockPos.Mutable mutable = offsetPos(x, y, z);
/* 178 */     if (!box.contains((Vec3i)mutable))
/* 179 */       return;  if (!canAddBlock((WorldView)world, x, y, z, box))
/* 180 */       return;  if (this.mirror != BlockMirror.NONE) {
/* 181 */       block = block.mirror(this.mirror);
/*     */     }
/*     */     
/* 184 */     if (this.rotation != BlockRotation.NONE) {
/* 185 */       block = block.rotate(this.rotation);
/*     */     }
/*     */     
/* 188 */     world.setBlockState((BlockPos)mutable, block, 2);
/* 189 */     FluidState fluidState = world.getFluidState((BlockPos)mutable);
/* 190 */     if (!fluidState.isEmpty()) {
/* 191 */       world.scheduleFluidTick((BlockPos)mutable, fluidState.getFluid(), 0);
/*     */     }
/*     */     
/* 194 */     if (BLOCKS_NEEDING_POST_PROCESSING.contains(block.getBlock())) {
/* 195 */       world.getChunk((BlockPos)mutable).markBlockForPostProcessing((BlockPos)mutable);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canAddBlock(WorldView world, int x, int y, int z, BlockBox box) {
/* 202 */     return true;
/*     */   }
/*     */   
/*     */   protected BlockState getBlockAt(BlockView world, int x, int y, int z, BlockBox box) {
/* 206 */     BlockPos.Mutable mutable = offsetPos(x, y, z);
/* 207 */     return !box.contains((Vec3i)mutable) ? Blocks.AIR.getDefaultState() : world.getBlockState((BlockPos)mutable);
/*     */   }
/*     */   
/*     */   protected boolean isUnderSeaLevel(WorldView world, int x, int z, int y, BlockBox box) {
/* 211 */     BlockPos.Mutable mutable = offsetPos(x, z + 1, y);
/* 212 */     return !box.contains((Vec3i)mutable) ? false : ((mutable.getY() < world.getTopY(Heightmap.Type.OCEAN_FLOOR_WG, mutable.getX(), mutable.getZ())));
/*     */   }
/*     */   
/*     */   protected void fill(StructureWorldAccess world, BlockBox bounds, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
/* 216 */     for (int i = minY; i <= maxY; i++) {
/* 217 */       for (int j = minX; j <= maxX; j++) {
/* 218 */         for (int k = minZ; k <= maxZ; k++) {
/* 219 */           addBlock(world, Blocks.AIR.getDefaultState(), j, i, k, bounds);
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
/*     */ 
/*     */ 
/*     */   
/*     */   protected void fillWithOutline(StructureWorldAccess world, BlockBox box, int minX, int minY, int minZ, int maxX, int maxY, int maxZ, BlockState outline, BlockState inside, boolean cantReplaceAir) {
/* 238 */     for (int i = minY; i <= maxY; i++) {
/* 239 */       for (int j = minX; j <= maxX; j++) {
/* 240 */         for (int k = minZ; k <= maxZ; k++) {
/* 241 */           if (!cantReplaceAir || !getBlockAt((BlockView)world, j, i, k, box).isAir())
/* 242 */             if (i == minY || i == maxY || j == minX || j == maxX || k == minZ || k == maxZ) {
/*     */ 
/*     */               
/* 245 */               addBlock(world, outline, j, i, k, box);
/*     */             } else {
/*     */               addBlock(world, inside, j, i, k, box);
/*     */             }  
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   protected void fillWithOutline(StructureWorldAccess world, BlockBox box, BlockBox fillBox, BlockState outline, BlockState inside, boolean cantReplaceAir) {
/* 254 */     fillWithOutline(world, box, fillBox.getMinX(), fillBox.getMinY(), fillBox.getMinZ(), fillBox.getMaxX(), fillBox.getMaxY(), fillBox.getMaxZ(), outline, inside, cantReplaceAir);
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
/*     */   protected void fillWithOutline(StructureWorldAccess world, BlockBox box, int minX, int minY, int minZ, int maxX, int maxY, int maxZ, boolean cantReplaceAir, Random random, BlockRandomizer randomizer) {
/* 282 */     for (int i = minY; i <= maxY; i++) {
/* 283 */       for (int j = minX; j <= maxX; j++) {
/* 284 */         for (int k = minZ; k <= maxZ; k++) {
/* 285 */           if (!cantReplaceAir || !getBlockAt((BlockView)world, j, i, k, box).isAir()) {
/* 286 */             randomizer.setBlock(random, j, i, k, (i == minY || i == maxY || j == minX || j == maxX || k == minZ || k == maxZ));
/* 287 */             addBlock(world, randomizer.getBlock(), j, i, k, box);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void fillWithOutline(StructureWorldAccess world, BlockBox box, BlockBox fillBox, boolean cantReplaceAir, Random random, BlockRandomizer randomizer) {
/* 297 */     fillWithOutline(world, box, fillBox.getMinX(), fillBox.getMinY(), fillBox.getMinZ(), fillBox.getMaxX(), fillBox.getMaxY(), fillBox.getMaxZ(), cantReplaceAir, random, randomizer);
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
/*     */   protected void fillWithOutlineUnderSeaLevel(StructureWorldAccess world, BlockBox box, Random random, float blockChance, int minX, int minY, int minZ, int maxX, int maxY, int maxZ, BlockState outline, BlockState inside, boolean cantReplaceAir, boolean stayBelowSeaLevel) {
/* 328 */     for (int i = minY; i <= maxY; i++) {
/* 329 */       for (int j = minX; j <= maxX; j++) {
/* 330 */         for (int k = minZ; k <= maxZ; k++) {
/* 331 */           if (random.nextFloat() <= blockChance && (
/* 332 */             !cantReplaceAir || !getBlockAt((BlockView)world, j, i, k, box).isAir()) && (
/* 333 */             !stayBelowSeaLevel || isUnderSeaLevel((WorldView)world, j, i, k, box)))
/* 334 */             if (i == minY || i == maxY || j == minX || j == maxX || k == minZ || k == maxZ) {
/*     */ 
/*     */               
/* 337 */               addBlock(world, outline, j, i, k, box);
/*     */             } else {
/*     */               addBlock(world, inside, j, i, k, box);
/*     */             }  
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   protected void addBlockWithRandomThreshold(StructureWorldAccess world, BlockBox bounds, Random random, float threshold, int x, int y, int z, BlockState state) {
/* 346 */     if (random.nextFloat() < threshold) {
/* 347 */       addBlock(world, state, x, y, z, bounds);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void fillHalfEllipsoid(StructureWorldAccess world, BlockBox bounds, int minX, int minY, int minZ, int maxX, int maxY, int maxZ, BlockState block, boolean cantReplaceAir) {
/* 354 */     float f = (maxX - minX + 1);
/* 355 */     float g = (maxY - minY + 1);
/* 356 */     float h = (maxZ - minZ + 1);
/* 357 */     float i = minX + f / 2.0F;
/* 358 */     float j = minZ + h / 2.0F;
/*     */     
/* 360 */     for (int k = minY; k <= maxY; k++) {
/* 361 */       float l = (k - minY) / g;
/*     */       
/* 363 */       for (int m = minX; m <= maxX; m++) {
/* 364 */         float n = (m - i) / f * 0.5F;
/*     */         
/* 366 */         for (int o = minZ; o <= maxZ; o++) {
/* 367 */           float p = (o - j) / h * 0.5F;
/* 368 */           if (!cantReplaceAir || !getBlockAt((BlockView)world, m, k, o, bounds).isAir()) {
/* 369 */             float q = n * n + l * l + p * p;
/* 370 */             if (q <= 1.05F) {
/* 371 */               addBlock(world, block, m, k, o, bounds);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void fillDownwards(StructureWorldAccess world, BlockState state, int x, int y, int z, BlockBox box) {
/* 380 */     BlockPos.Mutable mutable = offsetPos(x, y, z);
/* 381 */     if (!box.contains((Vec3i)mutable))
/* 382 */       return;  while (canReplace(world.getBlockState((BlockPos)mutable)) && mutable.getY() > world.getBottomY() + 1) {
/* 383 */       world.setBlockState((BlockPos)mutable, state, 2);
/* 384 */       mutable.move(Direction.DOWN);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canReplace(BlockState state) {
/* 390 */     return (state.isAir() || state.isLiquid() || state.isOf(Blocks.GLOW_LICHEN) || state.isOf(Blocks.SEAGRASS) || state.isOf(Blocks.TALL_SEAGRASS));
/*     */   }
/*     */   
/*     */   protected boolean addChest(StructureWorldAccess world, BlockBox boundingBox, Random random, int x, int y, int z, RegistryKey<LootTable> lootTable) {
/* 394 */     return addChest((ServerWorldAccess)world, boundingBox, random, (BlockPos)offsetPos(x, y, z), lootTable, null);
/*     */   }
/*     */   
/*     */   public static BlockState orientateChest(BlockView world, BlockPos pos, BlockState state) {
/* 398 */     Direction direction = null;
/*     */     
/* 400 */     for (Direction direction2 : Direction.Type.HORIZONTAL) {
/* 401 */       BlockPos blockPos = pos.offset(direction2);
/* 402 */       BlockState blockState = world.getBlockState(blockPos);
/* 403 */       if (blockState.isOf(Blocks.CHEST)) {
/* 404 */         return state;
/*     */       }
/*     */       
/* 407 */       if (blockState.isOpaqueFullCube()) {
/* 408 */         if (direction == null) {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 413 */           direction = direction2; continue;
/*     */         }  direction = null; break;
/*     */       } 
/*     */     } 
/* 417 */     if (direction != null) {
/* 418 */       return (BlockState)state.with((Property)HorizontalFacingBlock.FACING, (Comparable)direction.getOpposite());
/*     */     }
/* 420 */     Direction direction3 = (Direction)state.get((Property)HorizontalFacingBlock.FACING);
/* 421 */     BlockPos blockPos2 = pos.offset(direction3);
/* 422 */     if (world.getBlockState(blockPos2).isOpaqueFullCube()) {
/* 423 */       direction3 = direction3.getOpposite();
/* 424 */       blockPos2 = pos.offset(direction3);
/*     */     } 
/*     */     
/* 427 */     if (world.getBlockState(blockPos2).isOpaqueFullCube()) {
/* 428 */       direction3 = direction3.rotateYClockwise();
/* 429 */       blockPos2 = pos.offset(direction3);
/*     */     } 
/*     */     
/* 432 */     if (world.getBlockState(blockPos2).isOpaqueFullCube()) {
/* 433 */       direction3 = direction3.getOpposite();
/* 434 */       blockPos2 = pos.offset(direction3);
/*     */     } 
/*     */     
/* 437 */     return (BlockState)state.with((Property)HorizontalFacingBlock.FACING, (Comparable)direction3);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean addChest(ServerWorldAccess world, BlockBox boundingBox, Random random, BlockPos pos, RegistryKey<LootTable> lootTable, @Nullable BlockState block) {
/* 444 */     if (!boundingBox.contains((Vec3i)pos) || world.getBlockState(pos).isOf(Blocks.CHEST))
/*     */     {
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
/* 457 */       return false; } 
/*     */     if (block == null)
/*     */       block = orientateChest((BlockView)world, pos, Blocks.CHEST.getDefaultState()); 
/*     */     world.setBlockState(pos, block, 2);
/*     */     BlockEntity blockEntity = world.getBlockEntity(pos);
/*     */     if (blockEntity instanceof ChestBlockEntity)
/*     */       ((ChestBlockEntity)blockEntity).setLootTable(lootTable, random.nextLong()); 
/* 464 */     return true; } protected boolean addDispenser(StructureWorldAccess world, BlockBox boundingBox, Random random, int x, int y, int z, Direction facing, RegistryKey<LootTable> lootTable) { BlockPos.Mutable mutable = offsetPos(x, y, z);
/* 465 */     if (boundingBox.contains((Vec3i)mutable) && !world.getBlockState((BlockPos)mutable).isOf(Blocks.DISPENSER)) {
/* 466 */       addBlock(world, (BlockState)Blocks.DISPENSER.getDefaultState().with((Property)DispenserBlock.FACING, (Comparable)facing), x, y, z, boundingBox);
/* 467 */       BlockEntity blockEntity = world.getBlockEntity((BlockPos)mutable);
/* 468 */       if (blockEntity instanceof DispenserBlockEntity) {
/* 469 */         ((DispenserBlockEntity)blockEntity).setLootTable(lootTable, random.nextLong());
/*     */       }
/*     */       
/* 472 */       return true;
/*     */     } 
/* 474 */     return false; }
/*     */ 
/*     */ 
/*     */   
/*     */   public void translate(int x, int y, int z) {
/* 479 */     this.boundingBox.move(x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public static BlockBox boundingBox(Stream<StructurePiece> pieces) {
/* 484 */     Objects.requireNonNull(pieces.map(StructurePiece::getBoundingBox)); return (BlockBox)BlockBox.encompass(pieces.map(StructurePiece::getBoundingBox)::iterator).orElseThrow(() -> new IllegalStateException("Unable to calculate boundingbox without pieces"));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static StructurePiece firstIntersecting(List<StructurePiece> pieces, BlockBox box) {
/* 489 */     for (StructurePiece structurePiece : pieces) {
/* 490 */       if (structurePiece.getBoundingBox().intersects(box)) {
/* 491 */         return structurePiece;
/*     */       }
/*     */     } 
/*     */     
/* 495 */     return null;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Direction getFacing() {
/* 500 */     return this.facing;
/*     */   }
/*     */   
/*     */   public void setOrientation(@Nullable Direction orientation) {
/* 504 */     this.facing = orientation;
/* 505 */     if (orientation == null) {
/* 506 */       this.rotation = BlockRotation.NONE;
/* 507 */       this.mirror = BlockMirror.NONE;
/*     */     } else {
/* 509 */       switch (null.field_15318[orientation.ordinal()]) {
/*     */         case 2:
/* 511 */           this.mirror = BlockMirror.LEFT_RIGHT;
/* 512 */           this.rotation = BlockRotation.NONE;
/*     */           return;
/*     */         case 3:
/* 515 */           this.mirror = BlockMirror.LEFT_RIGHT;
/* 516 */           this.rotation = BlockRotation.CLOCKWISE_90;
/*     */           return;
/*     */         case 4:
/* 519 */           this.mirror = BlockMirror.NONE;
/* 520 */           this.rotation = BlockRotation.CLOCKWISE_90;
/*     */           return;
/*     */       } 
/* 523 */       this.mirror = BlockMirror.NONE;
/* 524 */       this.rotation = BlockRotation.NONE;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockRotation getRotation() {
/* 530 */     return this.rotation;
/*     */   }
/*     */   
/*     */   public BlockMirror getMirror() {
/* 534 */     return this.mirror;
/*     */   }
/*     */   
/*     */   public StructurePieceType getType() {
/* 538 */     return this.type;
/*     */   }
/*     */   protected abstract void writeNbt(StructureContext paramStructureContext, NbtCompound paramNbtCompound);
/*     */   public abstract void generate(StructureWorldAccess paramStructureWorldAccess, StructureAccessor paramStructureAccessor, ChunkGenerator paramChunkGenerator, Random paramRandom, BlockBox paramBlockBox, ChunkPos paramChunkPos, BlockPos paramBlockPos);
/*     */   public static abstract class BlockRandomizer { protected BlockState block = Blocks.AIR.getDefaultState();
/*     */     
/*     */     public abstract void setBlock(Random param1Random, int param1Int1, int param1Int2, int param1Int3, boolean param1Boolean);
/*     */     
/*     */     public BlockState getBlock() {
/* 547 */       return this.block;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StructurePiece.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */