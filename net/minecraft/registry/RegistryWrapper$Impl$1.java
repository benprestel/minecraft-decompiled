/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import java.util.function.Predicate;
/*    */ import java.util.stream.Stream;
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
/*    */   implements RegistryWrapper.Impl.Delegating<T>
/*    */ {
/*    */   null(RegistryWrapper.Impl impl, Predicate predicate) {}
/*    */   
/*    */   public RegistryWrapper.Impl<T> getBase() {
/* 53 */     return this.field_40932;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> key) {
/* 58 */     return getBase().getOptional(key).filter(entry -> predicate.test(entry.value()));
/*    */   }
/*    */ 
/*    */   
/*    */   public Stream<RegistryEntry.Reference<T>> streamEntries() {
/* 63 */     return getBase().streamEntries().filter(entry -> predicate.test(entry.value()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryWrapper$Impl$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */