/*    */ package net.minecraft.item;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.projectile.FireworkRocketEntity;
/*    */ import net.minecraft.entity.projectile.ProjectileEntity;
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
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class FireworkRocketItem extends Item implements ProjectileItem {
/*    */   public static final byte[] FLIGHT_VALUES = new byte[] { 1, 2, 3 };
/*    */   
/*    */   public FireworkRocketItem(Item.Settings settings) {
/* 23 */     super(settings);
/*    */   }
/*    */   public static final double OFFSET_POS_MULTIPLIER = 0.15D;
/*    */   
/*    */   public ActionResult useOnBlock(ItemUsageContext context) {
/* 28 */     World world = context.getWorld();
/* 29 */     PlayerEntity playerEntity = context.getPlayer();
/* 30 */     if (playerEntity != null && playerEntity.isGliding()) {
/* 31 */       return (ActionResult)ActionResult.PASS;
/*    */     }
/* 33 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 34 */       ItemStack itemStack = context.getStack();
/* 35 */       Vec3d vec3d = context.getHitPos();
/* 36 */       Direction direction = context.getSide();
/* 37 */       ProjectileEntity.spawn((ProjectileEntity)new FireworkRocketEntity(world, (Entity)context
/*    */ 
/*    */             
/* 40 */             .getPlayer(), vec3d.x + direction
/* 41 */             .getOffsetX() * 0.15D, vec3d.y + direction
/* 42 */             .getOffsetY() * 0.15D, vec3d.z + direction
/* 43 */             .getOffsetZ() * 0.15D, itemStack), serverWorld, itemStack);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 49 */       itemStack.decrement(1); }
/*    */ 
/*    */     
/* 52 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/* 58 */     if (user.isGliding()) {
/* 59 */       ItemStack itemStack = user.getStackInHand(hand);
/* 60 */       if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 61 */         if (user.detachAllHeldLeashes(null)) {
/* 62 */           world.playSoundFromEntity(null, (Entity)user, SoundEvents.ITEM_LEAD_BREAK, SoundCategory.NEUTRAL, 1.0F, 1.0F);
/*    */         }
/*    */         
/* 65 */         ProjectileEntity.spawn((ProjectileEntity)new FireworkRocketEntity(world, itemStack, (LivingEntity)user), serverWorld, itemStack);
/* 66 */         itemStack.decrementUnlessCreative(1, (LivingEntity)user);
/* 67 */         user.incrementStat(Stats.USED.getOrCreateStat(this)); }
/*    */ 
/*    */       
/* 70 */       return (ActionResult)ActionResult.SUCCESS;
/*    */     } 
/* 72 */     return (ActionResult)ActionResult.PASS;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) {
/* 78 */     return (ProjectileEntity)new FireworkRocketEntity(world, stack.copyWithCount(1), pos.getX(), pos.getY(), pos.getZ(), true);
/*    */   }
/*    */ 
/*    */   
/*    */   public ProjectileItem.Settings getProjectileSettings() {
/* 83 */     return ProjectileItem.Settings.builder().positionFunction(FireworkRocketItem::position).uncertainty(1.0F).power(0.5F).overrideDispenseEvent(1004).build();
/*    */   }
/*    */   
/*    */   private static Vec3d position(BlockPointer pointer, Direction facing) {
/* 87 */     return pointer.centerPos().add(facing.getOffsetX() * 0.5000099999997474D, facing.getOffsetY() * 0.5000099999997474D, facing.getOffsetZ() * 0.5000099999997474D);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\FireworkRocketItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */