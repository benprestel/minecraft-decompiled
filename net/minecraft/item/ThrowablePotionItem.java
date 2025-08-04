/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.projectile.ProjectileEntity;
/*    */ import net.minecraft.entity.projectile.thrown.PotionEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public abstract class ThrowablePotionItem extends PotionItem implements ProjectileItem {
/*    */   public static float POWER = 0.5F;
/*    */   
/*    */   public ThrowablePotionItem(Item.Settings settings) {
/* 19 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/* 24 */     ItemStack itemStack = user.getStackInHand(hand);
/* 25 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 26 */       ProjectileEntity.spawnWithVelocity(this::createEntity, serverWorld, itemStack, (LivingEntity)user, -20.0F, POWER, 1.0F); }
/*    */ 
/*    */     
/* 29 */     user.incrementStat(Stats.USED.getOrCreateStat(this));
/* 30 */     itemStack.decrementUnlessCreative(1, (LivingEntity)user);
/* 31 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ 
/*    */   
/*    */   protected abstract PotionEntity createEntity(ServerWorld paramServerWorld, LivingEntity paramLivingEntity, ItemStack paramItemStack);
/*    */   
/*    */   protected abstract PotionEntity createEntity(World paramWorld, Position paramPosition, ItemStack paramItemStack);
/*    */   
/*    */   public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) {
/* 40 */     return (ProjectileEntity)createEntity(world, pos, stack);
/*    */   }
/*    */ 
/*    */   
/*    */   public ProjectileItem.Settings getProjectileSettings() {
/* 45 */     return ProjectileItem.Settings.builder()
/* 46 */       .uncertainty(ProjectileItem.Settings.DEFAULT.uncertainty() * 0.5F)
/* 47 */       .power(ProjectileItem.Settings.DEFAULT.power() * 1.25F)
/* 48 */       .build();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ThrowablePotionItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */