/*    */ package net.minecraft.world.gen.feature;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.BlockState;
/*    */ 
/*    */ public class SingleStateFeatureConfig implements FeatureConfig {
/*    */   public static final Codec<SingleStateFeatureConfig> CODEC;
/*    */   
/*    */   static {
/*  9 */     CODEC = BlockState.CODEC.fieldOf("state").xmap(SingleStateFeatureConfig::new, config -> config.state).codec();
/*    */   }
/*    */   public final BlockState state;
/*    */   
/*    */   public SingleStateFeatureConfig(BlockState state) {
/* 14 */     this.state = state;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\SingleStateFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */