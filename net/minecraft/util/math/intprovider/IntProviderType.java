/*    */ package net.minecraft.util.math.intprovider;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public interface IntProviderType<P extends IntProvider> {
/*    */   public static final IntProviderType<ConstantIntProvider> CONSTANT = register("constant", ConstantIntProvider.CODEC);
/*    */   public static final IntProviderType<UniformIntProvider> UNIFORM = register("uniform", UniformIntProvider.CODEC);
/*    */   public static final IntProviderType<BiasedToBottomIntProvider> BIASED_TO_BOTTOM = register("biased_to_bottom", BiasedToBottomIntProvider.CODEC);
/*    */   public static final IntProviderType<ClampedIntProvider> CLAMPED = register("clamped", ClampedIntProvider.CODEC);
/*    */   public static final IntProviderType<WeightedListIntProvider> WEIGHTED_LIST = register("weighted_list", WeightedListIntProvider.CODEC);
/*    */   public static final IntProviderType<ClampedNormalIntProvider> CLAMPED_NORMAL = register("clamped_normal", ClampedNormalIntProvider.CODEC);
/*    */   
/*    */   MapCodec<P> codec();
/*    */   
/*    */   static <P extends IntProvider> IntProviderType<P> register(String id, MapCodec<P> mapCodec) {
/* 18 */     return (IntProviderType<P>)Registry.register(Registries.INT_PROVIDER_TYPE, id, () -> mapCodec);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\intprovider\IntProviderType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */