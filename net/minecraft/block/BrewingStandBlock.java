/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.BrewingStandBlockEntity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.ItemScatterer;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BrewingStandBlock extends BlockWithEntity {
/*     */   public static final MapCodec<BrewingStandBlock> CODEC = createCodec(BrewingStandBlock::new);
/*     */   
/*     */   public MapCodec<BrewingStandBlock> getCodec() {
/*  35 */     return CODEC;
/*     */   }
/*     */   public static final BooleanProperty[] BOTTLE_PROPERTIES = new BooleanProperty[] { Properties.HAS_BOTTLE_0, Properties.HAS_BOTTLE_1, Properties.HAS_BOTTLE_2 }; private static final VoxelShape SHAPE = VoxelShapes.union(Block.createColumnShape(2.0D, 2.0D, 14.0D), Block.createColumnShape(14.0D, 0.0D, 2.0D));
/*     */   public BrewingStandBlock(AbstractBlock.Settings settings) {
/*  39 */     super(settings);
/*  40 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)BOTTLE_PROPERTIES[0], Boolean.valueOf(false))).with((Property)BOTTLE_PROPERTIES[1], Boolean.valueOf(false))).with((Property)BOTTLE_PROPERTIES[2], Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/*  47 */     return (BlockEntity)new BrewingStandBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/*  53 */     return world.isClient ? null : validateTicker(type, BlockEntityType.BREWING_STAND, BrewingStandBlockEntity::tick);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  58 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  63 */     if (!world.isClient) { BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof BrewingStandBlockEntity) { BrewingStandBlockEntity brewingStandBlockEntity = (BrewingStandBlockEntity)blockEntity;
/*  64 */         player.openHandledScreen((NamedScreenHandlerFactory)brewingStandBlockEntity);
/*  65 */         player.incrementStat(Stats.INTERACT_WITH_BREWINGSTAND); }
/*     */        }
/*     */     
/*  68 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/*  73 */     double d = pos.getX() + 0.4D + random.nextFloat() * 0.2D;
/*  74 */     double e = pos.getY() + 0.7D + random.nextFloat() * 0.3D;
/*  75 */     double f = pos.getZ() + 0.4D + random.nextFloat() * 0.2D;
/*  76 */     world.addParticleClient((ParticleEffect)ParticleTypes.SMOKE, d, e, f, 0.0D, 0.0D, 0.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/*  81 */     ItemScatterer.onStateReplaced(state, (World)world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/*  86 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/*  91 */     return ScreenHandler.calculateComparatorOutput(world.getBlockEntity(pos));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  96 */     builder.add(new Property[] { (Property)BOTTLE_PROPERTIES[0], (Property)BOTTLE_PROPERTIES[1], (Property)BOTTLE_PROPERTIES[2] });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 101 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BrewingStandBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */