/*    */ package net.minecraft.data;
/*    */ 
/*    */ import com.google.gson.JsonElement;
/*    */ import com.google.gson.JsonObject;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.JsonOps;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.MinecraftVersion;
/*    */ import net.minecraft.resource.ResourceType;
/*    */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*    */ import net.minecraft.resource.metadata.PackFeatureSetMetadata;
/*    */ import net.minecraft.resource.metadata.PackResourceMetadata;
/*    */ import net.minecraft.resource.metadata.ResourceMetadataSerializer;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class MetadataProvider
/*    */   implements DataProvider {
/*    */   public MetadataProvider(DataOutput output) {
/* 24 */     this.metadata = new HashMap<>(); this.output = output;
/*    */   }
/*    */   private final DataOutput output;
/*    */   private final Map<String, Supplier<JsonElement>> metadata;
/*    */   
/*    */   public <T> MetadataProvider add(ResourceMetadataSerializer<T> serializer, T metadata) {
/* 30 */     this.metadata.put(serializer.name(), () -> ((JsonElement)resourceMetadataSerializer.codec().encodeStart((DynamicOps)JsonOps.INSTANCE, object).getOrThrow(IllegalArgumentException::new)).getAsJsonObject());
/*    */     
/* 32 */     return this;
/*    */   }
/*    */ 
/*    */   
/*    */   public CompletableFuture<?> run(DataWriter writer) {
/* 37 */     JsonObject jsonObject = new JsonObject();
/* 38 */     this.metadata.forEach((key, jsonSupplier) -> jsonObject.add(key, jsonSupplier.get()));
/* 39 */     return DataProvider.writeToPath(writer, (JsonElement)jsonObject, this.output.getPath().resolve("pack.mcmeta"));
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 44 */     return "Pack Metadata";
/*    */   }
/*    */   
/*    */   public static MetadataProvider create(DataOutput output, Text description) {
/* 48 */     return (new MetadataProvider(output))
/*    */       
/* 50 */       .add(PackResourceMetadata.SERIALIZER, new PackResourceMetadata(description, MinecraftVersion.CURRENT.packVersion(ResourceType.SERVER_DATA), Optional.empty()));
/*    */   }
/*    */ 
/*    */   
/*    */   public static MetadataProvider create(DataOutput output, Text description, FeatureSet requiredFeatures) {
/* 55 */     return create(output, description).add(PackFeatureSetMetadata.SERIALIZER, new PackFeatureSetMetadata(requiredFeatures));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\MetadataProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */