/*     */ package net.minecraft.advancement;
/*     */ 
/*     */ import com.google.gson.Gson;
/*     */ import com.google.gson.GsonBuilder;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonParseException;
/*     */ import com.mojang.datafixers.DataFixer;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.JsonOps;
/*     */ import java.io.IOException;
/*     */ import java.io.Reader;
/*     */ import java.io.Writer;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.advancement.criterion.Criterion;
/*     */ import net.minecraft.advancement.criterion.CriterionConditions;
/*     */ import net.minecraft.advancement.criterion.CriterionProgress;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.AdvancementUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.SelectAdvancementTabS2CPacket;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.server.PlayerManager;
/*     */ import net.minecraft.server.ServerAdvancementLoader;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.StrictJsonParser;
/*     */ import net.minecraft.util.path.PathUtil;
/*     */ import net.minecraft.world.GameRules;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class PlayerAdvancementTracker
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final Gson GSON = (new GsonBuilder()).setPrettyPrinting().create();
/*     */   private final PlayerManager playerManager;
/*     */   private final Path filePath;
/*     */   private AdvancementManager advancementManager;
/*     */   private final Map<AdvancementEntry, AdvancementProgress> progress;
/*     */   private final Set<AdvancementEntry> visibleAdvancements;
/*     */   private final Set<AdvancementEntry> progressUpdates;
/*     */   private final Set<PlacedAdvancement> updatedRoots;
/*     */   private ServerPlayerEntity owner;
/*     */   @Nullable
/*     */   private AdvancementEntry currentDisplayTab;
/*     */   private boolean dirty;
/*     */   private final Codec<ProgressMap> progressMapCodec;
/*     */   
/*     */   public PlayerAdvancementTracker(DataFixer dataFixer, PlayerManager playerManager, ServerAdvancementLoader advancementLoader, Path filePath, ServerPlayerEntity owner) {
/*  62 */     this.progress = new LinkedHashMap<>(); this.visibleAdvancements = new HashSet<>(); this.progressUpdates = new HashSet<>(); this.updatedRoots = new HashSet<>(); this.dirty = true; this.playerManager = playerManager;
/*  63 */     this.filePath = filePath;
/*  64 */     this.owner = owner;
/*  65 */     this.advancementManager = advancementLoader.getManager();
/*  66 */     int i = 1343;
/*  67 */     this.progressMapCodec = DataFixTypes.ADVANCEMENTS.createDataFixingCodec(ProgressMap.CODEC, dataFixer, 1343);
/*  68 */     load(advancementLoader);
/*     */   }
/*     */   
/*     */   public void setOwner(ServerPlayerEntity owner) {
/*  72 */     this.owner = owner;
/*     */   }
/*     */   
/*     */   public void clearCriteria() {
/*  76 */     for (Criterion<?> criterion : (Iterable<Criterion<?>>)Registries.CRITERION) {
/*  77 */       criterion.endTracking(this);
/*     */     }
/*     */   }
/*     */   
/*     */   public void reload(ServerAdvancementLoader advancementLoader) {
/*  82 */     clearCriteria();
/*  83 */     this.progress.clear();
/*  84 */     this.visibleAdvancements.clear();
/*  85 */     this.updatedRoots.clear();
/*  86 */     this.progressUpdates.clear();
/*  87 */     this.dirty = true;
/*  88 */     this.currentDisplayTab = null;
/*  89 */     this.advancementManager = advancementLoader.getManager();
/*  90 */     load(advancementLoader);
/*     */   }
/*     */   
/*     */   private void beginTrackingAllAdvancements(ServerAdvancementLoader advancementLoader) {
/*  94 */     for (AdvancementEntry advancementEntry : advancementLoader.getAdvancements()) {
/*  95 */       beginTracking(advancementEntry);
/*     */     }
/*     */   }
/*     */   
/*     */   private void rewardEmptyAdvancements(ServerAdvancementLoader advancementLoader) {
/* 100 */     for (AdvancementEntry advancementEntry : advancementLoader.getAdvancements()) {
/* 101 */       Advancement advancement = advancementEntry.value();
/* 102 */       if (advancement.criteria().isEmpty()) {
/* 103 */         grantCriterion(advancementEntry, "");
/* 104 */         advancement.rewards().apply(this.owner);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void load(ServerAdvancementLoader advancementLoader) {
/* 110 */     if (Files.isRegularFile(this.filePath, new java.nio.file.LinkOption[0])) {
/*     */ 
/*     */       
/*     */       try { 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 118 */         Reader reader = Files.newBufferedReader(this.filePath, StandardCharsets.UTF_8);
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         try { JsonElement jsonElement = StrictJsonParser.parse(reader);
/*     */ 
/*     */ 
/*     */           
/*     */           ProgressMap progressMap = (ProgressMap)this.progressMapCodec.parse((DynamicOps)JsonOps.INSTANCE, jsonElement).getOrThrow(JsonParseException::new);
/*     */ 
/*     */           
/*     */           loadProgressMap(advancementLoader, progressMap);
/*     */ 
/*     */           
/* 133 */           if (reader != null) reader.close();  } catch (Throwable throwable) { if (reader != null) try { reader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException|com.google.gson.JsonIOException exception)
/* 134 */       { LOGGER.error("Couldn't access player advancements in {}", this.filePath, exception); }
/* 135 */       catch (JsonParseException jsonParseException)
/* 136 */       { LOGGER.error("Couldn't parse player advancements in {}", this.filePath, jsonParseException); }
/*     */     
/*     */     }
/*     */     
/* 140 */     rewardEmptyAdvancements(advancementLoader);
/* 141 */     beginTrackingAllAdvancements(advancementLoader);
/*     */   }
/*     */   
/*     */   public void save() {
/* 145 */     JsonElement jsonElement = (JsonElement)this.progressMapCodec.encodeStart((DynamicOps)JsonOps.INSTANCE, createProgressMap()).getOrThrow();
/*     */     
/*     */     try {
/* 148 */       PathUtil.createDirectories(this.filePath.getParent());
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 153 */       Writer writer = Files.newBufferedWriter(this.filePath, StandardCharsets.UTF_8, new java.nio.file.OpenOption[0]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try { GSON.toJson(jsonElement, GSON.newJsonWriter(writer));
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 165 */         if (writer != null) writer.close();  } catch (Throwable throwable) { if (writer != null)
/*     */           try { writer.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }
/*     */     
/* 168 */     } catch (IOException|com.google.gson.JsonIOException exception) {
/* 169 */       LOGGER.error("Couldn't save player advancements to {}", this.filePath, exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void loadProgressMap(ServerAdvancementLoader loader, ProgressMap progressMap) {
/* 174 */     progressMap.forEach((id, progress) -> {
/*     */           AdvancementEntry advancementEntry = serverAdvancementLoader.get(id);
/*     */           if (advancementEntry == null) {
/*     */             LOGGER.warn("Ignored advancement '{}' in progress file {} - it doesn't exist anymore?", id, this.filePath);
/*     */             return;
/*     */           } 
/*     */           initProgress(advancementEntry, progress);
/*     */           this.progressUpdates.add(advancementEntry);
/*     */           onStatusUpdate(advancementEntry);
/*     */         });
/*     */   }
/*     */   
/*     */   private ProgressMap createProgressMap() {
/* 187 */     Map<Identifier, AdvancementProgress> map = new LinkedHashMap<>();
/* 188 */     this.progress.forEach((entry, progress) -> {
/*     */           if (progress.isAnyObtained()) {
/*     */             map.put(entry.id(), progress);
/*     */           }
/*     */         });
/* 193 */     return new ProgressMap(map);
/*     */   }
/*     */   
/*     */   public boolean grantCriterion(AdvancementEntry advancement, String criterionName) {
/* 197 */     boolean bl = false;
/* 198 */     AdvancementProgress advancementProgress = getProgress(advancement);
/* 199 */     boolean bl2 = advancementProgress.isDone();
/* 200 */     if (advancementProgress.obtain(criterionName)) {
/* 201 */       endTrackingCompleted(advancement);
/* 202 */       this.progressUpdates.add(advancement);
/* 203 */       bl = true;
/* 204 */       if (!bl2 && advancementProgress.isDone()) {
/* 205 */         advancement.value().rewards().apply(this.owner);
/* 206 */         advancement.value().display().ifPresent(display -> {
/*     */               if (display.shouldAnnounceToChat() && this.owner.getWorld().getGameRules().getBoolean(GameRules.ANNOUNCE_ADVANCEMENTS)) {
/*     */                 this.playerManager.broadcast((Text)display.getFrame().getChatAnnouncementText(advancementEntry, this.owner), false);
/*     */               }
/*     */             });
/*     */       } 
/*     */     } 
/*     */     
/* 214 */     if (!bl2 && advancementProgress.isDone()) {
/* 215 */       onStatusUpdate(advancement);
/*     */     }
/*     */     
/* 218 */     return bl;
/*     */   }
/*     */   
/*     */   public boolean revokeCriterion(AdvancementEntry advancement, String criterionName) {
/* 222 */     boolean bl = false;
/* 223 */     AdvancementProgress advancementProgress = getProgress(advancement);
/* 224 */     boolean bl2 = advancementProgress.isDone();
/* 225 */     if (advancementProgress.reset(criterionName)) {
/* 226 */       beginTracking(advancement);
/* 227 */       this.progressUpdates.add(advancement);
/* 228 */       bl = true;
/*     */     } 
/*     */     
/* 231 */     if (bl2 && !advancementProgress.isDone()) {
/* 232 */       onStatusUpdate(advancement);
/*     */     }
/*     */     
/* 235 */     return bl;
/*     */   }
/*     */   
/*     */   private void onStatusUpdate(AdvancementEntry advancement) {
/* 239 */     PlacedAdvancement placedAdvancement = this.advancementManager.get(advancement);
/* 240 */     if (placedAdvancement != null) {
/* 241 */       this.updatedRoots.add(placedAdvancement.getRoot());
/*     */     }
/*     */   }
/*     */   
/*     */   private void beginTracking(AdvancementEntry advancement) {
/* 246 */     AdvancementProgress advancementProgress = getProgress(advancement);
/* 247 */     if (advancementProgress.isDone())
/* 248 */       return;  for (Map.Entry<String, AdvancementCriterion<?>> entry : advancement.value().criteria().entrySet()) {
/* 249 */       CriterionProgress criterionProgress = advancementProgress.getCriterionProgress(entry.getKey());
/* 250 */       if (criterionProgress == null || criterionProgress.isObtained())
/* 251 */         continue;  beginTracking(advancement, entry.getKey(), (AdvancementCriterion<CriterionConditions>)entry.getValue());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private <T extends CriterionConditions> void beginTracking(AdvancementEntry advancement, String id, AdvancementCriterion<T> criterion) {
/* 258 */     criterion.trigger().beginTrackingCondition(this, new Criterion.ConditionsContainer((CriterionConditions)criterion.conditions(), advancement, id));
/*     */   }
/*     */   
/*     */   private void endTrackingCompleted(AdvancementEntry advancement) {
/* 262 */     AdvancementProgress advancementProgress = getProgress(advancement);
/*     */     
/* 264 */     for (Map.Entry<String, AdvancementCriterion<?>> entry : advancement.value().criteria().entrySet()) {
/* 265 */       CriterionProgress criterionProgress = advancementProgress.getCriterionProgress(entry.getKey());
/* 266 */       if (criterionProgress == null || (!criterionProgress.isObtained() && !advancementProgress.isDone()))
/* 267 */         continue;  endTrackingCompleted(advancement, entry.getKey(), (AdvancementCriterion<CriterionConditions>)entry.getValue());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private <T extends CriterionConditions> void endTrackingCompleted(AdvancementEntry advancement, String id, AdvancementCriterion<T> criterion) {
/* 273 */     criterion.trigger().endTrackingCondition(this, new Criterion.ConditionsContainer((CriterionConditions)criterion.conditions(), advancement, id));
/*     */   }
/*     */   
/*     */   public void sendUpdate(ServerPlayerEntity player, boolean showToast) {
/* 277 */     if (this.dirty || !this.updatedRoots.isEmpty() || !this.progressUpdates.isEmpty()) {
/* 278 */       Map<Identifier, AdvancementProgress> map = new HashMap<>();
/* 279 */       Set<AdvancementEntry> set = new HashSet<>();
/* 280 */       Set<Identifier> set2 = new HashSet<>();
/*     */       
/* 282 */       for (PlacedAdvancement placedAdvancement : this.updatedRoots) {
/* 283 */         calculateDisplay(placedAdvancement, set, set2);
/*     */       }
/*     */       
/* 286 */       this.updatedRoots.clear();
/*     */       
/* 288 */       for (AdvancementEntry advancementEntry : this.progressUpdates) {
/* 289 */         if (this.visibleAdvancements.contains(advancementEntry)) {
/* 290 */           map.put(advancementEntry.id(), this.progress.get(advancementEntry));
/*     */         }
/*     */       } 
/*     */       
/* 294 */       this.progressUpdates.clear();
/* 295 */       if (!map.isEmpty() || !set.isEmpty() || !set2.isEmpty()) {
/* 296 */         player.networkHandler.sendPacket((Packet)new AdvancementUpdateS2CPacket(this.dirty, set, set2, map, showToast));
/*     */       }
/*     */     } 
/*     */     
/* 300 */     this.dirty = false;
/*     */   }
/*     */   
/*     */   public void setDisplayTab(@Nullable AdvancementEntry advancement) {
/* 304 */     AdvancementEntry advancementEntry = this.currentDisplayTab;
/* 305 */     if (advancement != null && advancement.value().isRoot() && advancement.value().display().isPresent()) {
/* 306 */       this.currentDisplayTab = advancement;
/*     */     } else {
/* 308 */       this.currentDisplayTab = null;
/*     */     } 
/*     */     
/* 311 */     if (advancementEntry != this.currentDisplayTab) {
/* 312 */       this.owner.networkHandler.sendPacket((Packet)new SelectAdvancementTabS2CPacket((this.currentDisplayTab == null) ? null : this.currentDisplayTab.id()));
/*     */     }
/*     */   }
/*     */   
/*     */   public AdvancementProgress getProgress(AdvancementEntry advancement) {
/* 317 */     AdvancementProgress advancementProgress = this.progress.get(advancement);
/* 318 */     if (advancementProgress == null) {
/* 319 */       advancementProgress = new AdvancementProgress();
/* 320 */       initProgress(advancement, advancementProgress);
/*     */     } 
/*     */     
/* 323 */     return advancementProgress;
/*     */   }
/*     */   
/*     */   private void initProgress(AdvancementEntry advancement, AdvancementProgress progress) {
/* 327 */     progress.init(advancement.value().requirements());
/* 328 */     this.progress.put(advancement, progress);
/*     */   }
/*     */   
/*     */   private void calculateDisplay(PlacedAdvancement root, Set<AdvancementEntry> added, Set<Identifier> removed) {
/* 332 */     AdvancementDisplays.calculateDisplay(root, advancement -> getProgress(advancement.getAdvancementEntry()).isDone(), (advancement, displayed) -> {
/*     */           AdvancementEntry advancementEntry = advancement.getAdvancementEntry();
/*     */           if (displayed) {
/*     */             if (this.visibleAdvancements.add(advancementEntry)) {
/*     */               set.add(advancementEntry);
/*     */               if (this.progress.containsKey(advancementEntry))
/*     */                 this.progressUpdates.add(advancementEntry); 
/*     */             } 
/*     */           } else if (this.visibleAdvancements.remove(advancementEntry)) {
/*     */             set2.add(advancementEntry.id());
/*     */           } 
/*     */         });
/*     */   }
/*     */   
/*     */   private static final class ProgressMap
/*     */     extends Record {
/*     */     private final Map<Identifier, AdvancementProgress> map;
/*     */     public static final Codec<ProgressMap> CODEC = Codec.unboundedMap(Identifier.CODEC, AdvancementProgress.CODEC).xmap(ProgressMap::new, ProgressMap::map);
/*     */     
/*     */     ProgressMap(Map<Identifier, AdvancementProgress> map) {
/*     */       this.map = map;
/*     */     }
/*     */     
/*     */     public void forEach(BiConsumer<Identifier, AdvancementProgress> consumer) {
/* 356 */       this.map.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(entry -> biConsumer.accept((Identifier)entry.getKey(), (AdvancementProgress)entry.getValue()));
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/advancement/PlayerAdvancementTracker$ProgressMap;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/advancement/PlayerAdvancementTracker$ProgressMap;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/advancement/PlayerAdvancementTracker$ProgressMap;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/advancement/PlayerAdvancementTracker$ProgressMap;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/advancement/PlayerAdvancementTracker$ProgressMap;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/advancement/PlayerAdvancementTracker$ProgressMap;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Map<Identifier, AdvancementProgress> map() {
/*     */       return this.map;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\PlayerAdvancementTracker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */