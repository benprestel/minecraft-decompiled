/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class CachedRegistryInfoGetter
/*     */   implements RegistryOps.RegistryInfoGetter
/*     */ {
/*     */   private final RegistryWrapper.WrapperLookup registries;
/*     */   private final Map<RegistryKey<? extends Registry<?>>, Optional<? extends RegistryOps.RegistryInfo<?>>> cache;
/*     */   
/*     */   public CachedRegistryInfoGetter(RegistryWrapper.WrapperLookup registries) {
/*  94 */     this.cache = new ConcurrentHashMap<>(); this.registries = registries;
/*     */   }
/*     */ 
/*     */   
/*     */   public <E> Optional<RegistryOps.RegistryInfo<E>> getRegistryInfo(RegistryKey<? extends Registry<? extends E>> registryRef) {
/*  99 */     return (Optional<RegistryOps.RegistryInfo<E>>)this.cache.computeIfAbsent(registryRef, this::compute);
/*     */   }
/*     */   
/*     */   private Optional<RegistryOps.RegistryInfo<Object>> compute(RegistryKey<? extends Registry<?>> registryRef) {
/* 103 */     return this.registries.getOptional(registryRef).map(RegistryOps.RegistryInfo::fromWrapper);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 107 */     if (this == o)
/* 108 */       return true; 
/* 109 */     if (o instanceof CachedRegistryInfoGetter) { CachedRegistryInfoGetter cachedRegistryInfoGetter = (CachedRegistryInfoGetter)o; if (this.registries.equals(cachedRegistryInfoGetter.registries)); }  return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 119 */     return this.registries.hashCode();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryOps$CachedRegistryInfoGetter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */