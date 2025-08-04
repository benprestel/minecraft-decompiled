/*     */ package net.minecraft.advancement;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AdvancementManager
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final Map<Identifier, PlacedAdvancement> advancements = (Map<Identifier, PlacedAdvancement>)new Object2ObjectOpenHashMap();
/*     */   
/*     */   private void remove(PlacedAdvancement advancement) {
/*  25 */     for (PlacedAdvancement placedAdvancement : advancement.getChildren()) {
/*  26 */       remove(placedAdvancement);
/*     */     }
/*     */     
/*  29 */     LOGGER.info("Forgot about advancement {}", advancement.getAdvancementEntry());
/*  30 */     this.advancements.remove(advancement.getAdvancementEntry().id());
/*  31 */     if (advancement.getParent() == null) {
/*  32 */       this.roots.remove(advancement);
/*  33 */       if (this.listener != null) {
/*  34 */         this.listener.onRootRemoved(advancement);
/*     */       }
/*     */     } else {
/*  37 */       this.dependents.remove(advancement);
/*  38 */       if (this.listener != null)
/*  39 */         this.listener.onDependentRemoved(advancement); 
/*     */     } 
/*     */   }
/*     */   private final Set<PlacedAdvancement> roots = (Set<PlacedAdvancement>)new ObjectLinkedOpenHashSet(); private final Set<PlacedAdvancement> dependents = (Set<PlacedAdvancement>)new ObjectLinkedOpenHashSet(); @Nullable
/*     */   private Listener listener;
/*     */   public void removeAll(Set<Identifier> advancements) {
/*  45 */     for (Identifier identifier : advancements) {
/*  46 */       PlacedAdvancement placedAdvancement = this.advancements.get(identifier);
/*  47 */       if (placedAdvancement == null) {
/*  48 */         LOGGER.warn("Told to remove advancement {} but I don't know what that is", identifier); continue;
/*     */       } 
/*  50 */       remove(placedAdvancement);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void addAll(Collection<AdvancementEntry> advancements) {
/*  56 */     List<AdvancementEntry> list = new ArrayList<>(advancements);
/*     */     
/*  58 */     while (!list.isEmpty()) {
/*  59 */       if (!list.removeIf(this::tryAdd)) {
/*  60 */         LOGGER.error("Couldn't load advancements: {}", list);
/*     */         
/*     */         break;
/*     */       } 
/*     */     } 
/*  65 */     LOGGER.info("Loaded {} advancements", Integer.valueOf(this.advancements.size()));
/*     */   }
/*     */   
/*     */   private boolean tryAdd(AdvancementEntry advancement) {
/*  69 */     Optional<Identifier> optional = advancement.value().parent();
/*  70 */     Objects.requireNonNull(this.advancements); PlacedAdvancement placedAdvancement = optional.<PlacedAdvancement>map(this.advancements::get).orElse(null);
/*  71 */     if (placedAdvancement == null && optional.isPresent()) {
/*  72 */       return false;
/*     */     }
/*  74 */     PlacedAdvancement placedAdvancement2 = new PlacedAdvancement(advancement, placedAdvancement);
/*  75 */     if (placedAdvancement != null) {
/*  76 */       placedAdvancement.addChild(placedAdvancement2);
/*     */     }
/*     */     
/*  79 */     this.advancements.put(advancement.id(), placedAdvancement2);
/*  80 */     if (placedAdvancement == null) {
/*  81 */       this.roots.add(placedAdvancement2);
/*  82 */       if (this.listener != null) {
/*  83 */         this.listener.onRootAdded(placedAdvancement2);
/*     */       }
/*     */     } else {
/*  86 */       this.dependents.add(placedAdvancement2);
/*  87 */       if (this.listener != null) {
/*  88 */         this.listener.onDependentAdded(placedAdvancement2);
/*     */       }
/*     */     } 
/*     */     
/*  92 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/*  97 */     this.advancements.clear();
/*  98 */     this.roots.clear();
/*  99 */     this.dependents.clear();
/* 100 */     if (this.listener != null) {
/* 101 */       this.listener.onClear();
/*     */     }
/*     */   }
/*     */   
/*     */   public Iterable<PlacedAdvancement> getRoots() {
/* 106 */     return this.roots;
/*     */   }
/*     */   
/*     */   public Collection<PlacedAdvancement> getAdvancements() {
/* 110 */     return this.advancements.values();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public PlacedAdvancement get(Identifier id) {
/* 115 */     return this.advancements.get(id);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public PlacedAdvancement get(AdvancementEntry advancement) {
/* 120 */     return this.advancements.get(advancement.id());
/*     */   }
/*     */   
/*     */   public void setListener(@Nullable Listener listener) {
/* 124 */     this.listener = listener;
/* 125 */     if (listener != null) {
/* 126 */       for (PlacedAdvancement placedAdvancement : this.roots) {
/* 127 */         listener.onRootAdded(placedAdvancement);
/*     */       }
/*     */       
/* 130 */       for (PlacedAdvancement placedAdvancement : this.dependents)
/* 131 */         listener.onDependentAdded(placedAdvancement); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static interface Listener {
/*     */     void onRootAdded(PlacedAdvancement param1PlacedAdvancement);
/*     */     
/*     */     void onRootRemoved(PlacedAdvancement param1PlacedAdvancement);
/*     */     
/*     */     void onDependentAdded(PlacedAdvancement param1PlacedAdvancement);
/*     */     
/*     */     void onDependentRemoved(PlacedAdvancement param1PlacedAdvancement);
/*     */     
/*     */     void onClear();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\AdvancementManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */