/*    */ package net.minecraft.util.math.intprovider;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class BiasedToBottomIntProvider extends IntProvider {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.INT.fieldOf("min_inclusive").forGetter(()), (App)Codec.INT.fieldOf("max_inclusive").forGetter(())).apply((Applicative)instance, BiasedToBottomIntProvider::new)).validate(provider -> (provider.max < provider.min) ? DataResult.error(()) : DataResult.success(provider));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<BiasedToBottomIntProvider> CODEC;
/*    */   
/*    */   private final int min;
/*    */   
/*    */   private final int max;
/*    */   
/*    */   private BiasedToBottomIntProvider(int min, int max) {
/* 25 */     this.min = min;
/* 26 */     this.max = max;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static BiasedToBottomIntProvider create(int min, int max) {
/* 34 */     return new BiasedToBottomIntProvider(min, max);
/*    */   }
/*    */ 
/*    */   
/*    */   public int get(Random random) {
/* 39 */     return this.min + random.nextInt(random.nextInt(this.max - this.min + 1) + 1);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMin() {
/* 44 */     return this.min;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMax() {
/* 49 */     return this.max;
/*    */   }
/*    */ 
/*    */   
/*    */   public IntProviderType<?> getType() {
/* 54 */     return IntProviderType.BIASED_TO_BOTTOM;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 58 */     return "[" + this.min + "-" + this.max + "]";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\intprovider\BiasedToBottomIntProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */