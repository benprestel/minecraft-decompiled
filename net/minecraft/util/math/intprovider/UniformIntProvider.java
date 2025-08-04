/*    */ package net.minecraft.util.math.intprovider;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class UniformIntProvider extends IntProvider {
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.INT.fieldOf("min_inclusive").forGetter(()), (App)Codec.INT.fieldOf("max_inclusive").forGetter(())).apply((Applicative)instance, UniformIntProvider::new)).validate(provider -> (provider.max < provider.min) ? DataResult.error(()) : DataResult.success(provider));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<UniformIntProvider> CODEC;
/*    */   
/*    */   private final int min;
/*    */   
/*    */   private final int max;
/*    */   
/*    */   private UniformIntProvider(int min, int max) {
/* 26 */     this.min = min;
/* 27 */     this.max = max;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static UniformIntProvider create(int min, int max) {
/* 35 */     return new UniformIntProvider(min, max);
/*    */   }
/*    */ 
/*    */   
/*    */   public int get(Random random) {
/* 40 */     return MathHelper.nextBetween(random, this.min, this.max);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMin() {
/* 45 */     return this.min;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMax() {
/* 50 */     return this.max;
/*    */   }
/*    */ 
/*    */   
/*    */   public IntProviderType<?> getType() {
/* 55 */     return IntProviderType.UNIFORM;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 59 */     return "[" + this.min + "-" + this.max + "]";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\intprovider\UniformIntProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */