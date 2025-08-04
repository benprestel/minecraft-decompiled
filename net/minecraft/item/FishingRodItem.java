/*    */ package net.minecraft.item;
/*    */ import net.minecraft.enchantment.EnchantmentHelper;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.projectile.FishingBobberEntity;
/*    */ import net.minecraft.entity.projectile.ProjectileEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class FishingRodItem extends Item {
/*    */   public FishingRodItem(Item.Settings settings) {
/* 19 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/* 24 */     ItemStack itemStack = user.getStackInHand(hand);
/* 25 */     if (user.fishHook != null) {
/* 26 */       if (!world.isClient) {
/* 27 */         int i = user.fishHook.use(itemStack);
/* 28 */         itemStack.damage(i, (LivingEntity)user, LivingEntity.getSlotForHand(hand));
/*    */       } 
/*    */       
/* 31 */       world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.ENTITY_FISHING_BOBBER_RETRIEVE, SoundCategory.NEUTRAL, 1.0F, 0.4F / (world.getRandom().nextFloat() * 0.4F + 0.8F));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 41 */       user.emitGameEvent((RegistryEntry)GameEvent.ITEM_INTERACT_FINISH);
/*    */     } else {
/* 43 */       world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.ENTITY_FISHING_BOBBER_THROW, SoundCategory.NEUTRAL, 0.5F, 0.4F / (world.getRandom().nextFloat() * 0.4F + 0.8F));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 53 */       if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 54 */         int j = (int)(EnchantmentHelper.getFishingTimeReduction(serverWorld, itemStack, (Entity)user) * 20.0F);
/* 55 */         int k = EnchantmentHelper.getFishingLuckBonus(serverWorld, itemStack, (Entity)user);
/* 56 */         ProjectileEntity.spawn((ProjectileEntity)new FishingBobberEntity(user, world, k, j), serverWorld, itemStack); }
/*    */ 
/*    */       
/* 59 */       user.incrementStat(Stats.USED.getOrCreateStat(this));
/* 60 */       user.emitGameEvent((RegistryEntry)GameEvent.ITEM_INTERACT_START);
/*    */     } 
/*    */     
/* 63 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\FishingRodItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */