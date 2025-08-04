/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import com.mojang.serialization.Lifecycle;
/*    */ import java.util.Optional;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.registry.tag.TagKey;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface Delegating<T>
/*    */   extends RegistryWrapper.Impl<T>
/*    */ {
/*    */   RegistryWrapper.Impl<T> getBase();
/*    */   
/*    */   default RegistryKey<? extends Registry<? extends T>> getKey() {
/* 73 */     return getBase().getKey();
/*    */   }
/*    */ 
/*    */   
/*    */   default Lifecycle getLifecycle() {
/* 78 */     return getBase().getLifecycle();
/*    */   }
/*    */ 
/*    */   
/*    */   default Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> key) {
/* 83 */     return getBase().getOptional(key);
/*    */   }
/*    */ 
/*    */   
/*    */   default Stream<RegistryEntry.Reference<T>> streamEntries() {
/* 88 */     return getBase().streamEntries();
/*    */   }
/*    */ 
/*    */   
/*    */   default Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> tag) {
/* 93 */     return getBase().getOptional(tag);
/*    */   }
/*    */ 
/*    */   
/*    */   default Stream<RegistryEntryList.Named<T>> getTags() {
/* 98 */     return getBase().getTags();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryWrapper$Impl$Delegating.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */