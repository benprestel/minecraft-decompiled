/*    */ package net.minecraft.data.report;
/*    */ import com.google.gson.JsonElement;
/*    */ import com.google.gson.JsonObject;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.JsonOps;
/*    */ import java.nio.file.Path;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.concurrent.CompletionStage;
/*    */ import net.minecraft.component.ComponentMap;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.DataProvider;
/*    */ import net.minecraft.data.DataWriter;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryOps;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public class ItemListProvider implements DataProvider {
/*    */   private final DataOutput output;
/*    */   
/*    */   public ItemListProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 22 */     this.output = output;
/* 23 */     this.registriesFuture = registriesFuture;
/*    */   }
/*    */   private final CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture;
/*    */   
/*    */   public CompletableFuture<?> run(DataWriter writer) {
/* 28 */     Path path = this.output.resolvePath(DataOutput.OutputType.REPORTS).resolve("items.json");
/* 29 */     return this.registriesFuture.thenCompose(registries -> {
/*    */           JsonObject jsonObject = new JsonObject();
/*    */           RegistryOps<JsonElement> registryOps = registries.getOps((DynamicOps)JsonOps.INSTANCE);
/*    */           registries.getOrThrow(RegistryKeys.ITEM).streamEntries().forEach(());
/*    */           return DataProvider.writeToPath(dataWriter, (JsonElement)jsonObject, path);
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getName() {
/* 55 */     return "Item List";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\report\ItemListProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */