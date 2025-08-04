/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.function.BooleanSupplier;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.BlockView;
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
/*     */ public class GhastMoveControl
/*     */   extends MoveControl
/*     */ {
/*     */   private final MobEntity ghast;
/*     */   private int collisionCheckCooldown;
/*     */   private final boolean happy;
/*     */   private final BooleanSupplier shouldStayStill;
/*     */   
/*     */   public GhastMoveControl(MobEntity ghast, boolean happy, BooleanSupplier shouldStayStill) {
/* 321 */     super(ghast);
/* 322 */     this.ghast = ghast;
/* 323 */     this.happy = happy;
/* 324 */     this.shouldStayStill = shouldStayStill;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 329 */     if (this.shouldStayStill.getAsBoolean()) {
/* 330 */       this.state = MoveControl.State.WAIT;
/* 331 */       this.ghast.stopMovement();
/*     */     } 
/*     */     
/* 334 */     if (this.state != MoveControl.State.MOVE_TO)
/* 335 */       return;  if (this.collisionCheckCooldown-- <= 0) {
/* 336 */       this.collisionCheckCooldown += this.ghast.getRandom().nextInt(5) + 2;
/* 337 */       Vec3d vec3d = new Vec3d(this.targetX - this.ghast.getX(), this.targetY - this.ghast.getY(), this.targetZ - this.ghast.getZ());
/* 338 */       if (willCollide(vec3d)) {
/* 339 */         this.ghast.setVelocity(this.ghast.getVelocity().add(vec3d.normalize().multiply(this.ghast.getAttributeValue(EntityAttributes.FLYING_SPEED) * 5.0D / 3.0D)));
/*     */       } else {
/* 341 */         this.state = MoveControl.State.WAIT;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean willCollide(Vec3d movement) {
/* 348 */     Box box = this.ghast.getBoundingBox();
/* 349 */     Box box2 = box.offset(movement);
/* 350 */     if (this.happy) {
/* 351 */       for (BlockPos blockPos : BlockPos.iterate(box2.expand(1.0D))) {
/* 352 */         if (!canPassThrough((BlockView)this.ghast.getWorld(), (Vec3d)null, (Vec3d)null, blockPos, false, false)) {
/* 353 */           return false;
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 358 */     boolean bl = this.ghast.isTouchingWater();
/* 359 */     boolean bl2 = this.ghast.isInLava();
/* 360 */     Vec3d vec3d = this.ghast.getPos();
/* 361 */     Vec3d vec3d2 = vec3d.add(movement);
/*     */     
/* 363 */     return BlockView.collectCollisionsBetween(vec3d, vec3d2, box2, (pos, version) -> box.contains(pos) ? true : canPassThrough((BlockView)this.ghast.getWorld(), vec3d, vec3d2, pos, bl, bl2));
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean canPassThrough(BlockView world, @Nullable Vec3d oldPos, @Nullable Vec3d newPos, BlockPos blockPos, boolean waterAllowed, boolean lavaAllowed) {
/* 368 */     BlockState blockState = world.getBlockState(blockPos);
/* 369 */     if (blockState.isAir()) {
/* 370 */       return true;
/*     */     }
/* 372 */     boolean bl = (oldPos != null && newPos != null);
/* 373 */     boolean bl2 = bl ? (!this.ghast.collides(oldPos, newPos, blockState.getCollisionShape(world, blockPos).offset(new Vec3d((Vec3i)blockPos)).getBoundingBoxes())) : blockState.getCollisionShape(world, blockPos).isEmpty();
/*     */ 
/*     */     
/* 376 */     if (!this.happy)
/* 377 */       return bl2; 
/* 378 */     if (blockState.isIn(BlockTags.HAPPY_GHAST_AVOIDS)) {
/* 379 */       return false;
/*     */     }
/* 381 */     FluidState fluidState = world.getFluidState(blockPos);
/* 382 */     if (!fluidState.isEmpty() && (!bl || this.ghast.collidesWithFluid(fluidState, blockPos, oldPos, newPos))) {
/* 383 */       if (fluidState.isIn(FluidTags.WATER)) {
/* 384 */         return waterAllowed;
/*     */       }
/*     */       
/* 387 */       if (fluidState.isIn(FluidTags.LAVA)) {
/* 388 */         return lavaAllowed;
/*     */       }
/*     */     } 
/*     */     
/* 392 */     return bl2;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\GhastEntity$GhastMoveControl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */