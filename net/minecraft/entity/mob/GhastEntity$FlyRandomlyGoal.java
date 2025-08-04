/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Heightmap;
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
/*     */ public class FlyRandomlyGoal
/*     */   extends Goal
/*     */ {
/*     */   private static final int field_59707 = 64;
/*     */   private final MobEntity ghast;
/*     */   private final int blockCheckDistance;
/*     */   
/*     */   public FlyRandomlyGoal(MobEntity ghast) {
/* 218 */     this(ghast, 0);
/*     */   }
/*     */   
/*     */   public FlyRandomlyGoal(MobEntity ghast, int blockCheckDistance) {
/* 222 */     this.ghast = ghast;
/* 223 */     this.blockCheckDistance = blockCheckDistance;
/* 224 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/* 229 */     MoveControl moveControl = this.ghast.getMoveControl();
/* 230 */     if (!moveControl.isMoving()) {
/* 231 */       return true;
/*     */     }
/* 233 */     double d = moveControl.getTargetX() - this.ghast.getX();
/* 234 */     double e = moveControl.getTargetY() - this.ghast.getY();
/* 235 */     double f = moveControl.getTargetZ() - this.ghast.getZ();
/* 236 */     double g = d * d + e * e + f * f;
/* 237 */     return (g < 1.0D || g > 3600.0D);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/* 243 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/* 248 */     Vec3d vec3d = locateTarget(this.ghast, this.blockCheckDistance);
/* 249 */     this.ghast.getMoveControl().moveTo(vec3d.getX(), vec3d.getY(), vec3d.getZ(), 1.0D);
/*     */   }
/*     */   
/*     */   public static Vec3d locateTarget(MobEntity ghast, int blockCheckDistance) {
/* 253 */     World world = ghast.getWorld();
/* 254 */     Random random = ghast.getRandom();
/* 255 */     Vec3d vec3d = ghast.getPos();
/* 256 */     Vec3d vec3d2 = null;
/*     */     
/* 258 */     for (int i = 0; i < 64; i++) {
/* 259 */       vec3d2 = getTargetPos(ghast, vec3d, random);
/* 260 */       if (vec3d2 != null && isTargetValid(world, vec3d2, blockCheckDistance)) {
/* 261 */         return vec3d2;
/*     */       }
/*     */     } 
/*     */     
/* 265 */     if (vec3d2 == null) {
/* 266 */       vec3d2 = addRandom(vec3d, random);
/*     */     }
/*     */     
/* 269 */     BlockPos blockPos = BlockPos.ofFloored((Position)vec3d2);
/* 270 */     int j = world.getTopY(Heightmap.Type.MOTION_BLOCKING, blockPos.getX(), blockPos.getZ());
/* 271 */     if (j < blockPos.getY() && j > world.getBottomY()) {
/* 272 */       vec3d2 = new Vec3d(vec3d2.getX(), ghast.getY() - Math.abs(ghast.getY() - vec3d2.getY()), vec3d2.getZ());
/*     */     }
/*     */     
/* 275 */     return vec3d2;
/*     */   }
/*     */   
/*     */   private static boolean isTargetValid(World world, Vec3d pos, int blockCheckDistance) {
/* 279 */     if (blockCheckDistance <= 0) {
/* 280 */       return true;
/*     */     }
/* 282 */     BlockPos blockPos = BlockPos.ofFloored((Position)pos);
/* 283 */     if (!world.getBlockState(blockPos).isAir()) {
/* 284 */       return false;
/*     */     }
/* 286 */     for (Direction direction : Direction.values()) {
/* 287 */       for (int i = 1; i < blockCheckDistance; i++) {
/* 288 */         BlockPos blockPos2 = blockPos.offset(direction, i);
/* 289 */         if (!world.getBlockState(blockPos2).isAir()) {
/* 290 */           return true;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 295 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static Vec3d addRandom(Vec3d pos, Random random) {
/* 301 */     double d = pos.getX() + ((random.nextFloat() * 2.0F - 1.0F) * 16.0F);
/* 302 */     double e = pos.getY() + ((random.nextFloat() * 2.0F - 1.0F) * 16.0F);
/* 303 */     double f = pos.getZ() + ((random.nextFloat() * 2.0F - 1.0F) * 16.0F);
/* 304 */     return new Vec3d(d, e, f);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static Vec3d getTargetPos(MobEntity ghast, Vec3d pos, Random random) {
/* 309 */     Vec3d vec3d = addRandom(pos, random);
/* 310 */     return (ghast.hasPositionTarget() && !ghast.isInPositionTargetRange(vec3d)) ? null : vec3d;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\GhastEntity$FlyRandomlyGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */