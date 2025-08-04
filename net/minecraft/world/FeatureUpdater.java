/*     */ package net.minecraft.world;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Maps;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayList;
/*     */ import java.io.IOException;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class FeatureUpdater
/*     */ {
/*     */   private static final Map<String, String> OLD_TO_NEW;
/*     */   private static final Map<String, String> ANCIENT_TO_OLD;
/*     */   private static final Set<String> NEW_STRUCTURE_NAMES = Set.of(new String[] { 
/*     */         "pillager_outpost", "mineshaft", "mansion", "jungle_pyramid", "desert_pyramid", "igloo", "ruined_portal", "shipwreck", "swamp_hut", "stronghold", 
/*     */         "monument", "ocean_ruin", "fortress", "endcity", "buried_treasure", "village", "nether_fossil", "bastion_remnant" });
/*     */   private final boolean needsUpdate;
/*     */   private final Map<String, Long2ObjectMap<NbtCompound>> featureIdToChunkNbt;
/*     */   private final Map<String, ChunkUpdateState> updateStates;
/*     */   private final List<String> oldNames;
/*     */   private final List<String> newNames;
/*     */   
/*     */   public FeatureUpdater(@Nullable PersistentStateManager persistentStateManager, List<String> oldNames, List<String> newNames) {
/*     */     int i;
/*  70 */     this.featureIdToChunkNbt = Maps.newHashMap(); this.updateStates = Maps.newHashMap(); this.oldNames = oldNames;
/*  71 */     this.newNames = newNames;
/*  72 */     init(persistentStateManager);
/*  73 */     boolean bl = false;
/*     */     
/*  75 */     for (String string : this.newNames) {
/*  76 */       i = bl | ((this.featureIdToChunkNbt.get(string) != null) ? 1 : 0);
/*     */     }
/*     */     
/*  79 */     this.needsUpdate = i;
/*     */   }
/*     */   
/*     */   public void markResolved(long chunkPos) {
/*  83 */     for (String string : this.oldNames) {
/*  84 */       ChunkUpdateState chunkUpdateState = this.updateStates.get(string);
/*  85 */       if (chunkUpdateState != null && chunkUpdateState.isRemaining(chunkPos)) {
/*  86 */         chunkUpdateState.markResolved(chunkPos);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public NbtCompound getUpdatedReferences(NbtCompound nbt) {
/*  92 */     NbtCompound nbtCompound = nbt.getCompoundOrEmpty("Level");
/*  93 */     ChunkPos chunkPos = new ChunkPos(nbtCompound.getInt("xPos", 0), nbtCompound.getInt("zPos", 0));
/*  94 */     if (needsUpdate(chunkPos.x, chunkPos.z)) {
/*  95 */       nbt = getUpdatedStarts(nbt, chunkPos);
/*     */     }
/*     */     
/*  98 */     NbtCompound nbtCompound2 = nbtCompound.getCompoundOrEmpty("Structures");
/*  99 */     NbtCompound nbtCompound3 = nbtCompound2.getCompoundOrEmpty("References");
/*     */     
/* 101 */     for (String string : this.newNames) {
/* 102 */       boolean bl = NEW_STRUCTURE_NAMES.contains(string.toLowerCase(Locale.ROOT));
/* 103 */       if (nbtCompound3.getLongArray(string).isPresent() || !bl)
/* 104 */         continue;  int i = 8;
/* 105 */       LongArrayList longArrayList = new LongArrayList();
/*     */       
/* 107 */       for (int j = chunkPos.x - 8; j <= chunkPos.x + 8; j++) {
/* 108 */         for (int k = chunkPos.z - 8; k <= chunkPos.z + 8; k++) {
/* 109 */           if (needsUpdate(j, k, string)) {
/* 110 */             longArrayList.add(ChunkPos.toLong(j, k));
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 115 */       nbtCompound3.putLongArray(string, longArrayList.toLongArray());
/*     */     } 
/*     */ 
/*     */     
/* 119 */     nbtCompound2.put("References", (NbtElement)nbtCompound3);
/* 120 */     nbtCompound.put("Structures", (NbtElement)nbtCompound2);
/* 121 */     nbt.put("Level", (NbtElement)nbtCompound);
/* 122 */     return nbt;
/*     */   }
/*     */   
/*     */   private boolean needsUpdate(int chunkX, int chunkZ, String id) {
/* 126 */     if (!this.needsUpdate)
/* 127 */       return false; 
/* 128 */     return (this.featureIdToChunkNbt.get(id) != null && ((ChunkUpdateState)this.updateStates.get(OLD_TO_NEW.get(id))).contains(ChunkPos.toLong(chunkX, chunkZ)));
/*     */   }
/*     */   
/*     */   private boolean needsUpdate(int chunkX, int chunkZ) {
/* 132 */     if (!this.needsUpdate) {
/* 133 */       return false;
/*     */     }
/* 135 */     for (String string : this.newNames) {
/* 136 */       if (this.featureIdToChunkNbt.get(string) != null && ((ChunkUpdateState)this.updateStates.get(OLD_TO_NEW.get(string))).isRemaining(ChunkPos.toLong(chunkX, chunkZ)))
/*     */       {
/* 138 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 142 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private NbtCompound getUpdatedStarts(NbtCompound nbt, ChunkPos pos) {
/* 147 */     NbtCompound nbtCompound = nbt.getCompoundOrEmpty("Level");
/* 148 */     NbtCompound nbtCompound2 = nbtCompound.getCompoundOrEmpty("Structures");
/* 149 */     NbtCompound nbtCompound3 = nbtCompound2.getCompoundOrEmpty("Starts");
/*     */     
/* 151 */     for (String string : this.newNames) {
/* 152 */       Long2ObjectMap<NbtCompound> long2ObjectMap = this.featureIdToChunkNbt.get(string);
/* 153 */       if (long2ObjectMap == null)
/* 154 */         continue;  long l = pos.toLong();
/* 155 */       if (!((ChunkUpdateState)this.updateStates.get(OLD_TO_NEW.get(string))).isRemaining(l))
/* 156 */         continue;  NbtCompound nbtCompound4 = (NbtCompound)long2ObjectMap.get(l);
/* 157 */       if (nbtCompound4 == null)
/* 158 */         continue;  nbtCompound3.put(string, (NbtElement)nbtCompound4);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 164 */     nbtCompound2.put("Starts", (NbtElement)nbtCompound3);
/* 165 */     nbtCompound.put("Structures", (NbtElement)nbtCompound2);
/* 166 */     nbt.put("Level", (NbtElement)nbtCompound);
/* 167 */     return nbt;
/*     */   }
/*     */   
/*     */   private void init(@Nullable PersistentStateManager persistentStateManager) {
/* 171 */     if (persistentStateManager == null)
/* 172 */       return;  for (Iterator<String> iterator = this.oldNames.iterator(); iterator.hasNext(); ) { String string = iterator.next();
/* 173 */       NbtCompound nbtCompound = new NbtCompound();
/*     */       
/*     */       try {
/* 176 */         nbtCompound = persistentStateManager.readNbt(string, DataFixTypes.SAVED_DATA_STRUCTURE_FEATURE_INDICES, 1493).getCompoundOrEmpty("data").getCompoundOrEmpty("Features");
/*     */ 
/*     */         
/* 179 */         if (nbtCompound.isEmpty()) {
/*     */           continue;
/*     */         }
/* 182 */       } catch (IOException iOException) {}
/*     */ 
/*     */       
/* 185 */       nbtCompound.forEach((key, nbt) -> {
/*     */             NbtCompound nbtCompound; if (nbt instanceof NbtCompound) {
/*     */               nbtCompound = (NbtCompound)nbt;
/*     */             } else {
/*     */               return;
/*     */             } 
/*     */             long l = ChunkPos.toLong(nbtCompound.getInt("ChunkX", 0), nbtCompound.getInt("ChunkZ", 0));
/*     */             NbtList nbtList = nbtCompound.getListOrEmpty("Children");
/*     */             if (!nbtList.isEmpty()) {
/*     */               Optional<String> optional = nbtList.getCompound(0).flatMap(());
/*     */               Objects.requireNonNull(ANCIENT_TO_OLD);
/*     */               optional.map(ANCIENT_TO_OLD::get).ifPresent(());
/*     */             } 
/*     */             nbtCompound.getString("id").ifPresent(());
/*     */           });
/* 200 */       String string2 = string + "_index";
/* 201 */       ChunkUpdateState chunkUpdateState = persistentStateManager.<ChunkUpdateState>getOrCreate(ChunkUpdateState.createStateType(string2));
/* 202 */       if (chunkUpdateState.getAll().isEmpty()) {
/* 203 */         ChunkUpdateState chunkUpdateState2 = new ChunkUpdateState();
/* 204 */         this.updateStates.put(string, chunkUpdateState2);
/* 205 */         nbtCompound.forEach((key, nbt) -> {
/*     */               if (nbt instanceof NbtCompound) {
/*     */                 NbtCompound nbtCompound = (NbtCompound)nbt; chunkUpdateState.add(ChunkPos.toLong(nbtCompound.getInt("ChunkX", 0), nbtCompound.getInt("ChunkZ", 0)));
/*     */               } 
/*     */             }); continue;
/*     */       } 
/* 211 */       this.updateStates.put(string, chunkUpdateState); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static FeatureUpdater create(RegistryKey<World> world, @Nullable PersistentStateManager persistentStateManager) {
/* 218 */     if (world == World.OVERWORLD) {
/* 219 */       return new FeatureUpdater(persistentStateManager, 
/*     */           
/* 221 */           (List<String>)ImmutableList.of("Monument", "Stronghold", "Village", "Mineshaft", "Temple", "Mansion"), 
/* 222 */           (List<String>)ImmutableList.of("Village", "Mineshaft", "Mansion", "Igloo", "Desert_Pyramid", "Jungle_Pyramid", "Swamp_Hut", "Stronghold", "Monument"));
/*     */     }
/* 224 */     if (world == World.NETHER) {
/* 225 */       ImmutableList immutableList = ImmutableList.of("Fortress");
/* 226 */       return new FeatureUpdater(persistentStateManager, (List<String>)immutableList, (List<String>)immutableList);
/* 227 */     }  if (world == World.END) {
/* 228 */       ImmutableList immutableList = ImmutableList.of("EndCity");
/* 229 */       return new FeatureUpdater(persistentStateManager, (List<String>)immutableList, (List<String>)immutableList);
/*     */     } 
/* 231 */     throw new RuntimeException(String.format(Locale.ROOT, "Unknown dimension type : %s", new Object[] { world }));
/*     */   }
/*     */   
/*     */   static {
/*     */     OLD_TO_NEW = (Map<String, String>)Util.make(Maps.newHashMap(), map -> {
/*     */           map.put("Village", "Village");
/*     */           map.put("Mineshaft", "Mineshaft");
/*     */           map.put("Mansion", "Mansion");
/*     */           map.put("Igloo", "Temple");
/*     */           map.put("Desert_Pyramid", "Temple");
/*     */           map.put("Jungle_Pyramid", "Temple");
/*     */           map.put("Swamp_Hut", "Temple");
/*     */           map.put("Stronghold", "Stronghold");
/*     */           map.put("Monument", "Monument");
/*     */           map.put("Fortress", "Fortress");
/*     */           map.put("EndCity", "EndCity");
/*     */         });
/*     */     ANCIENT_TO_OLD = (Map<String, String>)Util.make(Maps.newHashMap(), map -> {
/*     */           map.put("Iglu", "Igloo");
/*     */           map.put("TeDP", "Desert_Pyramid");
/*     */           map.put("TeJP", "Jungle_Pyramid");
/*     */           map.put("TeSH", "Swamp_Hut");
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\FeatureUpdater.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */