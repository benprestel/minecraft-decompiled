/*    */ package net.minecraft.predicate;public final class DamagePredicate extends Record { private final NumberRange.DoubleRange dealt; private final NumberRange.DoubleRange taken; private final Optional<EntityPredicate> sourceEntity; private final Optional<Boolean> blocked; private final Optional<DamageSourcePredicate> type; public static final Codec<DamagePredicate> CODEC;
/*    */   public Optional<DamageSourcePredicate> type() {
/*    */     return this.type;
/*    */   }
/*    */   
/*    */   public Optional<Boolean> blocked() {
/*    */     return this.blocked;
/*    */   }
/*    */   
/*    */   public Optional<EntityPredicate> sourceEntity() {
/*    */     return this.sourceEntity;
/*    */   }
/*    */   
/*    */   public NumberRange.DoubleRange taken() {
/*    */     return this.taken;
/*    */   }
/*    */   
/*    */   static {
/* 19 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)NumberRange.DoubleRange.CODEC.optionalFieldOf("dealt", NumberRange.DoubleRange.ANY).forGetter(DamagePredicate::dealt), (App)NumberRange.DoubleRange.CODEC.optionalFieldOf("taken", NumberRange.DoubleRange.ANY).forGetter(DamagePredicate::taken), (App)EntityPredicate.CODEC.optionalFieldOf("source_entity").forGetter(DamagePredicate::sourceEntity), (App)Codec.BOOL.optionalFieldOf("blocked").forGetter(DamagePredicate::blocked), (App)DamageSourcePredicate.CODEC.optionalFieldOf("type").forGetter(DamagePredicate::type)).apply((Applicative)instance, DamagePredicate::new));
/*    */   } public NumberRange.DoubleRange dealt() {
/*    */     return this.dealt;
/*    */   } public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/DamagePredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/DamagePredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   } public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/DamagePredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/DamagePredicate;
/*    */   } public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/DamagePredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/DamagePredicate;
/*    */   }
/*    */   public boolean test(ServerPlayerEntity player, DamageSource source, float dealt, float taken, boolean blocked) {
/* 30 */     if (!this.dealt.test(dealt))
/* 31 */       return false; 
/* 32 */     if (!this.taken.test(taken))
/* 33 */       return false; 
/* 34 */     if (this.sourceEntity.isPresent() && !((EntityPredicate)this.sourceEntity.get()).test(player, source.getAttacker())) {
/* 35 */       return false;
/*    */     }
/* 37 */     if (this.blocked.isPresent() && ((Boolean)this.blocked.get()).booleanValue() != blocked)
/* 38 */       return false; 
/* 39 */     return !(this.type.isPresent() && !((DamageSourcePredicate)this.type.get()).test(player, source));
/*    */   }
/*    */   public DamagePredicate(NumberRange.DoubleRange dealt, NumberRange.DoubleRange taken, Optional<EntityPredicate> optional, Optional<Boolean> optional2, Optional<DamageSourcePredicate> optional3) {
/*    */     this.dealt = dealt;
/*    */     this.taken = taken;
/*    */     this.sourceEntity = optional;
/*    */     this.blocked = optional2;
/*    */     this.type = optional3;
/*    */   }
/*    */   public static class Builder { private NumberRange.DoubleRange dealt = NumberRange.DoubleRange.ANY; private NumberRange.DoubleRange taken = NumberRange.DoubleRange.ANY; private Optional<EntityPredicate> sourceEntity = Optional.empty(); private Optional<Boolean> blocked = Optional.empty(); private Optional<DamageSourcePredicate> type = Optional.empty();
/*    */     
/*    */     public static Builder create() {
/* 51 */       return new Builder();
/*    */     }
/*    */     
/*    */     public Builder dealt(NumberRange.DoubleRange dealt) {
/* 55 */       this.dealt = dealt;
/* 56 */       return this;
/*    */     }
/*    */     
/*    */     public Builder taken(NumberRange.DoubleRange taken) {
/* 60 */       this.taken = taken;
/* 61 */       return this;
/*    */     }
/*    */     
/*    */     public Builder sourceEntity(EntityPredicate sourceEntity) {
/* 65 */       this.sourceEntity = Optional.of(sourceEntity);
/* 66 */       return this;
/*    */     }
/*    */     
/*    */     public Builder blocked(Boolean blocked) {
/* 70 */       this.blocked = Optional.of(blocked);
/* 71 */       return this;
/*    */     }
/*    */     
/*    */     public Builder type(DamageSourcePredicate type) {
/* 75 */       this.type = Optional.of(type);
/* 76 */       return this;
/*    */     }
/*    */     
/*    */     public Builder type(DamageSourcePredicate.Builder builder) {
/* 80 */       this.type = Optional.of(builder.build());
/* 81 */       return this;
/*    */     }
/*    */     
/*    */     public DamagePredicate build() {
/* 85 */       return new DamagePredicate(this.dealt, this.taken, this.sourceEntity, this.blocked, this.type);
/*    */     } }
/*    */    }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\DamagePredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */