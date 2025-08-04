/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.VaultBlockEntity;
/*     */ import net.minecraft.block.enums.VaultState;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class VaultBlock extends BlockWithEntity {
/*     */   public static final MapCodec<VaultBlock> CODEC = createCodec(VaultBlock::new);
/*     */   public static final Property<VaultState> VAULT_STATE = (Property<VaultState>)Properties.VAULT_STATE;
/*     */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING;
/*     */   public static final BooleanProperty OMINOUS = Properties.OMINOUS;
/*     */   
/*     */   public MapCodec<VaultBlock> getCodec() {
/*  36 */     return CODEC;
/*     */   }
/*     */   
/*     */   public VaultBlock(AbstractBlock.Settings settings) {
/*  40 */     super(settings);
/*  41 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with(VAULT_STATE, (Comparable)VaultState.INACTIVE)).with((Property)OMINOUS, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/*  46 */     if (stack.isEmpty() || state.get(VAULT_STATE) != VaultState.ACTIVE)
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
/*  59 */       return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION; }  if (world instanceof ServerWorld) {
/*     */       VaultBlockEntity vaultBlockEntity; ServerWorld serverWorld = (ServerWorld)world; BlockEntity blockEntity = serverWorld.getBlockEntity(pos); if (blockEntity instanceof VaultBlockEntity) {
/*     */         vaultBlockEntity = (VaultBlockEntity)blockEntity;
/*     */       } else {
/*     */         return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
/*     */       }  VaultBlockEntity.Server.tryUnlock(serverWorld, pos, state, vaultBlockEntity.getConfig(), vaultBlockEntity.getServerData(), vaultBlockEntity.getSharedData(), player, stack);
/*     */     } 
/*  66 */     return (ActionResult)ActionResult.SUCCESS_SERVER; } @Nullable public BlockEntity createBlockEntity(BlockPos pos, BlockState state) { return (BlockEntity)new VaultBlockEntity(pos, state); }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  71 */     builder.add(new Property[] { (Property)FACING, VAULT_STATE, (Property)OMINOUS });
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/*  77 */     ServerWorld serverWorld = (ServerWorld)world; return (world instanceof ServerWorld) ? 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  82 */       validateTicker(type, BlockEntityType.VAULT, (worldx, pos, statex, blockEntity) -> VaultBlockEntity.Server.tick(serverWorld, pos, statex, blockEntity.getConfig(), blockEntity.getServerData(), blockEntity.getSharedData())) : 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  88 */       validateTicker(type, BlockEntityType.VAULT, (worldx, pos, statex, blockEntity) -> VaultBlockEntity.Client.tick(worldx, pos, statex, blockEntity.getClientData(), blockEntity.getSharedData()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  94 */     return (BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing().getOpposite());
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState rotate(BlockState state, BlockRotation rotation) {
/*  99 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState mirror(BlockState state, BlockMirror mirror) {
/* 104 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\VaultBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */