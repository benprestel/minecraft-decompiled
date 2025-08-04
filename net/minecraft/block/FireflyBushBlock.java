/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class FireflyBushBlock
/*    */   extends PlantBlock implements Fertilizable {
/*    */   private static final double FIREFLY_CHANCE = 0.7D;
/*    */   private static final double FIREFLY_HORIZONTAL_RADIUS = 10.0D;
/*    */   private static final double FIREFLY_VERTICAL_RADIUS = 5.0D;
/*    */   
/*    */   public FireflyBushBlock(AbstractBlock.Settings settings) {
/* 23 */     super(settings);
/*    */   }
/*    */   private static final int LIGHT_LEVEL_THRESHOLD = 13; private static final int IDLE_SOUND_CHANCE = 30; public static final MapCodec<FireflyBushBlock> CODEC = createCodec(FireflyBushBlock::new);
/*    */   
/*    */   protected MapCodec<? extends FireflyBushBlock> getCodec() {
/* 28 */     return CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 33 */     if (random.nextInt(30) == 0 && world.isNightAndNatural() && world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, pos) <= pos.getY()) {
/* 34 */       world.playSoundAtBlockCenterClient(pos, SoundEvents.BLOCK_FIREFLY_BUSH_IDLE, SoundCategory.AMBIENT, 1.0F, 1.0F, false);
/*    */     }
/*    */     
/* 37 */     if (world.getLightLevel(pos) <= 13 && random.nextDouble() <= 0.7D) {
/* 38 */       double d = pos.getX() + random.nextDouble() * 10.0D - 5.0D;
/* 39 */       double e = pos.getY() + random.nextDouble() * 5.0D;
/* 40 */       double f = pos.getZ() + random.nextDouble() * 10.0D - 5.0D;
/* 41 */       world.addParticleClient((ParticleEffect)ParticleTypes.FIREFLY, d, e, f, 0.0D, 0.0D, 0.0D);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 47 */     return Fertilizable.canSpread(world, pos, state);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 52 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 57 */     Fertilizable.findPosToSpreadTo((World)world, pos, state).ifPresent(blockPos -> serverWorld.setBlockState(blockPos, getDefaultState()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\FireflyBushBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */