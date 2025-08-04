/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.UnmodifiableIterator;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.Dismounting;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.CollisionView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import net.minecraft.world.explosion.ExplosionBehavior;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RespawnAnchorBlock
/*     */   extends Block
/*     */ {
/*     */   public static final MapCodec<RespawnAnchorBlock> CODEC = createCodec(RespawnAnchorBlock::new);
/*     */   public static final int NO_CHARGES = 0;
/*     */   public static final int MAX_CHARGES = 4;
/*     */   public static final IntProperty CHARGES = Properties.CHARGES;
/*     */   private static final ImmutableList<Vec3i> VALID_HORIZONTAL_SPAWN_OFFSETS = ImmutableList.of(new Vec3i(0, 0, -1), new Vec3i(-1, 0, 0), new Vec3i(0, 0, 1), new Vec3i(1, 0, 0), new Vec3i(-1, 0, -1), new Vec3i(1, 0, -1), new Vec3i(-1, 0, 1), new Vec3i(1, 0, 1));
/*     */   private static final ImmutableList<Vec3i> VALID_SPAWN_OFFSETS = (new ImmutableList.Builder()).addAll((Iterable)VALID_HORIZONTAL_SPAWN_OFFSETS).addAll(VALID_HORIZONTAL_SPAWN_OFFSETS.stream().map(Vec3i::down).iterator()).addAll(VALID_HORIZONTAL_SPAWN_OFFSETS.stream().map(Vec3i::up).iterator()).add(new Vec3i(0, 1, 0)).build();
/*     */   
/*     */   public MapCodec<RespawnAnchorBlock> getCodec() {
/*  64 */     return CODEC;
/*     */   }
/*     */   
/*     */   public RespawnAnchorBlock(AbstractBlock.Settings settings) {
/*  68 */     super(settings);
/*  69 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)CHARGES, Integer.valueOf(0)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/*  74 */     if (isChargeItem(stack) && canCharge(state)) {
/*  75 */       charge((Entity)player, world, pos, state);
/*  76 */       stack.decrementUnlessCreative(1, (LivingEntity)player);
/*  77 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/*  79 */     if (hand == Hand.MAIN_HAND && isChargeItem(player.getStackInHand(Hand.OFF_HAND)) && canCharge(state))
/*  80 */       return (ActionResult)ActionResult.PASS; 
/*  81 */     return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  87 */     if (((Integer)state.get((Property)CHARGES)).intValue() == 0)
/*  88 */       return (ActionResult)ActionResult.PASS; 
/*  89 */     if (isNether(world)) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  96 */       if (player instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)player;
/*  97 */         ServerPlayerEntity.Respawn respawn = serverPlayerEntity.getRespawn();
/*  98 */         ServerPlayerEntity.Respawn respawn2 = new ServerPlayerEntity.Respawn(world.getRegistryKey(), pos, 0.0F, false);
/*  99 */         if (respawn == null || !respawn.posEquals(respawn2)) {
/* 100 */           serverPlayerEntity.setSpawnPoint(respawn2, true);
/* 101 */           world.playSound(null, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, SoundEvents.BLOCK_RESPAWN_ANCHOR_SET_SPAWN, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 102 */           return (ActionResult)ActionResult.SUCCESS_SERVER;
/*     */         }  }
/*     */ 
/*     */       
/* 106 */       return (ActionResult)ActionResult.CONSUME;
/*     */     } 
/*     */     if (!world.isClient)
/*     */       explode(state, world, pos); 
/*     */     return (ActionResult)ActionResult.SUCCESS; } private static boolean isChargeItem(ItemStack stack) {
/* 111 */     return stack.isOf(Items.GLOWSTONE);
/*     */   }
/*     */   
/*     */   private static boolean canCharge(BlockState state) {
/* 115 */     return (((Integer)state.get((Property)CHARGES)).intValue() < 4);
/*     */   }
/*     */   
/*     */   private static boolean hasStillWater(BlockPos pos, World world) {
/* 119 */     FluidState fluidState = world.getFluidState(pos);
/* 120 */     if (!fluidState.isIn(FluidTags.WATER))
/* 121 */       return false; 
/* 122 */     if (fluidState.isStill()) {
/* 123 */       return true;
/*     */     }
/* 125 */     float f = fluidState.getLevel();
/* 126 */     if (f < 2.0F) {
/* 127 */       return false;
/*     */     }
/* 129 */     FluidState fluidState2 = world.getFluidState(pos.down());
/* 130 */     return !fluidState2.isIn(FluidTags.WATER);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void explode(BlockState state, World world, BlockPos explodedPos) {
/* 136 */     world.removeBlock(explodedPos, false);
/* 137 */     Objects.requireNonNull(explodedPos); boolean bl = Direction.Type.HORIZONTAL.stream().map(explodedPos::offset).anyMatch(pos -> hasStillWater(pos, world));
/* 138 */     boolean bl2 = (bl || world.getFluidState(explodedPos.up()).isIn(FluidTags.WATER));
/* 139 */     ExplosionBehavior explosionBehavior = new ExplosionBehavior(this, explodedPos, bl2)
/*     */       {
/*     */         public Optional<Float> getBlastResistance(Explosion explosion, BlockView world, BlockPos pos, BlockState blockState, FluidState fluidState) {
/* 142 */           if (pos.equals(this.field_25404) && this.field_25405)
/* 143 */             return Optional.of(Float.valueOf(Blocks.WATER.getBlastResistance())); 
/* 144 */           return super.getBlastResistance(explosion, world, pos, blockState, fluidState);
/*     */         }
/*     */       };
/* 147 */     Vec3d vec3d = explodedPos.toCenterPos();
/* 148 */     world.createExplosion(null, world.getDamageSources().badRespawnPoint(vec3d), explosionBehavior, vec3d, 5.0F, true, World.ExplosionSourceType.BLOCK);
/*     */   }
/*     */   
/*     */   public static boolean isNether(World world) {
/* 152 */     return world.getDimension().respawnAnchorWorks();
/*     */   }
/*     */   
/*     */   public static void charge(@Nullable Entity charger, World world, BlockPos pos, BlockState state) {
/* 156 */     BlockState blockState = (BlockState)state.with((Property)CHARGES, Integer.valueOf(((Integer)state.get((Property)CHARGES)).intValue() + 1));
/* 157 */     world.setBlockState(pos, blockState, 3);
/* 158 */     world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(charger, blockState));
/* 159 */     world.playSound(null, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, SoundEvents.BLOCK_RESPAWN_ANCHOR_CHARGE, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 164 */     if (((Integer)state.get((Property)CHARGES)).intValue() == 0)
/* 165 */       return;  if (random.nextInt(100) == 0) {
/* 166 */       world.playSoundAtBlockCenterClient(pos, SoundEvents.BLOCK_RESPAWN_ANCHOR_AMBIENT, SoundCategory.BLOCKS, 1.0F, 1.0F, false);
/*     */     }
/*     */     
/* 169 */     double d = pos.getX() + 0.5D + 0.5D - random.nextDouble();
/* 170 */     double e = pos.getY() + 1.0D;
/* 171 */     double f = pos.getZ() + 0.5D + 0.5D - random.nextDouble();
/* 172 */     double g = random.nextFloat() * 0.04D;
/* 173 */     world.addParticleClient((ParticleEffect)ParticleTypes.REVERSE_PORTAL, d, e, f, 0.0D, g, 0.0D);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 179 */     builder.add(new Property[] { (Property)CHARGES });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/* 184 */     return true;
/*     */   }
/*     */   
/*     */   public static int getLightLevel(BlockState state, int maxLevel) {
/* 188 */     return MathHelper.floor((((Integer)state.get((Property)CHARGES)).intValue() - 0) / 4.0F * maxLevel);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 193 */     return getLightLevel(state, 15);
/*     */   }
/*     */   
/*     */   public static Optional<Vec3d> findRespawnPosition(EntityType<?> entity, CollisionView world, BlockPos pos) {
/* 197 */     Optional<Vec3d> optional = findRespawnPosition(entity, world, pos, true);
/* 198 */     return optional.isPresent() ? optional : findRespawnPosition(entity, world, pos, false);
/*     */   }
/*     */   
/*     */   private static Optional<Vec3d> findRespawnPosition(EntityType<?> entity, CollisionView world, BlockPos pos, boolean ignoreInvalidPos) {
/* 202 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 204 */     for (UnmodifiableIterator<Vec3i> unmodifiableIterator = VALID_SPAWN_OFFSETS.iterator(); unmodifiableIterator.hasNext(); ) { Vec3i vec3i = unmodifiableIterator.next();
/* 205 */       mutable.set((Vec3i)pos).move(vec3i);
/* 206 */       Vec3d vec3d = Dismounting.findRespawnPos(entity, world, (BlockPos)mutable, ignoreInvalidPos);
/* 207 */       if (vec3d != null) {
/* 208 */         return Optional.of(vec3d);
/*     */       } }
/*     */ 
/*     */     
/* 212 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 217 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\RespawnAnchorBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */