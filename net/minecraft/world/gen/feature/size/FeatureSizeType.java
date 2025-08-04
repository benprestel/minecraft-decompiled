/*    */ package net.minecraft.world.gen.feature.size;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public class FeatureSizeType<P extends FeatureSize> {
/*    */   public static final FeatureSizeType<TwoLayersFeatureSize> TWO_LAYERS_FEATURE_SIZE = register("two_layers_feature_size", TwoLayersFeatureSize.CODEC);
/*    */   public static final FeatureSizeType<ThreeLayersFeatureSize> THREE_LAYERS_FEATURE_SIZE = register("three_layers_feature_size", ThreeLayersFeatureSize.CODEC);
/*    */   private final MapCodec<P> codec;
/*    */   
/*    */   private static <P extends FeatureSize> FeatureSizeType<P> register(String id, MapCodec<P> mapCodec) {
/* 13 */     return (FeatureSizeType<P>)Registry.register(Registries.FEATURE_SIZE_TYPE, id, new FeatureSizeType<>(mapCodec));
/*    */   }
/*    */   
/*    */   private FeatureSizeType(MapCodec<P> mapCodec) {
/* 17 */     this.codec = mapCodec;
/*    */   }
/*    */   
/*    */   public MapCodec<P> getCodec() {
/* 21 */     return this.codec;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\size\FeatureSizeType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */