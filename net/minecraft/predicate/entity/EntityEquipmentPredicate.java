/*     */ package net.minecraft.predicate.entity;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function7;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.entity.BannerPattern;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.predicate.component.ComponentsPredicate;
/*     */ import net.minecraft.predicate.item.ItemPredicate;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.village.raid.Raid;
/*     */ 
/*     */ public final class EntityEquipmentPredicate extends Record {
/*     */   private final Optional<ItemPredicate> head;
/*     */   private final Optional<ItemPredicate> chest;
/*     */   private final Optional<ItemPredicate> legs;
/*     */   private final Optional<ItemPredicate> feet;
/*     */   private final Optional<ItemPredicate> body;
/*     */   private final Optional<ItemPredicate> mainhand;
/*     */   private final Optional<ItemPredicate> offhand;
/*     */   public static final Codec<EntityEquipmentPredicate> CODEC;
/*     */   
/*     */   static {
/*  30 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)ItemPredicate.CODEC.optionalFieldOf("head").forGetter(EntityEquipmentPredicate::head), (App)ItemPredicate.CODEC.optionalFieldOf("chest").forGetter(EntityEquipmentPredicate::chest), (App)ItemPredicate.CODEC.optionalFieldOf("legs").forGetter(EntityEquipmentPredicate::legs), (App)ItemPredicate.CODEC.optionalFieldOf("feet").forGetter(EntityEquipmentPredicate::feet), (App)ItemPredicate.CODEC.optionalFieldOf("body").forGetter(EntityEquipmentPredicate::body), (App)ItemPredicate.CODEC.optionalFieldOf("mainhand").forGetter(EntityEquipmentPredicate::mainhand), (App)ItemPredicate.CODEC.optionalFieldOf("offhand").forGetter(EntityEquipmentPredicate::offhand)).apply((Applicative)instance, EntityEquipmentPredicate::new));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static EntityEquipmentPredicate ominousBannerOnHead(RegistryEntryLookup<Item> itemLookup, RegistryEntryLookup<BannerPattern> bannerPatternLookup) {
/*  43 */     return Builder.create()
/*  44 */       .head(
/*  45 */         ItemPredicate.Builder.create()
/*  46 */         .items(itemLookup, new ItemConvertible[] { (ItemConvertible)Items.WHITE_BANNER
/*  47 */           }).components(
/*     */ 
/*     */           
/*  50 */           ComponentsPredicate.Builder.create().exact(ComponentMapPredicate.ofFiltered(
/*  51 */               Raid.createOminousBanner(bannerPatternLookup).getComponents(), new ComponentType[] { DataComponentTypes.BANNER_PATTERNS, DataComponentTypes.ITEM_NAME
/*     */ 
/*     */               
/*  54 */               })).build()))
/*     */ 
/*     */       
/*  57 */       .build();
/*     */   }
/*     */   
/*     */   public boolean test(@Nullable Entity entity) { LivingEntity livingEntity;
/*  61 */     if (entity instanceof LivingEntity) { livingEntity = (LivingEntity)entity;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */        }
/*     */     
/*     */     else
/*     */     
/*     */     { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  78 */       return false; }  if (this.head.isPresent() && !((ItemPredicate)this.head.get()).test(livingEntity.getEquippedStack(EquipmentSlot.HEAD))) return false;  if (this.chest.isPresent() && !((ItemPredicate)this.chest.get()).test(livingEntity.getEquippedStack(EquipmentSlot.CHEST))) return false;  if (this.legs.isPresent() && !((ItemPredicate)this.legs.get()).test(livingEntity.getEquippedStack(EquipmentSlot.LEGS))) return false;  if (this.feet.isPresent() && !((ItemPredicate)this.feet.get()).test(livingEntity.getEquippedStack(EquipmentSlot.FEET)))
/*     */       return false;  if (this.body.isPresent() && !((ItemPredicate)this.body.get()).test(livingEntity.getEquippedStack(EquipmentSlot.BODY)))
/*     */       return false;  if (this.mainhand.isPresent() && !((ItemPredicate)this.mainhand.get()).test(livingEntity.getEquippedStack(EquipmentSlot.MAINHAND)))
/*     */       return false;  return !(this.offhand.isPresent() && !((ItemPredicate)this.offhand.get()).test(livingEntity.getEquippedStack(EquipmentSlot.OFFHAND))); }
/*     */   public EntityEquipmentPredicate(Optional<ItemPredicate> optional, Optional<ItemPredicate> optional2, Optional<ItemPredicate> optional3, Optional<ItemPredicate> optional4, Optional<ItemPredicate> optional5, Optional<ItemPredicate> optional6, Optional<ItemPredicate> optional7) { this.head = optional; this.chest = optional2; this.legs = optional3; this.feet = optional4; this.body = optional5; this.mainhand = optional6; this.offhand = optional7; }
/*     */   public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/EntityEquipmentPredicate;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/entity/EntityEquipmentPredicate; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/EntityEquipmentPredicate;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/entity/EntityEquipmentPredicate; }
/*     */   public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/EntityEquipmentPredicate;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/predicate/entity/EntityEquipmentPredicate;
/*     */     //   0	8	1	object	Ljava/lang/Object; }
/*     */   public Optional<ItemPredicate> head() { return this.head; }
/*     */   public Optional<ItemPredicate> chest() { return this.chest; }
/*     */   public Optional<ItemPredicate> legs() { return this.legs; }
/*     */   public Optional<ItemPredicate> feet() { return this.feet; }
/*     */   public Optional<ItemPredicate> body() { return this.body; } public Optional<ItemPredicate> mainhand() { return this.mainhand; } public Optional<ItemPredicate> offhand() { return this.offhand; } public static class Builder
/*     */   {
/*  92 */     private Optional<ItemPredicate> head = Optional.empty(); private Optional<ItemPredicate> chest = Optional.empty(); private Optional<ItemPredicate> legs = Optional.empty(); public static Builder create() { return new Builder(); }
/*     */     
/*     */     private Optional<ItemPredicate> feet = Optional.empty(); private Optional<ItemPredicate> body = Optional.empty(); private Optional<ItemPredicate> mainhand = Optional.empty(); private Optional<ItemPredicate> offhand = Optional.empty();
/*     */     public Builder head(ItemPredicate.Builder item) {
/*  96 */       this.head = Optional.of(item.build());
/*  97 */       return this;
/*     */     }
/*     */     
/*     */     public Builder chest(ItemPredicate.Builder item) {
/* 101 */       this.chest = Optional.of(item.build());
/* 102 */       return this;
/*     */     }
/*     */     
/*     */     public Builder legs(ItemPredicate.Builder item) {
/* 106 */       this.legs = Optional.of(item.build());
/* 107 */       return this;
/*     */     }
/*     */     
/*     */     public Builder feet(ItemPredicate.Builder item) {
/* 111 */       this.feet = Optional.of(item.build());
/* 112 */       return this;
/*     */     }
/*     */     
/*     */     public Builder body(ItemPredicate.Builder item) {
/* 116 */       this.body = Optional.of(item.build());
/* 117 */       return this;
/*     */     }
/*     */     
/*     */     public Builder mainhand(ItemPredicate.Builder item) {
/* 121 */       this.mainhand = Optional.of(item.build());
/* 122 */       return this;
/*     */     }
/*     */     
/*     */     public Builder offhand(ItemPredicate.Builder item) {
/* 126 */       this.offhand = Optional.of(item.build());
/* 127 */       return this;
/*     */     }
/*     */     
/*     */     public EntityEquipmentPredicate build() {
/* 131 */       return new EntityEquipmentPredicate(this.head, this.chest, this.legs, this.feet, this.body, this.mainhand, this.offhand);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\EntityEquipmentPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */