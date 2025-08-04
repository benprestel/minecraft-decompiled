/*    */ package net.minecraft.world.gen.feature.size;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.OptionalInt;
/*    */ 
/*    */ public class TwoLayersFeatureSize extends FeatureSize {
/*    */   static {
/* 10 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.intRange(0, 81).fieldOf("limit").orElse(Integer.valueOf(1)).forGetter(()), (App)Codec.intRange(0, 16).fieldOf("lower_size").orElse(Integer.valueOf(0)).forGetter(()), (App)Codec.intRange(0, 16).fieldOf("upper_size").orElse(Integer.valueOf(1)).forGetter(()), (App)createCodec()).apply((Applicative)instance, TwoLayersFeatureSize::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<TwoLayersFeatureSize> CODEC;
/*    */   
/*    */   private final int limit;
/*    */   
/*    */   private final int lowerSize;
/*    */   
/*    */   private final int upperSize;
/*    */   
/*    */   public TwoLayersFeatureSize(int limit, int lowerSize, int upperSize) {
/* 23 */     this(limit, lowerSize, upperSize, OptionalInt.empty());
/*    */   }
/*    */   
/*    */   public TwoLayersFeatureSize(int limit, int lowerSize, int upperSize, OptionalInt minClippedHeight) {
/* 27 */     super(minClippedHeight);
/* 28 */     this.limit = limit;
/* 29 */     this.lowerSize = lowerSize;
/* 30 */     this.upperSize = upperSize;
/*    */   }
/*    */ 
/*    */   
/*    */   protected FeatureSizeType<?> getType() {
/* 35 */     return FeatureSizeType.TWO_LAYERS_FEATURE_SIZE;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getRadius(int height, int y) {
/* 40 */     return (y < this.limit) ? this.lowerSize : this.upperSize;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\size\TwoLayersFeatureSize.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */