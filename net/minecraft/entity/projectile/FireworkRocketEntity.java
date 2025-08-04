/*     */ package net.minecraft.entity.projectile;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.doubles.DoubleDoubleImmutablePair;
/*     */ import java.util.List;
/*     */ import java.util.OptionalInt;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.FireworkExplosionComponent;
/*     */ import net.minecraft.component.type.FireworksComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.FlyingItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.hit.EntityHitResult;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.RaycastContext;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class FireworkRocketEntity
/*     */   extends ProjectileEntity
/*     */   implements FlyingItemEntity
/*     */ {
/*     */   private static final TrackedData<ItemStack> ITEM = DataTracker.registerData(FireworkRocketEntity.class, TrackedDataHandlerRegistry.ITEM_STACK);
/*     */   private static final TrackedData<OptionalInt> SHOOTER_ENTITY_ID = DataTracker.registerData(FireworkRocketEntity.class, TrackedDataHandlerRegistry.OPTIONAL_INT);
/*     */   private static final TrackedData<Boolean> SHOT_AT_ANGLE = DataTracker.registerData(FireworkRocketEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final int DEFAULT_LIFE = 0;
/*     */   
/*     */   public FireworkRocketEntity(EntityType<? extends FireworkRocketEntity> entityType, World world) {
/*  51 */     super((EntityType)entityType, world); this.life = 0; this.lifeTime = 0;
/*     */   } private static final int DEFAULT_LIFE_TIME = 0; private static final boolean DEFAULT_SHOT_AT_ANGLE = false; private int life; private int lifeTime; @Nullable
/*     */   private LivingEntity shooter;
/*     */   public FireworkRocketEntity(World world, double x, double y, double z, ItemStack stack) {
/*  55 */     super(EntityType.FIREWORK_ROCKET, world); this.life = 0; this.lifeTime = 0;
/*  56 */     this.life = 0;
/*  57 */     setPosition(x, y, z);
/*  58 */     this.dataTracker.set(ITEM, stack.copy());
/*  59 */     int i = 1;
/*  60 */     FireworksComponent fireworksComponent = (FireworksComponent)stack.get(DataComponentTypes.FIREWORKS);
/*  61 */     if (fireworksComponent != null) {
/*  62 */       i += fireworksComponent.flightDuration();
/*     */     }
/*     */     
/*  65 */     setVelocity(this.random.nextTriangular(0.0D, 0.002297D), 0.05D, this.random.nextTriangular(0.0D, 0.002297D));
/*  66 */     this.lifeTime = 10 * i + this.random.nextInt(6) + this.random.nextInt(7);
/*     */   }
/*     */   
/*     */   public FireworkRocketEntity(World world, @Nullable Entity entity, double x, double y, double z, ItemStack stack) {
/*  70 */     this(world, x, y, z, stack);
/*  71 */     setOwner(entity);
/*     */   }
/*     */   
/*     */   public FireworkRocketEntity(World world, ItemStack stack, LivingEntity shooter) {
/*  75 */     this(world, (Entity)shooter, shooter.getX(), shooter.getY(), shooter.getZ(), stack);
/*  76 */     this.dataTracker.set(SHOOTER_ENTITY_ID, OptionalInt.of(shooter.getId()));
/*  77 */     this.shooter = shooter;
/*     */   }
/*     */   
/*     */   public FireworkRocketEntity(World world, ItemStack stack, double x, double y, double z, boolean shotAtAngle) {
/*  81 */     this(world, x, y, z, stack);
/*  82 */     this.dataTracker.set(SHOT_AT_ANGLE, Boolean.valueOf(shotAtAngle));
/*     */   }
/*     */   
/*     */   public FireworkRocketEntity(World world, ItemStack stack, Entity entity, double x, double y, double z, boolean shotAtAngle) {
/*  86 */     this(world, stack, x, y, z, shotAtAngle);
/*  87 */     setOwner(entity);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  92 */     builder.add(ITEM, getDefaultStack());
/*  93 */     builder.add(SHOOTER_ENTITY_ID, OptionalInt.empty());
/*  94 */     builder.add(SHOT_AT_ANGLE, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRender(double distance) {
/*  99 */     return (distance < 4096.0D && !wasShotByEntity());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRender(double cameraX, double cameraY, double cameraZ) {
/* 104 */     return (super.shouldRender(cameraX, cameraY, cameraZ) && !wasShotByEntity());
/*     */   }
/*     */   
/*     */   public void tick() {
/*     */     HitResult hitResult;
/* 109 */     super.tick();
/*     */     
/* 111 */     if (wasShotByEntity()) {
/* 112 */       if (this.shooter == null) {
/* 113 */         ((OptionalInt)this.dataTracker.get(SHOOTER_ENTITY_ID)).ifPresent(id -> {
/*     */               Entity entity = getWorld().getEntityById(id);
/*     */               
/*     */               if (entity instanceof LivingEntity) {
/*     */                 this.shooter = (LivingEntity)entity;
/*     */               }
/*     */             });
/*     */       }
/* 121 */       if (this.shooter != null) {
/*     */         Vec3d vec3d3;
/* 123 */         if (this.shooter.isGliding()) {
/* 124 */           Vec3d vec3d = this.shooter.getRotationVector();
/* 125 */           double d = 1.5D;
/* 126 */           double e = 0.1D;
/* 127 */           Vec3d vec3d2 = this.shooter.getVelocity();
/* 128 */           this.shooter.setVelocity(vec3d2.add(vec3d.x * 0.1D + (vec3d.x * 1.5D - vec3d2.x) * 0.5D, vec3d.y * 0.1D + (vec3d.y * 1.5D - vec3d2.y) * 0.5D, vec3d.z * 0.1D + (vec3d.z * 1.5D - vec3d2.z) * 0.5D));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 134 */           vec3d3 = this.shooter.getHandPosOffset(Items.FIREWORK_ROCKET);
/*     */         } else {
/* 136 */           vec3d3 = Vec3d.ZERO;
/*     */         } 
/*     */         
/* 139 */         setPosition(this.shooter.getX() + vec3d3.x, this.shooter.getY() + vec3d3.y, this.shooter.getZ() + vec3d3.z);
/* 140 */         setVelocity(this.shooter.getVelocity());
/*     */       } 
/*     */       
/* 143 */       hitResult = ProjectileUtil.getCollision(this, this::canHit);
/*     */     } else {
/* 145 */       if (!wasShotAtAngle()) {
/* 146 */         double f = this.horizontalCollision ? 1.0D : 1.15D;
/* 147 */         setVelocity(getVelocity().multiply(f, 1.0D, f).add(0.0D, 0.04D, 0.0D));
/*     */       } 
/*     */       
/* 150 */       Vec3d vec3d3 = getVelocity();
/* 151 */       hitResult = ProjectileUtil.getCollision(this, this::canHit);
/* 152 */       move(MovementType.SELF, vec3d3);
/* 153 */       tickBlockCollision();
/* 154 */       setVelocity(vec3d3);
/*     */     } 
/*     */     
/* 157 */     if (!this.noClip && isAlive() && hitResult.getType() != HitResult.Type.MISS) {
/* 158 */       hitOrDeflect(hitResult);
/* 159 */       this.velocityDirty = true;
/*     */     } 
/*     */     
/* 162 */     updateRotation();
/* 163 */     if (this.life == 0 && !isSilent()) {
/* 164 */       getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_FIREWORK_ROCKET_LAUNCH, SoundCategory.AMBIENT, 3.0F, 1.0F);
/*     */     }
/*     */     
/* 167 */     this.life++;
/* 168 */     if ((getWorld()).isClient && this.life % 2 < 2) {
/* 169 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.FIREWORK, getX(), getY(), getZ(), this.random.nextGaussian() * 0.05D, -(getVelocity()).y * 0.5D, this.random.nextGaussian() * 0.05D);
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
/* 181 */     if (this.life > this.lifeTime) { World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 182 */         explodeAndRemove(serverWorld); }
/*     */        }
/*     */   
/*     */   }
/*     */   private void explodeAndRemove(ServerWorld world) {
/* 187 */     world.sendEntityStatus(this, (byte)17);
/* 188 */     emitGameEvent((RegistryEntry)GameEvent.EXPLODE, getOwner());
/* 189 */     explode(world);
/* 190 */     discard();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityHit(EntityHitResult entityHitResult) {
/* 195 */     super.onEntityHit(entityHitResult);
/* 196 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 197 */       explodeAndRemove(serverWorld); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockHit(BlockHitResult blockHitResult) {
/* 203 */     BlockPos blockPos = new BlockPos((Vec3i)blockHitResult.getBlockPos());
/* 204 */     getWorld().getBlockState(blockPos).onEntityCollision(getWorld(), blockPos, this, EntityCollisionHandler.DUMMY);
/* 205 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (hasExplosionEffects()) {
/* 206 */         explodeAndRemove(serverWorld);
/*     */       } }
/*     */     
/* 209 */     super.onBlockHit(blockHitResult);
/*     */   }
/*     */   
/*     */   private boolean hasExplosionEffects() {
/* 213 */     return !getExplosions().isEmpty();
/*     */   }
/*     */   
/*     */   private void explode(ServerWorld world) {
/* 217 */     float f = 0.0F;
/* 218 */     List<FireworkExplosionComponent> list = getExplosions();
/* 219 */     if (!list.isEmpty()) {
/* 220 */       f = 5.0F + (list.size() * 2);
/*     */     }
/*     */     
/* 223 */     if (f > 0.0F) {
/* 224 */       if (this.shooter != null) {
/* 225 */         this.shooter.damage(world, getDamageSources().fireworks(this, getOwner()), 5.0F + (list.size() * 2));
/*     */       }
/*     */       
/* 228 */       double d = 5.0D;
/* 229 */       Vec3d vec3d = getPos();
/*     */       
/* 231 */       List<LivingEntity> list2 = getWorld().getNonSpectatingEntities(LivingEntity.class, getBoundingBox().expand(5.0D)); for (LivingEntity livingEntity : list2) {
/* 232 */         if (livingEntity == this.shooter || squaredDistanceTo((Entity)livingEntity) > 25.0D)
/* 233 */           continue;  boolean bl = false;
/*     */         
/* 235 */         for (int i = 0; i < 2; i++) {
/* 236 */           Vec3d vec3d2 = new Vec3d(livingEntity.getX(), livingEntity.getBodyY(0.5D * i), livingEntity.getZ());
/* 237 */           BlockHitResult blockHitResult = getWorld().raycast(new RaycastContext(vec3d, vec3d2, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, this));
/*     */           
/* 239 */           if (blockHitResult.getType() == HitResult.Type.MISS) {
/* 240 */             bl = true;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 245 */         if (bl) {
/* 246 */           float g = f * (float)Math.sqrt((5.0D - distanceTo((Entity)livingEntity)) / 5.0D);
/* 247 */           livingEntity.damage(world, getDamageSources().fireworks(this, getOwner()), g);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean wasShotByEntity() {
/* 255 */     return ((OptionalInt)this.dataTracker.get(SHOOTER_ENTITY_ID)).isPresent();
/*     */   }
/*     */   
/*     */   public boolean wasShotAtAngle() {
/* 259 */     return ((Boolean)this.dataTracker.get(SHOT_AT_ANGLE)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 264 */     if (status == 17 && (getWorld()).isClient) {
/* 265 */       Vec3d vec3d = getVelocity();
/* 266 */       getWorld().addFireworkParticle(getX(), getY(), getZ(), vec3d.x, vec3d.y, vec3d.z, getExplosions());
/*     */     } 
/*     */     
/* 269 */     super.handleStatus(status);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 274 */     super.writeCustomData(view);
/* 275 */     view.putInt("Life", this.life);
/* 276 */     view.putInt("LifeTime", this.lifeTime);
/* 277 */     view.put("FireworksItem", ItemStack.CODEC, getStack());
/* 278 */     view.putBoolean("ShotAtAngle", ((Boolean)this.dataTracker.get(SHOT_AT_ANGLE)).booleanValue());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 283 */     super.readCustomData(view);
/* 284 */     this.life = view.getInt("Life", 0);
/* 285 */     this.lifeTime = view.getInt("LifeTime", 0);
/* 286 */     this.dataTracker.set(ITEM, view.read("FireworksItem", ItemStack.CODEC).orElse(getDefaultStack()));
/* 287 */     this.dataTracker.set(SHOT_AT_ANGLE, Boolean.valueOf(view.getBoolean("ShotAtAngle", false)));
/*     */   }
/*     */   
/*     */   private List<FireworkExplosionComponent> getExplosions() {
/* 291 */     ItemStack itemStack = (ItemStack)this.dataTracker.get(ITEM);
/* 292 */     FireworksComponent fireworksComponent = (FireworksComponent)itemStack.get(DataComponentTypes.FIREWORKS);
/* 293 */     return (fireworksComponent != null) ? fireworksComponent.explosions() : List.<FireworkExplosionComponent>of();
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getStack() {
/* 298 */     return (ItemStack)this.dataTracker.get(ITEM);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isAttackable() {
/* 303 */     return false;
/*     */   }
/*     */   
/*     */   private static ItemStack getDefaultStack() {
/* 307 */     return new ItemStack((ItemConvertible)Items.FIREWORK_ROCKET);
/*     */   }
/*     */ 
/*     */   
/*     */   public DoubleDoubleImmutablePair getKnockback(LivingEntity target, DamageSource source) {
/* 312 */     double d = (target.getPos()).x - (getPos()).x;
/* 313 */     double e = (target.getPos()).z - (getPos()).z;
/* 314 */     return DoubleDoubleImmutablePair.of(d, e);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\FireworkRocketEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */