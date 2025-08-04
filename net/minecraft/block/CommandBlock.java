/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.CommandBlockBlockEntity;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.StringHelper;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.CommandBlockExecutor;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class CommandBlock extends BlockWithEntity implements OperatorBlock {
/*  36 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final MapCodec<CommandBlock> CODEC; public static final EnumProperty<Direction> FACING = FacingBlock.FACING; public static final BooleanProperty CONDITIONAL = Properties.CONDITIONAL; private final boolean auto; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.BOOL.fieldOf("automatic").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, CommandBlock::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapCodec<CommandBlock> getCodec() {
/*  45 */     return CODEC;
/*     */   }
/*     */   
/*     */   public CommandBlock(boolean auto, AbstractBlock.Settings settings) {
/*  49 */     super(settings);
/*  50 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)CONDITIONAL, Boolean.valueOf(false)));
/*  51 */     this.auto = auto;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/*  56 */     CommandBlockBlockEntity commandBlockBlockEntity = new CommandBlockBlockEntity(pos, state);
/*  57 */     commandBlockBlockEntity.setAuto(this.auto);
/*  58 */     return (BlockEntity)commandBlockBlockEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/*  63 */     if (world.isClient)
/*  64 */       return;  BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof CommandBlockBlockEntity) { CommandBlockBlockEntity commandBlockBlockEntity = (CommandBlockBlockEntity)blockEntity;
/*  65 */       update(world, pos, commandBlockBlockEntity, world.isReceivingRedstonePower(pos)); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   private void update(World world, BlockPos pos, CommandBlockBlockEntity blockEntity, boolean powered) {
/*  71 */     boolean bl = blockEntity.isPowered();
/*  72 */     if (powered == bl)
/*  73 */       return;  blockEntity.setPowered(powered);
/*  74 */     if (powered) {
/*  75 */       if (blockEntity.isAuto() || blockEntity.getCommandBlockType() == CommandBlockBlockEntity.Type.SEQUENCE) {
/*     */         return;
/*     */       }
/*     */       
/*  79 */       blockEntity.updateConditionMet();
/*  80 */       world.scheduleBlockTick(pos, this, 1);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  87 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof CommandBlockBlockEntity) { CommandBlockBlockEntity commandBlockBlockEntity = (CommandBlockBlockEntity)blockEntity;
/*  88 */       CommandBlockExecutor commandBlockExecutor = commandBlockBlockEntity.getCommandExecutor();
/*  89 */       boolean bl = !StringHelper.isEmpty(commandBlockExecutor.getCommand());
/*  90 */       CommandBlockBlockEntity.Type type = commandBlockBlockEntity.getCommandBlockType();
/*  91 */       boolean bl2 = commandBlockBlockEntity.isConditionMet();
/*  92 */       if (type == CommandBlockBlockEntity.Type.AUTO) {
/*  93 */         commandBlockBlockEntity.updateConditionMet();
/*  94 */         if (bl2) {
/*  95 */           execute(state, world, pos, commandBlockExecutor, bl);
/*  96 */         } else if (commandBlockBlockEntity.isConditionalCommandBlock()) {
/*  97 */           commandBlockExecutor.setSuccessCount(0);
/*     */         } 
/*     */         
/* 100 */         if (commandBlockBlockEntity.isPowered() || commandBlockBlockEntity.isAuto()) {
/* 101 */           world.scheduleBlockTick(pos, this, 1);
/*     */         }
/* 103 */       } else if (type == CommandBlockBlockEntity.Type.REDSTONE) {
/* 104 */         if (bl2) {
/* 105 */           execute(state, world, pos, commandBlockExecutor, bl);
/* 106 */         } else if (commandBlockBlockEntity.isConditionalCommandBlock()) {
/* 107 */           commandBlockExecutor.setSuccessCount(0);
/*     */         } 
/*     */       } 
/*     */       
/* 111 */       world.updateComparators(pos, this); }
/*     */   
/*     */   }
/*     */   
/*     */   private void execute(BlockState state, ServerWorld world, BlockPos pos, CommandBlockExecutor executor, boolean hasCommand) {
/* 116 */     if (hasCommand) {
/* 117 */       executor.execute((World)world);
/*     */     } else {
/* 119 */       executor.setSuccessCount(0);
/*     */     } 
/*     */     
/* 122 */     executeCommandChain(world, pos, (Direction)state.get((Property)FACING));
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 127 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 128 */     if (blockEntity instanceof CommandBlockBlockEntity && player.isCreativeLevelTwoOp()) {
/* 129 */       player.openCommandBlockScreen((CommandBlockBlockEntity)blockEntity);
/* 130 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 132 */     return (ActionResult)ActionResult.PASS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/* 138 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 143 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 144 */     return (blockEntity instanceof CommandBlockBlockEntity) ? ((CommandBlockBlockEntity)blockEntity).getCommandExecutor().getSuccessCount() : 0;
/*     */   }
/*     */   
/*     */   public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) {
/*     */     CommandBlockBlockEntity commandBlockBlockEntity;
/* 149 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof CommandBlockBlockEntity) { commandBlockBlockEntity = (CommandBlockBlockEntity)blockEntity; } else { return; }
/* 150 */      CommandBlockExecutor commandBlockExecutor = commandBlockBlockEntity.getCommandExecutor();
/* 151 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 152 */       if (!itemStack.contains(DataComponentTypes.BLOCK_ENTITY_DATA)) {
/* 153 */         commandBlockExecutor.setTrackOutput(serverWorld.getGameRules().getBoolean(GameRules.SEND_COMMAND_FEEDBACK));
/* 154 */         commandBlockBlockEntity.setAuto(this.auto);
/*     */       } 
/*     */       
/* 157 */       boolean bl = world.isReceivingRedstonePower(pos);
/* 158 */       update(world, pos, commandBlockBlockEntity, bl); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 165 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 170 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 175 */     builder.add(new Property[] { (Property)FACING, (Property)CONDITIONAL });
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 180 */     return (BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getPlayerLookDirection().getOpposite());
/*     */   }
/*     */   
/*     */   private static void executeCommandChain(ServerWorld world, BlockPos pos, Direction facing) {
/* 184 */     BlockPos.Mutable mutable = pos.mutableCopy();
/* 185 */     GameRules gameRules = world.getGameRules();
/* 186 */     int i = gameRules.getInt(GameRules.MAX_COMMAND_CHAIN_LENGTH);
/*     */     
/* 188 */     while (i-- > 0) {
/* 189 */       mutable.move(facing);
/* 190 */       BlockState blockState = world.getBlockState((BlockPos)mutable);
/* 191 */       Block block = blockState.getBlock();
/* 192 */       if (!blockState.isOf(Blocks.CHAIN_COMMAND_BLOCK))
/* 193 */         break;  BlockEntity blockEntity = world.getBlockEntity((BlockPos)mutable); if (!(blockEntity instanceof CommandBlockBlockEntity)) break;  CommandBlockBlockEntity commandBlockBlockEntity = (CommandBlockBlockEntity)blockEntity;
/* 194 */       if (commandBlockBlockEntity.getCommandBlockType() != CommandBlockBlockEntity.Type.SEQUENCE) {
/*     */         break;
/*     */       }
/*     */       
/* 198 */       if (commandBlockBlockEntity.isPowered() || commandBlockBlockEntity.isAuto()) {
/* 199 */         CommandBlockExecutor commandBlockExecutor = commandBlockBlockEntity.getCommandExecutor();
/* 200 */         if (commandBlockBlockEntity.updateConditionMet()) {
/* 201 */           if (commandBlockExecutor.execute((World)world))
/*     */           
/*     */           { 
/*     */             
/* 205 */             world.updateComparators((BlockPos)mutable, block); } else { break; } 
/* 206 */         } else if (commandBlockBlockEntity.isConditionalCommandBlock()) {
/* 207 */           commandBlockExecutor.setSuccessCount(0);
/*     */         } 
/*     */       } 
/*     */       
/* 211 */       facing = (Direction)blockState.get((Property)FACING);
/*     */     } 
/*     */     
/* 214 */     if (i <= 0) {
/* 215 */       int j = Math.max(gameRules.getInt(GameRules.MAX_COMMAND_CHAIN_LENGTH), 0);
/* 216 */       LOGGER.warn("Command Block chain tried to execute more than {} steps!", Integer.valueOf(j));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CommandBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */