/*    */ package net.minecraft.entity.projectile;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.AreaEffectCloudEntity;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.entity.effect.StatusEffects;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.util.hit.EntityHitResult;
/*    */ import net.minecraft.util.hit.HitResult;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class DragonFireballEntity
/*    */   extends ExplosiveProjectileEntity {
/*    */   public static final float DAMAGE_RANGE = 4.0F;
/*    */   
/*    */   public DragonFireballEntity(EntityType<? extends DragonFireballEntity> entityType, World world) {
/* 22 */     super((EntityType)entityType, world);
/*    */   }
/*    */   
/*    */   public DragonFireballEntity(World world, LivingEntity owner, Vec3d velocity) {
/* 26 */     super(EntityType.DRAGON_FIREBALL, owner, velocity, world);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onCollision(HitResult hitResult) {
/* 31 */     super.onCollision(hitResult);
/* 32 */     if (hitResult.getType() == HitResult.Type.ENTITY && isOwner(((EntityHitResult)hitResult).getEntity()))
/* 33 */       return;  if (!(getWorld()).isClient) {
/* 34 */       List<LivingEntity> list = getWorld().getNonSpectatingEntities(LivingEntity.class, getBoundingBox().expand(4.0D, 2.0D, 4.0D));
/* 35 */       AreaEffectCloudEntity areaEffectCloudEntity = new AreaEffectCloudEntity(getWorld(), getX(), getY(), getZ());
/* 36 */       Entity entity = getOwner();
/* 37 */       if (entity instanceof LivingEntity) {
/* 38 */         areaEffectCloudEntity.setOwner((LivingEntity)entity);
/*    */       }
/*    */       
/* 41 */       areaEffectCloudEntity.setParticleType((ParticleEffect)ParticleTypes.DRAGON_BREATH);
/* 42 */       areaEffectCloudEntity.setRadius(3.0F);
/* 43 */       areaEffectCloudEntity.setDuration(600);
/* 44 */       areaEffectCloudEntity.setRadiusGrowth((7.0F - areaEffectCloudEntity.getRadius()) / areaEffectCloudEntity.getDuration());
/* 45 */       areaEffectCloudEntity.setPotionDurationScale(0.25F);
/* 46 */       areaEffectCloudEntity.addEffect(new StatusEffectInstance(StatusEffects.INSTANT_DAMAGE, 1, 1));
/* 47 */       if (!list.isEmpty()) {
/* 48 */         for (LivingEntity livingEntity : list) {
/* 49 */           double d = squaredDistanceTo((Entity)livingEntity);
/* 50 */           if (d < 16.0D) {
/* 51 */             areaEffectCloudEntity.setPosition(livingEntity.getX(), livingEntity.getY(), livingEntity.getZ());
/*    */             
/*    */             break;
/*    */           } 
/*    */         } 
/*    */       }
/* 57 */       getWorld().syncWorldEvent(2006, getBlockPos(), isSilent() ? -1 : 1);
/* 58 */       getWorld().spawnEntity((Entity)areaEffectCloudEntity);
/* 59 */       discard();
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected ParticleEffect getParticleType() {
/* 66 */     return (ParticleEffect)ParticleTypes.DRAGON_BREATH;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isBurning() {
/* 71 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\DragonFireballEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */