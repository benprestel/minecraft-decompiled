/*     */ package net.minecraft.component;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2ObjectMaps;
/*     */ import it.unimi.dsi.fastutil.objects.ReferenceArraySet;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Collectors;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class MergedComponentMap
/*     */   implements ComponentMap
/*     */ {
/*     */   private final ComponentMap baseComponents;
/*     */   private Reference2ObjectMap<ComponentType<?>, Optional<?>> changedComponents;
/*     */   private boolean copyOnWrite;
/*     */   
/*     */   public MergedComponentMap(ComponentMap baseComponents) {
/*  26 */     this(baseComponents, Reference2ObjectMaps.emptyMap(), true);
/*     */   }
/*     */   
/*     */   private MergedComponentMap(ComponentMap baseComponents, Reference2ObjectMap<ComponentType<?>, Optional<?>> changedComponents, boolean copyOnWrite) {
/*  30 */     this.baseComponents = baseComponents;
/*  31 */     this.changedComponents = changedComponents;
/*  32 */     this.copyOnWrite = copyOnWrite;
/*     */   }
/*     */   
/*     */   public static MergedComponentMap create(ComponentMap baseComponents, ComponentChanges changes) {
/*  36 */     if (shouldReuseChangesMap(baseComponents, changes.changedComponents)) {
/*  37 */       return new MergedComponentMap(baseComponents, changes.changedComponents, true);
/*     */     }
/*  39 */     MergedComponentMap mergedComponentMap = new MergedComponentMap(baseComponents);
/*  40 */     mergedComponentMap.applyChanges(changes);
/*  41 */     return mergedComponentMap;
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean shouldReuseChangesMap(ComponentMap baseComponents, Reference2ObjectMap<ComponentType<?>, Optional<?>> changedComponents) {
/*  46 */     for (ObjectIterator<Map.Entry<ComponentType<?>, Optional<?>>> objectIterator = Reference2ObjectMaps.fastIterable(changedComponents).iterator(); objectIterator.hasNext(); ) { Map.Entry<ComponentType<?>, Optional<?>> entry = objectIterator.next();
/*  47 */       Object object = baseComponents.get(entry.getKey());
/*  48 */       Optional<?> optional = entry.getValue();
/*  49 */       if (optional.isPresent() && optional.get().equals(object)) {
/*  50 */         return false;
/*     */       }
/*     */       
/*  53 */       if (optional.isEmpty() && object == null) {
/*  54 */         return false;
/*     */       } }
/*     */ 
/*     */     
/*  58 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/*  64 */     Optional<? extends T> optional = (Optional<? extends T>)this.changedComponents.get(type);
/*  65 */     return (optional != null) ? optional.orElse(null) : this.baseComponents.get(type);
/*     */   }
/*     */   
/*     */   public boolean hasChanged(ComponentType<?> type) {
/*  69 */     return this.changedComponents.containsKey(type);
/*     */   }
/*     */   @Nullable
/*     */   public <T> T set(ComponentType<T> type, @Nullable T value) {
/*     */     Optional<T> optional;
/*  74 */     onWrite();
/*  75 */     T object = this.baseComponents.get(type);
/*     */     
/*  77 */     if (Objects.equals(value, object)) {
/*  78 */       optional = (Optional<T>)this.changedComponents.remove(type);
/*     */     } else {
/*  80 */       optional = (Optional<T>)this.changedComponents.put(type, Optional.ofNullable(value));
/*     */     } 
/*     */     
/*  83 */     return (optional != null) ? optional.orElse(object) : object;
/*     */   }
/*     */   @Nullable
/*     */   public <T> T remove(ComponentType<? extends T> type) {
/*     */     Optional<? extends T> optional;
/*  88 */     onWrite();
/*  89 */     T object = this.baseComponents.get(type);
/*     */     
/*  91 */     if (object != null) {
/*  92 */       optional = (Optional<? extends T>)this.changedComponents.put(type, Optional.empty());
/*     */     } else {
/*  94 */       optional = (Optional<? extends T>)this.changedComponents.remove(type);
/*     */     } 
/*     */     
/*  97 */     return (optional != null) ? optional.orElse(null) : object;
/*     */   }
/*     */   
/*     */   public void applyChanges(ComponentChanges changes) {
/* 101 */     onWrite();
/*     */     
/* 103 */     for (ObjectIterator<Map.Entry<ComponentType<?>, Optional<?>>> objectIterator = Reference2ObjectMaps.fastIterable(changes.changedComponents).iterator(); objectIterator.hasNext(); ) { Map.Entry<ComponentType<?>, Optional<?>> entry = objectIterator.next();
/* 104 */       applyChange(entry.getKey(), entry.getValue()); }
/*     */   
/*     */   }
/*     */   
/*     */   private void applyChange(ComponentType<?> type, Optional<?> optional) {
/* 109 */     Object object = this.baseComponents.get(type);
/* 110 */     if (optional.isPresent()) {
/* 111 */       if (optional.get().equals(object)) {
/* 112 */         this.changedComponents.remove(type);
/*     */       } else {
/* 114 */         this.changedComponents.put(type, optional);
/*     */       } 
/* 116 */     } else if (object != null) {
/* 117 */       this.changedComponents.put(type, Optional.empty());
/*     */     } else {
/* 119 */       this.changedComponents.remove(type);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setChanges(ComponentChanges changes) {
/* 124 */     onWrite();
/* 125 */     this.changedComponents.clear();
/* 126 */     this.changedComponents.putAll((Map)changes.changedComponents);
/*     */   }
/*     */   
/*     */   public void clearChanges() {
/* 130 */     onWrite();
/* 131 */     this.changedComponents.clear();
/*     */   }
/*     */   
/*     */   public void setAll(ComponentMap components) {
/* 135 */     for (Component<?> component : (Iterable<Component<?>>)components) {
/* 136 */       component.apply(this);
/*     */     }
/*     */   }
/*     */   
/*     */   private void onWrite() {
/* 141 */     if (this.copyOnWrite) {
/* 142 */       this.changedComponents = (Reference2ObjectMap<ComponentType<?>, Optional<?>>)new Reference2ObjectArrayMap(this.changedComponents);
/* 143 */       this.copyOnWrite = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<ComponentType<?>> getTypes() {
/* 149 */     if (this.changedComponents.isEmpty()) {
/* 150 */       return this.baseComponents.getTypes();
/*     */     }
/* 152 */     ReferenceArraySet<ComponentType> referenceArraySet = new ReferenceArraySet(this.baseComponents.getTypes());
/*     */     
/* 154 */     for (ObjectIterator<Reference2ObjectMap.Entry<ComponentType<?>, Optional<?>>> objectIterator = Reference2ObjectMaps.fastIterable(this.changedComponents).iterator(); objectIterator.hasNext(); ) { Reference2ObjectMap.Entry<ComponentType<?>, Optional<?>> entry = objectIterator.next();
/* 155 */       Optional<?> optional = (Optional)entry.getValue();
/* 156 */       if (optional.isPresent()) {
/* 157 */         referenceArraySet.add((ComponentType)entry.getKey()); continue;
/*     */       } 
/* 159 */       referenceArraySet.remove(entry.getKey()); }
/*     */ 
/*     */ 
/*     */     
/* 163 */     return (Set)referenceArraySet;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterator<Component<?>> iterator() {
/* 169 */     if (this.changedComponents.isEmpty()) {
/* 170 */       return this.baseComponents.iterator();
/*     */     }
/* 172 */     List<Component<?>> list = new ArrayList<>(this.changedComponents.size() + this.baseComponents.size());
/*     */     
/* 174 */     for (ObjectIterator<Reference2ObjectMap.Entry<ComponentType<?>, Optional<?>>> objectIterator = Reference2ObjectMaps.fastIterable(this.changedComponents).iterator(); objectIterator.hasNext(); ) { Reference2ObjectMap.Entry<ComponentType<?>, Optional<?>> entry = objectIterator.next();
/* 175 */       if (((Optional)entry.getValue()).isPresent()) {
/* 176 */         list.add(Component.of((ComponentType)entry.getKey(), ((Optional)entry.getValue()).get()));
/*     */       } }
/*     */ 
/*     */     
/* 180 */     for (Component<?> component : (Iterable<Component<?>>)this.baseComponents) {
/* 181 */       if (!this.changedComponents.containsKey(component.type())) {
/* 182 */         list.add(component);
/*     */       }
/*     */     } 
/*     */     
/* 186 */     return list.iterator();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int size() {
/* 192 */     int i = this.baseComponents.size();
/*     */     
/* 194 */     for (ObjectIterator<Reference2ObjectMap.Entry<ComponentType<?>, Optional<?>>> objectIterator = Reference2ObjectMaps.fastIterable(this.changedComponents).iterator(); objectIterator.hasNext(); ) { Reference2ObjectMap.Entry<ComponentType<?>, Optional<?>> entry = objectIterator.next();
/* 195 */       boolean bl = ((Optional)entry.getValue()).isPresent();
/* 196 */       boolean bl2 = this.baseComponents.contains((ComponentType)entry.getKey());
/* 197 */       if (bl != bl2) {
/* 198 */         i += bl ? 1 : -1;
/*     */       } }
/*     */ 
/*     */     
/* 202 */     return i;
/*     */   }
/*     */   
/*     */   public ComponentChanges getChanges() {
/* 206 */     if (this.changedComponents.isEmpty()) {
/* 207 */       return ComponentChanges.EMPTY;
/*     */     }
/* 209 */     this.copyOnWrite = true;
/* 210 */     return new ComponentChanges(this.changedComponents);
/*     */   }
/*     */ 
/*     */   
/*     */   public MergedComponentMap copy() {
/* 215 */     this.copyOnWrite = true;
/* 216 */     return new MergedComponentMap(this.baseComponents, this.changedComponents, true);
/*     */   }
/*     */   
/*     */   public ComponentMap immutableCopy() {
/* 220 */     return this.changedComponents.isEmpty() ? this.baseComponents : copy();
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 224 */     if (this == o)
/* 225 */       return true; 
/* 226 */     if (o instanceof MergedComponentMap) { MergedComponentMap mergedComponentMap = (MergedComponentMap)o; if (this.baseComponents.equals(mergedComponentMap.baseComponents) && this.changedComponents.equals(mergedComponentMap.changedComponents)); }  return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 232 */     return this.baseComponents.hashCode() + this.changedComponents.hashCode() * 31;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 236 */     return "{" + (String)stream().<CharSequence>map(Component::toString).collect(Collectors.joining(", ")) + "}";
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\MergedComponentMap.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */