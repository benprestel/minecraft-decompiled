/*    */ package net.minecraft.entity.effect;
/*    */ import java.util.function.ToIntFunction;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.entity.mob.SilverfishEntity;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ import org.joml.Vector3f;
/*    */ 
/*    */ class InfestedStatusEffect extends StatusEffect {
/*    */   private final float silverfishChance;
/*    */   
/*    */   protected InfestedStatusEffect(StatusEffectCategory category, int color, float silverfishChance, ToIntFunction<Random> silverfishCountFunction) {
/* 22 */     super(category, color, (ParticleEffect)ParticleTypes.INFESTED);
/* 23 */     this.silverfishChance = silverfishChance;
/* 24 */     this.silverfishCountFunction = silverfishCountFunction;
/*    */   }
/*    */   private final ToIntFunction<Random> silverfishCountFunction;
/*    */   
/*    */   public void onEntityDamage(ServerWorld world, LivingEntity entity, int amplifier, DamageSource source, float amount) {
/* 29 */     if (entity.getRandom().nextFloat() <= this.silverfishChance) {
/* 30 */       int i = this.silverfishCountFunction.applyAsInt(entity.getRandom());
/*    */       
/* 32 */       for (int j = 0; j < i; j++) {
/* 33 */         spawnSilverfish(world, entity, entity.getX(), entity.getY() + entity.getHeight() / 2.0D, entity.getZ());
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   private void spawnSilverfish(ServerWorld world, LivingEntity entity, double x, double y, double z) {
/* 39 */     SilverfishEntity silverfishEntity = (SilverfishEntity)EntityType.SILVERFISH.create((World)world, SpawnReason.TRIGGERED);
/* 40 */     if (silverfishEntity == null)
/* 41 */       return;  Random random = entity.getRandom();
/* 42 */     float f = 1.5707964F;
/* 43 */     float g = MathHelper.nextBetween(random, -1.5707964F, 1.5707964F);
/* 44 */     Vector3f vector3f = entity.getRotationVector().toVector3f().mul(0.3F).mul(1.0F, 1.5F, 1.0F).rotateY(g);
/* 45 */     silverfishEntity.refreshPositionAndAngles(x, y, z, world.getRandom().nextFloat() * 360.0F, 0.0F);
/* 46 */     silverfishEntity.setVelocity(new Vec3d(vector3f));
/* 47 */     world.spawnEntity((Entity)silverfishEntity);
/* 48 */     silverfishEntity.playSoundIfNotSilent(SoundEvents.ENTITY_SILVERFISH_HURT);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\effect\InfestedStatusEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */