/*    */ package net.minecraft.world.chunk;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.function.UnaryOperator;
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
/*    */   private final List<ChunkGenerationStep> steps = new ArrayList<>();
/*    */   
/*    */   public ChunkGenerationSteps build() {
/* 58 */     return new ChunkGenerationSteps(ImmutableList.copyOf(this.steps));
/*    */   }
/*    */   
/*    */   public Builder then(ChunkStatus status, UnaryOperator<ChunkGenerationStep.Builder> stepFactory) {
/*    */     ChunkGenerationStep.Builder builder;
/* 63 */     if (this.steps.isEmpty()) {
/* 64 */       builder = new ChunkGenerationStep.Builder(status);
/*    */     } else {
/* 66 */       builder = new ChunkGenerationStep.Builder(status, (ChunkGenerationStep)this.steps.getLast());
/*    */     } 
/*    */     
/* 69 */     this.steps.add(((ChunkGenerationStep.Builder)stepFactory.apply(builder)).build());
/* 70 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ChunkGenerationSteps$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */