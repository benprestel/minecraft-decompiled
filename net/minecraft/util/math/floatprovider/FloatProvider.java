/*    */ package net.minecraft.util.math.floatprovider;
/*    */ 
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import net.minecraft.registry.Registries;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class FloatProvider
/*    */   implements FloatSupplier
/*    */ {
/*    */   private static final Codec<Either<Float, FloatProvider>> FLOAT_CODEC = Codec.either((Codec)Codec.FLOAT, Registries.FLOAT_PROVIDER_TYPE.getCodec().dispatch(FloatProvider::getType, FloatProviderType::codec));
/*    */   public static final Codec<FloatProvider> VALUE_CODEC;
/*    */   
/*    */   public static Codec<FloatProvider> createValidatedCodec(float min, float max) {
/* 18 */     return VALUE_CODEC.validate(provider -> (provider.getMin() < f) ? DataResult.error(()) : ((provider.getMax() > g) ? DataResult.error(()) : DataResult.success(provider)));
/*    */   }
/*    */   
/*    */   public abstract float getMin();
/*    */   
/*    */   public abstract float getMax();
/*    */   
/*    */   public abstract FloatProviderType<?> getType();
/*    */   
/*    */   static {
/*    */     VALUE_CODEC = FLOAT_CODEC.xmap(either -> (FloatProvider)either.map(ConstantFloatProvider::create, ()), provider -> (provider.getType() == FloatProviderType.CONSTANT) ? Either.left(Float.valueOf(((ConstantFloatProvider)provider).getValue())) : Either.right(provider));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\floatprovider\FloatProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */