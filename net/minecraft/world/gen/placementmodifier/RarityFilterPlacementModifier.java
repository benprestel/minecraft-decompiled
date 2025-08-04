/*    */ package net.minecraft.world.gen.placementmodifier;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.gen.feature.FeaturePlacementContext;
/*    */ 
/*    */ public class RarityFilterPlacementModifier extends AbstractConditionalPlacementModifier {
/*    */   public static final MapCodec<RarityFilterPlacementModifier> MODIFIER_CODEC;
/*    */   
/*    */   static {
/* 12 */     MODIFIER_CODEC = Codecs.POSITIVE_INT.fieldOf("chance").xmap(RarityFilterPlacementModifier::new, placementModifier -> Integer.valueOf(placementModifier.chance));
/*    */   }
/*    */   private final int chance;
/*    */   private RarityFilterPlacementModifier(int chance) {
/* 16 */     this.chance = chance;
/*    */   }
/*    */   
/*    */   public static RarityFilterPlacementModifier of(int chance) {
/* 20 */     return new RarityFilterPlacementModifier(chance);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean shouldPlace(FeaturePlacementContext context, Random random, BlockPos pos) {
/* 25 */     return (random.nextFloat() < 1.0F / this.chance);
/*    */   }
/*    */ 
/*    */   
/*    */   public PlacementModifierType<?> getType() {
/* 30 */     return PlacementModifierType.RARITY_FILTER;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\placementmodifier\RarityFilterPlacementModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */