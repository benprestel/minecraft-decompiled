/*    */ package net.minecraft.data.report;
/*    */ 
/*    */ import com.google.gson.JsonElement;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.Encoder;
/*    */ import com.mojang.serialization.JsonOps;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.nio.file.Path;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.concurrent.CompletionStage;
/*    */ import net.minecraft.data.DataOutput;
/*    */ import net.minecraft.data.DataProvider;
/*    */ import net.minecraft.data.DataWriter;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryOps;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterList;
/*    */ import net.minecraft.world.biome.source.util.MultiNoiseUtil;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class BiomeParametersProvider implements DataProvider {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private final Path path;
/*    */   private final CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture;
/*    */   private static final MapCodec<RegistryKey<Biome>> BIOME_KEY_CODEC = RegistryKey.createCodec(RegistryKeys.BIOME).fieldOf("biome");
/*    */   private static final Codec<MultiNoiseUtil.Entries<RegistryKey<Biome>>> BIOME_ENTRY_CODEC = MultiNoiseUtil.Entries.createCodec(BIOME_KEY_CODEC).fieldOf("biomes").codec();
/*    */   
/*    */   public BiomeParametersProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/* 37 */     this.path = output.resolvePath(DataOutput.OutputType.REPORTS).resolve("biome_parameters");
/* 38 */     this.registriesFuture = registriesFuture;
/*    */   }
/*    */ 
/*    */   
/*    */   public CompletableFuture<?> run(DataWriter writer) {
/* 43 */     return this.registriesFuture.thenCompose(registries -> {
/*    */           RegistryOps registryOps = registries.getOps((DynamicOps)JsonOps.INSTANCE);
/*    */           List<CompletableFuture<?>> list = new ArrayList<>();
/*    */           MultiNoiseBiomeSourceParameterList.getPresetToEntriesMap().forEach(());
/*    */           return CompletableFuture.allOf((CompletableFuture<?>[])list.toArray(()));
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static <E> CompletableFuture<?> write(Path path, DataWriter writer, DynamicOps<JsonElement> ops, Encoder<E> codec, E biomeSource) {
/* 56 */     Optional<JsonElement> optional = codec.encodeStart(ops, biomeSource).resultOrPartial(error -> LOGGER.error("Couldn't serialize element {}: {}", path, error));
/* 57 */     return optional.isPresent() ? DataProvider.writeToPath(writer, optional.get(), path) : CompletableFuture.completedFuture(null);
/*    */   }
/*    */   
/*    */   private Path resolvePath(Identifier id) {
/* 61 */     return this.path.resolve(id.getNamespace()).resolve(id.getPath() + ".json");
/*    */   }
/*    */ 
/*    */   
/*    */   public String getName() {
/* 66 */     return "Biome Parameters";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\report\BiomeParametersProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */