/*    */ package net.minecraft.world.gen;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ 
/*    */ public class ProbabilityConfig implements FeatureConfig {
/*    */   static {
/*  9 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.floatRange(0.0F, 1.0F).fieldOf("probability").forGetter(())).apply((Applicative)instance, ProbabilityConfig::new));
/*    */   }
/*    */   public static final Codec<ProbabilityConfig> CODEC;
/*    */   public final float probability;
/*    */   
/*    */   public ProbabilityConfig(float probability) {
/* 15 */     this.probability = probability;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\ProbabilityConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */