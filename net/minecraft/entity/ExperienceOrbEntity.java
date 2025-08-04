/*     */ package net.minecraft.entity;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.component.EnchantmentEffectComponentTypes;
/*     */ import net.minecraft.enchantment.EnchantmentEffectContext;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.TypeFilter;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ExperienceOrbEntity extends Entity {
/*     */   protected static final TrackedData<Integer> VALUE = DataTracker.registerData(ExperienceOrbEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final int DESPAWN_AGE = 6000;
/*     */   private static final int EXPENSIVE_UPDATE_INTERVAL = 20;
/*     */   private static final int field_30057 = 8;
/*     */   private static final int MERGING_CHANCE_FRACTION = 40;
/*     */   private static final double field_30059 = 0.5D;
/*     */   private static final short DEFAULT_HEALTH = 5;
/*     */   private static final short DEFAULT_AGE = 0;
/*     */   private static final short DEFAULT_VALUE = 0;
/*     */   private static final int DEFAULT_COUNT = 1;
/*     */   private int orbAge;
/*     */   private int health;
/*     */   private int pickingCount;
/*     */   @Nullable
/*     */   private PlayerEntity target;
/*     */   private final PositionInterpolator interpolator;
/*     */   
/*     */   public ExperienceOrbEntity(World world, double x, double y, double z, int amount) {
/*  49 */     this(world, new Vec3d(x, y, z), Vec3d.ZERO, amount);
/*     */   }
/*     */   
/*     */   public ExperienceOrbEntity(World world, Vec3d pos, Vec3d velocity, int amount) {
/*  53 */     this(EntityType.EXPERIENCE_ORB, world);
/*  54 */     setPosition(pos);
/*  55 */     if (!world.isClient) {
/*  56 */       setYaw(this.random.nextFloat() * 360.0F);
/*  57 */       Vec3d vec3d = new Vec3d((this.random.nextDouble() * 0.2D - 0.1D) * 2.0D, this.random.nextDouble() * 0.2D * 2.0D, (this.random.nextDouble() * 0.2D - 0.1D) * 2.0D);
/*  58 */       if (velocity.lengthSquared() > 0.0D && velocity.dotProduct(vec3d) < 0.0D) {
/*  59 */         vec3d = vec3d.multiply(-1.0D);
/*     */       }
/*     */       
/*  62 */       double d = getBoundingBox().getAverageSideLength();
/*  63 */       setPosition(pos.add(velocity.normalize().multiply(d * 0.5D)));
/*  64 */       setVelocity(vec3d);
/*  65 */       if (!world.isSpaceEmpty(getBoundingBox())) {
/*  66 */         tryMoveToOpenSpace(d);
/*     */       }
/*     */     } 
/*     */     
/*  70 */     setValue(amount);
/*     */   }
/*     */   
/*     */   public ExperienceOrbEntity(EntityType<? extends ExperienceOrbEntity> entityType, World world) {
/*  74 */     super(entityType, world); this.orbAge = 0; this.health = 5; this.pickingCount = 1; this.interpolator = new PositionInterpolator(this);
/*     */   }
/*     */   
/*     */   protected void tryMoveToOpenSpace(double boundingBoxLength) {
/*  78 */     Vec3d vec3d = getPos().add(0.0D, getHeight() / 2.0D, 0.0D);
/*  79 */     VoxelShape voxelShape = VoxelShapes.cuboid(Box.of(vec3d, boundingBoxLength, boundingBoxLength, boundingBoxLength));
/*  80 */     getWorld().findClosestCollision(this, voxelShape, vec3d, getWidth(), getHeight(), getWidth())
/*     */       
/*  82 */       .ifPresent(pos -> setPosition(pos.add(0.0D, -getHeight() / 2.0D, 0.0D)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected Entity.MoveEffect getMoveEffect() {
/*  87 */     return Entity.MoveEffect.NONE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  92 */     builder.add(VALUE, Integer.valueOf(0));
/*     */   }
/*     */ 
/*     */   
/*     */   protected double getGravity() {
/*  97 */     return 0.03D;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 102 */     this.interpolator.tick();
/* 103 */     if (this.firstUpdate && (getWorld()).isClient) {
/* 104 */       this.firstUpdate = false; return;
/*     */     } 
/* 106 */     super.tick();
/* 107 */     boolean bl = !getWorld().isSpaceEmpty(getBoundingBox());
/* 108 */     if (isSubmergedIn(FluidTags.WATER)) {
/* 109 */       applyWaterMovement();
/* 110 */     } else if (!bl) {
/* 111 */       applyGravity();
/*     */     } 
/*     */     
/* 114 */     if (getWorld().getFluidState(getBlockPos()).isIn(FluidTags.LAVA)) {
/* 115 */       setVelocity(((this.random.nextFloat() - this.random.nextFloat()) * 0.2F), 0.20000000298023224D, ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F));
/*     */     }
/*     */     
/* 118 */     if (this.age % 20 == 1) {
/* 119 */       expensiveUpdate();
/*     */     }
/*     */     
/* 122 */     moveTowardsPlayer();
/* 123 */     if (this.target == null && !(getWorld()).isClient && bl) {
/* 124 */       boolean bl2 = !getWorld().isSpaceEmpty(getBoundingBox().offset(getVelocity()));
/* 125 */       if (bl2) {
/* 126 */         pushOutOfBlocks(getX(), ((getBoundingBox()).minY + (getBoundingBox()).maxY) / 2.0D, getZ());
/* 127 */         this.velocityDirty = true;
/*     */       } 
/*     */     } 
/*     */     
/* 131 */     double d = (getVelocity()).y;
/* 132 */     move(MovementType.SELF, getVelocity());
/* 133 */     tickBlockCollision();
/* 134 */     float f = 0.98F;
/* 135 */     if (isOnGround()) {
/* 136 */       f = getWorld().getBlockState(getVelocityAffectingPos()).getBlock().getSlipperiness() * 0.98F;
/*     */     }
/*     */     
/* 139 */     setVelocity(getVelocity().multiply(f));
/* 140 */     if (this.groundCollision && d < -getFinalGravity()) {
/* 141 */       setVelocity(new Vec3d((getVelocity()).x, -d * 0.4D, (getVelocity()).z));
/*     */     }
/*     */     
/* 144 */     this.orbAge++;
/* 145 */     if (this.orbAge >= 6000) {
/* 146 */       discard();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void moveTowardsPlayer() {
/* 152 */     if (this.target == null || this.target.isSpectator() || this.target.squaredDistanceTo(this) > 64.0D) {
/* 153 */       PlayerEntity playerEntity = getWorld().getClosestPlayer(this, 8.0D);
/* 154 */       if (playerEntity != null && !playerEntity.isSpectator() && !playerEntity.isDead()) {
/* 155 */         this.target = playerEntity;
/*     */       } else {
/* 157 */         this.target = null;
/*     */       } 
/*     */     } 
/*     */     
/* 161 */     if (this.target != null) {
/*     */       
/* 163 */       Vec3d vec3d = new Vec3d(this.target.getX() - getX(), this.target.getY() + this.target.getStandingEyeHeight() / 2.0D - getY(), this.target.getZ() - getZ());
/*     */       
/* 165 */       double d = vec3d.lengthSquared();
/* 166 */       double e = 1.0D - Math.sqrt(d) / 8.0D;
/* 167 */       setVelocity(getVelocity().add(vec3d.normalize().multiply(e * e * 0.1D)));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockPos getVelocityAffectingPos() {
/* 173 */     return getPosWithYOffset(0.999999F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void expensiveUpdate() {
/* 184 */     if (getWorld() instanceof ServerWorld) {
/* 185 */       List<ExperienceOrbEntity> list = getWorld().getEntitiesByType(TypeFilter.instanceOf(ExperienceOrbEntity.class), getBoundingBox().expand(0.5D), this::isMergeable);
/* 186 */       for (ExperienceOrbEntity experienceOrbEntity : list) {
/* 187 */         merge(experienceOrbEntity);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void spawn(ServerWorld world, Vec3d pos, int amount) {
/* 193 */     spawn(world, pos, Vec3d.ZERO, amount);
/*     */   }
/*     */   
/*     */   public static void spawn(ServerWorld world, Vec3d pos, Vec3d velocity, int amount) {
/* 197 */     while (amount > 0) {
/* 198 */       int i = roundToOrbSize(amount);
/* 199 */       amount -= i;
/* 200 */       if (!wasMergedIntoExistingOrb(world, pos, i)) {
/* 201 */         world.spawnEntity(new ExperienceOrbEntity((World)world, pos, velocity, i));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean wasMergedIntoExistingOrb(ServerWorld world, Vec3d pos, int amount) {
/* 207 */     Box box = Box.of(pos, 1.0D, 1.0D, 1.0D);
/* 208 */     int i = world.getRandom().nextInt(40);
/* 209 */     List<ExperienceOrbEntity> list = world.getEntitiesByType(TypeFilter.instanceOf(ExperienceOrbEntity.class), box, orb -> isMergeable(orb, i, j));
/* 210 */     if (!list.isEmpty()) {
/* 211 */       ExperienceOrbEntity experienceOrbEntity = list.get(0);
/* 212 */       experienceOrbEntity.pickingCount++;
/* 213 */       experienceOrbEntity.orbAge = 0;
/* 214 */       return true;
/*     */     } 
/* 216 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isMergeable(ExperienceOrbEntity other) {
/* 221 */     return (other != this && isMergeable(other, getId(), getValue()));
/*     */   }
/*     */   
/*     */   private static boolean isMergeable(ExperienceOrbEntity orb, int seed, int amount) {
/* 225 */     return (!orb.isRemoved() && (orb.getId() - seed) % 40 == 0 && orb.getValue() == amount);
/*     */   }
/*     */   
/*     */   private void merge(ExperienceOrbEntity other) {
/* 229 */     this.pickingCount += other.pickingCount;
/* 230 */     this.orbAge = Math.min(this.orbAge, other.orbAge);
/* 231 */     other.discard();
/*     */   }
/*     */   
/*     */   private void applyWaterMovement() {
/* 235 */     Vec3d vec3d = getVelocity();
/* 236 */     setVelocity(vec3d.x * 0.9900000095367432D, Math.min(vec3d.y + 5.000000237487257E-4D, 0.05999999865889549D), vec3d.z * 0.9900000095367432D);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onSwimmingStart() {}
/*     */ 
/*     */   
/*     */   public final boolean clientDamage(DamageSource source) {
/* 245 */     return !isAlwaysInvulnerableTo(source);
/*     */   }
/*     */ 
/*     */   
/*     */   public final boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 250 */     if (isAlwaysInvulnerableTo(source)) {
/* 251 */       return false;
/*     */     }
/* 253 */     scheduleVelocityUpdate();
/* 254 */     this.health = (int)(this.health - amount);
/* 255 */     if (this.health <= 0) {
/* 256 */       discard();
/*     */     }
/*     */     
/* 259 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 265 */     view.putShort("Health", (short)this.health);
/* 266 */     view.putShort("Age", (short)this.orbAge);
/* 267 */     view.putShort("Value", (short)getValue());
/* 268 */     view.putInt("Count", this.pickingCount);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 273 */     this.health = view.getShort("Health", (short)5);
/* 274 */     this.orbAge = view.getShort("Age", (short)0);
/* 275 */     setValue(view.getShort("Value", (short)0));
/* 276 */     this.pickingCount = ((Integer)view.read("Count", Codecs.POSITIVE_INT).orElse(Integer.valueOf(1))).intValue();
/*     */   }
/*     */   
/*     */   public void onPlayerCollision(PlayerEntity player) {
/*     */     ServerPlayerEntity serverPlayerEntity;
/* 281 */     if (player instanceof ServerPlayerEntity) { serverPlayerEntity = (ServerPlayerEntity)player; } else { return; }
/* 282 */      if (player.experiencePickUpDelay == 0) {
/* 283 */       player.experiencePickUpDelay = 2;
/* 284 */       player.sendPickup(this, 1);
/* 285 */       int i = repairPlayerGears(serverPlayerEntity, getValue());
/* 286 */       if (i > 0) {
/* 287 */         player.addExperience(i);
/*     */       }
/*     */       
/* 290 */       this.pickingCount--;
/* 291 */       if (this.pickingCount == 0) {
/* 292 */         discard();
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
/*     */   private int repairPlayerGears(ServerPlayerEntity player, int amount) {
/* 306 */     Optional<EnchantmentEffectContext> optional = EnchantmentHelper.chooseEquipmentWith(EnchantmentEffectComponentTypes.REPAIR_WITH_XP, (LivingEntity)player, ItemStack::isDamaged);
/*     */     
/* 308 */     if (optional.isPresent()) {
/* 309 */       ItemStack itemStack = ((EnchantmentEffectContext)optional.get()).stack();
/* 310 */       int i = EnchantmentHelper.getRepairWithExperience(player.getWorld(), itemStack, amount);
/* 311 */       int j = Math.min(i, itemStack.getDamage());
/* 312 */       itemStack.setDamage(itemStack.getDamage() - j);
/* 313 */       if (j > 0) {
/* 314 */         int k = amount - j * amount / i;
/* 315 */         if (k > 0) {
/* 316 */           return repairPlayerGears(player, k);
/*     */         }
/*     */       } 
/*     */       
/* 320 */       return 0;
/*     */     } 
/* 322 */     return amount;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getValue() {
/* 327 */     return ((Integer)this.dataTracker.get(VALUE)).intValue();
/*     */   }
/*     */   
/*     */   private void setValue(int value) {
/* 331 */     this.dataTracker.set(VALUE, Integer.valueOf(value));
/*     */   }
/*     */   
/*     */   public int getOrbSize() {
/* 335 */     int i = getValue();
/* 336 */     if (i >= 2477)
/* 337 */       return 10; 
/* 338 */     if (i >= 1237)
/* 339 */       return 9; 
/* 340 */     if (i >= 617)
/* 341 */       return 8; 
/* 342 */     if (i >= 307)
/* 343 */       return 7; 
/* 344 */     if (i >= 149)
/* 345 */       return 6; 
/* 346 */     if (i >= 73)
/* 347 */       return 5; 
/* 348 */     if (i >= 37)
/* 349 */       return 4; 
/* 350 */     if (i >= 17)
/* 351 */       return 3; 
/* 352 */     if (i >= 7) {
/* 353 */       return 2;
/*     */     }
/* 355 */     return (i >= 3) ? 1 : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int roundToOrbSize(int value) {
/* 360 */     if (value >= 2477)
/* 361 */       return 2477; 
/* 362 */     if (value >= 1237)
/* 363 */       return 1237; 
/* 364 */     if (value >= 617)
/* 365 */       return 617; 
/* 366 */     if (value >= 307)
/* 367 */       return 307; 
/* 368 */     if (value >= 149)
/* 369 */       return 149; 
/* 370 */     if (value >= 73)
/* 371 */       return 73; 
/* 372 */     if (value >= 37)
/* 373 */       return 37; 
/* 374 */     if (value >= 17)
/* 375 */       return 17; 
/* 376 */     if (value >= 7) {
/* 377 */       return 7;
/*     */     }
/* 379 */     return (value >= 3) ? 3 : 1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isAttackable() {
/* 385 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundCategory getSoundCategory() {
/* 390 */     return SoundCategory.AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   public PositionInterpolator getInterpolator() {
/* 395 */     return this.interpolator;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ExperienceOrbEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */