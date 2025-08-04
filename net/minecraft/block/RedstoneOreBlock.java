/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.particle.DustParticleEffect;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public class RedstoneOreBlock extends Block {
/*     */   public static final MapCodec<RedstoneOreBlock> CODEC = createCodec(RedstoneOreBlock::new);
/*     */   
/*     */   public MapCodec<RedstoneOreBlock> getCodec() {
/*  28 */     return CODEC;
/*     */   }
/*     */   public static final BooleanProperty LIT = RedstoneTorchBlock.LIT;
/*     */   public RedstoneOreBlock(AbstractBlock.Settings settings) {
/*  32 */     super(settings);
/*  33 */     setDefaultState((BlockState)getDefaultState().with((Property)LIT, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockBreakStart(BlockState state, World world, BlockPos pos, PlayerEntity player) {
/*  38 */     light(state, world, pos);
/*  39 */     super.onBlockBreakStart(state, world, pos, player);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) {
/*  44 */     if (!entity.bypassesSteppingEffects()) {
/*  45 */       light(state, world, pos);
/*     */     }
/*     */     
/*  48 */     super.onSteppedOn(world, pos, state, entity);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/*  53 */     if (world.isClient) {
/*  54 */       spawnParticles(world, pos);
/*     */     } else {
/*  56 */       light(state, world, pos);
/*     */     } 
/*     */     
/*  59 */     if (stack.getItem() instanceof net.minecraft.item.BlockItem && (new ItemPlacementContext(player, hand, stack, hit)).canPlace())
/*  60 */       return (ActionResult)ActionResult.PASS; 
/*  61 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */   
/*     */   private static void light(BlockState state, World world, BlockPos pos) {
/*  65 */     spawnParticles(world, pos);
/*  66 */     if (!((Boolean)state.get((Property)LIT)).booleanValue()) {
/*  67 */       world.setBlockState(pos, (BlockState)state.with((Property)LIT, Boolean.valueOf(true)), 3);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasRandomTicks(BlockState state) {
/*  73 */     return ((Boolean)state.get((Property)LIT)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  78 */     if (((Boolean)state.get((Property)LIT)).booleanValue()) {
/*  79 */       world.setBlockState(pos, (BlockState)state.with((Property)LIT, Boolean.valueOf(false)), 3);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStacksDropped(BlockState state, ServerWorld world, BlockPos pos, ItemStack tool, boolean dropExperience) {
/*  85 */     super.onStacksDropped(state, world, pos, tool, dropExperience);
/*  86 */     if (dropExperience) {
/*  87 */       dropExperienceWhenMined(world, pos, tool, (IntProvider)UniformIntProvider.create(1, 5));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/*  93 */     if (((Boolean)state.get((Property)LIT)).booleanValue()) {
/*  94 */       spawnParticles(world, pos);
/*     */     }
/*     */   }
/*     */   
/*     */   private static void spawnParticles(World world, BlockPos pos) {
/*  99 */     double d = 0.5625D;
/* 100 */     Random random = world.random;
/*     */     
/* 102 */     for (Direction direction : Direction.values()) {
/* 103 */       BlockPos blockPos = pos.offset(direction);
/* 104 */       if (!world.getBlockState(blockPos).isOpaqueFullCube()) {
/* 105 */         Direction.Axis axis = direction.getAxis();
/* 106 */         double e = (axis == Direction.Axis.X) ? (0.5D + 0.5625D * direction.getOffsetX()) : random.nextFloat();
/* 107 */         double f = (axis == Direction.Axis.Y) ? (0.5D + 0.5625D * direction.getOffsetY()) : random.nextFloat();
/* 108 */         double g = (axis == Direction.Axis.Z) ? (0.5D + 0.5625D * direction.getOffsetZ()) : random.nextFloat();
/* 109 */         world.addParticleClient((ParticleEffect)DustParticleEffect.DEFAULT, pos.getX() + e, pos.getY() + f, pos.getZ() + g, 0.0D, 0.0D, 0.0D);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 116 */     builder.add(new Property[] { (Property)LIT });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\RedstoneOreBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */