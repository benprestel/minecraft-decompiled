/*    */ package net.minecraft.entity.projectile;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.mob.BreezeEntity;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class BreezeWindChargeEntity extends AbstractWindChargeEntity {
/*    */   public BreezeWindChargeEntity(EntityType<? extends AbstractWindChargeEntity> entityType, World world) {
/* 14 */     super(entityType, world);
/*    */   }
/*    */   private static final float EXPLOSION_POWER = 3.0F;
/*    */   public BreezeWindChargeEntity(BreezeEntity breeze, World world) {
/* 18 */     super(EntityType.BREEZE_WIND_CHARGE, world, (Entity)breeze, breeze.getX(), breeze.getChargeY(), breeze.getZ());
/*    */   }
/*    */ 
/*    */   
/*    */   protected void createExplosion(Vec3d pos) {
/* 23 */     getWorld().createExplosion(this, null, EXPLOSION_BEHAVIOR, pos.getX(), pos.getY(), pos.getZ(), 3.0F, false, World.ExplosionSourceType.TRIGGER, (ParticleEffect)ParticleTypes.GUST_EMITTER_SMALL, (ParticleEffect)ParticleTypes.GUST_EMITTER_LARGE, (RegistryEntry)SoundEvents.ENTITY_BREEZE_WIND_BURST);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\BreezeWindChargeEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */