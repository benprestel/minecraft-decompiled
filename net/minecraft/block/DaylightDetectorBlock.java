/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.DaylightDetectorBlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.LightType;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class DaylightDetectorBlock extends BlockWithEntity {
/*     */   public static final MapCodec<DaylightDetectorBlock> CODEC = createCodec(DaylightDetectorBlock::new);
/*     */   public static final IntProperty POWER = Properties.POWER;
/*     */   
/*     */   public MapCodec<DaylightDetectorBlock> getCodec() {
/*  33 */     return CODEC;
/*     */   }
/*     */   public static final BooleanProperty INVERTED = Properties.INVERTED; private static final VoxelShape SHAPE = Block.createColumnShape(16.0D, 0.0D, 6.0D);
/*     */   public DaylightDetectorBlock(AbstractBlock.Settings settings) {
/*  37 */     super(settings);
/*  38 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)POWER, Integer.valueOf(0))).with((Property)INVERTED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  43 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasSidedTransparency(BlockState state) {
/*  48 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/*  53 */     return ((Integer)state.get((Property)POWER)).intValue();
/*     */   }
/*     */   
/*     */   private static void updateState(BlockState state, World world, BlockPos pos) {
/*  57 */     int i = world.getLightLevel(LightType.SKY, pos) - world.getAmbientDarkness();
/*  58 */     float f = world.getSkyAngleRadians(1.0F);
/*  59 */     boolean bl = ((Boolean)state.get((Property)INVERTED)).booleanValue();
/*  60 */     if (bl) {
/*  61 */       i = 15 - i;
/*  62 */     } else if (i > 0) {
/*  63 */       float g = (f < 3.1415927F) ? 0.0F : 6.2831855F;
/*  64 */       f += (g - f) * 0.2F;
/*  65 */       i = Math.round(i * MathHelper.cos(f));
/*     */     } 
/*     */     
/*  68 */     i = MathHelper.clamp(i, 0, 15);
/*  69 */     if (((Integer)state.get((Property)POWER)).intValue() != i) {
/*  70 */       world.setBlockState(pos, (BlockState)state.with((Property)POWER, Integer.valueOf(i)), 3);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  76 */     if (!player.canModifyBlocks()) {
/*  77 */       return super.onUse(state, world, pos, player, hit);
/*     */     }
/*  79 */     if (!world.isClient) {
/*  80 */       BlockState blockState = (BlockState)state.cycle((Property)INVERTED);
/*  81 */       world.setBlockState(pos, blockState, 2);
/*  82 */       world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of((Entity)player, blockState));
/*  83 */       updateState(blockState, world, pos);
/*     */     } 
/*     */     
/*  86 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean emitsRedstonePower(BlockState state) {
/*  92 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/*  97 */     return (BlockEntity)new DaylightDetectorBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 103 */     return (!world.isClient && world.getDimension().hasSkyLight()) ? validateTicker(type, BlockEntityType.DAYLIGHT_DETECTOR, DaylightDetectorBlock::tick) : null;
/*     */   }
/*     */   
/*     */   private static void tick(World world, BlockPos pos, BlockState state, DaylightDetectorBlockEntity blockEntity) {
/* 107 */     if (world.getTime() % 20L == 0L) {
/* 108 */       updateState(state, world, pos);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 114 */     builder.add(new Property[] { (Property)POWER, (Property)INVERTED });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\DaylightDetectorBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */