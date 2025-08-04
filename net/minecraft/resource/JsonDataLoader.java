/*    */ package net.minecraft.resource;
/*    */ 
/*    */ import com.google.gson.JsonElement;
/*    */ import com.google.gson.JsonParseException;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.JsonOps;
/*    */ import java.io.Reader;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.StrictJsonParser;
/*    */ import net.minecraft.util.profiler.Profiler;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public abstract class JsonDataLoader<T>
/*    */   extends SinglePreparationResourceReloader<Map<Identifier, T>>
/*    */ {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private final DynamicOps<JsonElement> ops;
/*    */   private final Codec<T> codec;
/*    */   private final ResourceFinder finder;
/*    */   
/*    */   protected JsonDataLoader(RegistryWrapper.WrapperLookup registries, Codec<T> codec, RegistryKey<? extends Registry<T>> registryRef) {
/* 33 */     this((DynamicOps<JsonElement>)registries.getOps((DynamicOps)JsonOps.INSTANCE), codec, ResourceFinder.json(registryRef));
/*    */   }
/*    */   
/*    */   protected JsonDataLoader(Codec<T> codec, ResourceFinder finder) {
/* 37 */     this((DynamicOps<JsonElement>)JsonOps.INSTANCE, codec, finder);
/*    */   }
/*    */   
/*    */   private JsonDataLoader(DynamicOps<JsonElement> ops, Codec<T> codec, ResourceFinder finder) {
/* 41 */     this.ops = ops;
/* 42 */     this.codec = codec;
/* 43 */     this.finder = finder;
/*    */   }
/*    */   
/*    */   protected Map<Identifier, T> prepare(ResourceManager resourceManager, Profiler profiler) {
/* 47 */     Map<Identifier, T> map = new HashMap<>();
/* 48 */     load(resourceManager, this.finder, this.ops, this.codec, map);
/* 49 */     return map;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static <T> void load(ResourceManager manager, RegistryKey<? extends Registry<T>> registryRef, DynamicOps<JsonElement> ops, Codec<T> codec, Map<Identifier, T> results) {
/* 55 */     load(manager, ResourceFinder.json(registryRef), ops, codec, results);
/*    */   }
/*    */   
/*    */   public static <T> void load(ResourceManager manager, ResourceFinder finder, DynamicOps<JsonElement> ops, Codec<T> codec, Map<Identifier, T> results) {
/* 59 */     for (Map.Entry<Identifier, Resource> entry : finder.findResources(manager).entrySet()) {
/* 60 */       Identifier identifier = entry.getKey();
/* 61 */       Identifier identifier2 = finder.toResourceId(identifier);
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
/* 72 */       try { Reader reader = ((Resource)entry.getValue()).getReader();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/*    */         try { codec.parse(ops, StrictJsonParser.parse(reader)).ifSuccess(value -> {
/*    */                 if (map.putIfAbsent(identifier, value) != null) {
/*    */                   throw new IllegalStateException("Duplicate data file ignored with ID " + String.valueOf(identifier));
/*    */                 }
/*    */               }).ifError(error -> LOGGER.error("Couldn't parse data file '{}' from '{}': {}", new Object[] { identifier, identifier2, error }));
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 87 */           if (reader != null) reader.close();  } catch (Throwable throwable) { if (reader != null) try { reader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (JsonParseException|IllegalArgumentException|java.io.IOException exception)
/* 88 */       { LOGGER.error("Couldn't parse data file '{}' from '{}'", new Object[] { identifier2, identifier, exception }); }
/*    */     
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\resource\JsonDataLoader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */