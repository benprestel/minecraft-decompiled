/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.entity.FallingBlockEntity;
/*    */ import net.minecraft.particle.BlockStateParticleEffect;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.particle.ParticleUtil;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public abstract class FallingBlock extends Block implements Falling {
/*    */   public FallingBlock(AbstractBlock.Settings settings) {
/* 20 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected abstract MapCodec<? extends FallingBlock> getCodec();
/*    */ 
/*    */   
/*    */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 28 */     world.scheduleBlockTick(pos, this, getFallDelay());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 42 */     tickView.scheduleBlockTick(pos, this, getFallDelay());
/* 43 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 48 */     if (!canFallThrough(world.getBlockState(pos.down())) || pos.getY() < world.getBottomY())
/* 49 */       return;  FallingBlockEntity fallingBlockEntity = FallingBlockEntity.spawnFromBlock((World)world, pos, state);
/* 50 */     configureFallingBlockEntity(fallingBlockEntity);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected void configureFallingBlockEntity(FallingBlockEntity entity) {}
/*    */ 
/*    */ 
/*    */   
/*    */   protected int getFallDelay() {
/* 61 */     return 2;
/*    */   }
/*    */   
/*    */   public static boolean canFallThrough(BlockState state) {
/* 65 */     return (state.isAir() || state.isIn(BlockTags.FIRE) || state.isLiquid() || state.isReplaceable());
/*    */   }
/*    */ 
/*    */   
/*    */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 70 */     if (random.nextInt(16) == 0) {
/* 71 */       BlockPos blockPos = pos.down();
/* 72 */       if (canFallThrough(world.getBlockState(blockPos)))
/* 73 */         ParticleUtil.spawnParticle(world, pos, random, (ParticleEffect)new BlockStateParticleEffect(ParticleTypes.FALLING_DUST, state)); 
/*    */     } 
/*    */   }
/*    */   
/*    */   public abstract int getColor(BlockState paramBlockState, BlockView paramBlockView, BlockPos paramBlockPos);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\FallingBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */