/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class AbstractPressurePlateBlock extends Block {
/*     */   private static final VoxelShape PRESSED_SHAPE = Block.createColumnShape(14.0D, 0.0D, 0.5D);
/*     */   private static final VoxelShape DEFAULT_SHAPE = Block.createColumnShape(14.0D, 0.0D, 1.0D);
/*     */   
/*     */   protected AbstractPressurePlateBlock(AbstractBlock.Settings settings, BlockSetType blockSetType) {
/*  28 */     super(settings.sounds(blockSetType.soundType()));
/*  29 */     this.blockSetType = blockSetType;
/*     */   }
/*     */ 
/*     */   
/*     */   protected static final Box BOX = (Box)Block.createColumnShape(14.0D, 0.0D, 4.0D).getBoundingBoxes().getFirst();
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  37 */     return (getRedstoneOutput(state) > 0) ? PRESSED_SHAPE : DEFAULT_SHAPE;
/*     */   } protected final BlockSetType blockSetType;
/*     */   protected abstract MapCodec<? extends AbstractPressurePlateBlock> getCodec();
/*     */   protected int getTickRate() {
/*  41 */     return 20;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canMobSpawnInside(BlockState state) {
/*  46 */     return true;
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
/*  60 */     if (direction == Direction.DOWN && !state.canPlaceAt(world, pos))
/*  61 */       return Blocks.AIR.getDefaultState(); 
/*  62 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  67 */     BlockPos blockPos = pos.down();
/*  68 */     return (hasTopRim((BlockView)world, blockPos) || sideCoversSmallSquare(world, blockPos, Direction.UP));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  73 */     int i = getRedstoneOutput(state);
/*  74 */     if (i > 0) {
/*  75 */       updatePlateState((Entity)null, (World)world, pos, state, i);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/*  81 */     if (world.isClient)
/*  82 */       return;  int i = getRedstoneOutput(state);
/*  83 */     if (i == 0) {
/*  84 */       updatePlateState(entity, world, pos, state, i);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void updatePlateState(@Nullable Entity entity, World world, BlockPos pos, BlockState state, int output) {
/*  90 */     int i = getRedstoneOutput(world, pos);
/*  91 */     boolean bl = (output > 0);
/*  92 */     boolean bl2 = (i > 0);
/*  93 */     if (output != i) {
/*  94 */       BlockState blockState = setRedstoneOutput(state, i);
/*  95 */       world.setBlockState(pos, blockState, 2);
/*  96 */       updateNeighbors(world, pos);
/*  97 */       world.scheduleBlockRerenderIfNeeded(pos, state, blockState);
/*     */     } 
/*     */     
/* 100 */     if (!bl2 && bl) {
/* 101 */       world.playSound(null, pos, this.blockSetType.pressurePlateClickOff(), SoundCategory.BLOCKS);
/* 102 */       world.emitGameEvent(entity, (RegistryEntry)GameEvent.BLOCK_DEACTIVATE, pos);
/* 103 */     } else if (bl2 && !bl) {
/* 104 */       world.playSound(null, pos, this.blockSetType.pressurePlateClickOn(), SoundCategory.BLOCKS);
/* 105 */       world.emitGameEvent(entity, (RegistryEntry)GameEvent.BLOCK_ACTIVATE, pos);
/*     */     } 
/*     */     
/* 108 */     if (bl2) {
/* 109 */       world.scheduleBlockTick(new BlockPos((Vec3i)pos), this, getTickRate());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 115 */     if (!moved && getRedstoneOutput(state) > 0) {
/* 116 */       updateNeighbors((World)world, pos);
/*     */     }
/*     */   }
/*     */   
/*     */   protected void updateNeighbors(World world, BlockPos pos) {
/* 121 */     world.updateNeighbors(pos, this);
/* 122 */     world.updateNeighbors(pos.down(), this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 127 */     return getRedstoneOutput(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 132 */     return (direction == Direction.UP) ? getRedstoneOutput(state) : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean emitsRedstonePower(BlockState state) {
/* 137 */     return true;
/*     */   }
/*     */   
/*     */   protected static int getEntityCount(World world, Box box, Class<? extends Entity> entityClass) {
/* 141 */     return world.getEntitiesByClass(entityClass, box, EntityPredicates.EXCEPT_SPECTATOR.and(entity -> !entity.canAvoidTraps())).size();
/*     */   }
/*     */   
/*     */   protected abstract int getRedstoneOutput(World paramWorld, BlockPos paramBlockPos);
/*     */   
/*     */   protected abstract int getRedstoneOutput(BlockState paramBlockState);
/*     */   
/*     */   protected abstract BlockState setRedstoneOutput(BlockState paramBlockState, int paramInt);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractPressurePlateBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */