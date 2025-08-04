/*    */ package net.minecraft.block.dispenser;
/*    */ 
/*    */ import net.minecraft.block.DispenserBlock;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.SpawnEggItem;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPointer;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.event.GameEvent;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   extends ItemDispenserBehavior
/*    */ {
/*    */   public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 86 */     Direction direction = (Direction)pointer.state().get((Property)DispenserBlock.FACING);
/* 87 */     EntityType<?> entityType = ((SpawnEggItem)stack.getItem()).getEntityType((RegistryWrapper.WrapperLookup)pointer.world().getRegistryManager(), stack);
/*    */     
/*    */     try {
/* 90 */       entityType.spawnFromItemStack(pointer.world(), stack, null, pointer.pos().offset(direction), SpawnReason.DISPENSER, (direction != Direction.UP), false);
/* 91 */     } catch (Exception exception) {
/* 92 */       LOGGER.error("Error while dispensing spawn egg from dispenser at {}", pointer.pos(), exception);
/* 93 */       return ItemStack.EMPTY;
/*    */     } 
/*    */     
/* 96 */     stack.decrement(1);
/* 97 */     pointer.world().emitGameEvent(null, (RegistryEntry)GameEvent.ENTITY_PLACE, pointer.pos());
/* 98 */     return stack;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\dispenser\DispenserBehavior$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */