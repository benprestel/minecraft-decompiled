/*     */ package net.minecraft.world.poi;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.shorts.Short2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.shorts.Short2ObjectOpenHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class PointOfInterestSet {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final Short2ObjectMap<PointOfInterest> pointsOfInterestByPos;
/*     */   private final Map<RegistryEntry<PointOfInterestType>, Set<PointOfInterest>> pointsOfInterestByType;
/*     */   private final Runnable updateListener;
/*     */   private boolean valid;
/*     */   
/*     */   public PointOfInterestSet(Runnable updateListener) {
/*  35 */     this(updateListener, true, (List<PointOfInterest>)ImmutableList.of());
/*     */   }
/*     */   
/*     */   PointOfInterestSet(Runnable updateListener, boolean valid, List<PointOfInterest> pois) {
/*  39 */     this.pointsOfInterestByPos = (Short2ObjectMap<PointOfInterest>)new Short2ObjectOpenHashMap(); this.pointsOfInterestByType = Maps.newHashMap(); this.updateListener = updateListener;
/*  40 */     this.valid = valid;
/*  41 */     pois.forEach(this::add);
/*     */   }
/*     */   
/*     */   public Serialized toSerialized() {
/*  45 */     return new Serialized(this.valid, this.pointsOfInterestByPos.values().stream().map(PointOfInterest::toSerialized).toList());
/*     */   }
/*     */   
/*     */   public Stream<PointOfInterest> get(Predicate<RegistryEntry<PointOfInterestType>> predicate, PointOfInterestStorage.OccupationStatus occupationStatus) {
/*  49 */     return this.pointsOfInterestByType.entrySet()
/*     */       
/*  51 */       .stream()
/*  52 */       .filter(entry -> predicate.test((RegistryEntry)entry.getKey()))
/*  53 */       .flatMap(entry -> ((Set)entry.getValue()).stream())
/*  54 */       .filter(occupationStatus.getPredicate());
/*     */   }
/*     */   
/*     */   public void add(BlockPos pos, RegistryEntry<PointOfInterestType> type) {
/*  58 */     if (add(new PointOfInterest(pos, type, this.updateListener))) {
/*  59 */       LOGGER.debug("Added POI of type {} @ {}", type.getIdAsString(), pos);
/*  60 */       this.updateListener.run();
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean add(PointOfInterest poi) {
/*  65 */     BlockPos blockPos = poi.getPos();
/*  66 */     RegistryEntry<PointOfInterestType> registryEntry = poi.getType();
/*  67 */     short s = ChunkSectionPos.packLocal(blockPos);
/*  68 */     PointOfInterest pointOfInterest = (PointOfInterest)this.pointsOfInterestByPos.get(s);
/*  69 */     if (pointOfInterest != null) {
/*  70 */       if (registryEntry.equals(pointOfInterest.getType())) {
/*  71 */         return false;
/*     */       }
/*     */       
/*  74 */       Util.logErrorOrPause("POI data mismatch: already registered at " + String.valueOf(blockPos));
/*     */     } 
/*     */     
/*  77 */     this.pointsOfInterestByPos.put(s, poi);
/*  78 */     ((Set<PointOfInterest>)this.pointsOfInterestByType.computeIfAbsent(registryEntry, type -> Sets.newHashSet())).add(poi);
/*  79 */     return true;
/*     */   }
/*     */   
/*     */   public void remove(BlockPos pos) {
/*  83 */     PointOfInterest pointOfInterest = (PointOfInterest)this.pointsOfInterestByPos.remove(ChunkSectionPos.packLocal(pos));
/*  84 */     if (pointOfInterest == null) {
/*  85 */       LOGGER.error("POI data mismatch: never registered at {}", pos); return;
/*     */     } 
/*  87 */     ((Set)this.pointsOfInterestByType.get(pointOfInterest.getType())).remove(pointOfInterest);
/*  88 */     Objects.requireNonNull(pointOfInterest); Objects.requireNonNull(pointOfInterest); LOGGER.debug("Removed POI of type {} @ {}", LogUtils.defer(pointOfInterest::getType), LogUtils.defer(pointOfInterest::getPos));
/*  89 */     this.updateListener.run();
/*     */   }
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   @Debug
/*     */   public int getFreeTickets(BlockPos pos) {
/*  96 */     return ((Integer)get(pos).<Integer>map(PointOfInterest::getFreeTickets).orElse(Integer.valueOf(0))).intValue();
/*     */   }
/*     */   
/*     */   public boolean releaseTicket(BlockPos pos) {
/* 100 */     PointOfInterest pointOfInterest = (PointOfInterest)this.pointsOfInterestByPos.get(ChunkSectionPos.packLocal(pos));
/* 101 */     if (pointOfInterest == null) {
/* 102 */       throw (IllegalStateException)Util.getFatalOrPause(new IllegalStateException("POI never registered at " + String.valueOf(pos)));
/*     */     }
/* 104 */     boolean bl = pointOfInterest.releaseTicket();
/* 105 */     this.updateListener.run();
/* 106 */     return bl;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean test(BlockPos pos, Predicate<RegistryEntry<PointOfInterestType>> predicate) {
/* 111 */     return getType(pos).filter(predicate).isPresent();
/*     */   }
/*     */   
/*     */   public Optional<RegistryEntry<PointOfInterestType>> getType(BlockPos pos) {
/* 115 */     return get(pos).map(PointOfInterest::getType);
/*     */   }
/*     */   
/*     */   private Optional<PointOfInterest> get(BlockPos pos) {
/* 119 */     return Optional.ofNullable((PointOfInterest)this.pointsOfInterestByPos.get(ChunkSectionPos.packLocal(pos)));
/*     */   }
/*     */   
/*     */   public void updatePointsOfInterest(Consumer<BiConsumer<BlockPos, RegistryEntry<PointOfInterestType>>> updater) {
/* 123 */     if (!this.valid) {
/* 124 */       Short2ObjectOpenHashMap short2ObjectOpenHashMap = new Short2ObjectOpenHashMap(this.pointsOfInterestByPos);
/* 125 */       clear();
/* 126 */       updater.accept((pos, poiEntry) -> {
/*     */             short s = ChunkSectionPos.packLocal(pos);
/*     */ 
/*     */             
/*     */             PointOfInterest pointOfInterest = (PointOfInterest)short2ObjectMap.computeIfAbsent(s, ());
/*     */             
/*     */             add(pointOfInterest);
/*     */           });
/*     */       
/* 135 */       this.valid = true;
/* 136 */       this.updateListener.run();
/*     */     } 
/*     */   }
/*     */   
/*     */   private void clear() {
/* 141 */     this.pointsOfInterestByPos.clear();
/* 142 */     this.pointsOfInterestByType.clear();
/*     */   }
/*     */   
/*     */   boolean isValid() {
/* 146 */     return this.valid;
/*     */   }
/*     */   public static final class Serialized extends Record { private final boolean isValid;
/*     */     
/*     */     static {
/* 151 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.BOOL.lenientOptionalFieldOf("Valid", Boolean.valueOf(false)).forGetter(Serialized::isValid), (App)PointOfInterest.Serialized.CODEC.listOf().fieldOf("Records").forGetter(Serialized::records)).apply((Applicative)instance, Serialized::new));
/*     */     } private final List<PointOfInterest.Serialized> records; public static final Codec<Serialized> CODEC; public List<PointOfInterest.Serialized> records() {
/*     */       return this.records;
/*     */     }
/*     */     public boolean isValid() {
/*     */       return this.isValid;
/*     */     }
/*     */     public PointOfInterestSet toPointOfInterestSet(Runnable updateListener) {
/* 159 */       return new PointOfInterestSet(updateListener, this.isValid, this.records.stream().map(serialized -> serialized.toPointOfInterest(runnable)).toList());
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/poi/PointOfInterestSet$Serialized;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/poi/PointOfInterestSet$Serialized;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/poi/PointOfInterestSet$Serialized;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/poi/PointOfInterestSet$Serialized;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/poi/PointOfInterestSet$Serialized;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/poi/PointOfInterestSet$Serialized;
/*     */     }
/*     */     
/*     */     public Serialized(boolean bl, List<PointOfInterest.Serialized> list) {
/*     */       this.isValid = bl;
/*     */       this.records = list;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\poi\PointOfInterestSet.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */