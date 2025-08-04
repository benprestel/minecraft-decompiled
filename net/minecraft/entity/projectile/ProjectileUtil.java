/*     */ package net.minecraft.entity.projectile;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.item.ArrowItem;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.hit.EntityHitResult;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.RaycastContext;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class ProjectileUtil {
/*     */   public static final float DEFAULT_MARGIN = 0.3F;
/*     */   
/*     */   public static HitResult getCollision(Entity entity, Predicate<Entity> predicate) {
/*  25 */     Vec3d vec3d = entity.getVelocity();
/*  26 */     World world = entity.getWorld();
/*  27 */     Vec3d vec3d2 = entity.getPos();
/*  28 */     return getCollision(vec3d2, entity, predicate, vec3d, world, getToleranceMargin(entity), RaycastContext.ShapeType.COLLIDER);
/*     */   }
/*     */   
/*     */   public static HitResult getCollision(Entity entity, Predicate<Entity> predicate, RaycastContext.ShapeType raycastShapeType) {
/*  32 */     Vec3d vec3d = entity.getVelocity();
/*  33 */     World world = entity.getWorld();
/*  34 */     Vec3d vec3d2 = entity.getPos();
/*  35 */     return getCollision(vec3d2, entity, predicate, vec3d, world, getToleranceMargin(entity), raycastShapeType);
/*     */   }
/*     */   
/*     */   public static HitResult getCollision(Entity entity, Predicate<Entity> predicate, double range) {
/*  39 */     Vec3d vec3d = entity.getRotationVec(0.0F).multiply(range);
/*  40 */     World world = entity.getWorld();
/*  41 */     Vec3d vec3d2 = entity.getEyePos();
/*  42 */     return getCollision(vec3d2, entity, predicate, vec3d, world, 0.0F, RaycastContext.ShapeType.COLLIDER);
/*     */   }
/*     */ 
/*     */   
/*     */   private static HitResult getCollision(Vec3d pos, Entity entity, Predicate<Entity> predicate, Vec3d velocity, World world, float margin, RaycastContext.ShapeType raycastShapeType) {
/*     */     EntityHitResult entityHitResult1;
/*  48 */     Vec3d vec3d = pos.add(velocity);
/*  49 */     BlockHitResult blockHitResult = world.getCollisionsIncludingWorldBorder(new RaycastContext(pos, vec3d, raycastShapeType, RaycastContext.FluidHandling.NONE, entity));
/*  50 */     if (blockHitResult.getType() != HitResult.Type.MISS) {
/*  51 */       vec3d = blockHitResult.getPos();
/*     */     }
/*     */     
/*  54 */     EntityHitResult entityHitResult2 = getEntityCollision(world, entity, pos, vec3d, entity.getBoundingBox().stretch(velocity).expand(1.0D), predicate, margin);
/*  55 */     if (entityHitResult2 != null) {
/*  56 */       entityHitResult1 = entityHitResult2;
/*     */     }
/*     */     
/*  59 */     return (HitResult)entityHitResult1;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static EntityHitResult raycast(Entity entity, Vec3d min, Vec3d max, Box box, Predicate<Entity> predicate, double maxDistance) {
/*  64 */     World world = entity.getWorld();
/*  65 */     double d = maxDistance;
/*  66 */     Entity entity2 = null;
/*  67 */     Vec3d vec3d = null;
/*     */     
/*  69 */     for (Entity entity3 : world.getOtherEntities(entity, box, predicate)) {
/*  70 */       Box box2 = entity3.getBoundingBox().expand(entity3.getTargetingMargin());
/*  71 */       Optional<Vec3d> optional = box2.raycast(min, max);
/*  72 */       if (box2.contains(min)) {
/*  73 */         if (d >= 0.0D) {
/*  74 */           entity2 = entity3;
/*  75 */           vec3d = optional.orElse(min);
/*  76 */           d = 0.0D;
/*     */         }  continue;
/*  78 */       }  if (optional.isPresent()) {
/*  79 */         Vec3d vec3d2 = optional.get();
/*  80 */         double e = min.squaredDistanceTo(vec3d2);
/*  81 */         if (e < d || d == 0.0D) {
/*  82 */           if (entity3.getRootVehicle() == entity.getRootVehicle()) {
/*  83 */             if (d == 0.0D) {
/*  84 */               entity2 = entity3;
/*  85 */               vec3d = vec3d2;
/*     */             }  continue;
/*     */           } 
/*  88 */           entity2 = entity3;
/*  89 */           vec3d = vec3d2;
/*  90 */           d = e;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  96 */     return (entity2 == null) ? null : new EntityHitResult(entity2, vec3d);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static EntityHitResult getEntityCollision(World world, ProjectileEntity projectile, Vec3d min, Vec3d max, Box box, Predicate<Entity> predicate) {
/* 101 */     return getEntityCollision(world, projectile, min, max, box, predicate, getToleranceMargin(projectile));
/*     */   }
/*     */   
/*     */   public static float getToleranceMargin(Entity entity) {
/* 105 */     return Math.max(0.0F, Math.min(0.3F, (entity.age - 2) / 20.0F));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static EntityHitResult getEntityCollision(World world, Entity entity, Vec3d min, Vec3d max, Box box, Predicate<Entity> predicate, float margin) {
/* 110 */     double d = Double.MAX_VALUE;
/* 111 */     Optional<Vec3d> optional = Optional.empty();
/* 112 */     Entity entity2 = null;
/*     */     
/* 114 */     for (Entity entity3 : world.getOtherEntities(entity, box, predicate)) {
/* 115 */       Box box2 = entity3.getBoundingBox().expand(margin);
/* 116 */       Optional<Vec3d> optional2 = box2.raycast(min, max);
/* 117 */       if (optional2.isPresent()) {
/* 118 */         double e = min.squaredDistanceTo(optional2.get());
/* 119 */         if (e < d) {
/* 120 */           entity2 = entity3;
/* 121 */           d = e;
/* 122 */           optional = optional2;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 127 */     return (entity2 == null) ? null : new EntityHitResult(entity2, optional.get());
/*     */   }
/*     */   
/*     */   public static void setRotationFromVelocity(Entity entity, float tickProgress) {
/* 131 */     Vec3d vec3d = entity.getVelocity();
/* 132 */     if (vec3d.lengthSquared() == 0.0D)
/* 133 */       return;  double d = vec3d.horizontalLength();
/* 134 */     entity.setYaw((float)(MathHelper.atan2(vec3d.z, vec3d.x) * 57.2957763671875D) + 90.0F);
/* 135 */     entity.setPitch((float)(MathHelper.atan2(d, vec3d.y) * 57.2957763671875D) - 90.0F);
/*     */     
/* 137 */     while (entity.getPitch() - entity.lastPitch < -180.0F) {
/* 138 */       entity.lastPitch -= 360.0F;
/*     */     }
/*     */     
/* 141 */     while (entity.getPitch() - entity.lastPitch >= 180.0F) {
/* 142 */       entity.lastPitch += 360.0F;
/*     */     }
/*     */     
/* 145 */     while (entity.getYaw() - entity.lastYaw < -180.0F) {
/* 146 */       entity.lastYaw -= 360.0F;
/*     */     }
/*     */     
/* 149 */     while (entity.getYaw() - entity.lastYaw >= 180.0F) {
/* 150 */       entity.lastYaw += 360.0F;
/*     */     }
/*     */     
/* 153 */     entity.setPitch(MathHelper.lerp(tickProgress, entity.lastPitch, entity.getPitch()));
/* 154 */     entity.setYaw(MathHelper.lerp(tickProgress, entity.lastYaw, entity.getYaw()));
/*     */   }
/*     */ 
/*     */   
/*     */   public static Hand getHandPossiblyHolding(LivingEntity entity, Item item) {
/* 159 */     return entity.getMainHandStack().isOf(item) ? Hand.MAIN_HAND : Hand.OFF_HAND;
/*     */   }
/*     */   
/*     */   public static PersistentProjectileEntity createArrowProjectile(LivingEntity entity, ItemStack stack, float damageModifier, @Nullable ItemStack bow) {
/* 163 */     ArrowItem arrowItem = (stack.getItem() instanceof ArrowItem) ? (ArrowItem)stack.getItem() : (ArrowItem)Items.ARROW;
/* 164 */     PersistentProjectileEntity persistentProjectileEntity = arrowItem.createArrow(entity.getWorld(), stack, entity, bow);
/* 165 */     persistentProjectileEntity.applyDamageModifier(damageModifier);
/* 166 */     return persistentProjectileEntity;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\ProjectileUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */