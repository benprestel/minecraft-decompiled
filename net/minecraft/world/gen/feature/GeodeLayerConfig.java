/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function8;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*    */ 
/*    */ public class GeodeLayerConfig {
/*    */   public final BlockStateProvider fillingProvider;
/*    */   public final BlockStateProvider innerLayerProvider;
/*    */   public final BlockStateProvider alternateInnerLayerProvider;
/*    */   public final BlockStateProvider middleLayerProvider;
/*    */   
/*    */   static {
/* 23 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockStateProvider.TYPE_CODEC.fieldOf("filling_provider").forGetter(()), (App)BlockStateProvider.TYPE_CODEC.fieldOf("inner_layer_provider").forGetter(()), (App)BlockStateProvider.TYPE_CODEC.fieldOf("alternate_inner_layer_provider").forGetter(()), (App)BlockStateProvider.TYPE_CODEC.fieldOf("middle_layer_provider").forGetter(()), (App)BlockStateProvider.TYPE_CODEC.fieldOf("outer_layer_provider").forGetter(()), (App)Codecs.nonEmptyList(BlockState.CODEC.listOf()).fieldOf("inner_placements").forGetter(()), (App)TagKey.codec(RegistryKeys.BLOCK).fieldOf("cannot_replace").forGetter(()), (App)TagKey.codec(RegistryKeys.BLOCK).fieldOf("invalid_blocks").forGetter(())).apply((Applicative)instance, GeodeLayerConfig::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public final BlockStateProvider outerLayerProvider;
/*    */ 
/*    */   
/*    */   public final List<BlockState> innerBlocks;
/*    */ 
/*    */   
/*    */   public final TagKey<Block> cannotReplace;
/*    */ 
/*    */   
/*    */   public final TagKey<Block> invalidBlocks;
/*    */ 
/*    */   
/*    */   public static final Codec<GeodeLayerConfig> CODEC;
/*    */ 
/*    */ 
/*    */   
/*    */   public GeodeLayerConfig(BlockStateProvider fillingProvider, BlockStateProvider innerLayerProvider, BlockStateProvider alternateInnerLayerProvider, BlockStateProvider middleLayerProvider, BlockStateProvider outerLayerProvider, List<BlockState> innerBlocks, TagKey<Block> cannotReplace, TagKey<Block> invalidBlocks) {
/* 46 */     this.fillingProvider = fillingProvider;
/* 47 */     this.innerLayerProvider = innerLayerProvider;
/* 48 */     this.alternateInnerLayerProvider = alternateInnerLayerProvider;
/* 49 */     this.middleLayerProvider = middleLayerProvider;
/* 50 */     this.outerLayerProvider = outerLayerProvider;
/* 51 */     this.innerBlocks = innerBlocks;
/* 52 */     this.cannotReplace = cannotReplace;
/* 53 */     this.invalidBlocks = invalidBlocks;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\GeodeLayerConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */