/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface RegistryLookup
/*    */ {
/*    */   default <T> RegistryEntryLookup<T> getOrThrow(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 26 */     return (RegistryEntryLookup<T>)getOptional(registryRef).orElseThrow(() -> new IllegalStateException("Registry " + String.valueOf(registryKey.getValue()) + " not found"));
/*    */   }
/*    */   
/*    */   default <T> Optional<RegistryEntry.Reference<T>> getOptionalEntry(RegistryKey<T> registryRef) {
/* 30 */     return getOptional(registryRef.getRegistryRef()).flatMap(registryEntryLookup -> registryEntryLookup.getOptional(registryKey));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   default <T> RegistryEntry.Reference<T> getEntryOrThrow(RegistryKey<T> key) {
/* 36 */     return (RegistryEntry.Reference<T>)getOptional(key.getRegistryRef()).flatMap(registry -> registry.getOptional(registryKey)).orElseThrow(() -> new IllegalStateException("Missing element " + String.valueOf(registryKey)));
/*    */   }
/*    */   
/*    */   <T> Optional<? extends RegistryEntryLookup<T>> getOptional(RegistryKey<? extends Registry<? extends T>> paramRegistryKey);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryEntryLookup$RegistryLookup.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */