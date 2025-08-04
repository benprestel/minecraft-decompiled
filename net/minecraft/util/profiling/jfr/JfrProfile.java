/*    */ package net.minecraft.util.profiling.jfr;
/*    */ 
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import java.time.Duration;
/*    */ import java.time.Instant;
/*    */ import java.util.Comparator;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.util.profiling.jfr.sample.ChunkGenerationSample;
/*    */ import net.minecraft.util.profiling.jfr.sample.ChunkRegionSample;
/*    */ import net.minecraft.util.profiling.jfr.sample.CpuLoadSample;
/*    */ import net.minecraft.util.profiling.jfr.sample.FileIoSample;
/*    */ import net.minecraft.util.profiling.jfr.sample.GcHeapSummarySample;
/*    */ import net.minecraft.util.profiling.jfr.sample.LongRunningSampleStatistics;
/*    */ import net.minecraft.util.profiling.jfr.sample.NetworkIoStatistics;
/*    */ import net.minecraft.util.profiling.jfr.sample.PacketSample;
/*    */ import net.minecraft.util.profiling.jfr.sample.ServerTickTimeSample;
/*    */ import net.minecraft.util.profiling.jfr.sample.StructureGenerationSample;
/*    */ import net.minecraft.util.profiling.jfr.sample.ThreadAllocationStatisticsSample;
/*    */ import net.minecraft.world.chunk.ChunkStatus;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class JfrProfile
/*    */   extends Record
/*    */ {
/*    */   private final Instant startTime;
/*    */   private final Instant endTime;
/*    */   private final Duration duration;
/*    */   @Nullable
/*    */   private final Duration worldGenDuration;
/*    */   private final List<ServerTickTimeSample> serverTickTimeSamples;
/*    */   private final List<CpuLoadSample> cpuLoadSamples;
/*    */   private final GcHeapSummarySample.Statistics gcHeapSummaryStatistics;
/*    */   private final ThreadAllocationStatisticsSample.AllocationMap threadAllocationMap;
/*    */   
/*    */   public List<Pair<ChunkStatus, LongRunningSampleStatistics<ChunkGenerationSample>>> getChunkGenerationSampleStatistics() {
/* 43 */     Map<ChunkStatus, List<ChunkGenerationSample>> map = (Map<ChunkStatus, List<ChunkGenerationSample>>)this.chunkGenerationSamples.stream().collect(Collectors.groupingBy(ChunkGenerationSample::chunkStatus));
/*    */ 
/*    */     
/* 46 */     return map.entrySet().stream()
/*    */       
/* 48 */       .map(entry -> Pair.of(entry.getKey(), LongRunningSampleStatistics.fromSamples((List)entry.getValue())))
/* 49 */       .sorted(Comparator.<Pair<ChunkStatus, LongRunningSampleStatistics<ChunkGenerationSample>>, Comparable>comparing(pair -> ((LongRunningSampleStatistics)pair.getSecond()).totalDuration()).reversed())
/* 50 */       .toList();
/*    */   }
/*    */   private final NetworkIoStatistics<PacketSample> packetReadStatistics; private final NetworkIoStatistics<PacketSample> packetSentStatistics; private final NetworkIoStatistics<ChunkRegionSample> writtenChunks; private final NetworkIoStatistics<ChunkRegionSample> readChunks; private final FileIoSample.Statistics fileWriteStatistics; private final FileIoSample.Statistics fileReadStatistics; private final List<ChunkGenerationSample> chunkGenerationSamples; private final List<StructureGenerationSample> structureGenerationSamples;
/*    */   public String toJson() {
/* 54 */     return (new JfrJsonReport()).toString(this);
/*    */   }
/*    */   
/*    */   public JfrProfile(Instant instant, Instant instant2, Duration duration, @Nullable Duration duration2, List<ServerTickTimeSample> list, List<CpuLoadSample> list2, GcHeapSummarySample.Statistics statistics, ThreadAllocationStatisticsSample.AllocationMap allocationMap, NetworkIoStatistics<PacketSample> networkIoStatistics, NetworkIoStatistics<PacketSample> networkIoStatistics2, NetworkIoStatistics<ChunkRegionSample> networkIoStatistics3, NetworkIoStatistics<ChunkRegionSample> networkIoStatistics4, FileIoSample.Statistics statistics2, FileIoSample.Statistics statistics3, List<ChunkGenerationSample> list3, List<StructureGenerationSample> list4) {
/*    */     this.startTime = instant;
/*    */     this.endTime = instant2;
/*    */     this.duration = duration;
/*    */     this.worldGenDuration = duration2;
/*    */     this.serverTickTimeSamples = list;
/*    */     this.cpuLoadSamples = list2;
/*    */     this.gcHeapSummaryStatistics = statistics;
/*    */     this.threadAllocationMap = allocationMap;
/*    */     this.packetReadStatistics = networkIoStatistics;
/*    */     this.packetSentStatistics = networkIoStatistics2;
/*    */     this.writtenChunks = networkIoStatistics3;
/*    */     this.readChunks = networkIoStatistics4;
/*    */     this.fileWriteStatistics = statistics2;
/*    */     this.fileReadStatistics = statistics3;
/*    */     this.chunkGenerationSamples = list3;
/*    */     this.structureGenerationSamples = list4;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/profiling/jfr/JfrProfile;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/JfrProfile;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/profiling/jfr/JfrProfile;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/JfrProfile;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/profiling/jfr/JfrProfile;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/JfrProfile;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Instant startTime() {
/*    */     return this.startTime;
/*    */   }
/*    */   
/*    */   public Instant endTime() {
/*    */     return this.endTime;
/*    */   }
/*    */   
/*    */   public Duration duration() {
/*    */     return this.duration;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Duration worldGenDuration() {
/*    */     return this.worldGenDuration;
/*    */   }
/*    */   
/*    */   public List<ServerTickTimeSample> serverTickTimeSamples() {
/*    */     return this.serverTickTimeSamples;
/*    */   }
/*    */   
/*    */   public List<CpuLoadSample> cpuLoadSamples() {
/*    */     return this.cpuLoadSamples;
/*    */   }
/*    */   
/*    */   public GcHeapSummarySample.Statistics gcHeapSummaryStatistics() {
/*    */     return this.gcHeapSummaryStatistics;
/*    */   }
/*    */   
/*    */   public ThreadAllocationStatisticsSample.AllocationMap threadAllocationMap() {
/*    */     return this.threadAllocationMap;
/*    */   }
/*    */   
/*    */   public NetworkIoStatistics<PacketSample> packetReadStatistics() {
/*    */     return this.packetReadStatistics;
/*    */   }
/*    */   
/*    */   public NetworkIoStatistics<PacketSample> packetSentStatistics() {
/*    */     return this.packetSentStatistics;
/*    */   }
/*    */   
/*    */   public NetworkIoStatistics<ChunkRegionSample> writtenChunks() {
/*    */     return this.writtenChunks;
/*    */   }
/*    */   
/*    */   public NetworkIoStatistics<ChunkRegionSample> readChunks() {
/*    */     return this.readChunks;
/*    */   }
/*    */   
/*    */   public FileIoSample.Statistics fileWriteStatistics() {
/*    */     return this.fileWriteStatistics;
/*    */   }
/*    */   
/*    */   public FileIoSample.Statistics fileReadStatistics() {
/*    */     return this.fileReadStatistics;
/*    */   }
/*    */   
/*    */   public List<ChunkGenerationSample> chunkGenerationSamples() {
/*    */     return this.chunkGenerationSamples;
/*    */   }
/*    */   
/*    */   public List<StructureGenerationSample> structureGenerationSamples() {
/*    */     return this.structureGenerationSamples;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\JfrProfile.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */