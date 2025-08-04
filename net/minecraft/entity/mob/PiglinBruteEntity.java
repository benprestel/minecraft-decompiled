/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.Collection;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.sensor.SensorType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class PiglinBruteEntity
/*     */   extends AbstractPiglinEntity
/*     */ {
/*     */   private static final int MAX_HEALTH = 50;
/*     */   private static final float MOVEMENT_SPEED = 0.35F;
/*     */   private static final int ATTACK_DAMAGE = 7;
/*     */   private static final double FOLLOW_RANGE = 12.0D;
/*     */   protected static final ImmutableList<SensorType<? extends Sensor<? super PiglinBruteEntity>>> SENSOR_TYPES = ImmutableList.of(SensorType.NEAREST_LIVING_ENTITIES, SensorType.NEAREST_PLAYERS, SensorType.NEAREST_ITEMS, SensorType.HURT_BY, SensorType.PIGLIN_BRUTE_SPECIFIC_SENSOR);
/*     */   protected static final ImmutableList<MemoryModuleType<?>> MEMORY_MODULE_TYPES = ImmutableList.of(MemoryModuleType.LOOK_TARGET, MemoryModuleType.DOORS_TO_CLOSE, MemoryModuleType.MOBS, MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.NEAREST_VISIBLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_ADULT_PIGLINS, MemoryModuleType.NEARBY_ADULT_PIGLINS, MemoryModuleType.HURT_BY, MemoryModuleType.HURT_BY_ENTITY, MemoryModuleType.WALK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, (Object[])new MemoryModuleType[] { MemoryModuleType.ATTACK_TARGET, MemoryModuleType.ATTACK_COOLING_DOWN, MemoryModuleType.INTERACTION_TARGET, MemoryModuleType.PATH, MemoryModuleType.ANGRY_AT, MemoryModuleType.NEAREST_VISIBLE_NEMESIS, MemoryModuleType.HOME });
/*     */   
/*     */   public PiglinBruteEntity(EntityType<? extends PiglinBruteEntity> entityType, World world) {
/*  63 */     super((EntityType)entityType, world);
/*  64 */     this.experiencePoints = 20;
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createPiglinBruteAttributes() {
/*  68 */     return HostileEntity.createHostileAttributes()
/*  69 */       .add(EntityAttributes.MAX_HEALTH, 50.0D)
/*  70 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.3499999940395355D)
/*  71 */       .add(EntityAttributes.ATTACK_DAMAGE, 7.0D)
/*  72 */       .add(EntityAttributes.FOLLOW_RANGE, 12.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/*  78 */     PiglinBruteBrain.setCurrentPosAsHome(this);
/*  79 */     initEquipment(world.getRandom(), difficulty);
/*  80 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initEquipment(Random random, LocalDifficulty localDifficulty) {
/*  85 */     equipStack(EquipmentSlot.MAINHAND, new ItemStack((ItemConvertible)Items.GOLDEN_AXE));
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain.Profile<PiglinBruteEntity> createBrainProfile() {
/*  90 */     return Brain.createProfile((Collection)MEMORY_MODULE_TYPES, (Collection)SENSOR_TYPES);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/*  95 */     return PiglinBruteBrain.create(this, createBrainProfile().deserialize(dynamic));
/*     */   }
/*     */ 
/*     */   
/*     */   public Brain<PiglinBruteEntity> getBrain() {
/* 100 */     return super.getBrain();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canHunt() {
/* 105 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGather(ServerWorld world, ItemStack stack) {
/* 110 */     return stack.isOf(Items.GOLDEN_AXE) ? super.canGather(world, stack) : false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 115 */     Profiler profiler = Profilers.get();
/* 116 */     profiler.push("piglinBruteBrain");
/* 117 */     getBrain().tick(world, this);
/* 118 */     profiler.pop();
/* 119 */     PiglinBruteBrain.tick(this);
/* 120 */     PiglinBruteBrain.playSoundRandomly(this);
/* 121 */     super.mobTick(world);
/*     */   }
/*     */ 
/*     */   
/*     */   public PiglinActivity getActivity() {
/* 126 */     return (isAttacking() && isHoldingTool()) ? PiglinActivity.ATTACKING_WITH_MELEE_WEAPON : PiglinActivity.DEFAULT;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 131 */     boolean bl = super.damage(world, source, amount);
/* 132 */     if (bl) { Entity entity = source.getAttacker(); if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/* 133 */         PiglinBruteBrain.tryRevenge(world, this, livingEntity); }
/*     */        }
/*     */     
/* 136 */     return bl;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 141 */     return SoundEvents.ENTITY_PIGLIN_BRUTE_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 146 */     return SoundEvents.ENTITY_PIGLIN_BRUTE_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 151 */     return SoundEvents.ENTITY_PIGLIN_BRUTE_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 156 */     playSound(SoundEvents.ENTITY_PIGLIN_BRUTE_STEP, 0.15F, 1.0F);
/*     */   }
/*     */   
/*     */   protected void playAngrySound() {
/* 160 */     playSound(SoundEvents.ENTITY_PIGLIN_BRUTE_ANGRY);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playZombificationSound() {
/* 165 */     playSound(SoundEvents.ENTITY_PIGLIN_BRUTE_CONVERTED_TO_ZOMBIFIED);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\PiglinBruteEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */