/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.entity.spawn.SpawnContext;
/*    */ import net.minecraft.registry.DynamicRegistryManager;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.storage.ReadView;
/*    */ import net.minecraft.storage.WriteView;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.world.ServerWorldAccess;
/*    */ 
/*    */ public class Variants
/*    */ {
/*    */   public static <T> RegistryEntry<T> getOrDefaultOrThrow(DynamicRegistryManager registries, RegistryKey<T> variantKey) {
/* 19 */     Registry<T> registry = registries.getOrThrow(variantKey.getRegistryRef());
/* 20 */     Objects.requireNonNull(registry); return registry.getOptional(variantKey).or(registry::getDefaultEntry).orElseThrow();
/*    */   }
/*    */   public static final String VARIANT_NBT_KEY = "variant";
/*    */   public static <T> RegistryEntry<T> getDefaultOrThrow(DynamicRegistryManager registries, RegistryKey<? extends Registry<T>> registryRef) {
/* 24 */     return registries.getOrThrow(registryRef).getDefaultEntry().orElseThrow();
/*    */   }
/*    */   
/*    */   public static <T> void writeVariantToNbt(WriteView view, RegistryEntry<T> variantEntry) {
/* 28 */     variantEntry.getKey().ifPresent(key -> writeView.put("variant", Identifier.CODEC, key.getValue()));
/*    */   }
/*    */   
/*    */   public static <T> Optional<RegistryEntry<T>> readVariantFromNbt(ReadView view, RegistryKey<? extends Registry<T>> registryRef) {
/* 32 */     Objects.requireNonNull(view.getRegistries()); return view.read("variant", Identifier.CODEC).map(id -> RegistryKey.of(registryKey, id)).flatMap(view.getRegistries()::getOptionalEntry);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static <T extends VariantSelectorProvider<SpawnContext, ?>> Optional<RegistryEntry.Reference<T>> select(SpawnContext context, RegistryKey<Registry<T>> registryRef) {
/* 38 */     ServerWorldAccess serverWorldAccess = context.world();
/* 39 */     Stream<RegistryEntry.Reference<T>> stream = serverWorldAccess.getRegistryManager().getOrThrow(registryRef).streamEntries();
/* 40 */     return VariantSelectorProvider.select(stream, RegistryEntry::value, serverWorldAccess.getRandom(), context);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\Variants.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */