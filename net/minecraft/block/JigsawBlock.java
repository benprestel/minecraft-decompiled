/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.JigsawBlockEntity;
/*    */ import net.minecraft.block.enums.Orientation;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.EnumProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.structure.StructureTemplate;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.BlockMirror;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class JigsawBlock extends Block implements BlockEntityProvider, OperatorBlock {
/*    */   public static final MapCodec<JigsawBlock> CODEC = createCodec(JigsawBlock::new);
/*    */   
/*    */   public MapCodec<JigsawBlock> getCodec() {
/* 27 */     return CODEC;
/*    */   }
/*    */   public static final EnumProperty<Orientation> ORIENTATION = Properties.ORIENTATION;
/*    */   public JigsawBlock(AbstractBlock.Settings settings) {
/* 31 */     super(settings);
/* 32 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)ORIENTATION, (Comparable)Orientation.NORTH_UP));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 37 */     builder.add(new Property[] { (Property)ORIENTATION });
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 42 */     return (BlockState)state.with((Property)ORIENTATION, (Comparable)rotation.getDirectionTransformation().mapJigsawOrientation((Orientation)state.get((Property)ORIENTATION)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 47 */     return (BlockState)state.with((Property)ORIENTATION, (Comparable)mirror.getDirectionTransformation().mapJigsawOrientation((Orientation)state.get((Property)ORIENTATION)));
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 52 */     Direction direction2, direction = ctx.getSide();
/*    */     
/* 54 */     if (direction.getAxis() == Direction.Axis.Y) {
/* 55 */       direction2 = ctx.getHorizontalPlayerFacing().getOpposite();
/*    */     } else {
/* 57 */       direction2 = Direction.UP;
/*    */     } 
/*    */     
/* 60 */     return (BlockState)getDefaultState().with((Property)ORIENTATION, (Comparable)Orientation.byDirections(direction, direction2));
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 65 */     return (BlockEntity)new JigsawBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 70 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 71 */     if (blockEntity instanceof JigsawBlockEntity && player.isCreativeLevelTwoOp()) {
/* 72 */       player.openJigsawScreen((JigsawBlockEntity)blockEntity);
/* 73 */       return (ActionResult)ActionResult.SUCCESS;
/*    */     } 
/* 75 */     return (ActionResult)ActionResult.PASS;
/*    */   }
/*    */ 
/*    */   
/*    */   public static boolean attachmentMatches(StructureTemplate.JigsawBlockInfo info1, StructureTemplate.JigsawBlockInfo info2) {
/* 80 */     Direction direction = getFacing(info1.info().state());
/* 81 */     Direction direction2 = getFacing(info2.info().state());
/* 82 */     Direction direction3 = getRotation(info1.info().state());
/* 83 */     Direction direction4 = getRotation(info2.info().state());
/* 84 */     JigsawBlockEntity.Joint joint = info1.jointType();
/* 85 */     boolean bl = (joint == JigsawBlockEntity.Joint.ROLLABLE);
/* 86 */     return (direction == direction2.getOpposite() && (bl || direction3 == direction4) && info1.target().equals(info2.name()));
/*    */   }
/*    */   
/*    */   public static Direction getFacing(BlockState state) {
/* 90 */     return ((Orientation)state.get((Property)ORIENTATION)).getFacing();
/*    */   }
/*    */   
/*    */   public static Direction getRotation(BlockState state) {
/* 94 */     return ((Orientation)state.get((Property)ORIENTATION)).getRotation();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\JigsawBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */