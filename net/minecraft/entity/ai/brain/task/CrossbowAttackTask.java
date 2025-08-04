/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.ChargedProjectilesComponent;
/*    */ import net.minecraft.entity.CrossbowUser;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.RangedAttackMob;
/*    */ import net.minecraft.entity.ai.brain.EntityLookTarget;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.entity.projectile.ProjectileUtil;
/*    */ import net.minecraft.item.CrossbowItem;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ 
/*    */ public class CrossbowAttackTask<E extends MobEntity & CrossbowUser, T extends LivingEntity> extends MultiTickTask<E> {
/*    */   private static final int RUN_TIME = 1200;
/*    */   
/*    */   public CrossbowAttackTask() {
/* 24 */     super((Map<MemoryModuleType<?>, MemoryModuleState>)ImmutableMap.of(MemoryModuleType.LOOK_TARGET, MemoryModuleState.REGISTERED, MemoryModuleType.ATTACK_TARGET, MemoryModuleState.VALUE_PRESENT), 1200); this.state = CrossbowState.UNCHARGED;
/*    */   }
/*    */   private int chargingCooldown; private CrossbowState state;
/*    */   protected boolean shouldRun(ServerWorld serverWorld, E mobEntity) {
/* 28 */     LivingEntity livingEntity = getAttackTarget((LivingEntity)mobEntity);
/* 29 */     return (mobEntity.isHolding(Items.CROSSBOW) && TargetUtil.isVisibleInMemory((LivingEntity)mobEntity, livingEntity) && TargetUtil.isTargetWithinAttackRange((MobEntity)mobEntity, livingEntity, 0));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected boolean shouldKeepRunning(ServerWorld serverWorld, E mobEntity, long l) {
/* 35 */     return (mobEntity.getBrain().hasMemoryModule(MemoryModuleType.ATTACK_TARGET) && shouldRun(serverWorld, mobEntity));
/*    */   }
/*    */   
/*    */   protected void keepRunning(ServerWorld serverWorld, E mobEntity, long l) {
/* 39 */     LivingEntity livingEntity = getAttackTarget((LivingEntity)mobEntity);
/* 40 */     setLookTarget((MobEntity)mobEntity, livingEntity);
/* 41 */     tickState(mobEntity, livingEntity);
/*    */   }
/*    */   
/*    */   protected void finishRunning(ServerWorld serverWorld, E mobEntity, long l) {
/* 45 */     if (mobEntity.isUsingItem()) {
/* 46 */       mobEntity.clearActiveItem();
/*    */     }
/*    */     
/* 49 */     if (mobEntity.isHolding(Items.CROSSBOW)) {
/* 50 */       ((CrossbowUser)mobEntity).setCharging(false);
/* 51 */       mobEntity.getActiveItem().set(DataComponentTypes.CHARGED_PROJECTILES, ChargedProjectilesComponent.DEFAULT);
/*    */     } 
/*    */   }
/*    */   
/*    */   private void tickState(E entity, LivingEntity target) {
/* 56 */     if (this.state == CrossbowState.UNCHARGED) {
/* 57 */       entity.setCurrentHand(ProjectileUtil.getHandPossiblyHolding((LivingEntity)entity, Items.CROSSBOW));
/* 58 */       this.state = CrossbowState.CHARGING;
/* 59 */       ((CrossbowUser)entity).setCharging(true);
/* 60 */     } else if (this.state == CrossbowState.CHARGING) {
/* 61 */       if (!entity.isUsingItem()) {
/* 62 */         this.state = CrossbowState.UNCHARGED;
/*    */       }
/*    */       
/* 65 */       int i = entity.getItemUseTime();
/* 66 */       ItemStack itemStack = entity.getActiveItem();
/* 67 */       if (i >= CrossbowItem.getPullTime(itemStack, (LivingEntity)entity)) {
/* 68 */         entity.stopUsingItem();
/* 69 */         this.state = CrossbowState.CHARGED;
/* 70 */         this.chargingCooldown = 20 + entity.getRandom().nextInt(20);
/* 71 */         ((CrossbowUser)entity).setCharging(false);
/*    */       } 
/* 73 */     } else if (this.state == CrossbowState.CHARGED) {
/* 74 */       this.chargingCooldown--;
/* 75 */       if (this.chargingCooldown == 0) {
/* 76 */         this.state = CrossbowState.READY_TO_ATTACK;
/*    */       }
/* 78 */     } else if (this.state == CrossbowState.READY_TO_ATTACK) {
/* 79 */       ((RangedAttackMob)entity).shootAt(target, 1.0F);
/* 80 */       this.state = CrossbowState.UNCHARGED;
/*    */     } 
/*    */   }
/*    */   
/*    */   private void setLookTarget(MobEntity entity, LivingEntity target) {
/* 85 */     entity.getBrain().remember(MemoryModuleType.LOOK_TARGET, new EntityLookTarget((Entity)target, true));
/*    */   }
/*    */   
/*    */   private static LivingEntity getAttackTarget(LivingEntity entity) {
/* 89 */     return entity.getBrain().getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET).get();
/*    */   }
/*    */   
/*    */   private enum CrossbowState {
/*    */     UNCHARGED, CHARGING, CHARGED, READY_TO_ATTACK;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\CrossbowAttackTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */