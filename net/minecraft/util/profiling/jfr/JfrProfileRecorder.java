/*     */ package net.minecraft.util.profiling.jfr;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.io.IOException;
/*     */ import java.io.UncheckedIOException;
/*     */ import java.nio.file.Path;
/*     */ import java.time.Duration;
/*     */ import java.time.Instant;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.NoSuchElementException;
/*     */ import java.util.Spliterators;
/*     */ import java.util.stream.Stream;
/*     */ import java.util.stream.StreamSupport;
/*     */ import jdk.jfr.consumer.RecordedEvent;
/*     */ import jdk.jfr.consumer.RecordingFile;
/*     */ import net.minecraft.util.profiling.jfr.sample.ChunkGenerationSample;
/*     */ import net.minecraft.util.profiling.jfr.sample.ChunkRegionSample;
/*     */ import net.minecraft.util.profiling.jfr.sample.CpuLoadSample;
/*     */ import net.minecraft.util.profiling.jfr.sample.FileIoSample;
/*     */ import net.minecraft.util.profiling.jfr.sample.GcHeapSummarySample;
/*     */ import net.minecraft.util.profiling.jfr.sample.NetworkIoStatistics;
/*     */ import net.minecraft.util.profiling.jfr.sample.PacketSample;
/*     */ import net.minecraft.util.profiling.jfr.sample.ServerTickTimeSample;
/*     */ import net.minecraft.util.profiling.jfr.sample.StructureGenerationSample;
/*     */ import net.minecraft.util.profiling.jfr.sample.ThreadAllocationStatisticsSample;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class JfrProfileRecorder {
/*     */   private Instant startTime;
/*     */   private Instant endTime;
/*     */   private final List<ChunkGenerationSample> chunkGenerationSamples;
/*     */   private final List<StructureGenerationSample> structureGenerationSamples;
/*     */   private final List<CpuLoadSample> cpuLoadSamples;
/*     */   private final Map<PacketSample, Counter> receivedPacketsToCounter;
/*     */   private final Map<PacketSample, Counter> sentPacketsToCounter;
/*     */   private final Map<ChunkRegionSample, Counter> chunkRegionReadCounter;
/*     */   private final Map<ChunkRegionSample, Counter> chunkRegionWriteCounter;
/*     */   private final List<FileIoSample> fileWriteSamples;
/*     */   private final List<FileIoSample> fileReadSamples;
/*     */   private int gcCount;
/*     */   private Duration gcDuration;
/*     */   private final List<GcHeapSummarySample> gcHeapSummarySamples;
/*     */   private final List<ThreadAllocationStatisticsSample> threadAllocationStatisticsSamples;
/*     */   private final List<ServerTickTimeSample> serverTickTimeSamples;
/*     */   @Nullable
/*     */   private Duration worldGenDuration;
/*     */   
/*     */   private JfrProfileRecorder(Stream<RecordedEvent> events) {
/*  53 */     this.startTime = Instant.EPOCH; this.endTime = Instant.EPOCH; this.chunkGenerationSamples = Lists.newArrayList(); this.structureGenerationSamples = Lists.newArrayList(); this.cpuLoadSamples = Lists.newArrayList(); this.receivedPacketsToCounter = Maps.newHashMap(); this.sentPacketsToCounter = Maps.newHashMap(); this.chunkRegionReadCounter = Maps.newHashMap(); this.chunkRegionWriteCounter = Maps.newHashMap(); this.fileWriteSamples = Lists.newArrayList(); this.fileReadSamples = Lists.newArrayList(); this.gcDuration = Duration.ZERO; this.gcHeapSummarySamples = Lists.newArrayList(); this.threadAllocationStatisticsSamples = Lists.newArrayList(); this.serverTickTimeSamples = Lists.newArrayList(); this.worldGenDuration = null; handleEvents(events);
/*     */   }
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
/*     */   public static JfrProfile readProfile(Path path) {
/*     */     
/*  88 */     try { RecordingFile recordingFile = new RecordingFile(path); try { Iterator<RecordedEvent> iterator = new Iterator<RecordedEvent>(recordingFile) {
/*     */             public boolean hasNext() { return this.field_34436.hasMoreEvents(); } public RecordedEvent next() { if (!hasNext())
/*     */                 throw new NoSuchElementException();  try { return this.field_34436.readEvent(); } catch (IOException iOException) { throw new UncheckedIOException(iOException); }
/*     */                }
/*  92 */           }; Stream<RecordedEvent> stream = StreamSupport.stream(Spliterators.spliteratorUnknownSize(iterator, 1297), false); JfrProfile jfrProfile = (new JfrProfileRecorder(stream)).createProfile();
/*  93 */         recordingFile.close(); return jfrProfile; } catch (Throwable throwable) { try { recordingFile.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (IOException iOException)
/*  94 */     { throw new UncheckedIOException(iOException); }
/*     */   
/*     */   }
/*     */   
/*     */   private JfrProfile createProfile() {
/*  99 */     Duration duration = Duration.between(this.startTime, this.endTime);
/* 100 */     return new JfrProfile(this.startTime, this.endTime, duration, this.worldGenDuration, this.serverTickTimeSamples, this.cpuLoadSamples, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 107 */         GcHeapSummarySample.toStatistics(duration, this.gcHeapSummarySamples, this.gcDuration, this.gcCount), 
/* 108 */         ThreadAllocationStatisticsSample.toAllocationMap(this.threadAllocationStatisticsSamples), 
/* 109 */         createNetworkIoStatistics(duration, this.receivedPacketsToCounter), 
/* 110 */         createNetworkIoStatistics(duration, this.sentPacketsToCounter), 
/* 111 */         createNetworkIoStatistics(duration, this.chunkRegionWriteCounter), 
/* 112 */         createNetworkIoStatistics(duration, this.chunkRegionReadCounter), 
/* 113 */         FileIoSample.toStatistics(duration, this.fileWriteSamples), 
/* 114 */         FileIoSample.toStatistics(duration, this.fileReadSamples), this.chunkGenerationSamples, this.structureGenerationSamples);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void handleEvents(Stream<RecordedEvent> events) {
/* 121 */     events.forEach(event -> {
/*     */           if (event.getEndTime().isAfter(this.endTime) || this.endTime.equals(Instant.EPOCH)) {
/*     */             this.endTime = event.getEndTime();
/*     */           }
/*     */           if (event.getStartTime().isBefore(this.startTime) || this.startTime.equals(Instant.EPOCH)) {
/*     */             this.startTime = event.getStartTime();
/*     */           }
/*     */           switch (event.getEventType().getName()) {
/*     */             case "minecraft.ChunkGeneration":
/*     */               this.chunkGenerationSamples.add(ChunkGenerationSample.fromEvent(event));
/*     */               break;
/*     */             case "minecraft.StructureGeneration":
/*     */               this.structureGenerationSamples.add(StructureGenerationSample.fromEvent(event));
/*     */               break;
/*     */             case "minecraft.LoadWorld":
/*     */               this.worldGenDuration = event.getDuration();
/*     */               break;
/*     */             case "minecraft.ServerTickTime":
/*     */               this.serverTickTimeSamples.add(ServerTickTimeSample.fromEvent(event));
/*     */               break;
/*     */             case "minecraft.PacketReceived":
/*     */               addPacket(event, event.getInt("bytes"), this.receivedPacketsToCounter);
/*     */               break;
/*     */             case "minecraft.PacketSent":
/*     */               addPacket(event, event.getInt("bytes"), this.sentPacketsToCounter);
/*     */               break;
/*     */             case "minecraft.ChunkRegionRead":
/*     */               addChunkRegionEvent(event, event.getInt("bytes"), this.chunkRegionReadCounter);
/*     */               break;
/*     */             case "minecraft.ChunkRegionWrite":
/*     */               addChunkRegionEvent(event, event.getInt("bytes"), this.chunkRegionWriteCounter);
/*     */               break;
/*     */             case "jdk.ThreadAllocationStatistics":
/*     */               this.threadAllocationStatisticsSamples.add(ThreadAllocationStatisticsSample.fromEvent(event));
/*     */               break;
/*     */             case "jdk.GCHeapSummary":
/*     */               this.gcHeapSummarySamples.add(GcHeapSummarySample.fromEvent(event));
/*     */               break;
/*     */             case "jdk.CPULoad":
/*     */               this.cpuLoadSamples.add(CpuLoadSample.fromEvent(event));
/*     */               break;
/*     */             case "jdk.FileWrite":
/*     */               addFileIoSample(event, this.fileWriteSamples, "bytesWritten");
/*     */               break;
/*     */             case "jdk.FileRead":
/*     */               addFileIoSample(event, this.fileReadSamples, "bytesRead");
/*     */               break;
/*     */             case "jdk.GarbageCollection":
/*     */               this.gcCount++;
/*     */               this.gcDuration = this.gcDuration.plus(event.getDuration());
/*     */               break;
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void addPacket(RecordedEvent event, int bytes, Map<PacketSample, Counter> packetsToCounter) {
/* 179 */     ((Counter)packetsToCounter.computeIfAbsent(PacketSample.fromEvent(event), packet -> new Counter())).add(bytes);
/*     */   }
/*     */   
/*     */   private void addChunkRegionEvent(RecordedEvent event, int bytes, Map<ChunkRegionSample, Counter> chunksToCounter) {
/* 183 */     ((Counter)chunksToCounter.computeIfAbsent(ChunkRegionSample.fromEvent(event), chunk -> new Counter())).add(bytes);
/*     */   }
/*     */   
/*     */   private void addFileIoSample(RecordedEvent event, List<FileIoSample> samples, String bytesKey) {
/* 187 */     samples.add(new FileIoSample(event.getDuration(), event.getString("path"), event.getLong(bytesKey)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> NetworkIoStatistics<T> createNetworkIoStatistics(Duration duration, Map<T, Counter> packetsToCounter) {
/* 194 */     List<Pair<T, NetworkIoStatistics.PacketStatistics>> list = packetsToCounter.entrySet().stream().map(entry -> Pair.of(entry.getKey(), ((Counter)entry.getValue()).toStatistics())).toList();
/* 195 */     return new NetworkIoStatistics(duration, list);
/*     */   }
/*     */   
/*     */   public static final class Counter {
/*     */     private long totalCount;
/*     */     private long totalBytes;
/*     */     
/*     */     public void add(int bytes) {
/* 203 */       this.totalBytes += bytes;
/* 204 */       this.totalCount++;
/*     */     }
/*     */     
/*     */     public NetworkIoStatistics.PacketStatistics toStatistics() {
/* 208 */       return new NetworkIoStatistics.PacketStatistics(this.totalCount, this.totalBytes);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\JfrProfileRecorder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */