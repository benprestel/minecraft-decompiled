/*     */ package net.minecraft.world.chunk;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.Collections;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.jetbrains.annotations.VisibleForTesting;
/*     */ 
/*     */ 
/*     */ public class ChunkStatus
/*     */ {
/*     */   public static final int field_35470 = 8;
/*     */   private static final EnumSet<Heightmap.Type> WORLD_GEN_HEIGHTMAP_TYPES = EnumSet.of(Heightmap.Type.OCEAN_FLOOR_WG, Heightmap.Type.WORLD_SURFACE_WG);
/*     */   public static final EnumSet<Heightmap.Type> NORMAL_HEIGHTMAP_TYPES = EnumSet.of(Heightmap.Type.OCEAN_FLOOR, Heightmap.Type.WORLD_SURFACE, Heightmap.Type.MOTION_BLOCKING, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES);
/*     */   public static final ChunkStatus EMPTY = register("empty", null, WORLD_GEN_HEIGHTMAP_TYPES, ChunkType.PROTOCHUNK);
/*     */   public static final ChunkStatus STRUCTURE_STARTS = register("structure_starts", EMPTY, WORLD_GEN_HEIGHTMAP_TYPES, ChunkType.PROTOCHUNK);
/*     */   public static final ChunkStatus STRUCTURE_REFERENCES = register("structure_references", STRUCTURE_STARTS, WORLD_GEN_HEIGHTMAP_TYPES, ChunkType.PROTOCHUNK);
/*     */   public static final ChunkStatus BIOMES = register("biomes", STRUCTURE_REFERENCES, WORLD_GEN_HEIGHTMAP_TYPES, ChunkType.PROTOCHUNK);
/*     */   public static final ChunkStatus NOISE = register("noise", BIOMES, WORLD_GEN_HEIGHTMAP_TYPES, ChunkType.PROTOCHUNK);
/*     */   public static final ChunkStatus SURFACE = register("surface", NOISE, WORLD_GEN_HEIGHTMAP_TYPES, ChunkType.PROTOCHUNK);
/*     */   public static final ChunkStatus CARVERS = register("carvers", SURFACE, NORMAL_HEIGHTMAP_TYPES, ChunkType.PROTOCHUNK);
/*     */   public static final ChunkStatus FEATURES = register("features", CARVERS, NORMAL_HEIGHTMAP_TYPES, ChunkType.PROTOCHUNK);
/*     */   public static final ChunkStatus INITIALIZE_LIGHT = register("initialize_light", FEATURES, NORMAL_HEIGHTMAP_TYPES, ChunkType.PROTOCHUNK);
/*     */   public static final ChunkStatus LIGHT = register("light", INITIALIZE_LIGHT, NORMAL_HEIGHTMAP_TYPES, ChunkType.PROTOCHUNK);
/*     */   public static final ChunkStatus SPAWN = register("spawn", LIGHT, NORMAL_HEIGHTMAP_TYPES, ChunkType.PROTOCHUNK);
/*     */   public static final ChunkStatus FULL = register("full", SPAWN, NORMAL_HEIGHTMAP_TYPES, ChunkType.LEVELCHUNK);
/*     */   public static final Codec<ChunkStatus> CODEC = Registries.CHUNK_STATUS.getCodec();
/*     */   private final int index;
/*     */   private final ChunkStatus previous;
/*     */   private final ChunkType chunkType;
/*     */   private final EnumSet<Heightmap.Type> heightMapTypes;
/*     */   
/*     */   private static ChunkStatus register(String id, @Nullable ChunkStatus previous, EnumSet<Heightmap.Type> heightMapTypes, ChunkType chunkType) {
/*  40 */     return (ChunkStatus)Registry.register((Registry)Registries.CHUNK_STATUS, id, new ChunkStatus(previous, heightMapTypes, chunkType));
/*     */   }
/*     */   
/*     */   public static List<ChunkStatus> createOrderedList() {
/*  44 */     List<ChunkStatus> list = Lists.newArrayList();
/*     */     
/*     */     ChunkStatus chunkStatus;
/*  47 */     for (chunkStatus = FULL; chunkStatus.getPrevious() != chunkStatus; chunkStatus = chunkStatus.getPrevious()) {
/*  48 */       list.add(chunkStatus);
/*     */     }
/*     */     
/*  51 */     list.add(chunkStatus);
/*  52 */     Collections.reverse(list);
/*  53 */     return list;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   protected ChunkStatus(@Nullable ChunkStatus previous, EnumSet<Heightmap.Type> heightMapTypes, ChunkType chunkType) {
/*  58 */     this.previous = (previous == null) ? this : previous;
/*  59 */     this.chunkType = chunkType;
/*  60 */     this.heightMapTypes = heightMapTypes;
/*  61 */     this.index = (previous == null) ? 0 : (previous.getIndex() + 1);
/*     */   }
/*     */   
/*     */   public int getIndex() {
/*  65 */     return this.index;
/*     */   }
/*     */   
/*     */   public ChunkStatus getPrevious() {
/*  69 */     return this.previous;
/*     */   }
/*     */   
/*     */   public ChunkType getChunkType() {
/*  73 */     return this.chunkType;
/*     */   }
/*     */   
/*     */   public static ChunkStatus byId(String id) {
/*  77 */     return (ChunkStatus)Registries.CHUNK_STATUS.get(Identifier.tryParse(id));
/*     */   }
/*     */   
/*     */   public EnumSet<Heightmap.Type> getHeightmapTypes() {
/*  81 */     return this.heightMapTypes;
/*     */   }
/*     */   
/*     */   public boolean isAtLeast(ChunkStatus other) {
/*  85 */     return (getIndex() >= other.getIndex());
/*     */   }
/*     */   
/*     */   public boolean isLaterThan(ChunkStatus other) {
/*  89 */     return (getIndex() > other.getIndex());
/*     */   }
/*     */   
/*     */   public boolean isAtMost(ChunkStatus other) {
/*  93 */     return (getIndex() <= other.getIndex());
/*     */   }
/*     */   
/*     */   public boolean isEarlierThan(ChunkStatus other) {
/*  97 */     return (getIndex() < other.getIndex());
/*     */   }
/*     */   
/*     */   public static ChunkStatus max(ChunkStatus a, ChunkStatus b) {
/* 101 */     return a.isLaterThan(b) ? a : b;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 105 */     return getId();
/*     */   }
/*     */   
/*     */   public String getId() {
/* 109 */     return Registries.CHUNK_STATUS.getId(this).toString();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ChunkStatus.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */