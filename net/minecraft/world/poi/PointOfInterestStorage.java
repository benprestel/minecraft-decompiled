/*     */ package net.minecraft.world.poi;
/*     */ 
/*     */ import com.mojang.datafixers.DataFixer;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ByteMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.BiPredicate;
/*     */ import java.util.function.BooleanSupplier;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.IntStream;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.PointOfInterestTypeTags;
/*     */ import net.minecraft.server.world.ChunkErrorHandler;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.annotation.Debug;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.SectionDistanceLevelPropagator;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.chunk.ChunkSection;
/*     */ import net.minecraft.world.chunk.ChunkStatus;
/*     */ import net.minecraft.world.storage.ChunkPosKeyedStorage;
/*     */ import net.minecraft.world.storage.SerializingRegionBasedStorage;
/*     */ import net.minecraft.world.storage.StorageKey;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PointOfInterestStorage
/*     */   extends SerializingRegionBasedStorage<PointOfInterestSet, PointOfInterestSet.Serialized>
/*     */ {
/*     */   public static final int field_30265 = 6;
/*     */   public static final int field_30266 = 1;
/*     */   private final PointOfInterestDistanceTracker pointOfInterestDistanceTracker;
/*     */   private final LongSet preloadedChunks;
/*     */   
/*     */   public PointOfInterestStorage(StorageKey storageKey, Path directory, DataFixer dataFixer, boolean dsync, DynamicRegistryManager registryManager, ChunkErrorHandler errorHandler, HeightLimitView world) {
/*  57 */     super(new ChunkPosKeyedStorage(storageKey, directory, dataFixer, dsync, DataFixTypes.POI_CHUNK), PointOfInterestSet.Serialized.CODEC, PointOfInterestSet::toSerialized, PointOfInterestSet.Serialized::toPointOfInterestSet, PointOfInterestSet::new, registryManager, errorHandler, world); this.preloadedChunks = (LongSet)new LongOpenHashSet();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  66 */     this.pointOfInterestDistanceTracker = new PointOfInterestDistanceTracker(this);
/*     */   }
/*     */   
/*     */   public void add(BlockPos pos, RegistryEntry<PointOfInterestType> type) {
/*  70 */     ((PointOfInterestSet)getOrCreate(ChunkSectionPos.toLong(pos))).add(pos, type);
/*     */   }
/*     */   
/*     */   public void remove(BlockPos pos) {
/*  74 */     get(ChunkSectionPos.toLong(pos)).ifPresent(poiSet -> poiSet.remove(blockPos));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public long count(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) {
/*  80 */     return getInCircle(typePredicate, pos, radius, occupationStatus).count();
/*     */   }
/*     */   
/*     */   public boolean hasTypeAt(RegistryKey<PointOfInterestType> type, BlockPos pos) {
/*  84 */     return test(pos, entry -> entry.matchesKey(registryKey));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Stream<PointOfInterest> getInSquare(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) {
/*  90 */     int i = Math.floorDiv(radius, 16) + 1;
/*  91 */     return ChunkPos.stream(new ChunkPos(pos), i).flatMap(chunkPos -> getInChunk(predicate, chunkPos, occupationStatus)).filter(poi -> {
/*     */           BlockPos blockPos2 = poi.getPos();
/*  93 */           return (Math.abs(blockPos2.getX() - blockPos.getX()) <= i && Math.abs(blockPos2.getZ() - blockPos.getZ()) <= i);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Stream<PointOfInterest> getInCircle(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) {
/* 100 */     int i = radius * radius;
/* 101 */     return getInSquare(typePredicate, pos, radius, occupationStatus).filter(poi -> (poi.getPos().getSquaredDistance((Vec3i)blockPos) <= i));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Debug
/*     */   public Stream<PointOfInterest> getInChunk(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, ChunkPos chunkPos, OccupationStatus occupationStatus) {
/* 108 */     return IntStream.rangeClosed(this.world.getBottomSectionCoord(), this.world.getTopSectionCoord()).boxed()
/*     */       
/* 110 */       .map(coord -> get(ChunkSectionPos.from(chunkPos, coord.intValue()).asLong()))
/* 111 */       .filter(Optional::isPresent)
/* 112 */       .flatMap(poiSet -> ((PointOfInterestSet)poiSet.get()).get(predicate, occupationStatus));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Stream<BlockPos> getPositions(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, Predicate<BlockPos> posPredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) {
/* 122 */     return getInCircle(typePredicate, pos, radius, occupationStatus).<BlockPos>map(PointOfInterest::getPos).filter(posPredicate);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Stream<Pair<RegistryEntry<PointOfInterestType>, BlockPos>> getTypesAndPositions(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, Predicate<BlockPos> posPredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) {
/* 132 */     return getInCircle(typePredicate, pos, radius, occupationStatus)
/* 133 */       .filter(poi -> predicate.test(poi.getPos()))
/* 134 */       .map(poi -> Pair.of(poi.getType(), poi.getPos()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Stream<Pair<RegistryEntry<PointOfInterestType>, BlockPos>> getSortedTypesAndPositions(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, Predicate<BlockPos> posPredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) {
/* 144 */     return getTypesAndPositions(typePredicate, posPredicate, pos, radius, occupationStatus)
/* 145 */       .sorted(Comparator.comparingDouble(pair -> ((BlockPos)pair.getSecond()).getSquaredDistance((Vec3i)blockPos)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<BlockPos> getPosition(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, Predicate<BlockPos> posPredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) {
/* 155 */     return getPositions(typePredicate, posPredicate, pos, radius, occupationStatus).findFirst();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<BlockPos> getNearestPosition(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) {
/* 161 */     return getInCircle(typePredicate, pos, radius, occupationStatus)
/* 162 */       .<BlockPos>map(PointOfInterest::getPos)
/* 163 */       .min(Comparator.comparingDouble(poiPos -> poiPos.getSquaredDistance((Vec3i)blockPos)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<Pair<RegistryEntry<PointOfInterestType>, BlockPos>> getNearestTypeAndPosition(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) {
/* 169 */     return getInCircle(typePredicate, pos, radius, occupationStatus)
/* 170 */       .min(Comparator.comparingDouble(poi -> poi.getPos().getSquaredDistance((Vec3i)blockPos)))
/* 171 */       .map(poi -> Pair.of(poi.getType(), poi.getPos()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<BlockPos> getNearestPosition(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, Predicate<BlockPos> posPredicate, BlockPos pos, int radius, OccupationStatus occupationStatus) {
/* 181 */     return getInCircle(typePredicate, pos, radius, occupationStatus)
/* 182 */       .<BlockPos>map(PointOfInterest::getPos)
/* 183 */       .filter(posPredicate)
/* 184 */       .min(Comparator.comparingDouble(poiPos -> poiPos.getSquaredDistance((Vec3i)blockPos)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<BlockPos> getPosition(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, BiPredicate<RegistryEntry<PointOfInterestType>, BlockPos> posPredicate, BlockPos pos, int radius) {
/* 190 */     return getInCircle(typePredicate, pos, radius, OccupationStatus.HAS_SPACE)
/* 191 */       .filter(poi -> biPredicate.test(poi.getType(), poi.getPos()))
/* 192 */       .findFirst()
/* 193 */       .map(poi -> {
/*     */           poi.reserveTicket();
/*     */           return poi.getPos();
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
/*     */   public Optional<BlockPos> getPosition(Predicate<RegistryEntry<PointOfInterestType>> typePredicate, Predicate<BlockPos> positionPredicate, OccupationStatus occupationStatus, BlockPos pos, int radius, Random random) {
/* 207 */     List<PointOfInterest> list = Util.copyShuffled(getInCircle(typePredicate, pos, radius, occupationStatus), random);
/* 208 */     return list.stream().filter(poi -> predicate.test(poi.getPos())).findFirst().map(PointOfInterest::getPos);
/*     */   }
/*     */   
/*     */   public boolean releaseTicket(BlockPos pos) {
/* 212 */     return ((Boolean)get(ChunkSectionPos.toLong(pos))
/* 213 */       .map(poiSet -> Boolean.valueOf(poiSet.releaseTicket(blockPos)))
/* 214 */       .orElseThrow(() -> (IllegalStateException)Util.getFatalOrPause(new IllegalStateException("POI never registered at " + String.valueOf(blockPos))))).booleanValue();
/*     */   }
/*     */   
/*     */   public boolean test(BlockPos pos, Predicate<RegistryEntry<PointOfInterestType>> predicate) {
/* 218 */     return ((Boolean)get(ChunkSectionPos.toLong(pos)).map(poiSet -> Boolean.valueOf(poiSet.test(blockPos, predicate))).orElse(Boolean.valueOf(false))).booleanValue();
/*     */   }
/*     */   
/*     */   public Optional<RegistryEntry<PointOfInterestType>> getType(BlockPos pos) {
/* 222 */     return get(ChunkSectionPos.toLong(pos)).flatMap(poiSet -> poiSet.getType(blockPos));
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   @Debug
/*     */   public int getFreeTickets(BlockPos pos) {
/* 228 */     return ((Integer)get(ChunkSectionPos.toLong(pos)).map(poiSet -> Integer.valueOf(poiSet.getFreeTickets(blockPos))).orElse(Integer.valueOf(0))).intValue();
/*     */   }
/*     */   
/*     */   public int getDistanceFromNearestOccupied(ChunkSectionPos pos) {
/* 232 */     this.pointOfInterestDistanceTracker.update();
/* 233 */     return this.pointOfInterestDistanceTracker.getLevel(pos.asLong());
/*     */   }
/*     */   
/*     */   boolean isOccupied(long pos) {
/* 237 */     Optional<PointOfInterestSet> optional = getIfLoaded(pos);
/* 238 */     if (optional == null) {
/* 239 */       return false;
/*     */     }
/* 241 */     return ((Boolean)optional.<Boolean>map(poiSet -> Boolean.valueOf(poiSet.get((), OccupationStatus.IS_OCCUPIED).findAny().isPresent())).orElse(Boolean.valueOf(false))).booleanValue();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void tick(BooleanSupplier shouldKeepTicking) {
/* 248 */     super.tick(shouldKeepTicking);
/* 249 */     this.pointOfInterestDistanceTracker.update();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onUpdate(long pos) {
/* 254 */     super.onUpdate(pos);
/* 255 */     this.pointOfInterestDistanceTracker.update(pos, this.pointOfInterestDistanceTracker.getInitialLevel(pos), false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onLoad(long pos) {
/* 260 */     this.pointOfInterestDistanceTracker.update(pos, this.pointOfInterestDistanceTracker.getInitialLevel(pos), false);
/*     */   }
/*     */   
/*     */   public void initForPalette(ChunkSectionPos sectionPos, ChunkSection chunkSection) {
/* 264 */     Util.ifPresentOrElse(get(sectionPos.asLong()), poiSet -> poiSet.updatePointsOfInterest(()), () -> {
/*     */           if (shouldScan(chunkSection)) {
/*     */             PointOfInterestSet pointOfInterestSet = (PointOfInterestSet)getOrCreate(chunkSectionPos.asLong());
/*     */             Objects.requireNonNull(pointOfInterestSet);
/*     */             scanAndPopulate(chunkSection, chunkSectionPos, pointOfInterestSet::add);
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean shouldScan(ChunkSection chunkSection) {
/* 277 */     return chunkSection.hasAny(PointOfInterestTypes::isPointOfInterest);
/*     */   }
/*     */   
/*     */   private void scanAndPopulate(ChunkSection chunkSection, ChunkSectionPos sectionPos, BiConsumer<BlockPos, RegistryEntry<PointOfInterestType>> populator) {
/* 281 */     sectionPos.streamBlocks().forEach(pos -> {
/*     */           BlockState blockState = chunkSection.getBlockState(ChunkSectionPos.getLocalCoord(pos.getX()), ChunkSectionPos.getLocalCoord(pos.getY()), ChunkSectionPos.getLocalCoord(pos.getZ()));
/*     */           PointOfInterestTypes.getTypeForState(blockState).ifPresent(());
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
/*     */   public void preloadChunks(WorldView world, BlockPos pos, int radius) {
/* 298 */     ChunkSectionPos.stream(new ChunkPos(pos), Math.floorDiv(radius, 16), this.world.getBottomSectionCoord(), this.world.getTopSectionCoord())
/* 299 */       .map(sectionPos -> Pair.of(sectionPos, get(sectionPos.asLong())))
/* 300 */       .filter(pair -> !((Boolean)((Optional)pair.getSecond()).map(PointOfInterestSet::isValid).orElse(Boolean.valueOf(false))).booleanValue())
/* 301 */       .map(pair -> ((ChunkSectionPos)pair.getFirst()).toChunkPos())
/* 302 */       .filter(chunkPos -> this.preloadedChunks.add(chunkPos.toLong()))
/* 303 */       .forEach(chunkPos -> worldView.getChunk(chunkPos.x, chunkPos.z, ChunkStatus.EMPTY));
/*     */   }
/*     */ 
/*     */   
/*     */   public enum OccupationStatus
/*     */   {
/* 309 */     HAS_SPACE((String)PointOfInterest::hasSpace), IS_OCCUPIED((String)PointOfInterest::isOccupied), ANY((String)(poi -> true));
/*     */     
/*     */     private final Predicate<? super PointOfInterest> predicate;
/*     */     
/*     */     OccupationStatus(Predicate<? super PointOfInterest> predicate) {
/* 314 */       this.predicate = predicate;
/*     */     }
/*     */     
/*     */     public Predicate<? super PointOfInterest> getPredicate() {
/* 318 */       return this.predicate;
/*     */     }
/*     */   }
/*     */   
/*     */   private final class PointOfInterestDistanceTracker extends SectionDistanceLevelPropagator {
/*     */     private final Long2ByteMap distances;
/*     */     
/*     */     protected PointOfInterestDistanceTracker(PointOfInterestStorage pointOfInterestStorage) {
/* 326 */       super(7, 16, 256); this.distances = (Long2ByteMap)new Long2ByteOpenHashMap();
/* 327 */       this.distances.defaultReturnValue((byte)7);
/*     */     }
/*     */ 
/*     */     
/*     */     protected int getInitialLevel(long id) {
/* 332 */       return this.field_18485.isOccupied(id) ? 0 : 7;
/*     */     }
/*     */ 
/*     */     
/*     */     protected int getLevel(long id) {
/* 337 */       return this.distances.get(id);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void setLevel(long id, int level) {
/* 342 */       if (level > 6) {
/* 343 */         this.distances.remove(id);
/*     */       } else {
/* 345 */         this.distances.put(id, (byte)level);
/*     */       } 
/*     */     }
/*     */     
/*     */     public void update() {
/* 350 */       applyPendingUpdates(2147483647);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\poi\PointOfInterestStorage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */