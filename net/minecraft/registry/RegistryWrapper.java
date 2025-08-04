/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.entry.RegistryEntryOwner;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.resource.featuretoggle.ToggleableFeature;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface RegistryWrapper<T>
/*     */   extends RegistryEntryLookup<T>
/*     */ {
/*     */   Stream<RegistryEntry.Reference<T>> streamEntries();
/*     */   
/*     */   default Stream<RegistryKey<T>> streamKeys() {
/*  29 */     return streamEntries().map(RegistryEntry.Reference::registryKey);
/*     */   }
/*     */   
/*     */   Stream<RegistryEntryList.Named<T>> getTags();
/*     */   
/*     */   default Stream<TagKey<T>> streamTagKeys() {
/*  35 */     return getTags().map(RegistryEntryList.Named::getTag);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static interface Impl<T>
/*     */     extends RegistryWrapper<T>, RegistryEntryOwner<T>
/*     */   {
/*     */     default Impl<T> withFeatureFilter(FeatureSet enabledFeatures) {
/*  44 */       if (ToggleableFeature.FEATURE_ENABLED_REGISTRY_KEYS.contains(getKey()))
/*  45 */         return withPredicateFilter(feature -> ((ToggleableFeature)feature).isEnabled(featureSet)); 
/*  46 */       return this;
/*     */     }
/*     */     
/*     */     default Impl<T> withPredicateFilter(Predicate<T> predicate) {
/*  50 */       return new Delegating<T>(this, predicate)
/*     */         {
/*     */           public RegistryWrapper.Impl<T> getBase() {
/*  53 */             return this.field_40932;
/*     */           }
/*     */ 
/*     */           
/*     */           public Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> key) {
/*  58 */             return getBase().getOptional(key).filter(entry -> predicate.test(entry.value()));
/*     */           }
/*     */ 
/*     */           
/*     */           public Stream<RegistryEntry.Reference<T>> streamEntries() {
/*  63 */             return getBase().streamEntries().filter(entry -> predicate.test(entry.value()));
/*     */           }
/*     */         };
/*     */     }
/*     */     RegistryKey<? extends Registry<? extends T>> getKey();
/*     */     Lifecycle getLifecycle();
/*     */     
/*     */     public static interface Delegating<T> extends Impl<T> { RegistryWrapper.Impl<T> getBase();
/*     */       
/*     */       default RegistryKey<? extends Registry<? extends T>> getKey() {
/*  73 */         return getBase().getKey();
/*     */       }
/*     */ 
/*     */       
/*     */       default Lifecycle getLifecycle() {
/*  78 */         return getBase().getLifecycle();
/*     */       }
/*     */ 
/*     */       
/*     */       default Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> key) {
/*  83 */         return getBase().getOptional(key);
/*     */       }
/*     */ 
/*     */       
/*     */       default Stream<RegistryEntry.Reference<T>> streamEntries() {
/*  88 */         return getBase().streamEntries();
/*     */       }
/*     */ 
/*     */       
/*     */       default Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> tag) {
/*  93 */         return getBase().getOptional(tag);
/*     */       }
/*     */       
/*     */       default Stream<RegistryEntryList.Named<T>> getTags()
/*     */       {
/*  98 */         return getBase().getTags(); } } } class null implements Impl.Delegating<T> { null(RegistryWrapper.Impl impl, Predicate predicate) {} public RegistryWrapper.Impl<T> getBase() { return this.field_40932; } public Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> key) { return getBase().getOptional(key).filter(entry -> predicate.test(entry.value())); } public Stream<RegistryEntry.Reference<T>> streamEntries() { return getBase().streamEntries().filter(entry -> predicate.test(entry.value())); } } public static interface Delegating<T> extends Impl<T> { default Stream<RegistryEntryList.Named<T>> getTags() { return getBase().getTags(); } RegistryWrapper.Impl<T> getBase(); default RegistryKey<? extends Registry<? extends T>> getKey() { return getBase().getKey(); } default Lifecycle getLifecycle() { return getBase().getLifecycle(); } default Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> key) {
/*     */       return getBase().getOptional(key);
/*     */     } default Stream<RegistryEntry.Reference<T>> streamEntries() {
/*     */       return getBase().streamEntries();
/*     */     } default Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> tag) {
/*     */       return getBase().getOptional(tag);
/*     */     } }
/*     */    public static interface WrapperLookup extends RegistryEntryLookup.RegistryLookup {
/*     */     default Stream<RegistryWrapper.Impl<?>> stream() {
/* 107 */       return streamAllRegistryKeys().map(this::getOrThrow);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     default <T> RegistryWrapper.Impl<T> getOrThrow(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 115 */       return (RegistryWrapper.Impl<T>)getOptional(registryRef).orElseThrow(() -> new IllegalStateException("Registry " + String.valueOf(registryKey.getValue()) + " not found"));
/*     */     }
/*     */     
/*     */     default <V> RegistryOps<V> getOps(DynamicOps<V> delegate) {
/* 119 */       return RegistryOps.of(delegate, this);
/*     */     }
/*     */ 
/*     */     
/*     */     static WrapperLookup of(Stream<RegistryWrapper.Impl<?>> wrappers) {
/* 124 */       Map<RegistryKey<? extends Registry<?>>, RegistryWrapper.Impl<?>> map = wrappers.collect(Collectors.toUnmodifiableMap(RegistryWrapper.Impl::getKey, wrapper -> wrapper));
/*     */       
/* 126 */       return new WrapperLookup(map)
/*     */         {
/*     */           public Stream<RegistryKey<? extends Registry<?>>> streamAllRegistryKeys() {
/* 129 */             return this.field_54027.keySet().stream();
/*     */           }
/*     */ 
/*     */           
/*     */           public <T> Optional<RegistryWrapper.Impl<T>> getOptional(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 134 */             return Optional.ofNullable((RegistryWrapper.Impl<T>)this.field_54027.get(registryRef));
/*     */           }
/*     */         };
/*     */     }
/*     */     
/*     */     default Lifecycle getLifecycle() {
/* 140 */       return stream().<Lifecycle>map(RegistryWrapper.Impl::getLifecycle).reduce(Lifecycle.stable(), Lifecycle::add);
/*     */     }
/*     */     
/*     */     Stream<RegistryKey<? extends Registry<?>>> streamAllRegistryKeys();
/*     */     
/*     */     <T> Optional<? extends RegistryWrapper.Impl<T>> getOptional(RegistryKey<? extends Registry<? extends T>> param1RegistryKey);
/*     */   }
/*     */   
/*     */   class null implements WrapperLookup {
/*     */     null(Map map) {}
/*     */     
/*     */     public Stream<RegistryKey<? extends Registry<?>>> streamAllRegistryKeys() {
/*     */       return this.field_54027.keySet().stream();
/*     */     }
/*     */     
/*     */     public <T> Optional<RegistryWrapper.Impl<T>> getOptional(RegistryKey<? extends Registry<? extends T>> registryRef) {
/*     */       return Optional.ofNullable((RegistryWrapper.Impl<T>)this.field_54027.get(registryRef));
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryWrapper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */