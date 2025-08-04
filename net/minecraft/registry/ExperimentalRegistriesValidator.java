/*    */ package net.minecraft.registry;
/*    */ 
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ import net.minecraft.world.gen.feature.PlacedFeature;
/*    */ 
/*    */ public class ExperimentalRegistriesValidator
/*    */ {
/*    */   public static CompletableFuture<RegistryBuilder.FullPatchesRegistriesPair> validate(CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture, RegistryBuilder builder) {
/* 13 */     return registriesFuture.thenApply(registries -> {
/*    */           DynamicRegistryManager.Immutable immutable = DynamicRegistryManager.of(Registries.REGISTRIES);
/*    */           RegistryCloner.CloneableRegistries cloneableRegistries = new RegistryCloner.CloneableRegistries();
/*    */           RegistryLoader.DYNAMIC_REGISTRIES.forEach(());
/*    */           RegistryBuilder.FullPatchesRegistriesPair fullPatchesRegistriesPair = registryBuilder.createWrapperLookup(immutable, registries, cloneableRegistries);
/*    */           RegistryWrapper.WrapperLookup wrapperLookup = fullPatchesRegistriesPair.full();
/*    */           Optional<? extends RegistryWrapper.Impl<Biome>> optional = wrapperLookup.getOptional(RegistryKeys.BIOME);
/*    */           Optional<? extends RegistryWrapper.Impl<PlacedFeature>> optional2 = wrapperLookup.getOptional(RegistryKeys.PLACED_FEATURE);
/*    */           if (optional.isPresent() || optional2.isPresent())
/*    */             BuiltinRegistries.validate((RegistryEntryLookup<PlacedFeature>)DataFixUtils.orElseGet(optional2, ()), (RegistryWrapper<Biome>)DataFixUtils.orElseGet(optional, ())); 
/*    */           return fullPatchesRegistriesPair;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\ExperimentalRegistriesValidator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */