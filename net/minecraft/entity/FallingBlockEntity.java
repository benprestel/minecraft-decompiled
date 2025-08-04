/*     */ package net.minecraft.entity;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.AnvilBlock;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.Falling;
/*     */ import net.minecraft.block.FallingBlock;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.server.network.EntityTrackerEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.NbtReadView;
/*     */ import net.minecraft.storage.NbtWriteView;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.RaycastContext;
/*     */ import net.minecraft.world.TeleportTarget;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class FallingBlockEntity extends Entity {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final BlockState DEFAULT_BLOCK_STATE = Blocks.SAND.getDefaultState();
/*     */   private static final int DEFAULT_TIME = 0;
/*     */   private static final float DEFAULT_FALL_HURT_AMOUNT = 0.0F;
/*     */   private static final int DEFAULT_FALL_HURT_MAX = 40;
/*     */   private static final boolean DEFAULT_DROP_ITEM = true;
/*     */   private static final boolean DEFAULT_DESTROYED_ON_LANDING = false;
/*     */   private BlockState blockState;
/*     */   public int timeFalling;
/*     */   public boolean dropItem;
/*     */   private boolean destroyedOnLanding;
/*     */   private boolean hurtEntities;
/*     */   private int fallHurtMax;
/*     */   private float fallHurtAmount;
/*     */   @Nullable
/*     */   public NbtCompound blockEntityData;
/*     */   public boolean shouldDupe;
/*     */   protected static final TrackedData<BlockPos> BLOCK_POS = DataTracker.registerData(FallingBlockEntity.class, TrackedDataHandlerRegistry.BLOCK_POS);
/*     */   
/*     */   public FallingBlockEntity(EntityType<? extends FallingBlockEntity> entityType, World world) {
/*  74 */     super(entityType, world); this.blockState = DEFAULT_BLOCK_STATE; this.timeFalling = 0; this.dropItem = true; this.destroyedOnLanding = false; this.fallHurtMax = 40; this.fallHurtAmount = 0.0F;
/*     */   }
/*     */   
/*     */   private FallingBlockEntity(World world, double x, double y, double z, BlockState blockState) {
/*  78 */     this(EntityType.FALLING_BLOCK, world);
/*  79 */     this.blockState = blockState;
/*  80 */     this.intersectionChecked = true;
/*  81 */     setPosition(x, y, z);
/*  82 */     setVelocity(Vec3d.ZERO);
/*  83 */     this.lastX = x;
/*  84 */     this.lastY = y;
/*  85 */     this.lastZ = z;
/*  86 */     setFallingBlockPos(getBlockPos());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static FallingBlockEntity spawnFromBlock(World world, BlockPos pos, BlockState state) {
/*  95 */     FallingBlockEntity fallingBlockEntity = new FallingBlockEntity(world, pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D, state.contains((Property)Properties.WATERLOGGED) ? (BlockState)state.with((Property)Properties.WATERLOGGED, Boolean.valueOf(false)) : state);
/*     */     
/*  97 */     world.setBlockState(pos, state.getFluidState().getBlockState(), 3);
/*  98 */     world.spawnEntity(fallingBlockEntity);
/*  99 */     return fallingBlockEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isAttackable() {
/* 104 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 109 */     if (!isAlwaysInvulnerableTo(source)) {
/* 110 */       scheduleVelocityUpdate();
/*     */     }
/*     */     
/* 113 */     return false;
/*     */   }
/*     */   
/*     */   public void setFallingBlockPos(BlockPos pos) {
/* 117 */     this.dataTracker.set(BLOCK_POS, pos);
/*     */   }
/*     */   
/*     */   public BlockPos getFallingBlockPos() {
/* 121 */     return (BlockPos)this.dataTracker.get(BLOCK_POS);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Entity.MoveEffect getMoveEffect() {
/* 126 */     return Entity.MoveEffect.NONE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 131 */     builder.add(BLOCK_POS, BlockPos.ORIGIN);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canHit() {
/* 136 */     return !isRemoved();
/*     */   }
/*     */ 
/*     */   
/*     */   protected double getGravity() {
/* 141 */     return 0.04D;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 146 */     if (this.blockState.isAir()) {
/* 147 */       discard(); return;
/*     */     } 
/* 149 */     Block block = this.blockState.getBlock();
/* 150 */     this.timeFalling++;
/* 151 */     applyGravity();
/* 152 */     move(MovementType.SELF, getVelocity());
/* 153 */     tickBlockCollision();
/* 154 */     tickPortalTeleportation();
/* 155 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (isAlive() || this.shouldDupe) {
/* 156 */         BlockPos blockPos = getBlockPos();
/* 157 */         boolean bl = this.blockState.getBlock() instanceof net.minecraft.block.ConcretePowderBlock;
/* 158 */         boolean bl2 = (bl && getWorld().getFluidState(blockPos).isIn(FluidTags.WATER));
/* 159 */         double d = getVelocity().lengthSquared();
/* 160 */         if (bl && d > 1.0D) {
/* 161 */           BlockHitResult blockHitResult = getWorld().raycast(new RaycastContext(new Vec3d(this.lastX, this.lastY, this.lastZ), getPos(), RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.SOURCE_ONLY, this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 167 */           if (blockHitResult.getType() != HitResult.Type.MISS && getWorld().getFluidState(blockHitResult.getBlockPos()).isIn(FluidTags.WATER)) {
/* 168 */             blockPos = blockHitResult.getBlockPos();
/* 169 */             bl2 = true;
/*     */           } 
/*     */         } 
/*     */         
/* 173 */         if (isOnGround() || bl2)
/*     */         
/*     */         { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 183 */           BlockState blockState = getWorld().getBlockState(blockPos);
/* 184 */           setVelocity(getVelocity().multiply(0.7D, -0.5D, 0.7D));
/* 185 */           if (!blockState.isOf(Blocks.MOVING_PISTON))
/* 186 */             if (!this.destroyedOnLanding) {
/* 187 */               boolean bl3 = blockState.canReplace((ItemPlacementContext)new AutomaticItemPlacementContext(getWorld(), blockPos, Direction.DOWN, ItemStack.EMPTY, Direction.UP));
/* 188 */               boolean bl4 = (FallingBlock.canFallThrough(getWorld().getBlockState(blockPos.down())) && (!bl || !bl2));
/* 189 */               boolean bl5 = (this.blockState.canPlaceAt((WorldView)getWorld(), blockPos) && !bl4);
/* 190 */               if (bl3 && bl5) {
/* 191 */                 if (this.blockState.contains((Property)Properties.WATERLOGGED) && getWorld().getFluidState(blockPos).getFluid() == Fluids.WATER) {
/* 192 */                   this.blockState = (BlockState)this.blockState.with((Property)Properties.WATERLOGGED, Boolean.valueOf(true));
/*     */                 }
/*     */                 
/* 195 */                 if (getWorld().setBlockState(blockPos, this.blockState, 3)) {
/* 196 */                   (((ServerWorld)getWorld()).getChunkManager()).chunkLoadingManager.sendToOtherNearbyPlayers(this, (Packet)new BlockUpdateS2CPacket(blockPos, getWorld().getBlockState(blockPos)));
/*     */ 
/*     */ 
/*     */                   
/* 200 */                   discard();
/* 201 */                   if (block instanceof Falling) {
/* 202 */                     ((Falling)block).onLanding(getWorld(), blockPos, this.blockState, blockState, this);
/*     */                   }
/*     */                   
/* 205 */                   if (this.blockEntityData != null && this.blockState.hasBlockEntity()) {
/* 206 */                     BlockEntity blockEntity = getWorld().getBlockEntity(blockPos);
/* 207 */                     if (blockEntity != null) { try {
/* 208 */                         ErrorReporter.Logging logging = new ErrorReporter.Logging(blockEntity.getReporterContext(), LOGGER); 
/* 209 */                         try { DynamicRegistryManager dynamicRegistryManager = getWorld().getRegistryManager();
/* 210 */                           NbtWriteView nbtWriteView = NbtWriteView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)dynamicRegistryManager);
/* 211 */                           blockEntity.writeDataWithoutId((WriteView)nbtWriteView);
/* 212 */                           NbtCompound nbtCompound = nbtWriteView.getNbt();
/* 213 */                           this.blockEntityData.forEach((string, nbtElement) -> nbtCompound.put(string, nbtElement.copy()));
/* 214 */                           blockEntity.read(NbtReadView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)dynamicRegistryManager, nbtCompound)); logging.close(); } catch (Throwable throwable) { try { logging.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; } 
/* 215 */                       } catch (Exception exception) {
/* 216 */                         LOGGER.error("Failed to load block entity from falling block", exception);
/*     */                       } 
/*     */                       
/* 219 */                       blockEntity.markDirty(); }
/*     */                   
/*     */                   } 
/* 222 */                 } else if (this.dropItem && serverWorld.getGameRules().getBoolean(GameRules.DO_ENTITY_DROPS)) {
/* 223 */                   discard();
/* 224 */                   onDestroyedOnLanding(block, blockPos);
/* 225 */                   dropItem(serverWorld, (ItemConvertible)block);
/*     */                 } 
/*     */               } else {
/* 228 */                 discard();
/* 229 */                 if (this.dropItem && serverWorld.getGameRules().getBoolean(GameRules.DO_ENTITY_DROPS)) {
/* 230 */                   onDestroyedOnLanding(block, blockPos);
/* 231 */                   dropItem(serverWorld, (ItemConvertible)block);
/*     */                 } 
/*     */               } 
/*     */             } else {
/* 235 */               discard();
/* 236 */               onDestroyedOnLanding(block, blockPos);
/*     */             }   }
/*     */         else if ((this.timeFalling > 100 && (blockPos.getY() <= getWorld().getBottomY() || blockPos.getY() > getWorld().getTopYInclusive())) || this.timeFalling > 600) { if (this.dropItem && serverWorld.getGameRules().getBoolean(GameRules.DO_ENTITY_DROPS))
/*     */             dropItem(serverWorld, (ItemConvertible)block);  discard(); }
/*     */       
/*     */       }  }
/* 242 */      setVelocity(getVelocity().multiply(0.98D));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onDestroyedOnLanding(Block block, BlockPos pos) {
/* 247 */     if (block instanceof Falling) {
/* 248 */       ((Falling)block).onDestroyedOnLanding(getWorld(), pos, this);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) {
/* 254 */     if (!this.hurtEntities) {
/* 255 */       return false;
/*     */     }
/* 257 */     int i = MathHelper.ceil(fallDistance - 1.0D);
/* 258 */     if (i < 0) {
/* 259 */       return false;
/*     */     }
/* 261 */     Predicate<Entity> predicate = EntityPredicates.EXCEPT_CREATIVE_OR_SPECTATOR.and(EntityPredicates.VALID_LIVING_ENTITY);
/* 262 */     Block block = this.blockState.getBlock(); Falling falling = (Falling)block;
/*     */     
/* 264 */     DamageSource damageSource2 = (block instanceof Falling) ? falling.getDamageSource(this) : getDamageSources().fallingBlock(this);
/* 265 */     float f = Math.min(MathHelper.floor(i * this.fallHurtAmount), this.fallHurtMax);
/* 266 */     getWorld().getOtherEntities(this, getBoundingBox(), predicate).forEach(entity -> entity.serverDamage(damageSource, f));
/* 267 */     boolean bl = this.blockState.isIn(BlockTags.ANVIL);
/* 268 */     if (bl && f > 0.0F && this.random.nextFloat() < 0.05F + i * 0.05F) {
/* 269 */       BlockState blockState = AnvilBlock.getLandingState(this.blockState);
/* 270 */       if (blockState == null) {
/* 271 */         this.destroyedOnLanding = true;
/*     */       } else {
/* 273 */         this.blockState = blockState;
/*     */       } 
/*     */     } 
/*     */     
/* 277 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 284 */     view.put("BlockState", BlockState.CODEC, this.blockState);
/* 285 */     view.putInt("Time", this.timeFalling);
/* 286 */     view.putBoolean("DropItem", this.dropItem);
/* 287 */     view.putBoolean("HurtEntities", this.hurtEntities);
/* 288 */     view.putFloat("FallHurtAmount", this.fallHurtAmount);
/* 289 */     view.putInt("FallHurtMax", this.fallHurtMax);
/* 290 */     if (this.blockEntityData != null) {
/* 291 */       view.put("TileEntityData", NbtCompound.CODEC, this.blockEntityData);
/*     */     }
/*     */     
/* 294 */     view.putBoolean("CancelDrop", this.destroyedOnLanding);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 299 */     this.blockState = view.read("BlockState", BlockState.CODEC).orElse(DEFAULT_BLOCK_STATE);
/* 300 */     this.timeFalling = view.getInt("Time", 0);
/* 301 */     boolean bl = this.blockState.isIn(BlockTags.ANVIL);
/* 302 */     this.hurtEntities = view.getBoolean("HurtEntities", bl);
/* 303 */     this.fallHurtAmount = view.getFloat("FallHurtAmount", 0.0F);
/* 304 */     this.fallHurtMax = view.getInt("FallHurtMax", 40);
/* 305 */     this.dropItem = view.getBoolean("DropItem", true);
/* 306 */     this.blockEntityData = view.read("TileEntityData", NbtCompound.CODEC).orElse(null);
/* 307 */     this.destroyedOnLanding = view.getBoolean("CancelDrop", false);
/*     */   }
/*     */   
/*     */   public void setHurtEntities(float fallHurtAmount, int fallHurtMax) {
/* 311 */     this.hurtEntities = true;
/* 312 */     this.fallHurtAmount = fallHurtAmount;
/* 313 */     this.fallHurtMax = fallHurtMax;
/*     */   }
/*     */   
/*     */   public void setDestroyedOnLanding() {
/* 317 */     this.destroyedOnLanding = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean doesRenderOnFire() {
/* 322 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void populateCrashReport(CrashReportSection section) {
/* 327 */     super.populateCrashReport(section);
/* 328 */     section.add("Immitating BlockState", this.blockState.toString());
/*     */   }
/*     */   
/*     */   public BlockState getBlockState() {
/* 332 */     return this.blockState;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Text getDefaultName() {
/* 337 */     return (Text)Text.translatable("entity.minecraft.falling_block_type", new Object[] { this.blockState.getBlock().getName() });
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) {
/* 342 */     return (Packet<ClientPlayPacketListener>)new EntitySpawnS2CPacket(this, entityTrackerEntry, Block.getRawIdFromState(getBlockState()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onSpawnPacket(EntitySpawnS2CPacket packet) {
/* 347 */     super.onSpawnPacket(packet);
/* 348 */     this.blockState = Block.getStateFromRawId(packet.getEntityData());
/* 349 */     this.intersectionChecked = true;
/* 350 */     double d = packet.getX();
/* 351 */     double e = packet.getY();
/* 352 */     double f = packet.getZ();
/* 353 */     setPosition(d, e, f);
/* 354 */     setFallingBlockPos(getBlockPos());
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Entity teleportTo(TeleportTarget teleportTarget) {
/* 360 */     RegistryKey<World> registryKey = teleportTarget.world().getRegistryKey();
/* 361 */     RegistryKey<World> registryKey2 = getWorld().getRegistryKey();
/* 362 */     boolean bl = ((registryKey2 == World.END || registryKey == World.END) && registryKey2 != registryKey);
/* 363 */     Entity entity = super.teleportTo(teleportTarget);
/* 364 */     this.shouldDupe = (entity != null && bl);
/* 365 */     return entity;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\FallingBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */