/*    */ package net.minecraft.world.gen.feature.size;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.OptionalInt;
/*    */ import net.minecraft.registry.Registries;
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class FeatureSize
/*    */ {
/*    */   public static final Codec<FeatureSize> TYPE_CODEC = Registries.FEATURE_SIZE_TYPE.getCodec().dispatch(FeatureSize::getType, FeatureSizeType::getCodec);
/*    */   protected static final int field_31522 = 16;
/*    */   protected final OptionalInt minClippedHeight;
/*    */   
/*    */   protected static <S extends FeatureSize> RecordCodecBuilder<S, OptionalInt> createCodec() {
/* 18 */     return Codec.intRange(0, 80).optionalFieldOf("min_clipped_height")
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 24 */       .xmap(minClippedHeight -> (OptionalInt)minClippedHeight.map(OptionalInt::of).orElse(OptionalInt.empty()), minClippedHeight -> minClippedHeight.isPresent() ? Optional.<Integer>of(Integer.valueOf(minClippedHeight.getAsInt())) : Optional.empty()).forGetter(featureSize -> featureSize.minClippedHeight);
/*    */   }
/*    */   
/*    */   public FeatureSize(OptionalInt minClippedHeight) {
/* 28 */     this.minClippedHeight = minClippedHeight;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public OptionalInt getMinClippedHeight() {
/* 39 */     return this.minClippedHeight;
/*    */   }
/*    */   
/*    */   protected abstract FeatureSizeType<?> getType();
/*    */   
/*    */   public abstract int getRadius(int paramInt1, int paramInt2);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\size\FeatureSize.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */