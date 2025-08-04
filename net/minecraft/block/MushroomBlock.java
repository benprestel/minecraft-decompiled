/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.Map;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.BooleanProperty;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.BlockMirror;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public class MushroomBlock extends Block {
/*    */   public static final MapCodec<MushroomBlock> CODEC = createCodec(MushroomBlock::new);
/*    */   public static final BooleanProperty NORTH = ConnectingBlock.NORTH;
/*    */   public static final BooleanProperty EAST = ConnectingBlock.EAST;
/*    */   public static final BooleanProperty SOUTH = ConnectingBlock.SOUTH;
/*    */   public static final BooleanProperty WEST = ConnectingBlock.WEST;
/*    */   public static final BooleanProperty UP = ConnectingBlock.UP;
/*    */   public static final BooleanProperty DOWN = ConnectingBlock.DOWN;
/*    */   private static final Map<Direction, BooleanProperty> FACING_PROPERTIES = ConnectingBlock.FACING_PROPERTIES;
/*    */   
/*    */   public MapCodec<MushroomBlock> getCodec() {
/* 30 */     return CODEC;
/*    */   }
/*    */   
/*    */   public MushroomBlock(AbstractBlock.Settings settings) {
/* 34 */     super(settings);
/* 35 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)NORTH, Boolean.valueOf(true))).with((Property)EAST, Boolean.valueOf(true))).with((Property)SOUTH, Boolean.valueOf(true))).with((Property)WEST, Boolean.valueOf(true))).with((Property)UP, Boolean.valueOf(true))).with((Property)DOWN, Boolean.valueOf(true)));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 42 */     World world = ctx.getWorld();
/* 43 */     BlockPos blockPos = ctx.getBlockPos();
/* 44 */     return (BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)getDefaultState()
/* 45 */       .with((Property)DOWN, Boolean.valueOf(!world.getBlockState(blockPos.down()).isOf(this))))
/* 46 */       .with((Property)UP, Boolean.valueOf(!world.getBlockState(blockPos.up()).isOf(this))))
/* 47 */       .with((Property)NORTH, Boolean.valueOf(!world.getBlockState(blockPos.north()).isOf(this))))
/* 48 */       .with((Property)EAST, Boolean.valueOf(!world.getBlockState(blockPos.east()).isOf(this))))
/* 49 */       .with((Property)SOUTH, Boolean.valueOf(!world.getBlockState(blockPos.south()).isOf(this))))
/* 50 */       .with((Property)WEST, Boolean.valueOf(!world.getBlockState(blockPos.west()).isOf(this)));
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
/*    */   
/*    */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 64 */     if (neighborState.isOf(this))
/* 65 */       return (BlockState)state.with((Property)FACING_PROPERTIES.get(direction), Boolean.valueOf(false)); 
/* 66 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 71 */     return (BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)FACING_PROPERTIES.get(rotation.rotate(Direction.NORTH)), state.get((Property)NORTH)))
/* 72 */       .with((Property)FACING_PROPERTIES.get(rotation.rotate(Direction.SOUTH)), state.get((Property)SOUTH)))
/* 73 */       .with((Property)FACING_PROPERTIES.get(rotation.rotate(Direction.EAST)), state.get((Property)EAST)))
/* 74 */       .with((Property)FACING_PROPERTIES.get(rotation.rotate(Direction.WEST)), state.get((Property)WEST)))
/* 75 */       .with((Property)FACING_PROPERTIES.get(rotation.rotate(Direction.UP)), state.get((Property)UP)))
/* 76 */       .with((Property)FACING_PROPERTIES.get(rotation.rotate(Direction.DOWN)), state.get((Property)DOWN));
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 81 */     return (BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)FACING_PROPERTIES.get(mirror.apply(Direction.NORTH)), state.get((Property)NORTH)))
/* 82 */       .with((Property)FACING_PROPERTIES.get(mirror.apply(Direction.SOUTH)), state.get((Property)SOUTH)))
/* 83 */       .with((Property)FACING_PROPERTIES.get(mirror.apply(Direction.EAST)), state.get((Property)EAST)))
/* 84 */       .with((Property)FACING_PROPERTIES.get(mirror.apply(Direction.WEST)), state.get((Property)WEST)))
/* 85 */       .with((Property)FACING_PROPERTIES.get(mirror.apply(Direction.UP)), state.get((Property)UP)))
/* 86 */       .with((Property)FACING_PROPERTIES.get(mirror.apply(Direction.DOWN)), state.get((Property)DOWN));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 91 */     builder.add(new Property[] { (Property)UP, (Property)DOWN, (Property)NORTH, (Property)EAST, (Property)SOUTH, (Property)WEST });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\MushroomBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */