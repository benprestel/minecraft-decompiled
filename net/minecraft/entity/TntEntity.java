/*     */ package net.minecraft.entity;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.TeleportTarget;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.entity.EntityQueriable;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ import net.minecraft.world.explosion.ExplosionBehavior;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class TntEntity extends Entity implements Ownable {
/*     */   private static final TrackedData<Integer> FUSE = DataTracker.registerData(TntEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final TrackedData<BlockState> BLOCK_STATE = DataTracker.registerData(TntEntity.class, TrackedDataHandlerRegistry.BLOCK_STATE);
/*     */   private static final short DEFAULT_FUSE = 80;
/*     */   private static final float DEFAULT_EXPLOSION_POWER = 4.0F;
/*     */   private static final BlockState DEFAULT_BLOCK_STATE = Blocks.TNT.getDefaultState();
/*     */   private static final String BLOCK_STATE_NBT_KEY = "block_state";
/*     */   public static final String FUSE_NBT_KEY = "fuse";
/*     */   private static final String EXPLOSION_POWER_NBT_KEY = "explosion_power";
/*     */   
/*     */   private static final ExplosionBehavior TELEPORTED_EXPLOSION_BEHAVIOR = new ExplosionBehavior() {
/*     */       public boolean canDestroyBlock(Explosion explosion, BlockView world, BlockPos pos, BlockState state, float power) {
/*  37 */         return state.isOf(Blocks.NETHER_PORTAL) ? false : super.canDestroyBlock(explosion, world, pos, state, power);
/*     */       }
/*     */ 
/*     */       
/*     */       public Optional<Float> getBlastResistance(Explosion explosion, BlockView world, BlockPos pos, BlockState blockState, FluidState fluidState) {
/*  42 */         return blockState.isOf(Blocks.NETHER_PORTAL) ? Optional.empty() : super.getBlastResistance(explosion, world, pos, blockState, fluidState);
/*     */       }
/*     */     };
/*     */   @Nullable
/*     */   private LazyEntityReference<LivingEntity> causingEntity;
/*     */   private boolean teleported;
/*     */   private float explosionPower;
/*     */   
/*     */   public TntEntity(EntityType<? extends TntEntity> entityType, World world) {
/*  51 */     super(entityType, world); this.explosionPower = 4.0F;
/*  52 */     this.intersectionChecked = true;
/*     */   }
/*     */   
/*     */   public TntEntity(World world, double x, double y, double z, @Nullable LivingEntity igniter) {
/*  56 */     this(EntityType.TNT, world);
/*  57 */     setPosition(x, y, z);
/*  58 */     double d = world.random.nextDouble() * 6.2831854820251465D;
/*  59 */     setVelocity(-Math.sin(d) * 0.02D, 0.20000000298023224D, -Math.cos(d) * 0.02D);
/*  60 */     setFuse(80);
/*  61 */     this.lastX = x;
/*  62 */     this.lastY = y;
/*  63 */     this.lastZ = z;
/*  64 */     this.causingEntity = (igniter != null) ? new LazyEntityReference<>(igniter) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  69 */     builder.add(FUSE, Integer.valueOf(80));
/*  70 */     builder.add(BLOCK_STATE, DEFAULT_BLOCK_STATE);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Entity.MoveEffect getMoveEffect() {
/*  75 */     return Entity.MoveEffect.NONE;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canHit() {
/*  80 */     return !isRemoved();
/*     */   }
/*     */ 
/*     */   
/*     */   protected double getGravity() {
/*  85 */     return 0.04D;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  90 */     tickPortalTeleportation();
/*  91 */     applyGravity();
/*  92 */     move(MovementType.SELF, getVelocity());
/*  93 */     tickBlockCollision();
/*  94 */     setVelocity(getVelocity().multiply(0.98D));
/*  95 */     if (isOnGround()) {
/*  96 */       setVelocity(getVelocity().multiply(0.7D, -0.5D, 0.7D));
/*     */     }
/*     */     
/*  99 */     int i = getFuse() - 1;
/* 100 */     setFuse(i);
/* 101 */     if (i <= 0) {
/* 102 */       discard();
/* 103 */       if (!(getWorld()).isClient) {
/* 104 */         explode();
/*     */       }
/*     */     } else {
/* 107 */       updateWaterState();
/* 108 */       if ((getWorld()).isClient) {
/* 109 */         getWorld().addParticleClient((ParticleEffect)ParticleTypes.SMOKE, getX(), getY() + 0.5D, getZ(), 0.0D, 0.0D, 0.0D);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private void explode() {
/* 115 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (serverWorld.getGameRules().getBoolean(GameRules.TNT_EXPLODES)) {
/* 116 */         getWorld().createExplosion(this, Explosion.createDamageSource(getWorld(), this), this.teleported ? TELEPORTED_EXPLOSION_BEHAVIOR : null, getX(), getBodyY(0.0625D), getZ(), this.explosionPower, false, World.ExplosionSourceType.TNT);
/*     */       } }
/*     */   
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
/*     */   protected void writeCustomData(WriteView view) {
/* 133 */     view.putShort("fuse", (short)getFuse());
/* 134 */     view.put("block_state", BlockState.CODEC, getBlockState());
/* 135 */     if (this.explosionPower != 4.0F) {
/* 136 */       view.putFloat("explosion_power", this.explosionPower);
/*     */     }
/*     */     
/* 139 */     LazyEntityReference.writeData(this.causingEntity, view, "owner");
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 144 */     setFuse(view.getShort("fuse", (short)80));
/* 145 */     setBlockState(view.read("block_state", BlockState.CODEC).orElse(DEFAULT_BLOCK_STATE));
/* 146 */     this.explosionPower = MathHelper.clamp(view.getFloat("explosion_power", 4.0F), 0.0F, 128.0F);
/* 147 */     this.causingEntity = LazyEntityReference.fromData(view, "owner");
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getOwner() {
/* 152 */     return LazyEntityReference.<LivingEntity>resolve(this.causingEntity, (EntityQueriable<? super LivingEntity>)getWorld(), LivingEntity.class);
/*     */   }
/*     */ 
/*     */   
/*     */   public void copyFrom(Entity original) {
/* 157 */     super.copyFrom(original);
/* 158 */     if (original instanceof TntEntity) { TntEntity tntEntity = (TntEntity)original;
/* 159 */       this.causingEntity = tntEntity.causingEntity; }
/*     */   
/*     */   }
/*     */   
/*     */   public void setFuse(int fuse) {
/* 164 */     this.dataTracker.set(FUSE, Integer.valueOf(fuse));
/*     */   }
/*     */   
/*     */   public int getFuse() {
/* 168 */     return ((Integer)this.dataTracker.get(FUSE)).intValue();
/*     */   }
/*     */   
/*     */   public void setBlockState(BlockState state) {
/* 172 */     this.dataTracker.set(BLOCK_STATE, state);
/*     */   }
/*     */   
/*     */   public BlockState getBlockState() {
/* 176 */     return (BlockState)this.dataTracker.get(BLOCK_STATE);
/*     */   }
/*     */   
/*     */   private void setTeleported(boolean teleported) {
/* 180 */     this.teleported = teleported;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Entity teleportTo(TeleportTarget teleportTarget) {
/* 186 */     Entity entity = super.teleportTo(teleportTarget);
/* 187 */     if (entity instanceof TntEntity) { TntEntity tntEntity = (TntEntity)entity;
/* 188 */       tntEntity.setTeleported(true); }
/*     */ 
/*     */     
/* 191 */     return entity;
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 196 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\TntEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */