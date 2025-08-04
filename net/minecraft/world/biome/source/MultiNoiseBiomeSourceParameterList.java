/*     */ package net.minecraft.world.biome.source;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.registry.entry.RegistryElementCodec;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.BiomeKeys;
/*     */ import net.minecraft.world.biome.source.util.MultiNoiseUtil;
/*     */ 
/*     */ public class MultiNoiseBiomeSourceParameterList {
/*     */   public static final Codec<MultiNoiseBiomeSourceParameterList> CODEC;
/*  29 */   public static final Codec<RegistryEntry<MultiNoiseBiomeSourceParameterList>> REGISTRY_CODEC = (Codec<RegistryEntry<MultiNoiseBiomeSourceParameterList>>)RegistryElementCodec.of(RegistryKeys.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST, CODEC); private final Preset preset; private final MultiNoiseUtil.Entries<RegistryEntry<Biome>> entries; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Preset.CODEC.fieldOf("preset").forGetter(()), (App)RegistryOps.getEntryLookupCodec(RegistryKeys.BIOME)).apply((Applicative)instance, MultiNoiseBiomeSourceParameterList::new)); }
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
/*     */   public MultiNoiseBiomeSourceParameterList(Preset preset, RegistryEntryLookup<Biome> biomeLookup) {
/*  44 */     this.preset = preset;
/*  45 */     Objects.requireNonNull(biomeLookup); this.entries = preset.biomeSourceFunction.apply(biomeLookup::getOrThrow);
/*     */   }
/*     */   
/*     */   public MultiNoiseUtil.Entries<RegistryEntry<Biome>> getEntries() {
/*  49 */     return this.entries;
/*     */   }
/*     */   
/*     */   public static Map<Preset, MultiNoiseUtil.Entries<RegistryKey<Biome>>> getPresetToEntriesMap() {
/*  53 */     return (Map<Preset, MultiNoiseUtil.Entries<RegistryKey<Biome>>>)Preset.BY_IDENTIFIER.values().stream().collect(Collectors.toMap(preset -> preset, preset -> preset.biomeSourceFunction().apply(())));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class Preset
/*     */     extends Record
/*     */   {
/*     */     private final Identifier id;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     final BiomeSourceFunction biomeSourceFunction;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     @FunctionalInterface
/*     */     private static interface BiomeSourceFunction
/*     */     {
/*     */       <T> MultiNoiseUtil.Entries<T> apply(Function<RegistryKey<Biome>, T> param2Function);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  88 */     public static final Preset NETHER = new Preset(Identifier.ofVanilla("nether"), new BiomeSourceFunction() { public <T> MultiNoiseUtil.Entries<T> apply(Function<RegistryKey<Biome>, T> function) { return new MultiNoiseUtil.Entries(List.of(Pair.of(MultiNoiseUtil.createNoiseHypercube(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), function.apply(BiomeKeys.NETHER_WASTES)), Pair.of(MultiNoiseUtil.createNoiseHypercube(0.0F, -0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), function.apply(BiomeKeys.SOUL_SAND_VALLEY)), Pair.of(MultiNoiseUtil.createNoiseHypercube(0.4F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), function.apply(BiomeKeys.CRIMSON_FOREST)), Pair.of(MultiNoiseUtil.createNoiseHypercube(0.0F, 0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.375F), function.apply(BiomeKeys.WARPED_FOREST)), Pair.of(MultiNoiseUtil.createNoiseHypercube(-0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.175F), function.apply(BiomeKeys.BASALT_DELTAS)))); } }); public static final Preset OVERWORLD = new Preset(Identifier.ofVanilla("overworld"), new BiomeSourceFunction() { public <T> MultiNoiseUtil.Entries<T> apply(Function<RegistryKey<Biome>, T> function) { return MultiNoiseBiomeSourceParameterList.Preset.getOverworldEntries(function); } }); static { BY_IDENTIFIER = (Map<Identifier, Preset>)Stream.<Preset>of(new Preset[] { NETHER, OVERWORLD }).collect(Collectors.toMap(Preset::id, preset -> preset)); CODEC = Identifier.CODEC.flatXmap(id -> (DataResult)Optional.<Preset>ofNullable(BY_IDENTIFIER.get(id)).map(DataResult::success).orElseGet(()), preset -> DataResult.success(preset.id)); }
/*     */ 
/*     */ 
/*     */     
/*     */     static final Map<Identifier, Preset> BY_IDENTIFIER;
/*     */     
/*     */     public static final Codec<Preset> CODEC;
/*     */ 
/*     */     
/*     */     static <T> MultiNoiseUtil.Entries<T> getOverworldEntries(Function<RegistryKey<Biome>, T> biomeEntryGetter) {
/*  98 */       ImmutableList.Builder<Pair<MultiNoiseUtil.NoiseHypercube, T>> builder = ImmutableList.builder();
/*  99 */       (new VanillaBiomeParameters()).writeOverworldBiomeParameters(pair -> builder.add(pair.mapSecond(function)));
/* 100 */       return new MultiNoiseUtil.Entries((List)builder.build());
/*     */     }
/*     */     
/*     */     public Stream<RegistryKey<Biome>> biomeStream() {
/* 104 */       return this.biomeSourceFunction.<T>apply(biomeKey -> biomeKey).getEntries().stream().map(Pair::getSecond).distinct();
/*     */     }
/*     */     
/*     */     public Preset(Identifier id, BiomeSourceFunction biomeSourceFunction) {
/*     */       this.id = id;
/*     */       this.biomeSourceFunction = biomeSourceFunction;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/biome/source/MultiNoiseBiomeSourceParameterList$Preset;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/source/MultiNoiseBiomeSourceParameterList$Preset;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/biome/source/MultiNoiseBiomeSourceParameterList$Preset;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/source/MultiNoiseBiomeSourceParameterList$Preset;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/biome/source/MultiNoiseBiomeSourceParameterList$Preset;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/biome/source/MultiNoiseBiomeSourceParameterList$Preset;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Identifier id() {
/*     */       return this.id;
/*     */     }
/*     */     
/*     */     public BiomeSourceFunction biomeSourceFunction() {
/*     */       return this.biomeSourceFunction;
/*     */     }
/*     */   }
/*     */   
/*     */   class null implements Preset.BiomeSourceFunction {
/*     */     public <T> MultiNoiseUtil.Entries<T> apply(Function<RegistryKey<Biome>, T> function) {
/*     */       return new MultiNoiseUtil.Entries(List.of(Pair.of(MultiNoiseUtil.createNoiseHypercube(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), function.apply(BiomeKeys.NETHER_WASTES)), Pair.of(MultiNoiseUtil.createNoiseHypercube(0.0F, -0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), function.apply(BiomeKeys.SOUL_SAND_VALLEY)), Pair.of(MultiNoiseUtil.createNoiseHypercube(0.4F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F), function.apply(BiomeKeys.CRIMSON_FOREST)), Pair.of(MultiNoiseUtil.createNoiseHypercube(0.0F, 0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.375F), function.apply(BiomeKeys.WARPED_FOREST)), Pair.of(MultiNoiseUtil.createNoiseHypercube(-0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.175F), function.apply(BiomeKeys.BASALT_DELTAS))));
/*     */     }
/*     */   }
/*     */   
/*     */   class null implements Preset.BiomeSourceFunction {
/*     */     public <T> MultiNoiseUtil.Entries<T> apply(Function<RegistryKey<Biome>, T> function) {
/*     */       return MultiNoiseBiomeSourceParameterList.Preset.getOverworldEntries(function);
/*     */     }
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface BiomeSourceFunction {
/*     */     <T> MultiNoiseUtil.Entries<T> apply(Function<RegistryKey<Biome>, T> param1Function);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\source\MultiNoiseBiomeSourceParameterList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */