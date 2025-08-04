/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import com.mojang.serialization.JavaOps;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class RegistryCloner<T> {
/*    */   private final Codec<T> elementCodec;
/*    */   
/*    */   RegistryCloner(Codec<T> elementCodec) {
/* 14 */     this.elementCodec = elementCodec;
/*    */   }
/*    */   
/*    */   public T clone(T value, RegistryWrapper.WrapperLookup subsetRegistry, RegistryWrapper.WrapperLookup fullRegistry) {
/* 18 */     RegistryOps<?> registryOps1 = subsetRegistry.getOps((DynamicOps<?>)JavaOps.INSTANCE);
/* 19 */     RegistryOps<?> registryOps2 = fullRegistry.getOps((DynamicOps<?>)JavaOps.INSTANCE);
/* 20 */     Object object = this.elementCodec.encodeStart((DynamicOps)registryOps1, value).getOrThrow(error -> new IllegalStateException("Failed to encode: " + error));
/* 21 */     return (T)this.elementCodec.parse((DynamicOps)registryOps2, object).getOrThrow(error -> new IllegalStateException("Failed to decode: " + error));
/*    */   }
/*    */   
/*    */   public static class CloneableRegistries {
/*    */     private final Map<RegistryKey<? extends Registry<?>>, RegistryCloner<?>> registries = new HashMap<>();
/*    */     
/*    */     public <T> CloneableRegistries add(RegistryKey<? extends Registry<? extends T>> registryRef, Codec<T> elementCodec) {
/* 28 */       this.registries.put(registryRef, new RegistryCloner(elementCodec));
/* 29 */       return this;
/*    */     }
/*    */     
/*    */     @Nullable
/*    */     public <T> RegistryCloner<T> get(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 34 */       return (RegistryCloner<T>)this.registries.get(registryRef);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryCloner.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */