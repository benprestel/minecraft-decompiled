/*     */ package net.minecraft.registry.entry;
/*     */ 
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import java.util.Collection;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Reference<T>
/*     */   implements RegistryEntry<T>
/*     */ {
/*     */   private final RegistryEntryOwner<T> owner;
/*     */   @Nullable
/*     */   private Set<TagKey<T>> tags;
/*     */   private final Type referenceType;
/*     */   @Nullable
/*     */   private RegistryKey<T> registryKey;
/*     */   @Nullable
/*     */   private T value;
/*     */   
/*     */   protected Reference(Type referenceType, RegistryEntryOwner<T> owner, @Nullable RegistryKey<T> registryKey, @Nullable T value) {
/* 224 */     this.owner = owner;
/* 225 */     this.referenceType = referenceType;
/* 226 */     this.registryKey = registryKey;
/* 227 */     this.value = value;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> Reference<T> standAlone(RegistryEntryOwner<T> owner, RegistryKey<T> registryKey) {
/* 240 */     return new Reference<>(Type.STAND_ALONE, owner, registryKey, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static <T> Reference<T> intrusive(RegistryEntryOwner<T> owner, @Nullable T value) {
/* 256 */     return new Reference<>(Type.INTRUSIVE, owner, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RegistryKey<T> registryKey() {
/* 265 */     if (this.registryKey == null) {
/* 266 */       throw new IllegalStateException("Trying to access unbound value '" + String.valueOf(this.value) + "' from registry " + String.valueOf(this.owner));
/*     */     }
/* 268 */     return this.registryKey;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public T value() {
/* 274 */     if (this.value == null) {
/* 275 */       throw new IllegalStateException("Trying to access unbound value '" + String.valueOf(this.registryKey) + "' from registry " + String.valueOf(this.owner));
/*     */     }
/* 277 */     return this.value;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean matchesId(Identifier id) {
/* 283 */     return registryKey().getValue().equals(id);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean matchesKey(RegistryKey<T> key) {
/* 288 */     return (registryKey() == key);
/*     */   }
/*     */   
/*     */   private Set<TagKey<T>> getTags() {
/* 292 */     if (this.tags == null) {
/* 293 */       throw new IllegalStateException("Tags not bound");
/*     */     }
/* 295 */     return this.tags;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isIn(TagKey<T> tag) {
/* 301 */     return getTags().contains(tag);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean matches(RegistryEntry<T> entry) {
/* 306 */     return entry.matchesKey(registryKey());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean matches(Predicate<RegistryKey<T>> predicate) {
/* 311 */     return predicate.test(registryKey());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean ownerEquals(RegistryEntryOwner<T> owner) {
/* 316 */     return this.owner.ownerEquals(owner);
/*     */   }
/*     */ 
/*     */   
/*     */   public Either<RegistryKey<T>, T> getKeyOrValue() {
/* 321 */     return Either.left(registryKey());
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<RegistryKey<T>> getKey() {
/* 326 */     return Optional.of(registryKey());
/*     */   }
/*     */ 
/*     */   
/*     */   public RegistryEntry.Type getType() {
/* 331 */     return RegistryEntry.Type.REFERENCE;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasKeyAndValue() {
/* 336 */     return (this.registryKey != null && this.value != null);
/*     */   }
/*     */   
/*     */   void setRegistryKey(RegistryKey<T> registryKey) {
/* 340 */     if (this.registryKey != null && registryKey != this.registryKey) {
/* 341 */       throw new IllegalStateException("Can't change holder key: existing=" + String.valueOf(this.registryKey) + ", new=" + String.valueOf(registryKey));
/*     */     }
/* 343 */     this.registryKey = registryKey;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setValue(T value) {
/* 348 */     if (this.referenceType == Type.INTRUSIVE && this.value != value) {
/* 349 */       throw new IllegalStateException("Can't change holder " + String.valueOf(this.registryKey) + " value: existing=" + String.valueOf(this.value) + ", new=" + String.valueOf(value));
/*     */     }
/* 351 */     this.value = value;
/*     */   }
/*     */ 
/*     */   
/*     */   void setTags(Collection<TagKey<T>> tags) {
/* 356 */     this.tags = Set.copyOf(tags);
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<TagKey<T>> streamTags() {
/* 361 */     return getTags().stream();
/*     */   }
/*     */   
/*     */   public String toString() {
/* 365 */     return "Reference{" + String.valueOf(this.registryKey) + "=" + String.valueOf(this.value) + "}";
/*     */   }
/*     */   
/*     */   protected enum Type {
/*     */     STAND_ALONE, INTRUSIVE;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\entry\RegistryEntry$Reference.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */