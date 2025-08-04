/*    */ package net.minecraft.resource;
/*    */ import com.google.gson.JsonObject;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.io.BufferedReader;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.io.InputStreamReader;
/*    */ import java.nio.charset.StandardCharsets;
/*    */ import net.minecraft.resource.metadata.ResourceMetadataSerializer;
/*    */ import net.minecraft.util.JsonHelper;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public abstract class AbstractFileResourcePack implements ResourcePack {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private final ResourcePackInfo info;
/*    */   
/*    */   protected AbstractFileResourcePack(ResourcePackInfo info) {
/* 21 */     this.info = info;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public <T> T parseMetadata(ResourceMetadataSerializer<T> metadataSerializer) throws IOException {
/* 27 */     InputSupplier<InputStream> inputSupplier = openRoot(new String[] { "pack.mcmeta" });
/* 28 */     if (inputSupplier == null) {
/* 29 */       return null;
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 36 */     InputStream inputStream = inputSupplier.get();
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
/* 52 */     try { T t = (T)parseMetadata((ResourceMetadataSerializer)metadataSerializer, inputStream); if (inputStream != null) inputStream.close();  return t; }
/*    */     catch (Throwable throwable) { if (inputStream != null)
/*    */         try {
/*    */           inputStream.close();
/*    */         } catch (Throwable throwable1) {
/*    */           throwable.addSuppressed(throwable1);
/*    */         }   throw throwable; }
/*    */      } @Nullable public static <T> T parseMetadata(ResourceMetadataSerializer<T> metadataSerializer, InputStream inputStream) { JsonObject jsonObject; 
/* 60 */     try { BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
/*    */ 
/*    */       
/* 63 */       try { jsonObject = JsonHelper.deserialize(bufferedReader);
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
/* 75 */         bufferedReader.close(); } catch (Throwable throwable) { try { bufferedReader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (Exception exception)
/* 76 */     { LOGGER.error("Couldn't load {} metadata", metadataSerializer.name(), exception);
/* 77 */       return null; }
/*    */ 
/*    */     
/* 80 */     if (!jsonObject.has(metadataSerializer.name()))
/* 81 */       return null; 
/* 82 */     return metadataSerializer.codec().parse((DynamicOps)JsonOps.INSTANCE, jsonObject.get(metadataSerializer.name()))
/*    */       
/* 84 */       .ifError(error -> LOGGER.error("Couldn't load {} metadata: {}", resourceMetadataSerializer.name(), error))
/* 85 */       .result().orElse(null); }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ResourcePackInfo getInfo() {
/* 91 */     return this.info;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\AbstractFileResourcePack.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */