/*    */ package net.minecraft.block;
/*    */ import java.util.function.ToIntFunction;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.state.property.BooleanProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface CaveVines {
/*    */   public static final VoxelShape SHAPE = Block.createColumnShape(14.0D, 0.0D, 16.0D);
/*    */   
/*    */   static ActionResult pickBerries(@Nullable Entity picker, BlockState state, World world, BlockPos pos) {
/* 24 */     if (((Boolean)state.get((Property)BERRIES)).booleanValue()) {
/* 25 */       Block.dropStack(world, pos, new ItemStack((ItemConvertible)Items.GLOW_BERRIES, 1));
/* 26 */       float f = MathHelper.nextBetween(world.random, 0.8F, 1.2F);
/* 27 */       world.playSound(null, pos, SoundEvents.BLOCK_CAVE_VINES_PICK_BERRIES, SoundCategory.BLOCKS, 1.0F, f);
/* 28 */       BlockState blockState = (BlockState)state.with((Property)BERRIES, Boolean.valueOf(false));
/* 29 */       world.setBlockState(pos, blockState, 2);
/* 30 */       world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(picker, blockState));
/* 31 */       return (ActionResult)ActionResult.SUCCESS;
/*    */     } 
/* 33 */     return (ActionResult)ActionResult.PASS;
/*    */   }
/*    */   public static final BooleanProperty BERRIES = Properties.BERRIES;
/*    */   
/*    */   static boolean hasBerries(BlockState state) {
/* 38 */     return (state.contains((Property)BERRIES) && ((Boolean)state.get((Property)BERRIES)).booleanValue());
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
/*    */   static ToIntFunction<BlockState> getLuminanceSupplier(int luminance) {
/* 51 */     return state -> ((Boolean)state.get((Property)Properties.BERRIES)).booleanValue() ? i : 0;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CaveVines.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */