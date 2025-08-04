/*    */ package net.minecraft.registry.entry;
/*    */ 
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.Lifecycle;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryOps;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class RegistryElementCodec<E>
/*    */   implements Codec<RegistryEntry<E>>
/*    */ {
/*    */   private final RegistryKey<? extends Registry<E>> registryRef;
/*    */   private final Codec<E> elementCodec;
/*    */   private final boolean allowInlineDefinitions;
/*    */   
/*    */   public static <E> RegistryElementCodec<E> of(RegistryKey<? extends Registry<E>> registryRef, Codec<E> elementCodec) {
/* 32 */     return of(registryRef, elementCodec, true);
/*    */   }
/*    */   
/*    */   public static <E> RegistryElementCodec<E> of(RegistryKey<? extends Registry<E>> registryRef, Codec<E> elementCodec, boolean allowInlineDefinitions) {
/* 36 */     return new RegistryElementCodec<>(registryRef, elementCodec, allowInlineDefinitions);
/*    */   }
/*    */   
/*    */   private RegistryElementCodec(RegistryKey<? extends Registry<E>> registryRef, Codec<E> elementCodec, boolean allowInlineDefinitions) {
/* 40 */     this.registryRef = registryRef;
/* 41 */     this.elementCodec = elementCodec;
/* 42 */     this.allowInlineDefinitions = allowInlineDefinitions;
/*    */   }
/*    */   
/*    */   public <T> DataResult<T> encode(RegistryEntry<E> registryEntry, DynamicOps<T> dynamicOps, T object) {
/* 46 */     if (dynamicOps instanceof RegistryOps) { RegistryOps<?> registryOps = (RegistryOps)dynamicOps;
/* 47 */       Optional<RegistryEntryOwner<E>> optional = registryOps.getOwner(this.registryRef);
/* 48 */       if (optional.isPresent()) {
/* 49 */         if (!registryEntry.ownerEquals(optional.get())) {
/* 50 */           return DataResult.error(() -> "Element " + String.valueOf(registryEntry) + " is not valid in current registry set");
/*    */         }
/*    */         
/* 53 */         return (DataResult<T>)registryEntry.getKeyOrValue().map(key -> Identifier.CODEC.encode(key.getValue(), dynamicOps, object), value -> this.elementCodec.encode(value, dynamicOps, object));
/*    */       }  }
/*    */ 
/*    */ 
/*    */     
/* 58 */     return this.elementCodec.encode(registryEntry.value(), dynamicOps, object);
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> DataResult<Pair<RegistryEntry<E>, T>> decode(DynamicOps<T> ops, T input) {
/* 63 */     if (ops instanceof RegistryOps) { RegistryOps<?> registryOps = (RegistryOps)ops;
/* 64 */       Optional<RegistryEntryLookup<E>> optional = registryOps.getEntryLookup(this.registryRef);
/* 65 */       if (optional.isEmpty()) {
/* 66 */         return DataResult.error(() -> "Registry does not exist: " + String.valueOf(this.registryRef));
/*    */       }
/* 68 */       RegistryEntryLookup<E> registryEntryLookup = optional.get();
/* 69 */       DataResult<Pair<Identifier, T>> dataResult = Identifier.CODEC.decode(ops, input);
/* 70 */       if (dataResult.result().isEmpty()) {
/* 71 */         if (!this.allowInlineDefinitions)
/* 72 */           return DataResult.error(() -> "Inline definitions not allowed here"); 
/* 73 */         return this.elementCodec.decode(ops, input).map(pair -> pair.mapFirst(RegistryEntry::of));
/*    */       } 
/* 75 */       Pair<Identifier, T> pair = dataResult.result().get();
/* 76 */       RegistryKey<E> registryKey = RegistryKey.of(this.registryRef, (Identifier)pair.getFirst());
/* 77 */       return ((DataResult)registryEntryLookup.getOptional(registryKey)
/*    */         
/* 79 */         .map(DataResult::success).orElseGet(() -> DataResult.error(())))
/* 80 */         .map(reference -> Pair.of(reference, pair.getSecond())).setLifecycle(Lifecycle.stable()); }
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 85 */     return this.elementCodec.decode(ops, input).map(pair -> pair.mapFirst(RegistryEntry::of));
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 90 */     return "RegistryFileCodec[" + String.valueOf(this.registryRef) + " " + String.valueOf(this.elementCodec) + "]";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\entry\RegistryElementCodec.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */