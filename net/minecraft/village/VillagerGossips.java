/*     */ package net.minecraft.village;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import java.util.function.DoublePredicate;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.annotation.Debug;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ 
/*     */ public class VillagerGossips {
/*     */   public static final Codec<VillagerGossips> CODEC;
/*     */   public static final int field_30236 = 2;
/*     */   private final Map<UUID, Reputation> entityReputation;
/*     */   
/*     */   public VillagerGossips() {
/*  37 */     this.entityReputation = new HashMap<>();
/*     */   }
/*     */   private VillagerGossips(List<GossipEntry> gossips) {
/*  40 */     this.entityReputation = new HashMap<>(); gossips.forEach(gossip -> (getReputationFor(gossip.target)).associatedGossip.put(gossip.type, gossip.value));
/*     */   }
/*     */   
/*     */   @Debug
/*     */   public Map<UUID, Object2IntMap<VillagerGossipType>> getEntityReputationAssociatedGossips() {
/*  45 */     Map<UUID, Object2IntMap<VillagerGossipType>> map = Maps.newHashMap();
/*  46 */     this.entityReputation.keySet().forEach(uuid -> {
/*     */           Reputation reputation = this.entityReputation.get(uuid);
/*     */           map.put(uuid, reputation.associatedGossip);
/*     */         });
/*  50 */     return map;
/*     */   }
/*     */   
/*     */   public void decay() {
/*  54 */     Iterator<Reputation> iterator = this.entityReputation.values().iterator();
/*     */     
/*  56 */     while (iterator.hasNext()) {
/*  57 */       Reputation reputation = iterator.next();
/*  58 */       reputation.decay();
/*  59 */       if (reputation.isObsolete()) {
/*  60 */         iterator.remove();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private Stream<GossipEntry> entries() {
/*  66 */     return this.entityReputation.entrySet().stream().flatMap(entry -> ((Reputation)entry.getValue()).entriesFor((UUID)entry.getKey()));
/*     */   }
/*     */   
/*     */   private Collection<GossipEntry> pickGossips(Random random, int count) {
/*  70 */     List<GossipEntry> list = entries().toList();
/*  71 */     if (list.isEmpty()) {
/*  72 */       return Collections.emptyList();
/*     */     }
/*  74 */     int[] is = new int[list.size()];
/*  75 */     int i = 0;
/*     */     
/*  77 */     for (int j = 0; j < list.size(); j++) {
/*  78 */       GossipEntry gossipEntry = list.get(j);
/*  79 */       i += Math.abs(gossipEntry.getValue());
/*  80 */       is[j] = i - 1;
/*     */     } 
/*     */     
/*  83 */     Set<GossipEntry> set = Sets.newIdentityHashSet();
/*     */     
/*  85 */     for (int k = 0; k < count; k++) {
/*  86 */       int l = random.nextInt(i);
/*  87 */       int m = Arrays.binarySearch(is, l);
/*  88 */       set.add(list.get((m < 0) ? (-m - 1) : m));
/*     */     } 
/*     */     
/*  91 */     return set;
/*     */   }
/*     */ 
/*     */   
/*     */   private Reputation getReputationFor(UUID target) {
/*  96 */     return this.entityReputation.computeIfAbsent(target, uuid -> new Reputation());
/*     */   }
/*     */   
/*     */   public void shareGossipFrom(VillagerGossips from, Random random, int count) {
/* 100 */     Collection<GossipEntry> collection = from.pickGossips(random, count);
/* 101 */     collection.forEach(gossip -> {
/*     */           int i = gossip.value - gossip.type.shareDecrement;
/*     */           if (i >= 2) {
/*     */             (getReputationFor(gossip.target)).associatedGossip.mergeInt(gossip.type, i, VillagerGossips::max);
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public int getReputationFor(UUID target, Predicate<VillagerGossipType> gossipTypeFilter) {
/* 110 */     Reputation reputation = this.entityReputation.get(target);
/* 111 */     return (reputation != null) ? reputation.getValueFor(gossipTypeFilter) : 0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public long getReputationCount(VillagerGossipType type, DoublePredicate predicate) {
/* 118 */     return this.entityReputation.values().stream().filter(reputation -> doublePredicate.test((reputation.associatedGossip.getOrDefault(villagerGossipType, 0) * villagerGossipType.multiplier))).count();
/*     */   }
/*     */ 
/*     */   
/*     */   public void startGossip(UUID target, VillagerGossipType type, int value) {
/* 123 */     Reputation reputation = getReputationFor(target);
/* 124 */     reputation.associatedGossip.mergeInt(type, value, (left, right) -> mergeReputation(villagerGossipType, left, right));
/* 125 */     reputation.clamp(type);
/* 126 */     if (reputation.isObsolete()) {
/* 127 */       this.entityReputation.remove(target);
/*     */     }
/*     */   }
/*     */   
/*     */   public void removeGossip(UUID target, VillagerGossipType type, int value) {
/* 132 */     startGossip(target, type, -value);
/*     */   }
/*     */   
/*     */   public void remove(UUID target, VillagerGossipType type) {
/* 136 */     Reputation reputation = this.entityReputation.get(target);
/* 137 */     if (reputation != null) {
/* 138 */       reputation.remove(type);
/* 139 */       if (reputation.isObsolete()) {
/* 140 */         this.entityReputation.remove(target);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void remove(VillagerGossipType type) {
/* 146 */     Iterator<Reputation> iterator = this.entityReputation.values().iterator();
/*     */     
/* 148 */     while (iterator.hasNext()) {
/* 149 */       Reputation reputation = iterator.next();
/* 150 */       reputation.remove(type);
/* 151 */       if (reputation.isObsolete()) {
/* 152 */         iterator.remove();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void clear() {
/* 158 */     this.entityReputation.clear();
/*     */   }
/*     */   
/*     */   public void add(VillagerGossips gossips) {
/* 162 */     gossips.entityReputation.forEach((target, reputation) -> (getReputationFor(target)).associatedGossip.putAll((Map)reputation.associatedGossip));
/*     */   }
/*     */   
/*     */   private static int max(int left, int right) {
/* 166 */     return Math.max(left, right);
/*     */   }
/*     */   
/*     */   private int mergeReputation(VillagerGossipType type, int left, int right) {
/* 170 */     int i = left + right;
/* 171 */     return (i > type.maxValue) ? Math.max(type.maxValue, left) : i;
/*     */   }
/*     */   
/*     */   public VillagerGossips copy() {
/* 175 */     VillagerGossips villagerGossips = new VillagerGossips();
/* 176 */     villagerGossips.add(this);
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
/* 245 */     return villagerGossips;
/*     */   }
/*     */   
/*     */   static {
/*     */     CODEC = GossipEntry.CODEC.listOf().xmap(VillagerGossips::new, gossips -> gossips.entries().toList());
/*     */   }
/*     */   
/*     */   private static final class GossipEntry extends Record {
/*     */     final UUID target;
/*     */     final VillagerGossipType type;
/*     */     final int value;
/*     */     public static final Codec<GossipEntry> CODEC;
/*     */     
/*     */     static {
/*     */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Uuids.INT_STREAM_CODEC.fieldOf("Target").forGetter(GossipEntry::target), (App)VillagerGossipType.CODEC.fieldOf("Type").forGetter(GossipEntry::type), (App)Codecs.POSITIVE_INT.fieldOf("Value").forGetter(GossipEntry::value)).apply((Applicative)instance, GossipEntry::new));
/*     */     }
/*     */     
/*     */     public int value() {
/*     */       return this.value;
/*     */     }
/*     */     
/*     */     public VillagerGossipType type() {
/*     */       return this.type;
/*     */     }
/*     */     
/*     */     public UUID target() {
/*     */       return this.target;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/village/VillagerGossips$GossipEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/village/VillagerGossips$GossipEntry;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/village/VillagerGossips$GossipEntry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/village/VillagerGossips$GossipEntry;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/village/VillagerGossips$GossipEntry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/village/VillagerGossips$GossipEntry;
/*     */     }
/*     */     
/*     */     public int getValue() {
/*     */       return this.value * this.type.multiplier;
/*     */     }
/*     */     
/*     */     GossipEntry(UUID target, VillagerGossipType type, int value) {
/*     */       this.target = target;
/*     */       this.type = type;
/*     */       this.value = value;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Reputation {
/*     */     final Object2IntMap<VillagerGossipType> associatedGossip = (Object2IntMap<VillagerGossipType>)new Object2IntOpenHashMap();
/*     */     
/*     */     public int getValueFor(Predicate<VillagerGossipType> gossipTypeFilter) {
/*     */       return this.associatedGossip.object2IntEntrySet().stream().filter(entry -> predicate.test((VillagerGossipType)entry.getKey())).mapToInt(entry -> entry.getIntValue() * ((VillagerGossipType)entry.getKey()).multiplier).sum();
/*     */     }
/*     */     
/*     */     public Stream<VillagerGossips.GossipEntry> entriesFor(UUID target) {
/*     */       return this.associatedGossip.object2IntEntrySet().stream().map(entry -> new VillagerGossips.GossipEntry(uUID, (VillagerGossipType)entry.getKey(), entry.getIntValue()));
/*     */     }
/*     */     
/*     */     public void decay() {
/*     */       ObjectIterator<Object2IntMap.Entry<VillagerGossipType>> objectIterator = this.associatedGossip.object2IntEntrySet().iterator();
/*     */       while (objectIterator.hasNext()) {
/*     */         Object2IntMap.Entry<VillagerGossipType> entry = (Object2IntMap.Entry<VillagerGossipType>)objectIterator.next();
/*     */         int i = entry.getIntValue() - ((VillagerGossipType)entry.getKey()).decay;
/*     */         if (i < 2) {
/*     */           objectIterator.remove();
/*     */           continue;
/*     */         } 
/*     */         entry.setValue(i);
/*     */       } 
/*     */     }
/*     */     
/*     */     public boolean isObsolete() {
/*     */       return this.associatedGossip.isEmpty();
/*     */     }
/*     */     
/*     */     public void clamp(VillagerGossipType gossipType) {
/*     */       int i = this.associatedGossip.getInt(gossipType);
/*     */       if (i > gossipType.maxValue)
/*     */         this.associatedGossip.put(gossipType, gossipType.maxValue); 
/*     */       if (i < 2)
/*     */         remove(gossipType); 
/*     */     }
/*     */     
/*     */     public void remove(VillagerGossipType gossipType) {
/*     */       this.associatedGossip.removeInt(gossipType);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\village\VillagerGossips.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */