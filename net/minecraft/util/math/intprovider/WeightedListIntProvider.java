/*    */ package net.minecraft.util.math.intprovider;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.collection.Pool;
/*    */ import net.minecraft.util.collection.Weighted;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class WeightedListIntProvider extends IntProvider {
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Pool.createNonEmptyCodec(IntProvider.VALUE_CODEC).fieldOf("distribution").forGetter(())).apply((Applicative)instance, WeightedListIntProvider::new));
/*    */   }
/*    */   public static final MapCodec<WeightedListIntProvider> CODEC;
/*    */   private final Pool<IntProvider> weightedList;
/*    */   private final int min;
/*    */   private final int max;
/*    */   
/*    */   public WeightedListIntProvider(Pool<IntProvider> weightedList) {
/* 19 */     this.weightedList = weightedList;
/* 20 */     int i = Integer.MAX_VALUE;
/* 21 */     int j = Integer.MIN_VALUE;
/*    */     
/* 23 */     for (Weighted<IntProvider> weighted : (Iterable<Weighted<IntProvider>>)weightedList.getEntries()) {
/* 24 */       int k = ((IntProvider)weighted.value()).getMin();
/* 25 */       int l = ((IntProvider)weighted.value()).getMax();
/* 26 */       i = Math.min(i, k);
/* 27 */       j = Math.max(j, l);
/*    */     } 
/*    */     
/* 30 */     this.min = i;
/* 31 */     this.max = j;
/*    */   }
/*    */ 
/*    */   
/*    */   public int get(Random random) {
/* 36 */     return ((IntProvider)this.weightedList.get(random)).get(random);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMin() {
/* 41 */     return this.min;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMax() {
/* 46 */     return this.max;
/*    */   }
/*    */ 
/*    */   
/*    */   public IntProviderType<?> getType() {
/* 51 */     return IntProviderType.WEIGHTED_LIST;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\intprovider\WeightedListIntProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */