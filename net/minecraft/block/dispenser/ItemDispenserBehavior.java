/*    */ package net.minecraft.block.dispenser;
/*    */ 
/*    */ import net.minecraft.block.DispenserBlock;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.ItemEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPointer;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class ItemDispenserBehavior implements DispenserBehavior {
/*    */   private static final int field_51916 = 6;
/*    */   
/*    */   public final ItemStack dispense(BlockPointer blockPointer, ItemStack itemStack) {
/* 17 */     ItemStack itemStack2 = dispenseSilently(blockPointer, itemStack);
/* 18 */     playSound(blockPointer);
/* 19 */     spawnParticles(blockPointer, (Direction)blockPointer.state().get((Property)DispenserBlock.FACING));
/* 20 */     return itemStack2;
/*    */   }
/*    */   
/*    */   protected ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 24 */     Direction direction = (Direction)pointer.state().get((Property)DispenserBlock.FACING);
/* 25 */     Position position = DispenserBlock.getOutputLocation(pointer);
/* 26 */     ItemStack itemStack = stack.split(1);
/* 27 */     spawnItem((World)pointer.world(), itemStack, 6, direction, position);
/* 28 */     return stack;
/*    */   }
/*    */   
/*    */   public static void spawnItem(World world, ItemStack stack, int speed, Direction side, Position pos) {
/* 32 */     double d = pos.getX();
/* 33 */     double e = pos.getY();
/* 34 */     double f = pos.getZ();
/* 35 */     if (side.getAxis() == Direction.Axis.Y) {
/* 36 */       e -= 0.125D;
/*    */     } else {
/* 38 */       e -= 0.15625D;
/*    */     } 
/*    */     
/* 41 */     ItemEntity itemEntity = new ItemEntity(world, d, e, f, stack);
/* 42 */     double g = world.random.nextDouble() * 0.1D + 0.2D;
/* 43 */     itemEntity.setVelocity(world.random
/* 44 */         .nextTriangular(side.getOffsetX() * g, 0.0172275D * speed), world.random
/* 45 */         .nextTriangular(0.2D, 0.0172275D * speed), world.random
/* 46 */         .nextTriangular(side.getOffsetZ() * g, 0.0172275D * speed));
/*    */     
/* 48 */     world.spawnEntity((Entity)itemEntity);
/*    */   }
/*    */   
/*    */   protected void playSound(BlockPointer pointer) {
/* 52 */     syncDispensesEvent(pointer);
/*    */   }
/*    */   
/*    */   protected void spawnParticles(BlockPointer pointer, Direction side) {
/* 56 */     syncActivatesEvent(pointer, side);
/*    */   }
/*    */   
/*    */   private static void syncDispensesEvent(BlockPointer pointer) {
/* 60 */     pointer.world().syncWorldEvent(1000, pointer.pos(), 0);
/*    */   }
/*    */   
/*    */   private static void syncActivatesEvent(BlockPointer pointer, Direction side) {
/* 64 */     pointer.world().syncWorldEvent(2000, pointer.pos(), side.getIndex());
/*    */   }
/*    */   
/*    */   protected ItemStack decrementStackWithRemainder(BlockPointer pointer, ItemStack stack, ItemStack remainder) {
/* 68 */     stack.decrement(1);
/* 69 */     if (stack.isEmpty()) {
/* 70 */       return remainder;
/*    */     }
/* 72 */     addStackOrSpawn(pointer, remainder);
/* 73 */     return stack;
/*    */   }
/*    */ 
/*    */   
/*    */   private void addStackOrSpawn(BlockPointer pointer, ItemStack stack) {
/* 78 */     ItemStack itemStack = pointer.blockEntity().addToFirstFreeSlot(stack);
/* 79 */     if (itemStack.isEmpty())
/* 80 */       return;  Direction direction = (Direction)pointer.state().get((Property)DispenserBlock.FACING);
/* 81 */     spawnItem((World)pointer.world(), itemStack, 6, direction, DispenserBlock.getOutputLocation(pointer));
/* 82 */     syncDispensesEvent(pointer);
/* 83 */     syncActivatesEvent(pointer, direction);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\dispenser\ItemDispenserBehavior.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */