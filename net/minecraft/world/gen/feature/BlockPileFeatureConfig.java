/*    */ package net.minecraft.world.gen.feature;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*    */ 
/*    */ public class BlockPileFeatureConfig implements FeatureConfig {
/*    */   public static final Codec<BlockPileFeatureConfig> CODEC;
/*    */   
/*    */   static {
/*  9 */     CODEC = BlockStateProvider.TYPE_CODEC.fieldOf("state_provider").xmap(BlockPileFeatureConfig::new, config -> config.stateProvider).codec();
/*    */   }
/*    */   public final BlockStateProvider stateProvider;
/*    */   
/*    */   public BlockPileFeatureConfig(BlockStateProvider stateProvider) {
/* 14 */     this.stateProvider = stateProvider;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\BlockPileFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */