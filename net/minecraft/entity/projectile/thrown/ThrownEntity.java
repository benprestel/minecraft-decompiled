/*     */ package net.minecraft.entity.projectile.thrown;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileUtil;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public abstract class ThrownEntity extends ProjectileEntity {
/*     */   protected ThrownEntity(EntityType<? extends ThrownEntity> entityType, World world) {
/*  19 */     super(entityType, world);
/*     */   }
/*     */   private static final float field_52510 = 12.25F;
/*     */   protected ThrownEntity(EntityType<? extends ThrownEntity> type, double x, double y, double z, World world) {
/*  23 */     this(type, world);
/*  24 */     setPosition(x, y, z);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRender(double distance) {
/*  29 */     if (this.age < 2 && distance < 12.25D) {
/*  30 */       return false;
/*     */     }
/*  32 */     double d = getBoundingBox().getAverageSideLength() * 4.0D;
/*  33 */     if (Double.isNaN(d)) {
/*  34 */       d = 4.0D;
/*     */     }
/*     */     
/*  37 */     d *= 64.0D;
/*  38 */     return (distance < d * d);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canUsePortals(boolean allowVehicles) {
/*  44 */     return true;
/*     */   }
/*     */   
/*     */   public void tick() {
/*     */     Vec3d vec3d;
/*  49 */     tickInitialBubbleColumnCollision();
/*  50 */     applyGravity();
/*  51 */     applyDrag();
/*  52 */     HitResult hitResult = ProjectileUtil.getCollision((Entity)this, this::canHit);
/*     */     
/*  54 */     if (hitResult.getType() != HitResult.Type.MISS) {
/*  55 */       vec3d = hitResult.getPos();
/*     */     } else {
/*  57 */       vec3d = getPos().add(getVelocity());
/*     */     } 
/*     */     
/*  60 */     setPosition(vec3d);
/*  61 */     updateRotation();
/*  62 */     tickBlockCollision();
/*  63 */     super.tick();
/*  64 */     if (hitResult.getType() != HitResult.Type.MISS && isAlive())
/*  65 */       hitOrDeflect(hitResult); 
/*     */   }
/*     */   
/*     */   private void applyDrag() {
/*     */     float g;
/*  70 */     Vec3d vec3d = getVelocity();
/*  71 */     Vec3d vec3d2 = getPos();
/*     */     
/*  73 */     if (isTouchingWater()) {
/*  74 */       for (int i = 0; i < 4; i++) {
/*  75 */         float f = 0.25F;
/*  76 */         getWorld().addParticleClient((ParticleEffect)ParticleTypes.BUBBLE, vec3d2.x - vec3d.x * 0.25D, vec3d2.y - vec3d.y * 0.25D, vec3d2.z - vec3d.z * 0.25D, vec3d.x, vec3d.y, vec3d.z);
/*     */       } 
/*     */ 
/*     */       
/*  80 */       g = 0.8F;
/*     */     } else {
/*  82 */       g = 0.99F;
/*     */     } 
/*     */     
/*  85 */     setVelocity(vec3d.multiply(g));
/*     */   }
/*     */   
/*     */   private void tickInitialBubbleColumnCollision() {
/*  89 */     if (this.firstUpdate) {
/*  90 */       for (BlockPos blockPos : BlockPos.iterate(getBoundingBox())) {
/*  91 */         BlockState blockState = getWorld().getBlockState(blockPos);
/*  92 */         if (blockState.isOf(Blocks.BUBBLE_COLUMN)) {
/*  93 */           blockState.onEntityCollision(getWorld(), blockPos, (Entity)this, EntityCollisionHandler.DUMMY);
/*     */         }
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected double getGravity() {
/* 101 */     return 0.03D;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\thrown\ThrownEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */