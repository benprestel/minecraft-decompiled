/*     */ package net.minecraft.entity.raid;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.village.raid.Raid;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PickUpBannerAsLeaderGoal<T extends RaiderEntity>
/*     */   extends Goal
/*     */ {
/*     */   private final T actor;
/*     */   private Int2LongOpenHashMap bannerItemCache;
/*     */   @Nullable
/*     */   private Path path;
/*     */   @Nullable
/*     */   private ItemEntity bannerItemEntity;
/*     */   
/*     */   public PickUpBannerAsLeaderGoal(RaiderEntity raiderEntity, T actor) {
/* 492 */     this.bannerItemCache = new Int2LongOpenHashMap(); this.actor = actor;
/* 493 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/* 498 */     if (shouldStop()) {
/* 499 */       return false;
/*     */     }
/* 501 */     Int2LongOpenHashMap int2LongOpenHashMap = new Int2LongOpenHashMap();
/* 502 */     double d = this.field_52512.getAttributeValue(EntityAttributes.FOLLOW_RANGE);
/*     */     
/* 504 */     List<ItemEntity> list = this.actor.getWorld().getEntitiesByClass(ItemEntity.class, this.actor.getBoundingBox().expand(d, 8.0D, d), RaiderEntity.OBTAINABLE_OMINOUS_BANNER_PREDICATE);
/*     */     
/* 506 */     for (ItemEntity itemEntity : list) {
/* 507 */       long l = this.bannerItemCache.getOrDefault(itemEntity.getId(), Long.MIN_VALUE);
/* 508 */       if (this.field_52512.getWorld().getTime() < l) {
/* 509 */         int2LongOpenHashMap.put(itemEntity.getId(), l); continue;
/*     */       } 
/* 511 */       Path path = this.actor.getNavigation().findPathTo((Entity)itemEntity, 1);
/* 512 */       if (path != null && path.reachesTarget()) {
/* 513 */         this.path = path;
/* 514 */         this.bannerItemEntity = itemEntity;
/* 515 */         return true;
/*     */       } 
/*     */       
/* 518 */       int2LongOpenHashMap.put(itemEntity.getId(), this.field_52512.getWorld().getTime() + 600L);
/*     */     } 
/*     */ 
/*     */     
/* 522 */     this.bannerItemCache = int2LongOpenHashMap;
/* 523 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/* 529 */     if (this.bannerItemEntity == null || this.path == null)
/* 530 */       return false; 
/* 531 */     if (this.bannerItemEntity.isRemoved()) {
/* 532 */       return false;
/*     */     }
/* 534 */     return this.path.isFinished() ? false : (!shouldStop());
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean shouldStop() {
/* 539 */     if (!this.actor.hasActiveRaid())
/* 540 */       return true; 
/* 541 */     if (this.actor.getRaid().isFinished())
/* 542 */       return true; 
/* 543 */     if (!this.actor.canLead()) {
/* 544 */       return true;
/*     */     }
/* 546 */     if (ItemStack.areEqual(this.actor.getEquippedStack(EquipmentSlot.HEAD), Raid.createOminousBanner((RegistryEntryLookup)this.actor.getRegistryManager().getOrThrow(RegistryKeys.BANNER_PATTERN))))
/*     */     {
/* 548 */       return true;
/*     */     }
/* 550 */     RaiderEntity raiderEntity = this.field_52512.raid.getCaptain(this.actor.getWave());
/* 551 */     return (raiderEntity != null && raiderEntity.isAlive());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {
/* 557 */     this.actor.getNavigation().startMovingAlong(this.path, 1.149999976158142D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/* 562 */     this.path = null;
/* 563 */     this.bannerItemEntity = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 568 */     if (this.bannerItemEntity != null && this.bannerItemEntity.isInRange((Entity)this.actor, 1.414D))
/* 569 */       this.actor.loot(castToServerWorld(this.field_52512.getWorld()), this.bannerItemEntity); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\raid\RaiderEntity$PickUpBannerAsLeaderGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */