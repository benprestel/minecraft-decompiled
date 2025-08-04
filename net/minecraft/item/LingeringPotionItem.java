/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.projectile.thrown.LingeringPotionEntity;
/*    */ import net.minecraft.entity.projectile.thrown.PotionEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class LingeringPotionItem extends ThrowablePotionItem {
/*    */   public LingeringPotionItem(Item.Settings settings) {
/* 17 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/* 22 */     world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.ENTITY_LINGERING_POTION_THROW, SoundCategory.NEUTRAL, 0.5F, 0.4F / (world.getRandom().nextFloat() * 0.4F + 0.8F));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 32 */     return super.use(world, user, hand);
/*    */   }
/*    */ 
/*    */   
/*    */   protected PotionEntity createEntity(ServerWorld world, LivingEntity user, ItemStack stack) {
/* 37 */     return (PotionEntity)new LingeringPotionEntity((World)world, user, stack);
/*    */   }
/*    */ 
/*    */   
/*    */   protected PotionEntity createEntity(World world, Position pos, ItemStack stack) {
/* 42 */     return (PotionEntity)new LingeringPotionEntity(world, pos.getX(), pos.getY(), pos.getZ(), stack);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\LingeringPotionItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */