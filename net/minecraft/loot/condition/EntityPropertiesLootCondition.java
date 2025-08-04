/*    */ package net.minecraft.loot.condition;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextParameters;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public final class EntityPropertiesLootCondition extends Record implements LootCondition {
/*    */   static {
/* 16 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)EntityPredicate.CODEC.optionalFieldOf("predicate").forGetter(EntityPropertiesLootCondition::predicate), (App)LootContext.EntityTarget.CODEC.fieldOf("entity").forGetter(EntityPropertiesLootCondition::entity)).apply((Applicative)instance, EntityPropertiesLootCondition::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final Optional<EntityPredicate> predicate;
/*    */   private final LootContext.EntityTarget entity;
/*    */   public static final MapCodec<EntityPropertiesLootCondition> CODEC;
/*    */   
/*    */   public LootConditionType getType() {
/* 25 */     return LootConditionTypes.ENTITY_PROPERTIES;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 30 */     return Set.of(LootContextParameters.ORIGIN, this.entity.getParameter());
/*    */   }
/*    */   
/*    */   public boolean test(LootContext lootContext) {
/* 34 */     Entity entity = (Entity)lootContext.get(this.entity.getParameter());
/* 35 */     Vec3d vec3d = (Vec3d)lootContext.get(LootContextParameters.ORIGIN);
/* 36 */     return (this.predicate.isEmpty() || ((EntityPredicate)this.predicate.get()).test(lootContext.getWorld(), vec3d, entity));
/*    */   }
/*    */   
/*    */   public static LootCondition.Builder create(LootContext.EntityTarget entity) {
/* 40 */     return builder(entity, EntityPredicate.Builder.create());
/*    */   }
/*    */   
/*    */   public static LootCondition.Builder builder(LootContext.EntityTarget entity, EntityPredicate.Builder predicateBuilder) {
/* 44 */     return () -> new EntityPropertiesLootCondition(Optional.of(builder.build()), entityTarget);
/*    */   }
/*    */   
/*    */   public static LootCondition.Builder builder(LootContext.EntityTarget entity, EntityPredicate predicate) {
/* 48 */     return () -> new EntityPropertiesLootCondition(Optional.of(entityPredicate), entityTarget);
/*    */   }
/*    */   
/*    */   public EntityPropertiesLootCondition(Optional<EntityPredicate> optional, LootContext.EntityTarget entity) {
/*    */     this.predicate = optional;
/*    */     this.entity = entity;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/condition/EntityPropertiesLootCondition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/EntityPropertiesLootCondition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/condition/EntityPropertiesLootCondition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/EntityPropertiesLootCondition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/condition/EntityPropertiesLootCondition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/condition/EntityPropertiesLootCondition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Optional<EntityPredicate> predicate() {
/*    */     return this.predicate;
/*    */   }
/*    */   
/*    */   public LootContext.EntityTarget entity() {
/*    */     return this.entity;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\EntityPropertiesLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */