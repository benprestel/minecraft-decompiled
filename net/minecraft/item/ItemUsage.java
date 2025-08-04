/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.ItemEntity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.Hand;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ItemUsage
/*    */ {
/*    */   public static ActionResult consumeHeldItem(World world, PlayerEntity player, Hand hand) {
/* 20 */     player.setCurrentHand(hand);
/* 21 */     return (ActionResult)ActionResult.CONSUME;
/*    */   }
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
/*    */   public static ItemStack exchangeStack(ItemStack inputStack, PlayerEntity player, ItemStack outputStack, boolean creativeOverride) {
/* 36 */     boolean bl = player.isInCreativeMode();
/* 37 */     if (creativeOverride && bl) {
/* 38 */       if (!player.getInventory().contains(outputStack)) {
/* 39 */         player.getInventory().insertStack(outputStack);
/*    */       }
/*    */       
/* 42 */       return inputStack;
/*    */     } 
/* 44 */     inputStack.decrementUnlessCreative(1, (LivingEntity)player);
/* 45 */     if (inputStack.isEmpty()) {
/* 46 */       return outputStack;
/*    */     }
/* 48 */     if (!player.getInventory().insertStack(outputStack)) {
/* 49 */       player.dropItem(outputStack, false);
/*    */     }
/*    */     
/* 52 */     return inputStack;
/*    */   }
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
/*    */   public static ItemStack exchangeStack(ItemStack inputStack, PlayerEntity player, ItemStack outputStack) {
/* 69 */     return exchangeStack(inputStack, player, outputStack, true);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void spawnItemContents(ItemEntity itemEntity, Iterable<ItemStack> contents) {
/* 80 */     World world = itemEntity.getWorld();
/* 81 */     if (world.isClient)
/* 82 */       return;  contents.forEach(stack -> world.spawnEntity((Entity)new ItemEntity(world, itemEntity.getX(), itemEntity.getY(), itemEntity.getZ(), stack)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ItemUsage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */