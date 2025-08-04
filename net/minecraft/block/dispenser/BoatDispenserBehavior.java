/*    */ package net.minecraft.block.dispenser;
/*    */ import net.minecraft.block.DispenserBlock;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.vehicle.AbstractBoatEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPointer;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class BoatDispenserBehavior extends ItemDispenserBehavior {
/*    */   private final ItemDispenserBehavior fallbackBehavior;
/*    */   
/*    */   public BoatDispenserBehavior(EntityType<? extends AbstractBoatEntity> boatType) {
/* 21 */     this.fallbackBehavior = new ItemDispenserBehavior(); this.boatType = boatType;
/*    */   }
/*    */   private final EntityType<? extends AbstractBoatEntity> boatType;
/*    */   public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/*    */     double h;
/* 26 */     Direction direction = (Direction)pointer.state().get((Property)DispenserBlock.FACING);
/* 27 */     ServerWorld serverWorld = pointer.world();
/* 28 */     Vec3d vec3d = pointer.centerPos();
/* 29 */     double d = 0.5625D + this.boatType.getWidth() / 2.0D;
/* 30 */     double e = vec3d.getX() + direction.getOffsetX() * d;
/* 31 */     double f = vec3d.getY() + (direction.getOffsetY() * 1.125F);
/* 32 */     double g = vec3d.getZ() + direction.getOffsetZ() * d;
/* 33 */     BlockPos blockPos = pointer.pos().offset(direction);
/*    */     
/* 35 */     if (serverWorld.getFluidState(blockPos).isIn(FluidTags.WATER)) {
/* 36 */       h = 1.0D;
/*    */     }
/* 38 */     else if (serverWorld.getBlockState(blockPos).isAir() && serverWorld.getFluidState(blockPos.down()).isIn(FluidTags.WATER)) {
/*    */ 
/*    */ 
/*    */       
/* 42 */       h = 0.0D;
/*    */     } else {
/*    */       return this.fallbackBehavior.dispense(pointer, stack);
/* 45 */     }  AbstractBoatEntity abstractBoatEntity = (AbstractBoatEntity)this.boatType.create((World)serverWorld, SpawnReason.DISPENSER);
/* 46 */     if (abstractBoatEntity != null) {
/* 47 */       abstractBoatEntity.initPosition(e, f + h, g);
/* 48 */       EntityType.copier((World)serverWorld, stack, null).accept(abstractBoatEntity);
/* 49 */       abstractBoatEntity.setYaw(direction.getPositiveHorizontalDegrees());
/* 50 */       serverWorld.spawnEntity((Entity)abstractBoatEntity);
/* 51 */       stack.decrement(1);
/*    */     } 
/*    */     
/* 54 */     return stack;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void playSound(BlockPointer pointer) {
/* 59 */     pointer.world().syncWorldEvent(1000, pointer.pos(), 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\dispenser\BoatDispenserBehavior.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */