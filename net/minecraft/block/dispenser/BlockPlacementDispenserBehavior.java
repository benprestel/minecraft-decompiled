/*    */ package net.minecraft.block.dispenser;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import net.minecraft.block.DispenserBlock;
/*    */ import net.minecraft.item.AutomaticItemPlacementContext;
/*    */ import net.minecraft.item.BlockItem;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPointer;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class BlockPlacementDispenserBehavior extends FallibleItemDispenserBehavior {
/*    */   protected ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 19 */     setSuccess(false);
/* 20 */     Item item = stack.getItem();
/* 21 */     if (item instanceof BlockItem) {
/* 22 */       Direction direction = (Direction)pointer.state().get((Property)DispenserBlock.FACING);
/* 23 */       BlockPos blockPos = pointer.pos().offset(direction);
/* 24 */       Direction direction2 = pointer.world().isAir(blockPos.down()) ? direction : Direction.UP;
/*    */       
/*    */       try {
/* 27 */         setSuccess(((BlockItem)item).place((ItemPlacementContext)new AutomaticItemPlacementContext((World)pointer.world(), blockPos, direction, stack, direction2)).isAccepted());
/* 28 */       } catch (Exception exception) {
/* 29 */         LOGGER.error("Error trying to place shulker box at {}", blockPos, exception);
/*    */       } 
/*    */     } 
/*    */     
/* 33 */     return stack;
/*    */   }
/*    */   
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\dispenser\BlockPlacementDispenserBehavior.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */