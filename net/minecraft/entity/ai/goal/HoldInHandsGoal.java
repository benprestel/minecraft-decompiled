/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.util.Hand;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class HoldInHandsGoal<T extends MobEntity> extends Goal {
/*    */   private final T actor;
/*    */   private final ItemStack item;
/*    */   private final Predicate<? super T> condition;
/*    */   @Nullable
/*    */   private final SoundEvent sound;
/*    */   
/*    */   public HoldInHandsGoal(T actor, ItemStack item, @Nullable SoundEvent sound, Predicate<? super T> condition) {
/* 19 */     this.actor = actor;
/* 20 */     this.item = item;
/* 21 */     this.sound = sound;
/* 22 */     this.condition = condition;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 27 */     return this.condition.test(this.actor);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 32 */     return this.actor.isUsingItem();
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 37 */     this.actor.equipStack(EquipmentSlot.MAINHAND, this.item.copy());
/* 38 */     this.actor.setCurrentHand(Hand.MAIN_HAND);
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 43 */     this.actor.equipStack(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
/* 44 */     if (this.sound != null)
/* 45 */       this.actor.playSound(this.sound, 1.0F, this.actor.getRandom().nextFloat() * 0.2F + 0.9F); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\HoldInHandsGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */