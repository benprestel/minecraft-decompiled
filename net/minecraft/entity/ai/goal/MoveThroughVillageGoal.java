/*     */ package net.minecraft.entity.ai.goal;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BooleanSupplier;
/*     */ import net.minecraft.block.DoorBlock;
/*     */ import net.minecraft.entity.ai.FuzzyTargeting;
/*     */ import net.minecraft.entity.ai.NavigationConditions;
/*     */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.ai.pathing.PathNode;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.PointOfInterestTypeTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.poi.PointOfInterestStorage;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class MoveThroughVillageGoal extends Goal {
/*     */   protected final PathAwareEntity mob;
/*     */   private final double speed;
/*     */   @Nullable
/*     */   private Path targetPath;
/*     */   private BlockPos target;
/*     */   
/*     */   public MoveThroughVillageGoal(PathAwareEntity entity, double speed, boolean requiresNighttime, int distance, BooleanSupplier doorPassingThroughGetter) {
/*  36 */     this.visitedTargets = Lists.newArrayList(); this.mob = entity;
/*  37 */     this.speed = speed;
/*  38 */     this.requiresNighttime = requiresNighttime;
/*  39 */     this.distance = distance;
/*  40 */     this.doorPassingThroughGetter = doorPassingThroughGetter;
/*  41 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*  42 */     if (!NavigationConditions.hasMobNavigation((MobEntity)entity))
/*  43 */       throw new IllegalArgumentException("Unsupported mob for MoveThroughVillageGoal"); 
/*     */   }
/*     */   private final boolean requiresNighttime;
/*     */   private final List<BlockPos> visitedTargets;
/*     */   
/*     */   public boolean canStart() {
/*  49 */     if (!NavigationConditions.hasMobNavigation((MobEntity)this.mob)) {
/*  50 */       return false;
/*     */     }
/*  52 */     forgetOldTarget();
/*  53 */     if (this.requiresNighttime && this.mob.getWorld().isDay()) {
/*  54 */       return false;
/*     */     }
/*  56 */     ServerWorld serverWorld = (ServerWorld)this.mob.getWorld();
/*  57 */     BlockPos blockPos = this.mob.getBlockPos();
/*  58 */     if (!serverWorld.isNearOccupiedPointOfInterest(blockPos, 6)) {
/*  59 */       return false;
/*     */     }
/*     */     
/*  62 */     Vec3d vec3d = FuzzyTargeting.find(this.mob, 15, 7, pos -> {
/*     */           if (!serverWorld.isNearOccupiedPointOfInterest(pos)) {
/*     */             return Double.NEGATIVE_INFINITY;
/*     */           }
/*     */ 
/*     */           
/*     */           Optional<BlockPos> optional = serverWorld.getPointOfInterestStorage().getPosition((), this::shouldVisit, pos, 10, PointOfInterestStorage.OccupationStatus.IS_OCCUPIED);
/*     */ 
/*     */           
/*     */           return ((Double)optional.<Double>map(()).orElse(Double.valueOf(Double.NEGATIVE_INFINITY))).doubleValue();
/*     */         });
/*     */ 
/*     */     
/*  75 */     if (vec3d == null) {
/*  76 */       return false;
/*     */     }
/*     */ 
/*     */     
/*  80 */     Optional<BlockPos> optional = serverWorld.getPointOfInterestStorage().getPosition(poiType -> poiType.isIn(PointOfInterestTypeTags.VILLAGE), this::shouldVisit, BlockPos.ofFloored((Position)vec3d), 10, PointOfInterestStorage.OccupationStatus.IS_OCCUPIED);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  86 */     if (optional.isEmpty()) {
/*  87 */       return false;
/*     */     }
/*  89 */     this.target = ((BlockPos)optional.get()).toImmutable();
/*  90 */     EntityNavigation entityNavigation = this.mob.getNavigation();
/*  91 */     entityNavigation.setCanOpenDoors(this.doorPassingThroughGetter.getAsBoolean());
/*  92 */     this.targetPath = entityNavigation.findPathTo(this.target, 0);
/*  93 */     entityNavigation.setCanOpenDoors(true);
/*  94 */     if (this.targetPath == null) {
/*  95 */       Vec3d vec3d2 = NoPenaltyTargeting.findTo(this.mob, 10, 7, Vec3d.ofBottomCenter((Vec3i)this.target), 1.5707963705062866D);
/*  96 */       if (vec3d2 == null) {
/*  97 */         return false;
/*     */       }
/*     */       
/* 100 */       entityNavigation.setCanOpenDoors(this.doorPassingThroughGetter.getAsBoolean());
/* 101 */       this.targetPath = this.mob.getNavigation().findPathTo(vec3d2.x, vec3d2.y, vec3d2.z, 0);
/* 102 */       entityNavigation.setCanOpenDoors(true);
/* 103 */       if (this.targetPath == null) {
/* 104 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 108 */     for (int i = 0; i < this.targetPath.getLength(); i++) {
/* 109 */       PathNode pathNode = this.targetPath.getNode(i);
/* 110 */       BlockPos blockPos2 = new BlockPos(pathNode.x, pathNode.y + 1, pathNode.z);
/* 111 */       if (DoorBlock.canOpenByHand(this.mob.getWorld(), blockPos2)) {
/* 112 */         this.targetPath = this.mob.getNavigation().findPathTo(pathNode.x, pathNode.y, pathNode.z, 0);
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/* 117 */     return (this.targetPath != null);
/*     */   }
/*     */ 
/*     */   
/*     */   private final int distance;
/*     */   
/*     */   private final BooleanSupplier doorPassingThroughGetter;
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/* 127 */     return this.mob.getNavigation().isIdle() ? false : (!this.target.isWithinDistance((Position)this.mob.getPos(), (this.mob.getWidth() + this.distance)));
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/* 132 */     this.mob.getNavigation().startMovingAlong(this.targetPath, this.speed);
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/* 137 */     if (this.mob.getNavigation().isIdle() || this.target.isWithinDistance((Position)this.mob.getPos(), this.distance)) {
/* 138 */       this.visitedTargets.add(this.target);
/*     */     }
/*     */   }
/*     */   
/*     */   private boolean shouldVisit(BlockPos pos) {
/* 143 */     for (BlockPos blockPos : this.visitedTargets) {
/* 144 */       if (Objects.equals(pos, blockPos)) {
/* 145 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 149 */     return true;
/*     */   }
/*     */   
/*     */   private void forgetOldTarget() {
/* 153 */     if (this.visitedTargets.size() > 15)
/* 154 */       this.visitedTargets.remove(0); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\MoveThroughVillageGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */