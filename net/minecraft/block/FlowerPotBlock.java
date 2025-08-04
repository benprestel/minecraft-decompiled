/*     */ package net.minecraft.block;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.BlockItem;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class FlowerPotBlock extends Block {
/*  30 */   private static final Map<Block, Block> CONTENT_TO_POTTED = Maps.newHashMap(); public static final MapCodec<FlowerPotBlock> CODEC; private static final VoxelShape SHAPE = Block.createColumnShape(6.0D, 0.0D, 6.0D); private final Block content; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Registries.BLOCK.getCodec().fieldOf("potted").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, FlowerPotBlock::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapCodec<FlowerPotBlock> getCodec() {
/*  39 */     return CODEC;
/*     */   }
/*     */   
/*     */   public FlowerPotBlock(Block content, AbstractBlock.Settings settings) {
/*  43 */     super(settings);
/*  44 */     this.content = content;
/*  45 */     CONTENT_TO_POTTED.put(content, this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  50 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/*  55 */     Item item = stack.getItem(); BlockItem blockItem = (BlockItem)item; BlockState blockState = ((item instanceof BlockItem) ? CONTENT_TO_POTTED.getOrDefault(blockItem.getBlock(), Blocks.AIR) : Blocks.AIR).getDefaultState();
/*     */ 
/*     */ 
/*     */     
/*  59 */     if (blockState.isAir())
/*  60 */       return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION; 
/*  61 */     if (!isEmpty()) {
/*  62 */       return (ActionResult)ActionResult.CONSUME;
/*     */     }
/*  64 */     world.setBlockState(pos, blockState, 3);
/*  65 */     world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.BLOCK_CHANGE, pos);
/*  66 */     player.incrementStat(Stats.POT_FLOWER);
/*  67 */     stack.decrementUnlessCreative(1, (LivingEntity)player);
/*  68 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  74 */     if (isEmpty()) {
/*  75 */       return (ActionResult)ActionResult.CONSUME;
/*     */     }
/*  77 */     ItemStack itemStack = new ItemStack(this.content);
/*  78 */     if (!player.giveItemStack(itemStack)) {
/*  79 */       player.dropItem(itemStack, false);
/*     */     }
/*     */     
/*  82 */     world.setBlockState(pos, Blocks.FLOWER_POT.getDefaultState(), 3);
/*  83 */     world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.BLOCK_CHANGE, pos);
/*  84 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/*  90 */     return isEmpty() ? super.getPickStack(world, pos, state, includeData) : new ItemStack(this.content);
/*     */   }
/*     */   
/*     */   private boolean isEmpty() {
/*  94 */     return (this.content == Blocks.AIR);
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
/* 108 */     if (direction == Direction.DOWN && !state.canPlaceAt(world, pos))
/* 109 */       return Blocks.AIR.getDefaultState(); 
/* 110 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */   
/*     */   public Block getContent() {
/* 114 */     return this.content;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 119 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasRandomTicks(BlockState state) {
/* 124 */     return (state.isOf(Blocks.POTTED_OPEN_EYEBLOSSOM) || state.isOf(Blocks.POTTED_CLOSED_EYEBLOSSOM));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 129 */     if (hasRandomTicks(state) && world.getDimension().natural()) {
/* 130 */       boolean bl = (this.content == Blocks.OPEN_EYEBLOSSOM);
/* 131 */       boolean bl2 = CreakingHeartBlock.isNightAndNatural((World)world);
/* 132 */       if (bl != bl2) {
/* 133 */         world.setBlockState(pos, getToggledState(state), 3);
/* 134 */         EyeblossomBlock.EyeblossomState eyeblossomState = EyeblossomBlock.EyeblossomState.of(bl).getOpposite();
/* 135 */         eyeblossomState.spawnTrailParticle(world, pos, random);
/* 136 */         world.playSound(null, pos, eyeblossomState.getLongSound(), SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */       } 
/*     */     } 
/*     */     
/* 140 */     super.randomTick(state, world, pos, random);
/*     */   }
/*     */   
/*     */   public BlockState getToggledState(BlockState state) {
/* 144 */     if (state.isOf(Blocks.POTTED_OPEN_EYEBLOSSOM)) {
/* 145 */       return Blocks.POTTED_CLOSED_EYEBLOSSOM.getDefaultState();
/*     */     }
/* 147 */     return state.isOf(Blocks.POTTED_CLOSED_EYEBLOSSOM) ? Blocks.POTTED_OPEN_EYEBLOSSOM.getDefaultState() : state;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\FlowerPotBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */