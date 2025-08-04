/*    */ package net.minecraft.entity.mob;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.entity.effect.StatusEffects;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.ServerWorldAccess;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class HuskEntity
/*    */   extends ZombieEntity {
/*    */   public HuskEntity(EntityType<? extends HuskEntity> entityType, World world) {
/* 22 */     super((EntityType)entityType, world);
/*    */   }
/*    */   
/*    */   public static boolean canSpawn(EntityType<HuskEntity> type, ServerWorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 26 */     return (canSpawnInDark((EntityType)type, world, spawnReason, pos, random) && (SpawnReason.isAnySpawner(spawnReason) || world.isSkyVisible(pos)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean burnsInDaylight() {
/* 31 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getAmbientSound() {
/* 36 */     return SoundEvents.ENTITY_HUSK_AMBIENT;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getHurtSound(DamageSource source) {
/* 41 */     return SoundEvents.ENTITY_HUSK_HURT;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getDeathSound() {
/* 46 */     return SoundEvents.ENTITY_HUSK_DEATH;
/*    */   }
/*    */ 
/*    */   
/*    */   protected SoundEvent getStepSound() {
/* 51 */     return SoundEvents.ENTITY_HUSK_STEP;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean tryAttack(ServerWorld world, Entity target) {
/* 56 */     boolean bl = super.tryAttack(world, target);
/* 57 */     if (bl && getMainHandStack().isEmpty() && target instanceof LivingEntity) {
/* 58 */       float f = getWorld().getLocalDifficulty(getBlockPos()).getLocalDifficulty();
/* 59 */       ((LivingEntity)target).addStatusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 140 * (int)f), (Entity)this);
/*    */     } 
/*    */     
/* 62 */     return bl;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canConvertInWater() {
/* 67 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void convertInWater() {
/* 72 */     convertTo(EntityType.ZOMBIE);
/* 73 */     if (!isSilent()) {
/* 74 */       getWorld().syncWorldEvent(null, 1041, getBlockPos(), 0);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemStack getSkull() {
/* 80 */     return ItemStack.EMPTY;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\HuskEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */