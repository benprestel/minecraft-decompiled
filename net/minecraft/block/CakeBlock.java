/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class CakeBlock extends Block {
/*  34 */   public static final MapCodec<CakeBlock> CODEC = createCodec(CakeBlock::new); public static final int MAX_BITES = 6; public static final IntProperty BITES = Properties.BITES; public static final int DEFAULT_COMPARATOR_OUTPUT = getComparatorOutput(0); private static final VoxelShape[] SHAPES_BY_BITES; static { SHAPES_BY_BITES = Block.createShapeArray(6, bites -> Block.createCuboidShape((1 + bites * 2), 0.0D, 1.0D, 15.0D, 8.0D, 15.0D)); }
/*     */ 
/*     */   
/*     */   public MapCodec<CakeBlock> getCodec() {
/*  38 */     return CODEC;
/*     */   }
/*     */   
/*     */   public CakeBlock(AbstractBlock.Settings settings) {
/*  42 */     super(settings);
/*  43 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)BITES, Integer.valueOf(0)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  48 */     return SHAPES_BY_BITES[((Integer)state.get((Property)BITES)).intValue()];
/*     */   }
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/*     */     CandleBlock candleBlock;
/*  53 */     Item item = stack.getItem();
/*  54 */     if (stack.isIn(ItemTags.CANDLES) && ((Integer)state.get((Property)BITES)).intValue() == 0) { Block block = Block.getBlockFromItem(item); if (block instanceof CandleBlock) { candleBlock = (CandleBlock)block;
/*     */         
/*     */          }
/*     */       
/*     */       else
/*     */       
/*     */       { 
/*     */         
/*  62 */         return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION; }  } else { return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION; }
/*     */      stack.decrementUnlessCreative(1, (LivingEntity)player);
/*     */     world.playSound(null, pos, SoundEvents.BLOCK_CAKE_ADD_CANDLE, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */     world.setBlockState(pos, CandleCakeBlock.getCandleCakeFromCandle(candleBlock));
/*     */     world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.BLOCK_CHANGE, pos);
/*     */     player.incrementStat(Stats.USED.getOrCreateStat(item));
/*  68 */     return (ActionResult)ActionResult.SUCCESS; } protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { if (world.isClient) {
/*  69 */       if (tryEat((WorldAccess)world, pos, state, player).isAccepted()) {
/*  70 */         return (ActionResult)ActionResult.SUCCESS;
/*     */       }
/*     */       
/*  73 */       if (player.getStackInHand(Hand.MAIN_HAND).isEmpty()) {
/*  74 */         return (ActionResult)ActionResult.CONSUME;
/*     */       }
/*     */     } 
/*     */     
/*  78 */     return tryEat((WorldAccess)world, pos, state, player); }
/*     */ 
/*     */   
/*     */   protected static ActionResult tryEat(WorldAccess world, BlockPos pos, BlockState state, PlayerEntity player) {
/*  82 */     if (!player.canConsume(false)) {
/*  83 */       return (ActionResult)ActionResult.PASS;
/*     */     }
/*  85 */     player.incrementStat(Stats.EAT_CAKE_SLICE);
/*  86 */     player.getHungerManager().add(2, 0.1F);
/*  87 */     int i = ((Integer)state.get((Property)BITES)).intValue();
/*  88 */     world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.EAT, pos);
/*  89 */     if (i < 6) {
/*  90 */       world.setBlockState(pos, (BlockState)state.with((Property)BITES, Integer.valueOf(i + 1)), 3);
/*     */     } else {
/*  92 */       world.removeBlock(pos, false);
/*  93 */       world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.BLOCK_DESTROY, pos);
/*     */     } 
/*     */     
/*  96 */     return (ActionResult)ActionResult.SUCCESS;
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
/*     */   
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 111 */     if (direction == Direction.DOWN && !state.canPlaceAt(world, pos))
/* 112 */       return Blocks.AIR.getDefaultState(); 
/* 113 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 118 */     return world.getBlockState(pos.down()).isSolid();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 123 */     builder.add(new Property[] { (Property)BITES });
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 128 */     return getComparatorOutput(((Integer)state.get((Property)BITES)).intValue());
/*     */   }
/*     */   
/*     */   public static int getComparatorOutput(int bites) {
/* 132 */     return (7 - bites) * 2;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/* 137 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 142 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CakeBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */