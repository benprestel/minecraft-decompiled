/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ 
/*    */ public class ReplaceBlobsFeatureConfig implements FeatureConfig {
/*    */   static {
/* 10 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockState.CODEC.fieldOf("target").forGetter(()), (App)BlockState.CODEC.fieldOf("state").forGetter(()), (App)IntProvider.createValidatingCodec(0, 12).fieldOf("radius").forGetter(())).apply((Applicative)instance, ReplaceBlobsFeatureConfig::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<ReplaceBlobsFeatureConfig> CODEC;
/*    */   
/*    */   public final BlockState target;
/*    */   
/*    */   public final BlockState state;
/*    */   private final IntProvider radius;
/*    */   
/*    */   public ReplaceBlobsFeatureConfig(BlockState target, BlockState state, IntProvider radius) {
/* 22 */     this.target = target;
/* 23 */     this.state = state;
/* 24 */     this.radius = radius;
/*    */   }
/*    */   
/*    */   public IntProvider getRadius() {
/* 28 */     return this.radius;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\ReplaceBlobsFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */