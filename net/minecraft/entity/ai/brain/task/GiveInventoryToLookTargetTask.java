/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.InventoryOwner;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.LookTarget;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.passive.AllayBrain;
/*     */ import net.minecraft.entity.passive.AllayEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class GiveInventoryToLookTargetTask<E extends LivingEntity & InventoryOwner> extends MultiTickTask<E> {
/*     */   private static final int COMPLETION_RANGE = 3;
/*     */   private static final int ITEM_PICKUP_COOLDOWN_TICKS = 60;
/*     */   private final Function<LivingEntity, Optional<LookTarget>> lookTargetFunction;
/*     */   private final float speed;
/*     */   
/*     */   public GiveInventoryToLookTargetTask(Function<LivingEntity, Optional<LookTarget>> lookTargetFunction, float speed, int runTime) {
/*  33 */     super(Map.of(MemoryModuleType.LOOK_TARGET, MemoryModuleState.REGISTERED, MemoryModuleType.WALK_TARGET, MemoryModuleState.REGISTERED, MemoryModuleType.ITEM_PICKUP_COOLDOWN_TICKS, MemoryModuleState.REGISTERED), runTime);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  42 */     this.lookTargetFunction = lookTargetFunction;
/*  43 */     this.speed = speed;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean shouldRun(ServerWorld world, E entity) {
/*  48 */     return hasItemAndTarget(entity);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean shouldKeepRunning(ServerWorld world, E entity, long time) {
/*  53 */     return hasItemAndTarget(entity);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void run(ServerWorld world, E entity, long time) {
/*  58 */     ((Optional)this.lookTargetFunction.apply((LivingEntity)entity)).ifPresent(target -> TargetUtil.walkTowards(livingEntity, target, this.speed, 3));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void keepRunning(ServerWorld world, E entity, long time) {
/*  63 */     Optional<LookTarget> optional = this.lookTargetFunction.apply((LivingEntity)entity);
/*  64 */     if (optional.isEmpty())
/*  65 */       return;  LookTarget lookTarget = optional.get();
/*  66 */     double d = lookTarget.getPos().distanceTo(entity.getEyePos());
/*  67 */     if (d < 3.0D) {
/*  68 */       ItemStack itemStack = ((InventoryOwner)entity).getInventory().removeStack(0, 1);
/*  69 */       if (!itemStack.isEmpty()) {
/*  70 */         playThrowSound((LivingEntity)entity, itemStack, offsetTarget(lookTarget));
/*  71 */         if (entity instanceof AllayEntity) { AllayEntity allayEntity = (AllayEntity)entity;
/*  72 */           AllayBrain.getLikedPlayer((LivingEntity)allayEntity).ifPresent(player -> triggerCriterion(lookTarget, itemStack, player)); }
/*     */ 
/*     */         
/*  75 */         entity.getBrain().remember(MemoryModuleType.ITEM_PICKUP_COOLDOWN_TICKS, Integer.valueOf(60));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void triggerCriterion(LookTarget target, ItemStack stack, ServerPlayerEntity player) {
/*  82 */     BlockPos blockPos = target.getBlockPos().down();
/*  83 */     Criteria.ALLAY_DROP_ITEM_ON_BLOCK.trigger(player, blockPos, stack);
/*     */   }
/*     */   
/*     */   private boolean hasItemAndTarget(E entity) {
/*  87 */     if (((InventoryOwner)entity).getInventory().isEmpty()) {
/*  88 */       return false;
/*     */     }
/*  90 */     Optional<LookTarget> optional = this.lookTargetFunction.apply((LivingEntity)entity);
/*  91 */     return optional.isPresent();
/*     */   }
/*     */ 
/*     */   
/*     */   private static Vec3d offsetTarget(LookTarget target) {
/*  96 */     return target.getPos().add(0.0D, 1.0D, 0.0D);
/*     */   }
/*     */   
/*     */   public static void playThrowSound(LivingEntity entity, ItemStack stack, Vec3d target) {
/* 100 */     Vec3d vec3d = new Vec3d(0.20000000298023224D, 0.30000001192092896D, 0.20000000298023224D);
/* 101 */     TargetUtil.give(entity, stack, target, vec3d, 0.2F);
/* 102 */     World world = entity.getWorld();
/* 103 */     if (world.getTime() % 7L == 0L && world.random.nextDouble() < 0.9D) {
/* 104 */       float f = ((Float)Util.getRandom((List)AllayEntity.THROW_SOUND_PITCHES, world.getRandom())).floatValue();
/* 105 */       world.playSoundFromEntity(null, (Entity)entity, SoundEvents.ENTITY_ALLAY_ITEM_THROWN, SoundCategory.NEUTRAL, 1.0F, f);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\GiveInventoryToLookTargetTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */