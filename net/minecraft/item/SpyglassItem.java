/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.consume.UseAction;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class SpyglassItem extends Item {
/*    */   public static final int MAX_USE_TIME = 1200;
/*    */   public static final float FOV_MULTIPLIER = 0.1F;
/*    */   
/*    */   public SpyglassItem(Item.Settings settings) {
/* 17 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMaxUseTime(ItemStack stack, LivingEntity user) {
/* 22 */     return 1200;
/*    */   }
/*    */ 
/*    */   
/*    */   public UseAction getUseAction(ItemStack stack) {
/* 27 */     return UseAction.SPYGLASS;
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/* 32 */     user.playSound(SoundEvents.ITEM_SPYGLASS_USE, 1.0F, 1.0F);
/* 33 */     user.incrementStat(Stats.USED.getOrCreateStat(this));
/* 34 */     return ItemUsage.consumeHeldItem(world, user, hand);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
/* 39 */     playStopUsingSound(user);
/* 40 */     return stack;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) {
/* 45 */     playStopUsingSound(user);
/* 46 */     return true;
/*    */   }
/*    */   
/*    */   private void playStopUsingSound(LivingEntity user) {
/* 50 */     user.playSound(SoundEvents.ITEM_SPYGLASS_STOP_USING, 1.0F, 1.0F);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\SpyglassItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */