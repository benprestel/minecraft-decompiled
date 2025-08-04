/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import java.util.Optional;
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
/*    */ class null
/*    */   extends RegistryBuilder.EntryListCreatingLookup<T>
/*    */ {
/*    */   null(RegistryEntryOwner<T> registryEntryOwner, RegistryWrapper.Impl impl) {
/* 30 */     super(registryEntryOwner);
/*    */   }
/*    */   public Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> key) {
/* 33 */     return this.field_40942.getOptional(key);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryBuilder$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */