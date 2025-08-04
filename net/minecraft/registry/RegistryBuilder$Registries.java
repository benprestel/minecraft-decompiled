/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class Registries
/*     */   extends Record
/*     */ {
/*     */   final RegistryBuilder.AnyOwner owner;
/*     */   final RegistryBuilder.StandAloneEntryCreatingLookup lookup;
/*     */   final Map<Identifier, RegistryEntryLookup<?>> registries;
/*     */   final Map<RegistryKey<?>, RegistryBuilder.RegisteredValue<?>> registeredValues;
/*     */   final List<RuntimeException> errors;
/*     */   
/*     */   public static Registries of(DynamicRegistryManager dynamicRegistryManager, Stream<RegistryKey<? extends Registry<?>>> registryRefs) {
/* 301 */     RegistryBuilder.AnyOwner anyOwner = new RegistryBuilder.AnyOwner();
/* 302 */     List<RuntimeException> list = new ArrayList<>();
/* 303 */     RegistryBuilder.StandAloneEntryCreatingLookup standAloneEntryCreatingLookup = new RegistryBuilder.StandAloneEntryCreatingLookup(anyOwner);
/* 304 */     ImmutableMap.Builder<Identifier, RegistryEntryLookup<?>> builder = ImmutableMap.builder();
/* 305 */     dynamicRegistryManager.streamAllRegistries().forEach(entry -> builder.put(entry.key().getValue(), RegistryBuilder.toLookup(entry.value())));
/* 306 */     registryRefs.forEach(registryRef -> builder.put(registryRef.getValue(), standAloneEntryCreatingLookup));
/* 307 */     return new Registries(anyOwner, standAloneEntryCreatingLookup, (Map<Identifier, RegistryEntryLookup<?>>)builder.build(), new HashMap<>(), list);
/*     */   }
/*     */   
/*     */   public <T> Registerable<T> createRegisterable() {
/* 311 */     return new Registerable<T>(this)
/*     */       {
/*     */         public RegistryEntry.Reference<T> register(RegistryKey<T> key, T value, Lifecycle lifecycle) {
/* 314 */           RegistryBuilder.RegisteredValue<?> registeredValue = this.field_40943.registeredValues.put(key, new RegistryBuilder.RegisteredValue(value, lifecycle));
/*     */           
/* 316 */           if (registeredValue != null) {
/* 317 */             this.field_40943.errors.add(new IllegalStateException("Duplicate registration for " + String.valueOf(key) + ", new=" + String.valueOf(value) + ", old=" + String.valueOf(registeredValue.value)));
/*     */           }
/*     */           
/* 320 */           return this.field_40943.lookup.getOrCreate(key);
/*     */         }
/*     */ 
/*     */         
/*     */         public <S> RegistryEntryLookup<S> getRegistryLookup(RegistryKey<? extends Registry<? extends S>> registryRef) {
/* 325 */           return (RegistryEntryLookup<S>)this.field_40943.registries.getOrDefault(registryRef.getValue(), this.field_40943.lookup);
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public void checkOrphanedValues() {
/* 331 */     this.registeredValues.forEach((key, value) -> this.errors.add(new IllegalStateException("Orpaned value " + String.valueOf(value.value) + " for key " + String.valueOf(key))));
/*     */   }
/*     */   
/*     */   public void checkUnreferencedKeys() {
/* 335 */     for (RegistryKey<Object> registryKey : this.lookup.keysToEntries.keySet()) {
/* 336 */       this.errors.add(new IllegalStateException("Unreferenced key: " + String.valueOf(registryKey)));
/*     */     }
/*     */   }
/*     */   
/*     */   public void throwErrors() {
/* 341 */     if (!this.errors.isEmpty()) {
/* 342 */       IllegalStateException illegalStateException = new IllegalStateException("Errors during registry creation");
/*     */       
/* 344 */       for (RuntimeException runtimeException : this.errors) {
/* 345 */         illegalStateException.addSuppressed(runtimeException);
/*     */       }
/*     */       
/* 348 */       throw illegalStateException;
/*     */     } 
/*     */   }
/*     */   
/*     */   private Registries(RegistryBuilder.AnyOwner anyOwner, RegistryBuilder.StandAloneEntryCreatingLookup standAloneEntryCreatingLookup, Map<Identifier, RegistryEntryLookup<?>> map, Map<RegistryKey<?>, RegistryBuilder.RegisteredValue<?>> map2, List<RuntimeException> list) {
/*     */     this.owner = anyOwner;
/*     */     this.lookup = standAloneEntryCreatingLookup;
/*     */     this.registries = map;
/*     */     this.registeredValues = map2;
/*     */     this.errors = list;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryBuilder$Registries;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$Registries;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryBuilder$Registries;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/registry/RegistryBuilder$Registries;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryBuilder$Registries;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/registry/RegistryBuilder$Registries;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public RegistryBuilder.AnyOwner owner() {
/*     */     return this.owner;
/*     */   }
/*     */   
/*     */   public RegistryBuilder.StandAloneEntryCreatingLookup lookup() {
/*     */     return this.lookup;
/*     */   }
/*     */   
/*     */   public Map<Identifier, RegistryEntryLookup<?>> registries() {
/*     */     return this.registries;
/*     */   }
/*     */   
/*     */   public Map<RegistryKey<?>, RegistryBuilder.RegisteredValue<?>> registeredValues() {
/*     */     return this.registeredValues;
/*     */   }
/*     */   
/*     */   public List<RuntimeException> errors() {
/*     */     return this.errors;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryBuilder$Registries.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */