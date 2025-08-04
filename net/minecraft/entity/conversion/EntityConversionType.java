/*     */ package net.minecraft.entity.conversion;
/*     */ 
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.ZombieEntity;
/*     */ import net.minecraft.entity.passive.PassiveEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.scoreboard.Scoreboard;
/*     */ 
/*     */ public enum EntityConversionType {
/*     */   SINGLE(true) {
/*     */     void setUpNewEntity(MobEntity oldEntity, MobEntity newEntity, EntityConversionContext context) {
/*  22 */       Entity entity = oldEntity.getFirstPassenger();
/*  23 */       newEntity.copyPositionAndRotation((Entity)oldEntity);
/*  24 */       newEntity.setVelocity(oldEntity.getVelocity());
/*  25 */       if (entity != null) {
/*  26 */         entity.stopRiding();
/*  27 */         entity.ridingCooldown = 0;
/*     */         
/*  29 */         for (Entity entity1 : newEntity.getPassengerList()) {
/*  30 */           entity1.stopRiding();
/*  31 */           entity1.remove(Entity.RemovalReason.DISCARDED);
/*     */         } 
/*     */         
/*  34 */         entity.startRiding((Entity)newEntity);
/*     */       } 
/*     */       
/*  37 */       Entity entity3 = oldEntity.getVehicle();
/*  38 */       if (entity3 != null) {
/*  39 */         oldEntity.stopRiding();
/*  40 */         newEntity.startRiding(entity3);
/*     */       } 
/*     */       
/*  43 */       if (context.keepEquipment()) {
/*  44 */         for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
/*  45 */           ItemStack itemStack = oldEntity.getEquippedStack(equipmentSlot);
/*  46 */           if (!itemStack.isEmpty()) {
/*  47 */             newEntity.equipStack(equipmentSlot, itemStack.copyAndEmpty());
/*  48 */             newEntity.setEquipmentDropChance(equipmentSlot, oldEntity.getEquipmentDropChances().get(equipmentSlot));
/*     */           } 
/*     */         } 
/*     */       }
/*     */       
/*  53 */       newEntity.fallDistance = oldEntity.fallDistance;
/*  54 */       newEntity.setFlag(7, oldEntity.isGliding());
/*  55 */       newEntity.playerHitTimer = oldEntity.playerHitTimer;
/*  56 */       newEntity.hurtTime = oldEntity.hurtTime;
/*  57 */       newEntity.bodyYaw = oldEntity.bodyYaw;
/*  58 */       newEntity.setOnGround(oldEntity.isOnGround());
/*  59 */       Objects.requireNonNull(newEntity); oldEntity.getSleepingPosition().ifPresent(newEntity::setSleepingPosition);
/*  60 */       Entity entity2 = oldEntity.getLeashHolder();
/*  61 */       if (entity2 != null) {
/*  62 */         newEntity.attachLeash(entity2, true);
/*     */       }
/*     */       
/*  65 */       copyData(oldEntity, newEntity, context);
/*     */     }
/*     */   },
/*     */   SPLIT_ON_DEATH(false)
/*     */   {
/*     */     void setUpNewEntity(MobEntity oldEntity, MobEntity newEntity, EntityConversionContext context) {
/*  71 */       Entity entity = oldEntity.getFirstPassenger();
/*  72 */       if (entity != null) {
/*  73 */         entity.stopRiding();
/*     */       }
/*     */       
/*  76 */       Entity entity2 = oldEntity.getLeashHolder();
/*  77 */       if (entity2 != null) {
/*  78 */         oldEntity.detachLeash();
/*     */       }
/*     */       
/*  81 */       copyData(oldEntity, newEntity, context);
/*     */     }
/*     */   };
/*     */   
/*     */   private static final Set<ComponentType<?>> CUSTOM_COMPONENTS;
/*     */   private final boolean discardOldEntity;
/*     */   
/*     */   EntityConversionType(boolean discardOldEntity) {
/*  89 */     this.discardOldEntity = discardOldEntity;
/*     */   }
/*     */   
/*     */   public boolean shouldDiscardOldEntity() {
/*  93 */     return this.discardOldEntity;
/*     */   }
/*     */   
/*     */   abstract void setUpNewEntity(MobEntity paramMobEntity1, MobEntity paramMobEntity2, EntityConversionContext paramEntityConversionContext);
/*     */   
/*     */   void copyData(MobEntity oldEntity, MobEntity newEntity, EntityConversionContext context) {
/*  99 */     newEntity.setAbsorptionAmount(oldEntity.getAbsorptionAmount());
/*     */     
/* 101 */     for (StatusEffectInstance statusEffectInstance : oldEntity.getStatusEffects()) {
/* 102 */       newEntity.addStatusEffect(new StatusEffectInstance(statusEffectInstance));
/*     */     }
/*     */     
/* 105 */     if (oldEntity.isBaby()) {
/* 106 */       newEntity.setBaby(true);
/*     */     }
/*     */     
/* 109 */     if (oldEntity instanceof PassiveEntity) { PassiveEntity passiveEntity = (PassiveEntity)oldEntity; if (newEntity instanceof PassiveEntity) { PassiveEntity passiveEntity2 = (PassiveEntity)newEntity;
/* 110 */         passiveEntity2.setBreedingAge(passiveEntity.getBreedingAge());
/* 111 */         passiveEntity2.forcedAge = passiveEntity.forcedAge;
/* 112 */         passiveEntity2.happyTicksRemaining = passiveEntity.happyTicksRemaining; }
/*     */        }
/*     */     
/* 115 */     Brain<?> brain = oldEntity.getBrain();
/* 116 */     Brain<?> brain2 = newEntity.getBrain();
/* 117 */     if (brain.isMemoryInState(MemoryModuleType.ANGRY_AT, MemoryModuleState.REGISTERED) && brain.hasMemoryModule(MemoryModuleType.ANGRY_AT)) {
/* 118 */       brain2.remember(MemoryModuleType.ANGRY_AT, brain.getOptionalRegisteredMemory(MemoryModuleType.ANGRY_AT));
/*     */     }
/*     */     
/* 121 */     if (context.preserveCanPickUpLoot()) {
/* 122 */       newEntity.setCanPickUpLoot(oldEntity.canPickUpLoot());
/*     */     }
/*     */     
/* 125 */     newEntity.setLeftHanded(oldEntity.isLeftHanded());
/* 126 */     newEntity.setAiDisabled(oldEntity.isAiDisabled());
/* 127 */     if (oldEntity.isPersistent()) {
/* 128 */       newEntity.setPersistent();
/*     */     }
/*     */     
/* 131 */     newEntity.setCustomNameVisible(oldEntity.isCustomNameVisible());
/* 132 */     newEntity.setOnFire(oldEntity.isOnFire());
/* 133 */     newEntity.setInvulnerable(oldEntity.isInvulnerable());
/* 134 */     newEntity.setNoGravity(oldEntity.hasNoGravity());
/* 135 */     newEntity.setPortalCooldown(oldEntity.getPortalCooldown());
/* 136 */     newEntity.setSilent(oldEntity.isSilent());
/* 137 */     Objects.requireNonNull(newEntity); oldEntity.getCommandTags().forEach(newEntity::addCommandTag);
/*     */     
/* 139 */     for (ComponentType<?> componentType : CUSTOM_COMPONENTS) {
/* 140 */       copyComponent(oldEntity, newEntity, componentType);
/*     */     }
/*     */     
/* 143 */     if (context.team() != null) {
/* 144 */       Scoreboard scoreboard = newEntity.getWorld().getScoreboard();
/* 145 */       scoreboard.addScoreHolderToTeam(newEntity.getUuidAsString(), context.team());
/* 146 */       if (oldEntity.getScoreboardTeam() != null && oldEntity.getScoreboardTeam() == context.team()) {
/* 147 */         scoreboard.removeScoreHolderFromTeam(oldEntity.getUuidAsString(), oldEntity.getScoreboardTeam());
/*     */       }
/*     */     } 
/*     */     
/* 151 */     if (oldEntity instanceof ZombieEntity) { ZombieEntity zombieEntity = (ZombieEntity)oldEntity; if (zombieEntity.canBreakDoors() && newEntity instanceof ZombieEntity) { ZombieEntity zombieEntity2 = (ZombieEntity)newEntity;
/* 152 */         zombieEntity2.setCanBreakDoors(true); }
/*     */        }
/*     */   
/*     */   }
/*     */   private static <T> void copyComponent(MobEntity oldEntity, MobEntity newEntity, ComponentType<T> type) {
/* 157 */     T object = (T)oldEntity.get(type);
/* 158 */     if (object != null)
/* 159 */       newEntity.setComponent(type, object); 
/*     */   }
/*     */   
/*     */   static {
/*     */     CUSTOM_COMPONENTS = Set.of(DataComponentTypes.CUSTOM_NAME, DataComponentTypes.CUSTOM_DATA);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\conversion\EntityConversionType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */