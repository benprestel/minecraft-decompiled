/*     */ package net.minecraft.util.collection;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class Pool<E> {
/*     */   private static final int FLATTENED_CONTENT_THRESHOLD = 64;
/*     */   private final int totalWeight;
/*     */   private final List<Weighted<E>> entries;
/*     */   @Nullable
/*     */   private final Content<E> content;
/*     */   
/*     */   Pool(List<? extends Weighted<E>> entries) {
/*  24 */     this.entries = List.copyOf(entries);
/*  25 */     this.totalWeight = Weighting.getWeightSum(entries, Weighted::weight);
/*  26 */     if (this.totalWeight == 0) {
/*  27 */       this.content = null;
/*  28 */     } else if (this.totalWeight < 64) {
/*  29 */       this.content = new FlattenedContent<>(this.entries, this.totalWeight);
/*     */     } else {
/*  31 */       this.content = new WrappedContent<>(this.entries);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static <E> Pool<E> empty() {
/*  36 */     return new Pool<>(List.of());
/*     */   }
/*     */   
/*     */   public static <E> Pool<E> of(E entry) {
/*  40 */     return new Pool<>(List.of(new Weighted<>(entry, 1)));
/*     */   }
/*     */   
/*     */   @SafeVarargs
/*     */   public static <E> Pool<E> of(Weighted<E>... entries) {
/*  45 */     return new Pool<>(List.of(entries));
/*     */   }
/*     */   
/*     */   public static <E> Pool<E> of(List<Weighted<E>> entries) {
/*  49 */     return new Pool<>(entries);
/*     */   }
/*     */   
/*     */   public static <E> Builder<E> builder() {
/*  53 */     return new Builder<>();
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/*  57 */     return this.entries.isEmpty();
/*     */   }
/*     */   
/*     */   public <T> Pool<T> transform(Function<E, T> function) {
/*  61 */     return new Pool(Lists.transform(this.entries, entry -> entry.transform(function)));
/*     */   }
/*     */   
/*     */   public Optional<E> getOrEmpty(Random random) {
/*  65 */     if (this.content == null) {
/*  66 */       return Optional.empty();
/*     */     }
/*  68 */     int i = random.nextInt(this.totalWeight);
/*  69 */     return Optional.of(this.content.get(i));
/*     */   }
/*     */ 
/*     */   
/*     */   public E get(Random random) {
/*  74 */     if (this.content == null) {
/*  75 */       throw new IllegalStateException("Weighted list has no elements");
/*     */     }
/*  77 */     int i = random.nextInt(this.totalWeight);
/*  78 */     return this.content.get(i);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Weighted<E>> getEntries() {
/*  83 */     return this.entries;
/*     */   }
/*     */   
/*     */   public static <E> Codec<Pool<E>> createCodec(Codec<E> entryCodec) {
/*  87 */     return Weighted.<E>createCodec(entryCodec).listOf().xmap(Pool::of, Pool::getEntries);
/*     */   }
/*     */   
/*     */   public static <E> Codec<Pool<E>> createCodec(MapCodec<E> entryCodec) {
/*  91 */     return Weighted.<E>createCodec(entryCodec).listOf().xmap(Pool::of, Pool::getEntries);
/*     */   }
/*     */   
/*     */   public static <E> Codec<Pool<E>> createNonEmptyCodec(Codec<E> entryCodec) {
/*  95 */     return Codecs.nonEmptyList(Weighted.<E>createCodec(entryCodec).listOf()).xmap(Pool::of, Pool::getEntries);
/*     */   }
/*     */   
/*     */   public static <E> Codec<Pool<E>> createNonEmptyCodec(MapCodec<E> entryCodec) {
/*  99 */     return Codecs.nonEmptyList(Weighted.<E>createCodec(entryCodec).listOf()).xmap(Pool::of, Pool::getEntries);
/*     */   }
/*     */   
/*     */   public boolean contains(E value) {
/* 103 */     for (Weighted<E> weighted : this.entries) {
/* 104 */       if (weighted.value().equals(value)) {
/* 105 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 109 */     return false;
/*     */   }
/*     */   
/*     */   public boolean equals(@Nullable Object o) {
/* 113 */     if (this == o) {
/* 114 */       return true;
/*     */     }
/* 116 */     if (o instanceof Pool) { Pool<?> pool = (Pool)o; return (this.totalWeight == pool.totalWeight && Objects.equals(this.entries, pool.entries)); }  return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 121 */     i = this.totalWeight;
/* 122 */     return 31 * i + this.entries.hashCode();
/*     */   }
/*     */   
/*     */   public static class Builder<E> {
/*     */     private final ImmutableList.Builder<Weighted<E>> entries = ImmutableList.builder();
/*     */     
/*     */     public Builder<E> add(E object) {
/* 129 */       return add(object, 1);
/*     */     }
/*     */     
/*     */     public Builder<E> add(E object, int weight) {
/* 133 */       this.entries.add(new Weighted<>(object, weight));
/* 134 */       return this;
/*     */     }
/*     */     
/*     */     public Pool<E> build() {
/* 138 */       return new Pool<>((List<? extends Weighted<E>>)this.entries.build());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static class FlattenedContent<E>
/*     */     implements Content<E>
/*     */   {
/*     */     private final Object[] entries;
/*     */ 
/*     */     
/*     */     FlattenedContent(List<Weighted<E>> entries, int totalWeight) {
/* 150 */       this.entries = new Object[totalWeight];
/* 151 */       int i = 0;
/*     */       
/* 153 */       for (Weighted<E> weighted : entries) {
/* 154 */         int j = weighted.weight();
/* 155 */         Arrays.fill(this.entries, i, i + j, weighted.value());
/* 156 */         i += j;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public E get(int i) {
/* 162 */       return (E)this.entries[i];
/*     */     }
/*     */   }
/*     */   
/*     */   private static class WrappedContent<E> implements Content<E> {
/*     */     private final Weighted<?>[] entries;
/*     */     
/*     */     WrappedContent(List<Weighted<E>> entries) {
/* 170 */       this.entries = (Weighted<?>[])entries.toArray(i -> new Weighted[i]);
/*     */     }
/*     */ 
/*     */     
/*     */     public E get(int i) {
/* 175 */       for (Weighted<?> weighted : this.entries) {
/* 176 */         i -= weighted.weight();
/* 177 */         if (i < 0) {
/* 178 */           return (E)weighted.value();
/*     */         }
/*     */       } 
/*     */       
/* 182 */       throw new IllegalStateException("" + i + " exceeded total weight");
/*     */     }
/*     */   }
/*     */   
/*     */   private static interface Content<E> {
/*     */     E get(int param1Int);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\collection\Pool.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */