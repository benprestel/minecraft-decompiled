/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public class SporeBlossomBlock
/*    */   extends Block
/*    */ {
/*    */   public static final MapCodec<SporeBlossomBlock> CODEC = createCodec(SporeBlossomBlock::new);
/*    */   private static final VoxelShape SHAPE = Block.createColumnShape(12.0D, 13.0D, 16.0D);
/*    */   
/*    */   public MapCodec<SporeBlossomBlock> getCodec() {
/* 24 */     return CODEC;
/*    */   }
/*    */   private static final int field_31252 = 14; private static final int field_31253 = 10; private static final int field_31254 = 10;
/*    */   public SporeBlossomBlock(AbstractBlock.Settings settings) {
/* 28 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 33 */     return (Block.sideCoversSmallSquare(world, pos.up(), Direction.DOWN) && !world.isWater(pos));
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
/* 47 */     if (direction == Direction.UP && !canPlaceAt(state, world, pos))
/* 48 */       return Blocks.AIR.getDefaultState(); 
/* 49 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 54 */     int i = pos.getX();
/* 55 */     int j = pos.getY();
/* 56 */     int k = pos.getZ();
/* 57 */     double d = i + random.nextDouble();
/* 58 */     double e = j + 0.7D;
/* 59 */     double f = k + random.nextDouble();
/* 60 */     world.addParticleClient((ParticleEffect)ParticleTypes.FALLING_SPORE_BLOSSOM, d, e, f, 0.0D, 0.0D, 0.0D);
/* 61 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*    */     
/* 63 */     for (int l = 0; l < 14; l++) {
/* 64 */       mutable.set(i + MathHelper.nextInt(random, -10, 10), j - random.nextInt(10), k + MathHelper.nextInt(random, -10, 10));
/* 65 */       BlockState blockState = world.getBlockState((BlockPos)mutable);
/* 66 */       if (!blockState.isFullCube((BlockView)world, (BlockPos)mutable)) {
/* 67 */         world.addParticleClient((ParticleEffect)ParticleTypes.SPORE_BLOSSOM_AIR, mutable.getX() + random.nextDouble(), mutable.getY() + random.nextDouble(), mutable.getZ() + random.nextDouble(), 0.0D, 0.0D, 0.0D);
/*    */       }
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
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 82 */     return SHAPE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SporeBlossomBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */