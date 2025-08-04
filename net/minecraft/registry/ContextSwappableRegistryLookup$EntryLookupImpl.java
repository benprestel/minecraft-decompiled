/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.entry.RegistryEntryOwner;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class EntryLookupImpl
/*     */   implements RegistryEntryLookup<Object>, RegistryEntryOwner<Object>
/*     */ {
/*     */   public Optional<RegistryEntry.Reference<Object>> getOptional(RegistryKey<Object> key) {
/*  71 */     return Optional.of(getOrComputeEntry(key));
/*     */   }
/*     */ 
/*     */   
/*     */   public RegistryEntry.Reference<Object> getOrThrow(RegistryKey<Object> key) {
/*  76 */     return getOrComputeEntry(key);
/*     */   }
/*     */ 
/*     */   
/*     */   private RegistryEntry.Reference<Object> getOrComputeEntry(RegistryKey<Object> key) {
/*  81 */     return this.field_56250.entries.computeIfAbsent(key, key2 -> RegistryEntry.Reference.standAlone(this, key2));
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<RegistryEntryList.Named<Object>> getOptional(TagKey<Object> tag) {
/*  86 */     return Optional.of(getOrComputeTag(tag));
/*     */   }
/*     */ 
/*     */   
/*     */   public RegistryEntryList.Named<Object> getOrThrow(TagKey<Object> tag) {
/*  91 */     return getOrComputeTag(tag);
/*     */   }
/*     */   
/*     */   private RegistryEntryList.Named<Object> getOrComputeTag(TagKey<Object> tag) {
/*  95 */     return this.field_56250.tags.computeIfAbsent(tag, tagKey -> RegistryEntryList.of(this, tagKey));
/*     */   }
/*     */   
/*     */   public <T> RegistryEntryLookup<T> asEntryLookup() {
/*  99 */     return this;
/*     */   }
/*     */   
/*     */   public <T> RegistryEntryOwner<T> asEntryOwner() {
/* 103 */     return this;
/*     */   }
/*     */   
/*     */   EntryLookupImpl(ContextSwappableRegistryLookup contextSwappableRegistryLookup) {}
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\ContextSwappableRegistryLookup$EntryLookupImpl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */