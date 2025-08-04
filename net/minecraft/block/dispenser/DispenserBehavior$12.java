/*     */ package net.minecraft.block.dispenser;
/*     */ 
/*     */ import net.minecraft.block.AbstractFireBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.CampfireBlock;
/*     */ import net.minecraft.block.CandleBlock;
/*     */ import net.minecraft.block.CandleCakeBlock;
/*     */ import net.minecraft.block.DispenserBlock;
/*     */ import net.minecraft.block.TntBlock;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPointer;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   extends FallibleItemDispenserBehavior
/*     */ {
/*     */   protected ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 214 */     ServerWorld serverWorld = pointer.world();
/* 215 */     setSuccess(true);
/* 216 */     Direction direction = (Direction)pointer.state().get((Property)DispenserBlock.FACING);
/* 217 */     BlockPos blockPos = pointer.pos().offset(direction);
/* 218 */     BlockState blockState = serverWorld.getBlockState(blockPos);
/* 219 */     if (AbstractFireBlock.canPlaceAt((World)serverWorld, blockPos, direction)) {
/* 220 */       serverWorld.setBlockState(blockPos, AbstractFireBlock.getState((BlockView)serverWorld, blockPos));
/* 221 */       serverWorld.emitGameEvent(null, (RegistryEntry)GameEvent.BLOCK_PLACE, blockPos);
/* 222 */     } else if (CampfireBlock.canBeLit(blockState) || CandleBlock.canBeLit(blockState) || CandleCakeBlock.canBeLit(blockState)) {
/* 223 */       serverWorld.setBlockState(blockPos, (BlockState)blockState.with((Property)Properties.LIT, Boolean.valueOf(true)));
/* 224 */       serverWorld.emitGameEvent(null, (RegistryEntry)GameEvent.BLOCK_CHANGE, blockPos);
/* 225 */     } else if (blockState.getBlock() instanceof TntBlock) {
/* 226 */       if (TntBlock.primeTnt((World)serverWorld, blockPos)) {
/* 227 */         serverWorld.removeBlock(blockPos, false);
/*     */       } else {
/* 229 */         setSuccess(false);
/*     */       } 
/*     */     } else {
/* 232 */       setSuccess(false);
/*     */     } 
/*     */     
/* 235 */     if (isSuccess())
/* 236 */       stack.damage(1, serverWorld, null, item -> {
/*     */           
/*     */           }); 
/* 239 */     return stack;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\dispenser\DispenserBehavior$12.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */