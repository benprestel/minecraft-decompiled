/*     */ package net.minecraft.registry.entry;
/*     */ 
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RegistryEntryListCodec<E>
/*     */   implements Codec<RegistryEntryList<E>>
/*     */ {
/*     */   private final RegistryKey<? extends Registry<E>> registry;
/*     */   private final Codec<RegistryEntry<E>> entryCodec;
/*     */   private final Codec<List<RegistryEntry<E>>> directEntryListCodec;
/*     */   private final Codec<Either<TagKey<E>, List<RegistryEntry<E>>>> entryListStorageCodec;
/*     */   
/*     */   private static <E> Codec<List<RegistryEntry<E>>> createDirectEntryListCodec(Codec<RegistryEntry<E>> entryCodec, boolean alwaysSerializeAsList) {
/*  29 */     Codec<List<RegistryEntry<E>>> codec = entryCodec.listOf().validate(Codecs.createEqualTypeChecker(RegistryEntry::getType));
/*  30 */     return alwaysSerializeAsList ? codec : Codecs.listOrSingle(entryCodec, codec);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <E> Codec<RegistryEntryList<E>> create(RegistryKey<? extends Registry<E>> registryRef, Codec<RegistryEntry<E>> entryCodec, boolean alwaysSerializeAsList) {
/*  40 */     return new RegistryEntryListCodec<>(registryRef, entryCodec, alwaysSerializeAsList);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private RegistryEntryListCodec(RegistryKey<? extends Registry<E>> registry, Codec<RegistryEntry<E>> entryCodec, boolean alwaysSerializeAsList) {
/*  48 */     this.registry = registry;
/*  49 */     this.entryCodec = entryCodec;
/*  50 */     this.directEntryListCodec = createDirectEntryListCodec(entryCodec, alwaysSerializeAsList);
/*  51 */     this.entryListStorageCodec = Codec.either(TagKey.codec(registry), this.directEntryListCodec);
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> DataResult<Pair<RegistryEntryList<E>, T>> decode(DynamicOps<T> ops, T input) {
/*  56 */     if (ops instanceof RegistryOps) { RegistryOps<T> registryOps = (RegistryOps<T>)ops;
/*  57 */       Optional<RegistryEntryLookup<E>> optional = registryOps.getEntryLookup(this.registry);
/*  58 */       if (optional.isPresent()) {
/*  59 */         RegistryEntryLookup<E> registryEntryLookup = optional.get();
/*  60 */         return this.entryListStorageCodec
/*  61 */           .decode(ops, input)
/*  62 */           .flatMap(pair -> {
/*     */               DataResult<RegistryEntryList<E>> dataResult = (DataResult<RegistryEntryList<E>>)((Either)pair.getFirst()).map((), ());
/*     */ 
/*     */               
/*     */               return dataResult.map(());
/*     */             });
/*     */       }  }
/*     */ 
/*     */ 
/*     */     
/*  72 */     return decodeDirect(ops, input);
/*     */   }
/*     */   
/*     */   private static <E> DataResult<RegistryEntryList<E>> get(RegistryEntryLookup<E> registry, TagKey<E> tag) {
/*  76 */     return registry.getOptional(tag)
/*  77 */       .map(DataResult::success)
/*  78 */       .orElseGet(() -> DataResult.error(()));
/*     */   }
/*     */   
/*     */   public <T> DataResult<T> encode(RegistryEntryList<E> registryEntryList, DynamicOps<T> dynamicOps, T object) {
/*  82 */     if (dynamicOps instanceof RegistryOps) { RegistryOps<T> registryOps = (RegistryOps<T>)dynamicOps;
/*  83 */       Optional<RegistryEntryOwner<E>> optional = registryOps.getOwner(this.registry);
/*  84 */       if (optional.isPresent()) {
/*  85 */         if (!registryEntryList.ownerEquals(optional.get())) {
/*  86 */           return DataResult.error(() -> "HolderSet " + String.valueOf(registryEntryList) + " is not valid in current registry set");
/*     */         }
/*     */         
/*  89 */         return this.entryListStorageCodec.encode(registryEntryList.getStorage().mapRight(List::copyOf), dynamicOps, object);
/*     */       }  }
/*     */ 
/*     */     
/*  93 */     return encodeDirect(registryEntryList, dynamicOps, object);
/*     */   }
/*     */   
/*     */   private <T> DataResult<Pair<RegistryEntryList<E>, T>> decodeDirect(DynamicOps<T> ops, T input) {
/*  97 */     return this.entryCodec.listOf().decode(ops, input).flatMap(pair -> {
/*     */           List<RegistryEntry.Direct<E>> list = new ArrayList<>();
/*     */           for (RegistryEntry<E> registryEntry : (Iterable<RegistryEntry<E>>)pair.getFirst()) {
/*     */             if (registryEntry instanceof RegistryEntry.Direct) {
/*     */               RegistryEntry.Direct<E> direct = (RegistryEntry.Direct<E>)registryEntry;
/*     */               list.add(direct);
/*     */               continue;
/*     */             } 
/*     */             return DataResult.error(());
/*     */           } 
/*     */           return DataResult.success(new Pair(RegistryEntryList.of((List)list), pair.getSecond()));
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   private <T> DataResult<T> encodeDirect(RegistryEntryList<E> entryList, DynamicOps<T> ops, T prefix) {
/* 113 */     return this.directEntryListCodec.encode(entryList.stream().toList(), ops, prefix);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\entry\RegistryEntryListCodec.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */