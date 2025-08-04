/*    */ package net.minecraft.world.gen.placementmodifier;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class CountPlacementModifier extends AbstractCountPlacementModifier {
/*    */   public static final MapCodec<CountPlacementModifier> MODIFIER_CODEC;
/*    */   
/*    */   static {
/* 12 */     MODIFIER_CODEC = IntProvider.createValidatingCodec(0, 256).fieldOf("count").xmap(CountPlacementModifier::new, placementModifier -> placementModifier.count);
/*    */   }
/*    */   private final IntProvider count;
/*    */   private CountPlacementModifier(IntProvider count) {
/* 16 */     this.count = count;
/*    */   }
/*    */   
/*    */   public static CountPlacementModifier of(IntProvider count) {
/* 20 */     return new CountPlacementModifier(count);
/*    */   }
/*    */   
/*    */   public static CountPlacementModifier of(int count) {
/* 24 */     return of((IntProvider)ConstantIntProvider.create(count));
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getCount(Random random, BlockPos pos) {
/* 29 */     return this.count.get(random);
/*    */   }
/*    */ 
/*    */   
/*    */   public PlacementModifierType<?> getType() {
/* 34 */     return PlacementModifierType.COUNT;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\placementmodifier\CountPlacementModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */