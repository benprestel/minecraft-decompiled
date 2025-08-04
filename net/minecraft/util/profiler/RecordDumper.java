/*     */ package net.minecraft.util.profiler;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.IOException;
/*     */ import java.io.UncheckedIOException;
/*     */ import java.io.Writer;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.Paths;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.time.ZoneId;
/*     */ import java.time.format.DateTimeFormatter;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.util.CsvWriter;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import org.apache.commons.io.IOUtils;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ public class RecordDumper
/*     */ {
/*     */   public static final Path DEBUG_PROFILING_DIRECTORY = Paths.get("debug/profiling", new String[0]);
/*     */   public static final String METRICS_DIRECTORY = "metrics";
/*     */   public static final String DEVIATIONS_DIRECTORY = "deviations";
/*     */   
/*     */   public RecordDumper(String type) {
/*  34 */     this.type = type;
/*     */   }
/*     */   public static final String FILE_NAME = "profiling.txt"; private static final Logger LOGGER = LogUtils.getLogger(); private final String type;
/*     */   public Path createDump(Set<Sampler> samplers, Map<Sampler, List<Deviation>> deviations, ProfileResult result) {
/*     */     try {
/*  39 */       Files.createDirectories(DEBUG_PROFILING_DIRECTORY, (FileAttribute<?>[])new FileAttribute[0]);
/*  40 */     } catch (IOException iOException) {
/*  41 */       throw new UncheckedIOException(iOException);
/*     */     } 
/*     */     
/*     */     try {
/*  45 */       Path path = Files.createTempDirectory("minecraft-profiling", (FileAttribute<?>[])new FileAttribute[0]);
/*  46 */       path.toFile().deleteOnExit();
/*  47 */       Files.createDirectories(DEBUG_PROFILING_DIRECTORY, (FileAttribute<?>[])new FileAttribute[0]);
/*  48 */       Path path2 = path.resolve(this.type);
/*  49 */       Path path3 = path2.resolve("metrics");
/*  50 */       writeSamplers(samplers, path3);
/*  51 */       if (!deviations.isEmpty()) {
/*  52 */         writeDeviations(deviations, path2.resolve("deviations"));
/*     */       }
/*     */       
/*  55 */       save(result, path2);
/*  56 */       return path;
/*  57 */     } catch (IOException iOException) {
/*  58 */       throw new UncheckedIOException(iOException);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void writeSamplers(Set<Sampler> samplers, Path directory) {
/*  63 */     if (samplers.isEmpty()) {
/*  64 */       throw new IllegalArgumentException("Expected at least one sampler to persist");
/*     */     }
/*  66 */     Map<SampleType, List<Sampler>> map = (Map<SampleType, List<Sampler>>)samplers.stream().collect(Collectors.groupingBy(Sampler::getType));
/*  67 */     map.forEach((type, sampler) -> writeSamplersInType(type, sampler, path));
/*     */   }
/*     */ 
/*     */   
/*     */   private void writeSamplersInType(SampleType type, List<Sampler> samplers, Path directory) {
/*  72 */     Path path = directory.resolve(Util.replaceInvalidChars(type.getName(), Identifier::isPathCharacterValid) + ".csv");
/*  73 */     Writer writer = null;
/*     */     
/*     */     try {
/*  76 */       Files.createDirectories(path.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
/*  77 */       writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8, new java.nio.file.OpenOption[0]);
/*  78 */       CsvWriter.Header header = CsvWriter.makeHeader();
/*  79 */       header.addColumn("@tick");
/*     */       
/*  81 */       for (Sampler sampler : samplers) {
/*  82 */         header.addColumn(sampler.getName());
/*     */       }
/*     */       
/*  85 */       CsvWriter csvWriter = header.startBody(writer);
/*  86 */       List<Sampler.Data> list = (List<Sampler.Data>)samplers.stream().map(Sampler::collectData).collect(Collectors.toList());
/*  87 */       int i = list.stream().mapToInt(Sampler.Data::getStartTick).summaryStatistics().getMin();
/*  88 */       int j = list.stream().mapToInt(Sampler.Data::getEndTick).summaryStatistics().getMax();
/*     */       
/*  90 */       for (int k = i; k <= j; k++) {
/*  91 */         int l = k;
/*  92 */         Stream<String> stream = list.stream().map(data -> String.valueOf(data.getValue(i)));
/*  93 */         Object[] objects = Stream.<String>concat(Stream.of(String.valueOf(k)), stream).toArray(i -> new String[i]);
/*  94 */         csvWriter.printRow(objects);
/*     */       } 
/*     */       
/*  97 */       LOGGER.info("Flushed metrics to {}", path);
/*  98 */     } catch (Exception exception) {
/*  99 */       LOGGER.error("Could not save profiler results to {}", path, exception);
/*     */     } finally {
/* 101 */       IOUtils.closeQuietly(writer);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void writeDeviations(Map<Sampler, List<Deviation>> deviations, Path deviationsDirectory) {
/* 106 */     DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH.mm.ss.SSS", Locale.UK).withZone(ZoneId.systemDefault());
/* 107 */     deviations.forEach((sampler, sampleDeviations) -> sampleDeviations.forEach(()));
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
/*     */   private void save(ProfileResult result, Path directory) {
/* 120 */     result.save(directory.resolve("profiling.txt"));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\RecordDumper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */