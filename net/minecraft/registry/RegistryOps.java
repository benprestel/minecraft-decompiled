/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryOwner;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.dynamic.ForwardingDynamicOps;
/*     */ 
/*     */ public class RegistryOps<T> extends ForwardingDynamicOps<T> {
/*     */   private final RegistryInfoGetter registryInfoGetter;
/*     */   
/*     */   public static <T> RegistryOps<T> of(DynamicOps<T> delegate, RegistryWrapper.WrapperLookup registries) {
/*  20 */     return of(delegate, new CachedRegistryInfoGetter(registries));
/*     */   }
/*     */   
/*     */   public static <T> RegistryOps<T> of(DynamicOps<T> delegate, RegistryInfoGetter registryInfoGetter) {
/*  24 */     return new RegistryOps<>(delegate, registryInfoGetter);
/*     */   }
/*     */   
/*     */   public static <T> Dynamic<T> withRegistry(Dynamic<T> dynamic, RegistryWrapper.WrapperLookup registries) {
/*  28 */     return new Dynamic((DynamicOps)registries.getOps(dynamic.getOps()), dynamic.getValue());
/*     */   }
/*     */   
/*     */   private RegistryOps(DynamicOps<T> delegate, RegistryInfoGetter registryInfoGetter) {
/*  32 */     super(delegate);
/*  33 */     this.registryInfoGetter = registryInfoGetter;
/*     */   }
/*     */   
/*     */   public <U> RegistryOps<U> withDelegate(DynamicOps<U> delegate) {
/*  37 */     return (delegate == this.delegate) ? this : new RegistryOps(delegate, this.registryInfoGetter);
/*     */   }
/*     */   
/*     */   public <E> Optional<RegistryEntryOwner<E>> getOwner(RegistryKey<? extends Registry<? extends E>> registryRef) {
/*  41 */     return this.registryInfoGetter.<E>getRegistryInfo(registryRef).map(RegistryInfo::owner);
/*     */   }
/*     */   
/*     */   public <E> Optional<RegistryEntryLookup<E>> getEntryLookup(RegistryKey<? extends Registry<? extends E>> registryRef) {
/*  45 */     return this.registryInfoGetter.<E>getRegistryInfo(registryRef).map(RegistryInfo::entryLookup);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/*  49 */     if (this == o)
/*  50 */       return true; 
/*  51 */     if (o == null || getClass() != o.getClass())
/*     */     {
/*     */ 
/*     */       
/*  55 */       return false; } 
/*     */     RegistryOps<?> registryOps = (RegistryOps)o;
/*     */     return (this.delegate.equals(registryOps.delegate) && this.registryInfoGetter.equals(registryOps.registryInfoGetter));
/*     */   }
/*     */   public int hashCode() {
/*  60 */     return this.delegate.hashCode() * 31 + this.registryInfoGetter.hashCode();
/*     */   }
/*     */   
/*     */   public static <E, O> RecordCodecBuilder<O, RegistryEntryLookup<E>> getEntryLookupCodec(RegistryKey<? extends Registry<? extends E>> registryRef) {
/*  64 */     return Codecs.createContextRetrievalCodec(ops -> {
/*     */           if (ops instanceof RegistryOps) {
/*     */             RegistryOps<?> registryOps = (RegistryOps)ops;
/*     */             
/*     */             return registryOps.registryInfoGetter.getRegistryInfo(registryKey).map(()).orElseGet(());
/*     */           } 
/*     */           
/*     */           return DataResult.error(());
/*  72 */         }).forGetter(object -> null);
/*     */   }
/*     */   
/*     */   public static <E, O> RecordCodecBuilder<O, RegistryEntry.Reference<E>> getEntryCodec(RegistryKey<E> key) {
/*  76 */     RegistryKey<? extends Registry<E>> registryKey = (RegistryKey)RegistryKey.ofRegistry(key.getRegistry());
/*  77 */     return Codecs.createContextRetrievalCodec(ops -> {
/*     */           if (ops instanceof RegistryOps) {
/*     */             RegistryOps<?> registryOps = (RegistryOps)ops;
/*     */ 
/*     */             
/*     */             return registryOps.registryInfoGetter.getRegistryInfo(registryKey).flatMap(()).map(DataResult::success).orElseGet(());
/*     */           } 
/*     */           
/*     */           return DataResult.error(());
/*  86 */         }).forGetter(object -> null);
/*     */   }
/*     */   
/*     */   private static final class CachedRegistryInfoGetter implements RegistryInfoGetter {
/*     */     private final RegistryWrapper.WrapperLookup registries;
/*     */     private final Map<RegistryKey<? extends Registry<?>>, Optional<? extends RegistryOps.RegistryInfo<?>>> cache;
/*     */     
/*     */     public CachedRegistryInfoGetter(RegistryWrapper.WrapperLookup registries) {
/*  94 */       this.cache = new ConcurrentHashMap<>(); this.registries = registries;
/*     */     }
/*     */ 
/*     */     
/*     */     public <E> Optional<RegistryOps.RegistryInfo<E>> getRegistryInfo(RegistryKey<? extends Registry<? extends E>> registryRef) {
/*  99 */       return (Optional<RegistryOps.RegistryInfo<E>>)this.cache.computeIfAbsent(registryRef, this::compute);
/*     */     }
/*     */     
/*     */     private Optional<RegistryOps.RegistryInfo<Object>> compute(RegistryKey<? extends Registry<?>> registryRef) {
/* 103 */       return this.registries.getOptional(registryRef).map(RegistryOps.RegistryInfo::fromWrapper);
/*     */     }
/*     */     
/*     */     public boolean equals(Object o) {
/* 107 */       if (this == o)
/* 108 */         return true; 
/* 109 */       if (o instanceof CachedRegistryInfoGetter) { CachedRegistryInfoGetter cachedRegistryInfoGetter = (CachedRegistryInfoGetter)o; if (this.registries.equals(cachedRegistryInfoGetter.registries)); }  return false;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int hashCode()
/*     */     {
/* 119 */       return this.registries.hashCode(); } } public static interface RegistryInfoGetter { <T> Optional<RegistryOps.RegistryInfo<T>> getRegistryInfo(RegistryKey<? extends Registry<? extends T>> param1RegistryKey); } public static final class RegistryInfo<T> extends Record { public static <T> RegistryInfo<T> fromWrapper(RegistryWrapper.Impl<T> wrapper) { return new RegistryInfo<>(wrapper, wrapper, wrapper.getLifecycle()); }
/*     */ 
/*     */     
/*     */     private final RegistryEntryOwner<T> owner;
/*     */     private final RegistryEntryLookup<T> entryLookup;
/*     */     private final Lifecycle elementsLifecycle;
/*     */     
/*     */     public RegistryInfo(RegistryEntryOwner<T> registryEntryOwner, RegistryEntryLookup<T> registryEntryLookup, Lifecycle lifecycle) {
/*     */       this.owner = registryEntryOwner;
/*     */       this.entryLookup = registryEntryLookup;
/*     */       this.elementsLifecycle = lifecycle;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryOps$RegistryInfo;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryOps$RegistryInfo;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryOps$RegistryInfo<TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryOps$RegistryInfo;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryOps$RegistryInfo;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryOps$RegistryInfo<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryOps$RegistryInfo;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryOps$RegistryInfo;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryOps$RegistryInfo<TT;>;
/*     */     }
/*     */     
/*     */     public RegistryEntryOwner<T> owner() {
/*     */       return this.owner;
/*     */     }
/*     */     
/*     */     public RegistryEntryLookup<T> entryLookup() {
/*     */       return this.entryLookup;
/*     */     }
/*     */     
/*     */     public Lifecycle elementsLifecycle() {
/*     */       return this.elementsLifecycle;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryOps.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */