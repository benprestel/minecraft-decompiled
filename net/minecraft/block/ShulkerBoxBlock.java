/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.ShulkerBoxBlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.mob.ShulkerEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.ItemScatterer;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ShulkerBoxBlock extends BlockWithEntity {
/*     */   public static final MapCodec<ShulkerBoxBlock> CODEC;
/*  43 */   public static final Map<Direction, VoxelShape> SHAPES_BY_DIRECTION = VoxelShapes.createFacingShapeMap(Block.createCuboidZShape(16.0D, 0.0D, 1.0D)); public static final EnumProperty<Direction> FACING = FacingBlock.FACING; public static final Identifier CONTENTS_DYNAMIC_DROP_ID = Identifier.ofVanilla("contents"); @Nullable private final DyeColor color; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DyeColor.CODEC.optionalFieldOf("color").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, ())); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapCodec<ShulkerBoxBlock> getCodec() {
/*  54 */     return CODEC;
/*     */   }
/*     */   
/*     */   public ShulkerBoxBlock(@Nullable DyeColor color, AbstractBlock.Settings settings) {
/*  58 */     super(settings);
/*  59 */     this.color = color;
/*  60 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.UP));
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/*  65 */     return (BlockEntity)new ShulkerBoxBlockEntity(this.color, pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/*  71 */     return validateTicker(type, BlockEntityType.SHULKER_BOX, ShulkerBoxBlockEntity::tick);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  76 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof ShulkerBoxBlockEntity) { ShulkerBoxBlockEntity shulkerBoxBlockEntity = (ShulkerBoxBlockEntity)blockEntity; if (canOpen(state, world, pos, shulkerBoxBlockEntity)) {
/*     */ 
/*     */           
/*  79 */           player.openHandledScreen((NamedScreenHandlerFactory)shulkerBoxBlockEntity);
/*  80 */           player.incrementStat(Stats.OPEN_SHULKER_BOX);
/*  81 */           PiglinBrain.onGuardedBlockInteracted(serverWorld, player, true);
/*     */         }  }
/*     */        }
/*  84 */      return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */   
/*     */   private static boolean canOpen(BlockState state, World world, BlockPos pos, ShulkerBoxBlockEntity entity) {
/*  88 */     if (entity.getAnimationStage() != ShulkerBoxBlockEntity.AnimationStage.CLOSED) {
/*  89 */       return true;
/*     */     }
/*  91 */     Box box = ShulkerEntity.calculateBoundingBox(1.0F, (Direction)state.get((Property)FACING), 0.0F, 0.5F, pos.toBottomCenterPos()).contract(1.0E-6D);
/*  92 */     return world.isSpaceEmpty(box);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  98 */     return (BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getSide());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 103 */     builder.add(new Property[] { (Property)FACING });
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
/* 108 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 109 */     if (blockEntity instanceof ShulkerBoxBlockEntity) { ShulkerBoxBlockEntity shulkerBoxBlockEntity = (ShulkerBoxBlockEntity)blockEntity;
/* 110 */       if (!world.isClient && player.shouldSkipBlockDrops() && !shulkerBoxBlockEntity.isEmpty()) {
/* 111 */         ItemStack itemStack = getItemStack(getColor());
/* 112 */         itemStack.applyComponentsFrom(blockEntity.createComponentMap());
/* 113 */         ItemEntity itemEntity = new ItemEntity(world, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, itemStack);
/* 114 */         itemEntity.setToDefaultPickupDelay();
/* 115 */         world.spawnEntity((Entity)itemEntity);
/*     */       } else {
/* 117 */         shulkerBoxBlockEntity.generateLoot(player);
/*     */       }  }
/*     */ 
/*     */     
/* 121 */     return super.onBreak(world, pos, state, player);
/*     */   }
/*     */ 
/*     */   
/*     */   protected List<ItemStack> getDroppedStacks(BlockState state, LootWorldContext.Builder builder) {
/* 126 */     BlockEntity blockEntity = (BlockEntity)builder.getOptional(LootContextParameters.BLOCK_ENTITY);
/* 127 */     if (blockEntity instanceof ShulkerBoxBlockEntity) { ShulkerBoxBlockEntity shulkerBoxBlockEntity = (ShulkerBoxBlockEntity)blockEntity;
/* 128 */       builder = builder.addDynamicDrop(CONTENTS_DYNAMIC_DROP_ID, lootConsumer -> {
/*     */             for (int i = 0; i < shulkerBoxBlockEntity.size(); i++) {
/*     */               lootConsumer.accept(shulkerBoxBlockEntity.getStack(i));
/*     */             }
/*     */           }); }
/*     */ 
/*     */     
/* 135 */     return super.getDroppedStacks(state, builder);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 140 */     ItemScatterer.onStateReplaced(state, (World)world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getSidesShape(BlockState state, BlockView world, BlockPos pos) {
/* 145 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof ShulkerBoxBlockEntity) { ShulkerBoxBlockEntity shulkerBoxBlockEntity = (ShulkerBoxBlockEntity)blockEntity; if (!shulkerBoxBlockEntity.suffocates())
/* 146 */         return SHAPES_BY_DIRECTION.get(((Direction)state.get((Property)FACING)).getOpposite());  }
/* 147 */      return VoxelShapes.fullCube();
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 152 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof ShulkerBoxBlockEntity) { ShulkerBoxBlockEntity shulkerBoxBlockEntity = (ShulkerBoxBlockEntity)blockEntity;
/* 153 */       return VoxelShapes.cuboid(shulkerBoxBlockEntity.getBoundingBox(state)); }
/* 154 */      return VoxelShapes.fullCube();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isTransparent(BlockState state) {
/* 159 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/* 164 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 169 */     return ScreenHandler.calculateComparatorOutput(world.getBlockEntity(pos));
/*     */   }
/*     */   
/*     */   public static Block get(@Nullable DyeColor dyeColor) {
/* 173 */     if (dyeColor == null) {
/* 174 */       return Blocks.SHULKER_BOX;
/*     */     }
/* 176 */     switch (null.field_11497[dyeColor.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: case 4: case 5: case 6: case 7: case 8: case 9: case 10: case 11: case 12: case 13: case 14: case 15: case 16: break; }  return 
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
/* 192 */       Blocks.PURPLE_SHULKER_BOX;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public DyeColor getColor() {
/* 199 */     return this.color;
/*     */   }
/*     */   
/*     */   public static ItemStack getItemStack(@Nullable DyeColor color) {
/* 203 */     return new ItemStack(get(color));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 208 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 213 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ShulkerBoxBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */