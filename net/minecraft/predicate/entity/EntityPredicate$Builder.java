/*     */ package net.minecraft.predicate.entity;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.predicate.NbtPredicate;
/*     */ import net.minecraft.predicate.component.ComponentsPredicate;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */   private Optional<EntityTypePredicate> type = Optional.empty();
/*     */   private Optional<DistancePredicate> distance = Optional.empty();
/*     */   private Optional<MovementPredicate> movement = Optional.empty();
/*     */   private Optional<LocationPredicate> location = Optional.empty();
/*     */   private Optional<LocationPredicate> steppingOn = Optional.empty();
/*     */   private Optional<LocationPredicate> movementAffectedBy = Optional.empty();
/*     */   private Optional<EntityEffectPredicate> effects = Optional.empty();
/*     */   private Optional<NbtPredicate> nbt = Optional.empty();
/*     */   private Optional<EntityFlagsPredicate> flags = Optional.empty();
/*     */   private Optional<EntityEquipmentPredicate> equipment = Optional.empty();
/*     */   private Optional<EntitySubPredicate> typeSpecific = Optional.empty();
/*     */   private Optional<Integer> periodicTick = Optional.empty();
/*     */   private Optional<EntityPredicate> vehicle = Optional.empty();
/*     */   private Optional<EntityPredicate> passenger = Optional.empty();
/*     */   private Optional<EntityPredicate> targetedEntity = Optional.empty();
/*     */   private Optional<String> team = Optional.empty();
/*     */   private Optional<SlotsPredicate> slots = Optional.empty();
/*     */   private ComponentsPredicate components = ComponentsPredicate.EMPTY;
/*     */   
/*     */   public static Builder create() {
/* 201 */     return new Builder();
/*     */   }
/*     */   
/*     */   public Builder type(RegistryEntryLookup<EntityType<?>> entityTypeRegistry, EntityType<?> type) {
/* 205 */     this.type = Optional.of(EntityTypePredicate.create(entityTypeRegistry, type));
/* 206 */     return this;
/*     */   }
/*     */   
/*     */   public Builder type(RegistryEntryLookup<EntityType<?>> entityTypeRegistry, TagKey<EntityType<?>> tag) {
/* 210 */     this.type = Optional.of(EntityTypePredicate.create(entityTypeRegistry, tag));
/* 211 */     return this;
/*     */   }
/*     */   
/*     */   public Builder type(EntityTypePredicate type) {
/* 215 */     this.type = Optional.of(type);
/* 216 */     return this;
/*     */   }
/*     */   
/*     */   public Builder distance(DistancePredicate distance) {
/* 220 */     this.distance = Optional.of(distance);
/* 221 */     return this;
/*     */   }
/*     */   
/*     */   public Builder movement(MovementPredicate movement) {
/* 225 */     this.movement = Optional.of(movement);
/* 226 */     return this;
/*     */   }
/*     */   
/*     */   public Builder location(LocationPredicate.Builder location) {
/* 230 */     this.location = Optional.of(location.build());
/* 231 */     return this;
/*     */   }
/*     */   
/*     */   public Builder steppingOn(LocationPredicate.Builder steppingOn) {
/* 235 */     this.steppingOn = Optional.of(steppingOn.build());
/* 236 */     return this;
/*     */   }
/*     */   
/*     */   public Builder movementAffectedBy(LocationPredicate.Builder movementAffectedBy) {
/* 240 */     this.movementAffectedBy = Optional.of(movementAffectedBy.build());
/* 241 */     return this;
/*     */   }
/*     */   
/*     */   public Builder effects(EntityEffectPredicate.Builder effects) {
/* 245 */     this.effects = effects.build();
/* 246 */     return this;
/*     */   }
/*     */   
/*     */   public Builder nbt(NbtPredicate nbt) {
/* 250 */     this.nbt = Optional.of(nbt);
/* 251 */     return this;
/*     */   }
/*     */   
/*     */   public Builder flags(EntityFlagsPredicate.Builder flags) {
/* 255 */     this.flags = Optional.of(flags.build());
/* 256 */     return this;
/*     */   }
/*     */   
/*     */   public Builder equipment(EntityEquipmentPredicate.Builder equipment) {
/* 260 */     this.equipment = Optional.of(equipment.build());
/* 261 */     return this;
/*     */   }
/*     */   
/*     */   public Builder equipment(EntityEquipmentPredicate equipment) {
/* 265 */     this.equipment = Optional.of(equipment);
/* 266 */     return this;
/*     */   }
/*     */   
/*     */   public Builder typeSpecific(EntitySubPredicate typeSpecific) {
/* 270 */     this.typeSpecific = Optional.of(typeSpecific);
/* 271 */     return this;
/*     */   }
/*     */   
/*     */   public Builder periodicTick(int periodicTick) {
/* 275 */     this.periodicTick = Optional.of(Integer.valueOf(periodicTick));
/* 276 */     return this;
/*     */   }
/*     */   
/*     */   public Builder vehicle(Builder vehicle) {
/* 280 */     this.vehicle = Optional.of(vehicle.build());
/* 281 */     return this;
/*     */   }
/*     */   
/*     */   public Builder passenger(Builder passenger) {
/* 285 */     this.passenger = Optional.of(passenger.build());
/* 286 */     return this;
/*     */   }
/*     */   
/*     */   public Builder targetedEntity(Builder targetedEntity) {
/* 290 */     this.targetedEntity = Optional.of(targetedEntity.build());
/* 291 */     return this;
/*     */   }
/*     */   
/*     */   public Builder team(String team) {
/* 295 */     this.team = Optional.of(team);
/* 296 */     return this;
/*     */   }
/*     */   
/*     */   public Builder slots(SlotsPredicate slots) {
/* 300 */     this.slots = Optional.of(slots);
/* 301 */     return this;
/*     */   }
/*     */   
/*     */   public Builder components(ComponentsPredicate components) {
/* 305 */     this.components = components;
/* 306 */     return this;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EntityPredicate build() {
/* 338 */     return new EntityPredicate(this.type, this.distance, this.movement, new EntityPredicate.PositionalPredicates(this.location, this.steppingOn, this.movementAffectedBy), this.effects, this.nbt, this.flags, this.equipment, this.typeSpecific, this.periodicTick, this.vehicle, this.passenger, this.targetedEntity, this.team, this.slots, this.components);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\EntityPredicate$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */