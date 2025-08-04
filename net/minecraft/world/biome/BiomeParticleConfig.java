/*    */ package net.minecraft.world.biome;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class BiomeParticleConfig {
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)ParticleTypes.TYPE_CODEC.fieldOf("options").forGetter(()), (App)Codec.FLOAT.fieldOf("probability").forGetter(())).apply((Applicative)instance, BiomeParticleConfig::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<BiomeParticleConfig> CODEC;
/*    */   
/*    */   private final ParticleEffect particle;
/*    */   private final float probability;
/*    */   
/*    */   public BiomeParticleConfig(ParticleEffect particle, float probability) {
/* 21 */     this.particle = particle;
/* 22 */     this.probability = probability;
/*    */   }
/*    */   
/*    */   public ParticleEffect getParticle() {
/* 26 */     return this.particle;
/*    */   }
/*    */   
/*    */   public boolean shouldAddParticle(Random random) {
/* 30 */     return (random.nextFloat() <= this.probability);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\BiomeParticleConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */