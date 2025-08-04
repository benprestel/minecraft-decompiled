/*    */ package net.minecraft.data.report;
/*    */ 
/*    */ import com.google.gson.JsonElement;
/*    */ import com.google.gson.JsonObject;
/*    */ import java.nio.file.Path;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.DataProvider;
/*    */ import net.minecraft.data.DataWriter;
/*    */ import net.minecraft.registry.DefaultedRegistry;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class RegistryDumpProvider
/*    */   implements DataProvider {
/*    */   public RegistryDumpProvider(DataOutput output) {
/* 19 */     this.output = output;
/*    */   }
/*    */   private final DataOutput output;
/*    */   
/*    */   public CompletableFuture<?> run(DataWriter writer) {
/* 24 */     JsonObject jsonObject = new JsonObject();
/* 25 */     Registries.REGISTRIES.streamEntries().forEach(entry -> jsonObject.add(entry.registryKey().getValue().toString(), toJson((Registry)entry.value())));
/* 26 */     Path path = this.output.resolvePath(DataOutput.OutputType.REPORTS).resolve("registries.json");
/* 27 */     return DataProvider.writeToPath(writer, (JsonElement)jsonObject, path);
/*    */   }
/*    */   
/*    */   private static <T> JsonElement toJson(Registry<T> registry) {
/* 31 */     JsonObject jsonObject = new JsonObject();
/* 32 */     if (registry instanceof DefaultedRegistry) {
/* 33 */       Identifier identifier = ((DefaultedRegistry)registry).getDefaultId();
/* 34 */       jsonObject.addProperty("default", identifier.toString());
/*    */     } 
/*    */     
/* 37 */     int i = Registries.REGISTRIES.getRawId(registry);
/* 38 */     jsonObject.addProperty("protocol_id", Integer.valueOf(i));
/* 39 */     JsonObject jsonObject2 = new JsonObject();
/* 40 */     registry.streamEntries().forEach(entry -> {
/*    */           T object = (T)entry.value();
/*    */           int i = registry.getRawId(object);
/*    */           JsonObject jsonObject2 = new JsonObject();
/*    */           jsonObject2.addProperty("protocol_id", Integer.valueOf(i));
/*    */           jsonObject.add(entry.registryKey().getValue().toString(), (JsonElement)jsonObject2);
/*    */         });
/* 47 */     jsonObject.add("entries", (JsonElement)jsonObject2);
/* 48 */     return (JsonElement)jsonObject;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 53 */     return "Registry Dump";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\report\RegistryDumpProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */