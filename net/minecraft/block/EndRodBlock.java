/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class EndRodBlock extends RodBlock {
/*    */   public MapCodec<EndRodBlock> getCodec() {
/* 17 */     return CODEC;
/*    */   }
/*    */   public static final MapCodec<EndRodBlock> CODEC = createCodec(EndRodBlock::new);
/*    */   public EndRodBlock(AbstractBlock.Settings settings) {
/* 21 */     super(settings);
/* 22 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.UP));
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 27 */     Direction direction = ctx.getSide();
/* 28 */     BlockState blockState = ctx.getWorld().getBlockState(ctx.getBlockPos().offset(direction.getOpposite()));
/* 29 */     if (blockState.isOf(this) && blockState.get((Property)FACING) == direction)
/* 30 */       return (BlockState)getDefaultState().with((Property)FACING, (Comparable)direction.getOpposite()); 
/* 31 */     return (BlockState)getDefaultState().with((Property)FACING, (Comparable)direction);
/*    */   }
/*    */ 
/*    */   
/*    */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 36 */     Direction direction = (Direction)state.get((Property)FACING);
/* 37 */     double d = pos.getX() + 0.55D - (random.nextFloat() * 0.1F);
/* 38 */     double e = pos.getY() + 0.55D - (random.nextFloat() * 0.1F);
/* 39 */     double f = pos.getZ() + 0.55D - (random.nextFloat() * 0.1F);
/* 40 */     double g = (0.4F - (random.nextFloat() + random.nextFloat()) * 0.4F);
/* 41 */     if (random.nextInt(5) == 0) {
/* 42 */       world.addParticleClient((ParticleEffect)ParticleTypes.END_ROD, d + direction.getOffsetX() * g, e + direction.getOffsetY() * g, f + direction.getOffsetZ() * g, random.nextGaussian() * 0.005D, random.nextGaussian() * 0.005D, random.nextGaussian() * 0.005D);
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
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 56 */     builder.add(new Property[] { (Property)FACING });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\EndRodBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */