/*    */ package net.minecraft.item;
/*    */ import net.minecraft.block.AbstractFireBlock;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.CampfireBlock;
/*    */ import net.minecraft.block.CandleBlock;
/*    */ import net.minecraft.block.CandleCakeBlock;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class FlintAndSteelItem extends Item {
/*    */   public FlintAndSteelItem(Item.Settings settings) {
/* 23 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public ActionResult useOnBlock(ItemUsageContext context) {
/* 28 */     PlayerEntity playerEntity = context.getPlayer();
/* 29 */     World world = context.getWorld();
/* 30 */     BlockPos blockPos = context.getBlockPos();
/* 31 */     BlockState blockState = world.getBlockState(blockPos);
/* 32 */     if (CampfireBlock.canBeLit(blockState) || CandleBlock.canBeLit(blockState) || CandleCakeBlock.canBeLit(blockState))
/*    */     
/*    */     { 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 50 */       world.playSound((Entity)playerEntity, blockPos, SoundEvents.ITEM_FLINTANDSTEEL_USE, SoundCategory.BLOCKS, 1.0F, world.getRandom().nextFloat() * 0.4F + 0.8F);
/* 51 */       world.setBlockState(blockPos, (BlockState)blockState.with((Property)Properties.LIT, Boolean.valueOf(true)), 11);
/* 52 */       world.emitGameEvent((Entity)playerEntity, (RegistryEntry)GameEvent.BLOCK_CHANGE, blockPos);
/* 53 */       if (playerEntity != null) {
/* 54 */         context.getStack().damage(1, (LivingEntity)playerEntity, LivingEntity.getSlotForHand(context.getHand()));
/*    */       }
/*    */       
/* 57 */       return (ActionResult)ActionResult.SUCCESS; }  BlockPos blockPos2 = blockPos.offset(context.getSide()); if (AbstractFireBlock.canPlaceAt(world, blockPos2, context.getHorizontalPlayerFacing())) { world.playSound((Entity)playerEntity, blockPos2, SoundEvents.ITEM_FLINTANDSTEEL_USE, SoundCategory.BLOCKS, 1.0F, world.getRandom().nextFloat() * 0.4F + 0.8F); BlockState blockState2 = AbstractFireBlock.getState((BlockView)world, blockPos2); world.setBlockState(blockPos2, blockState2, 11); world.emitGameEvent((Entity)playerEntity, (RegistryEntry)GameEvent.BLOCK_PLACE, blockPos); ItemStack itemStack = context.getStack(); if (playerEntity instanceof ServerPlayerEntity) { Criteria.PLACED_BLOCK.trigger((ServerPlayerEntity)playerEntity, blockPos2, itemStack); itemStack.damage(1, (LivingEntity)playerEntity, LivingEntity.getSlotForHand(context.getHand())); }  return (ActionResult)ActionResult.SUCCESS; }  return (ActionResult)ActionResult.FAIL;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\FlintAndSteelItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */