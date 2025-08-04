/*    */ package net.minecraft.world.gen.heightprovider;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.gen.HeightContext;
/*    */ import net.minecraft.world.gen.YOffset;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class BiasedToBottomHeightProvider extends HeightProvider {
/* 14 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final MapCodec<BiasedToBottomHeightProvider> BIASED_TO_BOTTOM_CODEC; static { BIASED_TO_BOTTOM_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)YOffset.OFFSET_CODEC.fieldOf("min_inclusive").forGetter(()), (App)YOffset.OFFSET_CODEC.fieldOf("max_inclusive").forGetter(()), (App)Codec.intRange(1, 2147483647).optionalFieldOf("inner", Integer.valueOf(1)).forGetter(())).apply((Applicative)instance, BiasedToBottomHeightProvider::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private final YOffset minOffset;
/*    */   
/*    */   private final YOffset maxOffset;
/*    */   
/*    */   private final int inner;
/*    */ 
/*    */   
/*    */   private BiasedToBottomHeightProvider(YOffset minOffset, YOffset maxOffset, int inner) {
/* 27 */     this.minOffset = minOffset;
/* 28 */     this.maxOffset = maxOffset;
/* 29 */     this.inner = inner;
/*    */   }
/*    */   
/*    */   public static BiasedToBottomHeightProvider create(YOffset minOffset, YOffset maxOffset, int inner) {
/* 33 */     return new BiasedToBottomHeightProvider(minOffset, maxOffset, inner);
/*    */   }
/*    */ 
/*    */   
/*    */   public int get(Random random, HeightContext context) {
/* 38 */     int i = this.minOffset.getY(context);
/* 39 */     int j = this.maxOffset.getY(context);
/* 40 */     if (j - i - this.inner + 1 <= 0) {
/* 41 */       LOGGER.warn("Empty height range: {}", this);
/* 42 */       return i;
/*    */     } 
/* 44 */     int k = random.nextInt(j - i - this.inner + 1);
/* 45 */     return random.nextInt(k + this.inner) + i;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public HeightProviderType<?> getType() {
/* 51 */     return HeightProviderType.BIASED_TO_BOTTOM;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 55 */     return "biased[" + String.valueOf(this.minOffset) + "-" + String.valueOf(this.maxOffset) + " inner: " + this.inner + "]";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\heightprovider\BiasedToBottomHeightProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */