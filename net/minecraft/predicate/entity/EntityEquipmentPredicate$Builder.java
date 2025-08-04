/*     */ package net.minecraft.predicate.entity;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.predicate.item.ItemPredicate;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Builder
/*     */ {
/*     */   private Optional<ItemPredicate> head = Optional.empty();
/*     */   private Optional<ItemPredicate> chest = Optional.empty();
/*     */   private Optional<ItemPredicate> legs = Optional.empty();
/*     */   private Optional<ItemPredicate> feet = Optional.empty();
/*     */   private Optional<ItemPredicate> body = Optional.empty();
/*     */   private Optional<ItemPredicate> mainhand = Optional.empty();
/*     */   private Optional<ItemPredicate> offhand = Optional.empty();
/*     */   
/*     */   public static Builder create() {
/*  92 */     return new Builder();
/*     */   }
/*     */   
/*     */   public Builder head(ItemPredicate.Builder item) {
/*  96 */     this.head = Optional.of(item.build());
/*  97 */     return this;
/*     */   }
/*     */   
/*     */   public Builder chest(ItemPredicate.Builder item) {
/* 101 */     this.chest = Optional.of(item.build());
/* 102 */     return this;
/*     */   }
/*     */   
/*     */   public Builder legs(ItemPredicate.Builder item) {
/* 106 */     this.legs = Optional.of(item.build());
/* 107 */     return this;
/*     */   }
/*     */   
/*     */   public Builder feet(ItemPredicate.Builder item) {
/* 111 */     this.feet = Optional.of(item.build());
/* 112 */     return this;
/*     */   }
/*     */   
/*     */   public Builder body(ItemPredicate.Builder item) {
/* 116 */     this.body = Optional.of(item.build());
/* 117 */     return this;
/*     */   }
/*     */   
/*     */   public Builder mainhand(ItemPredicate.Builder item) {
/* 121 */     this.mainhand = Optional.of(item.build());
/* 122 */     return this;
/*     */   }
/*     */   
/*     */   public Builder offhand(ItemPredicate.Builder item) {
/* 126 */     this.offhand = Optional.of(item.build());
/* 127 */     return this;
/*     */   }
/*     */   
/*     */   public EntityEquipmentPredicate build() {
/* 131 */     return new EntityEquipmentPredicate(this.head, this.chest, this.legs, this.feet, this.body, this.mainhand, this.offhand);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\EntityEquipmentPredicate$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */