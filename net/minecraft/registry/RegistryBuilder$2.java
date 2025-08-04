/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import com.mojang.serialization.Lifecycle;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryOwner;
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
/*    */ class null
/*    */   extends RegistryBuilder.UntaggedLookup<T>
/*    */ {
/*    */   null(RegistryEntryOwner<T> registryEntryOwner, RegistryKey registryKey, Lifecycle lifecycle, Map map) {
/* 44 */     super(registryEntryOwner);
/*    */   }
/*    */   public RegistryKey<? extends Registry<? extends T>> getKey() {
/* 47 */     return this.field_47488;
/*    */   }
/*    */ 
/*    */   
/*    */   public Lifecycle getLifecycle() {
/* 52 */     return this.field_47489;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> key) {
/* 57 */     return Optional.ofNullable((RegistryEntry.Reference<T>)this.keysToEntries.get(key));
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<RegistryEntry.Reference<T>> streamEntries() {
/* 62 */     return this.keysToEntries.values().stream();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryBuilder$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */