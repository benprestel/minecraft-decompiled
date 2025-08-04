/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.projectile.ProjectileEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class EnderPearlItem extends Item {
/*    */   public static float POWER = 1.5F;
/*    */   
/*    */   public EnderPearlItem(Item.Settings settings) {
/* 18 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/* 23 */     ItemStack itemStack = user.getStackInHand(hand);
/* 24 */     world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.ENTITY_ENDER_PEARL_THROW, SoundCategory.NEUTRAL, 0.5F, 0.4F / (world.getRandom().nextFloat() * 0.4F + 0.8F));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 34 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 35 */       ProjectileEntity.spawnWithVelocity(net.minecraft.entity.projectile.thrown.EnderPearlEntity::new, serverWorld, itemStack, (LivingEntity)user, 0.0F, POWER, 1.0F); }
/*    */ 
/*    */     
/* 38 */     user.incrementStat(Stats.USED.getOrCreateStat(this));
/* 39 */     itemStack.decrementUnlessCreative(1, (LivingEntity)user);
/* 40 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\EnderPearlItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */