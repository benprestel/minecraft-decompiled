/*     */ package net.minecraft.entity.ai.goal;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.ItemEnchantmentsComponent;
/*     */ import net.minecraft.enchantment.provider.EnchantmentProviders;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LightningEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.mob.SkeletonEntity;
/*     */ import net.minecraft.entity.mob.SkeletonHorseEntity;
/*     */ import net.minecraft.entity.passive.AbstractHorseEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SkeletonHorseTrapTriggerGoal extends Goal {
/*     */   public SkeletonHorseTrapTriggerGoal(SkeletonHorseEntity skeletonHorse) {
/*  24 */     this.skeletonHorse = skeletonHorse;
/*     */   }
/*     */   private final SkeletonHorseEntity skeletonHorse;
/*     */   
/*     */   public boolean canStart() {
/*  29 */     return this.skeletonHorse.getWorld().isPlayerInRange(this.skeletonHorse.getX(), this.skeletonHorse.getY(), this.skeletonHorse.getZ(), 10.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  34 */     ServerWorld serverWorld = (ServerWorld)this.skeletonHorse.getWorld();
/*  35 */     LocalDifficulty localDifficulty = serverWorld.getLocalDifficulty(this.skeletonHorse.getBlockPos());
/*  36 */     this.skeletonHorse.setTrapped(false);
/*  37 */     this.skeletonHorse.setTame(true);
/*  38 */     this.skeletonHorse.setBreedingAge(0);
/*  39 */     LightningEntity lightningEntity = (LightningEntity)EntityType.LIGHTNING_BOLT.create((World)serverWorld, SpawnReason.TRIGGERED);
/*  40 */     if (lightningEntity == null)
/*  41 */       return;  lightningEntity.refreshPositionAfterTeleport(this.skeletonHorse.getX(), this.skeletonHorse.getY(), this.skeletonHorse.getZ());
/*  42 */     lightningEntity.setCosmetic(true);
/*  43 */     serverWorld.spawnEntity((Entity)lightningEntity);
/*  44 */     SkeletonEntity skeletonEntity = getSkeleton(localDifficulty, (AbstractHorseEntity)this.skeletonHorse);
/*  45 */     if (skeletonEntity == null)
/*  46 */       return;  skeletonEntity.startRiding((Entity)this.skeletonHorse);
/*  47 */     serverWorld.spawnEntityAndPassengers((Entity)skeletonEntity);
/*     */     
/*  49 */     for (int i = 0; i < 3; i++) {
/*  50 */       AbstractHorseEntity abstractHorseEntity = getHorse(localDifficulty);
/*  51 */       if (abstractHorseEntity != null) {
/*  52 */         SkeletonEntity skeletonEntity2 = getSkeleton(localDifficulty, abstractHorseEntity);
/*  53 */         if (skeletonEntity2 != null) {
/*  54 */           skeletonEntity2.startRiding((Entity)abstractHorseEntity);
/*  55 */           abstractHorseEntity.addVelocity(this.skeletonHorse.getRandom().nextTriangular(0.0D, 1.1485D), 0.0D, this.skeletonHorse.getRandom().nextTriangular(0.0D, 1.1485D));
/*     */ 
/*     */           
/*  58 */           serverWorld.spawnEntityAndPassengers((Entity)abstractHorseEntity);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private AbstractHorseEntity getHorse(LocalDifficulty localDifficulty) {
/*  68 */     SkeletonHorseEntity skeletonHorseEntity = (SkeletonHorseEntity)EntityType.SKELETON_HORSE.create(this.skeletonHorse.getWorld(), SpawnReason.TRIGGERED);
/*  69 */     if (skeletonHorseEntity != null) {
/*  70 */       skeletonHorseEntity.initialize((ServerWorldAccess)this.skeletonHorse.getWorld(), localDifficulty, SpawnReason.TRIGGERED, null);
/*  71 */       skeletonHorseEntity.setPosition(this.skeletonHorse.getX(), this.skeletonHorse.getY(), this.skeletonHorse.getZ());
/*  72 */       skeletonHorseEntity.timeUntilRegen = 60;
/*  73 */       skeletonHorseEntity.setPersistent();
/*  74 */       skeletonHorseEntity.setTame(true);
/*  75 */       skeletonHorseEntity.setBreedingAge(0);
/*     */     } 
/*     */     
/*  78 */     return (AbstractHorseEntity)skeletonHorseEntity;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private SkeletonEntity getSkeleton(LocalDifficulty localDifficulty, AbstractHorseEntity vehicle) {
/*  83 */     SkeletonEntity skeletonEntity = (SkeletonEntity)EntityType.SKELETON.create(vehicle.getWorld(), SpawnReason.TRIGGERED);
/*  84 */     if (skeletonEntity != null) {
/*  85 */       skeletonEntity.initialize((ServerWorldAccess)vehicle.getWorld(), localDifficulty, SpawnReason.TRIGGERED, null);
/*  86 */       skeletonEntity.setPosition(vehicle.getX(), vehicle.getY(), vehicle.getZ());
/*  87 */       skeletonEntity.timeUntilRegen = 60;
/*  88 */       skeletonEntity.setPersistent();
/*  89 */       if (skeletonEntity.getEquippedStack(EquipmentSlot.HEAD).isEmpty()) {
/*  90 */         skeletonEntity.equipStack(EquipmentSlot.HEAD, new ItemStack((ItemConvertible)Items.IRON_HELMET));
/*     */       }
/*     */       
/*  93 */       enchantEquipment(skeletonEntity, EquipmentSlot.MAINHAND, localDifficulty);
/*  94 */       enchantEquipment(skeletonEntity, EquipmentSlot.HEAD, localDifficulty);
/*     */     } 
/*     */     
/*  97 */     return skeletonEntity;
/*     */   }
/*     */   
/*     */   private void enchantEquipment(SkeletonEntity rider, EquipmentSlot slot, LocalDifficulty localDifficulty) {
/* 101 */     ItemStack itemStack = rider.getEquippedStack(slot);
/* 102 */     itemStack.set(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT);
/*     */     
/* 104 */     EnchantmentHelper.applyEnchantmentProvider(itemStack, rider.getWorld().getRegistryManager(), EnchantmentProviders.MOB_SPAWN_EQUIPMENT, localDifficulty, rider.getRandom());
/*     */     
/* 106 */     rider.equipStack(slot, itemStack);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\SkeletonHorseTrapTriggerGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */