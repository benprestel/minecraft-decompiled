/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.PistonBlock;
/*     */ import net.minecraft.block.PistonHeadBlock;
/*     */ import net.minecraft.block.enums.PistonType;
/*     */ import net.minecraft.block.piston.PistonBehavior;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Boxes;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.block.OrientationHelper;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PistonBlockEntity
/*     */   extends BlockEntity
/*     */ {
/*     */   private static final int field_31382 = 2;
/*     */   private static final double field_31383 = 0.01D;
/*     */   public static final double field_31381 = 0.51D;
/*  48 */   private static final BlockState DEFAULT_PUSHED_BLOCK_STATE = Blocks.AIR.getDefaultState(); private static final float DEFAULT_PROGRESS = 0.0F; private static final boolean DEFAULT_EXTENDING = false; private static final boolean DEFAULT_SOURCE = false; private static final ThreadLocal<Direction> ENTITY_MOVEMENT_DIRECTION = ThreadLocal.withInitial(() -> null); private BlockState pushedBlockState; private Direction facing; private boolean extending; private boolean source;
/*     */   private float progress;
/*     */   private float lastProgress;
/*     */   private long savedWorldTime;
/*     */   private int field_26705;
/*     */   
/*     */   public PistonBlockEntity(BlockPos pos, BlockState state) {
/*  55 */     super(BlockEntityType.PISTON, pos, state); this.pushedBlockState = DEFAULT_PUSHED_BLOCK_STATE; this.extending = false; this.source = false; this.progress = 0.0F; this.lastProgress = 0.0F;
/*     */   }
/*     */   
/*     */   public PistonBlockEntity(BlockPos pos, BlockState state, BlockState pushedBlock, Direction facing, boolean extending, boolean source) {
/*  59 */     this(pos, state);
/*  60 */     this.pushedBlockState = pushedBlock;
/*  61 */     this.facing = facing;
/*  62 */     this.extending = extending;
/*  63 */     this.source = source;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/*  68 */     return createComponentlessNbt(registries);
/*     */   }
/*     */   
/*     */   public boolean isExtending() {
/*  72 */     return this.extending;
/*     */   }
/*     */   
/*     */   public Direction getFacing() {
/*  76 */     return this.facing;
/*     */   }
/*     */   
/*     */   public boolean isSource() {
/*  80 */     return this.source;
/*     */   }
/*     */   
/*     */   public float getProgress(float tickProgress) {
/*  84 */     if (tickProgress > 1.0F) {
/*  85 */       tickProgress = 1.0F;
/*     */     }
/*     */     
/*  88 */     return MathHelper.lerp(tickProgress, this.lastProgress, this.progress);
/*     */   }
/*     */   
/*     */   public float getRenderOffsetX(float tickProgress) {
/*  92 */     return this.facing.getOffsetX() * getAmountExtended(getProgress(tickProgress));
/*     */   }
/*     */   
/*     */   public float getRenderOffsetY(float tickProgress) {
/*  96 */     return this.facing.getOffsetY() * getAmountExtended(getProgress(tickProgress));
/*     */   }
/*     */   
/*     */   public float getRenderOffsetZ(float tickProgress) {
/* 100 */     return this.facing.getOffsetZ() * getAmountExtended(getProgress(tickProgress));
/*     */   }
/*     */   
/*     */   private float getAmountExtended(float progress) {
/* 104 */     return this.extending ? (progress - 1.0F) : (1.0F - progress);
/*     */   }
/*     */   
/*     */   private BlockState getHeadBlockState() {
/* 108 */     if (!isExtending() && isSource() && this.pushedBlockState.getBlock() instanceof PistonBlock)
/* 109 */       return (BlockState)((BlockState)((BlockState)Blocks.PISTON_HEAD.getDefaultState()
/*     */         
/* 111 */         .with((Property)PistonHeadBlock.SHORT, Boolean.valueOf((this.progress > 0.25F))))
/* 112 */         .with((Property)PistonHeadBlock.TYPE, this.pushedBlockState.isOf(Blocks.STICKY_PISTON) ? (Comparable)PistonType.STICKY : (Comparable)PistonType.DEFAULT))
/* 113 */         .with((Property)PistonHeadBlock.FACING, this.pushedBlockState.get((Property)PistonBlock.FACING)); 
/* 114 */     return this.pushedBlockState;
/*     */   }
/*     */   
/*     */   private static void pushEntities(World world, BlockPos pos, float f, PistonBlockEntity blockEntity) {
/* 118 */     Direction direction = blockEntity.getMovementDirection();
/* 119 */     double d = (f - blockEntity.progress);
/* 120 */     VoxelShape voxelShape = blockEntity.getHeadBlockState().getCollisionShape((BlockView)world, pos);
/* 121 */     if (voxelShape.isEmpty())
/* 122 */       return;  Box box = offsetHeadBox(pos, voxelShape.getBoundingBox(), blockEntity);
/* 123 */     List<Entity> list = world.getOtherEntities(null, Boxes.stretch(box, direction, d).union(box));
/* 124 */     if (list.isEmpty())
/* 125 */       return;  List<Box> list2 = voxelShape.getBoundingBoxes();
/* 126 */     boolean bl = blockEntity.pushedBlockState.isOf(Blocks.SLIME_BLOCK);
/* 127 */     for (Entity entity : list) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 137 */       if (entity.getPistonBehavior() == PistonBehavior.IGNORE)
/* 138 */         continue;  if (bl) {
/*     */ 
/*     */ 
/*     */         
/* 142 */         if (entity instanceof net.minecraft.server.network.ServerPlayerEntity)
/* 143 */           continue;  Vec3d vec3d = entity.getVelocity();
/* 144 */         double e = vec3d.x;
/* 145 */         double g = vec3d.y;
/* 146 */         double h = vec3d.z;
/* 147 */         switch (null.field_12210[direction.getAxis().ordinal()]) {
/*     */           case 1:
/* 149 */             e = direction.getOffsetX();
/*     */             break;
/*     */           case 2:
/* 152 */             g = direction.getOffsetY();
/*     */             break;
/*     */           case 3:
/* 155 */             h = direction.getOffsetZ();
/*     */             break;
/*     */         } 
/* 158 */         entity.setVelocity(e, g, h);
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 164 */       double i = 0.0D;
/*     */       
/* 166 */       for (Box box2 : list2) {
/* 167 */         Box box3 = Boxes.stretch(offsetHeadBox(pos, box2, blockEntity), direction, d);
/* 168 */         Box box4 = entity.getBoundingBox();
/* 169 */         if (!box3.intersects(box4))
/* 170 */           continue;  i = Math.max(i, getIntersectionSize(box3, direction, box4));
/* 171 */         if (i >= d) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 177 */       if (i <= 0.0D)
/* 178 */         continue;  i = Math.min(i, d) + 0.01D;
/* 179 */       moveEntity(direction, entity, i, direction);
/* 180 */       if (!blockEntity.extending && blockEntity.source) {
/* 181 */         push(pos, entity, direction, d);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void moveEntity(Direction direction, Entity entity, double distance, Direction movementDirection) {
/* 190 */     ENTITY_MOVEMENT_DIRECTION.set(direction);
/* 191 */     Vec3d vec3d = entity.getPos();
/* 192 */     entity.move(MovementType.PISTON, new Vec3d(distance * movementDirection.getOffsetX(), distance * movementDirection.getOffsetY(), distance * movementDirection.getOffsetZ()));
/*     */ 
/*     */ 
/*     */     
/* 196 */     entity.tickBlockCollision(vec3d, entity.getPos());
/* 197 */     entity.popQueuedCollisionCheck();
/* 198 */     ENTITY_MOVEMENT_DIRECTION.set(null);
/*     */   }
/*     */   
/*     */   private static void moveEntitiesInHoneyBlock(World world, BlockPos pos, float f, PistonBlockEntity blockEntity) {
/* 202 */     if (!blockEntity.isPushingHoneyBlock())
/* 203 */       return;  Direction direction = blockEntity.getMovementDirection();
/* 204 */     if (!direction.getAxis().isHorizontal())
/* 205 */       return;  double d = blockEntity.pushedBlockState.getCollisionShape((BlockView)world, pos).getMax(Direction.Axis.Y);
/* 206 */     Box box = offsetHeadBox(pos, new Box(0.0D, d, 0.0D, 1.0D, 1.5000010000000001D, 1.0D), blockEntity);
/* 207 */     double e = (f - blockEntity.progress);
/*     */     
/* 209 */     List<Entity> list = world.getOtherEntities((Entity)null, box, entity -> canMoveEntity(box, entity, blockPos)); for (Entity entity : list) {
/* 210 */       moveEntity(direction, entity, e, direction);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean canMoveEntity(Box box, Entity entity, BlockPos pos) {
/* 217 */     return (entity.getPistonBehavior() == PistonBehavior.NORMAL && entity
/* 218 */       .isOnGround() && (entity
/* 219 */       .isSupportedBy(pos) || (entity.getX() >= box.minX && entity.getX() <= box.maxX && entity.getZ() >= box.minZ && entity.getZ() <= box.maxZ)));
/*     */   }
/*     */   
/*     */   private boolean isPushingHoneyBlock() {
/* 223 */     return this.pushedBlockState.isOf(Blocks.HONEY_BLOCK);
/*     */   }
/*     */   
/*     */   public Direction getMovementDirection() {
/* 227 */     return this.extending ? this.facing : this.facing.getOpposite();
/*     */   }
/*     */   
/*     */   private static double getIntersectionSize(Box box, Direction direction, Box box2) {
/* 231 */     switch (null.field_21467[direction.ordinal()])
/*     */     { case 1:
/* 233 */         return box.maxX - box2.minX;
/*     */       case 2:
/* 235 */         return box2.maxX - box.minX;
/*     */       
/*     */       default:
/* 238 */         return box.maxY - box2.minY;
/*     */       case 4:
/* 240 */         return box2.maxY - box.minY;
/*     */       case 5:
/* 242 */         return box.maxZ - box2.minZ;
/*     */       case 6:
/* 244 */         break; }  return box2.maxZ - box.minZ;
/*     */   }
/*     */ 
/*     */   
/*     */   private static Box offsetHeadBox(BlockPos pos, Box box, PistonBlockEntity blockEntity) {
/* 249 */     double d = blockEntity.getAmountExtended(blockEntity.progress);
/* 250 */     return box.offset(pos
/* 251 */         .getX() + d * blockEntity.facing.getOffsetX(), pos.getY() + d * blockEntity.facing.getOffsetY(), pos.getZ() + d * blockEntity.facing.getOffsetZ());
/*     */   }
/*     */ 
/*     */   
/*     */   private static void push(BlockPos pos, Entity entity, Direction direction, double amount) {
/* 256 */     Box box = entity.getBoundingBox();
/* 257 */     Box box2 = VoxelShapes.fullCube().getBoundingBox().offset(pos);
/* 258 */     if (box.intersects(box2)) {
/* 259 */       Direction direction2 = direction.getOpposite();
/* 260 */       double d = getIntersectionSize(box2, direction2, box) + 0.01D;
/* 261 */       double e = getIntersectionSize(box2, direction2, box.intersection(box2)) + 0.01D;
/* 262 */       if (Math.abs(d - e) < 0.01D) {
/* 263 */         d = Math.min(d, amount) + 0.01D;
/* 264 */         moveEntity(direction, entity, d, direction2);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public BlockState getPushedBlock() {
/* 270 */     return this.pushedBlockState;
/*     */   }
/*     */   
/*     */   public void finish() {
/* 274 */     if (this.world != null && (this.lastProgress < 1.0F || this.world.isClient)) {
/* 275 */       this.progress = 1.0F;
/* 276 */       this.lastProgress = this.progress;
/* 277 */       this.world.removeBlockEntity(this.pos);
/* 278 */       markRemoved();
/* 279 */       if (this.world.getBlockState(this.pos).isOf(Blocks.MOVING_PISTON)) {
/*     */         BlockState blockState;
/* 281 */         if (this.source) {
/* 282 */           blockState = Blocks.AIR.getDefaultState();
/*     */         } else {
/* 284 */           blockState = Block.postProcessState(this.pushedBlockState, (WorldAccess)this.world, this.pos);
/*     */         } 
/*     */         
/* 287 */         this.world.setBlockState(this.pos, blockState, 3);
/* 288 */         this.world.updateNeighbor(this.pos, blockState.getBlock(), OrientationHelper.getEmissionOrientation(this.world, getDirection(), null));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBlockReplaced(BlockPos pos, BlockState oldState) {
/* 295 */     finish();
/*     */   }
/*     */   
/*     */   public Direction getDirection() {
/* 299 */     return this.extending ? this.facing : this.facing.getOpposite();
/*     */   }
/*     */   
/*     */   public static void tick(World world, BlockPos pos, BlockState state, PistonBlockEntity blockEntity) {
/* 303 */     blockEntity.savedWorldTime = world.getTime();
/* 304 */     blockEntity.lastProgress = blockEntity.progress;
/* 305 */     if (blockEntity.lastProgress >= 1.0F) {
/* 306 */       if (world.isClient && blockEntity.field_26705 < 5) {
/* 307 */         blockEntity.field_26705++; return;
/*     */       } 
/* 309 */       world.removeBlockEntity(pos);
/* 310 */       blockEntity.markRemoved();
/* 311 */       if (world.getBlockState(pos).isOf(Blocks.MOVING_PISTON)) {
/* 312 */         BlockState blockState = Block.postProcessState(blockEntity.pushedBlockState, (WorldAccess)world, pos);
/* 313 */         if (blockState.isAir()) {
/* 314 */           world.setBlockState(pos, blockEntity.pushedBlockState, 340);
/* 315 */           Block.replace(blockEntity.pushedBlockState, blockState, (WorldAccess)world, pos, 3);
/*     */         } else {
/* 317 */           if (blockState.contains((Property)Properties.WATERLOGGED) && ((Boolean)blockState.get((Property)Properties.WATERLOGGED)).booleanValue()) {
/* 318 */             blockState = (BlockState)blockState.with((Property)Properties.WATERLOGGED, Boolean.valueOf(false));
/*     */           }
/*     */           
/* 321 */           world.setBlockState(pos, blockState, 67);
/* 322 */           world.updateNeighbor(pos, blockState.getBlock(), OrientationHelper.getEmissionOrientation(world, blockEntity.getDirection(), null));
/*     */         } 
/*     */       } 
/*     */       return;
/*     */     } 
/* 327 */     float f = blockEntity.progress + 0.5F;
/* 328 */     pushEntities(world, pos, f, blockEntity);
/* 329 */     moveEntitiesInHoneyBlock(world, pos, f, blockEntity);
/* 330 */     blockEntity.progress = f;
/* 331 */     if (blockEntity.progress >= 1.0F) {
/* 332 */       blockEntity.progress = 1.0F;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/* 339 */     super.readData(view);
/* 340 */     this.pushedBlockState = view.read("blockState", BlockState.CODEC).orElse(DEFAULT_PUSHED_BLOCK_STATE);
/* 341 */     this.facing = view.read("facing", Direction.INDEX_CODEC).orElse(Direction.DOWN);
/* 342 */     this.progress = view.getFloat("progress", 0.0F);
/* 343 */     this.lastProgress = this.progress;
/* 344 */     this.extending = view.getBoolean("extending", false);
/* 345 */     this.source = view.getBoolean("source", false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/* 350 */     super.writeData(view);
/* 351 */     view.put("blockState", BlockState.CODEC, this.pushedBlockState);
/* 352 */     view.put("facing", Direction.INDEX_CODEC, this.facing);
/* 353 */     view.putFloat("progress", this.lastProgress);
/* 354 */     view.putBoolean("extending", this.extending);
/* 355 */     view.putBoolean("source", this.source);
/*     */   }
/*     */   public VoxelShape getCollisionShape(BlockView world, BlockPos pos) {
/*     */     VoxelShape voxelShape;
/*     */     BlockState blockState;
/* 360 */     if (!this.extending && this.source && this.pushedBlockState.getBlock() instanceof PistonBlock) {
/* 361 */       voxelShape = ((BlockState)this.pushedBlockState.with((Property)PistonBlock.EXTENDED, Boolean.valueOf(true))).getCollisionShape(world, pos);
/*     */     } else {
/* 363 */       voxelShape = VoxelShapes.empty();
/*     */     } 
/*     */     
/* 366 */     Direction direction = ENTITY_MOVEMENT_DIRECTION.get();
/* 367 */     if (this.progress < 1.0D && direction == getMovementDirection()) {
/* 368 */       return voxelShape;
/*     */     }
/*     */     
/* 371 */     if (isSource()) {
/* 372 */       blockState = (BlockState)((BlockState)Blocks.PISTON_HEAD.getDefaultState().with((Property)PistonHeadBlock.FACING, (Comparable)this.facing)).with((Property)PistonHeadBlock.SHORT, Boolean.valueOf((this.extending != ((1.0F - this.progress < 0.25F)))));
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 377 */       blockState = this.pushedBlockState;
/*     */     } 
/*     */     
/* 380 */     float f = getAmountExtended(this.progress);
/* 381 */     double d = (this.facing.getOffsetX() * f);
/* 382 */     double e = (this.facing.getOffsetY() * f);
/* 383 */     double g = (this.facing.getOffsetZ() * f);
/* 384 */     return VoxelShapes.union(voxelShape, blockState.getCollisionShape(world, pos).offset(d, e, g));
/*     */   }
/*     */ 
/*     */   
/*     */   public long getSavedWorldTime() {
/* 389 */     return this.savedWorldTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setWorld(World world) {
/* 394 */     super.setWorld(world);
/* 395 */     if (world.createCommandRegistryWrapper(RegistryKeys.BLOCK).getOptional(this.pushedBlockState.getBlock().getRegistryEntry().registryKey()).isEmpty())
/* 396 */       this.pushedBlockState = Blocks.AIR.getDefaultState(); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\PistonBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */