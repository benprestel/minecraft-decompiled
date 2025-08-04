/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ 
/*     */ public class SweetBerryBushBlock extends PlantBlock implements Fertilizable {
/*     */   public static final MapCodec<SweetBerryBushBlock> CODEC = createCodec(SweetBerryBushBlock::new);
/*     */   private static final float MIN_MOVEMENT_FOR_DAMAGE = 0.003F;
/*     */   public static final int MAX_AGE = 3;
/*     */   public static final IntProperty AGE = Properties.AGE_3;
/*     */   private static final VoxelShape SMALL_SHAPE = Block.createColumnShape(10.0D, 0.0D, 8.0D);
/*     */   private static final VoxelShape LARGE_SHAPE = Block.createColumnShape(14.0D, 0.0D, 16.0D);
/*     */   
/*     */   public MapCodec<SweetBerryBushBlock> getCodec() {
/*  40 */     return CODEC;
/*     */   }
/*     */   
/*     */   public SweetBerryBushBlock(AbstractBlock.Settings settings) {
/*  44 */     super(settings);
/*  45 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)AGE, Integer.valueOf(0)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/*  50 */     return new ItemStack((ItemConvertible)Items.SWEET_BERRIES);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  55 */     switch (((Integer)state.get((Property)AGE)).intValue()) { case 0: default: case 3: break; }  return 
/*     */       
/*  57 */       VoxelShapes.fullCube();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean hasRandomTicks(BlockState state) {
/*  64 */     return (((Integer)state.get((Property)AGE)).intValue() < 3);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  69 */     int i = ((Integer)state.get((Property)AGE)).intValue();
/*  70 */     if (i < 3 && random.nextInt(5) == 0 && world.getBaseLightLevel(pos.up(), 0) >= 9) {
/*  71 */       BlockState blockState = (BlockState)state.with((Property)AGE, Integer.valueOf(i + 1));
/*  72 */       world.setBlockState(pos, blockState, 2);
/*  73 */       world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(blockState));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/*  79 */     if (!(entity instanceof net.minecraft.entity.LivingEntity) || entity.getType() == EntityType.FOX || entity.getType() == EntityType.BEE)
/*  80 */       return;  entity.slowMovement(state, new Vec3d(0.800000011920929D, 0.75D, 0.800000011920929D));
/*  81 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (((Integer)state.get((Property)AGE)).intValue() != 0) {
/*  82 */         Vec3d vec3d = entity.isControlledByPlayer() ? entity.getMovement() : entity.getLastRenderPos().subtract(entity.getPos());
/*  83 */         if (vec3d.horizontalLengthSquared() > 0.0D) {
/*  84 */           double d = Math.abs(vec3d.getX());
/*  85 */           double e = Math.abs(vec3d.getZ());
/*  86 */           if (d >= 0.003000000026077032D || e >= 0.003000000026077032D) {
/*  87 */             entity.damage(serverWorld, world.getDamageSources().sweetBerryBush(), 1.0F);
/*     */           }
/*     */         } 
/*     */         return;
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/*  96 */     int i = ((Integer)state.get((Property)AGE)).intValue();
/*  97 */     boolean bl = (i == 3);
/*  98 */     return (ActionResult)((!bl && stack.isOf(Items.BONE_MEAL)) ? ActionResult.PASS : super.onUseWithItem(stack, state, world, pos, player, hand, hit));
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 103 */     int i = ((Integer)state.get((Property)AGE)).intValue();
/* 104 */     boolean bl = (i == 3);
/* 105 */     if (i > 1) {
/* 106 */       int j = 1 + world.random.nextInt(2);
/* 107 */       dropStack(world, pos, new ItemStack((ItemConvertible)Items.SWEET_BERRIES, j + (bl ? 1 : 0)));
/* 108 */       world.playSound(null, pos, SoundEvents.BLOCK_SWEET_BERRY_BUSH_PICK_BERRIES, SoundCategory.BLOCKS, 1.0F, 0.8F + world.random.nextFloat() * 0.4F);
/* 109 */       BlockState blockState = (BlockState)state.with((Property)AGE, Integer.valueOf(1));
/* 110 */       world.setBlockState(pos, blockState, 2);
/* 111 */       world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of((Entity)player, blockState));
/* 112 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 114 */     return super.onUse(state, world, pos, player, hit);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 120 */     builder.add(new Property[] { (Property)AGE });
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 125 */     return (((Integer)state.get((Property)AGE)).intValue() < 3);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 130 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 135 */     int i = Math.min(3, ((Integer)state.get((Property)AGE)).intValue() + 1);
/* 136 */     world.setBlockState(pos, (BlockState)state.with((Property)AGE, Integer.valueOf(i)), 2);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SweetBerryBushBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */