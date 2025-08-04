/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ItemPlacementContext extends ItemUsageContext {
/*    */   private final BlockPos placementPos;
/*    */   
/*    */   public ItemPlacementContext(PlayerEntity player, Hand hand, ItemStack stack, BlockHitResult hitResult) {
/* 17 */     this(player.getWorld(), player, hand, stack, hitResult);
/*    */   }
/*    */   protected boolean canReplaceExisting;
/*    */   public ItemPlacementContext(ItemUsageContext context) {
/* 21 */     this(context.getWorld(), context.getPlayer(), context.getHand(), context.getStack(), context.getHitResult());
/*    */   }
/*    */   
/*    */   public ItemPlacementContext(World world, @Nullable PlayerEntity playerEntity, Hand hand, ItemStack itemStack, BlockHitResult blockHitResult) {
/* 25 */     super(world, playerEntity, hand, itemStack, blockHitResult); this.canReplaceExisting = true;
/* 26 */     this.placementPos = blockHitResult.getBlockPos().offset(blockHitResult.getSide());
/* 27 */     this.canReplaceExisting = world.getBlockState(blockHitResult.getBlockPos()).canReplace(this);
/*    */   }
/*    */   
/*    */   public static ItemPlacementContext offset(ItemPlacementContext context, BlockPos pos, Direction side) {
/* 31 */     return new ItemPlacementContext(context
/* 32 */         .getWorld(), context
/* 33 */         .getPlayer(), context
/* 34 */         .getHand(), context
/* 35 */         .getStack(), new BlockHitResult(new Vec3d(pos
/*    */             
/* 37 */             .getX() + 0.5D + side.getOffsetX() * 0.5D, pos.getY() + 0.5D + side.getOffsetY() * 0.5D, pos.getZ() + 0.5D + side.getOffsetZ() * 0.5D), side, pos, false));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BlockPos getBlockPos() {
/* 47 */     return this.canReplaceExisting ? super.getBlockPos() : this.placementPos;
/*    */   }
/*    */   
/*    */   public boolean canPlace() {
/* 51 */     return (this.canReplaceExisting || getWorld().getBlockState(getBlockPos()).canReplace(this));
/*    */   }
/*    */   
/*    */   public boolean canReplaceExisting() {
/* 55 */     return this.canReplaceExisting;
/*    */   }
/*    */   
/*    */   public Direction getPlayerLookDirection() {
/* 59 */     return Direction.getEntityFacingOrder((Entity)getPlayer())[0];
/*    */   }
/*    */   
/*    */   public Direction getVerticalPlayerLookDirection() {
/* 63 */     return Direction.getLookDirectionForAxis((Entity)getPlayer(), Direction.Axis.Y);
/*    */   }
/*    */   
/*    */   public Direction[] getPlacementDirections() {
/* 67 */     Direction[] directions = Direction.getEntityFacingOrder((Entity)getPlayer());
/* 68 */     if (this.canReplaceExisting) {
/* 69 */       return directions;
/*    */     }
/* 71 */     Direction direction = getSide();
/* 72 */     int i = 0;
/*    */ 
/*    */     
/* 75 */     for (; i < directions.length && directions[i] != direction.getOpposite(); i++);
/*    */ 
/*    */     
/* 78 */     if (i > 0) {
/* 79 */       System.arraycopy(directions, 0, directions, 1, i);
/* 80 */       directions[0] = direction.getOpposite();
/*    */     } 
/*    */     
/* 83 */     return directions;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ItemPlacementContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */