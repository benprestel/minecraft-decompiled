/*    */ package net.minecraft.block;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class UntintedParticleLeavesBlock extends LeavesBlock {
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codecs.rangedInclusiveFloat(0.0F, 1.0F).fieldOf("leaf_particle_chance").forGetter(()), (App)ParticleTypes.TYPE_CODEC.fieldOf("leaf_particle").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, UntintedParticleLeavesBlock::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<UntintedParticleLeavesBlock> CODEC;
/*    */ 
/*    */   
/*    */   protected final ParticleEffect leafParticleEffect;
/*    */ 
/*    */   
/*    */   public UntintedParticleLeavesBlock(float leafParticleChance, ParticleEffect leafParticleEffect, AbstractBlock.Settings settings) {
/* 27 */     super(leafParticleChance, settings);
/* 28 */     this.leafParticleEffect = leafParticleEffect;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void spawnLeafParticle(World world, BlockPos pos, Random random) {
/* 33 */     ParticleUtil.spawnParticle(world, pos, random, this.leafParticleEffect);
/*    */   }
/*    */ 
/*    */   
/*    */   public MapCodec<UntintedParticleLeavesBlock> getCodec() {
/* 38 */     return CODEC;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\UntintedParticleLeavesBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */