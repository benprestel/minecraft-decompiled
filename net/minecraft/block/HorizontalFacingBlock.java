/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.state.property.EnumProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.BlockMirror;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.math.Direction;
/*    */ 
/*    */ public abstract class HorizontalFacingBlock
/*    */   extends Block {
/*    */   protected HorizontalFacingBlock(AbstractBlock.Settings settings) {
/* 14 */     super(settings);
/*    */   }
/*    */   
/*    */   public static final EnumProperty<Direction> FACING = Properties.HORIZONTAL_FACING;
/*    */   
/*    */   protected abstract MapCodec<? extends HorizontalFacingBlock> getCodec();
/*    */   
/*    */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 22 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 27 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\HorizontalFacingBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */