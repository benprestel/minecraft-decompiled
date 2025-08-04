/*    */ package net.minecraft.util.math.intprovider;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class ClampedIntProvider extends IntProvider {
/*    */   public static final MapCodec<ClampedIntProvider> CODEC;
/*    */   
/*    */   static {
/* 17 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)IntProvider.VALUE_CODEC.fieldOf("source").forGetter(()), (App)Codec.INT.fieldOf("min_inclusive").forGetter(()), (App)Codec.INT.fieldOf("max_inclusive").forGetter(())).apply((Applicative)instance, ClampedIntProvider::new)).validate(provider -> (provider.max < provider.min) ? DataResult.error(()) : DataResult.success(provider));
/*    */   }
/*    */ 
/*    */   
/*    */   private final IntProvider source;
/*    */   
/*    */   private final int min;
/*    */   
/*    */   private final int max;
/*    */ 
/*    */   
/*    */   public static ClampedIntProvider create(IntProvider source, int min, int max) {
/* 29 */     return new ClampedIntProvider(source, min, max);
/*    */   }
/*    */   
/*    */   public ClampedIntProvider(IntProvider source, int min, int max) {
/* 33 */     this.source = source;
/* 34 */     this.min = min;
/* 35 */     this.max = max;
/*    */   }
/*    */ 
/*    */   
/*    */   public int get(Random random) {
/* 40 */     return MathHelper.clamp(this.source.get(random), this.min, this.max);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMin() {
/* 45 */     return Math.max(this.min, this.source.getMin());
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMax() {
/* 50 */     return Math.min(this.max, this.source.getMax());
/*    */   }
/*    */ 
/*    */   
/*    */   public IntProviderType<?> getType() {
/* 55 */     return IntProviderType.CLAMPED;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\intprovider\ClampedIntProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */