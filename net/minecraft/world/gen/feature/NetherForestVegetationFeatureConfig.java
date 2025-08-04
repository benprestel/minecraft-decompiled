/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*    */ 
/*    */ public class NetherForestVegetationFeatureConfig extends BlockPileFeatureConfig {
/*    */   static {
/* 10 */     VEGETATION_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockStateProvider.TYPE_CODEC.fieldOf("state_provider").forGetter(()), (App)Codecs.POSITIVE_INT.fieldOf("spread_width").forGetter(()), (App)Codecs.POSITIVE_INT.fieldOf("spread_height").forGetter(())).apply((Applicative)instance, NetherForestVegetationFeatureConfig::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<NetherForestVegetationFeatureConfig> VEGETATION_CODEC;
/*    */   
/*    */   public final int spreadWidth;
/*    */   
/*    */   public final int spreadHeight;
/*    */   
/*    */   public NetherForestVegetationFeatureConfig(BlockStateProvider stateProvider, int spreadWidth, int spreadHeight) {
/* 21 */     super(stateProvider);
/* 22 */     this.spreadWidth = spreadWidth;
/* 23 */     this.spreadHeight = spreadHeight;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\NetherForestVegetationFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */