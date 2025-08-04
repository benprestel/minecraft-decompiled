/*     */ package net.minecraft.world.chunk;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.util.Arrays;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Builder
/*     */ {
/*     */   private final ChunkStatus targetStatus;
/*     */   @Nullable
/*     */   private final ChunkGenerationStep previousStep;
/*     */   private ChunkStatus[] directDependencies;
/*     */   private int blockStateWriteRadius;
/*     */   private GenerationTask task;
/*     */   
/*     */   protected Builder(ChunkStatus targetStatus) {
/*  53 */     this.blockStateWriteRadius = -1; this.task = ChunkGenerating::noop; if (targetStatus.getPrevious() != targetStatus) {
/*  54 */       throw new IllegalArgumentException("Not starting with the first status: " + String.valueOf(targetStatus));
/*     */     }
/*  56 */     this.targetStatus = targetStatus;
/*  57 */     this.previousStep = null;
/*  58 */     this.directDependencies = new ChunkStatus[0];
/*     */   }
/*     */ 
/*     */   
/*     */   protected Builder(ChunkStatus blockStateWriteRadius, ChunkGenerationStep previousStep) {
/*  63 */     this.blockStateWriteRadius = -1; this.task = ChunkGenerating::noop; if (previousStep.targetStatus.getIndex() != blockStateWriteRadius.getIndex() - 1) {
/*  64 */       throw new IllegalArgumentException("Out of order status: " + String.valueOf(blockStateWriteRadius));
/*     */     }
/*  66 */     this.targetStatus = blockStateWriteRadius;
/*  67 */     this.previousStep = previousStep;
/*  68 */     this.directDependencies = new ChunkStatus[] { previousStep.targetStatus };
/*     */   }
/*     */ 
/*     */   
/*     */   public Builder dependsOn(ChunkStatus status, int level) {
/*  73 */     if (status.isAtLeast(this.targetStatus)) {
/*  74 */       throw new IllegalArgumentException("Status " + String.valueOf(status) + " can not be required by " + String.valueOf(this.targetStatus));
/*     */     }
/*  76 */     ChunkStatus[] chunkStatuss = this.directDependencies;
/*  77 */     int i = level + 1;
/*  78 */     if (i > chunkStatuss.length) {
/*  79 */       this.directDependencies = new ChunkStatus[i];
/*  80 */       Arrays.fill((Object[])this.directDependencies, status);
/*     */     } 
/*     */     
/*  83 */     for (int j = 0; j < Math.min(i, chunkStatuss.length); j++) {
/*  84 */       this.directDependencies[j] = ChunkStatus.max(chunkStatuss[j], status);
/*     */     }
/*     */     
/*  87 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public Builder blockStateWriteRadius(int blockStateWriteRadius) {
/*  92 */     this.blockStateWriteRadius = blockStateWriteRadius;
/*  93 */     return this;
/*     */   }
/*     */   
/*     */   public Builder task(GenerationTask task) {
/*  97 */     this.task = task;
/*  98 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public ChunkGenerationStep build() {
/* 103 */     return new ChunkGenerationStep(this.targetStatus, new GenerationDependencies(ImmutableList.copyOf((Object[])this.directDependencies)), new GenerationDependencies(ImmutableList.copyOf((Object[])accumulateDependencies())), this.blockStateWriteRadius, this.task);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private ChunkStatus[] accumulateDependencies() {
/* 112 */     if (this.previousStep == null) {
/* 113 */       return this.directDependencies;
/*     */     }
/* 115 */     int i = getParentStatus(this.previousStep.targetStatus);
/* 116 */     GenerationDependencies generationDependencies = this.previousStep.accumulatedDependencies;
/* 117 */     ChunkStatus[] chunkStatuss = new ChunkStatus[Math.max(i + generationDependencies.size(), this.directDependencies.length)];
/*     */     
/* 119 */     for (int j = 0; j < chunkStatuss.length; j++) {
/* 120 */       int k = j - i;
/* 121 */       if (k < 0 || k >= generationDependencies.size()) {
/* 122 */         chunkStatuss[j] = this.directDependencies[j];
/* 123 */       } else if (j >= this.directDependencies.length) {
/* 124 */         chunkStatuss[j] = generationDependencies.get(k);
/*     */       } else {
/* 126 */         chunkStatuss[j] = ChunkStatus.max(this.directDependencies[j], generationDependencies.get(k));
/*     */       } 
/*     */     } 
/*     */     
/* 130 */     return chunkStatuss;
/*     */   }
/*     */ 
/*     */   
/*     */   private int getParentStatus(ChunkStatus status) {
/* 135 */     for (int i = this.directDependencies.length - 1; i >= 0; i--) {
/* 136 */       if (this.directDependencies[i].isAtLeast(status)) {
/* 137 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 141 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ChunkGenerationStep$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */