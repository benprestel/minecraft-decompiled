/*    */ package net.minecraft.util;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.ItemEntity;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.util.collection.DefaultedList;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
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
/*    */ public class ItemScatterer
/*    */ {
/*    */   public static void spawn(World world, BlockPos pos, Inventory inventory) {
/* 25 */     spawn(world, pos.getX(), pos.getY(), pos.getZ(), inventory);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void spawn(World world, Entity entity, Inventory inventory) {
/* 32 */     spawn(world, entity.getX(), entity.getY(), entity.getZ(), inventory);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static void spawn(World world, double x, double y, double z, Inventory inventory) {
/* 39 */     for (int i = 0; i < inventory.size(); i++) {
/* 40 */       spawn(world, x, y, z, inventory.getStack(i));
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void spawn(World world, BlockPos pos, DefaultedList<ItemStack> stacks) {
/* 48 */     stacks.forEach(stack -> spawn(world, blockPos.getX(), blockPos.getY(), blockPos.getZ(), stack));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static void spawn(World world, double x, double y, double z, ItemStack stack) {
/* 55 */     double d = EntityType.ITEM.getWidth();
/* 56 */     double e = 1.0D - d;
/* 57 */     double f = d / 2.0D;
/* 58 */     double g = Math.floor(x) + world.random.nextDouble() * e + f;
/* 59 */     double h = Math.floor(y) + world.random.nextDouble() * e;
/* 60 */     double i = Math.floor(z) + world.random.nextDouble() * e + f;
/*    */     
/* 62 */     while (!stack.isEmpty()) {
/* 63 */       ItemEntity itemEntity = new ItemEntity(world, g, h, i, stack.split(world.random.nextInt(21) + 10));
/* 64 */       float j = 0.05F;
/* 65 */       itemEntity.setVelocity(world.random
/* 66 */           .nextTriangular(0.0D, 0.11485000171139836D), world.random
/* 67 */           .nextTriangular(0.2D, 0.11485000171139836D), world.random
/* 68 */           .nextTriangular(0.0D, 0.11485000171139836D));
/*    */       
/* 70 */       world.spawnEntity((Entity)itemEntity);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static void onStateReplaced(BlockState state, World world, BlockPos pos) {
/* 75 */     world.updateComparators(pos, state.getBlock());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\ItemScatterer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */