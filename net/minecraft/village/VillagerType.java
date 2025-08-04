/*    */ package net.minecraft.village;
/*    */ 
/*    */ import com.google.common.collect.Maps;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryFixedCodec;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ import net.minecraft.world.biome.BiomeKeys;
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
/*    */ public final class VillagerType
/*    */ {
/*    */   public static final RegistryKey<VillagerType> DESERT = of("desert");
/*    */   public static final RegistryKey<VillagerType> JUNGLE = of("jungle");
/*    */   public static final RegistryKey<VillagerType> PLAINS = of("plains");
/*    */   public static final RegistryKey<VillagerType> SAVANNA = of("savanna");
/*    */   public static final RegistryKey<VillagerType> SNOW = of("snow");
/*    */   public static final RegistryKey<VillagerType> SWAMP = of("swamp");
/*    */   public static final RegistryKey<VillagerType> TAIGA = of("taiga");
/*    */   public static final Codec<RegistryEntry<VillagerType>> CODEC = (Codec<RegistryEntry<VillagerType>>)RegistryFixedCodec.of(RegistryKeys.VILLAGER_TYPE);
/*    */   public static final PacketCodec<RegistryByteBuf, RegistryEntry<VillagerType>> PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.VILLAGER_TYPE);
/*    */   public static final Map<RegistryKey<Biome>, RegistryKey<VillagerType>> BIOME_TO_TYPE;
/*    */   
/*    */   private static RegistryKey<VillagerType> of(String id) {
/* 64 */     return RegistryKey.of(RegistryKeys.VILLAGER_TYPE, Identifier.ofVanilla(id));
/*    */   }
/*    */   
/*    */   private static VillagerType create(Registry<VillagerType> registry, RegistryKey<VillagerType> key) {
/* 68 */     return (VillagerType)Registry.register(registry, key, new VillagerType());
/*    */   }
/*    */   
/*    */   public static VillagerType registerAndGetDefault(Registry<VillagerType> registry) {
/* 72 */     create(registry, DESERT);
/* 73 */     create(registry, JUNGLE);
/* 74 */     create(registry, PLAINS);
/* 75 */     create(registry, SAVANNA);
/* 76 */     create(registry, SNOW);
/* 77 */     create(registry, SWAMP);
/* 78 */     return create(registry, TAIGA);
/*    */   }
/*    */   
/*    */   public static RegistryKey<VillagerType> forBiome(RegistryEntry<Biome> biomeEntry) {
/* 82 */     Objects.requireNonNull(BIOME_TO_TYPE); return biomeEntry.getKey().map(BIOME_TO_TYPE::get).orElse(PLAINS);
/*    */   }
/*    */   
/*    */   static {
/*    */     BIOME_TO_TYPE = (Map<RegistryKey<Biome>, RegistryKey<VillagerType>>)Util.make(Maps.newHashMap(), map -> {
/*    */           map.put(BiomeKeys.BADLANDS, DESERT);
/*    */           map.put(BiomeKeys.DESERT, DESERT);
/*    */           map.put(BiomeKeys.ERODED_BADLANDS, DESERT);
/*    */           map.put(BiomeKeys.WOODED_BADLANDS, DESERT);
/*    */           map.put(BiomeKeys.BAMBOO_JUNGLE, JUNGLE);
/*    */           map.put(BiomeKeys.JUNGLE, JUNGLE);
/*    */           map.put(BiomeKeys.SPARSE_JUNGLE, JUNGLE);
/*    */           map.put(BiomeKeys.SAVANNA_PLATEAU, SAVANNA);
/*    */           map.put(BiomeKeys.SAVANNA, SAVANNA);
/*    */           map.put(BiomeKeys.WINDSWEPT_SAVANNA, SAVANNA);
/*    */           map.put(BiomeKeys.DEEP_FROZEN_OCEAN, SNOW);
/*    */           map.put(BiomeKeys.FROZEN_OCEAN, SNOW);
/*    */           map.put(BiomeKeys.FROZEN_RIVER, SNOW);
/*    */           map.put(BiomeKeys.ICE_SPIKES, SNOW);
/*    */           map.put(BiomeKeys.SNOWY_BEACH, SNOW);
/*    */           map.put(BiomeKeys.SNOWY_TAIGA, SNOW);
/*    */           map.put(BiomeKeys.SNOWY_PLAINS, SNOW);
/*    */           map.put(BiomeKeys.GROVE, SNOW);
/*    */           map.put(BiomeKeys.SNOWY_SLOPES, SNOW);
/*    */           map.put(BiomeKeys.FROZEN_PEAKS, SNOW);
/*    */           map.put(BiomeKeys.JAGGED_PEAKS, SNOW);
/*    */           map.put(BiomeKeys.SWAMP, SWAMP);
/*    */           map.put(BiomeKeys.MANGROVE_SWAMP, SWAMP);
/*    */           map.put(BiomeKeys.OLD_GROWTH_SPRUCE_TAIGA, TAIGA);
/*    */           map.put(BiomeKeys.OLD_GROWTH_PINE_TAIGA, TAIGA);
/*    */           map.put(BiomeKeys.WINDSWEPT_GRAVELLY_HILLS, TAIGA);
/*    */           map.put(BiomeKeys.WINDSWEPT_HILLS, TAIGA);
/*    */           map.put(BiomeKeys.TAIGA, TAIGA);
/*    */           map.put(BiomeKeys.WINDSWEPT_FOREST, TAIGA);
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\village\VillagerType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */