/*    */ package net.minecraft.predicate.entity;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ 
/*    */ public final class EntityTypePredicate extends Record {
/*    */   private final RegistryEntryList<EntityType<?>> types;
/*    */   
/*    */   public static EntityTypePredicate create(RegistryEntryLookup<EntityType<?>> entityTypeRegistry, EntityType<?> type) {
/* 16 */     return new EntityTypePredicate((RegistryEntryList<EntityType<?>>)RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)type.getRegistryEntry() }));
/*    */   } public static final Codec<EntityTypePredicate> CODEC = RegistryCodecs.entryList(RegistryKeys.ENTITY_TYPE).xmap(EntityTypePredicate::new, EntityTypePredicate::types); public EntityTypePredicate(RegistryEntryList<EntityType<?>> registryEntryList) {
/*    */     this.types = registryEntryList;
/*    */   } public static EntityTypePredicate create(RegistryEntryLookup<EntityType<?>> entityTypeRegistry, TagKey<EntityType<?>> tag) {
/* 20 */     return new EntityTypePredicate((RegistryEntryList<EntityType<?>>)entityTypeRegistry.getOrThrow(tag));
/*    */   }
/*    */   
/*    */   public boolean matches(EntityType<?> type) {
/* 24 */     return type.isIn(this.types);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/EntityTypePredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/EntityTypePredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/EntityTypePredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/EntityTypePredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/EntityTypePredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/entity/EntityTypePredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntryList<EntityType<?>> types() {
/*    */     return this.types;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\EntityTypePredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */