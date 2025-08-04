/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*    */ import net.minecraft.world.gen.treedecorator.TreeDecorator;
/*    */ 
/*    */ public class FallenTreeFeatureConfig implements FeatureConfig {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockStateProvider.TYPE_CODEC.fieldOf("trunk_provider").forGetter(()), (App)IntProvider.createValidatingCodec(0, 16).fieldOf("log_length").forGetter(()), (App)TreeDecorator.TYPE_CODEC.listOf().fieldOf("stump_decorators").forGetter(()), (App)TreeDecorator.TYPE_CODEC.listOf().fieldOf("log_decorators").forGetter(())).apply((Applicative)instance, FallenTreeFeatureConfig::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final Codec<FallenTreeFeatureConfig> CODEC;
/*    */   
/*    */   public final BlockStateProvider trunkProvider;
/*    */   
/*    */   public final IntProvider logLength;
/*    */   
/*    */   public final List<TreeDecorator> stumpDecorators;
/*    */   
/*    */   public final List<TreeDecorator> logDecorators;
/*    */ 
/*    */   
/*    */   protected FallenTreeFeatureConfig(BlockStateProvider trunkProvider, IntProvider logLength, List<TreeDecorator> stumpDecorators, List<TreeDecorator> logDecorators) {
/* 29 */     this.trunkProvider = trunkProvider;
/* 30 */     this.logLength = logLength;
/* 31 */     this.stumpDecorators = stumpDecorators;
/* 32 */     this.logDecorators = logDecorators;
/*    */   }
/*    */   
/*    */   public static class Builder {
/*    */     private final BlockStateProvider trunkProvider;
/*    */     private final IntProvider logLength;
/*    */     private List<TreeDecorator> stumpDecorators;
/*    */     private List<TreeDecorator> logDecorators;
/*    */     
/*    */     public Builder(BlockStateProvider trunkProvider, IntProvider logLength) {
/* 42 */       this.stumpDecorators = new ArrayList<>(); this.logDecorators = new ArrayList<>(); this.trunkProvider = trunkProvider;
/* 43 */       this.logLength = logLength;
/*    */     }
/*    */     
/*    */     public Builder stumpDecorators(List<TreeDecorator> stumpDecorators) {
/* 47 */       this.stumpDecorators = stumpDecorators;
/* 48 */       return this;
/*    */     }
/*    */     
/*    */     public Builder logDecorators(List<TreeDecorator> logDecorators) {
/* 52 */       this.logDecorators = logDecorators;
/* 53 */       return this;
/*    */     }
/*    */     
/*    */     public FallenTreeFeatureConfig build() {
/* 57 */       return new FallenTreeFeatureConfig(this.trunkProvider, this.logLength, this.stumpDecorators, this.logDecorators);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\FallenTreeFeatureConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */