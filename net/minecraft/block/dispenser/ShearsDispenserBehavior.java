/*    */ package net.minecraft.block.dispenser;
/*    */ import java.util.List;
/*    */ import net.minecraft.block.AbstractBlock;
/*    */ import net.minecraft.block.BeehiveBlock;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.DispenserBlock;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.Shearable;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPointer;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Box;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public class ShearsDispenserBehavior extends FallibleItemDispenserBehavior {
/*    */   protected ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
/* 23 */     ServerWorld serverWorld = pointer.world();
/* 24 */     if (!serverWorld.isClient()) {
/* 25 */       BlockPos blockPos = pointer.pos().offset((Direction)pointer.state().get((Property)DispenserBlock.FACING));
/* 26 */       setSuccess((tryShearBlock(serverWorld, blockPos) || tryShearEntity(serverWorld, blockPos, stack)));
/* 27 */       if (isSuccess())
/* 28 */         stack.damage(1, serverWorld, null, item -> {
/*    */             
/*    */             }); 
/*    */     } 
/* 32 */     return stack;
/*    */   }
/*    */   
/*    */   private static boolean tryShearBlock(ServerWorld world, BlockPos pos) {
/* 36 */     BlockState blockState = world.getBlockState(pos);
/* 37 */     if (blockState.isIn(BlockTags.BEEHIVES, state -> (state.contains((Property)BeehiveBlock.HONEY_LEVEL) && state.getBlock() instanceof BeehiveBlock))) {
/* 38 */       int i = ((Integer)blockState.get((Property)BeehiveBlock.HONEY_LEVEL)).intValue();
/* 39 */       if (i >= 5) {
/* 40 */         world.playSound(null, pos, SoundEvents.BLOCK_BEEHIVE_SHEAR, SoundCategory.BLOCKS, 1.0F, 1.0F);
/* 41 */         BeehiveBlock.dropHoneycomb((World)world, pos);
/* 42 */         ((BeehiveBlock)blockState.getBlock()).takeHoney((World)world, blockState, pos, null, BeehiveBlockEntity.BeeState.BEE_RELEASED);
/* 43 */         world.emitGameEvent(null, (RegistryEntry)GameEvent.SHEAR, pos);
/* 44 */         return true;
/*    */       } 
/*    */     } 
/*    */     
/* 48 */     return false;
/*    */   }
/*    */   
/*    */   private static boolean tryShearEntity(ServerWorld world, BlockPos pos, ItemStack shears) {
/* 52 */     List<Entity> list = world.getEntitiesByClass(Entity.class, new Box(pos), EntityPredicates.EXCEPT_SPECTATOR); for (Entity entity : list) {
/* 53 */       if (entity.snipAllHeldLeashes(null)) {
/* 54 */         return true;
/*    */       }
/*    */       
/* 57 */       if (entity instanceof Shearable) { Shearable shearable = (Shearable)entity; if (shearable.isShearable()) {
/* 58 */           shearable.sheared(world, SoundCategory.BLOCKS, shears);
/* 59 */           world.emitGameEvent(null, (RegistryEntry)GameEvent.SHEAR, pos);
/* 60 */           return true;
/*    */         }  }
/*    */     
/*    */     } 
/* 64 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\dispenser\ShearsDispenserBehavior.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */