/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BarrelBlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.entity.mob.PiglinBrain;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*    */ import net.minecraft.screen.ScreenHandler;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.stat.Stats;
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
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class BarrelBlock extends BlockWithEntity {
/*    */   public static final MapCodec<BarrelBlock> CODEC = createCodec(BarrelBlock::new);
/*    */   
/*    */   public MapCodec<BarrelBlock> getCodec() {
/* 34 */     return CODEC;
/*    */   }
/*    */   public static final EnumProperty<Direction> FACING = Properties.FACING; public static final BooleanProperty OPEN = Properties.OPEN;
/*    */   public BarrelBlock(AbstractBlock.Settings settings) {
/* 38 */     super(settings);
/* 39 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)OPEN, Boolean.valueOf(false)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 44 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof BarrelBlockEntity) { BarrelBlockEntity barrelBlockEntity = (BarrelBlockEntity)blockEntity;
/* 45 */         player.openHandledScreen((NamedScreenHandlerFactory)barrelBlockEntity);
/* 46 */         player.incrementStat(Stats.OPEN_BARREL);
/* 47 */         PiglinBrain.onGuardedBlockInteracted(serverWorld, player, true); }
/*    */        }
/*    */     
/* 50 */     return (ActionResult)ActionResult.SUCCESS;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 55 */     ItemScatterer.onStateReplaced(state, (World)world, pos);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 60 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 61 */     if (blockEntity instanceof BarrelBlockEntity) {
/* 62 */       ((BarrelBlockEntity)blockEntity).tick();
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 69 */     return (BlockEntity)new BarrelBlockEntity(pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean hasComparatorOutput(BlockState state) {
/* 74 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 79 */     return ScreenHandler.calculateComparatorOutput(world.getBlockEntity(pos));
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 84 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 89 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 94 */     builder.add(new Property[] { (Property)FACING, (Property)OPEN });
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 99 */     return (BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getPlayerLookDirection().getOpposite());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BarrelBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */