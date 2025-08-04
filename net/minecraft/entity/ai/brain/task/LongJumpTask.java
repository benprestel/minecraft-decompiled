/*     */ package net.minecraft.entity.ai.brain.task;
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiPredicate;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.brain.BlockPosLookTarget;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class LongJumpTask<E extends MobEntity> extends MultiTickTask<E> {
/*     */   protected static final int MAX_TARGET_SEARCH_TIME = 20;
/*     */   private static final int JUMP_WINDUP_TIME = 40;
/*     */   protected static final int PATHING_DISTANCE = 8;
/*     */   private static final int RUN_TIME = 200;
/*     */   private static final List<Integer> RAM_RANGES = Lists.newArrayList((Object[])new Integer[] { Integer.valueOf(65), Integer.valueOf(70), Integer.valueOf(75), Integer.valueOf(80) });
/*     */   private final UniformIntProvider cooldownRange;
/*     */   protected final int verticalRange;
/*     */   protected final int horizontalRange;
/*     */   protected final float maxRange;
/*     */   protected List<Target> potentialTargets;
/*     */   protected Optional<Vec3d> startPos;
/*     */   @Nullable
/*     */   protected Vec3d currentTarget;
/*     */   protected int targetSearchTime;
/*     */   protected long targetPickedTime;
/*     */   private final Function<E, SoundEvent> entityToSound;
/*     */   private final BiPredicate<E, BlockPos> jumpToPredicate;
/*     */   
/*     */   public LongJumpTask(UniformIntProvider cooldownRange, int verticalRange, int horizontalRange, float maxRange, Function<E, SoundEvent> entityToSound) {
/*  52 */     this(cooldownRange, verticalRange, horizontalRange, maxRange, entityToSound, LongJumpTask::shouldJumpTo);
/*     */   }
/*     */   
/*     */   public static <E extends MobEntity> boolean shouldJumpTo(E entity, BlockPos pos) {
/*  56 */     World world = entity.getWorld();
/*  57 */     BlockPos blockPos = pos.down();
/*  58 */     return (world.getBlockState(blockPos).isOpaqueFullCube() && entity.getPathfindingPenalty(LandPathNodeMaker.getLandNodeType((MobEntity)entity, pos)) == 0.0F);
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
/*     */   public LongJumpTask(UniformIntProvider cooldownRange, int verticalRange, int horizontalRange, float maxRange, Function<E, SoundEvent> entityToSound, BiPredicate<E, BlockPos> jumpToPredicate) {
/*  71 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.LOOK_TARGET, MemoryModuleState.REGISTERED, MemoryModuleType.LONG_JUMP_COOLING_DOWN, MemoryModuleState.VALUE_ABSENT, MemoryModuleType.LONG_JUMP_MID_JUMP, MemoryModuleState.VALUE_ABSENT), 200); this.potentialTargets = Lists.newArrayList(); this.startPos = Optional.empty();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  80 */     this.cooldownRange = cooldownRange;
/*  81 */     this.verticalRange = verticalRange;
/*  82 */     this.horizontalRange = horizontalRange;
/*  83 */     this.maxRange = maxRange;
/*  84 */     this.entityToSound = entityToSound;
/*  85 */     this.jumpToPredicate = jumpToPredicate;
/*     */   }
/*     */   
/*     */   protected boolean shouldRun(ServerWorld serverWorld, MobEntity mobEntity) {
/*  89 */     boolean bl = (mobEntity.isOnGround() && !mobEntity.isTouchingWater() && !mobEntity.isInLava() && !serverWorld.getBlockState(mobEntity.getBlockPos()).isOf(Blocks.HONEY_BLOCK));
/*     */ 
/*     */ 
/*     */     
/*  93 */     if (!bl) {
/*  94 */       mobEntity.getBrain().remember(MemoryModuleType.LONG_JUMP_COOLING_DOWN, Integer.valueOf(this.cooldownRange.get(serverWorld.random) / 2));
/*     */     }
/*     */     
/*  97 */     return bl;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean shouldKeepRunning(ServerWorld serverWorld, MobEntity mobEntity, long l) {
/* 105 */     boolean bl = (this.startPos.isPresent() && ((Vec3d)this.startPos.get()).equals(mobEntity.getPos()) && this.targetSearchTime > 0 && !mobEntity.isTouchingWater() && (this.currentTarget != null || !this.potentialTargets.isEmpty()));
/* 106 */     if (!bl && mobEntity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.LONG_JUMP_MID_JUMP).isEmpty()) {
/* 107 */       mobEntity.getBrain().remember(MemoryModuleType.LONG_JUMP_COOLING_DOWN, Integer.valueOf(this.cooldownRange.get(serverWorld.random) / 2));
/* 108 */       mobEntity.getBrain().forget(MemoryModuleType.LOOK_TARGET);
/*     */     } 
/*     */     
/* 111 */     return bl;
/*     */   }
/*     */   
/*     */   protected void run(ServerWorld serverWorld, E mobEntity, long l) {
/* 115 */     this.currentTarget = null;
/* 116 */     this.targetSearchTime = 20;
/* 117 */     this.startPos = Optional.of(mobEntity.getPos());
/* 118 */     BlockPos blockPos = mobEntity.getBlockPos();
/* 119 */     int i = blockPos.getX();
/* 120 */     int j = blockPos.getY();
/* 121 */     int k = blockPos.getZ();
/* 122 */     this
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 127 */       .potentialTargets = (List<Target>)BlockPos.stream(i - this.horizontalRange, j - this.verticalRange, k - this.horizontalRange, i + this.horizontalRange, j + this.verticalRange, k + this.horizontalRange).filter(pos -> !pos.equals(blockPos)).map(pos -> new Target(pos.toImmutable(), MathHelper.ceil(blockPos.getSquaredDistance((Vec3i)pos)))).collect(Collectors.toCollection(Lists::newArrayList));
/*     */   }
/*     */   
/*     */   protected void keepRunning(ServerWorld serverWorld, E mobEntity, long l) {
/* 131 */     if (this.currentTarget != null) {
/* 132 */       if (l - this.targetPickedTime >= 40L) {
/* 133 */         mobEntity.setYaw(((MobEntity)mobEntity).bodyYaw);
/* 134 */         mobEntity.setNoDrag(true);
/* 135 */         double d = this.currentTarget.length();
/* 136 */         double e = d + mobEntity.getJumpBoostVelocityModifier();
/* 137 */         mobEntity.setVelocity(this.currentTarget.multiply(e / d));
/* 138 */         mobEntity.getBrain().remember(MemoryModuleType.LONG_JUMP_MID_JUMP, Boolean.valueOf(true));
/* 139 */         serverWorld.playSoundFromEntity(null, (Entity)mobEntity, this.entityToSound.apply(mobEntity), SoundCategory.NEUTRAL, 1.0F, 1.0F);
/*     */       } 
/*     */     } else {
/* 142 */       this.targetSearchTime--;
/* 143 */       pickTarget(serverWorld, mobEntity, l);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void pickTarget(ServerWorld world, E entity, long time) {
/* 148 */     while (!this.potentialTargets.isEmpty()) {
/* 149 */       Optional<Target> optional = removeRandomTarget(world);
/* 150 */       if (optional.isEmpty())
/* 151 */         continue;  Target target = optional.get();
/* 152 */       BlockPos blockPos = target.pos();
/* 153 */       if (!canJumpTo(world, entity, blockPos))
/* 154 */         continue;  Vec3d vec3d = Vec3d.ofCenter((Vec3i)blockPos);
/* 155 */       Vec3d vec3d2 = getJumpingVelocity((MobEntity)entity, vec3d);
/* 156 */       if (vec3d2 == null)
/* 157 */         continue;  entity.getBrain().remember(MemoryModuleType.LOOK_TARGET, new BlockPosLookTarget(blockPos));
/* 158 */       EntityNavigation entityNavigation = entity.getNavigation();
/* 159 */       Path path = entityNavigation.findPathTo(blockPos, 0, 8);
/* 160 */       if (path == null || !path.reachesTarget()) {
/* 161 */         this.currentTarget = vec3d2;
/* 162 */         this.targetPickedTime = time;
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Optional<Target> removeRandomTarget(ServerWorld world) {
/* 172 */     Optional<Target> optional = Weighting.getRandom(world.random, this.potentialTargets, Target::weight);
/* 173 */     Objects.requireNonNull(this.potentialTargets); optional.ifPresent(this.potentialTargets::remove);
/* 174 */     return optional;
/*     */   }
/*     */   
/*     */   private boolean canJumpTo(ServerWorld world, E entity, BlockPos pos) {
/* 178 */     BlockPos blockPos = entity.getBlockPos();
/* 179 */     int i = blockPos.getX();
/* 180 */     int j = blockPos.getZ();
/* 181 */     return (i == pos.getX() && j == pos.getZ()) ? false : this.jumpToPredicate.test(entity, pos);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected Vec3d getJumpingVelocity(MobEntity entity, Vec3d targetPos) {
/* 186 */     List<Integer> list = Lists.newArrayList(RAM_RANGES);
/* 187 */     Collections.shuffle(list);
/* 188 */     float f = (float)(entity.getAttributeValue(EntityAttributes.JUMP_STRENGTH) * this.maxRange);
/*     */     
/* 190 */     for (Iterator<Integer> iterator = list.iterator(); iterator.hasNext(); ) { int i = ((Integer)iterator.next()).intValue();
/* 191 */       Optional<Vec3d> optional = LongJumpUtil.getJumpingVelocity(entity, targetPos, f, i, true);
/* 192 */       if (optional.isPresent()) {
/* 193 */         return optional.get();
/*     */       } }
/*     */ 
/*     */     
/* 197 */     return null; } public static final class Target extends Record { private final BlockPos pos; private final int weight; public Target(BlockPos pos, int weight) { this.pos = pos; this.weight = weight; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/ai/brain/task/LongJumpTask$Target;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #197	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 197 */       //   0	7	0	this	Lnet/minecraft/entity/ai/brain/task/LongJumpTask$Target; } public BlockPos pos() { return this.pos; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/ai/brain/task/LongJumpTask$Target;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #197	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/ai/brain/task/LongJumpTask$Target; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/ai/brain/task/LongJumpTask$Target;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #197	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/ai/brain/task/LongJumpTask$Target;
/* 197 */       //   0	8	1	object	Ljava/lang/Object; } public int weight() { return this.weight; }
/*     */      }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\LongJumpTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */