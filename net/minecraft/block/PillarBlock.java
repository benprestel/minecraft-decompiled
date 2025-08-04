/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.EnumProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.math.Direction;
/*    */ 
/*    */ public class PillarBlock extends Block {
/*    */   public static final MapCodec<PillarBlock> CODEC = createCodec(PillarBlock::new);
/*    */   
/*    */   public MapCodec<? extends PillarBlock> getCodec() {
/* 17 */     return CODEC;
/*    */   }
/*    */   public static final EnumProperty<Direction.Axis> AXIS = Properties.AXIS;
/*    */   public PillarBlock(AbstractBlock.Settings settings) {
/* 21 */     super(settings);
/* 22 */     setDefaultState((BlockState)getDefaultState().with((Property)AXIS, (Comparable)Direction.Axis.Y));
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 27 */     return changeRotation(state, rotation);
/*    */   }
/*    */   
/*    */   public static BlockState changeRotation(BlockState state, BlockRotation rotation) {
/* 31 */     switch (null.field_11460[rotation.ordinal()]) {
/*    */       case 1:
/*    */       case 2:
/* 34 */         switch (null.field_11461[((Direction.Axis)state.get((Property)AXIS)).ordinal()]) {
/*    */           case 1:
/* 36 */             return (BlockState)state.with((Property)AXIS, (Comparable)Direction.Axis.Z);
/*    */           case 2:
/* 38 */             return (BlockState)state.with((Property)AXIS, (Comparable)Direction.Axis.X);
/*    */         } 
/* 40 */         return state;
/*    */     } 
/*    */     
/* 43 */     return state;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 49 */     builder.add(new Property[] { (Property)AXIS });
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 54 */     return (BlockState)getDefaultState().with((Property)AXIS, (Comparable)ctx.getSide().getAxis());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\PillarBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */