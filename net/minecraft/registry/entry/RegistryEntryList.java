/*     */ package net.minecraft.registry.entry;
/*     */ 
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import java.util.Collection;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.Spliterator;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.jetbrains.annotations.VisibleForTesting;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface RegistryEntryList<T>
/*     */   extends Iterable<RegistryEntry<T>>
/*     */ {
/*     */   Stream<RegistryEntry<T>> stream();
/*     */   
/*     */   int size();
/*     */   
/*     */   boolean isBound();
/*     */   
/*     */   Either<TagKey<T>, List<RegistryEntry<T>>> getStorage();
/*     */   
/*     */   Optional<RegistryEntry<T>> getRandom(Random paramRandom);
/*     */   
/*     */   RegistryEntry<T> get(int paramInt);
/*     */   
/*     */   boolean contains(RegistryEntry<T> paramRegistryEntry);
/*     */   
/*     */   boolean ownerEquals(RegistryEntryOwner<T> paramRegistryEntryOwner);
/*     */   
/*     */   Optional<TagKey<T>> getTagKey();
/*     */   
/*     */   @Deprecated
/*     */   @VisibleForTesting
/*     */   static <T> Named<T> of(RegistryEntryOwner<T> owner, TagKey<T> tagKey) {
/*  74 */     return new Named<T>(owner, tagKey)
/*     */       {
/*     */         protected List<RegistryEntry<T>> getEntries() {
/*  77 */           throw new UnsupportedOperationException("Tag " + String.valueOf(getTag()) + " can't be dereferenced during construction");
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   static <T> RegistryEntryList<T> empty() {
/*  83 */     return (RegistryEntryList)Direct.EMPTY;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @SafeVarargs
/*     */   static <T> Direct<T> of(RegistryEntry<T>... entries) {
/*  91 */     return new Direct<>(List.of(entries));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <T> Direct<T> of(List<? extends RegistryEntry<T>> entries) {
/*  98 */     return new Direct<>(List.copyOf(entries));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @SafeVarargs
/*     */   static <E, T> Direct<T> of(Function<E, RegistryEntry<T>> mapper, E... values) {
/* 106 */     return of(Stream.<E>of(values).<RegistryEntry<T>>map(mapper).toList());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static final class Direct<T>
/*     */     extends ListBacked<T>
/*     */   {
/*     */     static final Direct<?> EMPTY = new Direct(List.of());
/*     */ 
/*     */     
/*     */     private final List<RegistryEntry<T>> entries;
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     private Set<RegistryEntry<T>> entrySet;
/*     */ 
/*     */ 
/*     */     
/*     */     Direct(List<RegistryEntry<T>> entries) {
/* 126 */       this.entries = entries;
/*     */     }
/*     */ 
/*     */     
/*     */     protected List<RegistryEntry<T>> getEntries() {
/* 131 */       return this.entries;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isBound() {
/* 136 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public Either<TagKey<T>, List<RegistryEntry<T>>> getStorage() {
/* 141 */       return Either.right(this.entries);
/*     */     }
/*     */ 
/*     */     
/*     */     public Optional<TagKey<T>> getTagKey() {
/* 146 */       return Optional.empty();
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean contains(RegistryEntry<T> entry) {
/* 151 */       if (this.entrySet == null) {
/* 152 */         this.entrySet = Set.copyOf(this.entries);
/*     */       }
/*     */       
/* 155 */       return this.entrySet.contains(entry);
/*     */     }
/*     */     
/*     */     public String toString() {
/* 159 */       return "DirectSet[" + String.valueOf(this.entries) + "]";
/*     */     }
/*     */     
/*     */     public boolean equals(Object o) {
/* 163 */       if (this == o) return true;  if (o instanceof Direct) { Direct<?> direct = (Direct)o; if (this.entries.equals(direct.entries)); }  return false;
/*     */     }
/*     */     
/*     */     public int hashCode() {
/* 167 */       return this.entries.hashCode();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static abstract class ListBacked<T>
/*     */     implements RegistryEntryList<T>
/*     */   {
/*     */     protected abstract List<RegistryEntry<T>> getEntries();
/*     */ 
/*     */     
/*     */     public int size() {
/* 179 */       return getEntries().size();
/*     */     }
/*     */     
/*     */     public Spliterator<RegistryEntry<T>> spliterator() {
/* 183 */       return getEntries().spliterator();
/*     */     }
/*     */     
/*     */     public Iterator<RegistryEntry<T>> iterator() {
/* 187 */       return getEntries().iterator();
/*     */     }
/*     */ 
/*     */     
/*     */     public Stream<RegistryEntry<T>> stream() {
/* 192 */       return getEntries().stream();
/*     */     }
/*     */ 
/*     */     
/*     */     public Optional<RegistryEntry<T>> getRandom(Random random) {
/* 197 */       return Util.getRandomOrEmpty(getEntries(), random);
/*     */     }
/*     */ 
/*     */     
/*     */     public RegistryEntry<T> get(int index) {
/* 202 */       return getEntries().get(index);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean ownerEquals(RegistryEntryOwner<T> owner) {
/* 207 */       return true;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Named<T>
/*     */     extends ListBacked<T>
/*     */   {
/*     */     private final RegistryEntryOwner<T> owner;
/*     */     private final TagKey<T> tag;
/*     */     @Nullable
/*     */     private List<RegistryEntry<T>> entries;
/*     */     
/*     */     Named(RegistryEntryOwner<T> owner, TagKey<T> tag) {
/* 221 */       this.owner = owner;
/* 222 */       this.tag = tag;
/*     */     }
/*     */     
/*     */     void setEntries(List<RegistryEntry<T>> entries) {
/* 226 */       this.entries = List.copyOf(entries);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public TagKey<T> getTag() {
/* 233 */       return this.tag;
/*     */     }
/*     */ 
/*     */     
/*     */     protected List<RegistryEntry<T>> getEntries() {
/* 238 */       if (this.entries == null) {
/* 239 */         throw new IllegalStateException("Trying to access unbound tag '" + String.valueOf(this.tag) + "' from registry " + String.valueOf(this.owner));
/*     */       }
/* 241 */       return this.entries;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean isBound() {
/* 247 */       return (this.entries != null);
/*     */     }
/*     */ 
/*     */     
/*     */     public Either<TagKey<T>, List<RegistryEntry<T>>> getStorage() {
/* 252 */       return Either.left(this.tag);
/*     */     }
/*     */ 
/*     */     
/*     */     public Optional<TagKey<T>> getTagKey() {
/* 257 */       return Optional.of(this.tag);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean contains(RegistryEntry<T> entry) {
/* 262 */       return entry.isIn(this.tag);
/*     */     }
/*     */     
/*     */     public String toString() {
/* 266 */       return "NamedSet(" + String.valueOf(this.tag) + ")[" + String.valueOf(this.entries) + "]";
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean ownerEquals(RegistryEntryOwner<T> owner) {
/* 271 */       return this.owner.ownerEquals(owner); } } static <E, T> Direct<T> of(Function<E, RegistryEntry<T>> mapper, Collection<E> values) { return of(values.stream().<RegistryEntry<T>>map(mapper).toList()); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\entry\RegistryEntryList.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */