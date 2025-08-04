/*     */ package net.minecraft.entity.ai.goal;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*     */ import net.minecraft.entity.damage.DamageType;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.BlockView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class EscapeDangerGoal extends Goal {
/*     */   public static final int RANGE_Y = 1;
/*     */   protected final PathAwareEntity mob;
/*     */   protected final double speed;
/*     */   protected double targetX;
/*     */   protected double targetY;
/*     */   protected double targetZ;
/*     */   protected boolean active;
/*     */   private final Function<PathAwareEntity, TagKey<DamageType>> entityToDangerousDamageTypes;
/*     */   
/*     */   public EscapeDangerGoal(PathAwareEntity mob, double speed) {
/*  28 */     this(mob, speed, DamageTypeTags.PANIC_CAUSES);
/*     */   }
/*     */   
/*     */   public EscapeDangerGoal(PathAwareEntity mob, double speed, TagKey<DamageType> dangerousDamageTypes) {
/*  32 */     this(mob, speed, entity -> tagKey);
/*     */   }
/*     */   
/*     */   public EscapeDangerGoal(PathAwareEntity mob, double speed, Function<PathAwareEntity, TagKey<DamageType>> entityToDangerousDamageTypes) {
/*  36 */     this.mob = mob;
/*  37 */     this.speed = speed;
/*  38 */     this.entityToDangerousDamageTypes = entityToDangerousDamageTypes;
/*  39 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/*  44 */     if (!isInDanger()) {
/*  45 */       return false;
/*     */     }
/*  47 */     if (this.mob.isOnFire()) {
/*  48 */       BlockPos blockPos = locateClosestWater((BlockView)this.mob.getWorld(), (Entity)this.mob, 5);
/*  49 */       if (blockPos != null) {
/*  50 */         this.targetX = blockPos.getX();
/*  51 */         this.targetY = blockPos.getY();
/*  52 */         this.targetZ = blockPos.getZ();
/*  53 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/*  57 */     return findTarget();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isInDanger() {
/*  62 */     return (this.mob.getRecentDamageSource() != null && this.mob.getRecentDamageSource().isIn(this.entityToDangerousDamageTypes.apply(this.mob)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean findTarget() {
/*  67 */     Vec3d vec3d = NoPenaltyTargeting.find(this.mob, 5, 4);
/*  68 */     if (vec3d == null) {
/*  69 */       return false;
/*     */     }
/*  71 */     this.targetX = vec3d.x;
/*  72 */     this.targetY = vec3d.y;
/*  73 */     this.targetZ = vec3d.z;
/*  74 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isActive() {
/*  79 */     return this.active;
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/*  84 */     this.mob.getNavigation().startMovingTo(this.targetX, this.targetY, this.targetZ, this.speed);
/*  85 */     this.active = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/*  90 */     this.active = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/*  95 */     return !this.mob.getNavigation().isIdle();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected BlockPos locateClosestWater(BlockView world, Entity entity, int rangeX) {
/* 100 */     BlockPos blockPos = entity.getBlockPos();
/* 101 */     if (!world.getBlockState(blockPos).getCollisionShape(world, blockPos).isEmpty())
/* 102 */       return null; 
/* 103 */     return BlockPos.findClosest(entity.getBlockPos(), rangeX, 1, pos -> blockView.getFluidState(pos).isIn(FluidTags.WATER)).orElse(null);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\EscapeDangerGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */