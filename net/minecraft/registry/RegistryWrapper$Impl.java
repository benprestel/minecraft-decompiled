/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import com.mojang.serialization.Lifecycle;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Predicate;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.registry.entry.RegistryEntryOwner;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*    */ import net.minecraft.resource.featuretoggle.ToggleableFeature;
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
/*    */ public interface Impl<T>
/*    */   extends RegistryWrapper<T>, RegistryEntryOwner<T>
/*    */ {
/*    */   default Impl<T> withFeatureFilter(FeatureSet enabledFeatures) {
/* 44 */     if (ToggleableFeature.FEATURE_ENABLED_REGISTRY_KEYS.contains(getKey()))
/* 45 */       return withPredicateFilter(feature -> ((ToggleableFeature)feature).isEnabled(featureSet)); 
/* 46 */     return this;
/*    */   }
/*    */   
/*    */   default Impl<T> withPredicateFilter(Predicate<T> predicate) {
/* 50 */     return new Delegating<T>(this, predicate)
/*    */       {
/*    */         public RegistryWrapper.Impl<T> getBase() {
/* 53 */           return this.field_40932;
/*    */         }
/*    */ 
/*    */         
/*    */         public Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> key) {
/* 58 */           return getBase().getOptional(key).filter(entry -> predicate.test(entry.value()));
/*    */         }
/*    */ 
/*    */         
/*    */         public Stream<RegistryEntry.Reference<T>> streamEntries() {
/* 63 */           return getBase().streamEntries().filter(entry -> predicate.test(entry.value()));
/*    */         }
/*    */       };
/*    */   }
/*    */   
/*    */   RegistryKey<? extends Registry<? extends T>> getKey();
/*    */   
/*    */   Lifecycle getLifecycle();
/*    */   
/*    */   public static interface Delegating<T> extends Impl<T> { default RegistryKey<? extends Registry<? extends T>> getKey() {
/* 73 */       return getBase().getKey();
/*    */     }
/*    */     RegistryWrapper.Impl<T> getBase();
/*    */     
/*    */     default Lifecycle getLifecycle() {
/* 78 */       return getBase().getLifecycle();
/*    */     }
/*    */ 
/*    */     
/*    */     default Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> key) {
/* 83 */       return getBase().getOptional(key);
/*    */     }
/*    */ 
/*    */     
/*    */     default Stream<RegistryEntry.Reference<T>> streamEntries() {
/* 88 */       return getBase().streamEntries();
/*    */     }
/*    */ 
/*    */     
/*    */     default Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> tag) {
/* 93 */       return getBase().getOptional(tag);
/*    */     }
/*    */ 
/*    */     
/*    */     default Stream<RegistryEntryList.Named<T>> getTags() {
/* 98 */       return getBase().getTags();
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryWrapper$Impl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */