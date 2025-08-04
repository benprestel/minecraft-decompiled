/*     */ package net.minecraft.util;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.nio.file.FileStore;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.InvalidPathException;
/*     */ import java.nio.file.Path;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Collector;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.SharedConstants;
/*     */ import org.slf4j.Logger;
/*     */ import oshi.SystemInfo;
/*     */ import oshi.hardware.CentralProcessor;
/*     */ import oshi.hardware.GlobalMemory;
/*     */ import oshi.hardware.GraphicsCard;
/*     */ import oshi.hardware.HardwareAbstractionLayer;
/*     */ import oshi.hardware.PhysicalMemory;
/*     */ import oshi.hardware.VirtualMemory;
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
/*     */ public class SystemDetails
/*     */ {
/*     */   public static final long MEBI = 1048576L;
/*     */   private static final long GIGA = 1000000000L;
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final String OPERATING_SYSTEM = System.getProperty("os.name") + " (" + System.getProperty("os.name") + ") version " + System.getProperty("os.arch");
/*     */   private static final String JAVA_VERSION = System.getProperty("java.version") + ", " + System.getProperty("java.version");
/*     */   private static final String JVM_VERSION = System.getProperty("java.vm.name") + " (" + System.getProperty("java.vm.name") + "), " + System.getProperty("java.vm.info");
/*     */   private final Map<String, String> sections;
/*     */   
/*     */   public SystemDetails() {
/*  48 */     this.sections = Maps.newLinkedHashMap(); addSection("Minecraft Version", SharedConstants.getGameVersion().name());
/*  49 */     addSection("Minecraft Version ID", SharedConstants.getGameVersion().id());
/*  50 */     addSection("Operating System", OPERATING_SYSTEM);
/*  51 */     addSection("Java Version", JAVA_VERSION);
/*  52 */     addSection("Java VM Version", JVM_VERSION);
/*  53 */     addSection("Memory", () -> {
/*     */           Runtime runtime = Runtime.getRuntime();
/*     */           long l = runtime.maxMemory();
/*     */           long m = runtime.totalMemory();
/*     */           long n = runtime.freeMemory();
/*     */           long o = l / 1048576L;
/*     */           long p = m / 1048576L;
/*     */           long q = n / 1048576L;
/*     */           return "" + n + " bytes (" + n + " MiB) / " + q + " bytes (" + m + " MiB) up to " + p + " bytes (" + l + " MiB)";
/*     */         });
/*  63 */     addSection("CPUs", () -> String.valueOf(Runtime.getRuntime().availableProcessors()));
/*  64 */     tryAddGroup("hardware", () -> addHardwareGroup(new SystemInfo()));
/*  65 */     addSection("JVM Flags", () -> {
/*     */           List<String> list = Util.getJVMFlags().collect((Collector)Collectors.toList());
/*     */           return String.format(Locale.ROOT, "%d total; %s", new Object[] { Integer.valueOf(list.size()), String.join(" ", (Iterable)list) });
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addSection(String name, String value) {
/*  75 */     this.sections.put(name, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addSection(String name, Supplier<String> valueSupplier) {
/*     */     try {
/*  85 */       addSection(name, valueSupplier.get());
/*  86 */     } catch (Exception exception) {
/*  87 */       LOGGER.warn("Failed to get system info for {}", name, exception);
/*  88 */       addSection(name, "ERR");
/*     */     } 
/*     */   }
/*     */   
/*     */   private void addHardwareGroup(SystemInfo systemInfo) {
/*  93 */     HardwareAbstractionLayer hardwareAbstractionLayer = systemInfo.getHardware();
/*  94 */     tryAddGroup("processor", () -> addProcessorGroup(hardwareAbstractionLayer.getProcessor()));
/*  95 */     tryAddGroup("graphics", () -> addGraphicsCardGroup(hardwareAbstractionLayer.getGraphicsCards()));
/*  96 */     tryAddGroup("memory", () -> addGlobalMemoryGroup(hardwareAbstractionLayer.getMemory()));
/*  97 */     tryAddGroup("storage", this::addStorageGroup);
/*     */   }
/*     */   
/*     */   private void tryAddGroup(String name, Runnable adder) {
/*     */     try {
/* 102 */       adder.run();
/* 103 */     } catch (Throwable throwable) {
/* 104 */       LOGGER.warn("Failed retrieving info for group {}", name, throwable);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static float toMebibytes(long bytes) {
/* 109 */     return (float)bytes / 1048576.0F;
/*     */   }
/*     */   
/*     */   private void addPhysicalMemoryGroup(List<PhysicalMemory> memories) {
/* 113 */     int i = 0;
/*     */     
/* 115 */     for (PhysicalMemory physicalMemory : memories) {
/* 116 */       String string = String.format(Locale.ROOT, "Memory slot #%d ", new Object[] { Integer.valueOf(i++) });
/* 117 */       addSection(string + "capacity (MiB)", () -> String.format(Locale.ROOT, "%.2f", new Object[] { Float.valueOf(toMebibytes(physicalMemory.getCapacity())) }));
/* 118 */       addSection(string + "clockSpeed (GHz)", () -> String.format(Locale.ROOT, "%.2f", new Object[] { Float.valueOf((float)physicalMemory.getClockSpeed() / 1.0E9F) }));
/* 119 */       Objects.requireNonNull(physicalMemory); addSection(string + "type", physicalMemory::getMemoryType);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void addVirtualMemoryGroup(VirtualMemory virtualMemory) {
/* 124 */     addSection("Virtual memory max (MiB)", () -> String.format(Locale.ROOT, "%.2f", new Object[] { Float.valueOf(toMebibytes(virtualMemory.getVirtualMax())) }));
/* 125 */     addSection("Virtual memory used (MiB)", () -> String.format(Locale.ROOT, "%.2f", new Object[] { Float.valueOf(toMebibytes(virtualMemory.getVirtualInUse())) }));
/* 126 */     addSection("Swap memory total (MiB)", () -> String.format(Locale.ROOT, "%.2f", new Object[] { Float.valueOf(toMebibytes(virtualMemory.getSwapTotal())) }));
/* 127 */     addSection("Swap memory used (MiB)", () -> String.format(Locale.ROOT, "%.2f", new Object[] { Float.valueOf(toMebibytes(virtualMemory.getSwapUsed())) }));
/*     */   }
/*     */   
/*     */   private void addGlobalMemoryGroup(GlobalMemory globalMemory) {
/* 131 */     tryAddGroup("physical memory", () -> addPhysicalMemoryGroup(globalMemory.getPhysicalMemory()));
/* 132 */     tryAddGroup("virtual memory", () -> addVirtualMemoryGroup(globalMemory.getVirtualMemory()));
/*     */   }
/*     */   
/*     */   private void addGraphicsCardGroup(List<GraphicsCard> graphicsCards) {
/* 136 */     int i = 0;
/*     */     
/* 138 */     for (GraphicsCard graphicsCard : graphicsCards) {
/* 139 */       String string = String.format(Locale.ROOT, "Graphics card #%d ", new Object[] { Integer.valueOf(i++) });
/* 140 */       Objects.requireNonNull(graphicsCard); addSection(string + "name", graphicsCard::getName);
/* 141 */       Objects.requireNonNull(graphicsCard); addSection(string + "vendor", graphicsCard::getVendor);
/* 142 */       addSection(string + "VRAM (MiB)", () -> String.format(Locale.ROOT, "%.2f", new Object[] { Float.valueOf(toMebibytes(graphicsCard.getVRam())) }));
/* 143 */       Objects.requireNonNull(graphicsCard); addSection(string + "deviceId", graphicsCard::getDeviceId);
/* 144 */       Objects.requireNonNull(graphicsCard); addSection(string + "versionInfo", graphicsCard::getVersionInfo);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void addProcessorGroup(CentralProcessor centralProcessor) {
/* 149 */     CentralProcessor.ProcessorIdentifier processorIdentifier = centralProcessor.getProcessorIdentifier();
/* 150 */     Objects.requireNonNull(processorIdentifier); addSection("Processor Vendor", processorIdentifier::getVendor);
/* 151 */     Objects.requireNonNull(processorIdentifier); addSection("Processor Name", processorIdentifier::getName);
/* 152 */     Objects.requireNonNull(processorIdentifier); addSection("Identifier", processorIdentifier::getIdentifier);
/* 153 */     Objects.requireNonNull(processorIdentifier); addSection("Microarchitecture", processorIdentifier::getMicroarchitecture);
/* 154 */     addSection("Frequency (GHz)", () -> String.format(Locale.ROOT, "%.2f", new Object[] { Float.valueOf((float)processorIdentifier.getVendorFreq() / 1.0E9F) }));
/* 155 */     addSection("Number of physical packages", () -> String.valueOf(centralProcessor.getPhysicalPackageCount()));
/* 156 */     addSection("Number of physical CPUs", () -> String.valueOf(centralProcessor.getPhysicalProcessorCount()));
/* 157 */     addSection("Number of logical CPUs", () -> String.valueOf(centralProcessor.getLogicalProcessorCount()));
/*     */   }
/*     */   
/*     */   private void addStorageGroup() {
/* 161 */     addStorageSection("jna.tmpdir");
/* 162 */     addStorageSection("org.lwjgl.system.SharedLibraryExtractPath");
/* 163 */     addStorageSection("io.netty.native.workdir");
/* 164 */     addStorageSection("java.io.tmpdir");
/* 165 */     addStorageSection("workdir", () -> "");
/*     */   }
/*     */   
/*     */   private void addStorageSection(String property) {
/* 169 */     addStorageSection(property, () -> System.getProperty(string));
/*     */   }
/*     */   
/*     */   private void addStorageSection(String name, Supplier<String> pathSupplier) {
/* 173 */     String string = "Space in storage for " + name + " (MiB)";
/*     */     
/*     */     try {
/* 176 */       String string2 = pathSupplier.get();
/* 177 */       if (string2 == null) {
/* 178 */         addSection(string, "<path not set>");
/*     */         
/*     */         return;
/*     */       } 
/* 182 */       FileStore fileStore = Files.getFileStore(Path.of(string2, new String[0]));
/* 183 */       addSection(string, String.format(Locale.ROOT, "available: %.2f, total: %.2f", new Object[] { Float.valueOf(toMebibytes(fileStore.getUsableSpace())), Float.valueOf(toMebibytes(fileStore.getTotalSpace())) }));
/*     */     
/*     */     }
/* 186 */     catch (InvalidPathException invalidPathException) {
/* 187 */       LOGGER.warn("{} is not a path", name, invalidPathException);
/* 188 */       addSection(string, "<invalid path>");
/* 189 */     } catch (Exception exception) {
/* 190 */       LOGGER.warn("Failed retrieving storage space for {}", name, exception);
/* 191 */       addSection(string, "ERR");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void writeTo(StringBuilder stringBuilder) {
/* 200 */     stringBuilder.append("-- ").append("System Details").append(" --\n");
/* 201 */     stringBuilder.append("Details:");
/* 202 */     this.sections.forEach((name, value) -> {
/*     */           stringBuilder.append("\n\t");
/*     */           stringBuilder.append(name);
/*     */           stringBuilder.append(": ");
/*     */           stringBuilder.append(value);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String collect() {
/* 217 */     return this.sections.entrySet().stream()
/*     */ 
/*     */       
/* 220 */       .map(entry -> (String)entry.getKey() + ": " + (String)entry.getKey())
/* 221 */       .collect(Collectors.joining(System.lineSeparator()));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\SystemDetails.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */