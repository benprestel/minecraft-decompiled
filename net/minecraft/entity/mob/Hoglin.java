/*    */ package net.minecraft.entity.mob;
/*    */ 
/*    */ import net.minecraft.enchantment.EnchantmentHelper;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.attribute.EntityAttributes;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ 
/*    */ public interface Hoglin
/*    */ {
/*    */   public static final int field_30546 = 10;
/*    */   
/*    */   static boolean tryAttack(ServerWorld world, LivingEntity attacker, LivingEntity target) {
/* 17 */     float g, f = (float)attacker.getAttributeValue(EntityAttributes.ATTACK_DAMAGE);
/*    */     
/* 19 */     if (!attacker.isBaby() && (int)f > 0) {
/* 20 */       g = f / 2.0F + world.random.nextInt((int)f);
/*    */     } else {
/* 22 */       g = f;
/*    */     } 
/*    */     
/* 25 */     DamageSource damageSource = attacker.getDamageSources().mobAttack(attacker);
/* 26 */     boolean bl = target.damage(world, damageSource, g);
/* 27 */     if (bl) {
/* 28 */       EnchantmentHelper.onTargetDamaged(world, (Entity)target, damageSource);
/* 29 */       if (!attacker.isBaby()) {
/* 30 */         knockback(attacker, target);
/*    */       }
/*    */     } 
/*    */     
/* 34 */     return bl;
/*    */   } public static final float field_52501 = 0.2F;
/*    */   int getMovementCooldownTicks();
/*    */   static void knockback(LivingEntity attacker, LivingEntity target) {
/* 38 */     double d = attacker.getAttributeValue(EntityAttributes.ATTACK_KNOCKBACK);
/* 39 */     double e = target.getAttributeValue(EntityAttributes.KNOCKBACK_RESISTANCE);
/* 40 */     double f = d - e;
/* 41 */     if (f <= 0.0D)
/* 42 */       return;  double g = target.getX() - attacker.getX();
/* 43 */     double h = target.getZ() - attacker.getZ();
/* 44 */     float i = ((attacker.getWorld()).random.nextInt(21) - 10);
/* 45 */     double j = f * ((attacker.getWorld()).random.nextFloat() * 0.5F + 0.2F);
/* 46 */     Vec3d vec3d = (new Vec3d(g, 0.0D, h)).normalize().multiply(j).rotateY(i);
/* 47 */     double k = f * (attacker.getWorld()).random.nextFloat() * 0.5D;
/* 48 */     target.addVelocity(vec3d.x, k, vec3d.z);
/* 49 */     target.velocityModified = true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\Hoglin.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */