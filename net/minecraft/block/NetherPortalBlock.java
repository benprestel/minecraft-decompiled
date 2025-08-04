/*     */ package net.minecraft.block;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.packet.s2c.play.PositionFlag;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockLocating;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.TeleportTarget;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.border.WorldBorder;
/*     */ import net.minecraft.world.dimension.DimensionType;
/*     */ import net.minecraft.world.dimension.NetherPortal;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class NetherPortalBlock extends Block implements Portal {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final MapCodec<NetherPortalBlock> CODEC = createCodec(NetherPortalBlock::new);
/*     */   
/*     */   public MapCodec<NetherPortalBlock> getCodec() {
/*  51 */     return CODEC;
/*     */   }
/*     */   public static final EnumProperty<Direction.Axis> AXIS = Properties.HORIZONTAL_AXIS; private static final Map<Direction.Axis, VoxelShape> SHAPES_BY_AXIS = VoxelShapes.createHorizontalAxisShapeMap(Block.createColumnShape(4.0D, 16.0D, 0.0D, 16.0D));
/*     */   public NetherPortalBlock(AbstractBlock.Settings settings) {
/*  55 */     super(settings);
/*  56 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)AXIS, (Comparable)Direction.Axis.X));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  61 */     return SHAPES_BY_AXIS.get(state.get((Property)AXIS));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  66 */     if (world.getDimension().natural() && world.getGameRules().getBoolean(GameRules.DO_MOB_SPAWNING) && random.nextInt(2000) < world.getDifficulty().getId() && world.shouldTickBlockAt(pos)) {
/*     */ 
/*     */ 
/*     */       
/*  70 */       while (world.getBlockState(pos).isOf(this)) {
/*  71 */         pos = pos.down();
/*     */       }
/*     */       
/*  74 */       if (world.getBlockState(pos).allowsSpawning((BlockView)world, pos, EntityType.ZOMBIFIED_PIGLIN)) {
/*  75 */         Entity entity = EntityType.ZOMBIFIED_PIGLIN.spawn(world, pos.up(), SpawnReason.STRUCTURE);
/*  76 */         if (entity != null) {
/*  77 */           entity.resetPortalCooldown();
/*  78 */           Entity entity2 = entity.getVehicle();
/*  79 */           if (entity2 != null) {
/*  80 */             entity2.resetPortalCooldown();
/*     */           }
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
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/*  98 */     Direction.Axis axis = direction.getAxis();
/*  99 */     Direction.Axis axis2 = (Direction.Axis)state.get((Property)AXIS);
/* 100 */     boolean bl = (axis2 != axis && axis.isHorizontal());
/* 101 */     if (bl || neighborState.isOf(this) || NetherPortal.getOnAxis((BlockView)world, pos, axis2).wasAlreadyValid())
/*     */     {
/* 103 */       return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random); } 
/*     */     return Blocks.AIR.getDefaultState();
/*     */   }
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/* 108 */     if (entity.canUsePortals(false)) {
/* 109 */       entity.tryUsePortal(this, pos);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPortalDelay(ServerWorld world, Entity entity) {
/* 115 */     if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity;
/*     */ 
/*     */ 
/*     */       
/* 119 */       return Math.max(0, world.getGameRules().getInt((playerEntity.getAbilities()).invulnerable ? GameRules.PLAYERS_NETHER_PORTAL_CREATIVE_DELAY : GameRules.PLAYERS_NETHER_PORTAL_DEFAULT_DELAY)); }
/*     */     
/* 121 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public TeleportTarget createTeleportTarget(ServerWorld world, Entity entity, BlockPos pos) {
/* 127 */     RegistryKey<World> registryKey = (world.getRegistryKey() == World.NETHER) ? World.OVERWORLD : World.NETHER;
/* 128 */     ServerWorld serverWorld = world.getServer().getWorld(registryKey);
/* 129 */     if (serverWorld == null) {
/* 130 */       return null;
/*     */     }
/* 132 */     boolean bl = (serverWorld.getRegistryKey() == World.NETHER);
/* 133 */     WorldBorder worldBorder = serverWorld.getWorldBorder();
/* 134 */     double d = DimensionType.getCoordinateScaleFactor(world.getDimension(), serverWorld.getDimension());
/* 135 */     BlockPos blockPos = worldBorder.clampFloored(entity.getX() * d, entity.getY(), entity.getZ() * d);
/* 136 */     return getOrCreateExitPortalTarget(serverWorld, entity, pos, blockPos, bl, worldBorder);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private TeleportTarget getOrCreateExitPortalTarget(ServerWorld world, Entity entity, BlockPos pos, BlockPos scaledPos, boolean inNether, WorldBorder worldBorder) {
/*     */     BlockLocating.Rectangle rectangle;
/*     */     TeleportTarget.PostDimensionTransition postDimensionTransition;
/* 144 */     Optional<BlockPos> optional = world.getPortalForcer().getPortalPos(scaledPos, inNether, worldBorder);
/*     */ 
/*     */     
/* 147 */     if (optional.isPresent()) {
/* 148 */       BlockPos blockPos = optional.get();
/* 149 */       BlockState blockState = world.getBlockState(blockPos);
/*     */       
/* 151 */       rectangle = BlockLocating.getLargestRectangle(blockPos, (Direction.Axis)blockState.get((Property)Properties.HORIZONTAL_AXIS), 21, Direction.Axis.Y, 21, posx -> (serverWorld.getBlockState(posx) == blockState));
/*     */       
/* 153 */       postDimensionTransition = TeleportTarget.SEND_TRAVEL_THROUGH_PORTAL_PACKET.then(entity -> entity.addPortalChunkTicketAt(blockPos));
/*     */     } else {
/* 155 */       Direction.Axis axis = entity.getWorld().getBlockState(pos).getOrEmpty((Property)AXIS).orElse(Direction.Axis.X);
/* 156 */       Optional<BlockLocating.Rectangle> optional2 = world.getPortalForcer().createPortal(scaledPos, axis);
/* 157 */       if (optional2.isEmpty()) {
/* 158 */         LOGGER.error("Unable to create a portal, likely target out of worldborder");
/* 159 */         return null;
/*     */       } 
/*     */       
/* 162 */       rectangle = optional2.get();
/* 163 */       postDimensionTransition = TeleportTarget.SEND_TRAVEL_THROUGH_PORTAL_PACKET.then(TeleportTarget.ADD_PORTAL_CHUNK_TICKET);
/*     */     } 
/*     */     
/* 166 */     return getExitPortalTarget(entity, pos, rectangle, world, postDimensionTransition);
/*     */   }
/*     */   
/*     */   private static TeleportTarget getExitPortalTarget(Entity entity, BlockPos pos, BlockLocating.Rectangle exitPortalRectangle, ServerWorld world, TeleportTarget.PostDimensionTransition postDimensionTransition) {
/*     */     Direction.Axis axis;
/*     */     Vec3d vec3d;
/* 172 */     BlockState blockState = entity.getWorld().getBlockState(pos);
/*     */ 
/*     */     
/* 175 */     if (blockState.contains((Property)Properties.HORIZONTAL_AXIS)) {
/* 176 */       axis = (Direction.Axis)blockState.get((Property)Properties.HORIZONTAL_AXIS);
/*     */       
/* 178 */       BlockLocating.Rectangle rectangle = BlockLocating.getLargestRectangle(pos, axis, 21, Direction.Axis.Y, 21, posx -> (entity.getWorld().getBlockState(posx) == blockState));
/*     */       
/* 180 */       vec3d = entity.positionInPortal(axis, rectangle);
/*     */     } else {
/* 182 */       axis = Direction.Axis.X;
/* 183 */       vec3d = new Vec3d(0.5D, 0.0D, 0.0D);
/*     */     } 
/*     */     
/* 186 */     return getExitPortalTarget(world, exitPortalRectangle, axis, vec3d, entity, postDimensionTransition);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static TeleportTarget getExitPortalTarget(ServerWorld world, BlockLocating.Rectangle exitPortalRectangle, Direction.Axis axis, Vec3d positionInPortal, Entity entity, TeleportTarget.PostDimensionTransition postDimensionTransition) {
/* 197 */     BlockPos blockPos = exitPortalRectangle.lowerLeft;
/* 198 */     BlockState blockState = world.getBlockState(blockPos);
/* 199 */     Direction.Axis axis2 = blockState.getOrEmpty((Property)Properties.HORIZONTAL_AXIS).orElse(Direction.Axis.X);
/* 200 */     double d = exitPortalRectangle.width;
/* 201 */     double e = exitPortalRectangle.height;
/* 202 */     EntityDimensions entityDimensions = entity.getDimensions(entity.getPose());
/* 203 */     int i = (axis == axis2) ? 0 : 90;
/* 204 */     double f = entityDimensions.width() / 2.0D + (d - entityDimensions.width()) * positionInPortal.getX();
/* 205 */     double g = (e - entityDimensions.height()) * positionInPortal.getY();
/* 206 */     double h = 0.5D + positionInPortal.getZ();
/* 207 */     boolean bl = (axis2 == Direction.Axis.X);
/* 208 */     Vec3d vec3d = new Vec3d(blockPos.getX() + (bl ? f : h), blockPos.getY() + g, blockPos.getZ() + (bl ? h : f));
/* 209 */     Vec3d vec3d2 = NetherPortal.findOpenPosition(vec3d, world, entity, entityDimensions);
/* 210 */     return new TeleportTarget(world, vec3d2, Vec3d.ZERO, i, 0.0F, PositionFlag.combine(new Set[] { PositionFlag.DELTA, PositionFlag.ROT }, ), postDimensionTransition);
/*     */   }
/*     */ 
/*     */   
/*     */   public Portal.Effect getPortalEffect() {
/* 215 */     return Portal.Effect.CONFUSION;
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 220 */     if (random.nextInt(100) == 0) {
/* 221 */       world.playSoundClient(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, SoundEvents.BLOCK_PORTAL_AMBIENT, SoundCategory.BLOCKS, 0.5F, random.nextFloat() * 0.4F + 0.8F, false);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 226 */     for (int i = 0; i < 4; i++) {
/* 227 */       double d = pos.getX() + random.nextDouble();
/* 228 */       double e = pos.getY() + random.nextDouble();
/* 229 */       double f = pos.getZ() + random.nextDouble();
/* 230 */       double g = (random.nextFloat() - 0.5D) * 0.5D;
/* 231 */       double h = (random.nextFloat() - 0.5D) * 0.5D;
/* 232 */       double j = (random.nextFloat() - 0.5D) * 0.5D;
/* 233 */       int k = random.nextInt(2) * 2 - 1;
/* 234 */       if (world.getBlockState(pos.west()).isOf(this) || world.getBlockState(pos.east()).isOf(this)) {
/*     */ 
/*     */ 
/*     */         
/* 238 */         f = pos.getZ() + 0.5D + 0.25D * k;
/* 239 */         j = (random.nextFloat() * 2.0F * k);
/*     */       } else {
/*     */         d = pos.getX() + 0.5D + 0.25D * k; g = (random.nextFloat() * 2.0F * k);
/* 242 */       }  world.addParticleClient((ParticleEffect)ParticleTypes.PORTAL, d, e, f, g, h, j);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 248 */     return ItemStack.EMPTY;
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 253 */     switch (null.field_11319[rotation.ordinal()]) {
/*     */       case 1:
/*     */       case 2:
/* 256 */         switch (null.field_11320[((Direction.Axis)state.get((Property)AXIS)).ordinal()]) {
/*     */           case 1:
/* 258 */             return (BlockState)state.with((Property)AXIS, (Comparable)Direction.Axis.Z);
/*     */           case 2:
/* 260 */             return (BlockState)state.with((Property)AXIS, (Comparable)Direction.Axis.X);
/*     */         } 
/* 262 */         return state;
/*     */     } 
/*     */     
/* 265 */     return state;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 271 */     builder.add(new Property[] { (Property)AXIS });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\NetherPortalBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */