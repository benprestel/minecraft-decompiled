/*     */ package net.minecraft.server;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.google.common.io.Files;
/*     */ import com.google.gson.Gson;
/*     */ import com.google.gson.GsonBuilder;
/*     */ import com.google.gson.JsonArray;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.BufferedWriter;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.util.JsonHelper;
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public abstract class ServerConfigList<K, V extends ServerConfigEntry<K>> {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final Gson GSON = (new GsonBuilder()).setPrettyPrinting().create();
/*     */   private final File file;
/*     */   private final Map<String, V> map;
/*     */   
/*     */   public ServerConfigList(File file) {
/*  32 */     this.map = Maps.newHashMap(); this.file = file;
/*     */   }
/*     */   
/*     */   public File getFile() {
/*  36 */     return this.file;
/*     */   }
/*     */   
/*     */   public void add(V entry) {
/*  40 */     this.map.put(toString(entry.getKey()), entry);
/*     */     
/*     */     try {
/*  43 */       save();
/*  44 */     } catch (IOException iOException) {
/*  45 */       LOGGER.warn("Could not save the list after adding a user.", iOException);
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public V get(K key) {
/*  51 */     removeInvalidEntries();
/*  52 */     return this.map.get(toString(key));
/*     */   }
/*     */   
/*     */   public void remove(K key) {
/*  56 */     this.map.remove(toString(key));
/*     */     
/*     */     try {
/*  59 */       save();
/*  60 */     } catch (IOException iOException) {
/*  61 */       LOGGER.warn("Could not save the list after removing a user.", iOException);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void remove(ServerConfigEntry<K> entry) {
/*  66 */     remove(entry.getKey());
/*     */   }
/*     */   
/*     */   public String[] getNames() {
/*  70 */     return (String[])this.map.keySet().toArray((Object[])new String[0]);
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/*  74 */     return (this.map.size() < 1);
/*     */   }
/*     */   
/*     */   protected String toString(K profile) {
/*  78 */     return profile.toString();
/*     */   }
/*     */   
/*     */   protected boolean contains(K object) {
/*  82 */     return this.map.containsKey(toString(object));
/*     */   }
/*     */   
/*     */   private void removeInvalidEntries() {
/*  86 */     List<K> list = Lists.newArrayList();
/*     */     
/*  88 */     for (ServerConfigEntry<K> serverConfigEntry : this.map.values()) {
/*  89 */       if (serverConfigEntry.isInvalid()) {
/*  90 */         list.add(serverConfigEntry.getKey());
/*     */       }
/*     */     } 
/*     */     
/*  94 */     for (K object : list) {
/*  95 */       this.map.remove(toString(object));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Collection<V> values() {
/* 102 */     return this.map.values();
/*     */   }
/*     */   
/*     */   public void save() throws IOException {
/* 106 */     JsonArray jsonArray = new JsonArray();
/* 107 */     Objects.requireNonNull(jsonArray); this.map.values().stream().map(entry -> { Objects.requireNonNull(entry); return (JsonObject)Util.make(new JsonObject(), entry::write); }).forEach(jsonArray::add);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 112 */     BufferedWriter bufferedWriter = Files.newWriter(this.file, StandardCharsets.UTF_8);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try { GSON.toJson((JsonElement)jsonArray, GSON.newJsonWriter(bufferedWriter));
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 124 */       if (bufferedWriter != null) bufferedWriter.close();  }
/*     */     catch (Throwable throwable) { if (bufferedWriter != null)
/*     */         try { bufferedWriter.close(); }
/*     */         catch (Throwable throwable1)
/*     */         { throwable.addSuppressed(throwable1); }
/*     */           throw throwable; }
/* 130 */      } public void load() throws IOException { if (!this.file.exists()) {
/*     */       return;
/*     */     }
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
/* 148 */     BufferedReader bufferedReader = Files.newReader(this.file, StandardCharsets.UTF_8);
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*     */       this.map.clear();
/*     */ 
/*     */       
/*     */       JsonArray jsonArray = (JsonArray)GSON.fromJson(bufferedReader, JsonArray.class);
/*     */ 
/*     */       
/*     */       if (jsonArray == null)
/* 160 */       { if (bufferedReader != null) bufferedReader.close();  return; }  for (JsonElement jsonElement : jsonArray) { JsonObject jsonObject = JsonHelper.asObject(jsonElement, "entry"); ServerConfigEntry<K> serverConfigEntry = fromJson(jsonObject); if (serverConfigEntry.getKey() != null) this.map.put(toString(serverConfigEntry.getKey()), (V)serverConfigEntry);  }  if (bufferedReader != null) bufferedReader.close(); 
/*     */     } catch (Throwable throwable) {
/*     */       if (bufferedReader != null)
/*     */         try {
/*     */           bufferedReader.close();
/*     */         } catch (Throwable throwable1) {
/*     */           throwable.addSuppressed(throwable1);
/*     */         }  
/*     */       throw throwable;
/*     */     }  }
/*     */ 
/*     */   
/*     */   protected abstract ServerConfigEntry<K> fromJson(JsonObject paramJsonObject);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\ServerConfigList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */