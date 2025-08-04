/*    */ package net.minecraft.loot.condition;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.Set;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.loot.context.LootContext;
/*    */ import net.minecraft.loot.context.LootContextParameters;
/*    */ import net.minecraft.predicate.entity.DamageSourcePredicate;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public final class DamageSourcePropertiesLootCondition extends Record implements LootCondition {
/*    */   static {
/* 16 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DamageSourcePredicate.CODEC.optionalFieldOf("predicate").forGetter(DamageSourcePropertiesLootCondition::predicate)).apply((Applicative)instance, DamageSourcePropertiesLootCondition::new));
/*    */   }
/*    */   private final Optional<DamageSourcePredicate> predicate;
/*    */   public static final MapCodec<DamageSourcePropertiesLootCondition> CODEC;
/*    */   
/*    */   public LootConditionType getType() {
/* 22 */     return LootConditionTypes.DAMAGE_SOURCE_PROPERTIES;
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<ContextParameter<?>> getAllowedParameters() {
/* 27 */     return Set.of(LootContextParameters.ORIGIN, LootContextParameters.DAMAGE_SOURCE);
/*    */   }
/*    */   
/*    */   public boolean test(LootContext lootContext) {
/* 31 */     DamageSource damageSource = (DamageSource)lootContext.get(LootContextParameters.DAMAGE_SOURCE);
/* 32 */     Vec3d vec3d = (Vec3d)lootContext.get(LootContextParameters.ORIGIN);
/* 33 */     if (vec3d == null || damageSource == null)
/*    */     {
/* 35 */       return false; } 
/*    */     return (this.predicate.isEmpty() || ((DamageSourcePredicate)this.predicate.get()).test(lootContext.getWorld(), vec3d, damageSource));
/*    */   }
/*    */   public static LootCondition.Builder builder(DamageSourcePredicate.Builder builder) {
/* 39 */     return () -> new DamageSourcePropertiesLootCondition(Optional.of(builder.build()));
/*    */   }
/*    */   
/*    */   public DamageSourcePropertiesLootCondition(Optional<DamageSourcePredicate> optional) {
/*    */     this.predicate = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/condition/DamageSourcePropertiesLootCondition;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/DamageSourcePropertiesLootCondition;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/condition/DamageSourcePropertiesLootCondition;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/loot/condition/DamageSourcePropertiesLootCondition;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/condition/DamageSourcePropertiesLootCondition;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/loot/condition/DamageSourcePropertiesLootCondition;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Optional<DamageSourcePredicate> predicate() {
/*    */     return this.predicate;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\condition\DamageSourcePropertiesLootCondition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */