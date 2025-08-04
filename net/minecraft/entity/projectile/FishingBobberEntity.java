/*     */ package net.minecraft.entity.projectile;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ExperienceOrbEntity;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.PositionInterpolator;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootContextTypes;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.network.EntityTrackerEntry;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.hit.EntityHitResult;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class FishingBobberEntity extends ProjectileEntity {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final Random velocityRandom;
/*     */   private boolean caughtFish;
/*     */   private int outOfOpenWaterTicks;
/*     */   private static final int field_30665 = 10;
/*     */   private static final TrackedData<Integer> HOOK_ENTITY_ID = DataTracker.registerData(FishingBobberEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final TrackedData<Boolean> CAUGHT_FISH = DataTracker.registerData(FishingBobberEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private int removalTimer;
/*     */   private int hookCountdown;
/*     */   private int waitCountdown;
/*     */   private int fishTravelCountdown;
/*     */   private float fishAngle;
/*     */   private boolean inOpenWater;
/*     */   @Nullable
/*     */   private Entity hookedEntity;
/*     */   private State state;
/*     */   private final int luckBonus;
/*     */   private final int waitTimeReductionTicks;
/*     */   private final PositionInterpolator positionInterpolator;
/*     */   
/*     */   public FishingBobberEntity(EntityType<? extends FishingBobberEntity> type, World world, int luckBonus, int waitTimeReductionTicks) {
/*  75 */     super((EntityType)type, world); this.velocityRandom = Random.create(); this.inOpenWater = true; this.state = State.FLYING; this.positionInterpolator = new PositionInterpolator(this);
/*  76 */     this.luckBonus = Math.max(0, luckBonus);
/*  77 */     this.waitTimeReductionTicks = Math.max(0, waitTimeReductionTicks);
/*     */   }
/*     */   
/*     */   public FishingBobberEntity(EntityType<? extends FishingBobberEntity> entityType, World world) {
/*  81 */     this(entityType, world, 0, 0);
/*     */   }
/*     */   
/*     */   public FishingBobberEntity(PlayerEntity thrower, World world, int luckBonus, int waitTimeReductionTicks) {
/*  85 */     this(EntityType.FISHING_BOBBER, world, luckBonus, waitTimeReductionTicks);
/*  86 */     setOwner((Entity)thrower);
/*  87 */     float f = thrower.getPitch();
/*  88 */     float g = thrower.getYaw();
/*  89 */     float h = MathHelper.cos(-g * 0.017453292F - 3.1415927F);
/*  90 */     float i = MathHelper.sin(-g * 0.017453292F - 3.1415927F);
/*  91 */     float j = -MathHelper.cos(-f * 0.017453292F);
/*  92 */     float k = MathHelper.sin(-f * 0.017453292F);
/*  93 */     double d = thrower.getX() - i * 0.3D;
/*  94 */     double e = thrower.getEyeY();
/*  95 */     double l = thrower.getZ() - h * 0.3D;
/*  96 */     refreshPositionAndAngles(d, e, l, g, f);
/*  97 */     Vec3d vec3d = new Vec3d(-i, MathHelper.clamp(-(k / j), -5.0F, 5.0F), -h);
/*  98 */     double m = vec3d.length();
/*  99 */     vec3d = vec3d.multiply(0.6D / m + this.random
/* 100 */         .nextTriangular(0.5D, 0.0103365D), 0.6D / m + this.random
/* 101 */         .nextTriangular(0.5D, 0.0103365D), 0.6D / m + this.random
/* 102 */         .nextTriangular(0.5D, 0.0103365D));
/*     */     
/* 104 */     setVelocity(vec3d);
/* 105 */     setYaw((float)(MathHelper.atan2(vec3d.x, vec3d.z) * 57.2957763671875D));
/* 106 */     setPitch((float)(MathHelper.atan2(vec3d.y, vec3d.horizontalLength()) * 57.2957763671875D));
/* 107 */     this.lastYaw = getYaw();
/* 108 */     this.lastPitch = getPitch();
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public PositionInterpolator getInterpolator() {
/* 114 */     return this.positionInterpolator;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 119 */     builder.add(HOOK_ENTITY_ID, Integer.valueOf(0));
/* 120 */     builder.add(CAUGHT_FISH, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean deflectsAgainstWorldBorder() {
/* 125 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 130 */     if (HOOK_ENTITY_ID.equals(data)) {
/* 131 */       int i = ((Integer)getDataTracker().get(HOOK_ENTITY_ID)).intValue();
/* 132 */       this.hookedEntity = (i > 0) ? getWorld().getEntityById(i - 1) : null;
/*     */     } 
/*     */     
/* 135 */     if (CAUGHT_FISH.equals(data)) {
/* 136 */       this.caughtFish = ((Boolean)getDataTracker().get(CAUGHT_FISH)).booleanValue();
/* 137 */       if (this.caughtFish) {
/* 138 */         setVelocity((getVelocity()).x, (-0.4F * MathHelper.nextFloat(this.velocityRandom, 0.6F, 1.0F)), (getVelocity()).z);
/*     */       }
/*     */     } 
/*     */     
/* 142 */     super.onTrackedDataSet(data);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRender(double distance) {
/* 147 */     double d = 64.0D;
/* 148 */     return (distance < 4096.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 153 */     this.velocityRandom.setSeed(getUuid().getLeastSignificantBits() ^ getWorld().getTime());
/* 154 */     getInterpolator().tick();
/* 155 */     super.tick();
/* 156 */     PlayerEntity playerEntity = getPlayerOwner();
/* 157 */     if (playerEntity == null) {
/* 158 */       discard(); return;
/* 159 */     }  if (!(getWorld()).isClient && removeIfInvalid(playerEntity))
/* 160 */       return;  if (isOnGround()) {
/* 161 */       this.removalTimer++;
/* 162 */       if (this.removalTimer >= 1200) {
/* 163 */         discard();
/*     */         return;
/*     */       } 
/*     */     } else {
/* 167 */       this.removalTimer = 0;
/*     */     } 
/*     */     
/* 170 */     float f = 0.0F;
/* 171 */     BlockPos blockPos = getBlockPos();
/* 172 */     FluidState fluidState = getWorld().getFluidState(blockPos);
/* 173 */     if (fluidState.isIn(FluidTags.WATER)) {
/* 174 */       f = fluidState.getHeight((BlockView)getWorld(), blockPos);
/*     */     }
/*     */     
/* 177 */     boolean bl = (f > 0.0F);
/* 178 */     if (this.state == State.FLYING) {
/* 179 */       if (this.hookedEntity != null) {
/* 180 */         setVelocity(Vec3d.ZERO);
/* 181 */         this.state = State.HOOKED_IN_ENTITY;
/*     */         
/*     */         return;
/*     */       } 
/* 185 */       if (bl) {
/* 186 */         setVelocity(getVelocity().multiply(0.3D, 0.2D, 0.3D));
/* 187 */         this.state = State.BOBBING;
/*     */         
/*     */         return;
/*     */       } 
/* 191 */       checkForCollision();
/*     */     } else {
/* 193 */       if (this.state == State.HOOKED_IN_ENTITY) {
/* 194 */         if (this.hookedEntity != null) {
/* 195 */           if (this.hookedEntity.isRemoved() || this.hookedEntity.getWorld().getRegistryKey() != getWorld().getRegistryKey()) {
/*     */ 
/*     */             
/* 198 */             updateHookedEntityId((Entity)null);
/* 199 */             this.state = State.FLYING;
/*     */           } else {
/*     */             setPosition(this.hookedEntity.getX(), this.hookedEntity.getBodyY(0.8D), this.hookedEntity.getZ());
/*     */           } 
/*     */         }
/*     */         return;
/*     */       } 
/* 206 */       if (this.state == State.BOBBING) {
/* 207 */         Vec3d vec3d = getVelocity();
/* 208 */         double d = getY() + vec3d.y - blockPos.getY() - f;
/* 209 */         if (Math.abs(d) < 0.01D) {
/* 210 */           d += Math.signum(d) * 0.1D;
/*     */         }
/*     */         
/* 213 */         setVelocity(vec3d.x * 0.9D, vec3d.y - d * this.random.nextFloat() * 0.2D, vec3d.z * 0.9D);
/* 214 */         if (this.hookCountdown > 0 || this.fishTravelCountdown > 0) {
/*     */ 
/*     */           
/* 217 */           this.inOpenWater = (this.inOpenWater && this.outOfOpenWaterTicks < 10 && isOpenOrWaterAround(blockPos));
/*     */         } else {
/*     */           this.inOpenWater = true;
/* 220 */         }  if (bl) {
/* 221 */           this.outOfOpenWaterTicks = Math.max(0, this.outOfOpenWaterTicks - 1);
/* 222 */           if (this.caughtFish) {
/* 223 */             setVelocity(getVelocity().add(0.0D, -0.1D * this.velocityRandom.nextFloat() * this.velocityRandom.nextFloat(), 0.0D));
/*     */           }
/*     */           
/* 226 */           if (!(getWorld()).isClient) {
/* 227 */             tickFishingLogic(blockPos);
/*     */           }
/*     */         } else {
/* 230 */           this.outOfOpenWaterTicks = Math.min(10, this.outOfOpenWaterTicks + 1);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 235 */     if (!fluidState.isIn(FluidTags.WATER) && !isOnGround() && this.hookedEntity == null) {
/* 236 */       setVelocity(getVelocity().add(0.0D, -0.03D, 0.0D));
/*     */     }
/*     */     
/* 239 */     move(MovementType.SELF, getVelocity());
/* 240 */     tickBlockCollision();
/* 241 */     updateRotation();
/* 242 */     if (this.state == State.FLYING && (isOnGround() || this.horizontalCollision)) {
/* 243 */       setVelocity(Vec3d.ZERO);
/*     */     }
/*     */     
/* 246 */     double e = 0.92D;
/* 247 */     setVelocity(getVelocity().multiply(0.92D));
/* 248 */     refreshPosition();
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean removeIfInvalid(PlayerEntity player) {
/* 253 */     ItemStack itemStack = player.getMainHandStack();
/* 254 */     ItemStack itemStack2 = player.getOffHandStack();
/* 255 */     boolean bl = itemStack.isOf(Items.FISHING_ROD);
/* 256 */     boolean bl2 = itemStack2.isOf(Items.FISHING_ROD);
/* 257 */     if (player.isRemoved() || !player.isAlive() || (!bl && !bl2) || squaredDistanceTo((Entity)player) > 1024.0D) {
/*     */ 
/*     */       
/* 260 */       discard();
/* 261 */       return true;
/*     */     } 
/*     */     return false;
/*     */   }
/*     */   private void checkForCollision() {
/* 266 */     HitResult hitResult = ProjectileUtil.getCollision(this, this::canHit);
/* 267 */     hitOrDeflect(hitResult);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canHit(Entity entity) {
/* 272 */     return (super.canHit(entity) || (entity.isAlive() && entity instanceof ItemEntity));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityHit(EntityHitResult entityHitResult) {
/* 277 */     super.onEntityHit(entityHitResult);
/* 278 */     if (!(getWorld()).isClient) {
/* 279 */       updateHookedEntityId(entityHitResult.getEntity());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockHit(BlockHitResult blockHitResult) {
/* 285 */     super.onBlockHit(blockHitResult);
/* 286 */     setVelocity(getVelocity().normalize().multiply(blockHitResult.squaredDistanceTo(this)));
/*     */   }
/*     */   
/*     */   private void updateHookedEntityId(@Nullable Entity entity) {
/* 290 */     this.hookedEntity = entity;
/* 291 */     getDataTracker().set(HOOK_ENTITY_ID, Integer.valueOf((entity == null) ? 0 : (entity.getId() + 1)));
/*     */   }
/*     */   
/*     */   private void tickFishingLogic(BlockPos pos) {
/* 295 */     ServerWorld serverWorld = (ServerWorld)getWorld();
/* 296 */     int i = 1;
/* 297 */     BlockPos blockPos = pos.up();
/* 298 */     if (this.random.nextFloat() < 0.25F && getWorld().hasRain(blockPos)) {
/* 299 */       i++;
/*     */     }
/*     */     
/* 302 */     if (this.random.nextFloat() < 0.5F && !getWorld().isSkyVisible(blockPos)) {
/* 303 */       i--;
/*     */     }
/*     */     
/* 306 */     if (this.hookCountdown > 0) {
/* 307 */       this.hookCountdown--;
/* 308 */       if (this.hookCountdown <= 0) {
/* 309 */         this.waitCountdown = 0;
/* 310 */         this.fishTravelCountdown = 0;
/* 311 */         getDataTracker().set(CAUGHT_FISH, Boolean.valueOf(false));
/*     */       } 
/* 313 */     } else if (this.fishTravelCountdown > 0) {
/* 314 */       this.fishTravelCountdown -= i;
/* 315 */       if (this.fishTravelCountdown > 0) {
/* 316 */         this.fishAngle += (float)this.random.nextTriangular(0.0D, 9.188D);
/* 317 */         float f = this.fishAngle * 0.017453292F;
/* 318 */         float g = MathHelper.sin(f);
/* 319 */         float h = MathHelper.cos(f);
/* 320 */         double d = getX() + (g * this.fishTravelCountdown * 0.1F);
/* 321 */         double e = (MathHelper.floor(getY()) + 1.0F);
/* 322 */         double j = getZ() + (h * this.fishTravelCountdown * 0.1F);
/* 323 */         BlockState blockState = serverWorld.getBlockState(BlockPos.ofFloored(d, e - 1.0D, j));
/* 324 */         if (blockState.isOf(Blocks.WATER)) {
/* 325 */           if (this.random.nextFloat() < 0.15F) {
/* 326 */             serverWorld.spawnParticles((ParticleEffect)ParticleTypes.BUBBLE, d, e - 0.10000000149011612D, j, 1, g, 0.1D, h, 0.0D);
/*     */           }
/*     */           
/* 329 */           float k = g * 0.04F;
/* 330 */           float l = h * 0.04F;
/* 331 */           serverWorld.spawnParticles((ParticleEffect)ParticleTypes.FISHING, d, e, j, 0, l, 0.01D, -k, 1.0D);
/* 332 */           serverWorld.spawnParticles((ParticleEffect)ParticleTypes.FISHING, d, e, j, 0, -l, 0.01D, k, 1.0D);
/*     */         } 
/*     */       } else {
/* 335 */         playSound(SoundEvents.ENTITY_FISHING_BOBBER_SPLASH, 0.25F, 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.4F);
/* 336 */         double m = getY() + 0.5D;
/* 337 */         serverWorld.spawnParticles((ParticleEffect)ParticleTypes.BUBBLE, getX(), m, getZ(), (int)(1.0F + getWidth() * 20.0F), getWidth(), 0.0D, getWidth(), 0.20000000298023224D);
/*     */ 
/*     */         
/* 340 */         serverWorld.spawnParticles((ParticleEffect)ParticleTypes.FISHING, getX(), m, getZ(), (int)(1.0F + getWidth() * 20.0F), getWidth(), 0.0D, getWidth(), 0.20000000298023224D);
/*     */ 
/*     */         
/* 343 */         this.hookCountdown = MathHelper.nextInt(this.random, 20, 40);
/* 344 */         getDataTracker().set(CAUGHT_FISH, Boolean.valueOf(true));
/*     */       } 
/* 346 */     } else if (this.waitCountdown > 0) {
/* 347 */       this.waitCountdown -= i;
/* 348 */       float f = 0.15F;
/* 349 */       if (this.waitCountdown < 20) {
/* 350 */         f += (20 - this.waitCountdown) * 0.05F;
/* 351 */       } else if (this.waitCountdown < 40) {
/* 352 */         f += (40 - this.waitCountdown) * 0.02F;
/* 353 */       } else if (this.waitCountdown < 60) {
/* 354 */         f += (60 - this.waitCountdown) * 0.01F;
/*     */       } 
/*     */       
/* 357 */       if (this.random.nextFloat() < f) {
/* 358 */         float g = MathHelper.nextFloat(this.random, 0.0F, 360.0F) * 0.017453292F;
/* 359 */         float h = MathHelper.nextFloat(this.random, 25.0F, 60.0F);
/* 360 */         double d = getX() + (MathHelper.sin(g) * h) * 0.1D;
/* 361 */         double e = (MathHelper.floor(getY()) + 1.0F);
/* 362 */         double j = getZ() + (MathHelper.cos(g) * h) * 0.1D;
/* 363 */         BlockState blockState = serverWorld.getBlockState(BlockPos.ofFloored(d, e - 1.0D, j));
/* 364 */         if (blockState.isOf(Blocks.WATER)) {
/* 365 */           serverWorld.spawnParticles((ParticleEffect)ParticleTypes.SPLASH, d, e, j, 2 + this.random.nextInt(2), 0.10000000149011612D, 0.0D, 0.10000000149011612D, 0.0D);
/*     */         }
/*     */       } 
/*     */       
/* 369 */       if (this.waitCountdown <= 0) {
/* 370 */         this.fishAngle = MathHelper.nextFloat(this.random, 0.0F, 360.0F);
/* 371 */         this.fishTravelCountdown = MathHelper.nextInt(this.random, 20, 80);
/*     */       } 
/*     */     } else {
/* 374 */       this.waitCountdown = MathHelper.nextInt(this.random, 100, 600);
/* 375 */       this.waitCountdown -= this.waitTimeReductionTicks;
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean isOpenOrWaterAround(BlockPos pos) {
/* 380 */     PositionType positionType = PositionType.INVALID;
/*     */     
/* 382 */     for (int i = -1; i <= 2; i++) {
/* 383 */       PositionType positionType2 = getPositionType(pos.add(-2, i, -2), pos.add(2, i, 2));
/* 384 */       switch (positionType2.ordinal())
/*     */       
/*     */       { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         case 2:
/* 396 */           return false;case 0: if (positionType == PositionType.INVALID)
/*     */             return false;  break;
/*     */         case 1: if (positionType == PositionType.ABOVE_WATER)
/* 399 */             return false;  break; }  positionType = positionType2;
/*     */     } 
/*     */     
/* 402 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private PositionType getPositionType(BlockPos start, BlockPos end) {
/* 408 */     return BlockPos.stream(start, end).map(this::getPositionType).reduce((positionType, positionType2) -> (positionType == positionType2) ? positionType : PositionType.INVALID).orElse(PositionType.INVALID);
/*     */   }
/*     */ 
/*     */   
/*     */   private PositionType getPositionType(BlockPos pos) {
/* 413 */     BlockState blockState = getWorld().getBlockState(pos);
/* 414 */     if (blockState.isAir() || blockState.isOf(Blocks.LILY_PAD))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 420 */       return PositionType.ABOVE_WATER; } 
/*     */     FluidState fluidState = blockState.getFluidState();
/*     */     if (fluidState.isIn(FluidTags.WATER) && fluidState.isStill() && blockState.getCollisionShape((BlockView)getWorld(), pos).isEmpty())
/*     */       return PositionType.INSIDE_WATER; 
/*     */     return PositionType.INVALID; } public boolean isInOpenWater() {
/* 425 */     return this.inOpenWater;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {}
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {}
/*     */ 
/*     */   
/*     */   public int use(ItemStack usedItem) {
/* 437 */     PlayerEntity playerEntity = getPlayerOwner();
/* 438 */     if ((getWorld()).isClient || playerEntity == null || removeIfInvalid(playerEntity))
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
/* 483 */       return 0; }  int i = 0; if (this.hookedEntity != null) { pullHookedEntity(this.hookedEntity); Criteria.FISHING_ROD_HOOKED.trigger((ServerPlayerEntity)playerEntity, usedItem, this, Collections.emptyList()); getWorld().sendEntityStatus(this, (byte)31); i = (this.hookedEntity instanceof ItemEntity) ? 3 : 5; }
/*     */     else if (this.hookCountdown > 0) { LootWorldContext lootWorldContext = (new LootWorldContext.Builder((ServerWorld)getWorld())).add(LootContextParameters.ORIGIN, getPos()).add(LootContextParameters.TOOL, usedItem).add(LootContextParameters.THIS_ENTITY, this).luck(this.luckBonus + playerEntity.getLuck()).build(LootContextTypes.FISHING); LootTable lootTable = getWorld().getServer().getReloadableRegistries().getLootTable(LootTables.FISHING_GAMEPLAY); ObjectArrayList objectArrayList = lootTable.generateLoot(lootWorldContext); Criteria.FISHING_ROD_HOOKED.trigger((ServerPlayerEntity)playerEntity, usedItem, this, (Collection)objectArrayList); for (ItemStack itemStack : objectArrayList) {
/*     */         ItemEntity itemEntity = new ItemEntity(getWorld(), getX(), getY(), getZ(), itemStack); double d = playerEntity.getX() - getX(); double e = playerEntity.getY() - getY(); double f = playerEntity.getZ() - getZ(); double g = 0.1D; itemEntity.setVelocity(d * 0.1D, e * 0.1D + Math.sqrt(Math.sqrt(d * d + e * e + f * f)) * 0.08D, f * 0.1D); getWorld().spawnEntity((Entity)itemEntity); playerEntity.getWorld().spawnEntity((Entity)new ExperienceOrbEntity(playerEntity.getWorld(), playerEntity.getX(), playerEntity.getY() + 0.5D, playerEntity.getZ() + 0.5D, this.random.nextInt(6) + 1)); if (itemStack.isIn(ItemTags.FISHES))
/*     */           playerEntity.increaseStat(Stats.FISH_CAUGHT, 1); 
/*     */       }  i = 1; }
/*     */      if (isOnGround())
/* 489 */       i = 2;  discard(); return i; } public void handleStatus(byte status) { if (status == 31 && 
/* 490 */       (getWorld()).isClient) { Entity entity = this.hookedEntity; if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity; if (playerEntity.isMainPlayer())
/*     */         {
/*     */           
/* 493 */           pullHookedEntity(this.hookedEntity); }  }
/*     */        }
/*     */     
/* 496 */     super.handleStatus(status); }
/*     */ 
/*     */   
/*     */   protected void pullHookedEntity(Entity entity) {
/* 500 */     Entity entity2 = getOwner();
/* 501 */     if (entity2 == null)
/* 502 */       return;  Vec3d vec3d = (new Vec3d(entity2.getX() - getX(), entity2.getY() - getY(), entity2.getZ() - getZ())).multiply(0.1D);
/* 503 */     entity.setVelocity(entity.getVelocity().add(vec3d));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected Entity.MoveEffect getMoveEffect() {
/* 509 */     return Entity.MoveEffect.NONE;
/*     */   }
/*     */ 
/*     */   
/*     */   public void remove(Entity.RemovalReason reason) {
/* 514 */     setPlayerFishHook((FishingBobberEntity)null);
/* 515 */     super.remove(reason);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onRemoved() {
/* 520 */     setPlayerFishHook((FishingBobberEntity)null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOwner(@Nullable Entity owner) {
/* 525 */     super.setOwner(owner);
/* 526 */     setPlayerFishHook(this);
/*     */   }
/*     */   
/*     */   private void setPlayerFishHook(@Nullable FishingBobberEntity fishingBobber) {
/* 530 */     PlayerEntity playerEntity = getPlayerOwner();
/* 531 */     if (playerEntity != null) {
/* 532 */       playerEntity.fishHook = fishingBobber;
/*     */     }
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public PlayerEntity getPlayerOwner() {
/* 538 */     Entity entity = getOwner(); PlayerEntity playerEntity = (PlayerEntity)entity; return (entity instanceof PlayerEntity) ? playerEntity : null;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Entity getHookedEntity() {
/* 543 */     return this.hookedEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUsePortals(boolean allowVehicles) {
/* 548 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) {
/* 553 */     Entity entity = getOwner();
/* 554 */     return (Packet<ClientPlayPacketListener>)new EntitySpawnS2CPacket(this, entityTrackerEntry, (entity == null) ? getId() : entity.getId());
/*     */   }
/*     */ 
/*     */   
/*     */   public void onSpawnPacket(EntitySpawnS2CPacket packet) {
/* 559 */     super.onSpawnPacket(packet);
/* 560 */     if (getPlayerOwner() == null) {
/* 561 */       int i = packet.getEntityData();
/* 562 */       LOGGER.error("Failed to recreate fishing hook on client. {} (id: {}) is not a valid owner.", getWorld().getEntityById(i), Integer.valueOf(i));
/* 563 */       discard();
/*     */     } 
/*     */   }
/*     */   
/*     */   private enum State {
/*     */     FLYING, HOOKED_IN_ENTITY, BOBBING;
/*     */   }
/*     */   
/*     */   private enum PositionType {
/*     */     ABOVE_WATER, INSIDE_WATER, INVALID;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\FishingBobberEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */