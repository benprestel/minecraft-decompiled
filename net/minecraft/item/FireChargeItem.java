/*    */ package net.minecraft.item;
/*    */ import net.minecraft.block.AbstractFireBlock;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.CampfireBlock;
/*    */ import net.minecraft.block.CandleCakeBlock;
/*    */ import net.minecraft.block.DispenserBlock;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.projectile.ProjectileEntity;
/*    */ import net.minecraft.entity.projectile.SmallFireballEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.math.BlockPointer;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class FireChargeItem extends Item implements ProjectileItem {
/*    */   public FireChargeItem(Item.Settings settings) {
/* 25 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult useOnBlock(ItemUsageContext context) {
/* 30 */     World world = context.getWorld();
/* 31 */     BlockPos blockPos = context.getBlockPos();
/* 32 */     BlockState blockState = world.getBlockState(blockPos);
/* 33 */     boolean bl = false;
/* 34 */     if (CampfireBlock.canBeLit(blockState) || CandleBlock.canBeLit(blockState) || CandleCakeBlock.canBeLit(blockState))
/*    */     
/*    */     { 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 43 */       playUseSound(world, blockPos);
/* 44 */       world.setBlockState(blockPos, (BlockState)blockState.with((Property)Properties.LIT, Boolean.valueOf(true)));
/* 45 */       world.emitGameEvent((Entity)context.getPlayer(), (RegistryEntry)GameEvent.BLOCK_CHANGE, blockPos);
/* 46 */       bl = true; }
/*    */     else { blockPos = blockPos.offset(context.getSide()); if (AbstractFireBlock.canPlaceAt(world, blockPos, context.getHorizontalPlayerFacing())) { playUseSound(world, blockPos); world.setBlockState(blockPos, AbstractFireBlock.getState((BlockView)world, blockPos)); world.emitGameEvent((Entity)context.getPlayer(), (RegistryEntry)GameEvent.BLOCK_PLACE, blockPos); bl = true; }
/*    */        }
/* 49 */      if (bl) {
/* 50 */       context.getStack().decrement(1);
/* 51 */       return (ActionResult)ActionResult.SUCCESS;
/*    */     } 
/* 53 */     return (ActionResult)ActionResult.FAIL;
/*    */   }
/*    */ 
/*    */   
/*    */   private void playUseSound(World world, BlockPos pos) {
/* 58 */     Random random = world.getRandom();
/* 59 */     world.playSound(null, pos, SoundEvents.ITEM_FIRECHARGE_USE, SoundCategory.BLOCKS, 1.0F, (random.nextFloat() - random.nextFloat()) * 0.2F + 1.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) {
/* 64 */     Random random = world.getRandom();
/* 65 */     double d = random.nextTriangular(direction.getOffsetX(), 0.11485000000000001D);
/* 66 */     double e = random.nextTriangular(direction.getOffsetY(), 0.11485000000000001D);
/* 67 */     double f = random.nextTriangular(direction.getOffsetZ(), 0.11485000000000001D);
/* 68 */     Vec3d vec3d = new Vec3d(d, e, f);
/* 69 */     SmallFireballEntity smallFireballEntity = new SmallFireballEntity(world, pos.getX(), pos.getY(), pos.getZ(), vec3d.normalize());
/* 70 */     smallFireballEntity.setItem(stack);
/* 71 */     return (ProjectileEntity)smallFireballEntity;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void initializeProjectile(ProjectileEntity entity, double x, double y, double z, float power, float uncertainty) {}
/*    */ 
/*    */   
/*    */   public ProjectileItem.Settings getProjectileSettings() {
/* 80 */     return ProjectileItem.Settings.builder()
/* 81 */       .positionFunction((pointer, facing) -> DispenserBlock.getOutputLocation(pointer, 1.0D, Vec3d.ZERO))
/* 82 */       .uncertainty(6.6666665F)
/* 83 */       .power(1.0F)
/* 84 */       .overrideDispenseEvent(1018)
/* 85 */       .build();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\FireChargeItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */