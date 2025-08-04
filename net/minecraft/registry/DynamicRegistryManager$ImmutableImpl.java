/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import java.util.List;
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
/*     */ public class ImmutableImpl
/*     */   implements DynamicRegistryManager
/*     */ {
/*     */   private final Map<? extends RegistryKey<? extends Registry<?>>, ? extends Registry<?>> registries;
/*     */   
/*     */   public ImmutableImpl(List<? extends Registry<?>> registries) {
/*  93 */     this.registries = (Map<? extends RegistryKey<? extends Registry<?>>, ? extends Registry<?>>)registries.stream().collect(Collectors.toUnmodifiableMap(Registry::getKey, registry -> registry));
/*     */   }
/*     */   
/*     */   public ImmutableImpl(Map<? extends RegistryKey<? extends Registry<?>>, ? extends Registry<?>> registries) {
/*  97 */     this.registries = Map.copyOf(registries);
/*     */   }
/*     */   
/*     */   public ImmutableImpl(Stream<DynamicRegistryManager.Entry<?>> entryStream) {
/* 101 */     this.registries = entryStream.collect(ImmutableMap.toImmutableMap(DynamicRegistryManager.Entry::key, DynamicRegistryManager.Entry::value));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <E> Optional<Registry<E>> getOptional(RegistryKey<? extends Registry<? extends E>> registryRef) {
/* 108 */     return Optional.<Registry>ofNullable(this.registries.get(registryRef)).map(registry -> registry);
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<DynamicRegistryManager.Entry<?>> streamAllRegistries() {
/* 113 */     return this.registries.entrySet().stream().map(DynamicRegistryManager.Entry::of);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\DynamicRegistryManager$ImmutableImpl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */