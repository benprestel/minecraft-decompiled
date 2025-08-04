/*     */ package net.minecraft.stat;
/*     */ 
/*     */ import com.google.common.collect.Sets;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.google.gson.JsonParseException;
/*     */ import com.mojang.datafixers.DataFixer;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.JsonOps;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.util.Collection;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.nbt.NbtHelper;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.StatisticsS2CPacket;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.util.StrictJsonParser;
/*     */ import net.minecraft.util.Util;
/*     */ import org.apache.commons.io.FileUtils;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ServerStatHandler
/*     */   extends StatHandler {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final Codec<Map<Stat<?>, Integer>> CODEC;
/*     */   private final MinecraftServer server;
/*     */   private final File file;
/*     */   
/*     */   private static <T> Codec<Map<Stat<?>, Integer>> createCodec(StatType<T> statType) {
/*  47 */     Codec<T> codec = statType.getRegistry().getCodec();
/*  48 */     Objects.requireNonNull(statType); Codec<Stat<?>> codec2 = codec.flatComapMap(statType::getOrCreateStat, stat -> (stat.getType() == statType) ? DataResult.success(stat.getValue()) : DataResult.error(()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  54 */     return (Codec<Map<Stat<?>, Integer>>)Codec.unboundedMap(codec2, (Codec)Codec.INT);
/*     */   }
/*     */ 
/*     */   
/*  58 */   private final Set<Stat<?>> pendingStats = Sets.newHashSet(); public ServerStatHandler(MinecraftServer server, File file) { this.server = server;
/*  59 */     this.file = file;
/*  60 */     if (file.isFile()) {
/*     */       try {
/*  62 */         parse(server.getDataFixer(), FileUtils.readFileToString(file));
/*  63 */       } catch (IOException iOException) {
/*  64 */         LOGGER.error("Couldn't read statistics file {}", file, iOException);
/*  65 */       } catch (JsonParseException jsonParseException) {
/*  66 */         LOGGER.error("Couldn't parse statistics file {}", file, jsonParseException);
/*     */       } 
/*     */     } }
/*     */ 
/*     */   
/*     */   public void save() {
/*     */     try {
/*  73 */       FileUtils.writeStringToFile(this.file, asString());
/*  74 */     } catch (IOException iOException) {
/*  75 */       LOGGER.error("Couldn't save stats", iOException);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStat(PlayerEntity player, Stat<?> stat, int value) {
/*  81 */     super.setStat(player, stat, value);
/*  82 */     this.pendingStats.add(stat);
/*     */   }
/*     */   
/*     */   private Set<Stat<?>> takePendingStats() {
/*  86 */     Set<Stat<?>> set = Sets.newHashSet(this.pendingStats);
/*  87 */     this.pendingStats.clear();
/*  88 */     return set;
/*     */   }
/*     */   
/*     */   public void parse(DataFixer dataFixer, String json) {
/*     */     try {
/*  93 */       JsonElement jsonElement = StrictJsonParser.parse(json);
/*  94 */       if (jsonElement.isJsonNull()) {
/*  95 */         LOGGER.error("Unable to parse Stat data from {}", this.file);
/*     */         
/*     */         return;
/*     */       } 
/*  99 */       Dynamic<JsonElement> dynamic = new Dynamic((DynamicOps)JsonOps.INSTANCE, jsonElement);
/* 100 */       dynamic = DataFixTypes.STATS.update(dataFixer, dynamic, NbtHelper.getDataVersion(dynamic, 1343));
/*     */       
/* 102 */       this.statMap.putAll(CODEC.parse(dynamic.get("stats").orElseEmptyMap())
/*     */           
/* 104 */           .resultOrPartial(string -> LOGGER.error("Failed to parse statistics for {}: {}", this.file, string))
/* 105 */           .orElse(Map.of()));
/*     */     }
/* 107 */     catch (JsonParseException jsonParseException) {
/* 108 */       LOGGER.error("Unable to parse Stat data from {}", this.file, jsonParseException);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected String asString() {
/* 113 */     JsonObject jsonObject = new JsonObject();
/* 114 */     jsonObject.add("stats", (JsonElement)CODEC.encodeStart((DynamicOps)JsonOps.INSTANCE, this.statMap).getOrThrow());
/* 115 */     jsonObject.addProperty("DataVersion", Integer.valueOf(SharedConstants.getGameVersion().dataVersion().id()));
/* 116 */     return jsonObject.toString();
/*     */   }
/*     */   
/*     */   public void updateStatSet() {
/* 120 */     this.pendingStats.addAll((Collection<? extends Stat<?>>)this.statMap.keySet());
/*     */   }
/*     */   
/*     */   public void sendStats(ServerPlayerEntity player) {
/* 124 */     Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap();
/*     */     
/* 126 */     for (Stat<?> stat : takePendingStats()) {
/* 127 */       object2IntOpenHashMap.put(stat, getStat(stat));
/*     */     }
/*     */     
/* 130 */     player.networkHandler.sendPacket((Packet)new StatisticsS2CPacket((Object2IntMap)object2IntOpenHashMap));
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = Codec.dispatchedMap(Registries.STAT_TYPE.getCodec(), Util.memoize(ServerStatHandler::createCodec)).xmap(statsByTypes -> {
/*     */           Map<Stat<?>, Integer> map = new HashMap<>();
/*     */           statsByTypes.forEach(());
/*     */           return (Function)map;
/*     */         }stats -> (Map)stats.entrySet().stream().collect(Collectors.groupingBy((), Util.toMap())));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\stat\ServerStatHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */