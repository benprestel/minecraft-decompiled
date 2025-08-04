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
/*    */ public final class RegistryFixedCodec<E> implements Codec<RegistryEntry<E>> {
/*    */   private final RegistryKey<? extends Registry<E>> registry;
/*    */   
/*    */   public static <E> RegistryFixedCodec<E> of(RegistryKey<? extends Registry<E>> registry) {
/* 19 */     return new RegistryFixedCodec<>(registry);
/*    */   }
/*    */   
/*    */   private RegistryFixedCodec(RegistryKey<? extends Registry<E>> registry) {
/* 23 */     this.registry = registry;
/*    */   }
/*    */   
/*    */   public <T> DataResult<T> encode(RegistryEntry<E> registryEntry, DynamicOps<T> dynamicOps, T object) {
/* 27 */     if (dynamicOps instanceof RegistryOps) { RegistryOps<?> registryOps = (RegistryOps)dynamicOps;
/* 28 */       Optional<RegistryEntryOwner<E>> optional = registryOps.getOwner(this.registry);
/* 29 */       if (optional.isPresent()) {
/* 30 */         if (!registryEntry.ownerEquals(optional.get())) {
/* 31 */           return DataResult.error(() -> "Element " + String.valueOf(registryEntry) + " is not valid in current registry set");
/*    */         }
/*    */         
/* 34 */         return (DataResult<T>)registryEntry.getKeyOrValue().map(registryKey -> Identifier.CODEC.encode(registryKey.getValue(), dynamicOps, object), value -> DataResult.error(()));
/*    */       }  }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 42 */     return DataResult.error(() -> "Can't access registry " + String.valueOf(this.registry));
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> DataResult<Pair<RegistryEntry<E>, T>> decode(DynamicOps<T> ops, T input) {
/* 47 */     if (ops instanceof RegistryOps) { RegistryOps<?> registryOps = (RegistryOps)ops;
/* 48 */       Optional<RegistryEntryLookup<E>> optional = registryOps.getEntryLookup(this.registry);
/* 49 */       if (optional.isPresent()) {
/* 50 */         return Identifier.CODEC.decode(ops, input).flatMap(pair -> {
/*    */               Identifier identifier = (Identifier)pair.getFirst();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */               
/*    */               return ((DataResult)((RegistryEntryLookup)optional.get()).getOptional(RegistryKey.of(this.registry, identifier)).map(DataResult::success).orElseGet(())).map(()).setLifecycle(Lifecycle.stable());
/*    */             });
/*    */       } }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 66 */     return DataResult.error(() -> "Can't access registry " + String.valueOf(this.registry));
/*    */   }
/*    */   
/*    */   public String toString() {
/* 70 */     return "RegistryFixedCodec[" + String.valueOf(this.registry) + "]";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\entry\RegistryFixedCodec.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */