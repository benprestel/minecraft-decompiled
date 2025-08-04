/*    */ package net.minecraft.world.gen.placementmodifier;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ import net.minecraft.world.gen.feature.FeaturePlacementContext;
/*    */ import net.minecraft.world.gen.feature.PlacedFeature;
/*    */ 
/*    */ public class BiomePlacementModifier
/*    */   extends AbstractConditionalPlacementModifier
/*    */ {
/* 14 */   private static final BiomePlacementModifier INSTANCE = new BiomePlacementModifier(); public static MapCodec<BiomePlacementModifier> MODIFIER_CODEC = MapCodec.unit(() -> INSTANCE);
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static BiomePlacementModifier of() {
/* 20 */     return INSTANCE;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected boolean shouldPlace(FeaturePlacementContext context, Random random, BlockPos pos) {
/* 26 */     PlacedFeature placedFeature = (PlacedFeature)context.getPlacedFeature().orElseThrow(() -> new IllegalStateException("Tried to biome check an unregistered feature, or a feature that should not restrict the biome"));
/* 27 */     RegistryEntry<Biome> registryEntry = context.getWorld().getBiome(pos);
/* 28 */     return context.getChunkGenerator().getGenerationSettings(registryEntry).isFeatureAllowed(placedFeature);
/*    */   }
/*    */ 
/*    */   
/*    */   public PlacementModifierType<?> getType() {
/* 33 */     return PlacementModifierType.BIOME;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\placementmodifier\BiomePlacementModifier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */