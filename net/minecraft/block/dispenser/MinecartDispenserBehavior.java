/*    */ package net.minecraft.block.dispenser;
/*    */ import net.minecraft.block.AbstractRailBlock;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.DispenserBlock;
/*    */ import net.minecraft.block.enums.RailShape;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.vehicle.AbstractMinecartEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPointer;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class MinecartDispenserBehavior extends ItemDispenserBehavior {
/*    */   private final ItemDispenserBehavior fallbackBehavior;
/*    */   private final EntityType<? extends AbstractMinecartEntity> minecartEntityType;
/*    */   
/*    */   public MinecartDispenserBehavior(EntityType<? extends AbstractMinecartEntity> minecartEntityType) {
/* 24 */     this.fallbackBehavior = new ItemDispenserBehavior(); this.minecartEntityType = minecartEntityType;
/*    */   }
/*    */   
/*    */   public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/*    */     double g;
/* 29 */     Direction direction = (Direction)pointer.state().get((Property)DispenserBlock.FACING);
/* 30 */     ServerWorld serverWorld = pointer.world();
/* 31 */     Vec3d vec3d = pointer.centerPos();
/* 32 */     double d = vec3d.getX() + direction.getOffsetX() * 1.125D;
/* 33 */     double e = Math.floor(vec3d.getY()) + direction.getOffsetY();
/* 34 */     double f = vec3d.getZ() + direction.getOffsetZ() * 1.125D;
/* 35 */     BlockPos blockPos = pointer.pos().offset(direction);
/* 36 */     BlockState blockState = serverWorld.getBlockState(blockPos);
/*    */     
/* 38 */     if (blockState.isIn(BlockTags.RAILS))
/* 39 */     { if (getRailShape(blockState).isAscending()) {
/* 40 */         g = 0.6D;
/*    */       } else {
/* 42 */         g = 0.1D;
/*    */       }
/*    */        }
/* 45 */     else if (blockState.isAir())
/*    */     
/*    */     { 
/*    */       
/* 49 */       BlockState blockState2 = serverWorld.getBlockState(blockPos.down());
/* 50 */       if (blockState2.isIn(BlockTags.RAILS))
/*    */       
/*    */       { 
/*    */         
/* 54 */         if (direction == Direction.DOWN || !getRailShape(blockState2).isAscending())
/*    */         
/*    */         { 
/* 57 */           g = -0.9D; } else { g = -0.4D; }  }
/*    */       else { return this.fallbackBehavior.dispense(pointer, stack); }
/*    */        }
/*    */     else { return this.fallbackBehavior.dispense(pointer, stack); }
/* 61 */      Vec3d vec3d2 = new Vec3d(d, e + g, f);
/*    */     
/* 63 */     AbstractMinecartEntity abstractMinecartEntity = AbstractMinecartEntity.create((World)serverWorld, vec3d2.x, vec3d2.y, vec3d2.z, this.minecartEntityType, SpawnReason.DISPENSER, stack, null);
/*    */     
/* 65 */     if (abstractMinecartEntity != null) {
/* 66 */       serverWorld.spawnEntity((Entity)abstractMinecartEntity);
/* 67 */       stack.decrement(1);
/*    */     } 
/*    */     
/* 70 */     return stack;
/*    */   }
/*    */   
/*    */   private static RailShape getRailShape(BlockState state) {
/* 74 */     Block block = state.getBlock(); AbstractRailBlock abstractRailBlock = (AbstractRailBlock)block; return (block instanceof AbstractRailBlock) ? (RailShape)state.get(abstractRailBlock.getShapeProperty()) : RailShape.NORTH_SOUTH;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void playSound(BlockPointer pointer) {
/* 79 */     pointer.world().syncWorldEvent(1000, pointer.pos(), 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\dispenser\MinecartDispenserBehavior.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */