/*     */ package net.minecraft.advancement;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.time.Instant;
/*     */ import java.time.ZoneId;
/*     */ import java.time.format.DateTimeFormatter;
/*     */ import java.time.temporal.TemporalAccessor;
/*     */ import java.util.Comparator;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.advancement.criterion.CriterionProgress;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AdvancementProgress
/*     */   implements Comparable<AdvancementProgress>
/*     */ {
/*  38 */   private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss Z", Locale.ROOT); static { TIME_CODEC = Codecs.formattedTime(TIME_FORMATTER).xmap(Instant::from, instant -> instant.atZone(ZoneId.systemDefault())); MAP_CODEC = Codec.unboundedMap((Codec)Codec.STRING, TIME_CODEC).xmap(map -> Util.transformMapValues(map, CriterionProgress::new), map -> (Map)map.entrySet().stream().filter(()).collect(Collectors.toMap(Map.Entry::getKey, ()))); CODEC = RecordCodecBuilder.create(instance -> instance.group((App)MAP_CODEC.optionalFieldOf("criteria", Map.of()).forGetter(()), (App)Codec.BOOL.fieldOf("done").orElse(Boolean.valueOf(true)).forGetter(AdvancementProgress::isDone)).apply((Applicative)instance, ())); }
/*     */ 
/*     */   
/*     */   private static final Codec<Instant> TIME_CODEC;
/*     */   private static final Codec<Map<String, CriterionProgress>> MAP_CODEC;
/*     */   public static final Codec<AdvancementProgress> CODEC;
/*     */   private final Map<String, CriterionProgress> criteriaProgresses;
/*     */   private AdvancementRequirements requirements;
/*     */   
/*     */   private AdvancementProgress(Map<String, CriterionProgress> criteriaProgresses) {
/*  48 */     this.requirements = AdvancementRequirements.EMPTY; this.criteriaProgresses = criteriaProgresses;
/*     */   }
/*     */   
/*     */   public AdvancementProgress() {
/*  52 */     this.requirements = AdvancementRequirements.EMPTY; this.criteriaProgresses = Maps.newHashMap();
/*     */   }
/*     */   
/*     */   public void init(AdvancementRequirements requirements) {
/*  56 */     Set<String> set = requirements.getNames();
/*  57 */     this.criteriaProgresses.entrySet().removeIf(progress -> !set.contains(progress.getKey()));
/*     */     
/*  59 */     for (String string : set) {
/*  60 */       this.criteriaProgresses.putIfAbsent(string, new CriterionProgress());
/*     */     }
/*     */     
/*  63 */     this.requirements = requirements;
/*     */   }
/*     */   
/*     */   public boolean isDone() {
/*  67 */     return this.requirements.matches(this::isCriterionObtained);
/*     */   }
/*     */   
/*     */   public boolean isAnyObtained() {
/*  71 */     for (CriterionProgress criterionProgress : this.criteriaProgresses.values()) {
/*  72 */       if (criterionProgress.isObtained()) {
/*  73 */         return true;
/*     */       }
/*     */     } 
/*     */     
/*  77 */     return false;
/*     */   }
/*     */   
/*     */   public boolean obtain(String name) {
/*  81 */     CriterionProgress criterionProgress = this.criteriaProgresses.get(name);
/*  82 */     if (criterionProgress != null && !criterionProgress.isObtained()) {
/*  83 */       criterionProgress.obtain();
/*  84 */       return true;
/*     */     } 
/*  86 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean reset(String name) {
/*  91 */     CriterionProgress criterionProgress = this.criteriaProgresses.get(name);
/*  92 */     if (criterionProgress != null && criterionProgress.isObtained()) {
/*  93 */       criterionProgress.reset();
/*  94 */       return true;
/*     */     } 
/*  96 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 101 */     return "AdvancementProgress{criteria=" + String.valueOf(this.criteriaProgresses) + ", requirements=" + String.valueOf(this.requirements) + "}";
/*     */   }
/*     */   
/*     */   public void toPacket(PacketByteBuf buf) {
/* 105 */     buf.writeMap(this.criteriaProgresses, PacketByteBuf::writeString, (bufx, progresses) -> progresses.toPacket(bufx));
/*     */   }
/*     */   
/*     */   public static AdvancementProgress fromPacket(PacketByteBuf buf) {
/* 109 */     Map<String, CriterionProgress> map = buf.readMap(PacketByteBuf::readString, CriterionProgress::fromPacket);
/* 110 */     return new AdvancementProgress(map);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public CriterionProgress getCriterionProgress(String name) {
/* 115 */     return this.criteriaProgresses.get(name);
/*     */   }
/*     */   
/*     */   private boolean isCriterionObtained(String name) {
/* 119 */     CriterionProgress criterionProgress = getCriterionProgress(name);
/* 120 */     return (criterionProgress != null && criterionProgress.isObtained());
/*     */   }
/*     */   
/*     */   public float getProgressBarPercentage() {
/* 124 */     if (this.criteriaProgresses.isEmpty()) {
/* 125 */       return 0.0F;
/*     */     }
/* 127 */     float f = this.requirements.getLength();
/* 128 */     float g = countObtainedRequirements();
/* 129 */     return g / f;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Text getProgressBarFraction() {
/* 135 */     if (this.criteriaProgresses.isEmpty()) {
/* 136 */       return null;
/*     */     }
/* 138 */     int i = this.requirements.getLength();
/* 139 */     if (i <= 1) {
/* 140 */       return null;
/*     */     }
/* 142 */     int j = countObtainedRequirements();
/* 143 */     return (Text)Text.translatable("advancements.progress", new Object[] { Integer.valueOf(j), Integer.valueOf(i) });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private int countObtainedRequirements() {
/* 149 */     return this.requirements.countMatches(this::isCriterionObtained);
/*     */   }
/*     */   
/*     */   public Iterable<String> getUnobtainedCriteria() {
/* 153 */     List<String> list = Lists.newArrayList();
/*     */     
/* 155 */     for (Map.Entry<String, CriterionProgress> entry : this.criteriaProgresses.entrySet()) {
/* 156 */       if (!((CriterionProgress)entry.getValue()).isObtained()) {
/* 157 */         list.add(entry.getKey());
/*     */       }
/*     */     } 
/*     */     
/* 161 */     return list;
/*     */   }
/*     */   
/*     */   public Iterable<String> getObtainedCriteria() {
/* 165 */     List<String> list = Lists.newArrayList();
/*     */     
/* 167 */     for (Map.Entry<String, CriterionProgress> entry : this.criteriaProgresses.entrySet()) {
/* 168 */       if (((CriterionProgress)entry.getValue()).isObtained()) {
/* 169 */         list.add(entry.getKey());
/*     */       }
/*     */     } 
/*     */     
/* 173 */     return list;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Instant getEarliestProgressObtainDate() {
/* 178 */     return this.criteriaProgresses.values().stream()
/*     */ 
/*     */       
/* 181 */       .map(CriterionProgress::getObtainedTime)
/* 182 */       .filter(Objects::nonNull)
/* 183 */       .min(Comparator.naturalOrder())
/* 184 */       .orElse(null);
/*     */   }
/*     */   
/*     */   public int compareTo(AdvancementProgress advancementProgress) {
/* 188 */     Instant instant = getEarliestProgressObtainDate();
/* 189 */     Instant instant2 = advancementProgress.getEarliestProgressObtainDate();
/* 190 */     if (instant == null && instant2 != null)
/* 191 */       return 1; 
/* 192 */     if (instant != null && instant2 == null) {
/* 193 */       return -1;
/*     */     }
/* 195 */     return (instant == null && instant2 == null) ? 0 : instant.compareTo(instant2);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\AdvancementProgress.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */