/*     */ package net.minecraft.entity.ai;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.Streams;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.mob.Angriness;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class WardenAngerManager {
/*     */   @VisibleForTesting
/*     */   protected static final int field_38733 = 2;
/*     */   @VisibleForTesting
/*     */   protected static final int MAX_ANGER = 150;
/*     */   private static final int ANGER_DECREASE_PER_TICK = 1;
/*     */   
/*     */   static {
/*  40 */     SUSPECT_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Uuids.INT_STREAM_CODEC.fieldOf("uuid").forGetter(Pair::getFirst), (App)Codecs.NON_NEGATIVE_INT.fieldOf("anger").forGetter(Pair::getSecond)).apply((Applicative)instance, Pair::of));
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
/*     */ 
/*     */   
/*     */   public static Codec<WardenAngerManager> createCodec(Predicate<Entity> suspectPredicate) {
/*  56 */     return RecordCodecBuilder.create(instance -> instance.group((App)SUSPECT_CODEC.listOf().fieldOf("suspects").orElse(Collections.emptyList()).forGetter(WardenAngerManager::getSuspects)).apply((Applicative)instance, ()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  62 */   private int updateTimer = MathHelper.nextBetween(Random.create(), 0, 2); int primeAnger; private static final Codec<Pair<UUID, Integer>> SUSPECT_CODEC; private final Predicate<Entity> suspectPredicate; @VisibleForTesting protected final ArrayList<Entity> suspects; private final SuspectComparator suspectComparator; @VisibleForTesting protected final Object2IntMap<Entity> suspectsToAngerLevel; @VisibleForTesting protected final Object2IntMap<UUID> suspectUuidsToAngerLevel; public WardenAngerManager(Predicate<Entity> suspectPredicate, List<Pair<UUID, Integer>> suspectUuidsToAngerLevel) { this.suspectPredicate = suspectPredicate;
/*  63 */     this.suspects = new ArrayList<>();
/*  64 */     this.suspectComparator = new SuspectComparator(this);
/*  65 */     this.suspectsToAngerLevel = (Object2IntMap<Entity>)new Object2IntOpenHashMap();
/*  66 */     this.suspectUuidsToAngerLevel = (Object2IntMap<UUID>)new Object2IntOpenHashMap(suspectUuidsToAngerLevel.size());
/*  67 */     suspectUuidsToAngerLevel.forEach(suspect -> this.suspectUuidsToAngerLevel.put(suspect.getFirst(), (Integer)suspect.getSecond())); }
/*     */ 
/*     */   
/*     */   private List<Pair<UUID, Integer>> getSuspects() {
/*  71 */     return (List<Pair<UUID, Integer>>)Streams.concat(new Stream[] { this.suspects
/*  72 */           .stream().map(suspect -> Pair.of(suspect.getUuid(), Integer.valueOf(this.suspectsToAngerLevel.getInt(suspect)))), this.suspectUuidsToAngerLevel
/*  73 */           .object2IntEntrySet().stream().map(suspect -> Pair.of(suspect.getKey(), Integer.valueOf(suspect.getIntValue())))
/*     */         
/*  75 */         }).collect(Collectors.toList());
/*     */   }
/*     */   
/*     */   public void tick(ServerWorld world, Predicate<Entity> suspectPredicate) {
/*  79 */     this.updateTimer--;
/*  80 */     if (this.updateTimer <= 0) {
/*  81 */       updateSuspectsMap(world);
/*  82 */       this.updateTimer = 2;
/*     */     } 
/*     */     
/*  85 */     ObjectIterator<Object2IntMap.Entry<UUID>> objectIterator = this.suspectUuidsToAngerLevel.object2IntEntrySet().iterator();
/*     */     
/*  87 */     while (objectIterator.hasNext()) {
/*  88 */       Object2IntMap.Entry<UUID> entry = (Object2IntMap.Entry<UUID>)objectIterator.next();
/*  89 */       int i = entry.getIntValue();
/*  90 */       if (i <= 1) {
/*  91 */         objectIterator.remove(); continue;
/*     */       } 
/*  93 */       entry.setValue(i - 1);
/*     */     } 
/*     */ 
/*     */     
/*  97 */     ObjectIterator<Object2IntMap.Entry<Entity>> objectIterator2 = this.suspectsToAngerLevel.object2IntEntrySet().iterator();
/*     */     
/*  99 */     while (objectIterator2.hasNext()) {
/* 100 */       Object2IntMap.Entry<Entity> entry2 = (Object2IntMap.Entry<Entity>)objectIterator2.next();
/* 101 */       int j = entry2.getIntValue();
/* 102 */       Entity entity = (Entity)entry2.getKey();
/* 103 */       Entity.RemovalReason removalReason = entity.getRemovalReason();
/* 104 */       if (j <= 1 || !suspectPredicate.test(entity) || removalReason != null) {
/*     */ 
/*     */         
/* 107 */         this.suspects.remove(entity);
/* 108 */         objectIterator2.remove();
/* 109 */         if (j > 1 && removalReason != null)
/* 110 */           switch (null.field_39116[removalReason.ordinal()]) {
/*     */             case 1:
/*     */             case 2:
/*     */             case 3:
/* 114 */               this.suspectUuidsToAngerLevel.put(entity.getUuid(), j - 1); continue;
/*     */           }  
/*     */         continue;
/*     */       } 
/*     */       entry2.setValue(j - 1);
/*     */     } 
/* 120 */     updatePrimeAnger();
/*     */   }
/*     */   
/*     */   private void updatePrimeAnger() {
/* 124 */     this.primeAnger = 0;
/* 125 */     this.suspects.sort(this.suspectComparator);
/* 126 */     if (this.suspects.size() == 1) {
/* 127 */       this.primeAnger = this.suspectsToAngerLevel.getInt(this.suspects.get(0));
/*     */     }
/*     */   }
/*     */   
/*     */   private void updateSuspectsMap(ServerWorld world) {
/* 132 */     ObjectIterator<Object2IntMap.Entry<UUID>> objectIterator = this.suspectUuidsToAngerLevel.object2IntEntrySet().iterator();
/*     */     
/* 134 */     while (objectIterator.hasNext()) {
/* 135 */       Object2IntMap.Entry<UUID> entry = (Object2IntMap.Entry<UUID>)objectIterator.next();
/* 136 */       int i = entry.getIntValue();
/* 137 */       Entity entity = world.getEntity((UUID)entry.getKey());
/* 138 */       if (entity != null) {
/* 139 */         this.suspectsToAngerLevel.put(entity, i);
/* 140 */         this.suspects.add(entity);
/* 141 */         objectIterator.remove();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public int increaseAngerAt(Entity entity, int amount) {
/* 147 */     boolean bl = !this.suspectsToAngerLevel.containsKey(entity);
/* 148 */     int i = this.suspectsToAngerLevel.computeInt(entity, (suspect, anger) -> Integer.valueOf(Math.min(150, ((anger == null) ? 0 : anger.intValue()) + i)));
/* 149 */     if (bl) {
/* 150 */       int j = this.suspectUuidsToAngerLevel.removeInt(entity.getUuid());
/* 151 */       i += j;
/* 152 */       this.suspectsToAngerLevel.put(entity, i);
/* 153 */       this.suspects.add(entity);
/*     */     } 
/*     */     
/* 156 */     updatePrimeAnger();
/* 157 */     return i;
/*     */   }
/*     */   
/*     */   public void removeSuspect(Entity entity) {
/* 161 */     this.suspectsToAngerLevel.removeInt(entity);
/* 162 */     this.suspects.remove(entity);
/* 163 */     updatePrimeAnger();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private Entity getPrimeSuspectInternal() {
/* 168 */     return this.suspects.stream().filter(this.suspectPredicate).findFirst().orElse(null);
/*     */   }
/*     */   
/*     */   public int getAngerFor(@Nullable Entity entity) {
/* 172 */     return (entity == null) ? this.primeAnger : this.suspectsToAngerLevel.getInt(entity);
/*     */   }
/*     */   
/*     */   public Optional<LivingEntity> getPrimeSuspect() {
/* 176 */     return Optional.<Entity>ofNullable(getPrimeSuspectInternal()).filter(suspect -> suspect instanceof LivingEntity)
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
/* 198 */       .map(suspect -> (LivingEntity)suspect); } @VisibleForTesting protected static final class SuspectComparator extends Record implements Comparator<Entity> { public int compare(Entity entity, Entity entity2) { if (entity.equals(entity2)) return 0;  int i = this.angerManagement.suspectsToAngerLevel.getOrDefault(entity, 0); int j = this.angerManagement.suspectsToAngerLevel.getOrDefault(entity2, 0); this.angerManagement.primeAnger = Math.max(this.angerManagement.primeAnger, Math.max(i, j)); boolean bl = Angriness.getForAnger(i).isAngry(); boolean bl2 = Angriness.getForAnger(j).isAngry(); if (bl != bl2) return bl ? -1 : 1;  boolean bl3 = entity instanceof net.minecraft.entity.player.PlayerEntity; boolean bl4 = entity2 instanceof net.minecraft.entity.player.PlayerEntity; if (bl3 != bl4) return bl3 ? -1 : 1;  return Integer.compare(j, i); }
/*     */ 
/*     */     
/*     */     private final WardenAngerManager angerManagement;
/*     */     
/*     */     protected SuspectComparator(WardenAngerManager wardenAngerManager) {
/*     */       this.angerManagement = wardenAngerManager;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/ai/WardenAngerManager$SuspectComparator;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/ai/WardenAngerManager$SuspectComparator;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/ai/WardenAngerManager$SuspectComparator;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/entity/ai/WardenAngerManager$SuspectComparator;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/ai/WardenAngerManager$SuspectComparator;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/entity/ai/WardenAngerManager$SuspectComparator;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public WardenAngerManager angerManagement() {
/*     */       return this.angerManagement;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\WardenAngerManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */