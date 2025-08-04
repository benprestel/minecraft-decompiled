/*    */ package net.minecraft.predicate.entity;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.damage.DamageType;
/*    */ import net.minecraft.predicate.TagPredicate;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Builder
/*    */ {
/*    */   private final ImmutableList.Builder<TagPredicate<DamageType>> tagPredicates = ImmutableList.builder();
/*    */   private Optional<EntityPredicate> directEntity = Optional.empty();
/*    */   private Optional<EntityPredicate> sourceEntity = Optional.empty();
/*    */   private Optional<Boolean> isDirect = Optional.empty();
/*    */   
/*    */   public static Builder create() {
/* 56 */     return new Builder();
/*    */   }
/*    */   
/*    */   public Builder tag(TagPredicate<DamageType> tagPredicate) {
/* 60 */     this.tagPredicates.add(tagPredicate);
/* 61 */     return this;
/*    */   }
/*    */   
/*    */   public Builder directEntity(EntityPredicate.Builder entity) {
/* 65 */     this.directEntity = Optional.of(entity.build());
/* 66 */     return this;
/*    */   }
/*    */   
/*    */   public Builder sourceEntity(EntityPredicate.Builder entity) {
/* 70 */     this.sourceEntity = Optional.of(entity.build());
/* 71 */     return this;
/*    */   }
/*    */   
/*    */   public Builder isDirect(boolean direct) {
/* 75 */     this.isDirect = Optional.of(Boolean.valueOf(direct));
/* 76 */     return this;
/*    */   }
/*    */   
/*    */   public DamageSourcePredicate build() {
/* 80 */     return new DamageSourcePredicate((List<TagPredicate<DamageType>>)this.tagPredicates.build(), this.directEntity, this.sourceEntity, this.isDirect);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\DamageSourcePredicate$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */