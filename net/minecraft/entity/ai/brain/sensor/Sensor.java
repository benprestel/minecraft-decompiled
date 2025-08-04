/*     */ package net.minecraft.entity.ai.brain.sensor;
/*     */ 
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
/*     */ import java.util.function.BiPredicate;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.random.Random;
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
/*     */ public abstract class Sensor<E extends LivingEntity>
/*     */ {
/*     */   private static final Random RANDOM = Random.createThreadSafe();
/*     */   private static final int DEFAULT_RUN_TIME = 20;
/*     */   private static final int BASE_MAX_DISTANCE = 16;
/*     */   private static final TargetPredicate TARGET_PREDICATE = TargetPredicate.createNonAttackable().setBaseMaxDistance(16.0D);
/*     */   private static final TargetPredicate TARGET_PREDICATE_IGNORE_DISTANCE_SCALING = TargetPredicate.createNonAttackable().setBaseMaxDistance(16.0D).ignoreDistanceScalingFactor();
/*     */   private static final TargetPredicate ATTACKABLE_TARGET_PREDICATE = TargetPredicate.createAttackable().setBaseMaxDistance(16.0D);
/*     */   private static final TargetPredicate ATTACKABLE_TARGET_PREDICATE_IGNORE_DISTANCE_SCALING = TargetPredicate.createAttackable().setBaseMaxDistance(16.0D).ignoreDistanceScalingFactor();
/*     */   private static final TargetPredicate ATTACKABLE_TARGET_PREDICATE_IGNORE_VISIBILITY = TargetPredicate.createAttackable().setBaseMaxDistance(16.0D).ignoreVisibility();
/*     */   private static final TargetPredicate ATTACKABLE_TARGET_PREDICATE_IGNORE_VISIBILITY_OR_DISTANCE_SCALING = TargetPredicate.createAttackable().setBaseMaxDistance(16.0D).ignoreVisibility().ignoreDistanceScalingFactor();
/*     */   private final int senseInterval;
/*     */   private long lastSenseTime;
/*     */   
/*     */   public Sensor(int senseInterval) {
/*  43 */     this.senseInterval = senseInterval;
/*  44 */     this.lastSenseTime = RANDOM.nextInt(senseInterval);
/*     */   }
/*     */   
/*     */   public Sensor() {
/*  48 */     this(20);
/*     */   }
/*     */   
/*     */   public final void tick(ServerWorld world, E entity) {
/*  52 */     if (--this.lastSenseTime <= 0L) {
/*  53 */       this.lastSenseTime = this.senseInterval;
/*  54 */       updateRange(entity);
/*  55 */       sense(world, entity);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateRange(E entity) {
/*  60 */     double d = entity.getAttributeValue(EntityAttributes.FOLLOW_RANGE);
/*  61 */     TARGET_PREDICATE.setBaseMaxDistance(d);
/*  62 */     TARGET_PREDICATE_IGNORE_DISTANCE_SCALING.setBaseMaxDistance(d);
/*  63 */     ATTACKABLE_TARGET_PREDICATE.setBaseMaxDistance(d);
/*  64 */     ATTACKABLE_TARGET_PREDICATE_IGNORE_DISTANCE_SCALING.setBaseMaxDistance(d);
/*  65 */     ATTACKABLE_TARGET_PREDICATE_IGNORE_VISIBILITY.setBaseMaxDistance(d);
/*  66 */     ATTACKABLE_TARGET_PREDICATE_IGNORE_VISIBILITY_OR_DISTANCE_SCALING.setBaseMaxDistance(d);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean testTargetPredicate(ServerWorld world, LivingEntity entity, LivingEntity target) {
/*  74 */     if (entity.getBrain().hasMemoryModuleWithValue(MemoryModuleType.ATTACK_TARGET, target))
/*  75 */       return TARGET_PREDICATE_IGNORE_DISTANCE_SCALING.test(world, entity, target); 
/*  76 */     return TARGET_PREDICATE.test(world, entity, target);
/*     */   }
/*     */   
/*     */   public static boolean testAttackableTargetPredicate(ServerWorld world, LivingEntity entity, LivingEntity target) {
/*  80 */     if (entity.getBrain().hasMemoryModuleWithValue(MemoryModuleType.ATTACK_TARGET, target))
/*  81 */       return ATTACKABLE_TARGET_PREDICATE_IGNORE_DISTANCE_SCALING.test(world, entity, target); 
/*  82 */     return ATTACKABLE_TARGET_PREDICATE.test(world, entity, target);
/*     */   }
/*     */   
/*     */   public static BiPredicate<ServerWorld, LivingEntity> hasTargetBeenAttackableRecently(LivingEntity entity, int ticks) {
/*  86 */     return hasPredicatePassedRecently(ticks, (world, target) -> testAttackableTargetPredicate(world, livingEntity, target));
/*     */   }
/*     */   
/*     */   public static boolean testAttackableTargetPredicateIgnoreVisibility(ServerWorld world, LivingEntity entity, LivingEntity target) {
/*  90 */     if (entity.getBrain().hasMemoryModuleWithValue(MemoryModuleType.ATTACK_TARGET, target))
/*  91 */       return ATTACKABLE_TARGET_PREDICATE_IGNORE_VISIBILITY_OR_DISTANCE_SCALING.test(world, entity, target); 
/*  92 */     return ATTACKABLE_TARGET_PREDICATE_IGNORE_VISIBILITY.test(world, entity, target);
/*     */   }
/*     */   
/*     */   static <T, U> BiPredicate<T, U> hasPredicatePassedRecently(int times, BiPredicate<T, U> predicate) {
/*  96 */     AtomicInteger atomicInteger = new AtomicInteger(0);
/*  97 */     return (world, target) -> {
/*     */         if (biPredicate.test(world, target)) {
/*     */           atomicInteger.set(i);
/*     */           return true;
/*     */         } 
/*     */         return (atomicInteger.decrementAndGet() >= 0);
/*     */       };
/*     */   }
/*     */   
/*     */   protected abstract void sense(ServerWorld paramServerWorld, E paramE);
/*     */   
/*     */   public abstract Set<MemoryModuleType<?>> getOutputMemoryModules();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\sensor\Sensor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */