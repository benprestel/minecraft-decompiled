/*    */ package net.minecraft.entity;
/*    */ import net.minecraft.enchantment.EnchantmentHelper;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class DamageUtil {
/*    */   public static final float field_29962 = 20.0F;
/*    */   public static final float field_29963 = 25.0F;
/*    */   public static final float field_29964 = 2.0F;
/*    */   public static final float field_29965 = 0.2F;
/*    */   private static final int field_29966 = 4;
/*    */   
/*    */   public static float getDamageLeft(LivingEntity armorWearer, float damageAmount, DamageSource damageSource, float armor, float armorToughness) {
/* 17 */     float f = 2.0F + armorToughness / 4.0F;
/* 18 */     float g = MathHelper.clamp(armor - damageAmount / f, armor * 0.2F, 20.0F);
/* 19 */     float h = g / 25.0F;
/* 20 */     ItemStack itemStack = damageSource.getWeaponStack();
/*    */     
/* 22 */     if (itemStack != null) { World world = armorWearer.getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 23 */         float f2 = MathHelper.clamp(EnchantmentHelper.getArmorEffectiveness(serverWorld, itemStack, armorWearer, damageSource, h), 0.0F, 1.0F);
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 28 */         float j = 1.0F - f2;
/* 29 */         return damageAmount * j; }  }  float i = h; float f1 = 1.0F - i; return damageAmount * f1;
/*    */   }
/*    */   
/*    */   public static float getInflictedDamage(float damageDealt, float protection) {
/* 33 */     float f = MathHelper.clamp(protection, 0.0F, 20.0F);
/* 34 */     return damageDealt * (1.0F - f / 25.0F);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\DamageUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */