/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ 
/*    */ public class SmallDripstoneFeatureConfig implements FeatureConfig {
/*    */   static {
/*  8 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.floatRange(0.0F, 1.0F).fieldOf("chance_of_taller_dripstone").orElse(Float.valueOf(0.2F)).forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("chance_of_directional_spread").orElse(Float.valueOf(0.7F)).forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("chance_of_spread_radius2").orElse(Float.valueOf(0.5F)).forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("chance_of_spread_radius3").orElse(Float.valueOf(0.5F)).forGetter(())).apply((Applicative)instance, SmallDripstoneFeatureConfig::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<SmallDripstoneFeatureConfig> CODEC;
/*    */   
/*    */   public final float chanceOfTallerDripstone;
/*    */   
/*    */   public final float chanceOfDirectionalSpread;
/*    */   
/*    */   public final float chanceOfSpreadRadius2;
/*    */   public final float chanceOfSpreadRadius3;
/*    */   
/*    */   public SmallDripstoneFeatureConfig(float chanceOfTallerDripstone, float chanceOfDirectionalSpread, float chanceOfSpreadRadius2, float chanceOfSpreadRadius3) {
/* 22 */     this.chanceOfTallerDripstone = chanceOfTallerDripstone;
/* 23 */     this.chanceOfDirectionalSpread = chanceOfDirectionalSpread;
/* 24 */     this.chanceOfSpreadRadius2 = chanceOfSpreadRadius2;
/* 25 */     this.chanceOfSpreadRadius3 = chanceOfSpreadRadius3;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\SmallDripstoneFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */