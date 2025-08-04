/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.CarrotsBlock;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.control.JumpControl;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.AnimalMateGoal;
/*     */ import net.minecraft.entity.ai.goal.FleeEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.MoveToTargetPosGoal;
/*     */ import net.minecraft.entity.ai.goal.PowderSnowJumpGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.TemptGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.HostileEntity;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BiomeTags;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockRenderView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RabbitEntity
/*     */   extends AnimalEntity
/*     */ {
/*     */   public static final double field_30356 = 0.6D;
/*     */   public static final double field_30357 = 0.8D;
/*     */   public static final double field_30358 = 1.0D;
/*     */   public static final double ESCAPE_DANGER_SPEED = 2.2D;
/*     */   public static final double MELEE_ATTACK_SPEED = 1.4D;
/*     */   private static final TrackedData<Integer> VARIANT = DataTracker.registerData(RabbitEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final int DEFAULT_MORE_CARROT_TICKS = 0;
/*     */   private static final Identifier KILLER_BUNNY = Identifier.ofVanilla("killer_bunny");
/*     */   private static final int field_51585 = 3;
/*     */   
/*     */   public RabbitEntity(EntityType<? extends RabbitEntity> entityType, World world) {
/*  95 */     super((EntityType)entityType, world); this.moreCarrotTicks = 0;
/*  96 */     this.jumpControl = new RabbitJumpControl(this);
/*  97 */     this.moveControl = new RabbitMoveControl(this);
/*  98 */     setSpeed(0.0D);
/*     */   }
/*     */   private static final int field_51586 = 5; private static final Identifier KILLER_BUNNY_ATTACK_DAMAGE_MODIFIER_ID = Identifier.ofVanilla("evil"); private static final int field_30369 = 8; private static final int field_30370 = 40; private int jumpTicks; private int jumpDuration; private boolean lastOnGround; private int ticksUntilJump; int moreCarrotTicks;
/*     */   
/*     */   protected void initGoals() {
/* 103 */     this.goalSelector.add(1, (Goal)new SwimGoal((MobEntity)this));
/* 104 */     this.goalSelector.add(1, (Goal)new PowderSnowJumpGoal((MobEntity)this, getWorld()));
/* 105 */     this.goalSelector.add(1, (Goal)new EscapeDangerGoal(this, 2.2D));
/* 106 */     this.goalSelector.add(2, (Goal)new AnimalMateGoal(this, 0.8D));
/* 107 */     this.goalSelector.add(3, (Goal)new TemptGoal(this, 1.0D, stack -> stack.isIn(ItemTags.RABBIT_FOOD), false));
/* 108 */     this.goalSelector.add(4, (Goal)new FleeGoal<>(this, PlayerEntity.class, 8.0F, 2.2D, 2.2D));
/* 109 */     this.goalSelector.add(4, (Goal)new FleeGoal<>(this, WolfEntity.class, 10.0F, 2.2D, 2.2D));
/* 110 */     this.goalSelector.add(4, (Goal)new FleeGoal<>(this, HostileEntity.class, 4.0F, 2.2D, 2.2D));
/* 111 */     this.goalSelector.add(5, (Goal)new EatCarrotCropGoal(this));
/* 112 */     this.goalSelector.add(6, (Goal)new WanderAroundFarGoal(this, 0.6D));
/* 113 */     this.goalSelector.add(11, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 10.0F));
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getJumpVelocity() {
/* 118 */     float f = 0.3F;
/* 119 */     if (this.moveControl.getSpeed() <= 0.6D) {
/* 120 */       f = 0.2F;
/*     */     }
/*     */     
/* 123 */     Path path = this.navigation.getCurrentPath();
/* 124 */     if (path != null && !path.isFinished()) {
/* 125 */       Vec3d vec3d = path.getNodePosition((Entity)this);
/* 126 */       if (vec3d.y > getY() + 0.5D) {
/* 127 */         f = 0.5F;
/*     */       }
/*     */     } 
/*     */     
/* 131 */     if (this.horizontalCollision || (this.jumping && this.moveControl.getTargetY() > getY() + 0.5D)) {
/* 132 */       f = 0.5F;
/*     */     }
/*     */     
/* 135 */     return getJumpVelocity(f / 0.42F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void jump() {
/* 140 */     super.jump();
/* 141 */     double d = this.moveControl.getSpeed();
/* 142 */     if (d > 0.0D) {
/* 143 */       double e = getVelocity().horizontalLengthSquared();
/* 144 */       if (e < 0.01D) {
/* 145 */         updateVelocity(0.1F, new Vec3d(0.0D, 0.0D, 1.0D));
/*     */       }
/*     */     } 
/*     */     
/* 149 */     if (!(getWorld()).isClient) {
/* 150 */       getWorld().sendEntityStatus((Entity)this, (byte)1);
/*     */     }
/*     */   }
/*     */   
/*     */   public float getJumpProgress(float tickProgress) {
/* 155 */     return (this.jumpDuration == 0) ? 0.0F : ((this.jumpTicks + tickProgress) / this.jumpDuration);
/*     */   }
/*     */   
/*     */   public void setSpeed(double speed) {
/* 159 */     getNavigation().setSpeed(speed);
/* 160 */     this.moveControl.moveTo(this.moveControl.getTargetX(), this.moveControl.getTargetY(), this.moveControl.getTargetZ(), speed);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setJumping(boolean jumping) {
/* 165 */     super.setJumping(jumping);
/* 166 */     if (jumping) {
/* 167 */       playSound(getJumpSound(), getSoundVolume(), ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F) * 0.8F);
/*     */     }
/*     */   }
/*     */   
/*     */   public void startJump() {
/* 172 */     setJumping(true);
/* 173 */     this.jumpDuration = 10;
/* 174 */     this.jumpTicks = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 179 */     super.initDataTracker(builder);
/* 180 */     builder.add(VARIANT, Integer.valueOf(Variant.DEFAULT.index));
/*     */   }
/*     */ 
/*     */   
/*     */   public void mobTick(ServerWorld world) {
/* 185 */     if (this.ticksUntilJump > 0) {
/* 186 */       this.ticksUntilJump--;
/*     */     }
/*     */     
/* 189 */     if (this.moreCarrotTicks > 0) {
/* 190 */       this.moreCarrotTicks -= this.random.nextInt(3);
/* 191 */       if (this.moreCarrotTicks < 0) {
/* 192 */         this.moreCarrotTicks = 0;
/*     */       }
/*     */     } 
/*     */     
/* 196 */     if (isOnGround()) {
/* 197 */       if (!this.lastOnGround) {
/* 198 */         setJumping(false);
/* 199 */         scheduleJump();
/*     */       } 
/*     */       
/* 202 */       if (getVariant() == Variant.EVIL && this.ticksUntilJump == 0) {
/* 203 */         LivingEntity livingEntity = getTarget();
/* 204 */         if (livingEntity != null && squaredDistanceTo((Entity)livingEntity) < 16.0D) {
/* 205 */           lookTowards(livingEntity.getX(), livingEntity.getZ());
/* 206 */           this.moveControl.moveTo(livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), this.moveControl.getSpeed());
/* 207 */           startJump();
/* 208 */           this.lastOnGround = true;
/*     */         } 
/*     */       } 
/*     */       
/* 212 */       RabbitJumpControl rabbitJumpControl = (RabbitJumpControl)this.jumpControl;
/* 213 */       if (!rabbitJumpControl.isActive()) {
/* 214 */         if (this.moveControl.isMoving() && this.ticksUntilJump == 0) {
/* 215 */           Path path = this.navigation.getCurrentPath();
/* 216 */           Vec3d vec3d = new Vec3d(this.moveControl.getTargetX(), this.moveControl.getTargetY(), this.moveControl.getTargetZ());
/* 217 */           if (path != null && !path.isFinished()) {
/* 218 */             vec3d = path.getNodePosition((Entity)this);
/*     */           }
/*     */           
/* 221 */           lookTowards(vec3d.x, vec3d.z);
/* 222 */           startJump();
/*     */         } 
/* 224 */       } else if (!rabbitJumpControl.canJump()) {
/* 225 */         enableJump();
/*     */       } 
/*     */     } 
/*     */     
/* 229 */     this.lastOnGround = isOnGround();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldSpawnSprintingParticles() {
/* 234 */     return false;
/*     */   }
/*     */   
/*     */   private void lookTowards(double x, double z) {
/* 238 */     setYaw((float)(MathHelper.atan2(z - getZ(), x - getX()) * 57.2957763671875D) - 90.0F);
/*     */   }
/*     */   
/*     */   private void enableJump() {
/* 242 */     ((RabbitJumpControl)this.jumpControl).setCanJump(true);
/*     */   }
/*     */   
/*     */   private void disableJump() {
/* 246 */     ((RabbitJumpControl)this.jumpControl).setCanJump(false);
/*     */   }
/*     */   
/*     */   private void doScheduleJump() {
/* 250 */     if (this.moveControl.getSpeed() < 2.2D) {
/* 251 */       this.ticksUntilJump = 10;
/*     */     } else {
/* 253 */       this.ticksUntilJump = 1;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void scheduleJump() {
/* 258 */     doScheduleJump();
/* 259 */     disableJump();
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 264 */     super.tickMovement();
/* 265 */     if (this.jumpTicks != this.jumpDuration) {
/* 266 */       this.jumpTicks++;
/* 267 */     } else if (this.jumpDuration != 0) {
/* 268 */       this.jumpTicks = 0;
/* 269 */       this.jumpDuration = 0;
/* 270 */       setJumping(false);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createRabbitAttributes() {
/* 275 */     return AnimalEntity.createAnimalAttributes()
/* 276 */       .add(EntityAttributes.MAX_HEALTH, 3.0D)
/* 277 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.30000001192092896D)
/* 278 */       .add(EntityAttributes.ATTACK_DAMAGE, 3.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 283 */     super.writeCustomData(view);
/* 284 */     view.put("RabbitType", Variant.INDEX_CODEC, getVariant());
/* 285 */     view.putInt("MoreCarrotTicks", this.moreCarrotTicks);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 290 */     super.readCustomData(view);
/* 291 */     setVariant(view.read("RabbitType", Variant.INDEX_CODEC).orElse(Variant.DEFAULT));
/* 292 */     this.moreCarrotTicks = view.getInt("MoreCarrotTicks", 0);
/*     */   }
/*     */   
/*     */   protected SoundEvent getJumpSound() {
/* 296 */     return SoundEvents.ENTITY_RABBIT_JUMP;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 301 */     return SoundEvents.ENTITY_RABBIT_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 306 */     return SoundEvents.ENTITY_RABBIT_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 311 */     return SoundEvents.ENTITY_RABBIT_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   public void playAttackSound() {
/* 316 */     if (getVariant() == Variant.EVIL) {
/* 317 */       playSound(SoundEvents.ENTITY_RABBIT_ATTACK, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundCategory getSoundCategory() {
/* 323 */     return (getVariant() == Variant.EVIL) ? SoundCategory.HOSTILE : SoundCategory.NEUTRAL;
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
/*     */   @Nullable
/*     */   public RabbitEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) {
/*     */     // Byte code:
/*     */     //   0: getstatic net/minecraft/entity/EntityType.RABBIT : Lnet/minecraft/entity/EntityType;
/*     */     //   3: aload_1
/*     */     //   4: getstatic net/minecraft/entity/SpawnReason.BREEDING : Lnet/minecraft/entity/SpawnReason;
/*     */     //   7: invokevirtual create : (Lnet/minecraft/world/World;Lnet/minecraft/entity/SpawnReason;)Lnet/minecraft/entity/Entity;
/*     */     //   10: checkcast net/minecraft/entity/passive/RabbitEntity
/*     */     //   13: astore_3
/*     */     //   14: aload_3
/*     */     //   15: ifnull -> 89
/*     */     //   18: aload_1
/*     */     //   19: aload_0
/*     */     //   20: invokevirtual getBlockPos : ()Lnet/minecraft/util/math/BlockPos;
/*     */     //   23: invokestatic getVariantFromPos : (Lnet/minecraft/world/WorldAccess;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/entity/passive/RabbitEntity$Variant;
/*     */     //   26: astore #4
/*     */     //   28: aload_0
/*     */     //   29: getfield random : Lnet/minecraft/util/math/random/Random;
/*     */     //   32: bipush #20
/*     */     //   34: invokeinterface nextInt : (I)I
/*     */     //   39: ifeq -> 83
/*     */     //   42: aload_2
/*     */     //   43: instanceof net/minecraft/entity/passive/RabbitEntity
/*     */     //   46: ifeq -> 77
/*     */     //   49: aload_2
/*     */     //   50: checkcast net/minecraft/entity/passive/RabbitEntity
/*     */     //   53: astore #5
/*     */     //   55: aload_0
/*     */     //   56: getfield random : Lnet/minecraft/util/math/random/Random;
/*     */     //   59: invokeinterface nextBoolean : ()Z
/*     */     //   64: ifeq -> 77
/*     */     //   67: aload #5
/*     */     //   69: invokevirtual getVariant : ()Lnet/minecraft/entity/passive/RabbitEntity$Variant;
/*     */     //   72: astore #4
/*     */     //   74: goto -> 83
/*     */     //   77: aload_0
/*     */     //   78: invokevirtual getVariant : ()Lnet/minecraft/entity/passive/RabbitEntity$Variant;
/*     */     //   81: astore #4
/*     */     //   83: aload_3
/*     */     //   84: aload #4
/*     */     //   86: invokevirtual setVariant : (Lnet/minecraft/entity/passive/RabbitEntity$Variant;)V
/*     */     //   89: aload_3
/*     */     //   90: areturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #328	-> 0
/*     */     //   #329	-> 14
/*     */     //   #330	-> 18
/*     */     //   #331	-> 28
/*     */     //   #332	-> 42
/*     */     //   #333	-> 67
/*     */     //   #335	-> 77
/*     */     //   #339	-> 83
/*     */     //   #342	-> 89
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	91	0	this	Lnet/minecraft/entity/passive/RabbitEntity;
/*     */     //   0	91	1	serverWorld	Lnet/minecraft/server/world/ServerWorld;
/*     */     //   0	91	2	passiveEntity	Lnet/minecraft/entity/passive/PassiveEntity;
/*     */     //   14	77	3	rabbitEntity	Lnet/minecraft/entity/passive/RabbitEntity;
/*     */     //   28	61	4	variant	Lnet/minecraft/entity/passive/RabbitEntity$Variant;
/*     */     //   55	22	5	rabbitEntity2	Lnet/minecraft/entity/passive/RabbitEntity;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isBreedingItem(ItemStack stack) {
/* 347 */     return stack.isIn(ItemTags.RABBIT_FOOD);
/*     */   }
/*     */   
/*     */   public Variant getVariant() {
/* 351 */     return Variant.byIndex(((Integer)this.dataTracker.get(VARIANT)).intValue());
/*     */   }
/*     */   
/*     */   private void setVariant(Variant variant) {
/* 355 */     if (variant == Variant.EVIL) {
/* 356 */       getAttributeInstance(EntityAttributes.ARMOR).setBaseValue(8.0D);
/* 357 */       this.goalSelector.add(4, (Goal)new MeleeAttackGoal(this, 1.4D, true));
/* 358 */       this.targetSelector.add(1, (Goal)(new RevengeGoal(this, new Class[0])).setGroupRevenge(new Class[0]));
/* 359 */       this.targetSelector.add(2, (Goal)new ActiveTargetGoal((MobEntity)this, PlayerEntity.class, true));
/* 360 */       this.targetSelector.add(2, (Goal)new ActiveTargetGoal((MobEntity)this, WolfEntity.class, true));
/* 361 */       getAttributeInstance(EntityAttributes.ATTACK_DAMAGE).updateModifier(new EntityAttributeModifier(KILLER_BUNNY_ATTACK_DAMAGE_MODIFIER_ID, 5.0D, EntityAttributeModifier.Operation.ADD_VALUE));
/*     */       
/* 363 */       if (!hasCustomName()) {
/* 364 */         setCustomName((Text)Text.translatable(Util.createTranslationKey("entity", KILLER_BUNNY)));
/*     */       }
/*     */     } else {
/* 367 */       getAttributeInstance(EntityAttributes.ATTACK_DAMAGE).removeModifier(KILLER_BUNNY_ATTACK_DAMAGE_MODIFIER_ID);
/*     */     } 
/*     */     
/* 370 */     this.dataTracker.set(VARIANT, Integer.valueOf(variant.index));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/* 376 */     return (T)((type == DataComponentTypes.RABBIT_VARIANT) ? castComponentValue(type, getVariant()) : super.get(type));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 381 */     copyComponentFrom(from, DataComponentTypes.RABBIT_VARIANT);
/* 382 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 387 */     if (type == DataComponentTypes.RABBIT_VARIANT) {
/* 388 */       setVariant((Variant)castComponentValue(DataComponentTypes.RABBIT_VARIANT, value));
/* 389 */       return true;
/*     */     } 
/* 391 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 398 */     Variant variant = getVariantFromPos((WorldAccess)world, getBlockPos());
/* 399 */     if (entityData instanceof RabbitData) {
/* 400 */       variant = ((RabbitData)entityData).variant;
/*     */     } else {
/* 402 */       entityData = new RabbitData(variant);
/*     */     } 
/*     */     
/* 405 */     setVariant(variant);
/* 406 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */   
/*     */   private static Variant getVariantFromPos(WorldAccess world, BlockPos pos) {
/* 410 */     RegistryEntry<Biome> registryEntry = world.getBiome(pos);
/* 411 */     int i = world.getRandom().nextInt(100);
/* 412 */     if (registryEntry.isIn(BiomeTags.SPAWNS_WHITE_RABBITS))
/* 413 */       return (i < 80) ? Variant.WHITE : Variant.WHITE_SPLOTCHED; 
/* 414 */     if (registryEntry.isIn(BiomeTags.SPAWNS_GOLD_RABBITS)) {
/* 415 */       return Variant.GOLD;
/*     */     }
/* 417 */     return (i < 50) ? Variant.BROWN : ((i < 90) ? Variant.SALT : Variant.BLACK);
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean canSpawn(EntityType<RabbitEntity> entity, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 422 */     return (world.getBlockState(pos.down()).isIn(BlockTags.RABBITS_SPAWNABLE_ON) && isLightLevelValidForNaturalSpawn((BlockRenderView)world, pos));
/*     */   }
/*     */   
/*     */   boolean wantsCarrots() {
/* 426 */     return (this.moreCarrotTicks <= 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 431 */     if (status == 1) {
/* 432 */       spawnSprintingParticles();
/* 433 */       this.jumpDuration = 10;
/* 434 */       this.jumpTicks = 0;
/*     */     } else {
/* 436 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getLeashOffset() {
/* 442 */     return new Vec3d(0.0D, (0.6F * getStandingEyeHeight()), (getWidth() * 0.4F));
/*     */   }
/*     */   
/*     */   private static class EatCarrotCropGoal extends MoveToTargetPosGoal {
/*     */     private final RabbitEntity rabbit;
/*     */     private boolean wantsCarrots;
/*     */     private boolean hasTarget;
/*     */     
/*     */     public EatCarrotCropGoal(RabbitEntity rabbit) {
/* 451 */       super(rabbit, 0.699999988079071D, 16);
/* 452 */       this.rabbit = rabbit;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 457 */       if (this.cooldown <= 0) {
/* 458 */         if (!getServerWorld((Entity)this.rabbit).getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
/* 459 */           return false;
/*     */         }
/*     */         
/* 462 */         this.hasTarget = false;
/* 463 */         this.wantsCarrots = this.rabbit.wantsCarrots();
/*     */       } 
/*     */       
/* 466 */       return super.canStart();
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 471 */       return (this.hasTarget && super.shouldContinue());
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 476 */       super.tick();
/* 477 */       this.rabbit.getLookControl().lookAt(this.targetPos.getX() + 0.5D, (this.targetPos.getY() + 1), this.targetPos.getZ() + 0.5D, 10.0F, this.rabbit.getMaxLookPitchChange());
/*     */ 
/*     */       
/* 480 */       if (hasReached()) {
/* 481 */         World world = this.rabbit.getWorld();
/* 482 */         BlockPos blockPos = this.targetPos.up();
/* 483 */         BlockState blockState = world.getBlockState(blockPos);
/* 484 */         Block block = blockState.getBlock();
/* 485 */         if (this.hasTarget && block instanceof CarrotsBlock) {
/* 486 */           int i = ((Integer)blockState.get((Property)CarrotsBlock.AGE)).intValue();
/* 487 */           if (i == 0) {
/* 488 */             world.setBlockState(blockPos, Blocks.AIR.getDefaultState(), 2);
/* 489 */             world.breakBlock(blockPos, true, (Entity)this.rabbit);
/*     */           } else {
/* 491 */             world.setBlockState(blockPos, (BlockState)blockState.with((Property)CarrotsBlock.AGE, Integer.valueOf(i - 1)), 2);
/* 492 */             world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, blockPos, GameEvent.Emitter.of((Entity)this.rabbit));
/* 493 */             world.syncWorldEvent(2001, blockPos, Block.getRawIdFromState(blockState));
/*     */           } 
/*     */           
/* 496 */           this.rabbit.moreCarrotTicks = 40;
/*     */         } 
/*     */         
/* 499 */         this.hasTarget = false;
/* 500 */         this.cooldown = 10;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean isTargetPos(WorldView world, BlockPos pos) {
/* 506 */       BlockState blockState = world.getBlockState(pos);
/* 507 */       if (blockState.isOf(Blocks.FARMLAND) && this.wantsCarrots && !this.hasTarget) {
/* 508 */         blockState = world.getBlockState(pos.up());
/* 509 */         if (blockState.getBlock() instanceof CarrotsBlock && ((CarrotsBlock)blockState.getBlock()).isMature(blockState)) {
/* 510 */           this.hasTarget = true;
/* 511 */           return true;
/*     */         } 
/*     */       } 
/*     */       
/* 515 */       return false;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class EscapeDangerGoal extends net.minecraft.entity.ai.goal.EscapeDangerGoal {
/*     */     private final RabbitEntity rabbit;
/*     */     
/*     */     public EscapeDangerGoal(RabbitEntity rabbit, double speed) {
/* 523 */       super(rabbit, speed);
/* 524 */       this.rabbit = rabbit;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 529 */       super.tick();
/* 530 */       this.rabbit.setSpeed(this.speed);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class FleeGoal<T extends LivingEntity> extends FleeEntityGoal<T> {
/*     */     private final RabbitEntity rabbit;
/*     */     
/*     */     public FleeGoal(RabbitEntity rabbit, Class<T> fleeFromType, float distance, double slowSpeed, double fastSpeed) {
/* 538 */       super(rabbit, fleeFromType, distance, slowSpeed, fastSpeed);
/* 539 */       this.rabbit = rabbit;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 544 */       return (this.rabbit.getVariant() != RabbitEntity.Variant.EVIL && super.canStart());
/*     */     }
/*     */   }
/*     */   
/*     */   public static class RabbitData extends PassiveEntity.PassiveData {
/*     */     public final RabbitEntity.Variant variant;
/*     */     
/*     */     public RabbitData(RabbitEntity.Variant variant) {
/* 552 */       super(1.0F);
/* 553 */       this.variant = variant;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class RabbitJumpControl extends JumpControl {
/*     */     private final RabbitEntity rabbit;
/*     */     private boolean canJump;
/*     */     
/*     */     public RabbitJumpControl(RabbitEntity rabbit) {
/* 562 */       super((MobEntity)rabbit);
/* 563 */       this.rabbit = rabbit;
/*     */     }
/*     */     
/*     */     public boolean isActive() {
/* 567 */       return this.active;
/*     */     }
/*     */     
/*     */     public boolean canJump() {
/* 571 */       return this.canJump;
/*     */     }
/*     */     
/*     */     public void setCanJump(boolean canJump) {
/* 575 */       this.canJump = canJump;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 580 */       if (this.active) {
/* 581 */         this.rabbit.startJump();
/* 582 */         this.active = false;
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static class RabbitMoveControl extends MoveControl {
/*     */     private final RabbitEntity rabbit;
/*     */     private double rabbitSpeed;
/*     */     
/*     */     public RabbitMoveControl(RabbitEntity owner) {
/* 592 */       super((MobEntity)owner);
/* 593 */       this.rabbit = owner;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 598 */       if (this.rabbit.isOnGround() && !RabbitEntity.method_24839(this.rabbit) && !((RabbitEntity.RabbitJumpControl)RabbitEntity.method_6604(this.rabbit)).isActive()) {
/* 599 */         this.rabbit.setSpeed(0.0D);
/* 600 */       } else if (isMoving() || this.state == MoveControl.State.JUMPING) {
/* 601 */         this.rabbit.setSpeed(this.rabbitSpeed);
/*     */       } 
/*     */       
/* 604 */       super.tick();
/*     */     }
/*     */ 
/*     */     
/*     */     public void moveTo(double x, double y, double z, double speed) {
/* 609 */       if (this.rabbit.isTouchingWater()) {
/* 610 */         speed = 1.5D;
/*     */       }
/*     */       
/* 613 */       super.moveTo(x, y, z, speed);
/* 614 */       if (speed > 0.0D)
/* 615 */         this.rabbitSpeed = speed; 
/*     */     }
/*     */   }
/*     */   
/*     */   public enum Variant
/*     */     implements StringIdentifiable
/*     */   {
/*     */     BROWN(0, "brown"),
/*     */     WHITE(1, "white"),
/*     */     BLACK(2, "black"),
/*     */     WHITE_SPLOTCHED(3, "white_splotched"),
/*     */     GOLD(4, "gold"),
/*     */     SALT(5, "salt"),
/*     */     EVIL(99, "evil");
/*     */     public static final Variant DEFAULT = BROWN;
/*     */     private static final IntFunction<Variant> INDEX_MAPPER = ValueLists.createIndexToValueFunction(Variant::getIndex, (Object[])values(), DEFAULT);
/*     */     public static final Codec<Variant> CODEC = (Codec<Variant>)StringIdentifiable.createCodec(Variant::values);
/*     */     @Deprecated
/*     */     public static final Codec<Variant> INDEX_CODEC = Codec.INT.xmap(INDEX_MAPPER::apply, Variant::getIndex);
/*     */     public static final PacketCodec<ByteBuf, Variant> PACKET_CODEC = PacketCodecs.indexed(INDEX_MAPPER, Variant::getIndex);
/*     */     final int index;
/*     */     private final String id;
/*     */     
/*     */     Variant(int index, String id) {
/* 639 */       this.index = index;
/* 640 */       this.id = id;
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 645 */       return this.id;
/*     */     }
/*     */     
/*     */     public int getIndex() {
/* 649 */       return this.index;
/*     */     }
/*     */     
/*     */     public static Variant byIndex(int index) {
/* 653 */       return INDEX_MAPPER.apply(index);
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\RabbitEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */