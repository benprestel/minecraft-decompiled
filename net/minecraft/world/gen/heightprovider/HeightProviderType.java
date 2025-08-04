/*    */ package net.minecraft.world.gen.heightprovider;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public interface HeightProviderType<P extends HeightProvider> {
/*    */   public static final HeightProviderType<ConstantHeightProvider> CONSTANT = register("constant", ConstantHeightProvider.CONSTANT_CODEC);
/*    */   public static final HeightProviderType<UniformHeightProvider> UNIFORM = register("uniform", UniformHeightProvider.UNIFORM_CODEC);
/*    */   public static final HeightProviderType<BiasedToBottomHeightProvider> BIASED_TO_BOTTOM = register("biased_to_bottom", BiasedToBottomHeightProvider.BIASED_TO_BOTTOM_CODEC);
/*    */   public static final HeightProviderType<VeryBiasedToBottomHeightProvider> VERY_BIASED_TO_BOTTOM = register("very_biased_to_bottom", VeryBiasedToBottomHeightProvider.CODEC);
/*    */   public static final HeightProviderType<TrapezoidHeightProvider> TRAPEZOID = register("trapezoid", TrapezoidHeightProvider.CODEC);
/*    */   public static final HeightProviderType<WeightedListHeightProvider> WEIGHTED_LIST = register("weighted_list", WeightedListHeightProvider.WEIGHTED_LIST_CODEC);
/*    */   
/*    */   MapCodec<P> codec();
/*    */   
/*    */   private static <P extends HeightProvider> HeightProviderType<P> register(String id, MapCodec<P> codec) {
/* 18 */     return (HeightProviderType<P>)Registry.register(Registries.HEIGHT_PROVIDER_TYPE, id, () -> mapCodec);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\heightprovider\HeightProviderType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */