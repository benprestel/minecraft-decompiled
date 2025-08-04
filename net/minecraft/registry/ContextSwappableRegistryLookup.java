/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.JavaOps;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.entry.RegistryEntryOwner;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ 
/*     */ public class ContextSwappableRegistryLookup implements RegistryEntryLookup.RegistryLookup {
/*     */   final RegistryWrapper.WrapperLookup delegate;
/*     */   final EntryLookupImpl entryLookupImpl;
/*     */   final Map<RegistryKey<Object>, RegistryEntry.Reference<Object>> entries;
/*     */   final Map<TagKey<Object>, RegistryEntryList.Named<Object>> tags;
/*     */   
/*     */   public ContextSwappableRegistryLookup(RegistryWrapper.WrapperLookup delegate) {
/*  23 */     this.entryLookupImpl = new EntryLookupImpl(this); this.entries = new HashMap<>(); this.tags = new HashMap<>(); this.delegate = delegate;
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> Optional<? extends RegistryEntryLookup<T>> getOptional(RegistryKey<? extends Registry<? extends T>> registryRef) {
/*  28 */     return Optional.of(this.entryLookupImpl.asEntryLookup());
/*     */   }
/*     */ 
/*     */   
/*     */   public <V> RegistryOps<V> createRegistryOps(DynamicOps<V> delegateOps) {
/*  33 */     return RegistryOps.of(delegateOps, new RegistryOps.RegistryInfoGetter(this)
/*     */         {
/*     */           public <T> Optional<RegistryOps.RegistryInfo<T>> getRegistryInfo(RegistryKey<? extends Registry<? extends T>> registryRef)
/*     */           {
/*  37 */             return this.field_56248.delegate.<T>getOptional(registryRef)
/*     */               
/*  39 */               .map(RegistryOps.RegistryInfo::fromWrapper)
/*     */ 
/*     */ 
/*     */               
/*  43 */               .or(() -> Optional.of(new RegistryOps.RegistryInfo(this.field_56248.entryLookupImpl.asEntryOwner(), this.field_56248.entryLookupImpl.asEntryLookup(), Lifecycle.experimental())));
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ContextSwapper createContextSwapper() {
/*  55 */     return new ContextSwapper(this)
/*     */       {
/*     */         public <T> DataResult<T> swapContext(Codec<T> codec, T value, RegistryWrapper.WrapperLookup registries) {
/*  58 */           return codec.encodeStart((DynamicOps)this.field_56249.createRegistryOps((DynamicOps<?>)JavaOps.INSTANCE), value)
/*  59 */             .flatMap(encodedValue -> codec.parse((DynamicOps)wrapperLookup.getOps((DynamicOps<?>)JavaOps.INSTANCE), encodedValue));
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public boolean hasEntries() {
/*  65 */     return (!this.entries.isEmpty() || !this.tags.isEmpty());
/*     */   }
/*     */   
/*     */   private class EntryLookupImpl
/*     */     implements RegistryEntryLookup<Object>, RegistryEntryOwner<Object> {
/*     */     public Optional<RegistryEntry.Reference<Object>> getOptional(RegistryKey<Object> key) {
/*  71 */       return Optional.of(getOrComputeEntry(key));
/*     */     }
/*     */ 
/*     */     
/*     */     public RegistryEntry.Reference<Object> getOrThrow(RegistryKey<Object> key) {
/*  76 */       return getOrComputeEntry(key);
/*     */     }
/*     */ 
/*     */     
/*     */     private RegistryEntry.Reference<Object> getOrComputeEntry(RegistryKey<Object> key) {
/*  81 */       return this.field_56250.entries.computeIfAbsent(key, key2 -> RegistryEntry.Reference.standAlone(this, key2));
/*     */     }
/*     */ 
/*     */     
/*     */     public Optional<RegistryEntryList.Named<Object>> getOptional(TagKey<Object> tag) {
/*  86 */       return Optional.of(getOrComputeTag(tag));
/*     */     }
/*     */ 
/*     */     
/*     */     public RegistryEntryList.Named<Object> getOrThrow(TagKey<Object> tag) {
/*  91 */       return getOrComputeTag(tag);
/*     */     }
/*     */     
/*     */     private RegistryEntryList.Named<Object> getOrComputeTag(TagKey<Object> tag) {
/*  95 */       return this.field_56250.tags.computeIfAbsent(tag, tagKey -> RegistryEntryList.of(this, tagKey));
/*     */     }
/*     */     
/*     */     public <T> RegistryEntryLookup<T> asEntryLookup() {
/*  99 */       return this;
/*     */     }
/*     */     
/*     */     public <T> RegistryEntryOwner<T> asEntryOwner() {
/* 103 */       return this;
/*     */     }
/*     */     
/*     */     EntryLookupImpl(ContextSwappableRegistryLookup contextSwappableRegistryLookup) {}
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\ContextSwappableRegistryLookup.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */