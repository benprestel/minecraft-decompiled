/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BrushableBlockEntity;
/*     */ import net.minecraft.entity.FallingBlockEntity;
/*     */ import net.minecraft.particle.BlockStateParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class BrushableBlock extends BlockWithEntity implements Falling {
/*  29 */   private static final IntProperty DUSTED = Properties.DUSTED; public static final MapCodec<BrushableBlock> CODEC; public static final int field_42773 = 2; private final Block baseBlock; private final SoundEvent brushingSound; private final SoundEvent brushingCompleteSound; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Registries.BLOCK.getCodec().fieldOf("turns_into").forGetter(BrushableBlock::getBaseBlock), (App)Registries.SOUND_EVENT.getCodec().fieldOf("brush_sound").forGetter(BrushableBlock::getBrushingSound), (App)Registries.SOUND_EVENT.getCodec().fieldOf("brush_completed_sound").forGetter(BrushableBlock::getBrushingCompleteSound), (App)createSettingsCodec()).apply((Applicative)instance, BrushableBlock::new)); }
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
/*     */   public MapCodec<BrushableBlock> getCodec() {
/*  45 */     return CODEC;
/*     */   }
/*     */   
/*     */   public BrushableBlock(Block baseBlock, SoundEvent brushingSound, SoundEvent brushingCompleteSound, AbstractBlock.Settings settings) {
/*  49 */     super(settings);
/*  50 */     this.baseBlock = baseBlock;
/*  51 */     this.brushingSound = brushingSound;
/*  52 */     this.brushingCompleteSound = brushingCompleteSound;
/*  53 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)DUSTED, Integer.valueOf(0)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  58 */     builder.add(new Property[] { (Property)DUSTED });
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/*  63 */     world.scheduleBlockTick(pos, this, 2);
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
/*     */   public BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/*  77 */     tickView.scheduleBlockTick(pos, this, 2);
/*  78 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  83 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof BrushableBlockEntity) { BrushableBlockEntity brushableBlockEntity = (BrushableBlockEntity)blockEntity;
/*  84 */       brushableBlockEntity.scheduledTick(world); }
/*     */ 
/*     */     
/*  87 */     if (!FallingBlock.canFallThrough(world.getBlockState(pos.down())) || pos.getY() < world.getBottomY())
/*  88 */       return;  FallingBlockEntity fallingBlockEntity = FallingBlockEntity.spawnFromBlock((World)world, pos, state);
/*  89 */     fallingBlockEntity.setDestroyedOnLanding();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onDestroyedOnLanding(World world, BlockPos pos, FallingBlockEntity fallingBlockEntity) {
/*  95 */     Vec3d vec3d = fallingBlockEntity.getBoundingBox().getCenter();
/*  96 */     world.syncWorldEvent(2001, BlockPos.ofFloored((Position)vec3d), Block.getRawIdFromState(fallingBlockEntity.getBlockState()));
/*  97 */     world.emitGameEvent((Entity)fallingBlockEntity, (RegistryEntry)GameEvent.BLOCK_DESTROY, vec3d);
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 102 */     if (random.nextInt(16) == 0) {
/* 103 */       BlockPos blockPos = pos.down();
/* 104 */       if (FallingBlock.canFallThrough(world.getBlockState(blockPos))) {
/* 105 */         double d = pos.getX() + random.nextDouble();
/* 106 */         double e = pos.getY() - 0.05D;
/* 107 */         double f = pos.getZ() + random.nextDouble();
/* 108 */         world.addParticleClient((ParticleEffect)new BlockStateParticleEffect(ParticleTypes.FALLING_DUST, state), d, e, f, 0.0D, 0.0D, 0.0D);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 116 */     return (BlockEntity)new BrushableBlockEntity(pos, state);
/*     */   }
/*     */   
/*     */   public Block getBaseBlock() {
/* 120 */     return this.baseBlock;
/*     */   }
/*     */   
/*     */   public SoundEvent getBrushingSound() {
/* 124 */     return this.brushingSound;
/*     */   }
/*     */   
/*     */   public SoundEvent getBrushingCompleteSound() {
/* 128 */     return this.brushingCompleteSound;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BrushableBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */