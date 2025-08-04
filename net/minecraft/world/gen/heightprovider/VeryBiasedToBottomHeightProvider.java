/*    */ package net.minecraft.world.gen.heightprovider;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.gen.HeightContext;
/*    */ import net.minecraft.world.gen.YOffset;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class VeryBiasedToBottomHeightProvider extends HeightProvider {
/* 15 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final MapCodec<VeryBiasedToBottomHeightProvider> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)YOffset.OFFSET_CODEC.fieldOf("min_inclusive").forGetter(()), (App)YOffset.OFFSET_CODEC.fieldOf("max_inclusive").forGetter(()), (App)Codec.intRange(1, 2147483647).optionalFieldOf("inner", Integer.valueOf(1)).forGetter(())).apply((Applicative)instance, VeryBiasedToBottomHeightProvider::new)); }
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
/*    */   private VeryBiasedToBottomHeightProvider(YOffset minOffset, YOffset maxOffset, int inner) {
/* 28 */     this.minOffset = minOffset;
/* 29 */     this.maxOffset = maxOffset;
/* 30 */     this.inner = inner;
/*    */   }
/*    */   
/*    */   public static VeryBiasedToBottomHeightProvider create(YOffset minOffset, YOffset maxOffset, int inner) {
/* 34 */     return new VeryBiasedToBottomHeightProvider(minOffset, maxOffset, inner);
/*    */   }
/*    */ 
/*    */   
/*    */   public int get(Random random, HeightContext context) {
/* 39 */     int i = this.minOffset.getY(context);
/* 40 */     int j = this.maxOffset.getY(context);
/* 41 */     if (j - i - this.inner + 1 <= 0) {
/* 42 */       LOGGER.warn("Empty height range: {}", this);
/* 43 */       return i;
/*    */     } 
/* 45 */     int k = MathHelper.nextInt(random, i + this.inner, j);
/* 46 */     int l = MathHelper.nextInt(random, i, k - 1);
/* 47 */     return MathHelper.nextInt(random, i, l - 1 + this.inner);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public HeightProviderType<?> getType() {
/* 53 */     return HeightProviderType.VERY_BIASED_TO_BOTTOM;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 57 */     return "biased[" + String.valueOf(this.minOffset) + "-" + String.valueOf(this.maxOffset) + " inner: " + this.inner + "]";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\heightprovider\VeryBiasedToBottomHeightProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */