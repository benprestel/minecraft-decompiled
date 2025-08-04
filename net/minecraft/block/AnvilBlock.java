/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.FallingBlockEntity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.screen.AnvilScreenHandler;
/*     */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.screen.ScreenHandlerContext;
/*     */ import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AnvilBlock
/*     */   extends FallingBlock
/*     */ {
/*     */   public static final MapCodec<AnvilBlock> CODEC = createCodec(AnvilBlock::new);
/*     */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING;
/*     */   private static final Map<Direction.Axis, VoxelShape> SHAPES_BY_AXIS = VoxelShapes.createHorizontalAxisShapeMap(VoxelShapes.union(Block.createColumnShape(12.0D, 0.0D, 4.0D), new VoxelShape[] { Block.createColumnShape(8.0D, 10.0D, 4.0D, 5.0D), Block.createColumnShape(4.0D, 8.0D, 5.0D, 10.0D), Block.createColumnShape(10.0D, 16.0D, 10.0D, 16.0D) }));
/*     */   private static final Text TITLE = (Text)Text.translatable("container.repair");
/*     */   private static final float FALLING_BLOCK_ENTITY_DAMAGE_MULTIPLIER = 2.0F;
/*     */   private static final int FALLING_BLOCK_ENTITY_MAX_DAMAGE = 40;
/*     */   
/*     */   public MapCodec<AnvilBlock> getCodec() {
/*  48 */     return CODEC;
/*     */   }
/*     */   
/*     */   public AnvilBlock(AbstractBlock.Settings settings) {
/*  52 */     super(settings);
/*  53 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH));
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  58 */     return (BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing().rotateYClockwise());
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  63 */     if (!world.isClient) {
/*  64 */       player.openHandledScreen(state.createScreenHandlerFactory(world, pos));
/*  65 */       player.incrementStat(Stats.INTERACT_WITH_ANVIL);
/*     */     } 
/*     */     
/*  68 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected NamedScreenHandlerFactory createScreenHandlerFactory(BlockState state, World world, BlockPos pos) {
/*  75 */     return (NamedScreenHandlerFactory)new SimpleNamedScreenHandlerFactory((syncId, inventory, player) -> new AnvilScreenHandler(syncId, inventory, ScreenHandlerContext.create(world, blockPos)), TITLE);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  81 */     return SHAPES_BY_AXIS.get(((Direction)state.get((Property)FACING)).getAxis());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void configureFallingBlockEntity(FallingBlockEntity entity) {
/*  86 */     entity.setHurtEntities(2.0F, 40);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLanding(World world, BlockPos pos, BlockState fallingBlockState, BlockState currentStateInPos, FallingBlockEntity fallingBlockEntity) {
/*  91 */     if (!fallingBlockEntity.isSilent()) {
/*  92 */       world.syncWorldEvent(1031, pos, 0);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onDestroyedOnLanding(World world, BlockPos pos, FallingBlockEntity fallingBlockEntity) {
/*  98 */     if (!fallingBlockEntity.isSilent()) {
/*  99 */       world.syncWorldEvent(1029, pos, 0);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public DamageSource getDamageSource(Entity attacker) {
/* 105 */     return attacker.getDamageSources().fallingAnvil(attacker);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static BlockState getLandingState(BlockState fallingState) {
/* 110 */     if (fallingState.isOf(Blocks.ANVIL)) {
/* 111 */       return (BlockState)Blocks.CHIPPED_ANVIL.getDefaultState().with((Property)FACING, fallingState.get((Property)FACING));
/*     */     }
/* 113 */     return fallingState.isOf(Blocks.CHIPPED_ANVIL) ? (BlockState)Blocks.DAMAGED_ANVIL.getDefaultState().with((Property)FACING, fallingState.get((Property)FACING)) : null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 119 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 124 */     builder.add(new Property[] { (Property)FACING });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 129 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getColor(BlockState state, BlockView world, BlockPos pos) {
/* 134 */     return (state.getMapColor(world, pos)).color;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AnvilBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */