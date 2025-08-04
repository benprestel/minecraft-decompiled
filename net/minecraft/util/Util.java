/*      */ package net.minecraft.util;
/*      */ 
/*      */ import com.google.common.base.Function;
/*      */ import com.google.common.base.Ticker;
/*      */ import com.google.common.collect.ImmutableList;
/*      */ import com.google.common.collect.ImmutableMap;
/*      */ import com.google.common.collect.Iterators;
/*      */ import com.google.common.collect.Lists;
/*      */ import com.google.common.collect.Maps;
/*      */ import com.google.common.util.concurrent.ListeningExecutorService;
/*      */ import com.google.common.util.concurrent.MoreExecutors;
/*      */ import com.mojang.datafixers.DSL;
/*      */ import com.mojang.datafixers.DataFixUtils;
/*      */ import com.mojang.datafixers.Typed;
/*      */ import com.mojang.datafixers.types.Type;
/*      */ import com.mojang.datafixers.util.Pair;
/*      */ import com.mojang.jtracy.TracyClient;
/*      */ import com.mojang.jtracy.Zone;
/*      */ import com.mojang.logging.LogUtils;
/*      */ import com.mojang.serialization.DataResult;
/*      */ import com.mojang.serialization.Dynamic;
/*      */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*      */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectList;
/*      */ import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
/*      */ import it.unimi.dsi.fastutil.objects.ReferenceImmutableList;
/*      */ import java.io.File;
/*      */ import java.io.IOException;
/*      */ import java.lang.management.ManagementFactory;
/*      */ import java.lang.management.RuntimeMXBean;
/*      */ import java.net.URI;
/*      */ import java.net.URISyntaxException;
/*      */ import java.nio.file.Files;
/*      */ import java.nio.file.Path;
/*      */ import java.nio.file.spi.FileSystemProvider;
/*      */ import java.security.AccessController;
/*      */ import java.security.PrivilegedActionException;
/*      */ import java.time.Duration;
/*      */ import java.time.Instant;
/*      */ import java.time.ZonedDateTime;
/*      */ import java.time.format.DateTimeFormatter;
/*      */ import java.util.Arrays;
/*      */ import java.util.EnumMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.Map;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.Set;
/*      */ import java.util.UUID;
/*      */ import java.util.concurrent.BlockingQueue;
/*      */ import java.util.concurrent.CompletableFuture;
/*      */ import java.util.concurrent.ConcurrentHashMap;
/*      */ import java.util.concurrent.Executor;
/*      */ import java.util.concurrent.ExecutorService;
/*      */ import java.util.concurrent.Executors;
/*      */ import java.util.concurrent.ForkJoinPool;
/*      */ import java.util.concurrent.ForkJoinWorkerThread;
/*      */ import java.util.concurrent.LinkedBlockingQueue;
/*      */ import java.util.concurrent.TimeUnit;
/*      */ import java.util.concurrent.atomic.AtomicInteger;
/*      */ import java.util.function.BiFunction;
/*      */ import java.util.function.BooleanSupplier;
/*      */ import java.util.function.Consumer;
/*      */ import java.util.function.Function;
/*      */ import java.util.function.Predicate;
/*      */ import java.util.function.Supplier;
/*      */ import java.util.function.ToIntFunction;
/*      */ import java.util.function.UnaryOperator;
/*      */ import java.util.stream.Collector;
/*      */ import java.util.stream.Collectors;
/*      */ import java.util.stream.IntStream;
/*      */ import java.util.stream.LongStream;
/*      */ import java.util.stream.Stream;
/*      */ import net.minecraft.Bootstrap;
/*      */ import net.minecraft.SharedConstants;
/*      */ import net.minecraft.datafixer.Schemas;
/*      */ import net.minecraft.registry.Registry;
/*      */ import net.minecraft.state.property.Property;
/*      */ import net.minecraft.util.crash.CrashException;
/*      */ import net.minecraft.util.crash.CrashReport;
/*      */ import net.minecraft.util.crash.CrashReportSection;
/*      */ import net.minecraft.util.crash.ReportType;
/*      */ import net.minecraft.util.function.CharPredicate;
/*      */ import net.minecraft.util.logging.UncaughtExceptionLogger;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import net.minecraft.util.thread.NameableExecutor;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.slf4j.Logger;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Util
/*      */ {
/*  130 */   static final Logger LOGGER = LogUtils.getLogger(); private static final int MAX_PARALLELISM = 255; private static final int BACKUP_ATTEMPTS = 10; private static final String MAX_BG_THREADS_PROPERTY = "max.bg.threads"; private static final NameableExecutor MAIN_WORKER_EXECUTOR = createWorker("Main"); private static final NameableExecutor IO_WORKER_EXECUTOR = createIoWorker("IO-Worker-", false); private static final NameableExecutor DOWNLOAD_WORKER_EXECUTOR = createIoWorker("Download-", true); private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH.mm.ss", Locale.ROOT); public static final int field_46220 = 8; private static final Set<String> SUPPORTED_URI_PROTOCOLS = Set.of("http", "https"); public static final long NANOS_PER_MILLI = 1000000L; public static TimeSupplier.Nanoseconds nanoTimeSupplier = System::nanoTime; public static final Ticker TICKER = new Ticker() { public long read() { return Util.nanoTimeSupplier.getAsLong(); } }; public static final UUID NIL_UUID = new UUID(0L, 0L); public static final FileSystemProvider JAR_FILE_SYSTEM_PROVIDER; private static Consumer<String> missingBreakpointHandler = message -> {
/*      */     
/*  132 */     }; static { JAR_FILE_SYSTEM_PROVIDER = (FileSystemProvider)FileSystemProvider.installedProviders().stream().filter(fileSystemProvider -> fileSystemProvider.getScheme().equalsIgnoreCase("jar")).findFirst().orElseThrow(() -> new IllegalStateException("No jar file system provider found")); }
/*      */ 
/*      */   
/*      */   public static <K, V> Collector<Map.Entry<? extends K, ? extends V>, ?, Map<K, V>> toMap() {
/*  136 */     return Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue);
/*      */   }
/*      */   
/*      */   public static <T> Collector<T, ?, List<T>> toArrayList() {
/*  140 */     return Collectors.toCollection(Lists::newArrayList);
/*      */   }
/*      */   
/*      */   public static <T extends Comparable<T>> String getValueAsString(Property<T> property, Object value) {
/*  144 */     return property.name((Comparable)value);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String createTranslationKey(String type, @Nullable Identifier id) {
/*  155 */     return (id == null) ? (type + ".unregistered_sadface") : (type + "." + type + "." + id.getNamespace());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long getMeasuringTimeMs() {
/*  168 */     return getMeasuringTimeNano() / 1000000L;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long getMeasuringTimeNano() {
/*  181 */     return nanoTimeSupplier.getAsLong();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static long getEpochTimeMs() {
/*  194 */     return Instant.now().toEpochMilli();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String getFormattedCurrentTime() {
/*  201 */     return DATE_TIME_FORMATTER.format(ZonedDateTime.now());
/*      */   }
/*      */   private static NameableExecutor createWorker(String name) {
/*      */     ExecutorService executorService;
/*  205 */     int i = getAvailableBackgroundThreads();
/*      */     
/*  207 */     if (i <= 0) {
/*  208 */       ListeningExecutorService listeningExecutorService = MoreExecutors.newDirectExecutorService();
/*      */     } else {
/*  210 */       AtomicInteger atomicInteger = new AtomicInteger(1);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  231 */       executorService = new ForkJoinPool(i, pool -> { String string2 = "Worker-" + string + "-" + atomicInteger.getAndIncrement(); ForkJoinWorkerThread forkJoinWorkerThread = new ForkJoinWorkerThread(pool, string2, string) { protected void onStart() { TracyClient.setThreadName(this.field_54204, this.field_54205.hashCode()); super.onStart(); } protected void onTermination(Throwable throwable) { if (throwable != null) { Util.LOGGER.warn("{} died", getName(), throwable); } else { Util.LOGGER.debug("{} shutdown", getName()); }  super.onTermination(throwable); } }; forkJoinWorkerThread.setName(string2); return forkJoinWorkerThread; }Util::uncaughtExceptionHandler, true);
/*      */     } 
/*      */     
/*  234 */     return new NameableExecutor(executorService);
/*      */   }
/*      */   
/*      */   public static int getAvailableBackgroundThreads() {
/*  238 */     return MathHelper.clamp(Runtime.getRuntime().availableProcessors() - 1, 1, getMaxBackgroundThreads());
/*      */   }
/*      */   
/*      */   private static int getMaxBackgroundThreads() {
/*  242 */     String string = System.getProperty("max.bg.threads");
/*  243 */     if (string != null) {
/*      */       try {
/*  245 */         int i = Integer.parseInt(string);
/*  246 */         if (i >= 1 && i <= 255) {
/*  247 */           return i;
/*      */         }
/*      */         
/*  250 */         LOGGER.error("Wrong {} property value '{}'. Should be an integer value between 1 and {}.", new Object[] { "max.bg.threads", string, Integer.valueOf(255) });
/*  251 */       } catch (NumberFormatException numberFormatException) {
/*  252 */         LOGGER.error("Could not parse {} property value '{}'. Should be an integer value between 1 and {}.", new Object[] { "max.bg.threads", string, Integer.valueOf(255) });
/*      */       } 
/*      */     }
/*      */     
/*  256 */     return 255;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static NameableExecutor getMainWorkerExecutor() {
/*  263 */     return MAIN_WORKER_EXECUTOR;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static NameableExecutor getIoWorkerExecutor() {
/*  270 */     return IO_WORKER_EXECUTOR;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static NameableExecutor getDownloadWorkerExecutor() {
/*  277 */     return DOWNLOAD_WORKER_EXECUTOR;
/*      */   }
/*      */   
/*      */   public static void shutdownExecutors() {
/*  281 */     MAIN_WORKER_EXECUTOR.shutdown(3L, TimeUnit.SECONDS);
/*  282 */     IO_WORKER_EXECUTOR.shutdown(3L, TimeUnit.SECONDS);
/*      */   }
/*      */   
/*      */   private static NameableExecutor createIoWorker(String namePrefix, boolean daemon) {
/*  286 */     AtomicInteger atomicInteger = new AtomicInteger(1);
/*  287 */     return new NameableExecutor(Executors.newCachedThreadPool(runnable -> {
/*      */             Thread thread = new Thread(runnable);
/*      */             String string2 = string + string;
/*      */             TracyClient.setThreadName(string2, string.hashCode());
/*      */             thread.setName(string2);
/*      */             thread.setDaemon(bl);
/*      */             thread.setUncaughtExceptionHandler(Util::uncaughtExceptionHandler);
/*      */             return thread;
/*      */           }));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void throwUnchecked(Throwable t) {
/*  305 */     throw (t instanceof RuntimeException) ? (RuntimeException)t : new RuntimeException(t);
/*      */   }
/*      */   
/*      */   private static void uncaughtExceptionHandler(Thread thread, Throwable t) {
/*  309 */     getFatalOrPause(t);
/*  310 */     if (t instanceof java.util.concurrent.CompletionException) {
/*  311 */       t = t.getCause();
/*      */     }
/*      */     
/*  314 */     if (t instanceof CrashException) { CrashException crashException = (CrashException)t;
/*  315 */       Bootstrap.println(crashException.getReport().asString(ReportType.MINECRAFT_CRASH_REPORT));
/*  316 */       System.exit(-1); }
/*      */ 
/*      */     
/*  319 */     LOGGER.error(String.format(Locale.ROOT, "Caught exception in thread %s", new Object[] { thread }), t);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public static Type<?> getChoiceType(DSL.TypeReference typeReference, String id) {
/*  324 */     return !SharedConstants.useChoiceTypeRegistrations ? null : getChoiceTypeInternal(typeReference, id);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   private static Type<?> getChoiceTypeInternal(DSL.TypeReference typeReference, String id) {
/*  329 */     Type<?> type = null;
/*      */     
/*      */     try {
/*  332 */       type = Schemas.getFixer().getSchema(DataFixUtils.makeKey(SharedConstants.getGameVersion().dataVersion().id())).getChoiceType(typeReference, id);
/*  333 */     } catch (IllegalArgumentException illegalArgumentException) {
/*  334 */       LOGGER.error("No data fixer registered for {}", id);
/*  335 */       if (SharedConstants.isDevelopment) {
/*  336 */         throw illegalArgumentException;
/*      */       }
/*      */     } 
/*      */     
/*  340 */     return type;
/*      */   }
/*      */   
/*      */   public static void runInNamedZone(Runnable runnable, String name) {
/*  344 */     if (SharedConstants.isDevelopment) {
/*  345 */       Thread thread = Thread.currentThread();
/*  346 */       String string = thread.getName();
/*  347 */       thread.setName(name);
/*      */       
/*  349 */       try { Zone zone = TracyClient.beginZone(name, SharedConstants.isDevelopment); 
/*  350 */         try { runnable.run(); if (zone != null) zone.close();  } catch (Throwable throwable) { if (zone != null)
/*      */             try { zone.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  }
/*  352 */       finally { thread.setName(string); }
/*      */     
/*      */     } else {
/*  355 */       Zone zone2 = TracyClient.beginZone(name, SharedConstants.isDevelopment); 
/*  356 */       try { runnable.run(); if (zone2 != null) zone2.close();  }
/*      */       catch (Throwable throwable) { if (zone2 != null)
/*      */           try { zone2.close(); }
/*      */           catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*      */             throw throwable; }
/*      */     
/*  362 */     }  } public static <T> String registryValueToString(Registry<T> registry, T value) { Identifier identifier = registry.getId(value);
/*  363 */     return (identifier == null) ? "[unregistered]" : identifier.toString(); }
/*      */ 
/*      */   
/*      */   public static <T> Predicate<T> and() {
/*  367 */     return o -> true;
/*      */   }
/*      */   
/*      */   public static <T> Predicate<T> and(Predicate<? super T> a) {
/*  371 */     return (Predicate)a;
/*      */   }
/*      */   
/*      */   public static <T> Predicate<T> and(Predicate<? super T> a, Predicate<? super T> b) {
/*  375 */     return o -> (predicate.test(o) && predicate2.test(o));
/*      */   }
/*      */   
/*      */   public static <T> Predicate<T> and(Predicate<? super T> a, Predicate<? super T> b, Predicate<? super T> c) {
/*  379 */     return o -> (predicate.test(o) && predicate2.test(o) && predicate3.test(o));
/*      */   }
/*      */   
/*      */   public static <T> Predicate<T> and(Predicate<? super T> a, Predicate<? super T> b, Predicate<? super T> c, Predicate<? super T> d) {
/*  383 */     return o -> (predicate.test(o) && predicate2.test(o) && predicate3.test(o) && predicate4.test(o));
/*      */   }
/*      */   
/*      */   public static <T> Predicate<T> and(Predicate<? super T> a, Predicate<? super T> b, Predicate<? super T> c, Predicate<? super T> d, Predicate<? super T> e) {
/*  387 */     return o -> (predicate.test(o) && predicate2.test(o) && predicate3.test(o) && predicate4.test(o) && predicate5.test(o));
/*      */   }
/*      */   
/*      */   @SafeVarargs
/*      */   public static <T> Predicate<T> and(Predicate<? super T>... predicates) {
/*  392 */     return o -> {
/*      */         for (Predicate<? super T> predicate : predicates) {
/*      */           if (!predicate.test((T)o)) {
/*      */             return false;
/*      */           }
/*      */         } 
/*      */         return true;
/*      */       };
/*      */   }
/*      */ 
/*      */   
/*      */   public static <T> Predicate<T> allOf(List<? extends Predicate<? super T>> predicates) {
/*  404 */     switch (predicates.size()) {
/*      */       case 0:
/*      */       
/*      */       
/*      */       case 1:
/*      */       
/*      */       
/*      */       case 2:
/*      */       
/*      */       
/*      */       case 3:
/*      */       
/*      */       
/*      */       case 4:
/*      */       
/*      */       
/*      */       case 5:
/*      */       
/*      */     } 
/*  423 */     Predicate[] arrayOfPredicate = (Predicate[])predicates.toArray(i -> new Predicate[i]);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> Predicate<T> or() {
/*  430 */     return o -> false;
/*      */   }
/*      */   
/*      */   public static <T> Predicate<T> or(Predicate<? super T> a) {
/*  434 */     return (Predicate)a;
/*      */   }
/*      */   
/*      */   public static <T> Predicate<T> or(Predicate<? super T> a, Predicate<? super T> b) {
/*  438 */     return o -> (predicate.test(o) || predicate2.test(o));
/*      */   }
/*      */   
/*      */   public static <T> Predicate<T> or(Predicate<? super T> a, Predicate<? super T> b, Predicate<? super T> c) {
/*  442 */     return o -> (predicate.test(o) || predicate2.test(o) || predicate3.test(o));
/*      */   }
/*      */   
/*      */   public static <T> Predicate<T> or(Predicate<? super T> a, Predicate<? super T> b, Predicate<? super T> c, Predicate<? super T> d) {
/*  446 */     return o -> (predicate.test(o) || predicate2.test(o) || predicate3.test(o) || predicate4.test(o));
/*      */   }
/*      */   
/*      */   public static <T> Predicate<T> or(Predicate<? super T> a, Predicate<? super T> b, Predicate<? super T> c, Predicate<? super T> d, Predicate<? super T> e) {
/*  450 */     return o -> (predicate.test(o) || predicate2.test(o) || predicate3.test(o) || predicate4.test(o) || predicate5.test(o));
/*      */   }
/*      */   
/*      */   @SafeVarargs
/*      */   public static <T> Predicate<T> or(Predicate<? super T>... predicates) {
/*  455 */     return o -> {
/*      */         for (Predicate<? super T> predicate : predicates) {
/*      */           if (predicate.test((T)o)) {
/*      */             return true;
/*      */           }
/*      */         } 
/*      */         return false;
/*      */       };
/*      */   }
/*      */ 
/*      */   
/*      */   public static <T> Predicate<T> anyOf(List<? extends Predicate<? super T>> predicates) {
/*  467 */     switch (predicates.size()) {
/*      */       case 0:
/*      */       
/*      */       
/*      */       case 1:
/*      */       
/*      */       
/*      */       case 2:
/*      */       
/*      */       
/*      */       case 3:
/*      */       
/*      */       
/*      */       case 4:
/*      */       
/*      */       
/*      */       case 5:
/*      */       
/*      */     } 
/*  486 */     Predicate[] arrayOfPredicate = (Predicate[])predicates.toArray(i -> new Predicate[i]);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> boolean isSymmetrical(int width, int height, List<T> list) {
/*  493 */     if (width == 1) {
/*  494 */       return true;
/*      */     }
/*  496 */     int i = width / 2;
/*      */     
/*  498 */     for (int j = 0; j < height; j++) {
/*  499 */       for (int k = 0; k < i; k++) {
/*  500 */         int l = width - 1 - k;
/*  501 */         T object = list.get(k + j * width);
/*  502 */         T object2 = list.get(l + j * width);
/*  503 */         if (!object.equals(object2)) {
/*  504 */           return false;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*  509 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int nextCapacity(int current, int min) {
/*  517 */     return (int)Math.max(Math.min(current + (current >> 1), 2147483639L), min);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static OperatingSystem getOperatingSystem() {
/*  527 */     String string = System.getProperty("os.name").toLowerCase(Locale.ROOT);
/*  528 */     if (string.contains("win"))
/*  529 */       return OperatingSystem.WINDOWS; 
/*  530 */     if (string.contains("mac"))
/*  531 */       return OperatingSystem.OSX; 
/*  532 */     if (string.contains("solaris"))
/*  533 */       return OperatingSystem.SOLARIS; 
/*  534 */     if (string.contains("sunos"))
/*  535 */       return OperatingSystem.SOLARIS; 
/*  536 */     if (string.contains("linux")) {
/*  537 */       return OperatingSystem.LINUX;
/*      */     }
/*  539 */     return string.contains("unix") ? OperatingSystem.LINUX : OperatingSystem.UNKNOWN;
/*      */   }
/*      */ 
/*      */   
/*      */   public static boolean isOnAarch64() {
/*  544 */     String string = System.getProperty("os.arch").toLowerCase(Locale.ROOT);
/*  545 */     return string.equals("aarch64");
/*      */   }
/*      */   
/*      */   public static URI validateUri(String uri) throws URISyntaxException {
/*  549 */     URI uRI = new URI(uri);
/*  550 */     String string = uRI.getScheme();
/*  551 */     if (string == null) {
/*  552 */       throw new URISyntaxException(uri, "Missing protocol in URI: " + uri);
/*      */     }
/*  554 */     String string2 = string.toLowerCase(Locale.ROOT);
/*  555 */     if (!SUPPORTED_URI_PROTOCOLS.contains(string2)) {
/*  556 */       throw new URISyntaxException(uri, "Unsupported protocol in URI: " + uri);
/*      */     }
/*  558 */     return uRI;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Stream<String> getJVMFlags() {
/*  569 */     RuntimeMXBean runtimeMXBean = ManagementFactory.getRuntimeMXBean();
/*  570 */     return runtimeMXBean.getInputArguments().stream().filter(runtimeArg -> runtimeArg.startsWith("-X"));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> T getLast(List<T> list) {
/*  579 */     return list.get(list.size() - 1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> T next(Iterable<T> iterable, @Nullable T object) {
/*  590 */     Iterator<T> iterator = iterable.iterator();
/*  591 */     T object2 = iterator.next();
/*  592 */     if (object != null) {
/*  593 */       T object3 = object2;
/*      */       while (true) {
/*  595 */         if (object3 == object) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  601 */           if (iterator.hasNext())
/*  602 */             return iterator.next();  break;
/*      */         }  if (iterator.hasNext())
/*      */           object3 = iterator.next(); 
/*      */       } 
/*  606 */     }  return object2;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> T previous(Iterable<T> iterable, @Nullable T object) {
/*  616 */     Iterator<T> iterator = iterable.iterator();
/*  617 */     T object2 = null;
/*      */     
/*  619 */     while (iterator.hasNext()) {
/*  620 */       T object3 = iterator.next();
/*  621 */       if (object3 == object) {
/*  622 */         if (object2 == null) {
/*  623 */           object2 = iterator.hasNext() ? (T)Iterators.getLast(iterator) : object;
/*      */         }
/*      */         
/*      */         break;
/*      */       } 
/*  628 */       object2 = object3;
/*      */     } 
/*      */     
/*  631 */     return object2;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> T make(Supplier<T> factory) {
/*  647 */     return factory.get();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> T make(T object, Consumer<? super T> initializer) {
/*  661 */     initializer.accept(object);
/*  662 */     return object;
/*      */   }
/*      */   
/*      */   public static <K extends Enum<K>, V> Map<K, V> mapEnum(Class<K> enumClass, Function<K, V> mapper) {
/*  666 */     EnumMap<K, V> enumMap = new EnumMap<>(enumClass);
/*      */     
/*  668 */     for (Enum enum_ : (Enum[])enumClass.getEnumConstants()) {
/*  669 */       enumMap.put((K)enum_, mapper.apply((K)enum_));
/*      */     }
/*      */     
/*  672 */     return enumMap;
/*      */   }
/*      */   
/*      */   public static <K, V1, V2> Map<K, V2> transformMapValues(Map<K, V1> map, Function<? super V1, V2> transformer) {
/*  676 */     return (Map<K, V2>)map.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, entry -> function.apply(entry.getValue())));
/*      */   }
/*      */   
/*      */   public static <K, V1, V2> Map<K, V2> transformMapValuesLazy(Map<K, V1> map, Function<V1, V2> transformer) {
/*  680 */     return Maps.transformValues(map, transformer);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <V> CompletableFuture<List<V>> combineSafe(List<? extends CompletableFuture<V>> futures) {
/*  696 */     if (futures.isEmpty())
/*  697 */       return CompletableFuture.completedFuture(List.of()); 
/*  698 */     if (futures.size() == 1) {
/*  699 */       return ((CompletableFuture)futures.get(0)).thenApply(List::of);
/*      */     }
/*  701 */     CompletableFuture<Void> completableFuture = CompletableFuture.allOf((CompletableFuture<?>[])futures.<CompletableFuture>toArray(new CompletableFuture[0]));
/*  702 */     return completableFuture.thenApply(void_ -> list.stream().map(CompletableFuture::join).toList());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <V> CompletableFuture<List<V>> combine(List<? extends CompletableFuture<? extends V>> futures) {
/*  721 */     CompletableFuture<List<V>> completableFuture = new CompletableFuture<>();
/*  722 */     Objects.requireNonNull(completableFuture); return combine(futures, completableFuture::completeExceptionally).applyToEither(completableFuture, (Function)Function.identity());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <V> CompletableFuture<List<V>> combineCancellable(List<? extends CompletableFuture<? extends V>> futures) {
/*  739 */     CompletableFuture<List<V>> completableFuture = new CompletableFuture<>();
/*  740 */     return combine(futures, throwable -> {
/*      */           if (completableFuture.completeExceptionally(throwable)) {
/*      */             for (CompletableFuture<? extends V> completableFuture2 : (Iterable<CompletableFuture<? extends V>>)list) {
/*      */               completableFuture2.cancel(true);
/*      */             }
/*      */           }
/*  746 */         }).applyToEither(completableFuture, (Function)Function.identity());
/*      */   }
/*      */   
/*      */   private static <V> CompletableFuture<List<V>> combine(List<? extends CompletableFuture<? extends V>> futures, Consumer<Throwable> exceptionHandler) {
/*  750 */     List<V> list = Lists.newArrayListWithCapacity(futures.size());
/*  751 */     CompletableFuture[] arrayOfCompletableFuture = new CompletableFuture[futures.size()];
/*  752 */     futures.forEach(future -> {
/*      */           int i = list.size();
/*      */ 
/*      */           
/*      */           list.add(null);
/*      */ 
/*      */           
/*      */           completableFutures[i] = future.whenComplete(());
/*      */         });
/*      */ 
/*      */     
/*  763 */     return CompletableFuture.allOf((CompletableFuture<?>[])arrayOfCompletableFuture).thenApply(void_ -> list);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> Optional<T> ifPresentOrElse(Optional<T> optional, Consumer<T> presentAction, Runnable elseAction) {
/*  773 */     if (optional.isPresent()) {
/*  774 */       presentAction.accept(optional.get());
/*      */     } else {
/*  776 */       elseAction.run();
/*      */     } 
/*      */     
/*  779 */     return optional;
/*      */   }
/*      */   
/*      */   public static <T> Supplier<T> debugSupplier(Supplier<T> supplier, Supplier<String> messageSupplier) {
/*  783 */     return supplier;
/*      */   }
/*      */   
/*      */   public static Runnable debugRunnable(Runnable runnable, Supplier<String> messageSupplier) {
/*  787 */     return runnable;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void logErrorOrPause(String message) {
/*  798 */     LOGGER.error(message);
/*  799 */     if (SharedConstants.isDevelopment) {
/*  800 */       pause(message);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void logErrorOrPause(String message, Throwable throwable) {
/*  813 */     LOGGER.error(message, throwable);
/*  814 */     if (SharedConstants.isDevelopment) {
/*  815 */       pause(message);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T extends Throwable> T getFatalOrPause(T t) {
/*  834 */     if (SharedConstants.isDevelopment) {
/*  835 */       LOGGER.error("Trying to throw a fatal exception, pausing in IDE", (Throwable)t);
/*  836 */       pause(t.getMessage());
/*      */     } 
/*      */     
/*  839 */     return t;
/*      */   }
/*      */   
/*      */   public static void setMissingBreakpointHandler(Consumer<String> missingBreakpointHandler) {
/*  843 */     Util.missingBreakpointHandler = missingBreakpointHandler;
/*      */   }
/*      */   
/*      */   private static void pause(String message) {
/*  847 */     Instant instant = Instant.now();
/*  848 */     LOGGER.warn("Did you remember to set a breakpoint here?");
/*  849 */     boolean bl = (Duration.between(instant, Instant.now()).toMillis() > 500L);
/*  850 */     if (!bl) {
/*  851 */       missingBreakpointHandler.accept(message);
/*      */     }
/*      */   }
/*      */   
/*      */   public static String getInnermostMessage(Throwable t) {
/*  856 */     if (t.getCause() != null) {
/*  857 */       return getInnermostMessage(t.getCause());
/*      */     }
/*  859 */     return (t.getMessage() != null) ? t.getMessage() : t.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> T getRandom(T[] array, Random random) {
/*  869 */     return array[random.nextInt(array.length)];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int getRandom(int[] array, Random random) {
/*  878 */     return array[random.nextInt(array.length)];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> T getRandom(List<T> list, Random random) {
/*  889 */     return list.get(random.nextInt(list.size()));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> Optional<T> getRandomOrEmpty(List<T> list, Random random) {
/*  899 */     return list.isEmpty() ? Optional.empty() : Optional.of(getRandom(list, random));
/*      */   }
/*      */   
/*      */   private static BooleanSupplier renameTask(Path src, Path dest) {
/*  903 */     return new BooleanSupplier(src, dest) {
/*      */         public boolean getAsBoolean() {
/*      */           try {
/*  906 */             Files.move(this.field_26348, this.field_26349, new java.nio.file.CopyOption[0]);
/*  907 */             return true;
/*  908 */           } catch (IOException iOException) {
/*  909 */             Util.LOGGER.error("Failed to rename", iOException);
/*  910 */             return false;
/*      */           } 
/*      */         }
/*      */         
/*      */         public String toString() {
/*  915 */           return "rename " + String.valueOf(this.field_26348) + " to " + String.valueOf(this.field_26349);
/*      */         }
/*      */       };
/*      */   }
/*      */   
/*      */   private static BooleanSupplier deleteTask(Path path) {
/*  921 */     return new BooleanSupplier(path) {
/*      */         public boolean getAsBoolean() {
/*      */           try {
/*  924 */             Files.deleteIfExists(this.field_26352);
/*  925 */             return true;
/*  926 */           } catch (IOException iOException) {
/*  927 */             Util.LOGGER.warn("Failed to delete", iOException);
/*  928 */             return false;
/*      */           } 
/*      */         }
/*      */         
/*      */         public String toString() {
/*  933 */           return "delete old " + String.valueOf(this.field_26352);
/*      */         }
/*      */       };
/*      */   }
/*      */   
/*      */   private static BooleanSupplier deletionVerifyTask(Path path) {
/*  939 */     return new BooleanSupplier(path) {
/*      */         public boolean getAsBoolean() {
/*  941 */           return !Files.exists(this.field_37251, new java.nio.file.LinkOption[0]);
/*      */         }
/*      */         
/*      */         public String toString() {
/*  945 */           return "verify that " + String.valueOf(this.field_37251) + " is deleted";
/*      */         }
/*      */       };
/*      */   }
/*      */   
/*      */   private static BooleanSupplier existenceCheckTask(Path path) {
/*  951 */     return new BooleanSupplier(path) {
/*      */         public boolean getAsBoolean() {
/*  953 */           return Files.isRegularFile(this.field_37274, new java.nio.file.LinkOption[0]);
/*      */         }
/*      */         
/*      */         public String toString() {
/*  957 */           return "verify that " + String.valueOf(this.field_37274) + " is present";
/*      */         }
/*      */       };
/*      */   }
/*      */   
/*      */   private static boolean attemptTasks(BooleanSupplier... tasks) {
/*  963 */     for (BooleanSupplier booleanSupplier : tasks) {
/*  964 */       if (!booleanSupplier.getAsBoolean()) {
/*  965 */         LOGGER.warn("Failed to execute {}", booleanSupplier);
/*  966 */         return false;
/*      */       } 
/*      */     } 
/*      */     
/*  970 */     return true;
/*      */   }
/*      */   
/*      */   private static boolean attemptTasks(int retries, String taskName, BooleanSupplier... tasks) {
/*  974 */     for (int i = 0; i < retries; i++) {
/*  975 */       if (attemptTasks(tasks)) {
/*  976 */         return true;
/*      */       }
/*      */       
/*  979 */       LOGGER.error("Failed to {}, retrying {}/{}", new Object[] { taskName, Integer.valueOf(i), Integer.valueOf(retries) });
/*      */     } 
/*      */     
/*  982 */     LOGGER.error("Failed to {}, aborting, progress might be lost", taskName);
/*  983 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void backupAndReplace(Path current, Path newPath, Path backup) {
/*  990 */     backupAndReplace(current, newPath, backup, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean backupAndReplace(Path current, Path newPath, Path backup, boolean noRestoreOnFail) {
/*  999 */     if (Files.exists(current, new java.nio.file.LinkOption[0]) && 
/* 1000 */       !attemptTasks(10, "create backup " + String.valueOf(backup), new BooleanSupplier[] { deleteTask(backup), renameTask(current, backup), existenceCheckTask(backup) }))
/* 1001 */       return false; 
/* 1002 */     if (!attemptTasks(10, "remove old " + String.valueOf(current), new BooleanSupplier[] { deleteTask(current), deletionVerifyTask(current) }))
/* 1003 */       return false; 
/* 1004 */     if (!attemptTasks(10, "replace " + String.valueOf(current) + " with " + String.valueOf(newPath), new BooleanSupplier[] { renameTask(newPath, current), existenceCheckTask(current) }) && !noRestoreOnFail) {
/* 1005 */       attemptTasks(10, "restore " + String.valueOf(current) + " from " + String.valueOf(backup), new BooleanSupplier[] { renameTask(backup, current), existenceCheckTask(current) });
/* 1006 */       return false;
/*      */     } 
/* 1008 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static int moveCursor(String string, int cursor, int delta) {
/* 1017 */     int i = string.length();
/* 1018 */     if (delta >= 0) {
/* 1019 */       for (int j = 0; cursor < i && j < delta; j++) {
/* 1020 */         if (Character.isHighSurrogate(string.charAt(cursor++)) && cursor < i && Character.isLowSurrogate(string.charAt(cursor))) {
/* 1021 */           cursor++;
/*      */         }
/*      */       } 
/*      */     } else {
/* 1025 */       for (int j = delta; cursor > 0 && j < 0; j++) {
/*      */         
/* 1027 */         if (Character.isLowSurrogate(string.charAt(--cursor)) && cursor > 0 && Character.isHighSurrogate(string.charAt(cursor - 1))) {
/* 1028 */           cursor--;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 1033 */     return cursor;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Consumer<String> addPrefix(String prefix, Consumer<String> consumer) {
/* 1045 */     return string -> consumer.accept(string2 + string2);
/*      */   }
/*      */   
/*      */   public static DataResult<int[]> decodeFixedLengthArray(IntStream stream, int length) {
/* 1049 */     int[] is = stream.limit((length + 1)).toArray();
/* 1050 */     if (is.length != length) {
/* 1051 */       Supplier<String> supplier = () -> "Input is not a list of " + i + " ints";
/* 1052 */       return (is.length >= length) ? DataResult.error(supplier, Arrays.copyOf(is, length)) : DataResult.error(supplier);
/*      */     } 
/* 1054 */     return DataResult.success(is);
/*      */   }
/*      */ 
/*      */   
/*      */   public static DataResult<long[]> decodeFixedLengthArray(LongStream stream, int length) {
/* 1059 */     long[] ls = stream.limit((length + 1)).toArray();
/* 1060 */     if (ls.length != length) {
/* 1061 */       Supplier<String> supplier = () -> "Input is not a list of " + i + " longs";
/* 1062 */       return (ls.length >= length) ? DataResult.error(supplier, Arrays.copyOf(ls, length)) : DataResult.error(supplier);
/*      */     } 
/* 1064 */     return DataResult.success(ls);
/*      */   }
/*      */ 
/*      */   
/*      */   public static <T> DataResult<List<T>> decodeFixedLengthList(List<T> list, int length) {
/* 1069 */     if (list.size() != length) {
/* 1070 */       Supplier<String> supplier = () -> "Input is not a list of " + i + " elements";
/* 1071 */       return (list.size() >= length) ? DataResult.error(supplier, list.subList(0, length)) : DataResult.error(supplier);
/*      */     } 
/* 1073 */     return DataResult.success(list);
/*      */   }
/*      */ 
/*      */   
/*      */   public static void startTimerHack() {
/* 1078 */     Thread thread = new Thread("Timer hack thread") {
/*      */         public void run() {
/*      */           try {
/*      */             while (true)
/* 1082 */               Thread.sleep(2147483647L); 
/* 1083 */           } catch (InterruptedException interruptedException) {
/* 1084 */             Util.LOGGER.warn("Timer hack thread interrupted, that really should not happen");
/*      */             
/*      */             return;
/*      */           } 
/*      */         }
/*      */       };
/* 1090 */     thread.setDaemon(true);
/* 1091 */     thread.setUncaughtExceptionHandler((Thread.UncaughtExceptionHandler)new UncaughtExceptionLogger(LOGGER));
/* 1092 */     thread.start();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void relativeCopy(Path src, Path dest, Path toCopy) throws IOException {
/* 1100 */     Path path = src.relativize(toCopy);
/* 1101 */     Path path2 = dest.resolve(path);
/* 1102 */     Files.copy(toCopy, path2, new java.nio.file.CopyOption[0]);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static String replaceInvalidChars(String string, CharPredicate predicate) {
/* 1108 */     return string.toLowerCase(Locale.ROOT).chars().<CharSequence>mapToObj(charCode -> charPredicate.test((char)charCode) ? Character.toString((char)charCode) : "_").collect(Collectors.joining());
/*      */   }
/*      */ 
/*      */   
/*      */   public static <K, V> CachedMapper<K, V> cachedMapper(Function<K, V> mapper) {
/* 1113 */     return new CachedMapper<>(mapper);
/*      */   }
/*      */   
/*      */   public static <T, R> Function<T, R> memoize(Function<T, R> function) {
/* 1117 */     return new Function<T, R>(function) { private final Map<T, R> cache = new ConcurrentHashMap<>();
/*      */ 
/*      */         
/*      */         public R apply(T object) {
/* 1121 */           return this.cache.computeIfAbsent(object, this.field_29654);
/*      */         }
/*      */         
/*      */         public String toString() {
/* 1125 */           return "memoize/1[function=" + String.valueOf(this.field_29654) + ", size=" + this.cache.size() + "]";
/*      */         } }
/*      */       ;
/*      */   }
/*      */   
/*      */   public static <T, U, R> BiFunction<T, U, R> memoize(BiFunction<T, U, R> biFunction) {
/* 1131 */     return new BiFunction<T, U, R>(biFunction) { private final Map<Pair<T, U>, R> cache = new ConcurrentHashMap<>();
/*      */ 
/*      */         
/*      */         public R apply(T a, U b) {
/* 1135 */           return this.cache.computeIfAbsent(Pair.of(a, b), pair -> biFunction.apply(pair.getFirst(), pair.getSecond()));
/*      */         }
/*      */         
/*      */         public String toString() {
/* 1139 */           return "memoize/2[function=" + String.valueOf(this.field_29656) + ", size=" + this.cache.size() + "]";
/*      */         } }
/*      */       ;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> List<T> copyShuffled(Stream<T> stream, Random random) {
/* 1148 */     ObjectArrayList<T> objectArrayList = stream.collect(ObjectArrayList.toList());
/* 1149 */     shuffle((List<T>)objectArrayList, random);
/* 1150 */     return (List<T>)objectArrayList;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static IntArrayList shuffle(IntStream stream, Random random) {
/* 1157 */     IntArrayList intArrayList = IntArrayList.wrap(stream.toArray());
/* 1158 */     int i = intArrayList.size();
/*      */     
/* 1160 */     for (int j = i; j > 1; j--) {
/* 1161 */       int k = random.nextInt(j);
/* 1162 */       intArrayList.set(j - 1, intArrayList.set(k, intArrayList.getInt(j - 1)));
/*      */     } 
/*      */     
/* 1165 */     return intArrayList;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> List<T> copyShuffled(T[] array, Random random) {
/* 1172 */     ObjectArrayList<T> objectArrayList = new ObjectArrayList((Object[])array);
/* 1173 */     shuffle((List<T>)objectArrayList, random);
/* 1174 */     return (List<T>)objectArrayList;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> List<T> copyShuffled(ObjectArrayList<T> list, Random random) {
/* 1181 */     ObjectArrayList<T> objectArrayList = new ObjectArrayList((ObjectList)list);
/* 1182 */     shuffle((List<T>)objectArrayList, random);
/* 1183 */     return (List<T>)objectArrayList;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> void shuffle(List<T> list, Random random) {
/* 1190 */     int i = list.size();
/*      */     
/* 1192 */     for (int j = i; j > 1; j--) {
/* 1193 */       int k = random.nextInt(j);
/* 1194 */       list.set(j - 1, list.set(k, list.get(j - 1)));
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> CompletableFuture<T> waitAndApply(Function<Executor, CompletableFuture<T>> resultFactory) {
/* 1209 */     return waitAndApply(resultFactory, CompletableFuture::isDone);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> T waitAndApply(Function<Executor, T> resultFactory, Predicate<T> donePredicate) {
/* 1223 */     BlockingQueue<Runnable> blockingQueue = new LinkedBlockingQueue<>();
/* 1224 */     Objects.requireNonNull(blockingQueue); T object = resultFactory.apply(blockingQueue::add);
/*      */     
/* 1226 */     while (!donePredicate.test(object)) {
/*      */       try {
/* 1228 */         Runnable runnable = blockingQueue.poll(100L, TimeUnit.MILLISECONDS);
/* 1229 */         if (runnable != null) {
/* 1230 */           runnable.run();
/*      */         }
/* 1232 */       } catch (InterruptedException interruptedException) {
/* 1233 */         LOGGER.warn("Interrupted wait");
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/* 1238 */     int i = blockingQueue.size();
/* 1239 */     if (i > 0) {
/* 1240 */       LOGGER.warn("Tasks left in queue: {}", Integer.valueOf(i));
/*      */     }
/*      */     
/* 1243 */     return object;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> ToIntFunction<T> lastIndexGetter(List<T> values) {
/* 1256 */     int i = values.size();
/* 1257 */     if (i < 8) {
/* 1258 */       Objects.requireNonNull(values); return values::indexOf;
/*      */     } 
/* 1260 */     Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap(i);
/* 1261 */     object2IntOpenHashMap.defaultReturnValue(-1);
/*      */     
/* 1263 */     for (int j = 0; j < i; j++) {
/* 1264 */       object2IntOpenHashMap.put(values.get(j), j);
/*      */     }
/*      */     
/* 1267 */     return (ToIntFunction<T>)object2IntOpenHashMap;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static <T> ToIntFunction<T> lastIdentityIndexGetter(List<T> values) {
/* 1281 */     int i = values.size();
/* 1282 */     if (i < 8) {
/* 1283 */       ReferenceImmutableList referenceImmutableList = new ReferenceImmutableList(values);
/* 1284 */       Objects.requireNonNull(referenceImmutableList); return referenceImmutableList::indexOf;
/*      */     } 
/* 1286 */     Reference2IntOpenHashMap reference2IntOpenHashMap = new Reference2IntOpenHashMap(i);
/* 1287 */     reference2IntOpenHashMap.defaultReturnValue(-1);
/*      */     
/* 1289 */     for (int j = 0; j < i; j++) {
/* 1290 */       reference2IntOpenHashMap.put(values.get(j), j);
/*      */     }
/*      */     
/* 1293 */     return (ToIntFunction<T>)reference2IntOpenHashMap;
/*      */   }
/*      */ 
/*      */   
/*      */   public static <A, B> Typed<B> apply(Typed<A> typed, Type<B> type, UnaryOperator<Dynamic<?>> modifier) {
/* 1298 */     Dynamic<?> dynamic = (Dynamic)typed.write().getOrThrow();
/* 1299 */     return readTyped(type, modifier.apply(dynamic), true);
/*      */   }
/*      */   
/*      */   public static <T> Typed<T> readTyped(Type<T> type, Dynamic<?> value) {
/* 1303 */     return readTyped(type, value, false);
/*      */   }
/*      */   
/*      */   public static <T> Typed<T> readTyped(Type<T> type, Dynamic<?> value, boolean allowPartial) {
/* 1307 */     DataResult<Typed<T>> dataResult = type.readTyped(value).map(Pair::getFirst);
/*      */     
/*      */     try {
/* 1310 */       return allowPartial ? (Typed<T>)dataResult.getPartialOrThrow(IllegalStateException::new) : (Typed<T>)dataResult.getOrThrow(IllegalStateException::new);
/* 1311 */     } catch (IllegalStateException illegalStateException) {
/* 1312 */       CrashReport crashReport = CrashReport.create(illegalStateException, "Reading type");
/* 1313 */       CrashReportSection crashReportSection = crashReport.addElement("Info");
/* 1314 */       crashReportSection.add("Data", value);
/* 1315 */       crashReportSection.add("Type", type);
/* 1316 */       throw new CrashException(crashReport);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static <T> List<T> withAppended(List<T> list, T valueToAppend) {
/* 1321 */     return (List<T>)ImmutableList.builderWithExpectedSize(list.size() + 1).addAll(list).add(valueToAppend).build();
/*      */   }
/*      */   
/*      */   public static <T> List<T> withPrepended(T valueToPrepend, List<T> list) {
/* 1325 */     return (List<T>)ImmutableList.builderWithExpectedSize(list.size() + 1).add(valueToPrepend).addAll(list).build();
/*      */   }
/*      */   
/*      */   public static <K, V> Map<K, V> mapWith(Map<K, V> map, K keyToAppend, V valueToAppend) {
/* 1329 */     return (Map<K, V>)ImmutableMap.builderWithExpectedSize(map.size() + 1).putAll(map).put(keyToAppend, valueToAppend)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1417 */       .buildKeepingLast(); } public enum OperatingSystem { LINUX("linux"), SOLARIS("solaris"), WINDOWS("windows") { protected String[] getURIOpenCommand(URI uri) { return new String[] { "rundll32", "url.dll,FileProtocolHandler", uri.toString() }; } }, OSX("mac") { protected String[] getURIOpenCommand(URI uri) { return new String[] { "open", uri.toString() }; } }, UNKNOWN("unknown"); public String getName() { return this.name; }
/*      */ 
/*      */     
/*      */     private final String name;
/*      */     
/*      */     OperatingSystem(String name) {
/*      */       this.name = name;
/*      */     }
/*      */     
/*      */     public void open(URI uri) {
/*      */       try {
/*      */         Process process = AccessController.<Process>doPrivileged(() -> Runtime.getRuntime().exec(getURIOpenCommand(uRI)));
/*      */         process.getInputStream().close();
/*      */         process.getErrorStream().close();
/*      */         process.getOutputStream().close();
/*      */       } catch (PrivilegedActionException|IOException exception) {
/*      */         Util.LOGGER.error("Couldn't open location '{}'", uri, exception);
/*      */       } 
/*      */     }
/*      */     
/*      */     public void open(File file) {
/*      */       open(file.toURI());
/*      */     }
/*      */     
/*      */     public void open(Path path) {
/*      */       open(path.toUri());
/*      */     }
/*      */     
/*      */     protected String[] getURIOpenCommand(URI uri) {
/*      */       String string = uri.toString();
/*      */       if ("file".equals(uri.getScheme()))
/*      */         string = string.replace("file:", "file://"); 
/*      */       return new String[] { "xdg-open", string };
/*      */     }
/*      */     
/*      */     public void open(String uri) {
/*      */       try {
/*      */         open(new URI(uri));
/*      */       } catch (URISyntaxException|IllegalArgumentException exception) {
/*      */         Util.LOGGER.error("Couldn't open uri '{}'", uri, exception);
/*      */       } 
/*      */     } }
/*      */ 
/*      */   
/*      */   enum null {
/*      */     protected String[] getURIOpenCommand(URI uri) {
/*      */       return new String[] { "rundll32", "url.dll,FileProtocolHandler", uri.toString() };
/*      */     }
/*      */   }
/*      */   
/*      */   enum null {
/*      */     protected String[] getURIOpenCommand(URI uri) {
/*      */       return new String[] { "open", uri.toString() };
/*      */     }
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\Util.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */