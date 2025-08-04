/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ import net.minecraft.util.math.VerticalSurfaceType;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*    */ 
/*    */ public class VegetationPatchFeatureConfig implements FeatureConfig {
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)TagKey.codec(RegistryKeys.BLOCK).fieldOf("replaceable").forGetter(()), (App)BlockStateProvider.TYPE_CODEC.fieldOf("ground_state").forGetter(()), (App)PlacedFeature.REGISTRY_CODEC.fieldOf("vegetation_feature").forGetter(()), (App)VerticalSurfaceType.CODEC.fieldOf("surface").forGetter(()), (App)IntProvider.createValidatingCodec(1, 128).fieldOf("depth").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("extra_bottom_block_chance").forGetter(()), (App)Codec.intRange(1, 256).fieldOf("vertical_range").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("vegetation_chance").forGetter(()), (App)IntProvider.VALUE_CODEC.fieldOf("xz_radius").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("extra_edge_column_chance").forGetter(())).apply((Applicative)instance, VegetationPatchFeatureConfig::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final Codec<VegetationPatchFeatureConfig> CODEC;
/*    */ 
/*    */   
/*    */   public final TagKey<Block> replaceable;
/*    */ 
/*    */   
/*    */   public final BlockStateProvider groundState;
/*    */ 
/*    */   
/*    */   public final RegistryEntry<PlacedFeature> vegetationFeature;
/*    */ 
/*    */   
/*    */   public final VerticalSurfaceType surface;
/*    */ 
/*    */   
/*    */   public final IntProvider depth;
/*    */ 
/*    */   
/*    */   public final float extraBottomBlockChance;
/*    */ 
/*    */   
/*    */   public final int verticalRange;
/*    */ 
/*    */   
/*    */   public final float vegetationChance;
/*    */   
/*    */   public final IntProvider horizontalRadius;
/*    */   
/*    */   public final float extraEdgeColumnChance;
/*    */ 
/*    */   
/*    */   public VegetationPatchFeatureConfig(TagKey<Block> replaceable, BlockStateProvider groundState, RegistryEntry<PlacedFeature> vegetationFeature, VerticalSurfaceType surface, IntProvider depth, float extraBottomBlockChance, int verticalRange, float vegetationChance, IntProvider horizontalRadius, float extraEdgeColumnChance) {
/* 52 */     this.replaceable = replaceable;
/* 53 */     this.groundState = groundState;
/* 54 */     this.vegetationFeature = vegetationFeature;
/* 55 */     this.surface = surface;
/* 56 */     this.depth = depth;
/* 57 */     this.extraBottomBlockChance = extraBottomBlockChance;
/* 58 */     this.verticalRange = verticalRange;
/* 59 */     this.vegetationChance = vegetationChance;
/* 60 */     this.horizontalRadius = horizontalRadius;
/* 61 */     this.extraEdgeColumnChance = extraEdgeColumnChance;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\VegetationPatchFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */