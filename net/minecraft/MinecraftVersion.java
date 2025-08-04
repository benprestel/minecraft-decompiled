/*    */ package net.minecraft;
/*    */ 
/*    */ import com.google.gson.JsonObject;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.io.InputStreamReader;
/*    */ import java.time.ZonedDateTime;
/*    */ import java.util.Date;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.util.JsonHelper;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class MinecraftVersion
/*    */ {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   public static final GameVersion CURRENT = createCurrent();
/*    */   
/*    */   private static GameVersion createCurrent() {
/* 20 */     return new GameVersion.Impl(
/* 21 */         UUID.randomUUID().toString().replaceAll("-", ""), "1.21.8", new SaveVersion(4440, "main"), SharedConstants.getProtocolVersion(), 64, 81, new Date(), true);
/*    */   }
/*    */ 
/*    */   
/*    */   private static GameVersion fromJson(JsonObject json) {
/* 26 */     JsonObject jsonObject = JsonHelper.getObject(json, "pack_version");
/* 27 */     return new GameVersion.Impl(
/* 28 */         JsonHelper.getString(json, "id"), 
/* 29 */         JsonHelper.getString(json, "name"), new SaveVersion(
/* 30 */           JsonHelper.getInt(json, "world_version"), JsonHelper.getString(json, "series_id", "main")), 
/* 31 */         JsonHelper.getInt(json, "protocol_version"), 
/* 32 */         JsonHelper.getInt(jsonObject, "resource"), 
/* 33 */         JsonHelper.getInt(jsonObject, "data"), 
/* 34 */         Date.from(ZonedDateTime.parse(JsonHelper.getString(json, "build_time")).toInstant()), 
/* 35 */         JsonHelper.getBoolean(json, "stable"));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static GameVersion create() {
/*    */     
/* 68 */     try { InputStream inputStream = MinecraftVersion.class.getResourceAsStream("/version.json");
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/*    */       try { if (inputStream == null)
/*    */         { LOGGER.warn("Missing version information!");
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 91 */           GameVersion gameVersion = CURRENT;
/* 92 */           if (inputStream != null) inputStream.close();  return gameVersion; }  InputStreamReader inputStreamReader = new InputStreamReader(inputStream); try { GameVersion gameVersion = fromJson(JsonHelper.deserialize(inputStreamReader)); inputStreamReader.close(); if (inputStream != null) inputStream.close();  return gameVersion; } catch (Throwable throwable) { try { inputStreamReader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (Throwable throwable) { if (inputStream != null) try { inputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException|com.google.gson.JsonParseException exception)
/* 93 */     { throw new IllegalStateException("Game version information is corrupt", exception); }
/*    */   
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\MinecraftVersion.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */