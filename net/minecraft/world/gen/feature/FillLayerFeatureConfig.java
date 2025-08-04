/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.world.dimension.DimensionType;
/*    */ 
/*    */ public class FillLayerFeatureConfig implements FeatureConfig {
/*    */   static {
/* 10 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.intRange(0, DimensionType.MAX_HEIGHT).fieldOf("height").forGetter(()), (App)BlockState.CODEC.fieldOf("state").forGetter(())).apply((Applicative)instance, FillLayerFeatureConfig::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<FillLayerFeatureConfig> CODEC;
/*    */   
/*    */   public final int height;
/*    */   public final BlockState state;
/*    */   
/*    */   public FillLayerFeatureConfig(int height, BlockState state) {
/* 20 */     this.height = height;
/* 21 */     this.state = state;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\FillLayerFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */