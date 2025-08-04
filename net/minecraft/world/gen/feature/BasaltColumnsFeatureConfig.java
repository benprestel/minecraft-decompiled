/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ 
/*    */ public class BasaltColumnsFeatureConfig implements FeatureConfig {
/*    */   static {
/*  9 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)IntProvider.createValidatingCodec(0, 3).fieldOf("reach").forGetter(()), (App)IntProvider.createValidatingCodec(1, 10).fieldOf("height").forGetter(())).apply((Applicative)instance, BasaltColumnsFeatureConfig::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<BasaltColumnsFeatureConfig> CODEC;
/*    */   
/*    */   private final IntProvider reach;
/*    */   private final IntProvider height;
/*    */   
/*    */   public BasaltColumnsFeatureConfig(IntProvider reach, IntProvider height) {
/* 19 */     this.reach = reach;
/* 20 */     this.height = height;
/*    */   }
/*    */   
/*    */   public IntProvider getReach() {
/* 24 */     return this.reach;
/*    */   }
/*    */   
/*    */   public IntProvider getHeight() {
/* 28 */     return this.height;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\BasaltColumnsFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */