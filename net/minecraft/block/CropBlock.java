/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ 
/*     */ public class CropBlock
/*     */   extends PlantBlock
/*     */   implements Fertilizable {
/*  27 */   public static final MapCodec<CropBlock> CODEC = createCodec(CropBlock::new); public static final int MAX_AGE = 7; public static final IntProperty AGE = Properties.AGE_7; static { SHAPES_BY_AGE = Block.createShapeArray(7, age -> Block.createColumnShape(16.0D, 0.0D, (2 + age * 2))); }
/*     */   
/*     */   private static final VoxelShape[] SHAPES_BY_AGE;
/*     */   public MapCodec<? extends CropBlock> getCodec() {
/*  31 */     return CODEC;
/*     */   }
/*     */   
/*     */   public CropBlock(AbstractBlock.Settings settings) {
/*  35 */     super(settings);
/*  36 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)getAgeProperty(), Integer.valueOf(0)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  41 */     return SHAPES_BY_AGE[getAge(state)];
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
/*  46 */     return floor.isOf(Blocks.FARMLAND);
/*     */   }
/*     */   
/*     */   protected IntProperty getAgeProperty() {
/*  50 */     return AGE;
/*     */   }
/*     */   
/*     */   public int getMaxAge() {
/*  54 */     return 7;
/*     */   }
/*     */   
/*     */   public int getAge(BlockState state) {
/*  58 */     return ((Integer)state.get((Property)getAgeProperty())).intValue();
/*     */   }
/*     */   
/*     */   public BlockState withAge(int age) {
/*  62 */     return (BlockState)getDefaultState().with((Property)getAgeProperty(), Integer.valueOf(age));
/*     */   }
/*     */   
/*     */   public final boolean isMature(BlockState state) {
/*  66 */     return (getAge(state) >= getMaxAge());
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasRandomTicks(BlockState state) {
/*  71 */     return !isMature(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  76 */     if (world.getBaseLightLevel(pos, 0) >= 9) {
/*  77 */       int i = getAge(state);
/*  78 */       if (i < getMaxAge()) {
/*  79 */         float f = getAvailableMoisture(this, (BlockView)world, pos);
/*  80 */         if (random.nextInt((int)(25.0F / f) + 1) == 0) {
/*  81 */           world.setBlockState(pos, withAge(i + 1), 2);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void applyGrowth(World world, BlockPos pos, BlockState state) {
/*  88 */     int i = Math.min(getMaxAge(), getAge(state) + getGrowthAmount(world));
/*  89 */     world.setBlockState(pos, withAge(i), 2);
/*     */   }
/*     */   
/*     */   protected int getGrowthAmount(World world) {
/*  93 */     return MathHelper.nextInt(world.random, 2, 5);
/*     */   }
/*     */   
/*     */   protected static float getAvailableMoisture(Block block, BlockView world, BlockPos pos) {
/*  97 */     float f = 1.0F;
/*  98 */     BlockPos blockPos = pos.down();
/*     */     
/* 100 */     for (int i = -1; i <= 1; i++) {
/* 101 */       for (int j = -1; j <= 1; j++) {
/* 102 */         float g = 0.0F;
/* 103 */         BlockState blockState = world.getBlockState(blockPos.add(i, 0, j));
/* 104 */         if (blockState.isOf(Blocks.FARMLAND)) {
/* 105 */           g = 1.0F;
/* 106 */           if (((Integer)blockState.get((Property)FarmlandBlock.MOISTURE)).intValue() > 0) {
/* 107 */             g = 3.0F;
/*     */           }
/*     */         } 
/*     */         
/* 111 */         if (i != 0 || j != 0) {
/* 112 */           g /= 4.0F;
/*     */         }
/*     */         
/* 115 */         f += g;
/*     */       } 
/*     */     } 
/*     */     
/* 119 */     BlockPos blockPos2 = pos.north();
/* 120 */     BlockPos blockPos3 = pos.south();
/* 121 */     BlockPos blockPos4 = pos.west();
/* 122 */     BlockPos blockPos5 = pos.east();
/* 123 */     boolean bl = (world.getBlockState(blockPos4).isOf(block) || world.getBlockState(blockPos5).isOf(block));
/* 124 */     boolean bl2 = (world.getBlockState(blockPos2).isOf(block) || world.getBlockState(blockPos3).isOf(block));
/* 125 */     if (bl && bl2) {
/* 126 */       f /= 2.0F;
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 131 */       boolean bl3 = (world.getBlockState(blockPos4.north()).isOf(block) || world.getBlockState(blockPos5.north()).isOf(block) || world.getBlockState(blockPos5.south()).isOf(block) || world.getBlockState(blockPos4.south()).isOf(block));
/* 132 */       if (bl3) {
/* 133 */         f /= 2.0F;
/*     */       }
/*     */     } 
/*     */     
/* 137 */     return f;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 142 */     return (hasEnoughLightAt(world, pos) && super.canPlaceAt(state, world, pos));
/*     */   }
/*     */   
/*     */   protected static boolean hasEnoughLightAt(WorldView world, BlockPos pos) {
/* 146 */     return (world.getBaseLightLevel(pos, 0) >= 8);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/* 151 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (entity instanceof net.minecraft.entity.mob.RavagerEntity && serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
/* 152 */         serverWorld.breakBlock(pos, true, entity);
/*     */       } }
/*     */     
/* 155 */     super.onEntityCollision(state, world, pos, entity, handler);
/*     */   }
/*     */   
/*     */   protected ItemConvertible getSeedsItem() {
/* 159 */     return (ItemConvertible)Items.WHEAT_SEEDS;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 164 */     return new ItemStack(getSeedsItem());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 169 */     return !isMature(state);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 174 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 179 */     applyGrowth((World)world, pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 184 */     builder.add(new Property[] { (Property)AGE });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CropBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */