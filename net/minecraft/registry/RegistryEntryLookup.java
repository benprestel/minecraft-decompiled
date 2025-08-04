/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ 
/*    */ 
/*    */ public interface RegistryEntryLookup<T>
/*    */ {
/*    */   default RegistryEntry.Reference<T> getOrThrow(RegistryKey<T> key) {
/* 12 */     return getOptional(key).<Throwable>orElseThrow(() -> new IllegalStateException("Missing element " + String.valueOf(registryKey)));
/*    */   }
/*    */   
/*    */   Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> paramRegistryKey);
/*    */   
/*    */   default RegistryEntryList.Named<T> getOrThrow(TagKey<T> tag) {
/* 18 */     return getOptional(tag).<Throwable>orElseThrow(() -> new IllegalStateException("Missing tag " + String.valueOf(tagKey)));
/*    */   }
/*    */   
/*    */   Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> paramTagKey);
/*    */   
/*    */   public static interface RegistryLookup
/*    */   {
/*    */     default <T> RegistryEntryLookup<T> getOrThrow(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 26 */       return (RegistryEntryLookup<T>)getOptional(registryRef).orElseThrow(() -> new IllegalStateException("Registry " + String.valueOf(registryKey.getValue()) + " not found"));
/*    */     }
/*    */     
/*    */     default <T> Optional<RegistryEntry.Reference<T>> getOptionalEntry(RegistryKey<T> registryRef) {
/* 30 */       return getOptional(registryRef.getRegistryRef()).flatMap(registryEntryLookup -> registryEntryLookup.getOptional(registryKey));
/*    */     }
/*    */ 
/*    */ 
/*    */     
/*    */     default <T> RegistryEntry.Reference<T> getEntryOrThrow(RegistryKey<T> key) {
/* 36 */       return (RegistryEntry.Reference<T>)getOptional(key.getRegistryRef()).flatMap(registry -> registry.getOptional(registryKey)).orElseThrow(() -> new IllegalStateException("Missing element " + String.valueOf(registryKey)));
/*    */     }
/*    */     
/*    */     <T> Optional<? extends RegistryEntryLookup<T>> getOptional(RegistryKey<? extends Registry<? extends T>> param1RegistryKey);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryEntryLookup.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */