/*    */ package net.minecraft.entity.projectile.thrown;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.PotionContentsComponent;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.effect.StatusEffect;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.entity.projectile.ProjectileUtil;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.hit.HitResult;
/*    */ import net.minecraft.util.math.Box;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class SplashPotionEntity extends PotionEntity {
/*    */   public SplashPotionEntity(EntityType<? extends SplashPotionEntity> entityType, World world) {
/* 23 */     super((EntityType)entityType, world);
/*    */   }
/*    */   
/*    */   public SplashPotionEntity(World world, LivingEntity owner, ItemStack stack) {
/* 27 */     super(EntityType.SPLASH_POTION, world, owner, stack);
/*    */   }
/*    */   
/*    */   public SplashPotionEntity(World world, double x, double y, double z, ItemStack stack) {
/* 31 */     super(EntityType.SPLASH_POTION, world, x, y, z, stack);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Item getDefaultItem() {
/* 36 */     return Items.SPLASH_POTION;
/*    */   }
/*    */ 
/*    */   
/*    */   public void spawnAreaEffectCloud(ServerWorld world, ItemStack stack, HitResult hitResult) {
/* 41 */     PotionContentsComponent potionContentsComponent = (PotionContentsComponent)stack.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT);
/* 42 */     float f = ((Float)stack.getOrDefault(DataComponentTypes.POTION_DURATION_SCALE, Float.valueOf(1.0F))).floatValue();
/* 43 */     Iterable<StatusEffectInstance> iterable = potionContentsComponent.getEffects();
/* 44 */     Box box = getBoundingBox().offset(hitResult.getPos().subtract(getPos()));
/* 45 */     Box box2 = box.expand(4.0D, 2.0D, 4.0D);
/* 46 */     List<LivingEntity> list = getWorld().getNonSpectatingEntities(LivingEntity.class, box2);
/* 47 */     float g = ProjectileUtil.getToleranceMargin((Entity)this);
/* 48 */     if (!list.isEmpty()) {
/* 49 */       Entity entity = getEffectCause();
/*    */       
/* 51 */       for (LivingEntity livingEntity : list) {
/* 52 */         if (!livingEntity.isAffectedBySplashPotions())
/* 53 */           continue;  double d = box.squaredMagnitude(livingEntity.getBoundingBox().expand(g));
/* 54 */         if (d < 16.0D) {
/* 55 */           double e = 1.0D - Math.sqrt(d) / 4.0D;
/*    */           
/* 57 */           for (StatusEffectInstance statusEffectInstance : iterable) {
/* 58 */             RegistryEntry<StatusEffect> registryEntry = statusEffectInstance.getEffectType();
/* 59 */             if (((StatusEffect)registryEntry.value()).isInstant()) {
/* 60 */               ((StatusEffect)registryEntry.value()).applyInstantEffect(world, (Entity)this, getOwner(), livingEntity, statusEffectInstance.getAmplifier(), e); continue;
/*    */             } 
/* 62 */             int i = statusEffectInstance.mapDuration(baseDuration -> (int)(d * baseDuration * f + 0.5D));
/*    */             
/* 64 */             StatusEffectInstance statusEffectInstance2 = new StatusEffectInstance(registryEntry, i, statusEffectInstance.getAmplifier(), statusEffectInstance.isAmbient(), statusEffectInstance.shouldShowParticles());
/*    */             
/* 66 */             if (!statusEffectInstance2.isDurationBelow(20))
/* 67 */               livingEntity.addStatusEffect(statusEffectInstance2, entity); 
/*    */           } 
/*    */         } 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\thrown\SplashPotionEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */