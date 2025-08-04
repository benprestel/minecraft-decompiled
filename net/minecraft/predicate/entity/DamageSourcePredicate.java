/*    */ package net.minecraft.predicate.entity;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.entity.damage.DamageType;
/*    */ import net.minecraft.predicate.TagPredicate;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public final class DamageSourcePredicate extends Record {
/*    */   private final List<TagPredicate<DamageType>> tags;
/*    */   private final Optional<EntityPredicate> directEntity;
/*    */   private final Optional<EntityPredicate> sourceEntity;
/*    */   private final Optional<Boolean> isDirect;
/*    */   public static final Codec<DamageSourcePredicate> CODEC;
/*    */   
/*    */   static {
/* 20 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)TagPredicate.createCodec(RegistryKeys.DAMAGE_TYPE).listOf().optionalFieldOf("tags", List.of()).forGetter(DamageSourcePredicate::tags), (App)EntityPredicate.CODEC.optionalFieldOf("direct_entity").forGetter(DamageSourcePredicate::directEntity), (App)EntityPredicate.CODEC.optionalFieldOf("source_entity").forGetter(DamageSourcePredicate::sourceEntity), (App)Codec.BOOL.optionalFieldOf("is_direct").forGetter(DamageSourcePredicate::isDirect)).apply((Applicative)instance, DamageSourcePredicate::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean test(ServerPlayerEntity player, DamageSource damageSource) {
/* 30 */     return test(player.getWorld(), player.getPos(), damageSource);
/*    */   }
/*    */   
/*    */   public boolean test(ServerWorld world, Vec3d pos, DamageSource damageSource) {
/* 34 */     for (TagPredicate<DamageType> tagPredicate : this.tags) {
/* 35 */       if (!tagPredicate.test(damageSource.getTypeRegistryEntry())) {
/* 36 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 40 */     if (this.directEntity.isPresent() && !((EntityPredicate)this.directEntity.get()).test(world, pos, damageSource.getSource())) {
/* 41 */       return false;
/*    */     }
/* 43 */     if (this.sourceEntity.isPresent() && !((EntityPredicate)this.sourceEntity.get()).test(world, pos, damageSource.getAttacker()))
/* 44 */       return false; 
/* 45 */     return !(this.isDirect.isPresent() && ((Boolean)this.isDirect.get()).booleanValue() != damageSource.isDirect());
/*    */   }
/*    */   public DamageSourcePredicate(List<TagPredicate<DamageType>> tagPredicates, Optional<EntityPredicate> optional, Optional<EntityPredicate> optional2, Optional<Boolean> optional3) { this.tags = tagPredicates;
/*    */     this.directEntity = optional;
/*    */     this.sourceEntity = optional2;
/*    */     this.isDirect = optional3; }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/DamageSourcePredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/DamageSourcePredicate; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/DamageSourcePredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/entity/DamageSourcePredicate; }
/*    */   public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/DamageSourcePredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/entity/DamageSourcePredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object; }
/*    */   public List<TagPredicate<DamageType>> tags() { return this.tags; } public Optional<EntityPredicate> directEntity() { return this.directEntity; } public Optional<EntityPredicate> sourceEntity() { return this.sourceEntity; } public Optional<Boolean> isDirect() { return this.isDirect; } public static class Builder
/*    */   {
/* 56 */     private final ImmutableList.Builder<TagPredicate<DamageType>> tagPredicates = ImmutableList.builder(); private Optional<EntityPredicate> directEntity = Optional.empty(); public static Builder create() { return new Builder(); }
/*    */     
/*    */     private Optional<EntityPredicate> sourceEntity = Optional.empty(); private Optional<Boolean> isDirect = Optional.empty();
/*    */     public Builder tag(TagPredicate<DamageType> tagPredicate) {
/* 60 */       this.tagPredicates.add(tagPredicate);
/* 61 */       return this;
/*    */     }
/*    */     
/*    */     public Builder directEntity(EntityPredicate.Builder entity) {
/* 65 */       this.directEntity = Optional.of(entity.build());
/* 66 */       return this;
/*    */     }
/*    */     
/*    */     public Builder sourceEntity(EntityPredicate.Builder entity) {
/* 70 */       this.sourceEntity = Optional.of(entity.build());
/* 71 */       return this;
/*    */     }
/*    */     
/*    */     public Builder isDirect(boolean direct) {
/* 75 */       this.isDirect = Optional.of(Boolean.valueOf(direct));
/* 76 */       return this;
/*    */     }
/*    */     
/*    */     public DamageSourcePredicate build() {
/* 80 */       return new DamageSourcePredicate((List<TagPredicate<DamageType>>)this.tagPredicates.build(), this.directEntity, this.sourceEntity, this.isDirect);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\DamageSourcePredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */