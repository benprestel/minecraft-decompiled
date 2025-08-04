/*    */ package net.minecraft.world.gen.heightprovider;
/*    */ 
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.gen.HeightContext;
/*    */ import net.minecraft.world.gen.YOffset;
/*    */ 
/*    */ public abstract class HeightProvider {
/*    */   private static final Codec<Either<YOffset, HeightProvider>> OFFSET_OR_HEIGHT_CODEC = Codec.either(YOffset.OFFSET_CODEC, Registries.HEIGHT_PROVIDER_TYPE.getCodec().dispatch(HeightProvider::getType, HeightProviderType::codec));
/*    */   public static final Codec<HeightProvider> CODEC;
/*    */   
/*    */   static {
/*    */     CODEC = OFFSET_OR_HEIGHT_CODEC.xmap(either -> (HeightProvider)either.map(ConstantHeightProvider::create, ()), provider -> (provider.getType() == HeightProviderType.CONSTANT) ? Either.left(((ConstantHeightProvider)provider).getOffset()) : Either.right(provider));
/*    */   }
/*    */   
/*    */   public abstract HeightProviderType<?> getType();
/*    */   
/*    */   public abstract int get(Random paramRandom, HeightContext paramHeightContext);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\heightprovider\HeightProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */