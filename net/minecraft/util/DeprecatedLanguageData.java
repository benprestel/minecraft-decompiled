/*    */ package net.minecraft.util;
/*    */ import com.google.gson.JsonElement;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.io.InputStream;
/*    */ import java.io.InputStreamReader;
/*    */ import java.nio.charset.StandardCharsets;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.function.BiFunction;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public final class DeprecatedLanguageData extends Record {
/*    */   private final List<String> removed;
/*    */   private final Map<String, String> renamed;
/* 19 */   private static final Logger LOGGER = LogUtils.getLogger(); public static final DeprecatedLanguageData NONE = new DeprecatedLanguageData(List.of(), Map.of()); public static final Codec<DeprecatedLanguageData> CODEC; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.listOf().fieldOf("removed").forGetter(DeprecatedLanguageData::removed), (App)Codec.unboundedMap((Codec)Codec.STRING, (Codec)Codec.STRING).fieldOf("renamed").forGetter(DeprecatedLanguageData::renamed)).apply((Applicative)instance, DeprecatedLanguageData::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static DeprecatedLanguageData fromInputStream(InputStream stream) {
/* 27 */     JsonElement jsonElement = StrictJsonParser.parse(new InputStreamReader(stream, StandardCharsets.UTF_8));
/* 28 */     return (DeprecatedLanguageData)CODEC.parse((DynamicOps)JsonOps.INSTANCE, jsonElement).getOrThrow(error -> new IllegalStateException("Failed to parse deprecated language data: " + error));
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
/*    */   public static DeprecatedLanguageData fromPath(String path) {
/*    */     
/* 42 */     try { InputStream inputStream = Language.class.getResourceAsStream(path);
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
/*    */       try { if (inputStream != null)
/* 65 */         { DeprecatedLanguageData deprecatedLanguageData = fromInputStream(inputStream); if (inputStream != null) inputStream.close();  return deprecatedLanguageData; }  if (inputStream != null)
/*    */           inputStream.close();  } catch (Throwable throwable) { if (inputStream != null)
/* 67 */           try { inputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception exception) { LOGGER.error("Failed to read {}", path, exception); }
/*    */     
/*    */     return NONE;
/*    */   }
/*    */   
/*    */   public static DeprecatedLanguageData create() {
/* 73 */     return fromPath("/assets/minecraft/lang/deprecated.json");
/*    */   }
/*    */   
/*    */   public void apply(Map<String, String> map) {
/* 77 */     for (String string : this.removed) {
/* 78 */       map.remove(string);
/*    */     }
/*    */     
/* 81 */     this.renamed.forEach((oldKey, newKey) -> {
/*    */           String string = (String)map.remove(oldKey);
/*    */           if (string == null) {
/*    */             LOGGER.warn("Missing translation key for rename: {}", oldKey);
/*    */             map.remove(newKey);
/*    */           } else {
/*    */             map.put(newKey, string);
/*    */           } 
/*    */         });
/*    */   }
/*    */   
/*    */   public DeprecatedLanguageData(List<String> list, Map<String, String> map) {
/*    */     this.removed = list;
/*    */     this.renamed = map;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/DeprecatedLanguageData;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/DeprecatedLanguageData;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/DeprecatedLanguageData;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/DeprecatedLanguageData;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/DeprecatedLanguageData;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/DeprecatedLanguageData;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public List<String> removed() {
/*    */     return this.removed;
/*    */   }
/*    */   
/*    */   public Map<String, String> renamed() {
/*    */     return this.renamed;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\DeprecatedLanguageData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */