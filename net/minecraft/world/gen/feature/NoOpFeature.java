/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class NoOpFeature extends Feature<DefaultFeatureConfig> {
/*    */   public NoOpFeature(Codec<DefaultFeatureConfig> codec) {
/*  8 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/* 13 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\NoOpFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */