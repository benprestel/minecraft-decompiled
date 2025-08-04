/*     */ package net.minecraft.data.report;
/*     */ import com.google.common.collect.UnmodifiableIterator;
/*     */ import com.google.gson.JsonArray;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.JsonOps;
/*     */ import java.nio.file.Path;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.data.DataOutput;
/*     */ import net.minecraft.data.DataProvider;
/*     */ import net.minecraft.data.DataWriter;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.Util;
/*     */ 
/*     */ public class BlockListProvider implements DataProvider {
/*     */   private final DataOutput output;
/*     */   
/*     */   public BlockListProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/*  27 */     this.output = output;
/*  28 */     this.registriesFuture = registriesFuture;
/*     */   }
/*     */   private final CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture;
/*     */   
/*     */   public CompletableFuture<?> run(DataWriter writer) {
/*  33 */     Path path = this.output.resolvePath(DataOutput.OutputType.REPORTS).resolve("blocks.json");
/*  34 */     return this.registriesFuture.thenCompose(registries -> {
/*     */           JsonObject jsonObject = new JsonObject();
/*     */           RegistryOps<JsonElement> registryOps = registries.getOps((DynamicOps)JsonOps.INSTANCE);
/*     */           registries.getOrThrow(RegistryKeys.BLOCK).streamEntries().forEach(());
/*     */           return DataProvider.writeToPath(dataWriter, (JsonElement)jsonObject, path);
/*     */         });
/*     */   }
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
/*     */   public String getName() {
/* 100 */     return "Block List";
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\report\BlockListProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */