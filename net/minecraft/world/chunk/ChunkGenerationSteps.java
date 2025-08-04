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
/*    */ public final class ChunkGenerationSteps
/*    */   extends Record
/*    */ {
/*    */   private final ImmutableList<ChunkGenerationStep> steps;
/*    */   public static final ChunkGenerationSteps GENERATION;
/*    */   public static final ChunkGenerationSteps LOADING;
/*    */   
/*    */   static {
/* 33 */     GENERATION = (new Builder()).then(ChunkStatus.EMPTY, builder -> builder).then(ChunkStatus.STRUCTURE_STARTS, builder -> builder.task(ChunkGenerating::generateStructures)).then(ChunkStatus.STRUCTURE_REFERENCES, builder -> builder.dependsOn(ChunkStatus.STRUCTURE_STARTS, 8).task(ChunkGenerating::generateStructureReferences)).then(ChunkStatus.BIOMES, builder -> builder.dependsOn(ChunkStatus.STRUCTURE_STARTS, 8).task(ChunkGenerating::populateBiomes)).then(ChunkStatus.NOISE, builder -> builder.dependsOn(ChunkStatus.STRUCTURE_STARTS, 8).dependsOn(ChunkStatus.BIOMES, 1).blockStateWriteRadius(0).task(ChunkGenerating::populateNoise)).then(ChunkStatus.SURFACE, builder -> builder.dependsOn(ChunkStatus.STRUCTURE_STARTS, 8).dependsOn(ChunkStatus.BIOMES, 1).blockStateWriteRadius(0).task(ChunkGenerating::buildSurface)).then(ChunkStatus.CARVERS, builder -> builder.dependsOn(ChunkStatus.STRUCTURE_STARTS, 8).blockStateWriteRadius(0).task(ChunkGenerating::carve)).then(ChunkStatus.FEATURES, builder -> builder.dependsOn(ChunkStatus.STRUCTURE_STARTS, 8).dependsOn(ChunkStatus.CARVERS, 1).blockStateWriteRadius(1).task(ChunkGenerating::generateFeatures)).then(ChunkStatus.INITIALIZE_LIGHT, builder -> builder.task(ChunkGenerating::initializeLight)).then(ChunkStatus.LIGHT, builder -> builder.dependsOn(ChunkStatus.INITIALIZE_LIGHT, 1).task(ChunkGenerating::light)).then(ChunkStatus.SPAWN, builder -> builder.dependsOn(ChunkStatus.BIOMES, 1).task(ChunkGenerating::generateEntities)).then(ChunkStatus.FULL, builder -> builder.task(ChunkGenerating::convertToFullChunk)).build();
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
/* 47 */     LOADING = (new Builder()).then(ChunkStatus.EMPTY, builder -> builder).then(ChunkStatus.STRUCTURE_STARTS, builder -> builder.task(ChunkGenerating::loadStructures)).then(ChunkStatus.STRUCTURE_REFERENCES, builder -> builder).then(ChunkStatus.BIOMES, builder -> builder).then(ChunkStatus.NOISE, builder -> builder).then(ChunkStatus.SURFACE, builder -> builder).then(ChunkStatus.CARVERS, builder -> builder).then(ChunkStatus.FEATURES, builder -> builder).then(ChunkStatus.INITIALIZE_LIGHT, builder -> builder.task(ChunkGenerating::initializeLight)).then(ChunkStatus.LIGHT, builder -> builder.dependsOn(ChunkStatus.INITIALIZE_LIGHT, 1).task(ChunkGenerating::light)).then(ChunkStatus.SPAWN, builder -> builder).then(ChunkStatus.FULL, builder -> builder.task(ChunkGenerating::convertToFullChunk)).build();
/*    */   }
/*    */   
/*    */   public ChunkGenerationStep get(ChunkStatus status) {
/* 51 */     return (ChunkGenerationStep)this.steps.get(status.getIndex());
/*    */   }
/*    */   public ChunkGenerationSteps(ImmutableList<ChunkGenerationStep> immutableList) { this.steps = immutableList; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/chunk/ChunkGenerationSteps;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/chunk/ChunkGenerationSteps; } public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/chunk/ChunkGenerationSteps;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/chunk/ChunkGenerationSteps; } public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/chunk/ChunkGenerationSteps;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/chunk/ChunkGenerationSteps;
/*    */     //   0	8	1	object	Ljava/lang/Object; } public ImmutableList<ChunkGenerationStep> steps() {
/*    */     return this.steps;
/*    */   } public static class Builder
/*    */   {
/*    */     public ChunkGenerationSteps build() {
/* 58 */       return new ChunkGenerationSteps(ImmutableList.copyOf(this.steps));
/*    */     }
/*    */     private final List<ChunkGenerationStep> steps = new ArrayList<>();
/*    */     public Builder then(ChunkStatus status, UnaryOperator<ChunkGenerationStep.Builder> stepFactory) {
/*    */       ChunkGenerationStep.Builder builder;
/* 63 */       if (this.steps.isEmpty()) {
/* 64 */         builder = new ChunkGenerationStep.Builder(status);
/*    */       } else {
/* 66 */         builder = new ChunkGenerationStep.Builder(status, (ChunkGenerationStep)this.steps.getLast());
/*    */       } 
/*    */       
/* 69 */       this.steps.add(((ChunkGenerationStep.Builder)stepFactory.apply(builder)).build());
/* 70 */       return this;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ChunkGenerationSteps.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */