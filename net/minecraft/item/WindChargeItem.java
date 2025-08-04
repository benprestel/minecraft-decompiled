/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.block.DispenserBlock;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.projectile.ProjectileEntity;
/*    */ import net.minecraft.entity.projectile.WindChargeEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.stat.Stats;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.util.math.BlockPointer;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class WindChargeItem extends Item implements ProjectileItem {
/*    */   public WindChargeItem(Item.Settings settings) {
/* 23 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/* 28 */     ItemStack itemStack = user.getStackInHand(hand);
/* 29 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*    */ 
/*    */       
/* 32 */       ProjectileEntity.spawnWithVelocity((world2, shooter, stack) -> new WindChargeEntity(playerEntity, world, playerEntity.getPos().getX(), playerEntity.getEyePos().getY(), playerEntity.getPos().getZ()), serverWorld, itemStack, (LivingEntity)user, 0.0F, POWER, 1.0F); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 41 */     world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.ENTITY_WIND_CHARGE_THROW, SoundCategory.NEUTRAL, 0.5F, 0.4F / (world.getRandom().nextFloat() * 0.4F + 0.8F));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 51 */     user.incrementStat(Stats.USED.getOrCreateStat(this));
/* 52 */     itemStack.decrementUnlessCreative(1, (LivingEntity)user);
/* 53 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */   public static float POWER = 1.5F;
/*    */   
/*    */   public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) {
/* 58 */     Random random = world.getRandom();
/* 59 */     double d = random.nextTriangular(direction.getOffsetX(), 0.11485000000000001D);
/* 60 */     double e = random.nextTriangular(direction.getOffsetY(), 0.11485000000000001D);
/* 61 */     double f = random.nextTriangular(direction.getOffsetZ(), 0.11485000000000001D);
/* 62 */     Vec3d vec3d = new Vec3d(d, e, f);
/* 63 */     WindChargeEntity windChargeEntity = new WindChargeEntity(world, pos.getX(), pos.getY(), pos.getZ(), vec3d);
/* 64 */     windChargeEntity.setVelocity(vec3d);
/* 65 */     return (ProjectileEntity)windChargeEntity;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void initializeProjectile(ProjectileEntity entity, double x, double y, double z, float power, float uncertainty) {}
/*    */ 
/*    */   
/*    */   public ProjectileItem.Settings getProjectileSettings() {
/* 74 */     return ProjectileItem.Settings.builder()
/* 75 */       .positionFunction((pointer, facing) -> DispenserBlock.getOutputLocation(pointer, 1.0D, Vec3d.ZERO))
/* 76 */       .uncertainty(6.6666665F)
/* 77 */       .power(1.0F)
/* 78 */       .overrideDispenseEvent(1051)
/* 79 */       .build();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\WindChargeItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */