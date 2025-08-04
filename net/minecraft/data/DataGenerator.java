/*    */ package net.minecraft.data;
/*    */ 
/*    */ import com.google.common.base.Stopwatch;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.io.IOException;
/*    */ import java.nio.file.Path;
/*    */ import java.util.HashSet;
/*    */ import java.util.LinkedHashMap;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import java.util.Set;
/*    */ import java.util.concurrent.TimeUnit;
/*    */ import net.minecraft.Bootstrap;
/*    */ import net.minecraft.GameVersion;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DataGenerator
/*    */ {
/*    */   public DataGenerator(Path outputPath, GameVersion gameVersion, boolean ignoreCache) {
/* 26 */     this.providerNames = new HashSet<>(); this.runningProviders = new LinkedHashMap<>(); this.outputPath = outputPath;
/* 27 */     this.output = new DataOutput(this.outputPath);
/* 28 */     this.gameVersion = gameVersion;
/* 29 */     this.ignoreCache = ignoreCache;
/*    */   }
/*    */   
/*    */   public void run() throws IOException {
/* 33 */     DataCache dataCache = new DataCache(this.outputPath, this.providerNames, this.gameVersion);
/* 34 */     Stopwatch stopwatch = Stopwatch.createStarted();
/* 35 */     Stopwatch stopwatch2 = Stopwatch.createUnstarted();
/* 36 */     this.runningProviders.forEach((name, provider) -> {
/*    */           if (!this.ignoreCache && !dataCache.isVersionDifferent(name)) {
/*    */             LOGGER.debug("Generator {} already run for version {}", name, this.gameVersion.name()); return;
/*    */           } 
/*    */           LOGGER.info("Starting provider: {}", name);
/*    */           stopwatch.start();
/*    */           Objects.requireNonNull(provider);
/*    */           dataCache.store(dataCache.run(name, provider::run).join());
/*    */           stopwatch.stop();
/*    */           LOGGER.info("{} finished after {} ms", name, Long.valueOf(stopwatch.elapsed(TimeUnit.MILLISECONDS)));
/*    */           stopwatch.reset();
/*    */         });
/* 48 */     LOGGER.info("All providers took: {} ms", Long.valueOf(stopwatch.elapsed(TimeUnit.MILLISECONDS)));
/* 49 */     dataCache.write();
/*    */   }
/*    */   
/*    */   public Pack createVanillaPack(boolean shouldRun) {
/* 53 */     return new Pack(this, shouldRun, "vanilla", this.output);
/*    */   }
/*    */   
/*    */   public Pack createVanillaSubPack(boolean shouldRun, String packName) {
/* 57 */     Path path = this.output.resolvePath(DataOutput.OutputType.DATA_PACK).resolve("minecraft").resolve("datapacks").resolve(packName);
/* 58 */     return new Pack(this, shouldRun, packName, new DataOutput(path));
/*    */   }
/*    */ 
/*    */   
/* 62 */   private static final Logger LOGGER = LogUtils.getLogger(); private final Path outputPath; private final DataOutput output; final Set<String> providerNames; static { Bootstrap.initialize(); }
/*    */   
/*    */   final Map<String, DataProvider> runningProviders; private final GameVersion gameVersion; private final boolean ignoreCache;
/*    */   
/*    */   public class Pack { private final boolean shouldRun;
/*    */     private final String packName;
/*    */     private final DataOutput output;
/*    */     
/*    */     Pack(DataGenerator dataGenerator, boolean shouldRun, String name, DataOutput output) {
/* 71 */       this.shouldRun = shouldRun;
/* 72 */       this.packName = name;
/* 73 */       this.output = output;
/*    */     }
/*    */     
/*    */     public <T extends DataProvider> T addProvider(DataProvider.Factory<T> factory) {
/* 77 */       T dataProvider = factory.create(this.output);
/* 78 */       String string = this.packName + "/" + this.packName;
/* 79 */       if (!this.field_40827.providerNames.add(string)) {
/* 80 */         throw new IllegalStateException("Duplicate provider: " + string);
/*    */       }
/* 82 */       if (this.shouldRun) {
/* 83 */         this.field_40827.runningProviders.put(string, (DataProvider)dataProvider);
/*    */       }
/*    */       
/* 86 */       return dataProvider;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\DataGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */