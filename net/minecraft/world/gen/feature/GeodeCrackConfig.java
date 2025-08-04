/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ 
/*    */ public class GeodeCrackConfig {
/*    */   static {
/*  8 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)GeodeFeatureConfig.RANGE.fieldOf("generate_crack_chance").orElse(Double.valueOf(1.0D)).forGetter(()), (App)Codec.doubleRange(0.0D, 5.0D).fieldOf("base_crack_size").orElse(Double.valueOf(2.0D)).forGetter(()), (App)Codec.intRange(0, 10).fieldOf("crack_point_offset").orElse(Integer.valueOf(2)).forGetter(())).apply((Applicative)instance, GeodeCrackConfig::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<GeodeCrackConfig> CODEC;
/*    */   
/*    */   public final double generateCrackChance;
/*    */   
/*    */   public final double baseCrackSize;
/*    */   public final int crackPointOffset;
/*    */   
/*    */   public GeodeCrackConfig(double generateCrackChance, double baseCrackSize, int crackPointOffset) {
/* 20 */     this.generateCrackChance = generateCrackChance;
/* 21 */     this.baseCrackSize = baseCrackSize;
/* 22 */     this.crackPointOffset = crackPointOffset;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\GeodeCrackConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */