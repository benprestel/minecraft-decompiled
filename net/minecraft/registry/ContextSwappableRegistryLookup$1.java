/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import com.mojang.serialization.Lifecycle;
/*    */ import java.util.Optional;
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
/*    */   implements RegistryOps.RegistryInfoGetter
/*    */ {
/*    */   null(ContextSwappableRegistryLookup contextSwappableRegistryLookup) {}
/*    */   
/*    */   public <T> Optional<RegistryOps.RegistryInfo<T>> getRegistryInfo(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 37 */     return this.field_56248.delegate.<T>getOptional(registryRef)
/*    */       
/* 39 */       .map(RegistryOps.RegistryInfo::fromWrapper)
/*    */ 
/*    */ 
/*    */       
/* 43 */       .or(() -> Optional.of(new RegistryOps.RegistryInfo(this.field_56248.entryLookupImpl.asEntryOwner(), this.field_56248.entryLookupImpl.asEntryLookup(), Lifecycle.experimental())));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\ContextSwappableRegistryLookup$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */