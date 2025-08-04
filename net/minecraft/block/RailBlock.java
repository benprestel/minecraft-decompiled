/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.enums.RailShape;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.EnumProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.BlockMirror;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class RailBlock extends AbstractRailBlock {
/*    */   public static final MapCodec<RailBlock> CODEC = createCodec(RailBlock::new);
/*    */   public static final EnumProperty<RailShape> SHAPE = Properties.RAIL_SHAPE;
/*    */   
/*    */   public MapCodec<RailBlock> getCodec() {
/* 20 */     return CODEC;
/*    */   }
/*    */   
/*    */   public RailBlock(AbstractBlock.Settings settings) {
/* 24 */     super(false, settings);
/* 25 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)SHAPE, (Comparable)RailShape.NORTH_SOUTH)).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void updateBlockState(BlockState state, World world, BlockPos pos, Block neighbor) {
/* 30 */     if (neighbor.getDefaultState().emitsRedstonePower() && (new RailPlacementHelper(world, pos, state)).getNeighborCount() == 3) {
/* 31 */       updateBlockState(world, pos, state, false);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public Property<RailShape> getShapeProperty() {
/* 37 */     return (Property<RailShape>)SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 42 */     RailShape railShape = (RailShape)state.get((Property)SHAPE);
/* 43 */     RailShape railShape2 = rotateShape(railShape, rotation);
/* 44 */     return (BlockState)state.with((Property)SHAPE, (Comparable)railShape2);
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 49 */     RailShape railShape = (RailShape)state.get((Property)SHAPE);
/* 50 */     RailShape railShape2 = mirrorShape(railShape, mirror);
/* 51 */     return (BlockState)state.with((Property)SHAPE, (Comparable)railShape2);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 56 */     builder.add(new Property[] { (Property)SHAPE, (Property)WATERLOGGED });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\RailBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */