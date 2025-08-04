/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.ToDoubleFunction;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.WalkTarget;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.passive.GoatEntity;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RamImpactTask
/*     */   extends MultiTickTask<GoatEntity>
/*     */ {
/*     */   public static final int RUN_TIME = 200;
/*     */   public static final float SPEED_STRENGTH_MULTIPLIER = 1.65F;
/*     */   private final Function<GoatEntity, UniformIntProvider> cooldownRangeFactory;
/*     */   private final TargetPredicate targetPredicate;
/*     */   private final float speed;
/*     */   private final ToDoubleFunction<GoatEntity> strengthMultiplierFactory;
/*     */   private Vec3d direction;
/*     */   private final Function<GoatEntity, SoundEvent> impactSoundFactory;
/*     */   private final Function<GoatEntity, SoundEvent> hornBreakSoundFactory;
/*     */   
/*     */   public RamImpactTask(Function<GoatEntity, UniformIntProvider> cooldownRangeFactory, TargetPredicate targetPredicate, float speed, ToDoubleFunction<GoatEntity> strengthMultiplierFactory, Function<GoatEntity, SoundEvent> impactSoundFactory, Function<GoatEntity, SoundEvent> hornBreakSoundFactory) {
/*  49 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.RAM_COOLDOWN_TICKS, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.RAM_TARGET, MemoryModuleState.VALUE_PRESENT), 200);
/*  50 */     this.cooldownRangeFactory = cooldownRangeFactory;
/*  51 */     this.targetPredicate = targetPredicate;
/*  52 */     this.speed = speed;
/*  53 */     this.strengthMultiplierFactory = strengthMultiplierFactory;
/*  54 */     this.impactSoundFactory = impactSoundFactory;
/*  55 */     this.hornBreakSoundFactory = hornBreakSoundFactory;
/*  56 */     this.direction = Vec3d.ZERO;
/*     */   }
/*     */   
/*     */   protected boolean shouldRun(ServerWorld serverWorld, GoatEntity goatEntity) {
/*  60 */     return goatEntity.getBrain().hasMemoryModule(MemoryModuleType.RAM_TARGET);
/*     */   }
/*     */   
/*     */   protected boolean shouldKeepRunning(ServerWorld serverWorld, GoatEntity goatEntity, long l) {
/*  64 */     return goatEntity.getBrain().hasMemoryModule(MemoryModuleType.RAM_TARGET);
/*     */   }
/*     */   
/*     */   protected void run(ServerWorld serverWorld, GoatEntity goatEntity, long l) {
/*  68 */     BlockPos blockPos = goatEntity.getBlockPos();
/*  69 */     Brain<?> brain = goatEntity.getBrain();
/*  70 */     Vec3d vec3d = brain.getOptionalRegisteredMemory(MemoryModuleType.RAM_TARGET).get();
/*  71 */     this.direction = (new Vec3d(blockPos.getX() - vec3d.getX(), 0.0D, blockPos.getZ() - vec3d.getZ())).normalize();
/*  72 */     brain.remember(MemoryModuleType.WALK_TARGET, new WalkTarget(vec3d, this.speed, 0));
/*     */   }
/*     */   
/*     */   protected void keepRunning(ServerWorld serverWorld, GoatEntity goatEntity, long l) {
/*  76 */     List<LivingEntity> list = serverWorld.getTargets(LivingEntity.class, this.targetPredicate, (LivingEntity)goatEntity, goatEntity.getBoundingBox());
/*  77 */     Brain<?> brain = goatEntity.getBrain();
/*  78 */     if (!list.isEmpty()) {
/*  79 */       LivingEntity livingEntity = list.get(0);
/*  80 */       DamageSource damageSource = serverWorld.getDamageSources().mobAttackNoAggro((LivingEntity)goatEntity);
/*  81 */       float f = (float)goatEntity.getAttributeValue(EntityAttributes.ATTACK_DAMAGE);
/*  82 */       if (livingEntity.damage(serverWorld, damageSource, f)) {
/*  83 */         EnchantmentHelper.onTargetDamaged(serverWorld, (Entity)livingEntity, damageSource);
/*     */       }
/*     */       
/*  86 */       int i = goatEntity.hasStatusEffect(StatusEffects.SPEED) ? (goatEntity.getStatusEffect(StatusEffects.SPEED).getAmplifier() + 1) : 0;
/*  87 */       int j = goatEntity.hasStatusEffect(StatusEffects.SLOWNESS) ? (goatEntity.getStatusEffect(StatusEffects.SLOWNESS).getAmplifier() + 1) : 0;
/*  88 */       float g = 0.25F * (i - j);
/*  89 */       float h = MathHelper.clamp(goatEntity.getMovementSpeed() * 1.65F, 0.2F, 3.0F) + g;
/*  90 */       DamageSource damageSource2 = serverWorld.getDamageSources().mobAttack((LivingEntity)goatEntity);
/*  91 */       float k = livingEntity.getDamageBlockedAmount(serverWorld, damageSource2, f);
/*  92 */       float m = (k > 0.0F) ? 0.5F : 1.0F;
/*  93 */       livingEntity.takeKnockback((m * h) * this.strengthMultiplierFactory.applyAsDouble(goatEntity), this.direction.getX(), this.direction.getZ());
/*  94 */       finishRam(serverWorld, goatEntity);
/*  95 */       serverWorld.playSoundFromEntity(null, (Entity)goatEntity, this.impactSoundFactory.apply(goatEntity), SoundCategory.NEUTRAL, 1.0F, 1.0F);
/*  96 */     } else if (shouldSnapHorn(serverWorld, goatEntity)) {
/*  97 */       serverWorld.playSoundFromEntity(null, (Entity)goatEntity, this.impactSoundFactory.apply(goatEntity), SoundCategory.NEUTRAL, 1.0F, 1.0F);
/*  98 */       boolean bl = goatEntity.dropHorn();
/*  99 */       if (bl) {
/* 100 */         serverWorld.playSoundFromEntity(null, (Entity)goatEntity, this.hornBreakSoundFactory.apply(goatEntity), SoundCategory.NEUTRAL, 1.0F, 1.0F);
/*     */       }
/*     */       
/* 103 */       finishRam(serverWorld, goatEntity);
/*     */     } else {
/* 105 */       Optional<WalkTarget> optional = brain.getOptionalRegisteredMemory(MemoryModuleType.WALK_TARGET);
/* 106 */       Optional<Vec3d> optional2 = brain.getOptionalRegisteredMemory(MemoryModuleType.RAM_TARGET);
/* 107 */       boolean bl2 = (optional.isEmpty() || optional2.isEmpty() || ((WalkTarget)optional.get()).getLookTarget().getPos().isInRange((Position)optional2.get(), 0.25D));
/* 108 */       if (bl2) {
/* 109 */         finishRam(serverWorld, goatEntity);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean shouldSnapHorn(ServerWorld world, GoatEntity goat) {
/* 115 */     Vec3d vec3d = goat.getVelocity().multiply(1.0D, 0.0D, 1.0D).normalize();
/* 116 */     BlockPos blockPos = BlockPos.ofFloored((Position)goat.getPos().add(vec3d));
/* 117 */     return (world.getBlockState(blockPos).isIn(BlockTags.SNAPS_GOAT_HORN) || world.getBlockState(blockPos.up()).isIn(BlockTags.SNAPS_GOAT_HORN));
/*     */   }
/*     */   
/*     */   protected void finishRam(ServerWorld world, GoatEntity goat) {
/* 121 */     world.sendEntityStatus((Entity)goat, (byte)59);
/* 122 */     goat.getBrain().remember(MemoryModuleType.RAM_COOLDOWN_TICKS, Integer.valueOf(((UniformIntProvider)this.cooldownRangeFactory.apply(goat)).get(world.random)));
/* 123 */     goat.getBrain().forget(MemoryModuleType.RAM_TARGET);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\RamImpactTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */