/*     */ package net.minecraft.server.filter;
/*     */ 
/*     */ import com.google.gson.JsonArray;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.microsoft.aad.msal4j.ClientCredentialFactory;
/*     */ import com.microsoft.aad.msal4j.ClientCredentialParameters;
/*     */ import com.microsoft.aad.msal4j.ConfidentialClientApplication;
/*     */ import com.microsoft.aad.msal4j.IAuthenticationResult;
/*     */ import com.microsoft.aad.msal4j.IClientCertificate;
/*     */ import com.microsoft.aad.msal4j.IClientCredential;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import java.io.InputStream;
/*     */ import java.net.HttpURLConnection;
/*     */ import java.net.MalformedURLException;
/*     */ import java.net.URI;
/*     */ import java.net.URL;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.HashSet;
/*     */ import java.util.Locale;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.ExecutorService;
/*     */ import net.minecraft.util.JsonHelper;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class V1TextFilterer
/*     */   extends AbstractTextFilterer
/*     */ {
/*     */   private final ConfidentialClientApplication application;
/*     */   private final ClientCredentialParameters credentialParameters;
/*     */   private final Set<String> fullyFilteredEvents;
/*     */   private final int readTimeout;
/*     */   
/*     */   private V1TextFilterer(URL url, AbstractTextFilterer.MessageEncoder messageEncoder, AbstractTextFilterer.HashIgnorer hashIgnorer, ExecutorService threadPool, ConfidentialClientApplication application, ClientCredentialParameters credentialParameters, Set<String> fullyFilteredEvents, int readTimeout) {
/*  41 */     super(url, messageEncoder, hashIgnorer, threadPool);
/*  42 */     this.application = application;
/*  43 */     this.credentialParameters = credentialParameters;
/*  44 */     this.fullyFilteredEvents = fullyFilteredEvents;
/*  45 */     this.readTimeout = readTimeout; } @Nullable
/*     */   public static AbstractTextFilterer load(String response) {
/*     */     URL uRL;
/*     */     IClientCertificate iClientCertificate;
/*     */     ConfidentialClientApplication confidentialClientApplication;
/*  50 */     JsonObject jsonObject = JsonHelper.deserialize(response);
/*  51 */     URI uRI = URI.create(JsonHelper.getString(jsonObject, "apiServer"));
/*  52 */     String string = JsonHelper.getString(jsonObject, "apiPath");
/*  53 */     String string2 = JsonHelper.getString(jsonObject, "scope");
/*  54 */     String string3 = JsonHelper.getString(jsonObject, "serverId", "");
/*  55 */     String string4 = JsonHelper.getString(jsonObject, "applicationId");
/*  56 */     String string5 = JsonHelper.getString(jsonObject, "tenantId");
/*  57 */     String string6 = JsonHelper.getString(jsonObject, "roomId", "Java:Chat");
/*  58 */     String string7 = JsonHelper.getString(jsonObject, "certificatePath");
/*  59 */     String string8 = JsonHelper.getString(jsonObject, "certificatePassword", "");
/*  60 */     int i = JsonHelper.getInt(jsonObject, "hashesToDrop", -1);
/*  61 */     int j = JsonHelper.getInt(jsonObject, "maxConcurrentRequests", 7);
/*  62 */     JsonArray jsonArray = JsonHelper.getArray(jsonObject, "fullyFilteredEvents");
/*  63 */     Set<String> set = new HashSet<>();
/*  64 */     jsonArray.forEach(json -> set.add(JsonHelper.asString(json, "filteredEvent")));
/*  65 */     int k = JsonHelper.getInt(jsonObject, "connectionReadTimeoutMs", 2000);
/*     */ 
/*     */     
/*     */     try {
/*  69 */       uRL = uRI.resolve(string).toURL();
/*  70 */     } catch (MalformedURLException malformedURLException) {
/*  71 */       throw new RuntimeException(malformedURLException);
/*     */     } 
/*     */     
/*  74 */     AbstractTextFilterer.MessageEncoder messageEncoder = (profile, message) -> {
/*     */         JsonObject jsonObject = new JsonObject();
/*     */         jsonObject.addProperty("userId", profile.getId().toString());
/*     */         jsonObject.addProperty("userDisplayName", profile.getName());
/*     */         jsonObject.addProperty("server", string);
/*     */         jsonObject.addProperty("room", string2);
/*     */         jsonObject.addProperty("area", "JavaChatRealms");
/*     */         jsonObject.addProperty("data", message);
/*     */         jsonObject.addProperty("language", "*");
/*     */         return jsonObject;
/*     */       };
/*  85 */     AbstractTextFilterer.HashIgnorer hashIgnorer = AbstractTextFilterer.HashIgnorer.dropHashes(i);
/*  86 */     ExecutorService executorService = newThreadPool(j);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  94 */     try { InputStream inputStream = Files.newInputStream(Path.of(string7, new String[0]), new java.nio.file.OpenOption[0]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try { iClientCertificate = ClientCredentialFactory.createFromCertificate(inputStream, string8);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 109 */         if (inputStream != null) inputStream.close();  } catch (Throwable throwable) { if (inputStream != null) try { inputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception exception)
/* 110 */     { LOGGER.warn("Failed to open certificate file");
/* 111 */       return null; }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 120 */       confidentialClientApplication = ((ConfidentialClientApplication.Builder)((ConfidentialClientApplication.Builder)ConfidentialClientApplication.builder(string4, (IClientCredential)iClientCertificate).sendX5c(true).executorService(executorService)).authority(String.format(Locale.ROOT, "https://login.microsoftonline.com/%s/", new Object[] { string5 }))).build();
/* 121 */     } catch (Exception exception2) {
/* 122 */       LOGGER.warn("Failed to create confidential client application");
/* 123 */       return null;
/*     */     } 
/*     */     
/* 126 */     ClientCredentialParameters clientCredentialParameters = ClientCredentialParameters.builder(Set.of(string2)).build();
/* 127 */     return new V1TextFilterer(uRL, messageEncoder, hashIgnorer, executorService, confidentialClientApplication, clientCredentialParameters, set, k);
/*     */   }
/*     */   
/*     */   private IAuthenticationResult getAuthToken() {
/* 131 */     return this.application.acquireToken(this.credentialParameters).join();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addAuthentication(HttpURLConnection connection) {
/* 136 */     IAuthenticationResult iAuthenticationResult = getAuthToken();
/* 137 */     connection.setRequestProperty("Authorization", "Bearer " + iAuthenticationResult.accessToken());
/*     */   }
/*     */ 
/*     */   
/*     */   protected FilteredMessage filter(String raw, AbstractTextFilterer.HashIgnorer hashIgnorer, JsonObject response) {
/* 142 */     JsonObject jsonObject = JsonHelper.getObject(response, "result", null);
/* 143 */     if (jsonObject == null) {
/* 144 */       return FilteredMessage.censored(raw);
/*     */     }
/* 146 */     boolean bl = JsonHelper.getBoolean(jsonObject, "filtered", true);
/* 147 */     if (!bl) {
/* 148 */       return FilteredMessage.permitted(raw);
/*     */     }
/* 150 */     JsonArray jsonArray = JsonHelper.getArray(jsonObject, "events", new JsonArray()); for (JsonElement jsonElement : jsonArray) {
/* 151 */       JsonObject jsonObject2 = jsonElement.getAsJsonObject();
/* 152 */       String string = JsonHelper.getString(jsonObject2, "id", "");
/* 153 */       if (this.fullyFilteredEvents.contains(string)) {
/* 154 */         return FilteredMessage.censored(raw);
/*     */       }
/*     */     } 
/*     */     
/* 158 */     JsonArray jsonArray2 = JsonHelper.getArray(jsonObject, "redactedTextIndex", new JsonArray());
/* 159 */     return new FilteredMessage(raw, createFilterMask(raw, jsonArray2, hashIgnorer));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getReadTimeout() {
/* 166 */     return this.readTimeout;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\filter\V1TextFilterer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */