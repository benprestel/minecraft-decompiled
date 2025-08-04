/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class MangroveLeavesBlock extends TintedParticleLeavesBlock implements Fertilizable {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codecs.rangedInclusiveFloat(0.0F, 1.0F).fieldOf("leaf_particle_chance").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, MangroveLeavesBlock::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<MangroveLeavesBlock> CODEC;
/*    */ 
/*    */   
/*    */   public MapCodec<MangroveLeavesBlock> getCodec() {
/* 22 */     return CODEC;
/*    */   }
/*    */   
/*    */   public MangroveLeavesBlock(float f, AbstractBlock.Settings settings) {
/* 26 */     super(f, settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 31 */     return world.getBlockState(pos.down()).isAir();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 36 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 41 */     world.setBlockState(pos.down(), PropaguleBlock.getDefaultHangingState(), 2);
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockPos getFertilizeParticlePos(BlockPos pos) {
/* 46 */     return pos.down();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\MangroveLeavesBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */