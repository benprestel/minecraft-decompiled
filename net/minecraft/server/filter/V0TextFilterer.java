/*     */ package net.minecraft.server.filter;
/*     */ 
/*     */ import com.google.gson.JsonArray;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.net.HttpURLConnection;
/*     */ import java.net.URI;
/*     */ import java.net.URL;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.util.Base64;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.ExecutorService;
/*     */ import net.minecraft.network.message.FilterMask;
/*     */ import net.minecraft.util.JsonHelper;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class V0TextFilterer
/*     */   extends AbstractTextFilterer
/*     */ {
/*     */   private static final String CHAT_ENDPOINT = "v1/chat";
/*     */   final URL joinEndpoint;
/*     */   final ProfileEncoder joinEncoder;
/*     */   final URL leaveEndpoint;
/*     */   final ProfileEncoder leaveEncoder;
/*     */   private final String apiKey;
/*     */   
/*     */   private V0TextFilterer(URL chatEndpoint, AbstractTextFilterer.MessageEncoder messageEncoder, URL joinEndpoint, ProfileEncoder joinEncoder, URL leaveEndpoint, ProfileEncoder leaveEncoder, String apiKey, AbstractTextFilterer.HashIgnorer ignorer, ExecutorService threadPool) {
/*  38 */     super(chatEndpoint, messageEncoder, ignorer, threadPool);
/*  39 */     this.joinEndpoint = joinEndpoint;
/*  40 */     this.joinEncoder = joinEncoder;
/*  41 */     this.leaveEndpoint = leaveEndpoint;
/*  42 */     this.leaveEncoder = leaveEncoder;
/*  43 */     this.apiKey = apiKey;
/*     */   }
/*     */   @Nullable
/*     */   public static AbstractTextFilterer load(String config) {
/*     */     try {
/*     */       AbstractTextFilterer.MessageEncoder messageEncoder;
/*  49 */       JsonObject jsonObject = JsonHelper.deserialize(config);
/*  50 */       URI uRI = new URI(JsonHelper.getString(jsonObject, "apiServer"));
/*  51 */       String string = JsonHelper.getString(jsonObject, "apiKey");
/*  52 */       if (string.isEmpty()) {
/*  53 */         throw new IllegalArgumentException("Missing API key");
/*     */       }
/*  55 */       int i = JsonHelper.getInt(jsonObject, "ruleId", 1);
/*  56 */       String string2 = JsonHelper.getString(jsonObject, "serverId", "");
/*  57 */       String string3 = JsonHelper.getString(jsonObject, "roomId", "Java:Chat");
/*  58 */       int j = JsonHelper.getInt(jsonObject, "hashesToDrop", -1);
/*  59 */       int k = JsonHelper.getInt(jsonObject, "maxConcurrentRequests", 7);
/*  60 */       JsonObject jsonObject2 = JsonHelper.getObject(jsonObject, "endpoints", null);
/*  61 */       String string4 = getEndpointPath(jsonObject2, "chat", "v1/chat");
/*  62 */       boolean bl = string4.equals("v1/chat");
/*  63 */       URL uRL = uRI.resolve("/" + string4).toURL();
/*  64 */       URL uRL2 = resolveEndpoint(uRI, jsonObject2, "join", "v1/join");
/*  65 */       URL uRL3 = resolveEndpoint(uRI, jsonObject2, "leave", "v1/leave");
/*  66 */       ProfileEncoder profileEncoder = profile -> {
/*     */           JsonObject jsonObject = new JsonObject();
/*     */           
/*     */           jsonObject.addProperty("server", string);
/*     */           jsonObject.addProperty("room", string2);
/*     */           jsonObject.addProperty("user_id", profile.getId().toString());
/*     */           jsonObject.addProperty("user_display_name", profile.getName());
/*     */           return jsonObject;
/*     */         };
/*  75 */       if (bl) {
/*  76 */         messageEncoder = ((profile, message) -> {
/*     */             JsonObject jsonObject = new JsonObject();
/*     */             jsonObject.addProperty("rule", Integer.valueOf(i));
/*     */             jsonObject.addProperty("server", string);
/*     */             jsonObject.addProperty("room", string2);
/*     */             jsonObject.addProperty("player", profile.getId().toString());
/*     */             jsonObject.addProperty("player_display_name", profile.getName());
/*     */             jsonObject.addProperty("text", message);
/*     */             jsonObject.addProperty("language", "*");
/*     */             return jsonObject;
/*     */           });
/*     */       } else {
/*  88 */         String string5 = String.valueOf(i);
/*  89 */         messageEncoder = ((profile, message) -> {
/*     */             JsonObject jsonObject = new JsonObject();
/*     */             
/*     */             jsonObject.addProperty("rule_id", string);
/*     */             jsonObject.addProperty("category", string2);
/*     */             jsonObject.addProperty("subcategory", string3);
/*     */             jsonObject.addProperty("user_id", profile.getId().toString());
/*     */             jsonObject.addProperty("user_display_name", profile.getName());
/*     */             jsonObject.addProperty("text", message);
/*     */             jsonObject.addProperty("language", "*");
/*     */             return jsonObject;
/*     */           });
/*     */       } 
/* 102 */       AbstractTextFilterer.HashIgnorer hashIgnorer = AbstractTextFilterer.HashIgnorer.dropHashes(j);
/* 103 */       ExecutorService executorService = newThreadPool(k);
/* 104 */       String string6 = Base64.getEncoder().encodeToString(string.getBytes(StandardCharsets.US_ASCII));
/* 105 */       return new V0TextFilterer(uRL, messageEncoder, uRL2, profileEncoder, uRL3, profileEncoder, string6, hashIgnorer, executorService);
/*     */     }
/* 107 */     catch (Exception exception) {
/* 108 */       LOGGER.warn("Failed to parse chat filter config {}", config, exception);
/* 109 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public TextStream createFilterer(GameProfile profile) {
/* 115 */     return new AbstractTextFilterer.StreamImpl(this, profile)
/*     */       {
/*     */         public void onConnect() {
/* 118 */           this.field_52359.sendJoinOrLeaveRequest(this.gameProfile, this.field_52359.joinEndpoint, this.field_52359.joinEncoder, this.executor);
/*     */         }
/*     */ 
/*     */         
/*     */         public void onDisconnect() {
/* 123 */           this.field_52359.sendJoinOrLeaveRequest(this.gameProfile, this.field_52359.leaveEndpoint, this.field_52359.leaveEncoder, this.executor);
/*     */         }
/*     */       };
/*     */   } @FunctionalInterface
/*     */   private static interface ProfileEncoder {
/*     */     JsonObject encode(GameProfile param1GameProfile); } void sendJoinOrLeaveRequest(GameProfile gameProfile, URL endpoint, ProfileEncoder profileEncoder, Executor executor) {
/* 129 */     executor.execute(() -> {
/*     */           JsonObject jsonObject = profileEncoder.encode(gameProfile);
/*     */           
/*     */           try {
/*     */             sendRequest(jsonObject, uRL);
/* 134 */           } catch (Exception exception) {
/*     */             LOGGER.warn("Failed to send join/leave packet to {} for player {}", new Object[] { uRL, gameProfile, exception });
/*     */           } 
/*     */         });
/*     */   }
/*     */   
/*     */   private void sendRequest(JsonObject payload, URL endpoint) throws IOException {
/* 141 */     HttpURLConnection httpURLConnection = openConnection(payload, endpoint);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 146 */     InputStream inputStream = httpURLConnection.getInputStream();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try { discardRestOfInput(inputStream);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 158 */       if (inputStream != null) inputStream.close();  }
/*     */     catch (Throwable throwable) { if (inputStream != null)
/*     */         try {
/*     */           inputStream.close();
/*     */         } catch (Throwable throwable1) {
/*     */           throwable.addSuppressed(throwable1);
/*     */         }   throw throwable; }
/* 165 */      } protected void addAuthentication(HttpURLConnection connection) { connection.setRequestProperty("Authorization", "Basic " + this.apiKey); }
/*     */ 
/*     */ 
/*     */   
/*     */   protected FilteredMessage filter(String raw, AbstractTextFilterer.HashIgnorer hashIgnorer, JsonObject response) {
/* 170 */     boolean bl = JsonHelper.getBoolean(response, "response", false);
/* 171 */     if (bl) {
/* 172 */       return FilteredMessage.permitted(raw);
/*     */     }
/* 174 */     String string = JsonHelper.getString(response, "hashed", null);
/* 175 */     if (string == null) {
/* 176 */       return FilteredMessage.censored(raw);
/*     */     }
/* 178 */     JsonArray jsonArray = JsonHelper.getArray(response, "hashes");
/* 179 */     FilterMask filterMask = createFilterMask(raw, jsonArray, hashIgnorer);
/* 180 */     return new FilteredMessage(raw, filterMask);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\filter\V0TextFilterer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */