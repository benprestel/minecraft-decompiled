/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class CoralBlockBlock extends Block {
/* 21 */   public static final MapCodec<Block> DEAD_FIELD = Registries.BLOCK.getCodec().fieldOf("dead"); public static final MapCodec<CoralBlockBlock> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DEAD_FIELD.forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, CoralBlockBlock::new)); }
/*    */   
/*    */   private final Block deadCoralBlock;
/*    */   
/*    */   public CoralBlockBlock(Block deadCoralBlock, AbstractBlock.Settings settings) {
/* 26 */     super(settings);
/* 27 */     this.deadCoralBlock = deadCoralBlock;
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<CoralBlockBlock> getCodec() {
/* 32 */     return CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 37 */     if (!isInWater((BlockView)world, pos)) {
/* 38 */       world.setBlockState(pos, this.deadCoralBlock.getDefaultState(), 2);
/*    */     }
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
/* 53 */     if (!isInWater((BlockView)world, pos)) {
/* 54 */       tickView.scheduleBlockTick(pos, this, 60 + random.nextInt(40));
/*    */     }
/*    */     
/* 57 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */   
/*    */   protected boolean isInWater(BlockView world, BlockPos pos) {
/* 61 */     for (Direction direction : Direction.values()) {
/* 62 */       FluidState fluidState = world.getFluidState(pos.offset(direction));
/* 63 */       if (fluidState.isIn(FluidTags.WATER)) {
/* 64 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 68 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 74 */     if (!isInWater((BlockView)ctx.getWorld(), ctx.getBlockPos())) {
/* 75 */       ctx.getWorld().scheduleBlockTick(ctx.getBlockPos(), this, 60 + ctx.getWorld().getRandom().nextInt(40));
/*    */     }
/*    */     
/* 78 */     return getDefaultState();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CoralBlockBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */