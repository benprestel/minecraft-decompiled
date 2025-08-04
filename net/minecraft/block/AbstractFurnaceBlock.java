/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntityTicker;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.screen.ScreenHandler;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.BooleanProperty;
/*    */ import net.minecraft.state.property.EnumProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.ActionResult;
/*    */ import net.minecraft.util.BlockMirror;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.ItemScatterer;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class AbstractFurnaceBlock extends BlockWithEntity {
/*    */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING;
/*    */   public static final BooleanProperty LIT = Properties.LIT;
/*    */   
/*    */   protected AbstractFurnaceBlock(AbstractBlock.Settings settings) {
/* 31 */     super(settings);
/* 32 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)LIT, Boolean.valueOf(false)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected abstract MapCodec<? extends AbstractFurnaceBlock> getCodec();
/*    */ 
/*    */   
/*    */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 40 */     if (!world.isClient) {
/* 41 */       openScreen(world, pos, player);
/*    */     }
/*    */     
/* 44 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ 
/*    */   
/*    */   protected abstract void openScreen(World paramWorld, BlockPos paramBlockPos, PlayerEntity paramPlayerEntity);
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 51 */     return (BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing().getOpposite());
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 56 */     ItemScatterer.onStateReplaced(state, (World)world, pos);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean hasComparatorOutput(BlockState state) {
/* 61 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 66 */     return ScreenHandler.calculateComparatorOutput(world.getBlockEntity(pos));
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 71 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 76 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 81 */     builder.add(new Property[] { (Property)FACING, (Property)LIT });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected static <T extends net.minecraft.block.entity.BlockEntity> BlockEntityTicker<T> validateTicker(World world, BlockEntityType<T> givenType, BlockEntityType<? extends AbstractFurnaceBlockEntity> expectedType) {
/* 89 */     ServerWorld serverWorld = (ServerWorld)world; return (world instanceof ServerWorld) ? validateTicker(givenType, expectedType, (world, pos, state, blockEntity) -> AbstractFurnaceBlockEntity.tick(serverWorld, pos, state, blockEntity)) : null;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractFurnaceBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */