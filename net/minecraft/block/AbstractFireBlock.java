/*     */ package net.minecraft.block;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.CollisionEvent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.dimension.NetherPortal;
/*     */ 
/*     */ public abstract class AbstractFireBlock extends Block {
/*     */   private static final int SET_ON_FIRE_SECONDS = 8;
/*     */   private static final int MIN_FIRE_TICK_INCREMENT = 1;
/*     */   private static final int MAX_FIRE_TICK_INCREMENT = 3;
/*     */   private final float damage;
/*     */   protected static final VoxelShape BASE_SHAPE = Block.createColumnShape(16.0D, 0.0D, 1.0D);
/*     */   
/*     */   public AbstractFireBlock(AbstractBlock.Settings settings, float damage) {
/*  31 */     super(settings);
/*  32 */     this.damage = damage;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  40 */     return getState((BlockView)ctx.getWorld(), ctx.getBlockPos());
/*     */   }
/*     */   
/*     */   public static BlockState getState(BlockView world, BlockPos pos) {
/*  44 */     BlockPos blockPos = pos.down();
/*  45 */     BlockState blockState = world.getBlockState(blockPos);
/*  46 */     return SoulFireBlock.isSoulBase(blockState) ? Blocks.SOUL_FIRE.getDefaultState() : ((FireBlock)Blocks.FIRE).getStateForPosition(world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  51 */     return BASE_SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/*  56 */     if (random.nextInt(24) == 0) {
/*  57 */       world.playSoundClient(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, SoundEvents.BLOCK_FIRE_AMBIENT, SoundCategory.BLOCKS, 1.0F + random.nextFloat(), random.nextFloat() * 0.7F + 0.3F, false);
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
/*  69 */     BlockPos blockPos = pos.down();
/*  70 */     BlockState blockState = world.getBlockState(blockPos);
/*  71 */     if (isFlammable(blockState) || blockState.isSideSolidFullSquare((BlockView)world, blockPos, Direction.UP))
/*     */     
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 117 */       for (int i = 0; i < 3; i++)
/* 118 */       { double d = pos.getX() + random.nextDouble();
/* 119 */         double e = pos.getY() + random.nextDouble() * 0.5D + 0.5D;
/* 120 */         double f = pos.getZ() + random.nextDouble();
/* 121 */         world.addParticleClient((ParticleEffect)ParticleTypes.LARGE_SMOKE, d, e, f, 0.0D, 0.0D, 0.0D); }  } else { if (isFlammable(world.getBlockState(pos.west())))
/*     */         for (int i = 0; i < 2; i++) { double d = pos.getX() + random.nextDouble() * 0.10000000149011612D; double e = pos.getY() + random.nextDouble(); double f = pos.getZ() + random.nextDouble(); world.addParticleClient((ParticleEffect)ParticleTypes.LARGE_SMOKE, d, e, f, 0.0D, 0.0D, 0.0D); }   if (isFlammable(world.getBlockState(pos.east())))
/*     */         for (int i = 0; i < 2; i++) { double d = (pos.getX() + 1) - random.nextDouble() * 0.10000000149011612D; double e = pos.getY() + random.nextDouble(); double f = pos.getZ() + random.nextDouble(); world.addParticleClient((ParticleEffect)ParticleTypes.LARGE_SMOKE, d, e, f, 0.0D, 0.0D, 0.0D); }   if (isFlammable(world.getBlockState(pos.north())))
/*     */         for (int i = 0; i < 2; i++) { double d = pos.getX() + random.nextDouble(); double e = pos.getY() + random.nextDouble(); double f = pos.getZ() + random.nextDouble() * 0.10000000149011612D; world.addParticleClient((ParticleEffect)ParticleTypes.LARGE_SMOKE, d, e, f, 0.0D, 0.0D, 0.0D); }
/*     */           if (isFlammable(world.getBlockState(pos.south())))
/*     */         for (int i = 0; i < 2; i++) { double d = pos.getX() + random.nextDouble(); double e = pos.getY() + random.nextDouble(); double f = (pos.getZ() + 1) - random.nextDouble() * 0.10000000149011612D; world.addParticleClient((ParticleEffect)ParticleTypes.LARGE_SMOKE, d, e, f, 0.0D, 0.0D, 0.0D); }
/*     */           if (isFlammable(world.getBlockState(pos.up())))
/*     */         for (int i = 0; i < 2; i++) { double d = pos.getX() + random.nextDouble(); double e = (pos.getY() + 1) - random.nextDouble() * 0.10000000149011612D; double f = pos.getZ() + random.nextDouble(); world.addParticleClient((ParticleEffect)ParticleTypes.LARGE_SMOKE, d, e, f, 0.0D, 0.0D, 0.0D); }
/*     */           }
/* 130 */      } protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) { handler.addEvent(CollisionEvent.FIRE_IGNITE);
/* 131 */     handler.addPostCallback(CollisionEvent.FIRE_IGNITE, entity -> entity.serverDamage(entity.getWorld().getDamageSources().inFire(), this.damage)); }
/*     */ 
/*     */   
/*     */   public static void igniteEntity(Entity entity) {
/* 135 */     if (!entity.isFireImmune()) {
/* 136 */       if (entity.getFireTicks() < 0) {
/* 137 */         entity.setFireTicks(entity.getFireTicks() + 1);
/* 138 */       } else if (entity instanceof net.minecraft.server.network.ServerPlayerEntity) {
/* 139 */         int i = entity.getWorld().getRandom().nextBetweenExclusive(1, 3);
/* 140 */         entity.setFireTicks(entity.getFireTicks() + i);
/*     */       } 
/*     */       
/* 143 */       if (entity.getFireTicks() >= 0) {
/* 144 */         entity.setOnFireFor(8.0F);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 151 */     if (oldState.isOf(state.getBlock()))
/* 152 */       return;  if (isOverworldOrNether(world)) {
/* 153 */       Optional<NetherPortal> optional = NetherPortal.getNewPortal((WorldAccess)world, pos, Direction.Axis.X);
/* 154 */       if (optional.isPresent()) {
/* 155 */         ((NetherPortal)optional.get()).createPortal((WorldAccess)world);
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 160 */     if (!state.canPlaceAt((WorldView)world, pos)) {
/* 161 */       world.removeBlock(pos, false);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isOverworldOrNether(World world) {
/* 167 */     return (world.getRegistryKey() == World.OVERWORLD || world.getRegistryKey() == World.NETHER);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void spawnBreakParticles(World world, PlayerEntity player, BlockPos pos, BlockState state) {}
/*     */ 
/*     */   
/*     */   public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
/* 176 */     if (!world.isClient()) {
/* 177 */       world.syncWorldEvent(null, 1009, pos, 0);
/*     */     }
/*     */     
/* 180 */     return super.onBreak(world, pos, state, player);
/*     */   }
/*     */   
/*     */   public static boolean canPlaceAt(World world, BlockPos pos, Direction direction) {
/* 184 */     BlockState blockState = world.getBlockState(pos);
/* 185 */     return !blockState.isAir() ? false : ((getState((BlockView)world, pos).canPlaceAt((WorldView)world, pos) || shouldLightPortalAt(world, pos, direction)));
/*     */   }
/*     */   
/*     */   private static boolean shouldLightPortalAt(World world, BlockPos pos, Direction direction) {
/* 189 */     if (!isOverworldOrNether(world)) {
/* 190 */       return false;
/*     */     }
/* 192 */     BlockPos.Mutable mutable = pos.mutableCopy();
/* 193 */     boolean bl = false;
/*     */     
/* 195 */     for (Direction direction2 : Direction.values()) {
/* 196 */       if (world.getBlockState((BlockPos)mutable.set((Vec3i)pos).move(direction2)).isOf(Blocks.OBSIDIAN)) {
/* 197 */         bl = true;
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 202 */     if (!bl) {
/* 203 */       return false;
/*     */     }
/* 205 */     Direction.Axis axis = direction.getAxis().isHorizontal() ? direction.rotateYCounterclockwise().getAxis() : Direction.Type.HORIZONTAL.randomAxis(world.random);
/*     */ 
/*     */     
/* 208 */     return NetherPortal.getNewPortal((WorldAccess)world, pos, axis).isPresent();
/*     */   }
/*     */   
/*     */   protected abstract MapCodec<? extends AbstractFireBlock> getCodec();
/*     */   
/*     */   protected abstract boolean isFlammable(BlockState paramBlockState);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractFireBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */