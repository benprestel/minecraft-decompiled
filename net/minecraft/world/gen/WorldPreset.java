/*    */ package net.minecraft.world.gen;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.Lifecycle;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryElementCodec;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.world.dimension.DimensionOptions;
/*    */ import net.minecraft.world.dimension.DimensionOptionsRegistryHolder;
/*    */ 
/*    */ public class WorldPreset
/*    */ {
/*    */   public static final Codec<WorldPreset> CODEC;
/* 23 */   public static final Codec<RegistryEntry<WorldPreset>> ENTRY_CODEC = (Codec<RegistryEntry<WorldPreset>>)RegistryElementCodec.of(RegistryKeys.WORLD_PRESET, CODEC); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.unboundedMap(RegistryKey.createCodec(RegistryKeys.DIMENSION), DimensionOptions.CODEC).fieldOf("dimensions").forGetter(())).apply((Applicative)instance, WorldPreset::new)).validate(WorldPreset::validate); }
/*    */ 
/*    */ 
/*    */   
/*    */   private final Map<RegistryKey<DimensionOptions>, DimensionOptions> dimensions;
/*    */   
/*    */   public WorldPreset(Map<RegistryKey<DimensionOptions>, DimensionOptions> dimensions) {
/* 30 */     this.dimensions = dimensions;
/*    */   }
/*    */   
/*    */   private ImmutableMap<RegistryKey<DimensionOptions>, DimensionOptions> collectDimensions() {
/* 34 */     ImmutableMap.Builder<RegistryKey<DimensionOptions>, DimensionOptions> builder = ImmutableMap.builder();
/* 35 */     DimensionOptionsRegistryHolder.streamAll(this.dimensions.keySet().stream()).forEach(dimensionKey -> {
/*    */           DimensionOptions dimensionOptions = this.dimensions.get(dimensionKey);
/*    */           if (dimensionOptions != null) {
/*    */             builder.put(dimensionKey, dimensionOptions);
/*    */           }
/*    */         });
/* 41 */     return builder.build();
/*    */   }
/*    */   
/*    */   public DimensionOptionsRegistryHolder createDimensionsRegistryHolder() {
/* 45 */     return new DimensionOptionsRegistryHolder((Map)collectDimensions());
/*    */   }
/*    */   
/*    */   public Optional<DimensionOptions> getOverworld() {
/* 49 */     return Optional.ofNullable(this.dimensions.get(DimensionOptions.OVERWORLD));
/*    */   }
/*    */   
/*    */   private static DataResult<WorldPreset> validate(WorldPreset preset) {
/* 53 */     return preset.getOverworld().isEmpty() ? DataResult.error(() -> "Missing overworld dimension") : DataResult.success(preset, Lifecycle.stable());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\WorldPreset.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */