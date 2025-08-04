/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.passive.TurtleEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class TurtleEggBlock
/*     */   extends Block
/*     */ {
/*     */   public static final MapCodec<TurtleEggBlock> CODEC = createCodec(TurtleEggBlock::new);
/*     */   public static final IntProperty HATCH = Properties.HATCH;
/*     */   public static final IntProperty EGGS = Properties.EGGS;
/*     */   public static final int field_31272 = 2;
/*     */   public static final int field_31273 = 1;
/*     */   public static final int field_31274 = 4;
/*     */   private static final VoxelShape SINGLE_SHAPE = Block.createCuboidShape(3.0D, 0.0D, 3.0D, 12.0D, 7.0D, 12.0D);
/*     */   private static final VoxelShape MULTIPLE_SHAPE = Block.createColumnShape(14.0D, 0.0D, 7.0D);
/*     */   
/*     */   public MapCodec<TurtleEggBlock> getCodec() {
/*  44 */     return CODEC;
/*     */   }
/*     */   
/*     */   public TurtleEggBlock(AbstractBlock.Settings settings) {
/*  48 */     super(settings);
/*  49 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)HATCH, Integer.valueOf(0))).with((Property)EGGS, Integer.valueOf(1)));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) {
/*  54 */     if (!entity.bypassesSteppingEffects()) {
/*  55 */       tryBreakEgg(world, state, pos, entity, 100);
/*     */     }
/*     */     
/*  58 */     super.onSteppedOn(world, pos, state, entity);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, double fallDistance) {
/*  63 */     if (!(entity instanceof net.minecraft.entity.mob.ZombieEntity)) {
/*  64 */       tryBreakEgg(world, state, pos, entity, 3);
/*     */     }
/*     */     
/*  67 */     super.onLandedUpon(world, state, pos, entity, fallDistance);
/*     */   }
/*     */   
/*     */   private void tryBreakEgg(World world, BlockState state, BlockPos pos, Entity entity, int inverseChance) {
/*  71 */     if (state.isOf(Blocks.TURTLE_EGG) && world instanceof ServerWorld) {
/*  72 */       ServerWorld serverWorld = (ServerWorld)world;
/*  73 */       if (breaksEgg(serverWorld, entity) && world.random
/*  74 */         .nextInt(inverseChance) == 0)
/*  75 */         breakEgg((World)serverWorld, pos, state); 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void breakEgg(World world, BlockPos pos, BlockState state) {
/*  80 */     world.playSound(null, pos, SoundEvents.ENTITY_TURTLE_EGG_BREAK, SoundCategory.BLOCKS, 0.7F, 0.9F + world.random.nextFloat() * 0.2F);
/*  81 */     int i = ((Integer)state.get((Property)EGGS)).intValue();
/*  82 */     if (i <= 1) {
/*  83 */       world.breakBlock(pos, false);
/*     */     } else {
/*  85 */       world.setBlockState(pos, (BlockState)state.with((Property)EGGS, Integer.valueOf(i - 1)), 2);
/*  86 */       world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_DESTROY, pos, GameEvent.Emitter.of(state));
/*  87 */       world.syncWorldEvent(2001, pos, Block.getRawIdFromState(state));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  93 */     if (shouldHatchProgress((World)world) && isSandBelow((BlockView)world, pos)) {
/*  94 */       int i = ((Integer)state.get((Property)HATCH)).intValue();
/*  95 */       if (i < 2) {
/*  96 */         world.playSound(null, pos, SoundEvents.ENTITY_TURTLE_EGG_CRACK, SoundCategory.BLOCKS, 0.7F, 0.9F + random.nextFloat() * 0.2F);
/*  97 */         world.setBlockState(pos, (BlockState)state.with((Property)HATCH, Integer.valueOf(i + 1)), 2);
/*  98 */         world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(state));
/*     */       } else {
/* 100 */         world.playSound(null, pos, SoundEvents.ENTITY_TURTLE_EGG_HATCH, SoundCategory.BLOCKS, 0.7F, 0.9F + random.nextFloat() * 0.2F);
/* 101 */         world.removeBlock(pos, false);
/* 102 */         world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_DESTROY, pos, GameEvent.Emitter.of(state));
/*     */         
/* 104 */         for (int j = 0; j < ((Integer)state.get((Property)EGGS)).intValue(); j++) {
/* 105 */           world.syncWorldEvent(2001, pos, Block.getRawIdFromState(state));
/* 106 */           TurtleEntity turtleEntity = (TurtleEntity)EntityType.TURTLE.create((World)world, SpawnReason.BREEDING);
/* 107 */           if (turtleEntity != null) {
/* 108 */             turtleEntity.setBreedingAge(-24000);
/* 109 */             turtleEntity.setHomePos(pos);
/* 110 */             turtleEntity.refreshPositionAndAngles(pos.getX() + 0.3D + j * 0.2D, pos.getY(), pos.getZ() + 0.3D, 0.0F, 0.0F);
/* 111 */             world.spawnEntity((Entity)turtleEntity);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean isSandBelow(BlockView world, BlockPos pos) {
/* 119 */     return isSand(world, pos.down());
/*     */   }
/*     */   
/*     */   public static boolean isSand(BlockView world, BlockPos pos) {
/* 123 */     return world.getBlockState(pos).isIn(BlockTags.SAND);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 128 */     if (isSandBelow((BlockView)world, pos) && !world.isClient) {
/* 129 */       world.syncWorldEvent(2012, pos, 15);
/*     */     }
/*     */   }
/*     */   
/*     */   private boolean shouldHatchProgress(World world) {
/* 134 */     float f = world.getSkyAngle(1.0F);
/* 135 */     return (f < 0.69D && f > 0.65D) ? true : ((world.random.nextInt(500) == 0));
/*     */   }
/*     */ 
/*     */   
/*     */   public void afterBreak(World world, PlayerEntity player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack tool) {
/* 140 */     super.afterBreak(world, player, pos, state, blockEntity, tool);
/* 141 */     breakEgg(world, pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canReplace(BlockState state, ItemPlacementContext context) {
/* 146 */     return (!context.shouldCancelInteraction() && context.getStack().isOf(asItem()) && ((Integer)state.get((Property)EGGS)).intValue() < 4) ? true : super.canReplace(state, context);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 152 */     BlockState blockState = ctx.getWorld().getBlockState(ctx.getBlockPos());
/* 153 */     return blockState.isOf(this) ? (BlockState)blockState.with((Property)EGGS, Integer.valueOf(Math.min(4, ((Integer)blockState.get((Property)EGGS)).intValue() + 1))) : super.getPlacementState(ctx);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 158 */     return (((Integer)state.get((Property)EGGS)).intValue() == 1) ? SINGLE_SHAPE : MULTIPLE_SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 163 */     builder.add(new Property[] { (Property)HATCH, (Property)EGGS });
/*     */   }
/*     */   
/*     */   private boolean breaksEgg(ServerWorld world, Entity entity) {
/* 167 */     if (entity instanceof TurtleEntity || entity instanceof net.minecraft.entity.passive.BatEntity) {
/* 168 */       return false;
/*     */     }
/* 170 */     return (entity instanceof net.minecraft.entity.LivingEntity) ? ((entity instanceof PlayerEntity || world.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING))) : false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TurtleEggBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */