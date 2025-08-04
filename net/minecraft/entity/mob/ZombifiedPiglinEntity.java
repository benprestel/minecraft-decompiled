/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.UUID;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.UniversalAngerGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.ai.goal.ZombieAttackGoal;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributeInstance;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.TimeHelper;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ZombifiedPiglinEntity
/*     */   extends ZombieEntity
/*     */   implements Angerable
/*     */ {
/*     */   private static final EntityDimensions BABY_BASE_DIMENSIONS = EntityType.ZOMBIFIED_PIGLIN.getDimensions().scaled(0.5F).withEyeHeight(0.97F);
/*     */   private static final Identifier ATTACKING_SPEED_MODIFIER_ID = Identifier.ofVanilla("attacking");
/*     */   private static final EntityAttributeModifier ATTACKING_SPEED_BOOST = new EntityAttributeModifier(ATTACKING_SPEED_MODIFIER_ID, 0.05D, EntityAttributeModifier.Operation.ADD_VALUE);
/*     */   private static final UniformIntProvider ANGRY_SOUND_DELAY_RANGE = TimeHelper.betweenSeconds(0, 1);
/*     */   private int angrySoundDelay;
/*     */   
/*     */   public ZombifiedPiglinEntity(EntityType<? extends ZombifiedPiglinEntity> entityType, World world) {
/*  61 */     super((EntityType)entityType, world);
/*  62 */     setPathfindingPenalty(PathNodeType.LAVA, 8.0F);
/*     */   }
/*     */   private static final UniformIntProvider ANGER_TIME_RANGE = TimeHelper.betweenSeconds(20, 39); private int angerTime; @Nullable
/*     */   private UUID angryAt; private static final int field_30524 = 10; private static final UniformIntProvider ANGER_PASSING_COOLDOWN_RANGE = TimeHelper.betweenSeconds(4, 6); private int angerPassingCooldown;
/*     */   public void setAngryAt(@Nullable UUID angryAt) {
/*  67 */     this.angryAt = angryAt;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initCustomGoals() {
/*  72 */     this.goalSelector.add(2, (Goal)new ZombieAttackGoal(this, 1.0D, false));
/*  73 */     this.goalSelector.add(7, (Goal)new WanderAroundFarGoal(this, 1.0D));
/*  74 */     this.targetSelector.add(1, (Goal)(new RevengeGoal(this, new Class[0])).setGroupRevenge(new Class[0]));
/*  75 */     this.targetSelector.add(2, (Goal)new ActiveTargetGoal(this, PlayerEntity.class, 10, true, false, this::shouldAngerAt));
/*  76 */     this.targetSelector.add(3, (Goal)new UniversalAngerGoal(this, true));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createZombifiedPiglinAttributes() {
/*  80 */     return ZombieEntity.createZombieAttributes()
/*  81 */       .add(EntityAttributes.SPAWN_REINFORCEMENTS, 0.0D)
/*  82 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.23000000417232513D)
/*  83 */       .add(EntityAttributes.ATTACK_DAMAGE, 5.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/*  88 */     return isBaby() ? BABY_BASE_DIMENSIONS : super.getBaseDimensions(pose);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canConvertInWater() {
/*  93 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/*  98 */     EntityAttributeInstance entityAttributeInstance = getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
/*  99 */     if (hasAngerTime()) {
/* 100 */       if (!isBaby() && !entityAttributeInstance.hasModifier(ATTACKING_SPEED_MODIFIER_ID)) {
/* 101 */         entityAttributeInstance.addTemporaryModifier(ATTACKING_SPEED_BOOST);
/*     */       }
/*     */       
/* 104 */       tickAngrySound();
/* 105 */     } else if (entityAttributeInstance.hasModifier(ATTACKING_SPEED_MODIFIER_ID)) {
/* 106 */       entityAttributeInstance.removeModifier(ATTACKING_SPEED_MODIFIER_ID);
/*     */     } 
/*     */     
/* 109 */     tickAngerLogic(world, true);
/* 110 */     if (getTarget() != null) {
/* 111 */       tickAngerPassing();
/*     */     }
/*     */     
/* 114 */     super.mobTick(world);
/*     */   }
/*     */   
/*     */   private void tickAngrySound() {
/* 118 */     if (this.angrySoundDelay > 0) {
/* 119 */       this.angrySoundDelay--;
/* 120 */       if (this.angrySoundDelay == 0) {
/* 121 */         playAngrySound();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private void tickAngerPassing() {
/* 127 */     if (this.angerPassingCooldown > 0) {
/* 128 */       this.angerPassingCooldown--; return;
/*     */     } 
/* 130 */     if (getVisibilityCache().canSee((Entity)getTarget())) {
/* 131 */       angerNearbyZombifiedPiglins();
/*     */     }
/*     */     
/* 134 */     this.angerPassingCooldown = ANGER_PASSING_COOLDOWN_RANGE.get(this.random);
/*     */   }
/*     */ 
/*     */   
/*     */   private void angerNearbyZombifiedPiglins() {
/* 139 */     double d = getAttributeValue(EntityAttributes.FOLLOW_RANGE);
/* 140 */     Box box = Box.from(getPos()).expand(d, 10.0D, d);
/* 141 */     getWorld().getEntitiesByClass(ZombifiedPiglinEntity.class, box, EntityPredicates.EXCEPT_SPECTATOR).stream()
/*     */ 
/*     */       
/* 144 */       .filter(zombifiedPiglin -> (zombifiedPiglin != this))
/* 145 */       .filter(zombifiedPiglin -> (zombifiedPiglin.getTarget() == null))
/* 146 */       .filter(zombifiedPiglin -> !zombifiedPiglin.isTeammate((Entity)getTarget()))
/* 147 */       .forEach(zombifiedPiglin -> zombifiedPiglin.setTarget(getTarget()));
/*     */   }
/*     */   
/*     */   private void playAngrySound() {
/* 151 */     playSound(SoundEvents.ENTITY_ZOMBIFIED_PIGLIN_ANGRY, getSoundVolume() * 2.0F, getSoundPitch() * 1.8F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTarget(@Nullable LivingEntity target) {
/* 156 */     if (getTarget() == null && target != null) {
/* 157 */       this.angrySoundDelay = ANGRY_SOUND_DELAY_RANGE.get(this.random);
/* 158 */       this.angerPassingCooldown = ANGER_PASSING_COOLDOWN_RANGE.get(this.random);
/*     */     } 
/*     */     
/* 161 */     super.setTarget(target);
/*     */   }
/*     */ 
/*     */   
/*     */   public void chooseRandomAngerTime() {
/* 166 */     setAngerTime(ANGER_TIME_RANGE.get(this.random));
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<ZombifiedPiglinEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 170 */     return (world.getDifficulty() != Difficulty.PEACEFUL && !world.getBlockState(pos.down()).isOf(Blocks.NETHER_WART_BLOCK));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canSpawn(WorldView world) {
/* 175 */     return (world.doesNotIntersectEntities((Entity)this) && !world.containsFluid(getBoundingBox()));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 180 */     super.writeCustomData(view);
/* 181 */     writeAngerToData(view);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 186 */     super.readCustomData(view);
/* 187 */     readAngerFromData(getWorld(), view);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAngerTime(int angerTime) {
/* 192 */     this.angerTime = angerTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getAngerTime() {
/* 197 */     return this.angerTime;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 202 */     return hasAngerTime() ? SoundEvents.ENTITY_ZOMBIFIED_PIGLIN_ANGRY : SoundEvents.ENTITY_ZOMBIFIED_PIGLIN_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 207 */     return SoundEvents.ENTITY_ZOMBIFIED_PIGLIN_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 212 */     return SoundEvents.ENTITY_ZOMBIFIED_PIGLIN_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initEquipment(Random random, LocalDifficulty localDifficulty) {
/* 217 */     equipStack(EquipmentSlot.MAINHAND, new ItemStack((ItemConvertible)Items.GOLDEN_SWORD));
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack getSkull() {
/* 222 */     return ItemStack.EMPTY;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initAttributes() {
/* 227 */     getAttributeInstance(EntityAttributes.SPAWN_REINFORCEMENTS).setBaseValue(0.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public UUID getAngryAt() {
/* 233 */     return this.angryAt;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isAngryAt(ServerWorld world, PlayerEntity player) {
/* 238 */     return shouldAngerAt((LivingEntity)player, world);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGather(ServerWorld world, ItemStack stack) {
/* 243 */     return canPickupItem(stack);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\ZombifiedPiglinEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */