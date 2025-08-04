/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ItemUsageContext {
/*    */   @Nullable
/*    */   private final PlayerEntity player;
/*    */   private final Hand hand;
/*    */   private final BlockHitResult hit;
/*    */   private final World world;
/*    */   private final ItemStack stack;
/*    */   
/*    */   public ItemUsageContext(PlayerEntity player, Hand hand, BlockHitResult hit) {
/* 21 */     this(player.getWorld(), player, hand, player.getStackInHand(hand), hit);
/*    */   }
/*    */   
/*    */   public ItemUsageContext(World world, @Nullable PlayerEntity player, Hand hand, ItemStack stack, BlockHitResult hit) {
/* 25 */     this.player = player;
/* 26 */     this.hand = hand;
/* 27 */     this.hit = hit;
/* 28 */     this.stack = stack;
/* 29 */     this.world = world;
/*    */   }
/*    */   
/*    */   protected final BlockHitResult getHitResult() {
/* 33 */     return this.hit;
/*    */   }
/*    */   
/*    */   public BlockPos getBlockPos() {
/* 37 */     return this.hit.getBlockPos();
/*    */   }
/*    */   
/*    */   public Direction getSide() {
/* 41 */     return this.hit.getSide();
/*    */   }
/*    */   
/*    */   public Vec3d getHitPos() {
/* 45 */     return this.hit.getPos();
/*    */   }
/*    */   
/*    */   public boolean hitsInsideBlock() {
/* 49 */     return this.hit.isInsideBlock();
/*    */   }
/*    */   
/*    */   public ItemStack getStack() {
/* 53 */     return this.stack;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public PlayerEntity getPlayer() {
/* 58 */     return this.player;
/*    */   }
/*    */   
/*    */   public Hand getHand() {
/* 62 */     return this.hand;
/*    */   }
/*    */   
/*    */   public World getWorld() {
/* 66 */     return this.world;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Direction getHorizontalPlayerFacing() {
/* 76 */     return (this.player == null) ? Direction.NORTH : this.player.getHorizontalFacing();
/*    */   }
/*    */   
/*    */   public boolean shouldCancelInteraction() {
/* 80 */     return (this.player != null && this.player.shouldCancelInteraction());
/*    */   }
/*    */   
/*    */   public float getPlayerYaw() {
/* 84 */     return (this.player == null) ? 0.0F : this.player.getYaw();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ItemUsageContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */