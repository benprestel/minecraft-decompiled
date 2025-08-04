/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.List;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.ComparatorBlockEntity;
/*     */ import net.minecraft.block.enums.ComparatorMode;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.decoration.ItemFrameEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.RedstoneView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import net.minecraft.world.tick.TickPriority;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ComparatorBlock extends AbstractRedstoneGateBlock implements BlockEntityProvider {
/*     */   public static final MapCodec<ComparatorBlock> CODEC = createCodec(ComparatorBlock::new);
/*     */   
/*     */   public MapCodec<ComparatorBlock> getCodec() {
/*  35 */     return CODEC;
/*     */   }
/*     */   public static final EnumProperty<ComparatorMode> MODE = Properties.COMPARATOR_MODE;
/*     */   public ComparatorBlock(AbstractBlock.Settings settings) {
/*  39 */     super(settings);
/*  40 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)POWERED, Boolean.valueOf(false))).with((Property)MODE, (Comparable)ComparatorMode.COMPARE));
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getUpdateDelayInternal(BlockState state) {
/*  45 */     return 2;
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
/*     */   public BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/*  59 */     if (direction == Direction.DOWN && !canPlaceAbove(world, neighborPos, neighborState))
/*  60 */       return Blocks.AIR.getDefaultState(); 
/*  61 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getOutputLevel(BlockView world, BlockPos pos, BlockState state) {
/*  66 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/*  67 */     return (blockEntity instanceof ComparatorBlockEntity) ? ((ComparatorBlockEntity)blockEntity).getOutputSignal() : 0;
/*     */   }
/*     */   
/*     */   private int calculateOutputSignal(World world, BlockPos pos, BlockState state) {
/*  71 */     int i = getPower(world, pos, state);
/*  72 */     if (i == 0) {
/*  73 */       return 0;
/*     */     }
/*  75 */     int j = getMaxInputLevelSides((RedstoneView)world, pos, state);
/*  76 */     if (j > i) {
/*  77 */       return 0;
/*     */     }
/*  79 */     return (state.get((Property)MODE) == ComparatorMode.SUBTRACT) ? (i - j) : i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean hasPower(World world, BlockPos pos, BlockState state) {
/*  86 */     int i = getPower(world, pos, state);
/*  87 */     if (i == 0) {
/*  88 */       return false;
/*     */     }
/*  90 */     int j = getMaxInputLevelSides((RedstoneView)world, pos, state);
/*  91 */     return (i > j) ? true : ((i == j && state.get((Property)MODE) == ComparatorMode.COMPARE));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getPower(World world, BlockPos pos, BlockState state) {
/*  97 */     int i = super.getPower(world, pos, state);
/*  98 */     Direction direction = (Direction)state.get((Property)FACING);
/*  99 */     BlockPos blockPos = pos.offset(direction);
/* 100 */     BlockState blockState = world.getBlockState(blockPos);
/* 101 */     if (blockState.hasComparatorOutput()) {
/* 102 */       i = blockState.getComparatorOutput(world, blockPos);
/* 103 */     } else if (i < 15 && blockState.isSolidBlock((BlockView)world, blockPos)) {
/* 104 */       blockPos = blockPos.offset(direction);
/* 105 */       blockState = world.getBlockState(blockPos);
/* 106 */       ItemFrameEntity itemFrameEntity = getAttachedItemFrame(world, direction, blockPos);
/* 107 */       int j = Math.max(
/* 108 */           (itemFrameEntity == null) ? Integer.MIN_VALUE : itemFrameEntity.getComparatorPower(), 
/* 109 */           blockState.hasComparatorOutput() ? blockState.getComparatorOutput(world, blockPos) : Integer.MIN_VALUE);
/*     */       
/* 111 */       if (j != Integer.MIN_VALUE) {
/* 112 */         i = j;
/*     */       }
/*     */     } 
/*     */     
/* 116 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private ItemFrameEntity getAttachedItemFrame(World world, Direction facing, BlockPos pos) {
/* 124 */     List<ItemFrameEntity> list = world.getEntitiesByClass(ItemFrameEntity.class, new Box(pos.getX(), pos.getY(), pos.getZ(), (pos.getX() + 1), (pos.getY() + 1), (pos.getZ() + 1)), itemFrame -> (itemFrame != null && itemFrame.getHorizontalFacing() == direction));
/*     */     
/* 126 */     return (list.size() == 1) ? list.get(0) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 131 */     if (!(player.getAbilities()).allowModifyWorld) {
/* 132 */       return (ActionResult)ActionResult.PASS;
/*     */     }
/* 134 */     state = (BlockState)state.cycle((Property)MODE);
/* 135 */     float f = (state.get((Property)MODE) == ComparatorMode.SUBTRACT) ? 0.55F : 0.5F;
/* 136 */     world.playSound((Entity)player, pos, SoundEvents.BLOCK_COMPARATOR_CLICK, SoundCategory.BLOCKS, 0.3F, f);
/* 137 */     world.setBlockState(pos, state, 2);
/* 138 */     update(world, pos, state);
/* 139 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void updatePowered(World world, BlockPos pos, BlockState state) {
/* 145 */     if (world.getBlockTickScheduler().isTicking(pos, this))
/* 146 */       return;  int i = calculateOutputSignal(world, pos, state);
/* 147 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 148 */     int j = (blockEntity instanceof ComparatorBlockEntity) ? ((ComparatorBlockEntity)blockEntity).getOutputSignal() : 0;
/* 149 */     if (i != j || ((Boolean)state.get((Property)POWERED)).booleanValue() != hasPower(world, pos, state)) {
/* 150 */       TickPriority tickPriority = isTargetNotAligned((BlockView)world, pos, state) ? TickPriority.HIGH : TickPriority.NORMAL;
/* 151 */       world.scheduleBlockTick(pos, this, 2, tickPriority);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void update(World world, BlockPos pos, BlockState state) {
/* 157 */     int i = calculateOutputSignal(world, pos, state);
/* 158 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 159 */     int j = 0;
/* 160 */     if (blockEntity instanceof ComparatorBlockEntity) { ComparatorBlockEntity comparatorBlockEntity = (ComparatorBlockEntity)blockEntity;
/* 161 */       j = comparatorBlockEntity.getOutputSignal();
/* 162 */       comparatorBlockEntity.setOutputSignal(i); }
/*     */ 
/*     */     
/* 165 */     if (j != i || state.get((Property)MODE) == ComparatorMode.COMPARE) {
/* 166 */       boolean bl = hasPower(world, pos, state);
/* 167 */       boolean bl2 = ((Boolean)state.get((Property)POWERED)).booleanValue();
/* 168 */       if (bl2 && !bl) {
/* 169 */         world.setBlockState(pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(false)), 2);
/* 170 */       } else if (!bl2 && bl) {
/* 171 */         world.setBlockState(pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(true)), 2);
/*     */       } 
/*     */       
/* 174 */       updateTarget(world, pos, state);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 180 */     update((World)world, pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean onSyncedBlockEvent(BlockState state, World world, BlockPos pos, int type, int data) {
/* 185 */     super.onSyncedBlockEvent(state, world, pos, type, data);
/* 186 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 187 */     return (blockEntity != null && blockEntity.onSyncedBlockEvent(type, data));
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 192 */     return (BlockEntity)new ComparatorBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 197 */     builder.add(new Property[] { (Property)FACING, (Property)MODE, (Property)POWERED });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ComparatorBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */