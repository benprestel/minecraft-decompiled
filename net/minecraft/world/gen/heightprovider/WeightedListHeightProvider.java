/*    */ package net.minecraft.world.gen.heightprovider;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.collection.Pool;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.gen.HeightContext;
/*    */ 
/*    */ public class WeightedListHeightProvider extends HeightProvider {
/*    */   static {
/* 11 */     WEIGHTED_LIST_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Pool.createNonEmptyCodec(HeightProvider.CODEC).fieldOf("distribution").forGetter(())).apply((Applicative)instance, WeightedListHeightProvider::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<WeightedListHeightProvider> WEIGHTED_LIST_CODEC;
/*    */   private final Pool<HeightProvider> weightedList;
/*    */   
/*    */   public WeightedListHeightProvider(Pool<HeightProvider> weightedList) {
/* 19 */     this.weightedList = weightedList;
/*    */   }
/*    */ 
/*    */   
/*    */   public int get(Random random, HeightContext context) {
/* 24 */     return ((HeightProvider)this.weightedList.get(random)).get(random, context);
/*    */   }
/*    */ 
/*    */   
/*    */   public HeightProviderType<?> getType() {
/* 29 */     return HeightProviderType.WEIGHTED_LIST;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\heightprovider\WeightedListHeightProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */