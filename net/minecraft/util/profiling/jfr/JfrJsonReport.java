/*     */ package net.minecraft.util.profiling.jfr;
/*     */ 
/*     */ import com.google.gson.Gson;
/*     */ import com.google.gson.GsonBuilder;
/*     */ import com.google.gson.JsonArray;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonNull;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.google.gson.LongSerializationPolicy;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.time.Duration;
/*     */ import java.util.DoubleSummaryStatistics;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.ToDoubleFunction;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.DoubleStream;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.Quantiles;
/*     */ import net.minecraft.util.profiling.jfr.sample.ChunkGenerationSample;
/*     */ import net.minecraft.util.profiling.jfr.sample.ChunkRegionSample;
/*     */ import net.minecraft.util.profiling.jfr.sample.CpuLoadSample;
/*     */ import net.minecraft.util.profiling.jfr.sample.FileIoSample;
/*     */ import net.minecraft.util.profiling.jfr.sample.GcHeapSummarySample;
/*     */ import net.minecraft.util.profiling.jfr.sample.LongRunningSampleStatistics;
/*     */ import net.minecraft.util.profiling.jfr.sample.NetworkIoStatistics;
/*     */ import net.minecraft.util.profiling.jfr.sample.PacketSample;
/*     */ import net.minecraft.util.profiling.jfr.sample.ServerTickTimeSample;
/*     */ import net.minecraft.util.profiling.jfr.sample.StructureGenerationSample;
/*     */ import net.minecraft.util.profiling.jfr.sample.ThreadAllocationStatisticsSample;
/*     */ import net.minecraft.world.chunk.ChunkStatus;
/*     */ 
/*     */ 
/*     */ public class JfrJsonReport
/*     */ {
/*     */   private static final String BYTES_PER_SECOND = "bytesPerSecond";
/*     */   private static final String COUNT = "count";
/*     */   private static final String DURATION_NANOS_TOTAL = "durationNanosTotal";
/*     */   
/*     */   private static void addPacketData(PacketSample packet, JsonObject json) {
/*  45 */     json.addProperty("protocolId", packet.protocolId());
/*  46 */     json.addProperty("packetId", packet.packetId());
/*     */   }
/*     */   private static final String TOTAL_BYTES = "totalBytes"; private static final String COUNT_PER_SECOND = "countPerSecond"; final Gson gson = (new GsonBuilder()).setPrettyPrinting().setLongSerializationPolicy(LongSerializationPolicy.DEFAULT).create();
/*     */   private static void addChunkData(ChunkRegionSample chunk, JsonObject json) {
/*  50 */     json.addProperty("level", chunk.level());
/*  51 */     json.addProperty("dimension", chunk.dimension());
/*  52 */     json.addProperty("x", Integer.valueOf(chunk.x()));
/*  53 */     json.addProperty("z", Integer.valueOf(chunk.z()));
/*     */   }
/*     */   
/*     */   public String toString(JfrProfile profile) {
/*  57 */     JsonObject jsonObject = new JsonObject();
/*  58 */     jsonObject.addProperty("startedEpoch", Long.valueOf(profile.startTime().toEpochMilli()));
/*  59 */     jsonObject.addProperty("endedEpoch", Long.valueOf(profile.endTime().toEpochMilli()));
/*  60 */     jsonObject.addProperty("durationMs", Long.valueOf(profile.duration().toMillis()));
/*  61 */     Duration duration = profile.worldGenDuration();
/*  62 */     if (duration != null) {
/*  63 */       jsonObject.addProperty("worldGenDurationMs", Long.valueOf(duration.toMillis()));
/*     */     }
/*     */     
/*  66 */     jsonObject.add("heap", collectHeapSection(profile.gcHeapSummaryStatistics()));
/*  67 */     jsonObject.add("cpuPercent", collectCpuPercentSection(profile.cpuLoadSamples()));
/*  68 */     jsonObject.add("network", collectNetworkSection(profile));
/*  69 */     jsonObject.add("fileIO", collectFileIoSection(profile));
/*  70 */     jsonObject.add("serverTick", collectServerTickSection(profile.serverTickTimeSamples()));
/*  71 */     jsonObject.add("threadAllocation", collectThreadAllocationSection(profile.threadAllocationMap()));
/*  72 */     jsonObject.add("chunkGen", collectChunkGenSection(profile.getChunkGenerationSampleStatistics()));
/*  73 */     jsonObject.add("structureGen", collectStructureGenSection(profile.structureGenerationSamples()));
/*  74 */     return this.gson.toJson((JsonElement)jsonObject);
/*     */   }
/*     */   
/*     */   private JsonElement collectHeapSection(GcHeapSummarySample.Statistics statistics) {
/*  78 */     JsonObject jsonObject = new JsonObject();
/*  79 */     jsonObject.addProperty("allocationRateBytesPerSecond", Double.valueOf(statistics.allocatedBytesPerSecond()));
/*  80 */     jsonObject.addProperty("gcCount", Integer.valueOf(statistics.count()));
/*  81 */     jsonObject.addProperty("gcOverHeadPercent", Float.valueOf(statistics.getGcDurationRatio()));
/*  82 */     jsonObject.addProperty("gcTotalDurationMs", Long.valueOf(statistics.gcDuration().toMillis()));
/*  83 */     return (JsonElement)jsonObject;
/*     */   }
/*     */   
/*     */   private JsonElement collectStructureGenSection(List<StructureGenerationSample> structureGenerationSamples) {
/*  87 */     JsonObject jsonObject = new JsonObject();
/*  88 */     LongRunningSampleStatistics<StructureGenerationSample> longRunningSampleStatistics = LongRunningSampleStatistics.fromSamples(structureGenerationSamples);
/*  89 */     JsonArray jsonArray = new JsonArray();
/*  90 */     jsonObject.add("structure", (JsonElement)jsonArray);
/*  91 */     ((Map)structureGenerationSamples.stream().collect(Collectors.groupingBy(StructureGenerationSample::structureName)))
/*  92 */       .forEach((name, samples) -> {
/*     */           JsonObject jsonObject2 = new JsonObject();
/*     */ 
/*     */           
/*     */           jsonArray.add((JsonElement)jsonObject2);
/*     */ 
/*     */           
/*     */           jsonObject2.addProperty("name", name);
/*     */ 
/*     */           
/*     */           LongRunningSampleStatistics<StructureGenerationSample> longRunningSampleStatistics2 = LongRunningSampleStatistics.fromSamples(samples);
/*     */           
/*     */           jsonObject2.addProperty("count", Integer.valueOf(longRunningSampleStatistics2.count()));
/*     */           
/*     */           jsonObject2.addProperty("durationNanosTotal", Long.valueOf(longRunningSampleStatistics2.totalDuration().toNanos()));
/*     */           
/*     */           jsonObject2.addProperty("durationNanosAvg", Long.valueOf(longRunningSampleStatistics2.totalDuration().toNanos() / longRunningSampleStatistics2.count()));
/*     */           
/*     */           JsonObject jsonObject3 = (JsonObject)Util.make(new JsonObject(), ());
/*     */           
/*     */           longRunningSampleStatistics2.quantiles().forEach(());
/*     */           
/*     */           Function<StructureGenerationSample, JsonElement> function = ();
/*     */           
/*     */           jsonObject.add("fastest", function.apply((StructureGenerationSample)longRunningSampleStatistics.fastestSample()));
/*     */           
/*     */           jsonObject.add("slowest", function.apply((StructureGenerationSample)longRunningSampleStatistics.slowestSample()));
/*     */           
/*     */           jsonObject.add("secondSlowest", (longRunningSampleStatistics.secondSlowestSample() != null) ? function.apply((StructureGenerationSample)longRunningSampleStatistics.secondSlowestSample()) : (JsonElement)JsonNull.INSTANCE);
/*     */         });
/*     */     
/* 123 */     return (JsonElement)jsonObject;
/*     */   }
/*     */   
/*     */   private JsonElement collectChunkGenSection(List<Pair<ChunkStatus, LongRunningSampleStatistics<ChunkGenerationSample>>> statistics) {
/* 127 */     JsonObject jsonObject = new JsonObject();
/*     */     
/* 129 */     jsonObject.addProperty("durationNanosTotal", Double.valueOf(statistics.stream().mapToDouble(pair -> ((LongRunningSampleStatistics)pair.getSecond()).totalDuration().toNanos()).sum()));
/*     */     
/* 131 */     JsonArray jsonArray = (JsonArray)Util.make(new JsonArray(), json -> jsonObject.add("status", (JsonElement)json));
/*     */     
/* 133 */     for (Pair<ChunkStatus, LongRunningSampleStatistics<ChunkGenerationSample>> pair : statistics) {
/* 134 */       LongRunningSampleStatistics<ChunkGenerationSample> longRunningSampleStatistics = (LongRunningSampleStatistics<ChunkGenerationSample>)pair.getSecond();
/* 135 */       Objects.requireNonNull(jsonArray); JsonObject jsonObject2 = (JsonObject)Util.make(new JsonObject(), jsonArray::add);
/* 136 */       jsonObject2.addProperty("state", ((ChunkStatus)pair.getFirst()).toString());
/* 137 */       jsonObject2.addProperty("count", Integer.valueOf(longRunningSampleStatistics.count()));
/* 138 */       jsonObject2.addProperty("durationNanosTotal", Long.valueOf(longRunningSampleStatistics.totalDuration().toNanos()));
/* 139 */       jsonObject2.addProperty("durationNanosAvg", Long.valueOf(longRunningSampleStatistics.totalDuration().toNanos() / longRunningSampleStatistics.count()));
/* 140 */       JsonObject jsonObject3 = (JsonObject)Util.make(new JsonObject(), json -> jsonObject.add("durationNanosPercentiles", (JsonElement)json));
/* 141 */       longRunningSampleStatistics.quantiles().forEach((quantile, value) -> jsonObject.addProperty("p" + quantile, value));
/* 142 */       Function<ChunkGenerationSample, JsonElement> function = sample -> {
/*     */           JsonObject jsonObject = new JsonObject();
/*     */           jsonObject.addProperty("durationNanos", Long.valueOf(sample.duration().toNanos()));
/*     */           jsonObject.addProperty("level", sample.worldKey());
/*     */           jsonObject.addProperty("chunkPosX", Integer.valueOf((sample.chunkPos()).x));
/*     */           jsonObject.addProperty("chunkPosZ", Integer.valueOf((sample.chunkPos()).z));
/*     */           jsonObject.addProperty("worldPosX", Integer.valueOf(sample.centerPos().x()));
/*     */           jsonObject.addProperty("worldPosZ", Integer.valueOf(sample.centerPos().z()));
/*     */           return (JsonElement)jsonObject;
/*     */         };
/* 152 */       jsonObject2.add("fastest", function.apply((ChunkGenerationSample)longRunningSampleStatistics.fastestSample()));
/* 153 */       jsonObject2.add("slowest", function.apply((ChunkGenerationSample)longRunningSampleStatistics.slowestSample()));
/* 154 */       jsonObject2.add("secondSlowest", (longRunningSampleStatistics.secondSlowestSample() != null) ? 
/*     */ 
/*     */           
/* 157 */           function.apply((ChunkGenerationSample)longRunningSampleStatistics.secondSlowestSample()) : 
/* 158 */           (JsonElement)JsonNull.INSTANCE);
/*     */     } 
/*     */ 
/*     */     
/* 162 */     return (JsonElement)jsonObject;
/*     */   }
/*     */   
/*     */   private JsonElement collectThreadAllocationSection(ThreadAllocationStatisticsSample.AllocationMap statistics) {
/* 166 */     JsonArray jsonArray = new JsonArray();
/* 167 */     statistics.allocations().forEach((threadName, allocation) -> jsonArray.add((JsonElement)Util.make(new JsonObject(), ())));
/*     */ 
/*     */ 
/*     */     
/* 171 */     return (JsonElement)jsonArray;
/*     */   }
/*     */   
/*     */   private JsonElement collectServerTickSection(List<ServerTickTimeSample> samples) {
/* 175 */     if (samples.isEmpty()) {
/* 176 */       return (JsonElement)JsonNull.INSTANCE;
/*     */     }
/* 178 */     JsonObject jsonObject = new JsonObject();
/* 179 */     double[] ds = samples.stream().mapToDouble(sample -> sample.averageTickMs().toNanos() / 1000000.0D).toArray();
/* 180 */     DoubleSummaryStatistics doubleSummaryStatistics = DoubleStream.of(ds).summaryStatistics();
/* 181 */     jsonObject.addProperty("minMs", Double.valueOf(doubleSummaryStatistics.getMin()));
/* 182 */     jsonObject.addProperty("averageMs", Double.valueOf(doubleSummaryStatistics.getAverage()));
/* 183 */     jsonObject.addProperty("maxMs", Double.valueOf(doubleSummaryStatistics.getMax()));
/* 184 */     Map<Integer, Double> map = Quantiles.create(ds);
/* 185 */     map.forEach((quantile, value) -> jsonObject.addProperty("p" + quantile, value));
/* 186 */     return (JsonElement)jsonObject;
/*     */   }
/*     */ 
/*     */   
/*     */   private JsonElement collectFileIoSection(JfrProfile profile) {
/* 191 */     JsonObject jsonObject = new JsonObject();
/* 192 */     jsonObject.add("write", collectFileIoSection(profile.fileWriteStatistics()));
/* 193 */     jsonObject.add("read", collectFileIoSection(profile.fileReadStatistics()));
/* 194 */     jsonObject.add("chunksRead", collectPacketSection(profile.readChunks(), JfrJsonReport::addChunkData));
/* 195 */     jsonObject.add("chunksWritten", collectPacketSection(profile.writtenChunks(), JfrJsonReport::addChunkData));
/* 196 */     return (JsonElement)jsonObject;
/*     */   }
/*     */   
/*     */   private JsonElement collectFileIoSection(FileIoSample.Statistics statistics) {
/* 200 */     JsonObject jsonObject = new JsonObject();
/* 201 */     jsonObject.addProperty("totalBytes", Long.valueOf(statistics.totalBytes()));
/* 202 */     jsonObject.addProperty("count", Long.valueOf(statistics.count()));
/* 203 */     jsonObject.addProperty("bytesPerSecond", Double.valueOf(statistics.bytesPerSecond()));
/* 204 */     jsonObject.addProperty("countPerSecond", Double.valueOf(statistics.countPerSecond()));
/* 205 */     JsonArray jsonArray = new JsonArray();
/* 206 */     jsonObject.add("topContributors", (JsonElement)jsonArray);
/* 207 */     statistics.topContributors().forEach(pair -> {
/*     */           JsonObject jsonObject = new JsonObject();
/*     */           jsonArray.add((JsonElement)jsonObject);
/*     */           jsonObject.addProperty("path", (String)pair.getFirst());
/*     */           jsonObject.addProperty("totalBytes", (Number)pair.getSecond());
/*     */         });
/* 213 */     return (JsonElement)jsonObject;
/*     */   }
/*     */   
/*     */   private JsonElement collectNetworkSection(JfrProfile profile) {
/* 217 */     JsonObject jsonObject = new JsonObject();
/* 218 */     jsonObject.add("sent", collectPacketSection(profile.packetSentStatistics(), JfrJsonReport::addPacketData));
/* 219 */     jsonObject.add("received", collectPacketSection(profile.packetReadStatistics(), JfrJsonReport::addPacketData));
/* 220 */     return (JsonElement)jsonObject;
/*     */   }
/*     */   
/*     */   private <T> JsonElement collectPacketSection(NetworkIoStatistics<T> statistics, BiConsumer<T, JsonObject> callback) {
/* 224 */     JsonObject jsonObject = new JsonObject();
/* 225 */     jsonObject.addProperty("totalBytes", Long.valueOf(statistics.getTotalSize()));
/* 226 */     jsonObject.addProperty("count", Long.valueOf(statistics.getTotalCount()));
/* 227 */     jsonObject.addProperty("bytesPerSecond", Double.valueOf(statistics.getBytesPerSecond()));
/* 228 */     jsonObject.addProperty("countPerSecond", Double.valueOf(statistics.getCountPerSecond()));
/* 229 */     JsonArray jsonArray = new JsonArray();
/* 230 */     jsonObject.add("topContributors", (JsonElement)jsonArray);
/* 231 */     statistics.getTopContributors().forEach(topContributor -> {
/*     */           JsonObject jsonObject = new JsonObject();
/*     */           jsonArray.add((JsonElement)jsonObject);
/*     */           T object = (T)topContributor.getFirst();
/*     */           NetworkIoStatistics.PacketStatistics packetStatistics = (NetworkIoStatistics.PacketStatistics)topContributor.getSecond();
/*     */           biConsumer.accept(object, jsonObject);
/*     */           jsonObject.addProperty("totalBytes", Long.valueOf(packetStatistics.totalSize()));
/*     */           jsonObject.addProperty("count", Long.valueOf(packetStatistics.totalCount()));
/*     */           jsonObject.addProperty("averageSize", Float.valueOf(packetStatistics.getAverageSize()));
/*     */         });
/* 241 */     return (JsonElement)jsonObject;
/*     */   }
/*     */   
/*     */   private JsonElement collectCpuPercentSection(List<CpuLoadSample> samples) {
/* 245 */     JsonObject jsonObject = new JsonObject();
/* 246 */     BiFunction<List<CpuLoadSample>, ToDoubleFunction<CpuLoadSample>, JsonObject> biFunction = (samplesx, valueGetter) -> {
/*     */         JsonObject jsonObject = new JsonObject();
/*     */         DoubleSummaryStatistics doubleSummaryStatistics = samplesx.stream().mapToDouble(valueGetter).summaryStatistics();
/*     */         jsonObject.addProperty("min", Double.valueOf(doubleSummaryStatistics.getMin()));
/*     */         jsonObject.addProperty("average", Double.valueOf(doubleSummaryStatistics.getAverage()));
/*     */         jsonObject.addProperty("max", Double.valueOf(doubleSummaryStatistics.getMax()));
/*     */         return jsonObject;
/*     */       };
/* 254 */     jsonObject.add("jvm", (JsonElement)biFunction.apply(samples, CpuLoadSample::jvm));
/* 255 */     jsonObject.add("userJvm", (JsonElement)biFunction.apply(samples, CpuLoadSample::userJvm));
/* 256 */     jsonObject.add("system", (JsonElement)biFunction.apply(samples, CpuLoadSample::system));
/* 257 */     return (JsonElement)jsonObject;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\JfrJsonReport.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */