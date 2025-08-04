/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class PowderSnowBucketItem extends BlockItem implements FluidModificationItem {
/*    */   public PowderSnowBucketItem(Block block, SoundEvent placeSound, Item.Settings settings) {
/* 20 */     super(block, settings);
/* 21 */     this.placeSound = placeSound;
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult useOnBlock(ItemUsageContext context) {
/* 26 */     ActionResult actionResult = super.useOnBlock(context);
/* 27 */     PlayerEntity playerEntity = context.getPlayer();
/* 28 */     if (actionResult.isAccepted() && playerEntity != null) {
/* 29 */       playerEntity.setStackInHand(context.getHand(), BucketItem.getEmptiedStack(context.getStack(), playerEntity));
/*    */     }
/*    */     
/* 32 */     return actionResult;
/*    */   }
/*    */   private final SoundEvent placeSound;
/*    */   
/*    */   protected SoundEvent getPlaceSound(BlockState state) {
/* 37 */     return this.placeSound;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean placeFluid(@Nullable LivingEntity user, World world, BlockPos pos, @Nullable BlockHitResult hitResult) {
/* 42 */     if (world.isInBuildLimit(pos) && world.isAir(pos)) {
/* 43 */       if (!world.isClient) {
/* 44 */         world.setBlockState(pos, getBlock().getDefaultState(), 3);
/*    */       }
/*    */       
/* 47 */       world.emitGameEvent((Entity)user, (RegistryEntry)GameEvent.FLUID_PLACE, pos);
/* 48 */       world.playSound((Entity)user, pos, this.placeSound, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 49 */       return true;
/*    */     } 
/* 51 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\PowderSnowBucketItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */