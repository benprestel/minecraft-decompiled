/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.TestBlockEntity;
/*     */ import net.minecraft.block.enums.TestBlockMode;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.BlockStateComponent;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class TestBlock extends BlockWithEntity implements OperatorBlock {
/*     */   public static final MapCodec<TestBlock> CODEC = createCodec(TestBlock::new);
/*     */   public static final EnumProperty<TestBlockMode> MODE = Properties.TEST_BLOCK_MODE;
/*     */   
/*     */   public TestBlock(AbstractBlock.Settings settings) {
/*  32 */     super(settings);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/*  38 */     return (BlockEntity)new TestBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  43 */     BlockStateComponent blockStateComponent = (BlockStateComponent)ctx.getStack().get(DataComponentTypes.BLOCK_STATE);
/*  44 */     BlockState blockState = getDefaultState();
/*  45 */     if (blockStateComponent != null) {
/*  46 */       TestBlockMode testBlockMode = (TestBlockMode)blockStateComponent.getValue((Property)MODE);
/*  47 */       if (testBlockMode != null) {
/*  48 */         blockState = (BlockState)blockState.with((Property)MODE, (Comparable)testBlockMode);
/*     */       }
/*     */     } 
/*     */     
/*  52 */     return blockState;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  57 */     builder.add(new Property[] { (Property)MODE });
/*     */   }
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*     */     TestBlockEntity testBlockEntity;
/*  62 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof TestBlockEntity) { testBlockEntity = (TestBlockEntity)blockEntity;
/*     */ 
/*     */ 
/*     */       
/*     */        }
/*     */     
/*     */     else
/*     */     
/*     */     { 
/*     */ 
/*     */       
/*  73 */       return (ActionResult)ActionResult.PASS; }
/*     */     
/*     */     if (!player.isCreativeLevelTwoOp())
/*     */       return (ActionResult)ActionResult.PASS; 
/*     */     if (world.isClient)
/*     */       player.openTestBlockScreen(testBlockEntity); 
/*  79 */     return (ActionResult)ActionResult.SUCCESS; } protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { TestBlockEntity testBlockEntity = getBlockEntityOnServer((World)world, pos);
/*  80 */     if (testBlockEntity == null)
/*  81 */       return;  testBlockEntity.reset(); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/*  87 */     TestBlockEntity testBlockEntity = getBlockEntityOnServer(world, pos);
/*  88 */     if (testBlockEntity == null)
/*  89 */       return;  if (testBlockEntity.getMode() == TestBlockMode.START)
/*  90 */       return;  boolean bl = world.isReceivingRedstonePower(pos);
/*  91 */     boolean bl2 = testBlockEntity.isPowered();
/*  92 */     if (bl && !bl2) {
/*  93 */       testBlockEntity.setPowered(true);
/*  94 */       testBlockEntity.trigger();
/*  95 */     } else if (!bl && bl2) {
/*  96 */       testBlockEntity.setPowered(false);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static TestBlockEntity getBlockEntityOnServer(World world, BlockPos pos) {
/* 104 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; BlockEntity blockEntity = serverWorld.getBlockEntity(pos); if (blockEntity instanceof TestBlockEntity) return (TestBlockEntity)blockEntity;  }  return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 109 */     if (state.get((Property)MODE) != TestBlockMode.START)
/* 110 */       return 0; 
/* 111 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof TestBlockEntity) { TestBlockEntity testBlockEntity = (TestBlockEntity)blockEntity;
/* 112 */       return testBlockEntity.isPowered() ? 15 : 0; }
/*     */     
/* 114 */     return 0;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 120 */     ItemStack itemStack = super.getPickStack(world, pos, state, includeData);
/* 121 */     return applyBlockStateToStack(itemStack, (TestBlockMode)state.get((Property)MODE));
/*     */   }
/*     */   
/*     */   public static ItemStack applyBlockStateToStack(ItemStack stack, TestBlockMode mode) {
/* 125 */     stack.set(DataComponentTypes.BLOCK_STATE, ((BlockStateComponent)stack.getOrDefault(DataComponentTypes.BLOCK_STATE, BlockStateComponent.DEFAULT)).with((Property)MODE, (Comparable)mode));
/* 126 */     return stack;
/*     */   }
/*     */ 
/*     */   
/*     */   protected MapCodec<TestBlock> getCodec() {
/* 131 */     return CODEC;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TestBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */