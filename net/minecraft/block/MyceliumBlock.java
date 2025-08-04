/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class MyceliumBlock
/*    */   extends SpreadableBlock {
/*    */   public MapCodec<MyceliumBlock> getCodec() {
/* 14 */     return CODEC;
/*    */   }
/*    */   public static final MapCodec<MyceliumBlock> CODEC = createCodec(MyceliumBlock::new);
/*    */   public MyceliumBlock(AbstractBlock.Settings settings) {
/* 18 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 23 */     super.randomDisplayTick(state, world, pos, random);
/* 24 */     if (random.nextInt(10) == 0)
/* 25 */       world.addParticleClient((ParticleEffect)ParticleTypes.MYCELIUM, pos.getX() + random.nextDouble(), pos.getY() + 1.1D, pos.getZ() + random.nextDouble(), 0.0D, 0.0D, 0.0D); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\MyceliumBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */