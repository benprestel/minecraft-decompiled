/*     */ package net.minecraft.util.profiling.jfr;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.Reader;
/*     */ import java.net.SocketAddress;
/*     */ import java.net.URL;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.Paths;
/*     */ import java.time.Instant;
/*     */ import java.time.ZoneId;
/*     */ import java.time.format.DateTimeFormatter;
/*     */ import java.time.format.DateTimeFormatterBuilder;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import java.util.function.Function;
/*     */ import jdk.jfr.Configuration;
/*     */ import jdk.jfr.Event;
/*     */ import jdk.jfr.FlightRecorder;
/*     */ import jdk.jfr.FlightRecorderListener;
/*     */ import jdk.jfr.Recording;
/*     */ import jdk.jfr.RecordingState;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.network.NetworkPhase;
/*     */ import net.minecraft.network.packet.PacketType;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.function.Finishable;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.path.PathUtil;
/*     */ import net.minecraft.util.profiling.jfr.event.ChunkGenerationEvent;
/*     */ import net.minecraft.util.profiling.jfr.event.ChunkRegionReadEvent;
/*     */ import net.minecraft.util.profiling.jfr.event.ChunkRegionWriteEvent;
/*     */ import net.minecraft.util.profiling.jfr.event.NetworkSummaryEvent;
/*     */ import net.minecraft.util.profiling.jfr.event.PacketReceivedEvent;
/*     */ import net.minecraft.util.profiling.jfr.event.PacketSentEvent;
/*     */ import net.minecraft.util.profiling.jfr.event.ServerTickTimeEvent;
/*     */ import net.minecraft.util.profiling.jfr.event.StructureGenerationEvent;
/*     */ import net.minecraft.util.profiling.jfr.event.WorldLoadFinishedEvent;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ import net.minecraft.world.storage.ChunkCompressionFormat;
/*     */ import net.minecraft.world.storage.StorageKey;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class JfrProfiler
/*     */   implements FlightProfiler
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final String MINECRAFT = "Minecraft";
/*     */   public static final String WORLD_GENERATION = "World Generation";
/*     */   public static final String TICKING = "Ticking";
/*     */   public static final String NETWORK = "Network";
/*     */   public static final String STORAGE = "Storage";
/*     */   private static final List<Class<? extends Event>> EVENTS = (List)List.of(ChunkGenerationEvent.class, ChunkRegionReadEvent.class, ChunkRegionWriteEvent.class, PacketReceivedEvent.class, PacketSentEvent.class, NetworkSummaryEvent.class, ServerTickTimeEvent.class, StructureGenerationEvent.class, WorldLoadFinishedEvent.class);
/*     */   private static final String CONFIG_PATH = "/flightrecorder-config.jfc";
/*     */   private static final DateTimeFormatter DATE_TIME_FORMAT = (new DateTimeFormatterBuilder()).appendPattern("yyyy-MM-dd-HHmmss").toFormatter().withZone(ZoneId.systemDefault());
/*     */   private static final JfrProfiler INSTANCE = new JfrProfiler();
/*     */   @Nullable
/*     */   Recording currentRecording;
/*     */   private float tickTime;
/*     */   private final Map<String, NetworkSummaryEvent.Recorder> summaryRecorderByAddress;
/*     */   
/*     */   private JfrProfiler() {
/*  83 */     this.summaryRecorderByAddress = new ConcurrentHashMap<>(); EVENTS.forEach(FlightRecorder::register);
/*  84 */     FlightRecorder.addPeriodicEvent((Class)ServerTickTimeEvent.class, () -> (new ServerTickTimeEvent(this.tickTime)).commit());
/*  85 */     FlightRecorder.addPeriodicEvent((Class)NetworkSummaryEvent.class, () -> {
/*     */           Iterator<NetworkSummaryEvent.Recorder> iterator = this.summaryRecorderByAddress.values().iterator();
/*     */           while (iterator.hasNext()) {
/*     */             ((NetworkSummaryEvent.Recorder)iterator.next()).commit();
/*     */             iterator.remove();
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public static JfrProfiler getInstance() {
/*  96 */     return INSTANCE;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean start(InstanceType instanceType) {
/* 101 */     URL uRL = JfrProfiler.class.getResource("/flightrecorder-config.jfc");
/* 102 */     if (uRL == null) {
/* 103 */       LOGGER.warn("Could not find default flight recorder config at {}", "/flightrecorder-config.jfc");
/* 104 */       return false;
/*     */     } 
/*     */     
/* 107 */     try { BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRL.openStream()));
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
/* 123 */       try { boolean bool = start(bufferedReader, instanceType);
/* 124 */         bufferedReader.close(); return bool; } catch (Throwable throwable) { try { bufferedReader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (IOException iOException)
/* 125 */     { LOGGER.warn("Failed to start flight recorder using configuration at {}", uRL, iOException);
/* 126 */       return false; }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Path stop() {
/* 133 */     if (this.currentRecording == null) {
/* 134 */       throw new IllegalStateException("Not currently profiling");
/*     */     }
/* 136 */     this.summaryRecorderByAddress.clear();
/* 137 */     Path path = this.currentRecording.getDestination();
/* 138 */     this.currentRecording.stop();
/* 139 */     return path;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isProfiling() {
/* 145 */     return (this.currentRecording != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isAvailable() {
/* 150 */     return FlightRecorder.isAvailable();
/*     */   }
/*     */   
/*     */   private boolean start(Reader reader, InstanceType instanceType) {
/* 154 */     if (isProfiling()) {
/* 155 */       LOGGER.warn("Profiling already in progress");
/* 156 */       return false;
/*     */     } 
/*     */     try {
/* 159 */       Configuration configuration = Configuration.create(reader);
/* 160 */       String string = DATE_TIME_FORMAT.format(Instant.now());
/* 161 */       this.currentRecording = (Recording)Util.make(new Recording(configuration), recording -> {
/*     */             Objects.requireNonNull(recording); EVENTS.forEach(recording::enable);
/*     */             recording.setDumpOnExit(true);
/*     */             recording.setToDisk(true);
/*     */             recording.setName(String.format(Locale.ROOT, "%s-%s-%s", new Object[] { instanceType.getName(), SharedConstants.getGameVersion().name(), string }));
/*     */           });
/* 167 */       Path path = Paths.get(String.format(Locale.ROOT, "debug/%s-%s.jfr", new Object[] { instanceType.getName(), string }), new String[0]);
/* 168 */       PathUtil.createDirectories(path.getParent());
/* 169 */       this.currentRecording.setDestination(path);
/* 170 */       this.currentRecording.start();
/* 171 */       addListener();
/* 172 */     } catch (IOException|java.text.ParseException exception) {
/* 173 */       LOGGER.warn("Failed to start jfr profiling", exception);
/* 174 */       return false;
/*     */     } 
/*     */     
/* 177 */     LOGGER.info("Started flight recorder profiling id({}):name({}) - will dump to {} on exit or stop command", new Object[] { Long.valueOf(this.currentRecording.getId()), this.currentRecording.getName(), this.currentRecording.getDestination() });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 183 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private void addListener() {
/* 188 */     FlightRecorder.addListener(new FlightRecorderListener(this) {
/* 189 */           final JfrListener innerListener = new JfrListener(() -> this.field_34922.currentRecording = null);
/*     */           
/*     */           public void recordingStateChanged(Recording recording) {
/* 192 */             if (recording != this.field_34922.currentRecording || recording.getState() != RecordingState.STOPPED)
/* 193 */               return;  this.innerListener.stop(recording.getDestination());
/* 194 */             FlightRecorder.removeListener(this);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onTick(float tickTime) {
/* 202 */     if (ServerTickTimeEvent.TYPE.isEnabled()) {
/* 203 */       this.tickTime = tickTime;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPacketReceived(NetworkPhase state, PacketType<?> type, SocketAddress remoteAddress, int bytes) {
/* 209 */     if (PacketReceivedEvent.TYPE.isEnabled()) {
/* 210 */       (new PacketReceivedEvent(state.getId(), type.side().getName(), type.id().toString(), remoteAddress, bytes)).commit();
/*     */     }
/*     */     
/* 213 */     if (NetworkSummaryEvent.TYPE.isEnabled()) {
/* 214 */       getOrCreateSummaryRecorder(remoteAddress).addReceivedPacket(bytes);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPacketSent(NetworkPhase state, PacketType<?> type, SocketAddress remoteAddress, int bytes) {
/* 220 */     if (PacketSentEvent.TYPE.isEnabled()) {
/* 221 */       (new PacketSentEvent(state.getId(), type.side().getName(), type.id().toString(), remoteAddress, bytes)).commit();
/*     */     }
/*     */     
/* 224 */     if (NetworkSummaryEvent.TYPE.isEnabled()) {
/* 225 */       getOrCreateSummaryRecorder(remoteAddress).addSentPacket(bytes);
/*     */     }
/*     */   }
/*     */   
/*     */   private NetworkSummaryEvent.Recorder getOrCreateSummaryRecorder(SocketAddress address) {
/* 230 */     return this.summaryRecorderByAddress.computeIfAbsent(address.toString(), net.minecraft.util.profiling.jfr.event.NetworkSummaryEvent.Recorder::new);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onChunkRegionRead(StorageKey key, ChunkPos chunkPos, ChunkCompressionFormat format, int bytes) {
/* 235 */     if (ChunkRegionReadEvent.TYPE.isEnabled()) {
/* 236 */       (new ChunkRegionReadEvent(key, chunkPos, format, bytes)).commit();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onChunkRegionWrite(StorageKey key, ChunkPos chunkPos, ChunkCompressionFormat format, int bytes) {
/* 242 */     if (ChunkRegionWriteEvent.TYPE.isEnabled()) {
/* 243 */       (new ChunkRegionWriteEvent(key, chunkPos, format, bytes)).commit();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Finishable startWorldLoadProfiling() {
/* 250 */     if (!WorldLoadFinishedEvent.TYPE.isEnabled()) {
/* 251 */       return null;
/*     */     }
/* 253 */     WorldLoadFinishedEvent worldLoadFinishedEvent = new WorldLoadFinishedEvent();
/* 254 */     worldLoadFinishedEvent.begin();
/* 255 */     return success -> worldLoadFinishedEvent.commit();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Finishable startChunkGenerationProfiling(ChunkPos chunkPos, RegistryKey<World> world, String targetStatus) {
/* 262 */     if (!ChunkGenerationEvent.TYPE.isEnabled()) {
/* 263 */       return null;
/*     */     }
/* 265 */     ChunkGenerationEvent chunkGenerationEvent = new ChunkGenerationEvent(chunkPos, world, targetStatus);
/* 266 */     chunkGenerationEvent.begin();
/* 267 */     return success -> chunkGenerationEvent.commit();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Finishable startStructureGenerationProfiling(ChunkPos chunkPos, RegistryKey<World> world, RegistryEntry<Structure> structure) {
/* 274 */     if (!StructureGenerationEvent.TYPE.isEnabled()) {
/* 275 */       return null;
/*     */     }
/* 277 */     StructureGenerationEvent structureGenerationEvent = new StructureGenerationEvent(chunkPos, structure, world);
/* 278 */     structureGenerationEvent.begin();
/* 279 */     return success -> {
/*     */         structureGenerationEvent.success = success;
/*     */         structureGenerationEvent.commit();
/*     */       };
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\JfrProfiler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */