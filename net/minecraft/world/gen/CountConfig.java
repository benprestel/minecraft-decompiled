/*    */ package net.minecraft.world.gen;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.intprovider.ConstantIntProvider;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.world.gen.feature.FeatureConfig;
/*    */ 
/*    */ public class CountConfig
/*    */   implements FeatureConfig
/*    */ {
/*    */   public static final Codec<CountConfig> CODEC = IntProvider.createValidatingCodec(0, 256).fieldOf("count").xmap(CountConfig::new, CountConfig::getCount).codec();
/*    */   private final IntProvider count;
/*    */   
/*    */   public CountConfig(int count) {
/* 16 */     this.count = (IntProvider)ConstantIntProvider.create(count);
/*    */   }
/*    */   
/*    */   public CountConfig(IntProvider distribution) {
/* 20 */     this.count = distribution;
/*    */   }
/*    */   
/*    */   public IntProvider getCount() {
/* 24 */     return this.count;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\CountConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */