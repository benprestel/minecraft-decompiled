/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ import net.minecraft.world.gen.blockpredicate.BlockPredicate;
/*    */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*    */ 
/*    */ public class RootSystemFeatureConfig implements FeatureConfig {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)PlacedFeature.REGISTRY_CODEC.fieldOf("feature").forGetter(()), (App)Codec.intRange(1, 64).fieldOf("required_vertical_space_for_tree").forGetter(()), (App)Codec.intRange(1, 64).fieldOf("root_radius").forGetter(()), (App)TagKey.codec(RegistryKeys.BLOCK).fieldOf("root_replaceable").forGetter(()), (App)BlockStateProvider.TYPE_CODEC.fieldOf("root_state_provider").forGetter(()), (App)Codec.intRange(1, 256).fieldOf("root_placement_attempts").forGetter(()), (App)Codec.intRange(1, 4096).fieldOf("root_column_max_height").forGetter(()), (App)Codec.intRange(1, 64).fieldOf("hanging_root_radius").forGetter(()), (App)Codec.intRange(0, 16).fieldOf("hanging_roots_vertical_span").forGetter(()), (App)BlockStateProvider.TYPE_CODEC.fieldOf("hanging_root_state_provider").forGetter(()), (App)Codec.intRange(1, 256).fieldOf("hanging_root_placement_attempts").forGetter(()), (App)Codec.intRange(1, 64).fieldOf("allowed_vertical_water_for_tree").forGetter(()), (App)BlockPredicate.BASE_CODEC.fieldOf("allowed_tree_position").forGetter(())).apply((Applicative)instance, RootSystemFeatureConfig::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final Codec<RootSystemFeatureConfig> CODEC;
/*    */ 
/*    */   
/*    */   public final RegistryEntry<PlacedFeature> feature;
/*    */ 
/*    */   
/*    */   public final int requiredVerticalSpaceForTree;
/*    */ 
/*    */   
/*    */   public final int rootRadius;
/*    */ 
/*    */   
/*    */   public final TagKey<Block> rootReplaceable;
/*    */ 
/*    */   
/*    */   public final BlockStateProvider rootStateProvider;
/*    */ 
/*    */   
/*    */   public final int rootPlacementAttempts;
/*    */ 
/*    */   
/*    */   public final int maxRootColumnHeight;
/*    */ 
/*    */   
/*    */   public final int hangingRootRadius;
/*    */ 
/*    */   
/*    */   public final int hangingRootVerticalSpan;
/*    */ 
/*    */   
/*    */   public final BlockStateProvider hangingRootStateProvider;
/*    */ 
/*    */   
/*    */   public final int hangingRootPlacementAttempts;
/*    */   
/*    */   public final int allowedVerticalWaterForTree;
/*    */   
/*    */   public final BlockPredicate predicate;
/*    */ 
/*    */   
/*    */   public RootSystemFeatureConfig(RegistryEntry<PlacedFeature> feature, int requiredVerticalSpaceForTree, int rootRadius, TagKey<Block> rootReplaceable, BlockStateProvider rootStateProvider, int rootPlacementAttempts, int maxRootColumnHeight, int hangingRootRadius, int hangingRootVerticalSpan, BlockStateProvider hangingRootStateProvider, int hangingRootPlacementAttempts, int allowedVerticalWaterForTree, BlockPredicate predicate) {
/* 60 */     this.feature = feature;
/* 61 */     this.requiredVerticalSpaceForTree = requiredVerticalSpaceForTree;
/* 62 */     this.rootRadius = rootRadius;
/* 63 */     this.rootReplaceable = rootReplaceable;
/* 64 */     this.rootStateProvider = rootStateProvider;
/* 65 */     this.rootPlacementAttempts = rootPlacementAttempts;
/* 66 */     this.maxRootColumnHeight = maxRootColumnHeight;
/* 67 */     this.hangingRootRadius = hangingRootRadius;
/* 68 */     this.hangingRootVerticalSpan = hangingRootVerticalSpan;
/* 69 */     this.hangingRootStateProvider = hangingRootStateProvider;
/* 70 */     this.hangingRootPlacementAttempts = hangingRootPlacementAttempts;
/* 71 */     this.allowedVerticalWaterForTree = allowedVerticalWaterForTree;
/* 72 */     this.predicate = predicate;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\RootSystemFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */