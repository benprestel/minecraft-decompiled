/*    */ package net.minecraft.entity.mob;
/*    */ 
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.entity.effect.StatusEffects;
/*    */ import net.minecraft.entity.projectile.ArrowEntity;
/*    */ import net.minecraft.entity.projectile.PersistentProjectileEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.ServerWorldAccess;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class StrayEntity extends AbstractSkeletonEntity {
/*    */   public StrayEntity(EntityType<? extends StrayEntity> entityType, World world) {
/* 22 */     super((EntityType)entityType, world);
/*    */   }
/*    */   
/*    */   public static boolean canSpawn(EntityType<StrayEntity> type, ServerWorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 26 */     BlockPos blockPos = pos;
/*    */     
/*    */     do {
/* 29 */       blockPos = blockPos.up();
/* 30 */     } while (world.getBlockState(blockPos).isOf(Blocks.POWDER_SNOW));
/*    */     
/* 32 */     return (canSpawnInDark((EntityType)type, world, spawnReason, pos, random) && (SpawnReason.isAnySpawner(spawnReason) || world.isSkyVisible(blockPos.down())));
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getAmbientSound() {
/* 37 */     return SoundEvents.ENTITY_STRAY_AMBIENT;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getHurtSound(DamageSource source) {
/* 42 */     return SoundEvents.ENTITY_STRAY_HURT;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getDeathSound() {
/* 47 */     return SoundEvents.ENTITY_STRAY_DEATH;
/*    */   }
/*    */ 
/*    */   
/*    */   SoundEvent getStepSound() {
/* 52 */     return SoundEvents.ENTITY_STRAY_STEP;
/*    */   }
/*    */ 
/*    */   
/*    */   protected PersistentProjectileEntity createArrowProjectile(ItemStack arrow, float damageModifier, @Nullable ItemStack shotFrom) {
/* 57 */     PersistentProjectileEntity persistentProjectileEntity = super.createArrowProjectile(arrow, damageModifier, shotFrom);
/* 58 */     if (persistentProjectileEntity instanceof ArrowEntity) {
/* 59 */       ((ArrowEntity)persistentProjectileEntity).addEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 600));
/*    */     }
/*    */     
/* 62 */     return persistentProjectileEntity;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\StrayEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */