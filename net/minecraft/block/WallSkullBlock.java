/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Map;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.BlockMirror;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class WallSkullBlock extends AbstractSkullBlock {
/* 19 */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING; public static final MapCodec<WallSkullBlock> CODEC; private static final Map<Direction, VoxelShape> SHAPES_BY_DIRECTION = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(8.0D, 8.0D, 16.0D)); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SkullBlock.SkullType.CODEC.fieldOf("kind").forGetter(AbstractSkullBlock::getSkullType), (App)createSettingsCodec()).apply((Applicative)instance, WallSkullBlock::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MapCodec<? extends WallSkullBlock> getCodec() {
/* 27 */     return CODEC;
/*    */   }
/*    */   
/*    */   public WallSkullBlock(SkullBlock.SkullType skullType, AbstractBlock.Settings settings) {
/* 31 */     super(skullType, settings);
/* 32 */     setDefaultState((BlockState)getDefaultState().with((Property)FACING, (Comparable)Direction.NORTH));
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 37 */     return SHAPES_BY_DIRECTION.get(state.get((Property)FACING));
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 42 */     BlockState blockState = super.getPlacementState(ctx);
/* 43 */     World world = ctx.getWorld();
/* 44 */     BlockPos blockPos = ctx.getBlockPos();
/* 45 */     Direction[] directions = ctx.getPlacementDirections();
/*    */     
/* 47 */     for (Direction direction : directions) {
/* 48 */       if (direction.getAxis().isHorizontal()) {
/* 49 */         Direction direction2 = direction.getOpposite();
/* 50 */         blockState = (BlockState)blockState.with((Property)FACING, (Comparable)direction2);
/* 51 */         if (!world.getBlockState(blockPos.offset(direction)).canReplace(ctx)) {
/* 52 */           return blockState;
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 57 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 62 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 67 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 72 */     super.appendProperties(builder);
/* 73 */     builder.add(new Property[] { (Property)FACING });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\WallSkullBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */