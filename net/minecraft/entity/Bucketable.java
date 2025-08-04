/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.advancement.criterion.Criteria;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.NbtComponent;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.ItemUsage;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface Bucketable
/*    */ {
/*    */   @Deprecated
/*    */   static void copyDataToStack(MobEntity entity, ItemStack stack) {
/* 34 */     stack.copy(DataComponentTypes.CUSTOM_NAME, (ComponentsAccess)entity);
/* 35 */     NbtComponent.set(DataComponentTypes.BUCKET_ENTITY_DATA, stack, nbtCompound -> {
/*    */           if (mobEntity.isAiDisabled()) {
/*    */             nbtCompound.putBoolean("NoAI", mobEntity.isAiDisabled());
/*    */           }
/*    */           if (mobEntity.isSilent()) {
/*    */             nbtCompound.putBoolean("Silent", mobEntity.isSilent());
/*    */           }
/*    */           if (mobEntity.hasNoGravity()) {
/*    */             nbtCompound.putBoolean("NoGravity", mobEntity.hasNoGravity());
/*    */           }
/*    */           if (mobEntity.isGlowingLocal()) {
/*    */             nbtCompound.putBoolean("Glowing", mobEntity.isGlowingLocal());
/*    */           }
/*    */           if (mobEntity.isInvulnerable()) {
/*    */             nbtCompound.putBoolean("Invulnerable", mobEntity.isInvulnerable());
/*    */           }
/*    */           nbtCompound.putFloat("Health", mobEntity.getHealth());
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Deprecated
/*    */   static void copyDataFromNbt(MobEntity entity, NbtCompound nbt) {
/* 62 */     Objects.requireNonNull(entity); nbt.getBoolean("NoAI").ifPresent(entity::setAiDisabled);
/* 63 */     Objects.requireNonNull(entity); nbt.getBoolean("Silent").ifPresent(entity::setSilent);
/* 64 */     Objects.requireNonNull(entity); nbt.getBoolean("NoGravity").ifPresent(entity::setNoGravity);
/* 65 */     Objects.requireNonNull(entity); nbt.getBoolean("Glowing").ifPresent(entity::setGlowing);
/* 66 */     Objects.requireNonNull(entity); nbt.getBoolean("Invulnerable").ifPresent(entity::setInvulnerable);
/* 67 */     Objects.requireNonNull(entity); nbt.getFloat("Health").ifPresent(entity::setHealth);
/*    */   }
/*    */   
/*    */   static <T extends LivingEntity & Bucketable> Optional<ActionResult> tryBucket(PlayerEntity player, Hand hand, T entity) {
/* 71 */     ItemStack itemStack = player.getStackInHand(hand);
/* 72 */     if (itemStack.getItem() == Items.WATER_BUCKET && entity.isAlive()) {
/* 73 */       entity.playSound(((Bucketable)entity).getBucketFillSound(), 1.0F, 1.0F);
/* 74 */       ItemStack itemStack2 = ((Bucketable)entity).getBucketItem();
/* 75 */       ((Bucketable)entity).copyDataToStack(itemStack2);
/* 76 */       ItemStack itemStack3 = ItemUsage.exchangeStack(itemStack, player, itemStack2, false);
/* 77 */       player.setStackInHand(hand, itemStack3);
/* 78 */       World world = entity.getWorld();
/* 79 */       if (!world.isClient) {
/* 80 */         Criteria.FILLED_BUCKET.trigger((ServerPlayerEntity)player, itemStack2);
/*    */       }
/*    */       
/* 83 */       entity.discard();
/* 84 */       return (Optional)Optional.of(ActionResult.SUCCESS);
/*    */     } 
/* 86 */     return Optional.empty();
/*    */   }
/*    */   
/*    */   boolean isFromBucket();
/*    */   
/*    */   void setFromBucket(boolean paramBoolean);
/*    */   
/*    */   void copyDataToStack(ItemStack paramItemStack);
/*    */   
/*    */   void copyDataFromNbt(NbtCompound paramNbtCompound);
/*    */   
/*    */   ItemStack getBucketItem();
/*    */   
/*    */   SoundEvent getBucketFillSound();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\Bucketable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */