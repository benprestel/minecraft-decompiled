/*    */ package net.minecraft.data;
/*    */ import com.google.gson.JsonElement;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.Encoder;
/*    */ import com.mojang.serialization.JsonOps;
/*    */ import java.nio.file.Path;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryLoader;
/*    */ import net.minecraft.registry.RegistryOps;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public class DynamicRegistriesProvider implements DataProvider {
/*    */   private final DataOutput output;
/*    */   
/*    */   public DynamicRegistriesProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 20 */     this.registriesFuture = registriesFuture;
/* 21 */     this.output = output;
/*    */   }
/*    */   private final CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture;
/*    */   
/*    */   public CompletableFuture<?> run(DataWriter writer) {
/* 26 */     return this.registriesFuture.thenCompose(registries -> {
/*    */           RegistryOps registryOps = registries.getOps((DynamicOps)JsonOps.INSTANCE);
/*    */           return CompletableFuture.allOf((CompletableFuture<?>[])RegistryLoader.DYNAMIC_REGISTRIES.stream().flatMap(()).toArray(()));
/*    */         });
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
/*    */   private <T> Optional<CompletableFuture<?>> writeRegistryEntries(DataWriter writer, RegistryWrapper.WrapperLookup registries, DynamicOps<JsonElement> ops, RegistryLoader.Entry<T> registry) {
/* 43 */     RegistryKey<? extends Registry<T>> registryKey = registry.key();
/* 44 */     return registries.getOptional(registryKey).map(wrapper -> {
/*    */           DataOutput.PathResolver pathResolver = this.output.getResolver(registryKey);
/*    */           return CompletableFuture.allOf((CompletableFuture<?>[])wrapper.streamEntries().map(()).toArray(()));
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static <E> CompletableFuture<?> writeToPath(Path path, DataWriter cache, DynamicOps<JsonElement> json, Encoder<E> encoder, E value) {
/* 58 */     return (CompletableFuture)encoder.encodeStart(json, value).mapOrElse(jsonElement -> DataProvider.writeToPath(dataWriter, jsonElement, path), error -> CompletableFuture.failedFuture(new IllegalStateException("Couldn't generate file '" + String.valueOf(path) + "': " + error.message())));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getName() {
/* 67 */     return "Registries";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\DynamicRegistriesProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */