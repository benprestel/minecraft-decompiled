/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.WorldView;
/*     */ 
/*     */ public class StemBlock extends PlantBlock implements Fertilizable {
/*     */   public static final MapCodec<StemBlock> CODEC;
/*  28 */   public static final IntProperty AGE = Properties.AGE_7; public static final int MAX_AGE = 7; private static final VoxelShape[] SHAPES_BY_AGE; private final RegistryKey<Block> gourdBlock; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryKey.createCodec(RegistryKeys.BLOCK).fieldOf("fruit").forGetter(()), (App)RegistryKey.createCodec(RegistryKeys.BLOCK).fieldOf("attached_stem").forGetter(()), (App)RegistryKey.createCodec(RegistryKeys.ITEM).fieldOf("seed").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, StemBlock::new)); }
/*     */ 
/*     */ 
/*     */   
/*     */   private final RegistryKey<Block> attachedStemBlock;
/*     */   
/*     */   private final RegistryKey<Item> pickBlockItem;
/*     */ 
/*     */   
/*     */   static {
/*  38 */     SHAPES_BY_AGE = Block.createShapeArray(7, age -> Block.createColumnShape(2.0D, 0.0D, (2 + age * 2)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapCodec<StemBlock> getCodec() {
/*  45 */     return CODEC;
/*     */   }
/*     */   
/*     */   public StemBlock(RegistryKey<Block> gourdBlock, RegistryKey<Block> attachedStemBlock, RegistryKey<Item> pickBlockItem, AbstractBlock.Settings settings) {
/*  49 */     super(settings);
/*  50 */     this.gourdBlock = gourdBlock;
/*  51 */     this.attachedStemBlock = attachedStemBlock;
/*  52 */     this.pickBlockItem = pickBlockItem;
/*  53 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)AGE, Integer.valueOf(0)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  58 */     return SHAPES_BY_AGE[((Integer)state.get((Property)AGE)).intValue()];
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
/*  63 */     return floor.isOf(Blocks.FARMLAND);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  68 */     if (world.getBaseLightLevel(pos, 0) < 9)
/*  69 */       return;  float f = CropBlock.getAvailableMoisture(this, (BlockView)world, pos);
/*  70 */     if (random.nextInt((int)(25.0F / f) + 1) == 0) {
/*  71 */       int i = ((Integer)state.get((Property)AGE)).intValue();
/*  72 */       if (i < 7) {
/*  73 */         state = (BlockState)state.with((Property)AGE, Integer.valueOf(i + 1));
/*  74 */         world.setBlockState(pos, state, 2);
/*     */       } else {
/*  76 */         Direction direction = Direction.Type.HORIZONTAL.random(random);
/*  77 */         BlockPos blockPos = pos.offset(direction);
/*  78 */         BlockState blockState = world.getBlockState(blockPos.down());
/*  79 */         if (world.getBlockState(blockPos).isAir() && (blockState.isOf(Blocks.FARMLAND) || blockState.isIn(BlockTags.DIRT))) {
/*  80 */           Registry<Block> registry = world.getRegistryManager().getOrThrow(RegistryKeys.BLOCK);
/*  81 */           Optional<Block> optional = registry.getOptionalValue(this.gourdBlock);
/*  82 */           Optional<Block> optional2 = registry.getOptionalValue(this.attachedStemBlock);
/*  83 */           if (optional.isPresent() && optional2.isPresent()) {
/*  84 */             world.setBlockState(blockPos, ((Block)optional.get()).getDefaultState());
/*  85 */             world.setBlockState(pos, (BlockState)((Block)optional2.get()).getDefaultState().with((Property)HorizontalFacingBlock.FACING, (Comparable)direction));
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/*  95 */     return new ItemStack((ItemConvertible)DataFixUtils.orElse(world.getRegistryManager().getOrThrow(RegistryKeys.ITEM).getOptionalValue(this.pickBlockItem), this));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 100 */     return (((Integer)state.get((Property)AGE)).intValue() != 7);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 105 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 110 */     int i = Math.min(7, ((Integer)state.get((Property)AGE)).intValue() + MathHelper.nextInt(world.random, 2, 5));
/* 111 */     BlockState blockState = (BlockState)state.with((Property)AGE, Integer.valueOf(i));
/* 112 */     world.setBlockState(pos, blockState, 2);
/* 113 */     if (i == 7) {
/* 114 */       blockState.randomTick(world, pos, world.random);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 120 */     builder.add(new Property[] { (Property)AGE });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\StemBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */