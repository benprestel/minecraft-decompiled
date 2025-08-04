/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.enums.DoubleBlockHalf;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class PitcherCropBlock
/*     */   extends TallPlantBlock implements Fertilizable {
/*     */   public static final MapCodec<PitcherCropBlock> CODEC = createCodec(PitcherCropBlock::new);
/*     */   public static final int field_43240 = 4;
/*     */   public static final IntProperty AGE = Properties.AGE_4;
/*     */   public static final EnumProperty<DoubleBlockHalf> HALF = TallPlantBlock.HALF;
/*     */   private static final int field_43241 = 3;
/*     */   private static final int field_43391 = 1;
/*     */   private static final VoxelShape AGE_0_SHAPE = Block.createColumnShape(6.0D, -1.0D, 3.0D);
/*     */   private static final VoxelShape LOWER_COLLISION_SHAPE = Block.createColumnShape(10.0D, -1.0D, 5.0D);
/*     */   private final Function<BlockState, VoxelShape> shapeFunction;
/*     */   
/*     */   public MapCodec<PitcherCropBlock> getCodec() {
/*  42 */     return CODEC;
/*     */   }
/*     */   
/*     */   public PitcherCropBlock(AbstractBlock.Settings settings) {
/*  46 */     super(settings); this.shapeFunction = createShapeFunction();
/*     */   }
/*     */   
/*     */   private Function<BlockState, VoxelShape> createShapeFunction() {
/*  50 */     int[] is = { 0, 9, 11, 22, 26 };
/*  51 */     return createShapeFunction(state -> {
/*     */           int i = ((((Integer)state.get((Property)AGE)).intValue() == 0) ? 4 : 6) + is[((Integer)state.get((Property)AGE)).intValue()];
/*     */           int j = (((Integer)state.get((Property)AGE)).intValue() == 0) ? 6 : 10;
/*     */           switch (null.field_55785[((DoubleBlockHalf)state.get((Property)HALF)).ordinal()]) {
/*     */             default:
/*     */               throw new MatchException(null, null);
/*     */             case 1:
/*     */             
/*     */             case 2:
/*     */               break;
/*     */           } 
/*     */           return Block.createColumnShape(j, 0.0D, Math.max(0, -1 + i - 16));
/*     */         });
/*     */   } @Nullable
/*  65 */   public BlockState getPlacementState(ItemPlacementContext ctx) { return getDefaultState(); }
/*     */ 
/*     */   
/*     */   public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context)
/*     */   {
/*  70 */     return this.shapeFunction.apply(state);
/*     */   }
/*     */   private static final class LowerHalfContext extends Record {
/*     */     final BlockPos pos;
/*     */     final BlockState state;
/*     */     LowerHalfContext(BlockPos blockPos, BlockState blockState) { this.pos = blockPos; this.state = blockState; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/block/PitcherCropBlock$LowerHalfContext;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/PitcherCropBlock$LowerHalfContext; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/PitcherCropBlock$LowerHalfContext;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/block/PitcherCropBlock$LowerHalfContext; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/block/PitcherCropBlock$LowerHalfContext;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/block/PitcherCropBlock$LowerHalfContext;
/*  75 */       //   0	8	1	object	Ljava/lang/Object; } public BlockPos pos() { return this.pos; } public BlockState state() { return this.state; } } public VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { if (state.get((Property)HALF) == DoubleBlockHalf.LOWER) {
/*  76 */       return (((Integer)state.get((Property)AGE)).intValue() == 0) ? AGE_0_SHAPE : LOWER_COLLISION_SHAPE;
/*     */     }
/*  78 */     return VoxelShapes.empty(); }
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
/*     */ 
/*     */   
/*     */   public BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/*  93 */     if (isDoubleTallAtAge(((Integer)state.get((Property)AGE)).intValue())) {
/*  94 */       return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */     }
/*  96 */     return state.canPlaceAt(world, pos) ? state : Blocks.AIR.getDefaultState();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 102 */     return (isLowerHalf(state) && !canPlaceAt(world, pos)) ? false : super.canPlaceAt(state, world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
/* 107 */     return floor.isOf(Blocks.FARMLAND);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 112 */     builder.add(new Property[] { (Property)AGE });
/* 113 */     super.appendProperties(builder);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/* 118 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (entity instanceof net.minecraft.entity.mob.RavagerEntity && serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
/* 119 */         serverWorld.breakBlock(pos, true, entity);
/*     */       } }
/*     */   
/*     */   }
/*     */   
/*     */   public boolean canReplace(BlockState state, ItemPlacementContext context) {
/* 125 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) {}
/*     */ 
/*     */   
/*     */   public boolean hasRandomTicks(BlockState state) {
/* 134 */     return (state.get((Property)HALF) == DoubleBlockHalf.LOWER && !isFullyGrown(state));
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 139 */     float f = CropBlock.getAvailableMoisture(this, (BlockView)world, pos);
/* 140 */     boolean bl = (random.nextInt((int)(25.0F / f) + 1) == 0);
/* 141 */     if (bl) {
/* 142 */       tryGrow(world, state, pos, 1);
/*     */     }
/*     */   }
/*     */   
/*     */   private void tryGrow(ServerWorld world, BlockState state, BlockPos pos, int amount) {
/* 147 */     int i = Math.min(((Integer)state.get((Property)AGE)).intValue() + amount, 4);
/* 148 */     if (!canGrow((WorldView)world, pos, state, i))
/* 149 */       return;  BlockState blockState = (BlockState)state.with((Property)AGE, Integer.valueOf(i));
/* 150 */     world.setBlockState(pos, blockState, 2);
/* 151 */     if (isDoubleTallAtAge(i)) {
/* 152 */       world.setBlockState(pos.up(), (BlockState)blockState.with((Property)HALF, (Comparable)DoubleBlockHalf.UPPER), 3);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean canGrowAt(WorldView world, BlockPos pos) {
/* 158 */     BlockState blockState = world.getBlockState(pos);
/* 159 */     return (blockState.isAir() || blockState.isOf(Blocks.PITCHER_CROP));
/*     */   }
/*     */   
/*     */   private static boolean canPlaceAt(WorldView world, BlockPos pos) {
/* 163 */     return CropBlock.hasEnoughLightAt(world, pos);
/*     */   }
/*     */   
/*     */   private static boolean isLowerHalf(BlockState state) {
/* 167 */     return (state.isOf(Blocks.PITCHER_CROP) && state.get((Property)HALF) == DoubleBlockHalf.LOWER);
/*     */   }
/*     */   
/*     */   private static boolean isDoubleTallAtAge(int age) {
/* 171 */     return (age >= 3);
/*     */   }
/*     */   
/*     */   private boolean canGrow(WorldView world, BlockPos pos, BlockState state, int age) {
/* 175 */     return (!isFullyGrown(state) && canPlaceAt(world, pos) && (!isDoubleTallAtAge(age) || canGrowAt(world, pos.up())));
/*     */   }
/*     */   
/*     */   private boolean isFullyGrown(BlockState state) {
/* 179 */     return (((Integer)state.get((Property)AGE)).intValue() >= 4);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private LowerHalfContext getLowerHalfContext(WorldView world, BlockPos pos, BlockState state) {
/* 184 */     if (isLowerHalf(state)) {
/* 185 */       return new LowerHalfContext(pos, state);
/*     */     }
/* 187 */     BlockPos blockPos = pos.down();
/* 188 */     BlockState blockState = world.getBlockState(blockPos);
/* 189 */     return isLowerHalf(blockState) ? new LowerHalfContext(blockPos, blockState) : null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 195 */     LowerHalfContext lowerHalfContext = getLowerHalfContext(world, pos, state);
/* 196 */     return (lowerHalfContext == null) ? false : canGrow(world, lowerHalfContext.pos, lowerHalfContext.state, ((Integer)lowerHalfContext.state.get((Property)AGE)).intValue() + 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 201 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 206 */     LowerHalfContext lowerHalfContext = getLowerHalfContext((WorldView)world, pos, state);
/* 207 */     if (lowerHalfContext == null)
/* 208 */       return;  tryGrow(world, lowerHalfContext.state, lowerHalfContext.pos, 1);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\PitcherCropBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */