/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface DynamicRegistryManager
/*     */   extends RegistryWrapper.WrapperLookup
/*     */ {
/*     */   public static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final Immutable EMPTY = (new ImmutableImpl(Map.of())).toImmutable();
/*     */   
/*     */   default <E> Registry<E> getOrThrow(RegistryKey<? extends Registry<? extends E>> key) {
/*  28 */     return (Registry<E>)getOptional(key).orElseThrow(() -> new IllegalStateException("Missing registry: " + String.valueOf(registryKey)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default Stream<RegistryKey<? extends Registry<?>>> streamAllRegistryKeys() {
/*  35 */     return streamAllRegistries().map(registry -> registry.key);
/*     */   }
/*     */   
/*     */   static Immutable of(Registry<? extends Registry<?>> registries) {
/*  39 */     return new Immutable(registries)
/*     */       {
/*     */         public <T> Optional<Registry<T>> getOptional(RegistryKey<? extends Registry<? extends T>> registryRef) {
/*  42 */           Registry<Registry<T>> registry = this.field_36470;
/*  43 */           return (Optional)registry.getOptionalValue(registryRef);
/*     */         }
/*     */ 
/*     */         
/*     */         public Stream<DynamicRegistryManager.Entry<?>> streamAllRegistries() {
/*  48 */           return this.field_36470.getEntrySet().stream().map(DynamicRegistryManager.Entry::of);
/*     */         }
/*     */ 
/*     */         
/*     */         public DynamicRegistryManager.Immutable toImmutable() {
/*  53 */           return this;
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   class Immutablized
/*     */     extends ImmutableImpl implements Immutable {
/*     */     protected Immutablized(DynamicRegistryManager dynamicRegistryManager, Stream<DynamicRegistryManager.Entry<?>> entryStream) {
/*  61 */       super(entryStream);
/*     */     } }
/*     */   
/*     */   public static final class Entry<T> extends Record { final RegistryKey<? extends Registry<T>> key;
/*     */     private final Registry<T> value;
/*     */     
/*     */     public Entry(RegistryKey<? extends Registry<T>> registryKey, Registry<T> registry) {
/*     */       this.key = registryKey;
/*     */       this.value = registry;
/*     */     }
/*     */     
/*     */     private static <T, R extends Registry<? extends T>> Entry<T> of(Map.Entry<? extends RegistryKey<? extends Registry<?>>, R> entry) {
/*  73 */       return of(entry.getKey(), (Registry)entry.getValue());
/*     */     }
/*     */     
/*     */     private static <T> Entry<T> of(RegistryKey<? extends Registry<?>> key, Registry<?> value) {
/*  77 */       return new Entry<>((RegistryKey)key, (Registry)value);
/*     */     }
/*     */     
/*     */     private Entry<T> freeze() {
/*  81 */       return new Entry(this.key, this.value.freeze());
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/registry/DynamicRegistryManager$Entry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/DynamicRegistryManager$Entry;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/DynamicRegistryManager$Entry<TT;>;
/*     */     } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/DynamicRegistryManager$Entry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/DynamicRegistryManager$Entry;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/DynamicRegistryManager$Entry<TT;>;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/DynamicRegistryManager$Entry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/registry/DynamicRegistryManager$Entry;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/registry/DynamicRegistryManager$Entry<TT;>;
/*     */     } public RegistryKey<? extends Registry<T>> key() {
/*     */       return this.key;
/*     */     } public Registry<T> value() {
/*     */       return this.value;
/*     */     } } public static class ImmutableImpl implements DynamicRegistryManager { public ImmutableImpl(List<? extends Registry<?>> registries) {
/*  93 */       this.registries = (Map<? extends RegistryKey<? extends Registry<?>>, ? extends Registry<?>>)registries.stream().collect(Collectors.toUnmodifiableMap(Registry::getKey, registry -> registry));
/*     */     }
/*     */     private final Map<? extends RegistryKey<? extends Registry<?>>, ? extends Registry<?>> registries;
/*     */     public ImmutableImpl(Map<? extends RegistryKey<? extends Registry<?>>, ? extends Registry<?>> registries) {
/*  97 */       this.registries = Map.copyOf(registries);
/*     */     }
/*     */     
/*     */     public ImmutableImpl(Stream<DynamicRegistryManager.Entry<?>> entryStream) {
/* 101 */       this.registries = entryStream.collect(ImmutableMap.toImmutableMap(DynamicRegistryManager.Entry::key, DynamicRegistryManager.Entry::value));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public <E> Optional<Registry<E>> getOptional(RegistryKey<? extends Registry<? extends E>> registryRef) {
/* 108 */       return Optional.<Registry>ofNullable(this.registries.get(registryRef)).map(registry -> registry);
/*     */     }
/*     */     
/*     */     public Stream<DynamicRegistryManager.Entry<?>> streamAllRegistries()
/*     */     {
/* 113 */       return this.registries.entrySet().stream().map(DynamicRegistryManager.Entry::of); } } default Immutable toImmutable() { return new Immutablized(this, streamAllRegistries().map(Entry::freeze)); }
/*     */ 
/*     */   
/*     */   <E> Optional<Registry<E>> getOptional(RegistryKey<? extends Registry<? extends E>> paramRegistryKey);
/*     */   
/*     */   Stream<Entry<?>> streamAllRegistries();
/*     */   
/*     */   public static interface Immutable extends DynamicRegistryManager {}
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\DynamicRegistryManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */