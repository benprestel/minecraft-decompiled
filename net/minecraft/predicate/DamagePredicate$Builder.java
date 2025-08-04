/*    */ package net.minecraft.predicate;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.predicate.entity.DamageSourcePredicate;
/*    */ import net.minecraft.predicate.entity.EntityPredicate;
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
/*    */ public class Builder
/*    */ {
/*    */   private NumberRange.DoubleRange dealt = NumberRange.DoubleRange.ANY;
/*    */   private NumberRange.DoubleRange taken = NumberRange.DoubleRange.ANY;
/*    */   private Optional<EntityPredicate> sourceEntity = Optional.empty();
/*    */   private Optional<Boolean> blocked = Optional.empty();
/*    */   private Optional<DamageSourcePredicate> type = Optional.empty();
/*    */   
/*    */   public static Builder create() {
/* 51 */     return new Builder();
/*    */   }
/*    */   
/*    */   public Builder dealt(NumberRange.DoubleRange dealt) {
/* 55 */     this.dealt = dealt;
/* 56 */     return this;
/*    */   }
/*    */   
/*    */   public Builder taken(NumberRange.DoubleRange taken) {
/* 60 */     this.taken = taken;
/* 61 */     return this;
/*    */   }
/*    */   
/*    */   public Builder sourceEntity(EntityPredicate sourceEntity) {
/* 65 */     this.sourceEntity = Optional.of(sourceEntity);
/* 66 */     return this;
/*    */   }
/*    */   
/*    */   public Builder blocked(Boolean blocked) {
/* 70 */     this.blocked = Optional.of(blocked);
/* 71 */     return this;
/*    */   }
/*    */   
/*    */   public Builder type(DamageSourcePredicate type) {
/* 75 */     this.type = Optional.of(type);
/* 76 */     return this;
/*    */   }
/*    */   
/*    */   public Builder type(DamageSourcePredicate.Builder builder) {
/* 80 */     this.type = Optional.of(builder.build());
/* 81 */     return this;
/*    */   }
/*    */   
/*    */   public DamagePredicate build() {
/* 85 */     return new DamagePredicate(this.dealt, this.taken, this.sourceEntity, this.blocked, this.type);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\DamagePredicate$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */