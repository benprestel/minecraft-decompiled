/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.particle.TintedParticleEffect;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class TintedParticleLeavesBlock extends LeavesBlock {
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codecs.rangedInclusiveFloat(0.0F, 1.0F).fieldOf("leaf_particle_chance").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, TintedParticleLeavesBlock::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<TintedParticleLeavesBlock> CODEC;
/*    */ 
/*    */ 
/*    */   
/*    */   public TintedParticleLeavesBlock(float f, AbstractBlock.Settings settings) {
/* 25 */     super(f, settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void spawnLeafParticle(World world, BlockPos pos, Random random) {
/* 30 */     TintedParticleEffect tintedParticleEffect = TintedParticleEffect.create(ParticleTypes.TINTED_LEAVES, world.getBlockColor(pos));
/* 31 */     ParticleUtil.spawnParticle(world, pos, random, (ParticleEffect)tintedParticleEffect);
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<? extends TintedParticleLeavesBlock> getCodec() {
/* 36 */     return CODEC;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TintedParticleLeavesBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */