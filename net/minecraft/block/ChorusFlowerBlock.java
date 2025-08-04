/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class ChorusFlowerBlock extends Block {
/*     */   public static final MapCodec<ChorusFlowerBlock> CODEC;
/*     */   public static final int MAX_AGE = 5;
/*  26 */   public static final IntProperty AGE = Properties.AGE_5; private static final VoxelShape SHAPE = Block.createColumnShape(14.0D, 0.0D, 15.0D); private final Block plantBlock; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Registries.BLOCK.getCodec().fieldOf("plant").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, ChorusFlowerBlock::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapCodec<ChorusFlowerBlock> getCodec() {
/*  36 */     return CODEC;
/*     */   }
/*     */   
/*     */   public ChorusFlowerBlock(Block plantBlock, AbstractBlock.Settings settings) {
/*  40 */     super(settings);
/*  41 */     this.plantBlock = plantBlock;
/*  42 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)AGE, Integer.valueOf(0)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  47 */     if (!state.canPlaceAt((WorldView)world, pos)) {
/*  48 */       world.breakBlock(pos, true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasRandomTicks(BlockState state) {
/*  54 */     return (((Integer)state.get((Property)AGE)).intValue() < 5);
/*     */   }
/*     */ 
/*     */   
/*     */   public VoxelShape getSidesShape(BlockState state, BlockView world, BlockPos pos) {
/*  59 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  64 */     BlockPos blockPos = pos.up();
/*  65 */     if (!world.isAir(blockPos) || blockPos.getY() > world.getTopYInclusive())
/*  66 */       return;  int i = ((Integer)state.get((Property)AGE)).intValue();
/*  67 */     if (i >= 5)
/*  68 */       return;  boolean bl = false;
/*  69 */     boolean bl2 = false;
/*  70 */     BlockState blockState = world.getBlockState(pos.down());
/*  71 */     if (blockState.isOf(Blocks.END_STONE)) {
/*  72 */       bl = true;
/*  73 */     } else if (blockState.isOf(this.plantBlock)) {
/*  74 */       int j = 1;
/*     */       
/*  76 */       for (int k = 0; k < 4; k++) {
/*  77 */         BlockState blockState2 = world.getBlockState(pos.down(j + 1));
/*  78 */         if (blockState2.isOf(this.plantBlock))
/*     */         
/*     */         { 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  85 */           j++; } else { if (blockState2.isOf(Blocks.END_STONE))
/*     */             bl2 = true;  break; }
/*     */       
/*  88 */       }  if (j < 2 || j <= random.nextInt(bl2 ? 5 : 4)) {
/*  89 */         bl = true;
/*     */       }
/*  91 */     } else if (blockState.isAir()) {
/*  92 */       bl = true;
/*     */     } 
/*     */     
/*  95 */     if (bl && isSurroundedByAir((WorldView)world, blockPos, (Direction)null) && world.isAir(pos.up(2))) {
/*  96 */       world.setBlockState(pos, ChorusPlantBlock.withConnectionProperties((BlockView)world, pos, this.plantBlock.getDefaultState()), 2);
/*  97 */       grow((World)world, blockPos, i);
/*  98 */     } else if (i < 4) {
/*  99 */       int j = random.nextInt(4);
/* 100 */       if (bl2) {
/* 101 */         j++;
/*     */       }
/*     */       
/* 104 */       boolean bl3 = false;
/*     */       
/* 106 */       for (int l = 0; l < j; l++) {
/* 107 */         Direction direction = Direction.Type.HORIZONTAL.random(random);
/* 108 */         BlockPos blockPos2 = pos.offset(direction);
/* 109 */         if (world.isAir(blockPos2) && world.isAir(blockPos2.down()) && isSurroundedByAir((WorldView)world, blockPos2, direction.getOpposite())) {
/* 110 */           grow((World)world, blockPos2, i + 1);
/* 111 */           bl3 = true;
/*     */         } 
/*     */       } 
/*     */       
/* 115 */       if (bl3) {
/* 116 */         world.setBlockState(pos, ChorusPlantBlock.withConnectionProperties((BlockView)world, pos, this.plantBlock.getDefaultState()), 2);
/*     */       } else {
/* 118 */         die((World)world, pos);
/*     */       } 
/*     */     } else {
/* 121 */       die((World)world, pos);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void grow(World world, BlockPos pos, int age) {
/* 128 */     world.setBlockState(pos, (BlockState)getDefaultState().with((Property)AGE, Integer.valueOf(age)), 2);
/* 129 */     world.syncWorldEvent(1033, pos, 0);
/*     */   }
/*     */   
/*     */   private void die(World world, BlockPos pos) {
/* 133 */     world.setBlockState(pos, (BlockState)getDefaultState().with((Property)AGE, Integer.valueOf(5)), 2);
/* 134 */     world.syncWorldEvent(1034, pos, 0);
/*     */   }
/*     */   
/*     */   private static boolean isSurroundedByAir(WorldView world, BlockPos pos, @Nullable Direction exceptDirection) {
/* 138 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 139 */       if (direction != exceptDirection && !world.isAir(pos.offset(direction))) {
/* 140 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 144 */     return true;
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
/* 158 */     if (direction != Direction.UP && !state.canPlaceAt(world, pos)) {
/* 159 */       tickView.scheduleBlockTick(pos, this, 1);
/*     */     }
/*     */     
/* 162 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 167 */     BlockState blockState = world.getBlockState(pos.down());
/* 168 */     if (blockState.isOf(this.plantBlock) || blockState.isOf(Blocks.END_STONE))
/*     */     {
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 190 */       return true; }  if (!blockState.isAir())
/*     */       return false;  boolean bl = false; for (Direction direction : Direction.Type.HORIZONTAL) { BlockState blockState2 = world.getBlockState(pos.offset(direction)); if (blockState2.isOf(this.plantBlock)) {
/*     */         if (bl)
/*     */           return false;  bl = true; continue;
/*     */       }  if (!blockState2.isAir())
/*     */         return false;  }
/* 196 */      return bl; } protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { builder.add(new Property[] { (Property)AGE }); }
/*     */ 
/*     */   
/*     */   public static void generate(WorldAccess world, BlockPos pos, Random random, int size) {
/* 200 */     world.setBlockState(pos, ChorusPlantBlock.withConnectionProperties((BlockView)world, pos, Blocks.CHORUS_PLANT.getDefaultState()), 2);
/* 201 */     generate(world, pos, random, pos, size, 0);
/*     */   }
/*     */   
/*     */   private static void generate(WorldAccess world, BlockPos pos, Random random, BlockPos rootPos, int size, int layer) {
/* 205 */     Block block = Blocks.CHORUS_PLANT;
/* 206 */     int i = random.nextInt(4) + 1;
/* 207 */     if (layer == 0) {
/* 208 */       i++;
/*     */     }
/*     */     
/* 211 */     for (int j = 0; j < i; j++) {
/* 212 */       BlockPos blockPos = pos.up(j + 1);
/* 213 */       if (!isSurroundedByAir((WorldView)world, blockPos, (Direction)null)) {
/*     */         return;
/*     */       }
/*     */       
/* 217 */       world.setBlockState(blockPos, ChorusPlantBlock.withConnectionProperties((BlockView)world, blockPos, block.getDefaultState()), 2);
/* 218 */       world.setBlockState(blockPos.down(), ChorusPlantBlock.withConnectionProperties((BlockView)world, blockPos.down(), block.getDefaultState()), 2);
/*     */     } 
/*     */     
/* 221 */     boolean bl = false;
/* 222 */     if (layer < 4) {
/* 223 */       int k = random.nextInt(4);
/* 224 */       if (layer == 0) {
/* 225 */         k++;
/*     */       }
/*     */       
/* 228 */       for (int l = 0; l < k; l++) {
/* 229 */         Direction direction = Direction.Type.HORIZONTAL.random(random);
/* 230 */         BlockPos blockPos2 = pos.up(i).offset(direction);
/* 231 */         if (Math.abs(blockPos2.getX() - rootPos.getX()) < size && Math.abs(blockPos2.getZ() - rootPos.getZ()) < size)
/*     */         {
/* 233 */           if (world.isAir(blockPos2) && world.isAir(blockPos2.down()) && isSurroundedByAir((WorldView)world, blockPos2, direction.getOpposite())) {
/*     */ 
/*     */             
/* 236 */             bl = true;
/* 237 */             world.setBlockState(blockPos2, ChorusPlantBlock.withConnectionProperties((BlockView)world, blockPos2, block.getDefaultState()), 2);
/* 238 */             world.setBlockState(blockPos2.offset(direction.getOpposite()), ChorusPlantBlock.withConnectionProperties((BlockView)world, blockPos2.offset(direction.getOpposite()), block.getDefaultState()), 2);
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 243 */             generate(world, blockPos2, random, rootPos, size, layer + 1);
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/* 248 */     if (!bl) {
/* 249 */       world.setBlockState(pos.up(i), (BlockState)Blocks.CHORUS_FLOWER.getDefaultState().with((Property)AGE, Integer.valueOf(5)), 2);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) {
/* 255 */     BlockPos blockPos = hit.getBlockPos();
/* 256 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (projectile.canModifyAt(serverWorld, blockPos) && projectile.canBreakBlocks(serverWorld))
/* 257 */         world.breakBlock(blockPos, true, (Entity)projectile);  }
/*     */   
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ChorusFlowerBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */