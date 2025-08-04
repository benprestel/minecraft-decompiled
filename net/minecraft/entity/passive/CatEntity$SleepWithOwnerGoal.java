/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BedBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class SleepWithOwnerGoal
/*     */   extends Goal
/*     */ {
/*     */   private final CatEntity cat;
/*     */   @Nullable
/*     */   private PlayerEntity owner;
/*     */   @Nullable
/*     */   private BlockPos bedPos;
/*     */   private int ticksOnBed;
/*     */   
/*     */   public SleepWithOwnerGoal(CatEntity cat) {
/* 505 */     this.cat = cat;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/* 510 */     if (!this.cat.isTamed())
/* 511 */       return false; 
/* 512 */     if (this.cat.isSitting()) {
/* 513 */       return false;
/*     */     }
/* 515 */     LivingEntity livingEntity = this.cat.getOwner();
/* 516 */     if (livingEntity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)livingEntity;
/* 517 */       this.owner = playerEntity;
/* 518 */       if (!livingEntity.isSleeping()) {
/* 519 */         return false;
/*     */       }
/*     */       
/* 522 */       if (this.cat.squaredDistanceTo((Entity)this.owner) > 100.0D) {
/* 523 */         return false;
/*     */       }
/*     */       
/* 526 */       BlockPos blockPos = this.owner.getBlockPos();
/* 527 */       BlockState blockState = this.cat.getWorld().getBlockState(blockPos);
/* 528 */       if (blockState.isIn(BlockTags.BEDS)) {
/*     */ 
/*     */         
/* 531 */         this.bedPos = blockState.getOrEmpty((Property)BedBlock.FACING).map(direction -> blockPos.offset(direction.getOpposite())).orElseGet(() -> new BlockPos((Vec3i)blockPos));
/* 532 */         return !cannotSleep();
/*     */       }  }
/*     */ 
/*     */     
/* 536 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean cannotSleep() {
/* 541 */     List<CatEntity> list = this.cat.getWorld().getNonSpectatingEntities(CatEntity.class, (new Box(this.bedPos)).expand(2.0D)); for (CatEntity catEntity : list) {
/* 542 */       if (catEntity != this.cat && (catEntity.isInSleepingPose() || catEntity.isHeadDown())) {
/* 543 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 547 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/* 552 */     return (this.cat.isTamed() && !this.cat.isSitting() && this.owner != null && this.owner.isSleeping() && this.bedPos != null && !cannotSleep());
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/* 557 */     if (this.bedPos != null) {
/* 558 */       this.cat.setInSittingPose(false);
/* 559 */       this.cat.getNavigation().startMovingTo(this.bedPos.getX(), this.bedPos.getY(), this.bedPos.getZ(), 1.100000023841858D);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/* 565 */     this.cat.setInSleepingPose(false);
/* 566 */     float f = this.cat.getWorld().getSkyAngle(1.0F);
/* 567 */     if (this.owner.getSleepTimer() >= 100 && f > 0.77D && f < 0.8D && this.cat.getWorld().getRandom().nextFloat() < 0.7D) {
/* 568 */       dropMorningGifts();
/*     */     }
/*     */     
/* 571 */     this.ticksOnBed = 0;
/* 572 */     this.cat.setHeadDown(false);
/* 573 */     this.cat.getNavigation().stop();
/*     */   }
/*     */   
/*     */   private void dropMorningGifts() {
/* 577 */     Random random = this.cat.getRandom();
/* 578 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 579 */     mutable.set(this.cat.isLeashed() ? (Vec3i)this.cat.getLeashHolder().getBlockPos() : (Vec3i)this.cat.getBlockPos());
/* 580 */     this.cat.teleport((mutable.getX() + random.nextInt(11) - 5), (mutable.getY() + random.nextInt(5) - 2), (mutable.getZ() + random.nextInt(11) - 5), false);
/* 581 */     mutable.set((Vec3i)this.cat.getBlockPos());
/* 582 */     this.cat.forEachGiftedItem(getServerWorld((Entity)this.cat), LootTables.CAT_MORNING_GIFT_GAMEPLAY, (world, stack) -> world.spawnEntity((Entity)new ItemEntity((World)world, mutable.getX() - MathHelper.sin(this.cat.bodyYaw * 0.017453292F), mutable.getY(), mutable.getZ() + MathHelper.cos(this.cat.bodyYaw * 0.017453292F), stack)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void tick() {
/* 600 */     if (this.owner != null && this.bedPos != null) {
/* 601 */       this.cat.setInSittingPose(false);
/* 602 */       this.cat.getNavigation().startMovingTo(this.bedPos.getX(), this.bedPos.getY(), this.bedPos.getZ(), 1.100000023841858D);
/* 603 */       if (this.cat.squaredDistanceTo((Entity)this.owner) < 2.5D) {
/* 604 */         this.ticksOnBed++;
/* 605 */         if (this.ticksOnBed > getTickCount(16)) {
/* 606 */           this.cat.setInSleepingPose(true);
/* 607 */           this.cat.setHeadDown(false);
/*     */         } else {
/* 609 */           this.cat.lookAtEntity((Entity)this.owner, 45.0F, 45.0F);
/* 610 */           this.cat.setHeadDown(true);
/*     */         } 
/*     */       } else {
/* 613 */         this.cat.setInSleepingPose(false);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\CatEntity$SleepWithOwnerGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */