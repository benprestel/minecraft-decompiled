/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface WrapperLookup
/*     */   extends RegistryEntryLookup.RegistryLookup
/*     */ {
/*     */   default Stream<RegistryWrapper.Impl<?>> stream() {
/* 107 */     return streamAllRegistryKeys().map(this::getOrThrow);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default <T> RegistryWrapper.Impl<T> getOrThrow(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 115 */     return (RegistryWrapper.Impl<T>)getOptional(registryRef).orElseThrow(() -> new IllegalStateException("Registry " + String.valueOf(registryKey.getValue()) + " not found"));
/*     */   }
/*     */   
/*     */   default <V> RegistryOps<V> getOps(DynamicOps<V> delegate) {
/* 119 */     return RegistryOps.of(delegate, this);
/*     */   }
/*     */ 
/*     */   
/*     */   static WrapperLookup of(Stream<RegistryWrapper.Impl<?>> wrappers) {
/* 124 */     Map<RegistryKey<? extends Registry<?>>, RegistryWrapper.Impl<?>> map = wrappers.collect(Collectors.toUnmodifiableMap(RegistryWrapper.Impl::getKey, wrapper -> wrapper));
/*     */     
/* 126 */     return new WrapperLookup(map)
/*     */       {
/*     */         public Stream<RegistryKey<? extends Registry<?>>> streamAllRegistryKeys() {
/* 129 */           return this.field_54027.keySet().stream();
/*     */         }
/*     */ 
/*     */         
/*     */         public <T> Optional<RegistryWrapper.Impl<T>> getOptional(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 134 */           return Optional.ofNullable((RegistryWrapper.Impl<T>)this.field_54027.get(registryRef));
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   default Lifecycle getLifecycle() {
/* 140 */     return stream().<Lifecycle>map(RegistryWrapper.Impl::getLifecycle).reduce(Lifecycle.stable(), Lifecycle::add);
/*     */   }
/*     */   
/*     */   Stream<RegistryKey<? extends Registry<?>>> streamAllRegistryKeys();
/*     */   
/*     */   <T> Optional<? extends RegistryWrapper.Impl<T>> getOptional(RegistryKey<? extends Registry<? extends T>> paramRegistryKey);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryWrapper$WrapperLookup.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */