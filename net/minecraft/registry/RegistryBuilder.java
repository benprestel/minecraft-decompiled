/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Collector;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.entry.RegistryEntryOwner;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.apache.commons.lang3.mutable.MutableObject;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class RegistryBuilder
/*     */ {
/*     */   private final List<RegistryInfo<?>> registries = new ArrayList<>();
/*     */   
/*     */   static <T> RegistryEntryLookup<T> toLookup(RegistryWrapper.Impl<T> wrapper) {
/*  30 */     return new EntryListCreatingLookup<T>(wrapper, wrapper)
/*     */       {
/*     */         public Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> key) {
/*  33 */           return this.field_40942.getOptional(key);
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <T> RegistryWrapper.Impl<T> createWrapper(RegistryKey<? extends Registry<? extends T>> registryRef, Lifecycle lifecycle, RegistryEntryOwner<T> owner, Map<RegistryKey<T>, RegistryEntry.Reference<T>> entries) {
/*  44 */     return new UntaggedLookup<T>(owner, registryRef, lifecycle, entries)
/*     */       {
/*     */         public RegistryKey<? extends Registry<? extends T>> getKey() {
/*  47 */           return this.field_47488;
/*     */         }
/*     */ 
/*     */         
/*     */         public Lifecycle getLifecycle() {
/*  52 */           return this.field_47489;
/*     */         }
/*     */ 
/*     */         
/*     */         public Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> key) {
/*  57 */           return Optional.ofNullable((RegistryEntry.Reference<T>)this.keysToEntries.get(key));
/*     */         }
/*     */ 
/*     */         
/*     */         public Stream<RegistryEntry.Reference<T>> streamEntries() {
/*  62 */           return this.keysToEntries.values().stream();
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> RegistryBuilder addRegistry(RegistryKey<? extends Registry<T>> registryRef, Lifecycle lifecycle, BootstrapFunction<T> bootstrapFunction) {
/*  70 */     this.registries.add(new RegistryInfo(registryRef, lifecycle, bootstrapFunction));
/*  71 */     return this;
/*     */   }
/*     */   
/*     */   public <T> RegistryBuilder addRegistry(RegistryKey<? extends Registry<T>> registryRef, BootstrapFunction<T> bootstrapFunction) {
/*  75 */     return addRegistry(registryRef, Lifecycle.stable(), bootstrapFunction);
/*     */   }
/*     */   
/*     */   private Registries createBootstrappedRegistries(DynamicRegistryManager registryManager) {
/*  79 */     Registries registries = Registries.of(registryManager, this.registries.stream().map(RegistryInfo::key));
/*  80 */     this.registries.forEach(registry -> registry.runBootstrap(registries));
/*  81 */     return registries;
/*     */   }
/*     */   static final class WrapperInfoPair<T> extends Record { private final RegistryWrapper.Impl<T> lookup; private final RegistryOps.RegistryInfo<T> opsInfo;
/*     */     WrapperInfoPair(RegistryWrapper.Impl<T> impl, RegistryOps.RegistryInfo<T> registryInfo) {
/*     */       this.lookup = impl;
/*     */       this.opsInfo = registryInfo;
/*     */     }
/*     */     public static <T> WrapperInfoPair<T> of(RegistryWrapper.Impl<T> wrapper) {
/*  89 */       return new WrapperInfoPair<>(new RegistryBuilder.UntaggedDelegatingLookup<>(wrapper, wrapper), RegistryOps.RegistryInfo.fromWrapper(wrapper));
/*     */     }
/*     */     
/*     */     public static <T> WrapperInfoPair<T> of(RegistryBuilder.AnyOwner owner, RegistryWrapper.Impl<T> wrapper) {
/*  93 */       return new WrapperInfoPair<>(new RegistryBuilder.UntaggedDelegatingLookup<>(owner.downcast(), wrapper), new RegistryOps.RegistryInfo<>(owner.downcast(), wrapper, wrapper.getLifecycle()));
/*     */     } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair<TT;>; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair<TT;>; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$WrapperInfoPair<TT;>; }
/*     */     public RegistryWrapper.Impl<T> lookup() { return this.lookup; }
/*     */     public RegistryOps.RegistryInfo<T> opsInfo() {
/*     */       return this.opsInfo;
/*     */     } }
/*     */   private static RegistryWrapper.WrapperLookup createWrapperLookup(AnyOwner entryOwner, DynamicRegistryManager registryManager, Stream<RegistryWrapper.Impl<?>> wrappers) {
/* 100 */     Map<RegistryKey<? extends Registry<?>>, WrapperInfoPair<?>> map = new HashMap<>();
/* 101 */     registryManager.streamAllRegistries().forEach(registry -> map.put(registry.key(), WrapperInfoPair.of(registry.value())));
/* 102 */     wrappers.forEach(wrapper -> map.put(wrapper.getKey(), WrapperInfoPair.of(anyOwner, wrapper)));
/* 103 */     return new RegistryWrapper.WrapperLookup(map)
/*     */       {
/*     */         public Stream<RegistryKey<? extends Registry<?>>> streamAllRegistryKeys() {
/* 106 */           return this.field_49167.keySet().stream();
/*     */         }
/*     */         
/*     */         <T> Optional<RegistryBuilder.WrapperInfoPair<T>> get(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 110 */           return Optional.ofNullable((RegistryBuilder.WrapperInfoPair<T>)this.field_49167.get(registryRef));
/*     */         }
/*     */ 
/*     */         
/*     */         public <T> Optional<RegistryWrapper.Impl<T>> getOptional(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 115 */           return get(registryRef).map(RegistryBuilder.WrapperInfoPair::lookup);
/*     */         }
/*     */ 
/*     */         
/*     */         public <V> RegistryOps<V> getOps(DynamicOps<V> delegate) {
/* 120 */           return RegistryOps.of(delegate, new RegistryOps.RegistryInfoGetter(this)
/*     */               {
/*     */                 public <T> Optional<RegistryOps.RegistryInfo<T>> getRegistryInfo(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 123 */                   return this.field_49168.<T>get(registryRef).map(RegistryBuilder.WrapperInfoPair::opsInfo);
/*     */                 }
/*     */               });
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public RegistryWrapper.WrapperLookup createWrapperLookup(DynamicRegistryManager registryManager) {
/* 131 */     Registries registries = createBootstrappedRegistries(registryManager);
/* 132 */     Stream<RegistryWrapper.Impl<?>> stream = this.registries.stream().map(info -> info.init(registries).toWrapper(registries.owner));
/* 133 */     RegistryWrapper.WrapperLookup wrapperLookup = createWrapperLookup(registries.owner, registryManager, stream);
/* 134 */     registries.checkUnreferencedKeys();
/* 135 */     registries.checkOrphanedValues();
/* 136 */     registries.throwErrors();
/* 137 */     return wrapperLookup;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private RegistryWrapper.WrapperLookup createFullWrapperLookup(DynamicRegistryManager registryManager, RegistryWrapper.WrapperLookup base, RegistryCloner.CloneableRegistries cloneableRegistries, Map<RegistryKey<? extends Registry<?>>, InitializedRegistry<?>> initializedRegistries, RegistryWrapper.WrapperLookup patches) {
/* 147 */     AnyOwner anyOwner = new AnyOwner();
/* 148 */     MutableObject<RegistryWrapper.WrapperLookup> mutableObject = new MutableObject();
/*     */ 
/*     */ 
/*     */     
/* 152 */     List<RegistryWrapper.Impl<?>> list = (List<RegistryWrapper.Impl<?>>)initializedRegistries.keySet().stream().map(registryRef -> applyPatches(anyOwner, cloneableRegistries, registryRef, wrapperLookup, wrapperLookup2, mutableObject)).collect(Collectors.toUnmodifiableList());
/* 153 */     RegistryWrapper.WrapperLookup wrapperLookup = createWrapperLookup(anyOwner, registryManager, list.stream());
/* 154 */     mutableObject.setValue(wrapperLookup);
/* 155 */     return wrapperLookup;
/*     */   }
/*     */   private static class AnyOwner implements RegistryEntryOwner<Object> {
/*     */     public <T> RegistryEntryOwner<T> downcast() { return this; } }
/*     */   private static abstract class EntryListCreatingLookup<T> implements RegistryEntryLookup<T> {
/*     */     protected final RegistryEntryOwner<T> entryOwner;
/*     */     protected EntryListCreatingLookup(RegistryEntryOwner<T> entryOwner) { this.entryOwner = entryOwner; }
/*     */     public Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> tag) { return Optional.of(RegistryEntryList.of(this.entryOwner, tag)); } }
/*     */   private static final class InitializedRegistry<T> extends Record {
/*     */     final RegistryKey<? extends Registry<? extends T>> key;
/*     */     private final Lifecycle lifecycle; private final Map<RegistryKey<T>, RegistryBuilder.EntryAssociatedValue<T>> values; InitializedRegistry(RegistryKey<? extends Registry<? extends T>> registryKey, Lifecycle lifecycle, Map<RegistryKey<T>, RegistryBuilder.EntryAssociatedValue<T>> map) { this.key = registryKey; this.lifecycle = lifecycle; this.values = map; } public RegistryWrapper.Impl<T> toWrapper(RegistryBuilder.AnyOwner anyOwner) { Map<RegistryKey<T>, RegistryEntry.Reference<T>> map = (Map<RegistryKey<T>, RegistryEntry.Reference<T>>)this.values.entrySet().stream().collect(Collectors.toUnmodifiableMap(Map.Entry::getKey, entry -> { RegistryBuilder.EntryAssociatedValue<T> entryAssociatedValue = (RegistryBuilder.EntryAssociatedValue<T>)entry.getValue(); RegistryEntry.Reference<T> reference = entryAssociatedValue.entry().orElseGet(()); reference.setValue(entryAssociatedValue.value().value()); return reference; })); return RegistryBuilder.createWrapper(this.key, this.lifecycle, anyOwner.downcast(), map); } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryBuilder$InitializedRegistry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$InitializedRegistry;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$InitializedRegistry<TT;>; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryBuilder$InitializedRegistry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$InitializedRegistry;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$InitializedRegistry<TT;>; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryBuilder$InitializedRegistry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$InitializedRegistry;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$InitializedRegistry<TT;>; } public RegistryKey<? extends Registry<? extends T>> key() { return this.key; } public Lifecycle lifecycle() { return this.lifecycle; } public Map<RegistryKey<T>, RegistryBuilder.EntryAssociatedValue<T>> values() { return this.values; } } private static class LazyReferenceEntry<T> extends RegistryEntry.Reference<T> {
/* 166 */     @Nullable Supplier<T> supplier; protected LazyReferenceEntry(RegistryEntryOwner<T> owner, @Nullable RegistryKey<T> key) { super(RegistryEntry.Reference.Type.STAND_ALONE, owner, key, null); } protected void setValue(T value) { super.setValue(value); this.supplier = null; } public T value() { if (this.supplier != null) setValue(this.supplier.get());  return (T)super.value(); } } private <T> RegistryWrapper.Impl<T> applyPatches(RegistryEntryOwner<T> owner, RegistryCloner.CloneableRegistries cloneableRegistries, RegistryKey<? extends Registry<? extends T>> registryRef, RegistryWrapper.WrapperLookup patches, RegistryWrapper.WrapperLookup base, MutableObject<RegistryWrapper.WrapperLookup> lazyWrapper) { RegistryCloner<T> registryCloner = cloneableRegistries.get(registryRef);
/* 167 */     if (registryCloner == null) {
/* 168 */       throw new NullPointerException("No cloner for " + String.valueOf(registryRef.getValue()));
/*     */     }
/* 170 */     Map<RegistryKey<T>, RegistryEntry.Reference<T>> map = new HashMap<>();
/* 171 */     RegistryWrapper.Impl<T> impl = patches.getOrThrow(registryRef);
/* 172 */     impl.streamEntries().forEach(entry -> {
/*     */           RegistryKey<T> registryKey = entry.registryKey();
/*     */           LazyReferenceEntry<T> lazyReferenceEntry = new LazyReferenceEntry<>(registryEntryOwner, registryKey);
/*     */           lazyReferenceEntry.supplier = (());
/*     */           map.put(registryKey, lazyReferenceEntry);
/*     */         });
/* 178 */     RegistryWrapper.Impl<T> impl2 = base.getOrThrow(registryRef);
/* 179 */     impl2.streamEntries().forEach(entry -> {
/*     */           RegistryKey<T> registryKey = entry.registryKey();
/*     */ 
/*     */           
/*     */           map.computeIfAbsent(registryKey, ());
/*     */         });
/*     */ 
/*     */     
/* 187 */     Lifecycle lifecycle = impl.getLifecycle().add(impl2.getLifecycle());
/* 188 */     return createWrapper(registryRef, lifecycle, owner, map); }
/*     */   private static final class Registries extends Record {
/*     */     final RegistryBuilder.AnyOwner owner;
/*     */     final RegistryBuilder.StandAloneEntryCreatingLookup lookup;
/*     */     final Map<Identifier, RegistryEntryLookup<?>> registries;
/*     */     final Map<RegistryKey<?>, RegistryBuilder.RegisteredValue<?>> registeredValues; final List<RuntimeException> errors; public static Registries of(DynamicRegistryManager dynamicRegistryManager, Stream<RegistryKey<? extends Registry<?>>> registryRefs) { RegistryBuilder.AnyOwner anyOwner = new RegistryBuilder.AnyOwner(); List<RuntimeException> list = new ArrayList<>(); RegistryBuilder.StandAloneEntryCreatingLookup standAloneEntryCreatingLookup = new RegistryBuilder.StandAloneEntryCreatingLookup(anyOwner); ImmutableMap.Builder<Identifier, RegistryEntryLookup<?>> builder = ImmutableMap.builder(); dynamicRegistryManager.streamAllRegistries().forEach(entry -> builder.put(entry.key().getValue(), RegistryBuilder.toLookup(entry.value()))); registryRefs.forEach(registryRef -> builder.put(registryRef.getValue(), standAloneEntryCreatingLookup)); return new Registries(anyOwner, standAloneEntryCreatingLookup, (Map<Identifier, RegistryEntryLookup<?>>)builder.build(), new HashMap<>(), list); } public <T> Registerable<T> createRegisterable() { return new Registerable<T>(this) { public RegistryEntry.Reference<T> register(RegistryKey<T> key, T value, Lifecycle lifecycle) { RegistryBuilder.RegisteredValue<?> registeredValue = this.field_40943.registeredValues.put(key, new RegistryBuilder.RegisteredValue(value, lifecycle)); if (registeredValue != null) this.field_40943.errors.add(new IllegalStateException("Duplicate registration for " + String.valueOf(key) + ", new=" + String.valueOf(value) + ", old=" + String.valueOf(registeredValue.value)));  return this.field_40943.lookup.getOrCreate(key); } public <S> RegistryEntryLookup<S> getRegistryLookup(RegistryKey<? extends Registry<? extends S>> registryRef) { return (RegistryEntryLookup<S>)this.field_40943.registries.getOrDefault(registryRef.getValue(), this.field_40943.lookup); } }
/*     */         ; } public void checkOrphanedValues() { this.registeredValues.forEach((key, value) -> this.errors.add(new IllegalStateException("Orpaned value " + String.valueOf(value.value) + " for key " + String.valueOf(key)))); } public void checkUnreferencedKeys() { for (RegistryKey<Object> registryKey : this.lookup.keysToEntries.keySet()) this.errors.add(new IllegalStateException("Unreferenced key: " + String.valueOf(registryKey)));  } public void throwErrors() { if (!this.errors.isEmpty()) { IllegalStateException illegalStateException = new IllegalStateException("Errors during registry creation"); for (RuntimeException runtimeException : this.errors) illegalStateException.addSuppressed(runtimeException);  throw illegalStateException; }  } private Registries(RegistryBuilder.AnyOwner anyOwner, RegistryBuilder.StandAloneEntryCreatingLookup standAloneEntryCreatingLookup, Map<Identifier, RegistryEntryLookup<?>> map, Map<RegistryKey<?>, RegistryBuilder.RegisteredValue<?>> map2, List<RuntimeException> list) { this.owner = anyOwner; this.lookup = standAloneEntryCreatingLookup; this.registries = map; this.registeredValues = map2; this.errors = list; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryBuilder$Registries;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$Registries; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryBuilder$Registries;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$Registries; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryBuilder$Registries;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$Registries;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public RegistryBuilder.AnyOwner owner() { return this.owner; } public RegistryBuilder.StandAloneEntryCreatingLookup lookup() { return this.lookup; } public Map<Identifier, RegistryEntryLookup<?>> registries() { return this.registries; } public Map<RegistryKey<?>, RegistryBuilder.RegisteredValue<?>> registeredValues() { return this.registeredValues; } public List<RuntimeException> errors() { return this.errors; }
/* 195 */   } public FullPatchesRegistriesPair createWrapperLookup(DynamicRegistryManager baseRegistryManager, RegistryWrapper.WrapperLookup registries, RegistryCloner.CloneableRegistries cloneableRegistries) { Registries registries2 = createBootstrappedRegistries(baseRegistryManager);
/* 196 */     Map<RegistryKey<? extends Registry<?>>, InitializedRegistry<?>> map = new HashMap<>();
/* 197 */     this.registries.stream().map(info -> info.init(registries)).forEach(registry -> map.put(registry.key, registry));
/* 198 */     Set<RegistryKey<? extends Registry<?>>> set = baseRegistryManager.streamAllRegistryKeys().collect((Collector)Collectors.toUnmodifiableSet());
/*     */     
/* 200 */     registries.streamAllRegistryKeys()
/* 201 */       .filter(key -> !set.contains(key))
/* 202 */       .forEach(key -> map.putIfAbsent(key, new InitializedRegistry(key, Lifecycle.stable(), Map.of())));
/* 203 */     Stream<RegistryWrapper.Impl<?>> stream = map.values().stream().map(registry -> registry.toWrapper(registries.owner));
/* 204 */     RegistryWrapper.WrapperLookup wrapperLookup = createWrapperLookup(registries2.owner, baseRegistryManager, stream);
/* 205 */     registries2.checkOrphanedValues();
/* 206 */     registries2.throwErrors();
/* 207 */     RegistryWrapper.WrapperLookup wrapperLookup2 = createFullWrapperLookup(baseRegistryManager, registries, cloneableRegistries, map, wrapperLookup);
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
/*     */ 
/*     */ 
/*     */     
/* 415 */     return new FullPatchesRegistriesPair(wrapperLookup2, wrapperLookup); } class null implements Registerable<T> { null(RegistryBuilder.Registries registries) {} public RegistryEntry.Reference<T> register(RegistryKey<T> key, T value, Lifecycle lifecycle) { RegistryBuilder.RegisteredValue<?> registeredValue = this.field_40943.registeredValues.put(key, new RegistryBuilder.RegisteredValue(value, lifecycle)); if (registeredValue != null) this.field_40943.errors.add(new IllegalStateException("Duplicate registration for " + String.valueOf(key) + ", new=" + String.valueOf(value) + ", old=" + String.valueOf(registeredValue.value)));  return this.field_40943.lookup.getOrCreate(key); } public <S> RegistryEntryLookup<S> getRegistryLookup(RegistryKey<? extends Registry<? extends S>> registryRef) { return (RegistryEntryLookup<S>)this.field_40943.registries.getOrDefault(registryRef.getValue(), this.field_40943.lookup); } } private static final class RegistryInfo<T> extends Record { private final RegistryKey<? extends Registry<T>> key; private final Lifecycle lifecycle; private final RegistryBuilder.BootstrapFunction<T> bootstrap; RegistryInfo(RegistryKey<? extends Registry<T>> registryKey, Lifecycle lifecycle, RegistryBuilder.BootstrapFunction<T> bootstrapFunction) { this.key = registryKey; this.lifecycle = lifecycle; this.bootstrap = bootstrapFunction; } void runBootstrap(RegistryBuilder.Registries registries) { this.bootstrap.run(registries.createRegisterable()); } public RegistryBuilder.InitializedRegistry<T> init(RegistryBuilder.Registries registries) { Map<RegistryKey<T>, RegistryBuilder.EntryAssociatedValue<T>> map = new HashMap<>(); Iterator<Map.Entry<RegistryKey<?>, RegistryBuilder.RegisteredValue<?>>> iterator = registries.registeredValues.entrySet().iterator(); while (iterator.hasNext()) { Map.Entry<RegistryKey<?>, RegistryBuilder.RegisteredValue<?>> entry = iterator.next(); RegistryKey<?> registryKey = entry.getKey(); if (registryKey.isOf(this.key)) { RegistryKey<T> registryKey2 = (RegistryKey)registryKey; RegistryBuilder.RegisteredValue<T> registeredValue = (RegistryBuilder.RegisteredValue<T>)entry.getValue(); RegistryEntry.Reference<T> reference = (RegistryEntry.Reference<T>)registries.lookup.keysToEntries.remove(registryKey); map.put(registryKey2, new RegistryBuilder.EntryAssociatedValue<>(registeredValue, Optional.ofNullable(reference))); iterator.remove(); }  }  return new RegistryBuilder.InitializedRegistry<>(this.key, this.lifecycle, map); } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryBuilder$RegistryInfo;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$RegistryInfo;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$RegistryInfo<TT;>; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryBuilder$RegistryInfo;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$RegistryInfo;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$RegistryInfo<TT;>; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryBuilder$RegistryInfo;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$RegistryInfo;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/* 415 */       //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$RegistryInfo<TT;>; } public RegistryKey<? extends Registry<T>> key() { return this.key; } public Lifecycle lifecycle() { return this.lifecycle; } public RegistryBuilder.BootstrapFunction<T> bootstrap() { return this.bootstrap; } } private static class StandAloneEntryCreatingLookup extends EntryListCreatingLookup<Object> { final Map<RegistryKey<Object>, RegistryEntry.Reference<Object>> keysToEntries; public StandAloneEntryCreatingLookup(RegistryEntryOwner<Object> registryEntryOwner) { super(registryEntryOwner); this.keysToEntries = new HashMap<>(); } public Optional<RegistryEntry.Reference<Object>> getOptional(RegistryKey<Object> key) { return Optional.of(getOrCreate(key)); } <T> RegistryEntry.Reference<T> getOrCreate(RegistryKey<T> key) { return (RegistryEntry.Reference<T>)this.keysToEntries.computeIfAbsent(key, key2 -> RegistryEntry.Reference.standAlone(this.entryOwner, key2)); } } private static class UntaggedDelegatingLookup<T> extends UntaggedLookup<T> implements RegistryWrapper.Impl.Delegating<T> { private final RegistryWrapper.Impl<T> base; UntaggedDelegatingLookup(RegistryEntryOwner<T> entryOwner, RegistryWrapper.Impl<T> base) { super(entryOwner); this.base = base; } public RegistryWrapper.Impl<T> getBase() { return this.base; } } private static abstract class UntaggedLookup<T> extends EntryListCreatingLookup<T> implements RegistryWrapper.Impl<T> { public Stream<RegistryEntryList.Named<T>> getTags() { throw new UnsupportedOperationException("Tags are not available in datagen"); }
/*     */ 
/*     */     
/*     */     protected UntaggedLookup(RegistryEntryOwner<T> registryEntryOwner) {
/*     */       super(registryEntryOwner);
/*     */     } }
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface BootstrapFunction<T> {
/*     */     void run(Registerable<T> param1Registerable);
/*     */   }
/*     */   
/*     */   public static final class FullPatchesRegistriesPair extends Record {
/*     */     private final RegistryWrapper.WrapperLookup full;
/*     */     private final RegistryWrapper.WrapperLookup patches;
/*     */     
/*     */     public FullPatchesRegistriesPair(RegistryWrapper.WrapperLookup wrapperLookup, RegistryWrapper.WrapperLookup wrapperLookup2) {
/*     */       this.full = wrapperLookup;
/*     */       this.patches = wrapperLookup2;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryBuilder$FullPatchesRegistriesPair;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$FullPatchesRegistriesPair;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryBuilder$FullPatchesRegistriesPair;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$FullPatchesRegistriesPair;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryBuilder$FullPatchesRegistriesPair;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$FullPatchesRegistriesPair;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public RegistryWrapper.WrapperLookup full() {
/*     */       return this.full;
/*     */     }
/*     */     
/*     */     public RegistryWrapper.WrapperLookup patches() {
/*     */       return this.patches;
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class EntryAssociatedValue<T> extends Record {
/*     */     private final RegistryBuilder.RegisteredValue<T> value;
/*     */     private final Optional<RegistryEntry.Reference<T>> entry;
/*     */     
/*     */     EntryAssociatedValue(RegistryBuilder.RegisteredValue<T> registeredValue, Optional<RegistryEntry.Reference<T>> optional) {
/*     */       this.value = registeredValue;
/*     */       this.entry = optional;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue<TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$EntryAssociatedValue<TT;>;
/*     */     }
/*     */     
/*     */     public RegistryBuilder.RegisteredValue<T> value() {
/*     */       return this.value;
/*     */     }
/*     */     
/*     */     public Optional<RegistryEntry.Reference<T>> entry() {
/*     */       return this.entry;
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class RegisteredValue<T> extends Record {
/*     */     final T value;
/*     */     private final Lifecycle lifecycle;
/*     */     
/*     */     RegisteredValue(T object, Lifecycle lifecycle) {
/*     */       this.value = object;
/*     */       this.lifecycle = lifecycle;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryBuilder$RegisteredValue;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$RegisteredValue;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$RegisteredValue<TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryBuilder$RegisteredValue;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$RegisteredValue;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$RegisteredValue<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryBuilder$RegisteredValue;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$RegisteredValue;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$RegisteredValue<TT;>;
/*     */     }
/*     */     
/*     */     public T value() {
/*     */       return this.value;
/*     */     }
/*     */     
/*     */     public Lifecycle lifecycle() {
/*     */       return this.lifecycle;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */