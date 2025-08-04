/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.JukeboxBlockEntity;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.JukeboxPlayableComponent;
/*     */ import net.minecraft.component.type.NbtComponent;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.ItemScatterer;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class JukeboxBlock extends BlockWithEntity {
/*     */   public static final MapCodec<JukeboxBlock> CODEC = createCodec(JukeboxBlock::new);
/*     */   public static final BooleanProperty HAS_RECORD = Properties.HAS_RECORD;
/*     */   
/*     */   public MapCodec<JukeboxBlock> getCodec() {
/*  34 */     return CODEC;
/*     */   }
/*     */   
/*     */   public JukeboxBlock(AbstractBlock.Settings settings) {
/*  38 */     super(settings);
/*  39 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)HAS_RECORD, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPlaced(World world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack itemStack) {
/*  44 */     super.onPlaced(world, pos, state, placer, itemStack);
/*  45 */     NbtComponent nbtComponent = (NbtComponent)itemStack.getOrDefault(DataComponentTypes.BLOCK_ENTITY_DATA, NbtComponent.DEFAULT);
/*  46 */     if (nbtComponent.contains("RecordItem")) {
/*  47 */       world.setBlockState(pos, (BlockState)state.with((Property)HAS_RECORD, Boolean.valueOf(true)), 2);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  53 */     if (((Boolean)state.get((Property)HAS_RECORD)).booleanValue()) { BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof JukeboxBlockEntity) { JukeboxBlockEntity jukeboxBlockEntity = (JukeboxBlockEntity)blockEntity;
/*  54 */         jukeboxBlockEntity.dropRecord();
/*  55 */         return (ActionResult)ActionResult.SUCCESS; }
/*     */        }
/*  57 */      return (ActionResult)ActionResult.PASS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/*  63 */     if (((Boolean)state.get((Property)HAS_RECORD)).booleanValue()) {
/*  64 */       return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
/*     */     }
/*  66 */     ItemStack itemStack = player.getStackInHand(hand);
/*  67 */     ActionResult actionResult = JukeboxPlayableComponent.tryPlayStack(world, pos, itemStack, player);
/*  68 */     return (ActionResult)(!actionResult.isAccepted() ? ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION : actionResult);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/*  74 */     ItemScatterer.onStateReplaced(state, (World)world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/*  79 */     return (BlockEntity)new JukeboxBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean emitsRedstonePower(BlockState state) {
/*  84 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/*  89 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof JukeboxBlockEntity) { JukeboxBlockEntity jukeboxBlockEntity = (JukeboxBlockEntity)blockEntity; if (jukeboxBlockEntity.getManager().isPlaying()) return 15;  }  return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/*  94 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/*  99 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof JukeboxBlockEntity) { JukeboxBlockEntity jukeboxBlockEntity = (JukeboxBlockEntity)blockEntity; return jukeboxBlockEntity.getComparatorOutput(); }  return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 104 */     builder.add(new Property[] { (Property)HAS_RECORD });
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 110 */     return ((Boolean)state.get((Property)HAS_RECORD)).booleanValue() ? validateTicker(type, BlockEntityType.JUKEBOX, JukeboxBlockEntity::tick) : null;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\JukeboxBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */