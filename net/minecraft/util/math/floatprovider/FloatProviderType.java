/*    */ package net.minecraft.util.math.floatprovider;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public interface FloatProviderType<P extends FloatProvider> {
/*    */   public static final FloatProviderType<ConstantFloatProvider> CONSTANT = register("constant", ConstantFloatProvider.CODEC);
/*    */   public static final FloatProviderType<UniformFloatProvider> UNIFORM = register("uniform", UniformFloatProvider.CODEC);
/*    */   public static final FloatProviderType<ClampedNormalFloatProvider> CLAMPED_NORMAL = register("clamped_normal", ClampedNormalFloatProvider.CODEC);
/*    */   public static final FloatProviderType<TrapezoidFloatProvider> TRAPEZOID = register("trapezoid", TrapezoidFloatProvider.CODEC);
/*    */   
/*    */   MapCodec<P> codec();
/*    */   
/*    */   static <P extends FloatProvider> FloatProviderType<P> register(String id, MapCodec<P> codec) {
/* 16 */     return (FloatProviderType<P>)Registry.register(Registries.FLOAT_PROVIDER_TYPE, id, () -> mapCodec);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\floatprovider\FloatProviderType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */