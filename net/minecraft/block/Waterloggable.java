/*    */ package net.minecraft.block;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.fluid.Fluids;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface Waterloggable extends FluidDrainable, FluidFillable {
/*    */   default boolean canFillWithFluid(@Nullable LivingEntity filler, BlockView world, BlockPos pos, BlockState state, Fluid fluid) {
/* 20 */     return (fluid == Fluids.WATER);
/*    */   }
/*    */ 
/*    */   
/*    */   default boolean tryFillWithFluid(WorldAccess world, BlockPos pos, BlockState state, FluidState fluidState) {
/* 25 */     if (!((Boolean)state.get((Property)Properties.WATERLOGGED)).booleanValue() && fluidState.getFluid() == Fluids.WATER) {
/* 26 */       if (!world.isClient()) {
/* 27 */         world.setBlockState(pos, (BlockState)state.with((Property)Properties.WATERLOGGED, Boolean.valueOf(true)), 3);
/* 28 */         world.scheduleFluidTick(pos, fluidState.getFluid(), fluidState.getFluid().getTickRate((WorldView)world));
/*    */       } 
/*    */       
/* 31 */       return true;
/*    */     } 
/* 33 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   default ItemStack tryDrainFluid(@Nullable LivingEntity drainer, WorldAccess world, BlockPos pos, BlockState state) {
/* 39 */     if (((Boolean)state.get((Property)Properties.WATERLOGGED)).booleanValue()) {
/* 40 */       world.setBlockState(pos, (BlockState)state.with((Property)Properties.WATERLOGGED, Boolean.valueOf(false)), 3);
/* 41 */       if (!state.canPlaceAt((WorldView)world, pos)) {
/* 42 */         world.breakBlock(pos, true);
/*    */       }
/*    */       
/* 45 */       return new ItemStack((ItemConvertible)Items.WATER_BUCKET);
/*    */     } 
/* 47 */     return ItemStack.EMPTY;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   default Optional<SoundEvent> getBucketFillSound() {
/* 53 */     return Fluids.WATER.getBucketFillSound();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\Waterloggable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */