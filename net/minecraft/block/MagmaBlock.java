/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public class MagmaBlock extends Block {
/*    */   public static final MapCodec<MagmaBlock> CODEC = createCodec(MagmaBlock::new);
/*    */   private static final int SCHEDULED_TICK_DELAY = 20;
/*    */   
/*    */   public MapCodec<MagmaBlock> getCodec() {
/* 20 */     return CODEC;
/*    */   }
/*    */   
/*    */   public MagmaBlock(AbstractBlock.Settings settings) {
/* 24 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) {
/* 29 */     if (!entity.bypassesSteppingEffects() && entity instanceof net.minecraft.entity.LivingEntity) {
/* 30 */       entity.serverDamage(world.getDamageSources().hotFloor(), 1.0F);
/*    */     }
/*    */     
/* 33 */     super.onSteppedOn(world, pos, state, entity);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 38 */     BubbleColumnBlock.update((WorldAccess)world, pos.up(), state);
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
/* 52 */     if (direction == Direction.UP && neighborState.isOf(Blocks.WATER)) {
/* 53 */       tickView.scheduleBlockTick(pos, this, 20);
/*    */     }
/*    */     
/* 56 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 61 */     world.scheduleBlockTick(pos, this, 20);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\MagmaBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */