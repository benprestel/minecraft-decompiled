/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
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
/*     */ class null
/*     */   implements RegistryWrapper.WrapperLookup
/*     */ {
/*     */   null(Map map) {}
/*     */   
/*     */   public Stream<RegistryKey<? extends Registry<?>>> streamAllRegistryKeys() {
/* 106 */     return this.field_49167.keySet().stream();
/*     */   }
/*     */   
/*     */   <T> Optional<RegistryBuilder.WrapperInfoPair<T>> get(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 110 */     return Optional.ofNullable((RegistryBuilder.WrapperInfoPair<T>)this.field_49167.get(registryRef));
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> Optional<RegistryWrapper.Impl<T>> getOptional(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 115 */     return get(registryRef).map(RegistryBuilder.WrapperInfoPair::lookup);
/*     */   }
/*     */ 
/*     */   
/*     */   public <V> RegistryOps<V> getOps(DynamicOps<V> delegate) {
/* 120 */     return RegistryOps.of(delegate, new RegistryOps.RegistryInfoGetter(this)
/*     */         {
/*     */           public <T> Optional<RegistryOps.RegistryInfo<T>> getRegistryInfo(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 123 */             return this.field_49168.<T>get(registryRef).map(RegistryBuilder.WrapperInfoPair::opsInfo);
/*     */           }
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryBuilder$3.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */