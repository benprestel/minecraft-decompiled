/*     */ package net.minecraft.world.gen.structure;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Map;
/*     */ import net.minecraft.entity.SpawnGroup;
/*     */ import net.minecraft.registry.RegistryCodecs;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.world.StructureSpawns;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.gen.GenerationStep;
/*     */ import net.minecraft.world.gen.StructureTerrainAdaptation;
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
/*     */ public final class Config
/*     */   extends Record
/*     */ {
/*     */   final RegistryEntryList<Biome> biomes;
/*     */   final Map<SpawnGroup, StructureSpawns> spawnOverrides;
/*     */   final GenerationStep.Feature step;
/*     */   final StructureTerrainAdaptation terrainAdaptation;
/* 224 */   static final Config DEFAULT = new Config((RegistryEntryList<Biome>)RegistryEntryList.of(new net.minecraft.registry.entry.RegistryEntry[0]), Map.of(), GenerationStep.Feature.SURFACE_STRUCTURES, StructureTerrainAdaptation.NONE); public static final MapCodec<Config> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.BIOME).fieldOf("biomes").forGetter(Config::biomes), (App)Codec.simpleMap(SpawnGroup.CODEC, StructureSpawns.CODEC, StringIdentifiable.toKeyable((StringIdentifiable[])SpawnGroup.values())).fieldOf("spawn_overrides").forGetter(Config::spawnOverrides), (App)GenerationStep.Feature.CODEC.fieldOf("step").forGetter(Config::step), (App)StructureTerrainAdaptation.CODEC.optionalFieldOf("terrain_adaptation", DEFAULT.terrainAdaptation).forGetter(Config::terrainAdaptation)).apply((Applicative)instance, Config::new)); }
/*     */   
/*     */   public StructureTerrainAdaptation terrainAdaptation() {
/*     */     return this.terrainAdaptation;
/*     */   } public GenerationStep.Feature step() {
/*     */     return this.step;
/*     */   } public Map<SpawnGroup, StructureSpawns> spawnOverrides() {
/*     */     return this.spawnOverrides;
/*     */   }
/*     */   public RegistryEntryList<Biome> biomes() {
/*     */     return this.biomes;
/*     */   }
/* 236 */   public Config(RegistryEntryList<Biome> biomes) { this(biomes, DEFAULT.spawnOverrides, DEFAULT.step, DEFAULT.terrainAdaptation); } public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/structure/Structure$Config;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/world/gen/structure/Structure$Config;
/*     */     //   0	8	1	object	Ljava/lang/Object; } public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/structure/Structure$Config;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/gen/structure/Structure$Config; } public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/structure/Structure$Config;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/gen/structure/Structure$Config;
/*     */   } public Config(RegistryEntryList<Biome> registryEntryList, Map<SpawnGroup, StructureSpawns> map, GenerationStep.Feature feature, StructureTerrainAdaptation structureTerrainAdaptation) {
/*     */     this.biomes = registryEntryList;
/*     */     this.spawnOverrides = map;
/*     */     this.step = feature;
/*     */     this.terrainAdaptation = structureTerrainAdaptation;
/*     */   } public static class Builder
/*     */   {
/*     */     private final RegistryEntryList<Biome> biomes; private Map<SpawnGroup, StructureSpawns> spawnOverrides; private GenerationStep.Feature step; private StructureTerrainAdaptation terrainAdaptation; public Builder(RegistryEntryList<Biome> biomes) {
/* 246 */       this.spawnOverrides = Structure.Config.DEFAULT.spawnOverrides;
/* 247 */       this.step = Structure.Config.DEFAULT.step;
/* 248 */       this.terrainAdaptation = Structure.Config.DEFAULT.terrainAdaptation;
/* 249 */       this.biomes = biomes;
/*     */     }
/*     */     
/*     */     public Builder spawnOverrides(Map<SpawnGroup, StructureSpawns> spawnOverrides) {
/* 253 */       this.spawnOverrides = spawnOverrides;
/* 254 */       return this;
/*     */     }
/*     */     
/*     */     public Builder step(GenerationStep.Feature step) {
/* 258 */       this.step = step;
/* 259 */       return this;
/*     */     }
/*     */     
/*     */     public Builder terrainAdaptation(StructureTerrainAdaptation terrainAdaptation) {
/* 263 */       this.terrainAdaptation = terrainAdaptation;
/* 264 */       return this;
/*     */     }
/*     */     
/*     */     public Structure.Config build() {
/* 268 */       return new Structure.Config(this.biomes, this.spawnOverrides, this.step, this.terrainAdaptation);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\Structure$Config.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */