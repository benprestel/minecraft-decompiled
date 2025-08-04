/*     */ package net.minecraft.util;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.google.common.io.Files;
/*     */ import com.google.gson.Gson;
/*     */ import com.google.gson.GsonBuilder;
/*     */ import com.google.gson.JsonArray;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.authlib.GameProfileRepository;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.File;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.IOException;
/*     */ import java.io.Reader;
/*     */ import java.io.Writer;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.text.DateFormat;
/*     */ import java.text.ParseException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Calendar;
/*     */ import java.util.Comparator;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.atomic.AtomicLong;
/*     */ import java.util.stream.Stream;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class UserCache {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int MAX_SAVED_ENTRIES = 1000;
/*     */   private static final int field_29789 = 1;
/*     */   private static boolean useRemote;
/*     */   private final Map<String, Entry> byName;
/*     */   private final Map<UUID, Entry> byUuid;
/*     */   private final Map<String, CompletableFuture<Optional<GameProfile>>> pendingRequests;
/*     */   private final GameProfileRepository profileRepository;
/*     */   private final Gson gson;
/*     */   private final File cacheFile;
/*     */   private final AtomicLong accessCount;
/*     */   @Nullable
/*     */   private Executor executor;
/*     */   
/*     */   public UserCache(GameProfileRepository profileRepository, File cacheFile) {
/*  56 */     this.byName = Maps.newConcurrentMap(); this.byUuid = Maps.newConcurrentMap(); this.pendingRequests = Maps.newConcurrentMap(); this.gson = (new GsonBuilder()).create(); this.accessCount = new AtomicLong(); this.profileRepository = profileRepository;
/*  57 */     this.cacheFile = cacheFile;
/*  58 */     Lists.reverse(load()).forEach(this::add);
/*     */   }
/*     */   
/*     */   private void add(Entry entry) {
/*  62 */     GameProfile gameProfile = entry.getProfile();
/*  63 */     entry.setLastAccessed(incrementAndGetAccessCount());
/*  64 */     this.byName.put(gameProfile.getName().toLowerCase(Locale.ROOT), entry);
/*  65 */     this.byUuid.put(gameProfile.getId(), entry);
/*     */   }
/*     */   
/*     */   private static Optional<GameProfile> findProfileByName(GameProfileRepository repository, String name) {
/*  69 */     if (!StringHelper.isValidPlayerName(name)) {
/*  70 */       return getOfflinePlayerProfile(name);
/*     */     }
/*  72 */     Optional<GameProfile> optional = repository.findProfileByName(name);
/*  73 */     return optional.isEmpty() ? getOfflinePlayerProfile(name) : optional;
/*     */   }
/*     */ 
/*     */   
/*     */   private static Optional<GameProfile> getOfflinePlayerProfile(String name) {
/*  78 */     return shouldUseRemote() ? Optional.empty() : Optional.of(Uuids.getOfflinePlayerProfile(name));
/*     */   }
/*     */   
/*     */   public static void setUseRemote(boolean value) {
/*  82 */     useRemote = value;
/*     */   }
/*     */   
/*     */   private static boolean shouldUseRemote() {
/*  86 */     return useRemote;
/*     */   }
/*     */   
/*     */   public void add(GameProfile profile) {
/*  90 */     Calendar calendar = Calendar.getInstance();
/*  91 */     calendar.setTime(new Date());
/*  92 */     calendar.add(2, 1);
/*  93 */     Date date = calendar.getTime();
/*  94 */     Entry entry = new Entry(profile, date);
/*  95 */     add(entry);
/*  96 */     save();
/*     */   }
/*     */   
/*     */   private long incrementAndGetAccessCount() {
/* 100 */     return this.accessCount.incrementAndGet();
/*     */   }
/*     */   public Optional<GameProfile> findByName(String name) {
/*     */     Optional<GameProfile> optional;
/* 104 */     String string = name.toLowerCase(Locale.ROOT);
/* 105 */     Entry entry = this.byName.get(string);
/* 106 */     boolean bl = false;
/* 107 */     if (entry != null && (new Date()).getTime() >= entry.expirationDate.getTime()) {
/* 108 */       this.byUuid.remove(entry.getProfile().getId());
/* 109 */       this.byName.remove(entry.getProfile().getName().toLowerCase(Locale.ROOT));
/* 110 */       bl = true;
/* 111 */       entry = null;
/*     */     } 
/*     */ 
/*     */     
/* 115 */     if (entry != null) {
/* 116 */       entry.setLastAccessed(incrementAndGetAccessCount());
/* 117 */       optional = Optional.of(entry.getProfile());
/*     */     } else {
/* 119 */       optional = findProfileByName(this.profileRepository, string);
/* 120 */       if (optional.isPresent()) {
/* 121 */         add(optional.get());
/* 122 */         bl = false;
/*     */       } 
/*     */     } 
/*     */     
/* 126 */     if (bl) {
/* 127 */       save();
/*     */     }
/*     */     
/* 130 */     return optional;
/*     */   }
/*     */   
/*     */   public CompletableFuture<Optional<GameProfile>> findByNameAsync(String username) {
/* 134 */     if (this.executor == null) {
/* 135 */       throw new IllegalStateException("No executor");
/*     */     }
/* 137 */     CompletableFuture<Optional<GameProfile>> completableFuture = this.pendingRequests.get(username);
/* 138 */     if (completableFuture != null) {
/* 139 */       return completableFuture;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 144 */     CompletableFuture<Optional<GameProfile>> completableFuture2 = CompletableFuture.<Optional<GameProfile>>supplyAsync(() -> findByName(string), Util.getMainWorkerExecutor().named("getProfile")).whenCompleteAsync((profile, throwable) -> this.pendingRequests.remove(string), this.executor);
/* 145 */     this.pendingRequests.put(username, completableFuture2);
/* 146 */     return completableFuture2;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<GameProfile> getByUuid(UUID uuid) {
/* 152 */     Entry entry = this.byUuid.get(uuid);
/* 153 */     if (entry == null) {
/* 154 */       return Optional.empty();
/*     */     }
/* 156 */     entry.setLastAccessed(incrementAndGetAccessCount());
/* 157 */     return Optional.of(entry.getProfile());
/*     */   }
/*     */ 
/*     */   
/*     */   public void setExecutor(Executor executor) {
/* 162 */     this.executor = executor;
/*     */   }
/*     */   
/*     */   public void clearExecutor() {
/* 166 */     this.executor = null;
/*     */   }
/*     */   
/*     */   private static DateFormat getDateFormat() {
/* 170 */     return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z", Locale.ROOT);
/*     */   }
/*     */   
/*     */   public List<Entry> load() {
/* 174 */     List<Entry> list = Lists.newArrayList();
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
/* 190 */     try { Reader reader = Files.newReader(this.cacheFile, StandardCharsets.UTF_8);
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
/*     */       try { JsonArray jsonArray = (JsonArray)this.gson.fromJson(reader, JsonArray.class);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         if (jsonArray == null)
/* 213 */         { List<Entry> list1 = list;
/* 214 */           if (reader != null) reader.close();  return list1; }  DateFormat dateFormat = getDateFormat(); jsonArray.forEach(json -> { Objects.requireNonNull(list); entryFromJson(json, dateFormat).ifPresent(list::add); }); if (reader != null) reader.close();  } catch (Throwable throwable) { if (reader != null) try { reader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (FileNotFoundException fileNotFoundException) {  }
/* 215 */     catch (IOException|com.google.gson.JsonParseException exception)
/* 216 */     { LOGGER.warn("Failed to load profile cache {}", this.cacheFile, exception); }
/*     */     
/*     */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save() {
/* 223 */     JsonArray jsonArray = new JsonArray();
/* 224 */     DateFormat dateFormat = getDateFormat();
/* 225 */     getLastAccessedEntries(1000).forEach(entry -> jsonArray.add(entryToJson(entry, dateFormat)));
/* 226 */     String string = this.gson.toJson((JsonElement)jsonArray);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 233 */     try { Writer writer = Files.newWriter(this.cacheFile, StandardCharsets.UTF_8);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try { writer.write(string);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 248 */         if (writer != null) writer.close();  } catch (Throwable throwable) { if (writer != null) try { writer.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException iOException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private Stream<Entry> getLastAccessedEntries(int limit) {
/* 253 */     return ImmutableList.copyOf(this.byUuid.values()).stream().sorted(Comparator.<Entry, Comparable>comparing(Entry::getLastAccessed).reversed()).limit(limit);
/*     */   }
/*     */   
/*     */   private static JsonElement entryToJson(Entry entry, DateFormat dateFormat) {
/* 257 */     JsonObject jsonObject = new JsonObject();
/* 258 */     jsonObject.addProperty("name", entry.getProfile().getName());
/* 259 */     jsonObject.addProperty("uuid", entry.getProfile().getId().toString());
/* 260 */     jsonObject.addProperty("expiresOn", dateFormat.format(entry.getExpirationDate()));
/* 261 */     return (JsonElement)jsonObject;
/*     */   }
/*     */   
/*     */   private static Optional<Entry> entryFromJson(JsonElement json, DateFormat dateFormat) {
/* 265 */     if (json.isJsonObject()) {
/* 266 */       UUID uUID; JsonObject jsonObject = json.getAsJsonObject();
/* 267 */       JsonElement jsonElement = jsonObject.get("name");
/* 268 */       JsonElement jsonElement2 = jsonObject.get("uuid");
/* 269 */       JsonElement jsonElement3 = jsonObject.get("expiresOn");
/* 270 */       if (jsonElement == null || jsonElement2 == null)
/*     */       {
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
/* 294 */         return Optional.empty(); }  String string = jsonElement2.getAsString(); String string2 = jsonElement.getAsString(); Date date = null; if (jsonElement3 != null)
/*     */         try { date = dateFormat.parse(jsonElement3.getAsString()); } catch (ParseException parseException) {}  if (string2 == null || string == null || date == null)
/*     */         return Optional.empty();  try { uUID = UUID.fromString(string); } catch (Throwable throwable) { return Optional.empty(); }  return Optional.of(new Entry(new GameProfile(uUID, string2), date));
/* 297 */     }  return Optional.empty();
/*     */   }
/*     */   
/*     */   private static class Entry
/*     */   {
/*     */     private final GameProfile profile;
/*     */     final Date expirationDate;
/*     */     private volatile long lastAccessed;
/*     */     
/*     */     Entry(GameProfile profile, Date expirationDate) {
/* 307 */       this.profile = profile;
/* 308 */       this.expirationDate = expirationDate;
/*     */     }
/*     */     
/*     */     public GameProfile getProfile() {
/* 312 */       return this.profile;
/*     */     }
/*     */     
/*     */     public Date getExpirationDate() {
/* 316 */       return this.expirationDate;
/*     */     }
/*     */     
/*     */     public void setLastAccessed(long lastAccessed) {
/* 320 */       this.lastAccessed = lastAccessed;
/*     */     }
/*     */     
/*     */     public long getLastAccessed() {
/* 324 */       return this.lastAccessed;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\UserCache.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */