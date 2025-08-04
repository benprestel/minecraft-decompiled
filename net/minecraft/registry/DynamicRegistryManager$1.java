/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import java.util.stream.Stream;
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
/*    */   implements DynamicRegistryManager.Immutable
/*    */ {
/*    */   null(Registry registry) {}
/*    */   
/*    */   public <T> Optional<Registry<T>> getOptional(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 42 */     Registry<Registry<T>> registry = this.field_36470;
/* 43 */     return (Optional)registry.getOptionalValue(registryRef);
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<DynamicRegistryManager.Entry<?>> streamAllRegistries() {
/* 48 */     return this.field_36470.getEntrySet().stream().map(DynamicRegistryManager.Entry::of);
/*    */   }
/*    */ 
/*    */   
/*    */   public DynamicRegistryManager.Immutable toImmutable() {
/* 53 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\DynamicRegistryManager$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */