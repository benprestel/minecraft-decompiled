/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class AutomaticItemPlacementContext extends ItemPlacementContext {
/*    */   public AutomaticItemPlacementContext(World world, BlockPos pos, Direction facing, ItemStack stack, Direction side) {
/* 14 */     super(world, (PlayerEntity)null, Hand.MAIN_HAND, stack, new BlockHitResult(Vec3d.ofBottomCenter((Vec3i)pos), side, pos, false));
/* 15 */     this.facing = facing;
/*    */   }
/*    */   private final Direction facing;
/*    */   
/*    */   public BlockPos getBlockPos() {
/* 20 */     return getHitResult().getBlockPos();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canPlace() {
/* 25 */     return getWorld().getBlockState(getHitResult().getBlockPos()).canReplace(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canReplaceExisting() {
/* 30 */     return canPlace();
/*    */   }
/*    */ 
/*    */   
/*    */   public Direction getPlayerLookDirection() {
/* 35 */     return Direction.DOWN;
/*    */   }
/*    */ 
/*    */   
/*    */   public Direction[] getPlacementDirections() {
/* 40 */     switch (null.field_13363[this.facing.ordinal()])
/*    */     
/*    */     { default:
/* 43 */         return new Direction[] { Direction.DOWN, Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST, Direction.UP };
/*    */       case 2:
/* 45 */         return new Direction[] { Direction.DOWN, Direction.UP, Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST };
/*    */       case 3:
/* 47 */         return new Direction[] { Direction.DOWN, Direction.NORTH, Direction.EAST, Direction.WEST, Direction.UP, Direction.SOUTH };
/*    */       case 4:
/* 49 */         return new Direction[] { Direction.DOWN, Direction.SOUTH, Direction.EAST, Direction.WEST, Direction.UP, Direction.NORTH };
/*    */       case 5:
/* 51 */         return new Direction[] { Direction.DOWN, Direction.WEST, Direction.SOUTH, Direction.UP, Direction.NORTH, Direction.EAST };
/*    */       case 6:
/* 53 */         break; }  return new Direction[] { Direction.DOWN, Direction.EAST, Direction.SOUTH, Direction.UP, Direction.NORTH, Direction.WEST };
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Direction getHorizontalPlayerFacing() {
/* 59 */     return (this.facing.getAxis() == Direction.Axis.Y) ? Direction.NORTH : this.facing;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldCancelInteraction() {
/* 64 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getPlayerYaw() {
/* 69 */     return (this.facing.getHorizontalQuarterTurns() * 90);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\AutomaticItemPlacementContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */