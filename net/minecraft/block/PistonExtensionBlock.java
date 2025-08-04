/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.PistonBlockEntity;
/*     */ import net.minecraft.block.enums.PistonType;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class PistonExtensionBlock extends BlockWithEntity {
/*     */   public static final MapCodec<PistonExtensionBlock> CODEC = createCodec(PistonExtensionBlock::new);
/*     */   
/*     */   public MapCodec<PistonExtensionBlock> getCodec() {
/*  39 */     return CODEC;
/*     */   }
/*     */   public static final EnumProperty<Direction> FACING = PistonHeadBlock.FACING; public static final EnumProperty<PistonType> TYPE = PistonHeadBlock.TYPE;
/*     */   public PistonExtensionBlock(AbstractBlock.Settings settings) {
/*  43 */     super(settings);
/*  44 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)TYPE, (Comparable)PistonType.DEFAULT));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/*  50 */     return null;
/*     */   }
/*     */   
/*     */   public static BlockEntity createBlockEntityPiston(BlockPos pos, BlockState state, BlockState pushedBlock, Direction facing, boolean extending, boolean source) {
/*  54 */     return (BlockEntity)new PistonBlockEntity(pos, state, pushedBlock, facing, extending, source);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/*  60 */     return validateTicker(type, BlockEntityType.PISTON, PistonBlockEntity::tick);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBroken(WorldAccess world, BlockPos pos, BlockState state) {
/*  65 */     BlockPos blockPos = pos.offset(((Direction)state.get((Property)FACING)).getOpposite());
/*  66 */     BlockState blockState = world.getBlockState(blockPos);
/*  67 */     if (blockState.getBlock() instanceof PistonBlock && ((Boolean)blockState.get((Property)PistonBlock.EXTENDED)).booleanValue()) {
/*  68 */       world.removeBlock(blockPos, false);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  74 */     if (!world.isClient && world.getBlockEntity(pos) == null) {
/*  75 */       world.removeBlock(pos, false);
/*  76 */       return (ActionResult)ActionResult.CONSUME;
/*     */     } 
/*  78 */     return (ActionResult)ActionResult.PASS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected List<ItemStack> getDroppedStacks(BlockState state, LootWorldContext.Builder builder) {
/*  84 */     PistonBlockEntity pistonBlockEntity = getPistonBlockEntity((BlockView)builder.getWorld(), BlockPos.ofFloored((Position)builder.get(LootContextParameters.ORIGIN)));
/*  85 */     return (pistonBlockEntity == null) ? Collections.emptyList() : pistonBlockEntity.getPushedBlock().getDroppedStacks(builder);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  90 */     return VoxelShapes.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  95 */     PistonBlockEntity pistonBlockEntity = getPistonBlockEntity(world, pos);
/*  96 */     return (pistonBlockEntity != null) ? pistonBlockEntity.getCollisionShape(world, pos) : VoxelShapes.empty();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private PistonBlockEntity getPistonBlockEntity(BlockView world, BlockPos pos) {
/* 101 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 102 */     return (blockEntity instanceof PistonBlockEntity) ? (PistonBlockEntity)blockEntity : null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockRenderType getRenderType(BlockState state) {
/* 107 */     return BlockRenderType.INVISIBLE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 112 */     return ItemStack.EMPTY;
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 117 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 122 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 127 */     builder.add(new Property[] { (Property)FACING, (Property)TYPE });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 132 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\PistonExtensionBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */