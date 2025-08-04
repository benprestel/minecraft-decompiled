/*     */ package net.minecraft.world.chunk;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.util.Arrays;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.util.collection.BoundedRegionArray;
/*     */ import net.minecraft.util.function.Finishable;
/*     */ import net.minecraft.util.profiling.jfr.FlightProfiler;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class ChunkGenerationStep
/*     */   extends Record {
/*     */   final ChunkStatus targetStatus;
/*     */   private final GenerationDependencies directDependencies;
/*     */   final GenerationDependencies accumulatedDependencies;
/*     */   private final int blockStateWriteRadius;
/*     */   private final GenerationTask task;
/*     */   
/*     */   public int getAdditionalLevel(ChunkStatus status) {
/*  20 */     return (status == this.targetStatus) ? 0 : this.accumulatedDependencies.getAdditionalLevel(status);
/*     */   }
/*     */   
/*     */   public CompletableFuture<Chunk> run(ChunkGenerationContext context, BoundedRegionArray<AbstractChunkHolder> boundedRegionArray, Chunk chunk) {
/*  24 */     if (chunk.getStatus().isEarlierThan(this.targetStatus)) {
/*  25 */       Finishable finishable = FlightProfiler.INSTANCE.startChunkGenerationProfiling(chunk.getPos(), context.world().getRegistryKey(), this.targetStatus.getId());
/*  26 */       return this.task.doWork(context, this, boundedRegionArray, chunk).thenApply(generated -> finalizeGeneration(generated, finishable));
/*     */     } 
/*  28 */     return this.task.doWork(context, this, boundedRegionArray, chunk);
/*     */   }
/*     */   
/*     */   private Chunk finalizeGeneration(Chunk chunk, @Nullable Finishable finishCallback)
/*     */   {
/*  33 */     if (chunk instanceof ProtoChunk) { ProtoChunk protoChunk = (ProtoChunk)chunk; if (protoChunk.getStatus().isEarlierThan(this.targetStatus)) {
/*  34 */         protoChunk.setStatus(this.targetStatus);
/*     */       } }
/*     */     
/*  37 */     if (finishCallback != null) {
/*  38 */       finishCallback.finish(true);
/*     */     }
/*     */     
/*  41 */     return chunk; }
/*     */   public ChunkGenerationStep(ChunkStatus chunkStatus, GenerationDependencies generationDependencies, GenerationDependencies generationDependencies2, int i, GenerationTask generationTask) { this.targetStatus = chunkStatus; this.directDependencies = generationDependencies;
/*     */     this.accumulatedDependencies = generationDependencies2;
/*     */     this.blockStateWriteRadius = i;
/*     */     this.task = generationTask; }
/*     */   public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/chunk/ChunkGenerationStep;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/chunk/ChunkGenerationStep; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/chunk/ChunkGenerationStep;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/chunk/ChunkGenerationStep; }
/*     */   public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/chunk/ChunkGenerationStep;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/world/chunk/ChunkGenerationStep;
/*     */     //   0	8	1	object	Ljava/lang/Object; }
/*     */   public ChunkStatus targetStatus() { return this.targetStatus; }
/*     */   public GenerationDependencies directDependencies() { return this.directDependencies; }
/*     */   public GenerationDependencies accumulatedDependencies() { return this.accumulatedDependencies; } public int blockStateWriteRadius() { return this.blockStateWriteRadius; } public GenerationTask task() { return this.task; } public static class Builder
/*     */   {
/*  53 */     private final ChunkStatus targetStatus; @Nullable private final ChunkGenerationStep previousStep; protected Builder(ChunkStatus targetStatus) { this.blockStateWriteRadius = -1; this.task = ChunkGenerating::noop; if (targetStatus.getPrevious() != targetStatus) {
/*  54 */         throw new IllegalArgumentException("Not starting with the first status: " + String.valueOf(targetStatus));
/*     */       }
/*  56 */       this.targetStatus = targetStatus;
/*  57 */       this.previousStep = null;
/*  58 */       this.directDependencies = new ChunkStatus[0]; }
/*     */     
/*     */     private ChunkStatus[] directDependencies; private int blockStateWriteRadius; private GenerationTask task;
/*     */     
/*     */     protected Builder(ChunkStatus blockStateWriteRadius, ChunkGenerationStep previousStep) {
/*  63 */       this.blockStateWriteRadius = -1; this.task = ChunkGenerating::noop; if (previousStep.targetStatus.getIndex() != blockStateWriteRadius.getIndex() - 1) {
/*  64 */         throw new IllegalArgumentException("Out of order status: " + String.valueOf(blockStateWriteRadius));
/*     */       }
/*  66 */       this.targetStatus = blockStateWriteRadius;
/*  67 */       this.previousStep = previousStep;
/*  68 */       this.directDependencies = new ChunkStatus[] { previousStep.targetStatus };
/*     */     }
/*     */ 
/*     */     
/*     */     public Builder dependsOn(ChunkStatus status, int level) {
/*  73 */       if (status.isAtLeast(this.targetStatus)) {
/*  74 */         throw new IllegalArgumentException("Status " + String.valueOf(status) + " can not be required by " + String.valueOf(this.targetStatus));
/*     */       }
/*  76 */       ChunkStatus[] chunkStatuss = this.directDependencies;
/*  77 */       int i = level + 1;
/*  78 */       if (i > chunkStatuss.length) {
/*  79 */         this.directDependencies = new ChunkStatus[i];
/*  80 */         Arrays.fill((Object[])this.directDependencies, status);
/*     */       } 
/*     */       
/*  83 */       for (int j = 0; j < Math.min(i, chunkStatuss.length); j++) {
/*  84 */         this.directDependencies[j] = ChunkStatus.max(chunkStatuss[j], status);
/*     */       }
/*     */       
/*  87 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Builder blockStateWriteRadius(int blockStateWriteRadius) {
/*  92 */       this.blockStateWriteRadius = blockStateWriteRadius;
/*  93 */       return this;
/*     */     }
/*     */     
/*     */     public Builder task(GenerationTask task) {
/*  97 */       this.task = task;
/*  98 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public ChunkGenerationStep build() {
/* 103 */       return new ChunkGenerationStep(this.targetStatus, new GenerationDependencies(ImmutableList.copyOf((Object[])this.directDependencies)), new GenerationDependencies(ImmutableList.copyOf((Object[])accumulateDependencies())), this.blockStateWriteRadius, this.task);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private ChunkStatus[] accumulateDependencies() {
/* 112 */       if (this.previousStep == null) {
/* 113 */         return this.directDependencies;
/*     */       }
/* 115 */       int i = getParentStatus(this.previousStep.targetStatus);
/* 116 */       GenerationDependencies generationDependencies = this.previousStep.accumulatedDependencies;
/* 117 */       ChunkStatus[] chunkStatuss = new ChunkStatus[Math.max(i + generationDependencies.size(), this.directDependencies.length)];
/*     */       
/* 119 */       for (int j = 0; j < chunkStatuss.length; j++) {
/* 120 */         int k = j - i;
/* 121 */         if (k < 0 || k >= generationDependencies.size()) {
/* 122 */           chunkStatuss[j] = this.directDependencies[j];
/* 123 */         } else if (j >= this.directDependencies.length) {
/* 124 */           chunkStatuss[j] = generationDependencies.get(k);
/*     */         } else {
/* 126 */           chunkStatuss[j] = ChunkStatus.max(this.directDependencies[j], generationDependencies.get(k));
/*     */         } 
/*     */       } 
/*     */       
/* 130 */       return chunkStatuss;
/*     */     }
/*     */ 
/*     */     
/*     */     private int getParentStatus(ChunkStatus status) {
/* 135 */       for (int i = this.directDependencies.length - 1; i >= 0; i--) {
/* 136 */         if (this.directDependencies[i].isAtLeast(status)) {
/* 137 */           return i;
/*     */         }
/*     */       } 
/*     */       
/* 141 */       return 0;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ChunkGenerationStep.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */