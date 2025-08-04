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
/*    */ public class TrapezoidHeightProvider extends HeightProvider {
/* 15 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final MapCodec<TrapezoidHeightProvider> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)YOffset.OFFSET_CODEC.fieldOf("min_inclusive").forGetter(()), (App)YOffset.OFFSET_CODEC.fieldOf("max_inclusive").forGetter(()), (App)Codec.INT.optionalFieldOf("plateau", Integer.valueOf(0)).forGetter(())).apply((Applicative)instance, TrapezoidHeightProvider::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private final YOffset minOffset;
/*    */   
/*    */   private final YOffset maxOffset;
/*    */   
/*    */   private final int plateau;
/*    */ 
/*    */   
/*    */   private TrapezoidHeightProvider(YOffset minOffset, YOffset maxOffset, int plateau) {
/* 28 */     this.minOffset = minOffset;
/* 29 */     this.maxOffset = maxOffset;
/* 30 */     this.plateau = plateau;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static TrapezoidHeightProvider create(YOffset minOffset, YOffset maxOffset, int plateau) {
/* 38 */     return new TrapezoidHeightProvider(minOffset, maxOffset, plateau);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static TrapezoidHeightProvider create(YOffset minOffset, YOffset maxOffset) {
/* 46 */     return create(minOffset, maxOffset, 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public int get(Random random, HeightContext context) {
/* 51 */     int i = this.minOffset.getY(context);
/* 52 */     int j = this.maxOffset.getY(context);
/* 53 */     if (i > j) {
/* 54 */       LOGGER.warn("Empty height range: {}", this);
/* 55 */       return i;
/*    */     } 
/* 57 */     int k = j - i;
/* 58 */     if (this.plateau >= k) {
/* 59 */       return MathHelper.nextBetween(random, i, j);
/*    */     }
/* 61 */     int l = (k - this.plateau) / 2;
/* 62 */     int m = k - l;
/* 63 */     return i + MathHelper.nextBetween(random, 0, m) + MathHelper.nextBetween(random, 0, l);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public HeightProviderType<?> getType() {
/* 70 */     return HeightProviderType.TRAPEZOID;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 74 */     return (this.plateau == 0) ? ("triangle (" + 
/* 75 */       String.valueOf(this.minOffset) + "-" + String.valueOf(this.maxOffset) + ")") : ("trapezoid(" + 
/* 76 */       this.plateau + ") in [" + String.valueOf(this.minOffset) + "-" + String.valueOf(this.maxOffset) + "]");
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\heightprovider\TrapezoidHeightProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */