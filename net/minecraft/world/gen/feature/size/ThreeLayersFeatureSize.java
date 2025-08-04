/*    */ package net.minecraft.world.gen.feature.size;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function6;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.OptionalInt;
/*    */ 
/*    */ public class ThreeLayersFeatureSize extends FeatureSize {
/*    */   static {
/* 10 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.intRange(0, 80).fieldOf("limit").orElse(Integer.valueOf(1)).forGetter(()), (App)Codec.intRange(0, 80).fieldOf("upper_limit").orElse(Integer.valueOf(1)).forGetter(()), (App)Codec.intRange(0, 16).fieldOf("lower_size").orElse(Integer.valueOf(0)).forGetter(()), (App)Codec.intRange(0, 16).fieldOf("middle_size").orElse(Integer.valueOf(1)).forGetter(()), (App)Codec.intRange(0, 16).fieldOf("upper_size").orElse(Integer.valueOf(1)).forGetter(()), (App)createCodec()).apply((Applicative)instance, ThreeLayersFeatureSize::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<ThreeLayersFeatureSize> CODEC;
/*    */   
/*    */   private final int limit;
/*    */   
/*    */   private final int upperLimit;
/*    */   
/*    */   private final int lowerSize;
/*    */   
/*    */   private final int middleSize;
/*    */   
/*    */   private final int upperSize;
/*    */   
/*    */   public ThreeLayersFeatureSize(int limit, int upperLimit, int lowerSize, int middleSize, int upperSize, OptionalInt minClippedHeight) {
/* 27 */     super(minClippedHeight);
/* 28 */     this.limit = limit;
/* 29 */     this.upperLimit = upperLimit;
/* 30 */     this.lowerSize = lowerSize;
/* 31 */     this.middleSize = middleSize;
/* 32 */     this.upperSize = upperSize;
/*    */   }
/*    */ 
/*    */   
/*    */   protected FeatureSizeType<?> getType() {
/* 37 */     return FeatureSizeType.THREE_LAYERS_FEATURE_SIZE;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getRadius(int height, int y) {
/* 42 */     if (y < this.limit) {
/* 43 */       return this.lowerSize;
/*    */     }
/* 45 */     return (y >= height - this.upperLimit) ? this.upperSize : this.middleSize;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\size\ThreeLayersFeatureSize.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */