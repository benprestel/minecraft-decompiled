/*    */ package net.minecraft.command;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface CommandRegistryAccess
/*    */   extends RegistryWrapper.WrapperLookup
/*    */ {
/*    */   static CommandRegistryAccess of(RegistryWrapper.WrapperLookup registries, FeatureSet enabledFeatures) {
/* 20 */     return new CommandRegistryAccess(registries, enabledFeatures)
/*    */       {
/*    */         public Stream<RegistryKey<? extends Registry<?>>> streamAllRegistryKeys() {
/* 23 */           return this.field_40908.streamAllRegistryKeys();
/*    */         }
/*    */ 
/*    */         
/*    */         public <T> Optional<RegistryWrapper.Impl<T>> getOptional(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 28 */           return this.field_40908.getOptional(registryRef).map(wrapper -> wrapper.withFeatureFilter(featureSet));
/*    */         }
/*    */ 
/*    */         
/*    */         public FeatureSet getEnabledFeatures() {
/* 33 */           return this.field_40909;
/*    */         }
/*    */       };
/*    */   }
/*    */   
/*    */   FeatureSet getEnabledFeatures();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\CommandRegistryAccess.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */