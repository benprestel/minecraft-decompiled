/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.DataFixUtils;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class AttachedStemBlock extends PlantBlock {
/*  27 */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING; public static final MapCodec<AttachedStemBlock> CODEC; private static final Map<Direction, VoxelShape> SHAPES_BY_DIRECTION = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(4.0D, 0.0D, 10.0D, 0.0D, 10.0D)); private final RegistryKey<Block> gourdBlock; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryKey.createCodec(RegistryKeys.BLOCK).fieldOf("fruit").forGetter(()), (App)RegistryKey.createCodec(RegistryKeys.BLOCK).fieldOf("stem").forGetter(()), (App)RegistryKey.createCodec(RegistryKeys.ITEM).fieldOf("seed").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, AttachedStemBlock::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final RegistryKey<Block> stemBlock;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final RegistryKey<Item> pickBlockItem;
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapCodec<AttachedStemBlock> getCodec() {
/*  45 */     return CODEC;
/*     */   }
/*     */   
/*     */   public AttachedStemBlock(RegistryKey<Block> stemBlock, RegistryKey<Block> gourdBlock, RegistryKey<Item> pickBlockItem, AbstractBlock.Settings settings) {
/*  49 */     super(settings);
/*  50 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH));
/*  51 */     this.stemBlock = stemBlock;
/*  52 */     this.gourdBlock = gourdBlock;
/*  53 */     this.pickBlockItem = pickBlockItem;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  58 */     return SHAPES_BY_DIRECTION.get(state.get((Property)FACING));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/*  72 */     if (!neighborState.matchesKey(this.gourdBlock) && direction == state.get((Property)FACING)) {
/*  73 */       Optional<Block> optional = world.getRegistryManager().getOrThrow(RegistryKeys.BLOCK).getOptionalValue(this.stemBlock);
/*  74 */       if (optional.isPresent()) {
/*  75 */         return (BlockState)((Block)optional.get()).getDefaultState().withIfExists((Property)StemBlock.AGE, Integer.valueOf(7));
/*     */       }
/*     */     } 
/*     */     
/*  79 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
/*  84 */     return floor.isOf(Blocks.FARMLAND);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/*  89 */     return new ItemStack((ItemConvertible)DataFixUtils.orElse(world.getRegistryManager().getOrThrow(RegistryKeys.ITEM).getOptionalValue(this.pickBlockItem), this));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/*  94 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/*  99 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 104 */     builder.add(new Property[] { (Property)FACING });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AttachedStemBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */