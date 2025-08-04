/*     */ package net.minecraft.test;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.Paths;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.stream.Stream;
/*     */ import joptsimple.OptionParser;
/*     */ import joptsimple.OptionSet;
/*     */ import joptsimple.OptionSpec;
/*     */ import net.minecraft.Bootstrap;
/*     */ import net.minecraft.resource.ResourcePackManager;
/*     */ import net.minecraft.resource.VanillaDataPackProvider;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.annotation.UsesSystemOut;
/*     */ import net.minecraft.world.level.storage.LevelStorage;
/*     */ import org.apache.commons.io.FileUtils;
/*     */ import org.slf4j.Logger;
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
/*     */ public class TestBootstrap
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final String DEFAULT_UNIVERSE = "gametestserver";
/*     */   private static final String DEFAULT_WORLD = "gametestworld";
/*     */   private static final OptionParser PARSER = new OptionParser();
/*     */   private static final OptionSpec<String> UNIVERSE = (OptionSpec<String>)PARSER.accepts("universe", "The path to where the test server world will be created. Any existing folder will be replaced.").withRequiredArg().defaultsTo("gametestserver", (Object[])new String[0]);
/*     */   private static final OptionSpec<File> REPORT = (OptionSpec<File>)PARSER.accepts("report", "Exports results in a junit-like XML report at the given path.").withRequiredArg().ofType(File.class);
/*     */   private static final OptionSpec<String> TESTS = (OptionSpec<String>)PARSER.accepts("tests", "Which test(s) to run (namespaced ID selector using wildcards). Empty means run all.").withRequiredArg();
/*     */   private static final OptionSpec<Boolean> VERIFY = (OptionSpec<Boolean>)PARSER.accepts("verify", "Runs the tests specified with `test` or `testNamespace` 100 times for each 90 degree rotation step").withRequiredArg().ofType(Boolean.class).defaultsTo(Boolean.valueOf(false), (Object[])new Boolean[0]);
/*     */   private static final OptionSpec<String> PACKS = (OptionSpec<String>)PARSER.accepts("packs", "A folder of datapacks to include in the world").withRequiredArg();
/*     */   private static final OptionSpec<Void> HELP = (OptionSpec<Void>)PARSER.accepts("help").forHelp();
/*     */   
/*     */   @UsesSystemOut(reason = "Using System.err due to no bootstrap")
/*     */   public static void run(String[] args, Consumer<String> universeCallback) throws Exception {
/*  54 */     PARSER.allowsUnrecognizedOptions();
/*  55 */     OptionSet optionSet = PARSER.parse(args);
/*  56 */     if (optionSet.has(HELP)) {
/*  57 */       PARSER.printHelpOn(System.err); return;
/*     */     } 
/*  59 */     if (((Boolean)optionSet.valueOf(VERIFY)).booleanValue() && !optionSet.has(TESTS)) {
/*  60 */       LOGGER.error("Please specify a test selection to run the verify option. For example: --verify --tests example:test_something_*");
/*  61 */       System.exit(-1);
/*     */     } 
/*     */     
/*  64 */     LOGGER.info("Running GameTestMain with cwd '{}', universe path '{}'", System.getProperty("user.dir"), optionSet.valueOf(UNIVERSE));
/*  65 */     if (optionSet.has(REPORT)) {
/*  66 */       TestFailureLogger.setCompletionListener(new XmlReportingTestCompletionListener((File)REPORT.value(optionSet)));
/*     */     }
/*     */     
/*  69 */     Bootstrap.initialize();
/*  70 */     Util.startTimerHack();
/*  71 */     String string = (String)optionSet.valueOf(UNIVERSE);
/*  72 */     empty(string);
/*  73 */     universeCallback.accept(string);
/*  74 */     if (optionSet.has(PACKS)) {
/*  75 */       String string2 = (String)optionSet.valueOf(PACKS);
/*  76 */       copyPacks(string, string2);
/*     */     } 
/*     */     
/*  79 */     LevelStorage.Session session = LevelStorage.create(Paths.get(string, new String[0])).createSessionWithoutSymlinkCheck("gametestworld");
/*  80 */     ResourcePackManager resourcePackManager = VanillaDataPackProvider.createManager(session);
/*  81 */     MinecraftServer.startServer(thread -> {
/*     */           TestServer testServer = TestServer.create(thread, session, resourcePackManager, get(optionSet, TESTS), optionSet.has(VERIFY));
/*     */           TestManager.INSTANCE.startTicking();
/*     */           return testServer;
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   private static Optional<String> get(OptionSet options, OptionSpec<String> option) {
/*  90 */     return options.has(option) ? Optional.<String>of((String)options.valueOf(option)) : Optional.<String>empty();
/*     */   }
/*     */   
/*     */   private static void empty(String path) throws IOException {
/*  94 */     Path path2 = Paths.get(path, new String[0]);
/*  95 */     if (Files.exists(path2, new java.nio.file.LinkOption[0])) {
/*  96 */       FileUtils.deleteDirectory(path2.toFile());
/*     */     }
/*     */     
/*  99 */     Files.createDirectories(path2, (FileAttribute<?>[])new FileAttribute[0]);
/*     */   }
/*     */   
/*     */   private static void copyPacks(String universe, String packDir) throws IOException {
/* 103 */     Path path = Paths.get(universe, new String[0]).resolve("gametestworld").resolve("datapacks");
/* 104 */     if (!Files.exists(path, new java.nio.file.LinkOption[0])) {
/* 105 */       Files.createDirectories(path, (FileAttribute<?>[])new FileAttribute[0]);
/*     */     }
/*     */     
/* 108 */     Path path2 = Paths.get(packDir, new String[0]);
/* 109 */     if (Files.exists(path2, new java.nio.file.LinkOption[0])) {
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
/* 125 */       Stream<Path> stream = Files.list(path2); try {
/*     */         for (Path path3 : stream.toList()) {
/*     */           Path path4 = path.resolve(path3.getFileName()); if (Files.isDirectory(path3, new java.nio.file.LinkOption[0])) {
/*     */             if (Files.isRegularFile(path3.resolve("pack.mcmeta"), new java.nio.file.LinkOption[0])) {
/*     */               FileUtils.copyDirectory(path3.toFile(), path4.toFile()); LOGGER.info("Included folder pack {}", path3.getFileName());
/*     */             }  continue;
/*     */           } 
/*     */           if (path3.toString().endsWith(".zip")) {
/*     */             Files.copy(path3, path4, new java.nio.file.CopyOption[0]);
/*     */             LOGGER.info("Included zip pack {}", path3.getFileName());
/*     */           } 
/*     */         } 
/* 137 */         if (stream != null) stream.close(); 
/*     */       } catch (Throwable throwable) {
/*     */         if (stream != null)
/*     */           try {
/*     */             stream.close();
/*     */           } catch (Throwable throwable1) {
/*     */             throwable.addSuppressed(throwable1);
/*     */           }  
/*     */         throw throwable;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestBootstrap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */