/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class PlayWithItemsGoal
/*     */   extends Goal
/*     */ {
/*     */   private int nextPlayingTime;
/*     */   
/*     */   PlayWithItemsGoal(DolphinEntity dolphinEntity) {}
/*     */   
/*     */   public boolean canStart() {
/* 451 */     if (this.nextPlayingTime > this.field_6757.age) {
/* 452 */       return false;
/*     */     }
/* 454 */     List<ItemEntity> list = this.field_6757.getWorld().getEntitiesByClass(ItemEntity.class, this.field_6757.getBoundingBox().expand(8.0D, 8.0D, 8.0D), DolphinEntity.CAN_TAKE);
/*     */     
/* 456 */     return (!list.isEmpty() || !this.field_6757.getEquippedStack(EquipmentSlot.MAINHAND).isEmpty());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {
/* 462 */     List<ItemEntity> list = this.field_6757.getWorld().getEntitiesByClass(ItemEntity.class, this.field_6757.getBoundingBox().expand(8.0D, 8.0D, 8.0D), DolphinEntity.CAN_TAKE);
/*     */     
/* 464 */     if (!list.isEmpty()) {
/* 465 */       this.field_6757.getNavigation().startMovingTo((Entity)list.get(0), 1.2000000476837158D);
/* 466 */       this.field_6757.playSound(SoundEvents.ENTITY_DOLPHIN_PLAY, 1.0F, 1.0F);
/*     */     } 
/*     */     
/* 469 */     this.nextPlayingTime = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/* 474 */     ItemStack itemStack = this.field_6757.getEquippedStack(EquipmentSlot.MAINHAND);
/* 475 */     if (!itemStack.isEmpty()) {
/* 476 */       spitOutItem(itemStack);
/* 477 */       this.field_6757.equipStack(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
/* 478 */       this.nextPlayingTime = this.field_6757.age + DolphinEntity.method_18055(this.field_6757).nextInt(100);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 484 */     List<ItemEntity> list = this.field_6757.getWorld().getEntitiesByClass(ItemEntity.class, this.field_6757.getBoundingBox().expand(8.0D, 8.0D, 8.0D), DolphinEntity.CAN_TAKE);
/*     */     
/* 486 */     ItemStack itemStack = this.field_6757.getEquippedStack(EquipmentSlot.MAINHAND);
/* 487 */     if (!itemStack.isEmpty()) {
/* 488 */       spitOutItem(itemStack);
/* 489 */       this.field_6757.equipStack(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
/* 490 */     } else if (!list.isEmpty()) {
/* 491 */       this.field_6757.getNavigation().startMovingTo((Entity)list.get(0), 1.2000000476837158D);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void spitOutItem(ItemStack stack) {
/* 496 */     if (stack.isEmpty())
/* 497 */       return;  double d = this.field_6757.getEyeY() - 0.30000001192092896D;
/* 498 */     ItemEntity itemEntity = new ItemEntity(this.field_6757.getWorld(), this.field_6757.getX(), d, this.field_6757.getZ(), stack);
/* 499 */     itemEntity.setPickupDelay(40);
/* 500 */     itemEntity.setThrower((Entity)this.field_6757);
/* 501 */     float f = 0.3F;
/* 502 */     float g = DolphinEntity.method_6488(this.field_6757).nextFloat() * 6.2831855F;
/* 503 */     float h = 0.02F * DolphinEntity.method_18054(this.field_6757).nextFloat();
/* 504 */     itemEntity.setVelocity((0.3F * 
/*     */         
/* 506 */         -MathHelper.sin(this.field_6757.getYaw() * 0.017453292F) * MathHelper.cos(this.field_6757.getPitch() * 0.017453292F) + MathHelper.cos(g) * h), (0.3F * 
/*     */ 
/*     */         
/* 509 */         MathHelper.sin(this.field_6757.getPitch() * 0.017453292F) * 1.5F), (0.3F * 
/* 510 */         MathHelper.cos(this.field_6757.getYaw() * 0.017453292F) * MathHelper.cos(this.field_6757.getPitch() * 0.017453292F) + MathHelper.sin(g) * h));
/*     */ 
/*     */     
/* 513 */     this.field_6757.getWorld().spawnEntity((Entity)itemEntity);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\DolphinEntity$PlayWithItemsGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */