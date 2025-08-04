/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.dispenser.ItemDispenserBehavior;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.CrafterBlockEntity;
/*     */ import net.minecraft.block.entity.HopperBlockEntity;
/*     */ import net.minecraft.block.enums.Orientation;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.recipe.CraftingRecipe;
/*     */ import net.minecraft.recipe.RecipeCache;
/*     */ import net.minecraft.recipe.RecipeEntry;
/*     */ import net.minecraft.recipe.input.CraftingRecipeInput;
/*     */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.ItemScatterer;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class CrafterBlock extends BlockWithEntity {
/*     */   public static final MapCodec<CrafterBlock> CODEC = createCodec(CrafterBlock::new);
/*     */   public static final BooleanProperty CRAFTING = Properties.CRAFTING;
/*     */   public static final BooleanProperty TRIGGERED = Properties.TRIGGERED;
/*     */   private static final EnumProperty<Orientation> ORIENTATION = Properties.ORIENTATION;
/*     */   private static final int field_46802 = 6;
/*     */   private static final int TRIGGER_DELAY = 4;
/*     */   private static final RecipeCache RECIPE_CACHE = new RecipeCache(10);
/*     */   private static final int field_50015 = 17;
/*     */   
/*     */   public CrafterBlock(AbstractBlock.Settings settings) {
/*  54 */     super(settings);
/*  55 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)ORIENTATION, (Comparable)Orientation.NORTH_UP)).with((Property)TRIGGERED, Boolean.valueOf(false))).with((Property)CRAFTING, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected MapCodec<CrafterBlock> getCodec() {
/*  60 */     return CODEC;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/*  65 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/*  70 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof CrafterBlockEntity) { CrafterBlockEntity crafterBlockEntity = (CrafterBlockEntity)blockEntity; return crafterBlockEntity.getComparatorOutput(); }  return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/*  75 */     boolean bl = world.isReceivingRedstonePower(pos);
/*  76 */     boolean bl2 = ((Boolean)state.get((Property)TRIGGERED)).booleanValue();
/*  77 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/*  78 */     if (bl && !bl2) {
/*  79 */       world.scheduleBlockTick(pos, this, 4);
/*  80 */       world.setBlockState(pos, (BlockState)state.with((Property)TRIGGERED, Boolean.valueOf(true)), 2);
/*  81 */       setTriggered(blockEntity, true);
/*  82 */     } else if (!bl && bl2) {
/*  83 */       world.setBlockState(pos, (BlockState)((BlockState)state.with((Property)TRIGGERED, Boolean.valueOf(false))).with((Property)CRAFTING, Boolean.valueOf(false)), 2);
/*  84 */       setTriggered(blockEntity, false);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  90 */     craft(state, world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/*  96 */     return world.isClient ? null : validateTicker(type, BlockEntityType.CRAFTER, CrafterBlockEntity::tickCrafting);
/*     */   }
/*     */   
/*     */   private void setTriggered(@Nullable BlockEntity blockEntity, boolean triggered) {
/* 100 */     if (blockEntity instanceof CrafterBlockEntity) { CrafterBlockEntity crafterBlockEntity = (CrafterBlockEntity)blockEntity;
/* 101 */       crafterBlockEntity.setTriggered(triggered); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 107 */     CrafterBlockEntity crafterBlockEntity = new CrafterBlockEntity(pos, state);
/* 108 */     crafterBlockEntity.setTriggered((state.contains((Property)TRIGGERED) && ((Boolean)state.get((Property)TRIGGERED)).booleanValue()));
/* 109 */     return (BlockEntity)crafterBlockEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 114 */     Direction direction = ctx.getPlayerLookDirection().getOpposite();
/*     */     
/* 116 */     switch (null.field_46804[direction.ordinal()]) { default: throw new MatchException(null, null);
/*     */       case 1: 
/*     */       case 2: 
/* 119 */       case 3: case 4: case 5: case 6: break; }  Direction direction2 = Direction.UP;
/*     */     
/* 121 */     return (BlockState)((BlockState)getDefaultState()
/* 122 */       .with((Property)ORIENTATION, (Comparable)Orientation.byDirections(direction, direction2)))
/* 123 */       .with((Property)TRIGGERED, Boolean.valueOf(ctx.getWorld().isReceivingRedstonePower(ctx.getBlockPos())));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) {
/* 128 */     if (((Boolean)state.get((Property)TRIGGERED)).booleanValue()) {
/* 129 */       world.scheduleBlockTick(pos, this, 4);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 135 */     ItemScatterer.onStateReplaced(state, (World)world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 140 */     if (!world.isClient) { BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof CrafterBlockEntity) { CrafterBlockEntity crafterBlockEntity = (CrafterBlockEntity)blockEntity;
/* 141 */         player.openHandledScreen((NamedScreenHandlerFactory)crafterBlockEntity); }
/*     */        }
/*     */     
/* 144 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */   protected void craft(BlockState state, ServerWorld world, BlockPos pos) {
/*     */     CrafterBlockEntity crafterBlockEntity;
/* 148 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof CrafterBlockEntity) { crafterBlockEntity = (CrafterBlockEntity)blockEntity; } else { return; }
/* 149 */      CraftingRecipeInput craftingRecipeInput = crafterBlockEntity.createRecipeInput();
/* 150 */     Optional<RecipeEntry<CraftingRecipe>> optional = getCraftingRecipe(world, craftingRecipeInput);
/* 151 */     if (optional.isEmpty()) {
/* 152 */       world.syncWorldEvent(1050, pos, 0); return;
/*     */     } 
/* 154 */     RecipeEntry<CraftingRecipe> recipeEntry = optional.get();
/* 155 */     ItemStack itemStack = ((CraftingRecipe)recipeEntry.value()).craft((RecipeInput)craftingRecipeInput, (RegistryWrapper.WrapperLookup)world.getRegistryManager());
/* 156 */     if (itemStack.isEmpty()) {
/* 157 */       world.syncWorldEvent(1050, pos, 0); return;
/*     */     } 
/* 159 */     crafterBlockEntity.setCraftingTicksRemaining(6);
/* 160 */     world.setBlockState(pos, (BlockState)state.with((Property)CRAFTING, Boolean.valueOf(true)), 2);
/* 161 */     itemStack.onCraftByCrafter((World)world);
/* 162 */     transferOrSpawnStack(world, pos, crafterBlockEntity, itemStack, state, recipeEntry);
/*     */     
/* 164 */     for (ItemStack itemStack2 : ((CraftingRecipe)recipeEntry.value()).getRecipeRemainders(craftingRecipeInput)) {
/* 165 */       if (!itemStack2.isEmpty()) {
/* 166 */         transferOrSpawnStack(world, pos, crafterBlockEntity, itemStack2, state, recipeEntry);
/*     */       }
/*     */     } 
/*     */     
/* 170 */     crafterBlockEntity.getHeldStacks().forEach(stack -> {
/*     */           if (stack.isEmpty())
/*     */             return; 
/*     */           stack.decrement(1);
/*     */         });
/* 175 */     crafterBlockEntity.markDirty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<RecipeEntry<CraftingRecipe>> getCraftingRecipe(ServerWorld world, CraftingRecipeInput input) {
/* 182 */     return RECIPE_CACHE.getRecipe(world, input);
/*     */   }
/*     */   
/*     */   private void transferOrSpawnStack(ServerWorld world, BlockPos pos, CrafterBlockEntity blockEntity, ItemStack stack, BlockState state, RecipeEntry<?> recipe) {
/* 186 */     Direction direction = ((Orientation)state.get((Property)ORIENTATION)).getFacing();
/* 187 */     Inventory inventory = HopperBlockEntity.getInventoryAt((World)world, pos.offset(direction));
/* 188 */     ItemStack itemStack = stack.copy();
/* 189 */     if (inventory != null && (inventory instanceof CrafterBlockEntity || stack.getCount() > inventory.getMaxCount(stack))) {
/* 190 */       while (!itemStack.isEmpty()) {
/* 191 */         ItemStack itemStack2 = itemStack.copyWithCount(1);
/* 192 */         ItemStack itemStack3 = HopperBlockEntity.transfer((Inventory)blockEntity, inventory, itemStack2, direction.getOpposite());
/* 193 */         if (!itemStack3.isEmpty()) {
/*     */           break;
/*     */         }
/*     */         
/* 197 */         itemStack.decrement(1);
/*     */       } 
/* 199 */     } else if (inventory != null) {
/* 200 */       while (!itemStack.isEmpty()) {
/* 201 */         int i = itemStack.getCount();
/* 202 */         itemStack = HopperBlockEntity.transfer((Inventory)blockEntity, inventory, itemStack, direction.getOpposite());
/* 203 */         if (i == itemStack.getCount()) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 209 */     if (!itemStack.isEmpty()) {
/* 210 */       Vec3d vec3d = Vec3d.ofCenter((Vec3i)pos);
/* 211 */       Vec3d vec3d2 = vec3d.offset(direction, 0.7D);
/* 212 */       ItemDispenserBehavior.spawnItem((World)world, itemStack, 6, direction, (Position)vec3d2);
/*     */       
/* 214 */       for (ServerPlayerEntity serverPlayerEntity : world.getNonSpectatingEntities(ServerPlayerEntity.class, Box.of(vec3d, 17.0D, 17.0D, 17.0D))) {
/* 215 */         Criteria.CRAFTER_RECIPE_CRAFTED.trigger(serverPlayerEntity, recipe.id(), (List)blockEntity.getHeldStacks());
/*     */       }
/*     */       
/* 218 */       world.syncWorldEvent(1049, pos, 0);
/* 219 */       world.syncWorldEvent(2010, pos, direction.getIndex());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 225 */     return (BlockState)state.with((Property)ORIENTATION, (Comparable)rotation.getDirectionTransformation().mapJigsawOrientation((Orientation)state.get((Property)ORIENTATION)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 230 */     return (BlockState)state.with((Property)ORIENTATION, (Comparable)mirror.getDirectionTransformation().mapJigsawOrientation((Orientation)state.get((Property)ORIENTATION)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 235 */     builder.add(new Property[] { (Property)ORIENTATION, (Property)TRIGGERED, (Property)CRAFTING });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CrafterBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */