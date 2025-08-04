/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ 
/*    */ public class DeltaFeatureConfig implements FeatureConfig {
/*    */   static {
/* 10 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockState.CODEC.fieldOf("contents").forGetter(()), (App)BlockState.CODEC.fieldOf("rim").forGetter(()), (App)IntProvider.createValidatingCodec(0, 16).fieldOf("size").forGetter(()), (App)IntProvider.createValidatingCodec(0, 16).fieldOf("rim_size").forGetter(())).apply((Applicative)instance, DeltaFeatureConfig::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<DeltaFeatureConfig> CODEC;
/*    */   
/*    */   private final BlockState contents;
/*    */   
/*    */   private final BlockState rim;
/*    */   
/*    */   private final IntProvider size;
/*    */   private final IntProvider rimSize;
/*    */   
/*    */   public DeltaFeatureConfig(BlockState contents, BlockState rim, IntProvider size, IntProvider rimSize) {
/* 24 */     this.contents = contents;
/* 25 */     this.rim = rim;
/* 26 */     this.size = size;
/* 27 */     this.rimSize = rimSize;
/*    */   }
/*    */   
/*    */   public BlockState getContents() {
/* 31 */     return this.contents;
/*    */   }
/*    */   
/*    */   public BlockState getRim() {
/* 35 */     return this.rim;
/*    */   }
/*    */   
/*    */   public IntProvider getSize() {
/* 39 */     return this.size;
/*    */   }
/*    */   
/*    */   public IntProvider getRimSize() {
/* 43 */     return this.rimSize;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\DeltaFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */