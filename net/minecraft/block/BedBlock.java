/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.enums.BedPart;
/*     */ import net.minecraft.entity.Dismounting;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.passive.VillagerEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.AxisRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.DirectionTransformation;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.CollisionView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BedBlock extends HorizontalFacingBlock implements BlockEntityProvider {
/*     */   public static final MapCodec<BedBlock> CODEC;
/*  50 */   public static final EnumProperty<BedPart> PART = Properties.BED_PART; public static final BooleanProperty OCCUPIED = Properties.OCCUPIED; private static final Map<Direction, VoxelShape> SHAPES_BY_DIRECTION; private final DyeColor color; static { SHAPES_BY_DIRECTION = (Map<Direction, VoxelShape>)Util.make(() -> { VoxelShape voxelShape = Block.createCuboidShape(0.0D, 0.0D, 0.0D, 3.0D, 3.0D, 3.0D); VoxelShape voxelShape2 = VoxelShapes.transform(voxelShape, DirectionTransformation.fromRotations(AxisRotation.R0, AxisRotation.R90)); return VoxelShapes.createHorizontalFacingShapeMap(VoxelShapes.union(Block.createColumnShape(16.0D, 3.0D, 9.0D), new VoxelShape[] { voxelShape, voxelShape2 })); }); } static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DyeColor.CODEC.fieldOf("color").forGetter(BedBlock::getColor), (App)createSettingsCodec()).apply((Applicative)instance, BedBlock::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapCodec<BedBlock> getCodec() {
/*  63 */     return CODEC;
/*     */   }
/*     */   
/*     */   public BedBlock(DyeColor color, AbstractBlock.Settings settings) {
/*  67 */     super(settings);
/*  68 */     this.color = color;
/*  69 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)PART, (Comparable)BedPart.FOOT)).with((Property)OCCUPIED, Boolean.valueOf(false)));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static Direction getDirection(BlockView world, BlockPos pos) {
/*  74 */     BlockState blockState = world.getBlockState(pos);
/*  75 */     return (blockState.getBlock() instanceof BedBlock) ? (Direction)blockState.get((Property)FACING) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  80 */     if (world.isClient) {
/*  81 */       return (ActionResult)ActionResult.SUCCESS_SERVER;
/*     */     }
/*  83 */     if (state.get((Property)PART) != BedPart.HEAD) {
/*  84 */       pos = pos.offset((Direction)state.get((Property)FACING));
/*  85 */       state = world.getBlockState(pos);
/*  86 */       if (!state.isOf(this)) {
/*  87 */         return (ActionResult)ActionResult.CONSUME;
/*     */       }
/*     */     } 
/*     */     
/*  91 */     if (!isBedWorking(world)) {
/*  92 */       world.removeBlock(pos, false);
/*  93 */       BlockPos blockPos = pos.offset(((Direction)state.get((Property)FACING)).getOpposite());
/*  94 */       if (world.getBlockState(blockPos).isOf(this)) {
/*  95 */         world.removeBlock(blockPos, false);
/*     */       }
/*     */       
/*  98 */       Vec3d vec3d = pos.toCenterPos();
/*  99 */       world.createExplosion(null, world.getDamageSources().badRespawnPoint(vec3d), null, vec3d, 5.0F, true, World.ExplosionSourceType.BLOCK);
/* 100 */       return (ActionResult)ActionResult.SUCCESS_SERVER;
/* 101 */     }  if (((Boolean)state.get((Property)OCCUPIED)).booleanValue()) {
/* 102 */       if (!wakeVillager(world, pos)) {
/* 103 */         player.sendMessage((Text)Text.translatable("block.minecraft.bed.occupied"), true);
/*     */       }
/*     */       
/* 106 */       return (ActionResult)ActionResult.SUCCESS_SERVER;
/*     */     } 
/* 108 */     player.trySleep(pos).ifLeft(reason -> {
/*     */           if (reason.getMessage() != null) {
/*     */             playerEntity.sendMessage(reason.getMessage(), true);
/*     */           }
/*     */         });
/* 113 */     return (ActionResult)ActionResult.SUCCESS_SERVER;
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
/*     */   public static boolean isBedWorking(World world) {
/* 125 */     return world.getDimension().bedWorks();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean wakeVillager(World world, BlockPos pos) {
/* 134 */     List<VillagerEntity> list = world.getEntitiesByClass(VillagerEntity.class, new Box(pos), LivingEntity::isSleeping);
/* 135 */     if (list.isEmpty()) {
/* 136 */       return false;
/*     */     }
/* 138 */     ((VillagerEntity)list.get(0)).wakeUp();
/* 139 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) {
/* 145 */     super.onLandedUpon(world, state, pos, entity, fallDistance * 0.5D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onEntityLand(BlockView world, Entity entity) {
/* 150 */     if (entity.bypassesLandingEffects()) {
/* 151 */       super.onEntityLand(world, entity);
/*     */     } else {
/* 153 */       bounceEntity(entity);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void bounceEntity(Entity entity) {
/* 158 */     Vec3d vec3d = entity.getVelocity();
/* 159 */     if (vec3d.y < 0.0D) {
/* 160 */       double d = (entity instanceof LivingEntity) ? 1.0D : 0.8D;
/* 161 */       entity.setVelocity(vec3d.x, -vec3d.y * 0.6600000262260437D * d, vec3d.z);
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
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 176 */     if (direction == getDirectionTowardsOtherPart((BedPart)state.get((Property)PART), (Direction)state.get((Property)FACING))) {
/* 177 */       if (neighborState.isOf(this) && neighborState.get((Property)PART) != state.get((Property)PART))
/* 178 */         return (BlockState)state.with((Property)OCCUPIED, neighborState.get((Property)OCCUPIED)); 
/* 179 */       return Blocks.AIR.getDefaultState();
/*     */     } 
/* 181 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Direction getDirectionTowardsOtherPart(BedPart part, Direction direction) {
/* 186 */     return (part == BedPart.FOOT) ? direction : direction.getOpposite();
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
/* 191 */     if (!world.isClient && player.shouldSkipBlockDrops()) {
/* 192 */       BedPart bedPart = (BedPart)state.get((Property)PART);
/* 193 */       if (bedPart == BedPart.FOOT) {
/* 194 */         BlockPos blockPos = pos.offset(getDirectionTowardsOtherPart(bedPart, (Direction)state.get((Property)FACING)));
/* 195 */         BlockState blockState = world.getBlockState(blockPos);
/* 196 */         if (blockState.isOf(this) && blockState.get((Property)PART) == BedPart.HEAD) {
/* 197 */           world.setBlockState(blockPos, Blocks.AIR.getDefaultState(), 35);
/* 198 */           world.syncWorldEvent((Entity)player, 2001, blockPos, Block.getRawIdFromState(blockState));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 203 */     return super.onBreak(world, pos, state, player);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 209 */     Direction direction = ctx.getHorizontalPlayerFacing();
/* 210 */     BlockPos blockPos = ctx.getBlockPos();
/* 211 */     BlockPos blockPos2 = blockPos.offset(direction);
/* 212 */     World world = ctx.getWorld();
/* 213 */     return (world.getBlockState(blockPos2).canReplace(ctx) && world.getWorldBorder().contains(blockPos2)) ? (BlockState)getDefaultState().with((Property)FACING, (Comparable)direction) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 218 */     return SHAPES_BY_DIRECTION.get(getOppositePartDirection(state).getOpposite());
/*     */   }
/*     */   
/*     */   public static Direction getOppositePartDirection(BlockState state) {
/* 222 */     Direction direction = (Direction)state.get((Property)FACING);
/* 223 */     return (state.get((Property)PART) == BedPart.HEAD) ? direction.getOpposite() : direction;
/*     */   }
/*     */   
/*     */   public static DoubleBlockProperties.Type getBedPart(BlockState state) {
/* 227 */     BedPart bedPart = (BedPart)state.get((Property)PART);
/* 228 */     return (bedPart == BedPart.HEAD) ? DoubleBlockProperties.Type.FIRST : DoubleBlockProperties.Type.SECOND;
/*     */   }
/*     */   
/*     */   private static boolean isBedBelow(BlockView world, BlockPos pos) {
/* 232 */     return world.getBlockState(pos.down()).getBlock() instanceof BedBlock;
/*     */   }
/*     */   
/*     */   public static Optional<Vec3d> findWakeUpPosition(EntityType<?> type, CollisionView world, BlockPos pos, Direction bedDirection, float spawnAngle) {
/* 236 */     Direction direction = bedDirection.rotateYClockwise();
/* 237 */     Direction direction2 = direction.pointsTo(spawnAngle) ? direction.getOpposite() : direction;
/* 238 */     if (isBedBelow((BlockView)world, pos)) {
/* 239 */       return findWakeUpPosition(type, world, pos, bedDirection, direction2);
/*     */     }
/* 241 */     int[][] is = getAroundAndOnBedOffsets(bedDirection, direction2);
/* 242 */     Optional<Vec3d> optional = findWakeUpPosition(type, world, pos, is, true);
/* 243 */     return optional.isPresent() ? optional : findWakeUpPosition(type, world, pos, is, false);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Optional<Vec3d> findWakeUpPosition(EntityType<?> type, CollisionView world, BlockPos pos, Direction bedDirection, Direction respawnDirection) {
/* 248 */     int[][] is = getAroundBedOffsets(bedDirection, respawnDirection);
/* 249 */     Optional<Vec3d> optional = findWakeUpPosition(type, world, pos, is, true);
/* 250 */     if (optional.isPresent()) {
/* 251 */       return optional;
/*     */     }
/* 253 */     BlockPos blockPos = pos.down();
/* 254 */     Optional<Vec3d> optional2 = findWakeUpPosition(type, world, blockPos, is, true);
/* 255 */     if (optional2.isPresent()) {
/* 256 */       return optional2;
/*     */     }
/* 258 */     int[][] js = getOnBedOffsets(bedDirection);
/* 259 */     Optional<Vec3d> optional3 = findWakeUpPosition(type, world, pos, js, true);
/* 260 */     if (optional3.isPresent()) {
/* 261 */       return optional3;
/*     */     }
/* 263 */     Optional<Vec3d> optional4 = findWakeUpPosition(type, world, pos, is, false);
/* 264 */     if (optional4.isPresent()) {
/* 265 */       return optional4;
/*     */     }
/* 267 */     Optional<Vec3d> optional5 = findWakeUpPosition(type, world, blockPos, is, false);
/* 268 */     return optional5.isPresent() ? optional5 : findWakeUpPosition(type, world, pos, js, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Optional<Vec3d> findWakeUpPosition(EntityType<?> type, CollisionView world, BlockPos pos, int[][] possibleOffsets, boolean ignoreInvalidPos) {
/* 276 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 278 */     for (int[] is : possibleOffsets) {
/* 279 */       mutable.set(pos.getX() + is[0], pos.getY(), pos.getZ() + is[1]);
/* 280 */       Vec3d vec3d = Dismounting.findRespawnPos(type, world, (BlockPos)mutable, ignoreInvalidPos);
/* 281 */       if (vec3d != null) {
/* 282 */         return Optional.of(vec3d);
/*     */       }
/*     */     } 
/*     */     
/* 286 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 291 */     builder.add(new Property[] { (Property)FACING, (Property)PART, (Property)OCCUPIED });
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 296 */     return (BlockEntity)new BedBlockEntity(pos, state, this.color);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPlaced(World world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack itemStack) {
/* 301 */     super.onPlaced(world, pos, state, placer, itemStack);
/* 302 */     if (!world.isClient) {
/* 303 */       BlockPos blockPos = pos.offset((Direction)state.get((Property)FACING));
/* 304 */       world.setBlockState(blockPos, (BlockState)state.with((Property)PART, (Comparable)BedPart.HEAD), 3);
/* 305 */       world.updateNeighbors(pos, Blocks.AIR);
/* 306 */       state.updateNeighbors((WorldAccess)world, pos, 3);
/*     */     } 
/*     */   }
/*     */   
/*     */   public DyeColor getColor() {
/* 311 */     return this.color;
/*     */   }
/*     */ 
/*     */   
/*     */   protected long getRenderingSeed(BlockState state, BlockPos pos) {
/* 316 */     BlockPos blockPos = pos.offset((Direction)state.get((Property)FACING), (state.get((Property)PART) == BedPart.HEAD) ? 0 : 1);
/* 317 */     return MathHelper.hashCode(blockPos.getX(), pos.getY(), blockPos.getZ());
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 322 */     return false;
/*     */   }
/*     */   
/*     */   private static int[][] getAroundAndOnBedOffsets(Direction bedDirection, Direction respawnDirection) {
/* 326 */     return (int[][])ArrayUtils.addAll((Object[])getAroundBedOffsets(bedDirection, respawnDirection), (Object[])getOnBedOffsets(bedDirection));
/*     */   }
/*     */   
/*     */   private static int[][] getAroundBedOffsets(Direction bedDirection, Direction respawnDirection) {
/* 330 */     return new int[][] { { respawnDirection
/* 331 */           .getOffsetX(), respawnDirection.getOffsetZ() }, { respawnDirection
/* 332 */           .getOffsetX() - bedDirection.getOffsetX(), respawnDirection.getOffsetZ() - bedDirection.getOffsetZ() }, { respawnDirection
/* 333 */           .getOffsetX() - bedDirection.getOffsetX() * 2, respawnDirection.getOffsetZ() - bedDirection.getOffsetZ() * 2
/* 334 */         }, { -bedDirection.getOffsetX() * 2, -bedDirection.getOffsetZ() * 2
/* 335 */         }, { -respawnDirection.getOffsetX() - bedDirection.getOffsetX() * 2, -respawnDirection.getOffsetZ() - bedDirection.getOffsetZ() * 2
/* 336 */         }, { -respawnDirection.getOffsetX() - bedDirection.getOffsetX(), -respawnDirection.getOffsetZ() - bedDirection.getOffsetZ()
/* 337 */         }, { -respawnDirection.getOffsetX(), -respawnDirection.getOffsetZ()
/* 338 */         }, { -respawnDirection.getOffsetX() + bedDirection.getOffsetX(), -respawnDirection.getOffsetZ() + bedDirection.getOffsetZ() }, { bedDirection
/* 339 */           .getOffsetX(), bedDirection.getOffsetZ() }, { respawnDirection
/* 340 */           .getOffsetX() + bedDirection.getOffsetX(), respawnDirection.getOffsetZ() + bedDirection.getOffsetZ() } };
/*     */   }
/*     */ 
/*     */   
/*     */   private static int[][] getOnBedOffsets(Direction bedDirection) {
/* 345 */     return new int[][] { { 0, 0 }, { -bedDirection.getOffsetX(), -bedDirection.getOffsetZ() } };
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BedBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */