/*    */ package net.minecraft.util.math.intprovider;
/*    */ 
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class IntProvider
/*    */ {
/*    */   public static Codec<IntProvider> createValidatingCodec(int min, int max) {
/* 21 */     return createValidatingCodec(min, max, VALUE_CODEC);
/*    */   }
/*    */   
/*    */   public static <T extends IntProvider> Codec<T> createValidatingCodec(int min, int max, Codec<T> providerCodec) {
/* 25 */     return providerCodec.validate(provider -> validateProvider(i, j, provider));
/*    */   }
/*    */   
/*    */   private static <T extends IntProvider> DataResult<T> validateProvider(int min, int max, T provider) {
/* 29 */     if (provider.getMin() < min) {
/* 30 */       return DataResult.error(() -> "Value provider too low: " + i + " [" + intProvider.getMin() + "-" + intProvider.getMax() + "]");
/*    */     }
/* 32 */     if (provider.getMax() > max)
/* 33 */       return DataResult.error(() -> "Value provider too high: " + i + " [" + intProvider.getMin() + "-" + intProvider.getMax() + "]"); 
/* 34 */     return DataResult.success(provider); } private static final Codec<Either<Integer, IntProvider>> INT_CODEC = Codec.either((Codec)Codec.INT, Registries.INT_PROVIDER_TYPE.getCodec().dispatch(IntProvider::getType, IntProviderType::codec)); public static final Codec<IntProvider> VALUE_CODEC; public static final Codec<IntProvider> NON_NEGATIVE_CODEC = createValidatingCodec(0, 2147483647), POSITIVE_CODEC = createValidatingCodec(1, 2147483647); static { VALUE_CODEC = INT_CODEC.xmap(either -> (IntProvider)either.map(ConstantIntProvider::create, ()), provider -> (provider.getType() == IntProviderType.CONSTANT) ? Either.left(Integer.valueOf(((ConstantIntProvider)provider).getValue())) : Either.right(provider)); }
/*    */ 
/*    */   
/*    */   public abstract int get(Random paramRandom);
/*    */   
/*    */   public abstract int getMin();
/*    */   
/*    */   public abstract int getMax();
/*    */   
/*    */   public abstract IntProviderType<?> getType();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\intprovider\IntProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */