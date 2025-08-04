/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class WetSpongeBlock
/*    */   extends Block {
/*    */   public MapCodec<WetSpongeBlock> getCodec() {
/* 18 */     return CODEC;
/*    */   }
/*    */   public static final MapCodec<WetSpongeBlock> CODEC = createCodec(WetSpongeBlock::new);
/*    */   public WetSpongeBlock(AbstractBlock.Settings settings) {
/* 22 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 27 */     if (world.getDimension().ultrawarm()) {
/* 28 */       world.setBlockState(pos, Blocks.SPONGE.getDefaultState(), 3);
/* 29 */       world.syncWorldEvent(2009, pos, 0);
/* 30 */       world.playSound(null, pos, SoundEvents.BLOCK_WET_SPONGE_DRIES, SoundCategory.BLOCKS, 1.0F, (1.0F + world.getRandom().nextFloat() * 0.2F) * 0.7F);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 36 */     Direction direction = Direction.random(random);
/* 37 */     if (direction == Direction.UP)
/* 38 */       return;  BlockPos blockPos = pos.offset(direction);
/* 39 */     BlockState blockState = world.getBlockState(blockPos);
/* 40 */     if (state.isOpaque() && blockState.isSideSolidFullSquare((BlockView)world, blockPos, direction.getOpposite()))
/* 41 */       return;  double d = pos.getX();
/* 42 */     double e = pos.getY();
/* 43 */     double f = pos.getZ();
/* 44 */     if (direction == Direction.DOWN) {
/* 45 */       e -= 0.05D;
/* 46 */       d += random.nextDouble();
/* 47 */       f += random.nextDouble();
/*    */     } else {
/* 49 */       e += random.nextDouble() * 0.8D;
/* 50 */       if (direction.getAxis() == Direction.Axis.X) {
/* 51 */         f += random.nextDouble();
/* 52 */         if (direction == Direction.EAST) {
/* 53 */           d += 1.1D;
/*    */         } else {
/* 55 */           d += 0.05D;
/*    */         } 
/*    */       } else {
/* 58 */         d += random.nextDouble();
/* 59 */         if (direction == Direction.SOUTH) {
/* 60 */           f += 1.1D;
/*    */         } else {
/* 62 */           f += 0.05D;
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 67 */     world.addParticleClient((ParticleEffect)ParticleTypes.DRIPPING_WATER, d, e, f, 0.0D, 0.0D, 0.0D);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\WetSpongeBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */