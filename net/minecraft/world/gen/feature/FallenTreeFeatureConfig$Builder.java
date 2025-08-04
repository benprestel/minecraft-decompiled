/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.world.gen.stateprovider.BlockStateProvider;
/*    */ import net.minecraft.world.gen.treedecorator.TreeDecorator;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Builder
/*    */ {
/*    */   private final BlockStateProvider trunkProvider;
/*    */   private final IntProvider logLength;
/*    */   private List<TreeDecorator> stumpDecorators;
/*    */   private List<TreeDecorator> logDecorators;
/*    */   
/*    */   public Builder(BlockStateProvider trunkProvider, IntProvider logLength) {
/* 42 */     this.stumpDecorators = new ArrayList<>(); this.logDecorators = new ArrayList<>(); this.trunkProvider = trunkProvider;
/* 43 */     this.logLength = logLength;
/*    */   }
/*    */   
/*    */   public Builder stumpDecorators(List<TreeDecorator> stumpDecorators) {
/* 47 */     this.stumpDecorators = stumpDecorators;
/* 48 */     return this;
/*    */   }
/*    */   
/*    */   public Builder logDecorators(List<TreeDecorator> logDecorators) {
/* 52 */     this.logDecorators = logDecorators;
/* 53 */     return this;
/*    */   }
/*    */   
/*    */   public FallenTreeFeatureConfig build() {
/* 57 */     return new FallenTreeFeatureConfig(this.trunkProvider, this.logLength, this.stumpDecorators, this.logDecorators);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\FallenTreeFeatureConfig$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */