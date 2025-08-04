/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class CryingObsidianBlock extends Block {
/*    */   public MapCodec<CryingObsidianBlock> getCodec() {
/* 15 */     return CODEC;
/*    */   }
/*    */   public static final MapCodec<CryingObsidianBlock> CODEC = createCodec(CryingObsidianBlock::new);
/*    */   public CryingObsidianBlock(AbstractBlock.Settings settings) {
/* 19 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 24 */     if (random.nextInt(5) != 0)
/* 25 */       return;  Direction direction = Direction.random(random);
/* 26 */     if (direction == Direction.UP)
/* 27 */       return;  BlockPos blockPos = pos.offset(direction);
/* 28 */     BlockState blockState = world.getBlockState(blockPos);
/* 29 */     if (state.isOpaque() && blockState.isSideSolidFullSquare((BlockView)world, blockPos, direction.getOpposite()))
/* 30 */       return;  double d = (direction.getOffsetX() == 0) ? random.nextDouble() : (0.5D + direction.getOffsetX() * 0.6D);
/* 31 */     double e = (direction.getOffsetY() == 0) ? random.nextDouble() : (0.5D + direction.getOffsetY() * 0.6D);
/* 32 */     double f = (direction.getOffsetZ() == 0) ? random.nextDouble() : (0.5D + direction.getOffsetZ() * 0.6D);
/* 33 */     world.addParticleClient((ParticleEffect)ParticleTypes.DRIPPING_OBSIDIAN_TEAR, pos.getX() + d, pos.getY() + e, pos.getZ() + f, 0.0D, 0.0D, 0.0D);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CryingObsidianBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */