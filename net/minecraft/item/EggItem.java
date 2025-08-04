/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.projectile.ProjectileEntity;
/*    */ import net.minecraft.entity.projectile.thrown.EggEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class EggItem
/*    */   extends Item implements ProjectileItem {
/*    */   public EggItem(Item.Settings settings) {
/* 20 */     super(settings);
/*    */   }
/*    */   public static final float POWER = 1.5F;
/*    */   
/*    */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/* 25 */     ItemStack itemStack = user.getStackInHand(hand);
/* 26 */     world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.ENTITY_EGG_THROW, SoundCategory.PLAYERS, 0.5F, 0.4F / (world.getRandom().nextFloat() * 0.4F + 0.8F));
/*    */ 
/*    */     
/* 29 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 30 */       ProjectileEntity.spawnWithVelocity(EggEntity::new, serverWorld, itemStack, (LivingEntity)user, 0.0F, 1.5F, 1.0F); }
/*    */ 
/*    */     
/* 33 */     user.incrementStat(Stats.USED.getOrCreateStat(this));
/* 34 */     itemStack.decrementUnlessCreative(1, (LivingEntity)user);
/* 35 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ 
/*    */   
/*    */   public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) {
/* 40 */     return (ProjectileEntity)new EggEntity(world, pos.getX(), pos.getY(), pos.getZ(), stack);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\EggItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */