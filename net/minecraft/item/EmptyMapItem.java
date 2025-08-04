/*    */ package net.minecraft.item;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class EmptyMapItem extends Item {
/*    */   public EmptyMapItem(Item.Settings settings) {
/* 13 */     super(settings);
/*    */   }
/*    */   
/*    */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/*    */     ServerWorld serverWorld;
/* 18 */     ItemStack itemStack = user.getStackInHand(hand);
/* 19 */     if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/*    */        }
/*    */     
/*    */     else
/*    */     
/*    */     { 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 34 */       return (ActionResult)ActionResult.SUCCESS; }  itemStack.decrementUnlessCreative(1, (LivingEntity)user); user.incrementStat(Stats.USED.getOrCreateStat(this)); serverWorld.playSoundFromEntity(null, (Entity)user, SoundEvents.UI_CARTOGRAPHY_TABLE_TAKE_RESULT, user.getSoundCategory(), 1.0F, 1.0F); ItemStack itemStack2 = FilledMapItem.createMap(serverWorld, user.getBlockX(), user.getBlockZ(), (byte)0, true, false); if (itemStack.isEmpty()) return (ActionResult)ActionResult.SUCCESS.withNewHandStack(itemStack2);  if (!user.getInventory().insertStack(itemStack2.copy())) user.dropItem(itemStack2, false);  return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\EmptyMapItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */