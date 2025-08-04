/*     */ package net.minecraft.predicate.entity;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function16;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.loot.condition.EntityPropertiesLootCondition;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootContextTypes;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.predicate.NbtPredicate;
/*     */ import net.minecraft.predicate.component.ComponentsPredicate;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.scoreboard.Team;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class EntityPredicate extends Record {
/*     */   private final Optional<EntityTypePredicate> type;
/*     */   private final Optional<DistancePredicate> distance;
/*     */   private final Optional<MovementPredicate> movement;
/*     */   private final PositionalPredicates location;
/*     */   private final Optional<EntityEffectPredicate> effects;
/*     */   private final Optional<NbtPredicate> nbt;
/*     */   private final Optional<EntityFlagsPredicate> flags;
/*     */   private final Optional<EntityEquipmentPredicate> equipment;
/*     */   private final Optional<EntitySubPredicate> typeSpecific;
/*     */   private final Optional<Integer> periodicTick;
/*     */   private final Optional<EntityPredicate> vehicle;
/*     */   private final Optional<EntityPredicate> passenger;
/*     */   private final Optional<EntityPredicate> targetedEntity;
/*     */   private final Optional<String> team;
/*     */   private final Optional<SlotsPredicate> slots;
/*     */   private final ComponentsPredicate components;
/*  51 */   public static final Codec<EntityPredicate> CODEC = Codec.recursive("EntityPredicate", entityPredicateCodec -> RecordCodecBuilder.create(())); public static final Codec<LootContextPredicate> LOOT_CONTEXT_PREDICATE_CODEC = Codec.withAlternative(LootContextPredicate.CODEC, CODEC, EntityPredicate::asLootContextPredicate);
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
/*     */   public static LootContextPredicate contextPredicateFromEntityPredicate(Builder builder) {
/*  77 */     return asLootContextPredicate(builder.build());
/*     */   }
/*     */   
/*     */   public static Optional<LootContextPredicate> contextPredicateFromEntityPredicate(Optional<EntityPredicate> entityPredicate) {
/*  81 */     return entityPredicate.map(EntityPredicate::asLootContextPredicate);
/*     */   }
/*     */   
/*     */   public static List<LootContextPredicate> contextPredicateFromEntityPredicates(Builder... builders) {
/*  85 */     return Stream.<Builder>of(builders).map(EntityPredicate::contextPredicateFromEntityPredicate).toList();
/*     */   }
/*     */   
/*     */   public static LootContextPredicate asLootContextPredicate(EntityPredicate predicate) {
/*  89 */     LootCondition lootCondition = EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, predicate).build();
/*  90 */     return new LootContextPredicate(List.of(lootCondition));
/*     */   }
/*     */   
/*     */   public boolean test(ServerPlayerEntity player, @Nullable Entity entity) {
/*  94 */     return test(player.getWorld(), player.getPos(), entity);
/*     */   }
/*     */   
/*     */   public boolean test(ServerWorld world, @Nullable Vec3d pos, @Nullable Entity entity) {
/*  98 */     if (entity == null)
/*  99 */       return false; 
/* 100 */     if (this.type.isPresent() && !((EntityTypePredicate)this.type.get()).matches(entity.getType())) {
/* 101 */       return false;
/*     */     }
/* 103 */     if (pos == null) {
/* 104 */       if (this.distance.isPresent()) {
/* 105 */         return false;
/*     */       }
/* 107 */     } else if (this.distance.isPresent() && !((DistancePredicate)this.distance.get()).test(pos.x, pos.y, pos.z, entity.getX(), entity.getY(), entity.getZ())) {
/* 108 */       return false;
/*     */     } 
/*     */     
/* 111 */     if (this.movement.isPresent()) {
/* 112 */       Vec3d vec3d = entity.getMovement();
/* 113 */       Vec3d vec3d2 = vec3d.multiply(20.0D);
/* 114 */       if (!((MovementPredicate)this.movement.get()).test(vec3d2.x, vec3d2.y, vec3d2.z, entity.fallDistance)) {
/* 115 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 119 */     if (this.location.located.isPresent() && !((LocationPredicate)this.location.located.get()).test(world, entity.getX(), entity.getY(), entity.getZ())) {
/* 120 */       return false;
/*     */     }
/* 122 */     if (this.location.steppingOn.isPresent()) {
/* 123 */       Vec3d vec3d = Vec3d.ofCenter((Vec3i)entity.getSteppingPos());
/* 124 */       if (!entity.isOnGround() || !((LocationPredicate)this.location.steppingOn.get()).test(world, vec3d.getX(), vec3d.getY(), vec3d.getZ())) {
/* 125 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 129 */     if (this.location.affectsMovement.isPresent()) {
/* 130 */       Vec3d vec3d = Vec3d.ofCenter((Vec3i)entity.getVelocityAffectingPos());
/* 131 */       if (!((LocationPredicate)this.location.affectsMovement.get()).test(world, vec3d.getX(), vec3d.getY(), vec3d.getZ())) {
/* 132 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 136 */     if (this.effects.isPresent() && !((EntityEffectPredicate)this.effects.get()).test(entity))
/* 137 */       return false; 
/* 138 */     if (this.flags.isPresent() && !((EntityFlagsPredicate)this.flags.get()).test(entity))
/* 139 */       return false; 
/* 140 */     if (this.equipment.isPresent() && !((EntityEquipmentPredicate)this.equipment.get()).test(entity))
/* 141 */       return false; 
/* 142 */     if (this.typeSpecific.isPresent() && !((EntitySubPredicate)this.typeSpecific.get()).test(entity, world, pos))
/* 143 */       return false; 
/* 144 */     if (this.vehicle.isPresent() && !((EntityPredicate)this.vehicle.get()).test(world, pos, entity.getVehicle())) {
/* 145 */       return false;
/*     */     }
/* 147 */     if (this.passenger.isPresent() && entity.getPassengerList().stream().noneMatch(entityx -> ((EntityPredicate)this.passenger.get()).test(serverWorld, vec3d, entityx)))
/* 148 */       return false; 
/* 149 */     if (this.targetedEntity.isPresent() && !((EntityPredicate)this.targetedEntity.get()).test(world, pos, (entity instanceof MobEntity) ? (Entity)((MobEntity)entity).getTarget() : null))
/*     */     {
/* 151 */       return false; } 
/* 152 */     if (this.periodicTick.isPresent() && entity.age % ((Integer)this.periodicTick.get()).intValue() != 0) {
/* 153 */       return false;
/*     */     }
/* 155 */     if (this.team.isPresent()) {
/* 156 */       Team team = entity.getScoreboardTeam();
/* 157 */       if (team == null || !((String)this.team.get()).equals(team.getName())) {
/* 158 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 162 */     if (this.slots.isPresent() && !((SlotsPredicate)this.slots.get()).matches(entity)) {
/* 163 */       return false;
/*     */     }
/* 165 */     return !this.components.test((ComponentsAccess)entity) ? false : ((this.nbt.isEmpty() || ((NbtPredicate)this.nbt.get()).test(entity)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static LootContext createAdvancementEntityLootContext(ServerPlayerEntity player, Entity target) {
/* 176 */     LootWorldContext lootWorldContext = (new LootWorldContext.Builder(player.getWorld())).add(LootContextParameters.THIS_ENTITY, target).add(LootContextParameters.ORIGIN, player.getPos()).build(LootContextTypes.ADVANCEMENT_ENTITY);
/* 177 */     return (new LootContext.Builder(lootWorldContext)).build(Optional.empty());
/*     */   }
/*     */   public EntityPredicate(Optional<EntityTypePredicate> optional, Optional<DistancePredicate> optional2, Optional<MovementPredicate> optional3, PositionalPredicates positionalPredicates, Optional<EntityEffectPredicate> optional4, Optional<NbtPredicate> optional5, Optional<EntityFlagsPredicate> optional6, Optional<EntityEquipmentPredicate> optional7, Optional<EntitySubPredicate> optional8, Optional<Integer> optional9, Optional<EntityPredicate> optional10, Optional<EntityPredicate> optional11, Optional<EntityPredicate> optional12, Optional<String> optional13, Optional<SlotsPredicate> optional14, ComponentsPredicate componentsPredicate) { this.type = optional; this.distance = optional2; this.movement = optional3; this.location = positionalPredicates; this.effects = optional4; this.nbt = optional5; this.flags = optional6; this.equipment = optional7; this.typeSpecific = optional8; this.periodicTick = optional9; this.vehicle = optional10; this.passenger = optional11;
/*     */     this.targetedEntity = optional12;
/*     */     this.team = optional13;
/*     */     this.slots = optional14;
/*     */     this.components = componentsPredicate; }
/*     */   public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/EntityPredicate;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/entity/EntityPredicate; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/EntityPredicate;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/entity/EntityPredicate; }
/*     */   public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/EntityPredicate;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/predicate/entity/EntityPredicate;
/*     */     //   0	8	1	object	Ljava/lang/Object; }
/*     */   public Optional<EntityTypePredicate> type() { return this.type; }
/*     */   public Optional<DistancePredicate> distance() { return this.distance; }
/*     */   public Optional<MovementPredicate> movement() { return this.movement; }
/*     */   public PositionalPredicates location() { return this.location; }
/*     */   public Optional<EntityEffectPredicate> effects() { return this.effects; }
/*     */   public Optional<NbtPredicate> nbt() { return this.nbt; }
/*     */   public Optional<EntityFlagsPredicate> flags() { return this.flags; }
/*     */   public Optional<EntityEquipmentPredicate> equipment() { return this.equipment; }
/*     */   public Optional<EntitySubPredicate> typeSpecific() { return this.typeSpecific; }
/*     */   public Optional<Integer> periodicTick() { return this.periodicTick; }
/*     */   public Optional<EntityPredicate> vehicle() { return this.vehicle; }
/*     */   public Optional<EntityPredicate> passenger() { return this.passenger; }
/*     */   public Optional<EntityPredicate> targetedEntity() { return this.targetedEntity; } public Optional<String> team() { return this.team; } public Optional<SlotsPredicate> slots() { return this.slots; } public ComponentsPredicate components() { return this.components; } public static class Builder
/*     */   {
/* 201 */     private Optional<EntityTypePredicate> type = Optional.empty(); private Optional<DistancePredicate> distance = Optional.empty(); private Optional<MovementPredicate> movement = Optional.empty(); private Optional<LocationPredicate> location = Optional.empty(); private Optional<LocationPredicate> steppingOn = Optional.empty(); private Optional<LocationPredicate> movementAffectedBy = Optional.empty(); private Optional<EntityEffectPredicate> effects = Optional.empty(); private Optional<NbtPredicate> nbt = Optional.empty(); private Optional<EntityFlagsPredicate> flags = Optional.empty(); public static Builder create() { return new Builder(); }
/*     */     
/*     */     private Optional<EntityEquipmentPredicate> equipment = Optional.empty(); private Optional<EntitySubPredicate> typeSpecific = Optional.empty(); private Optional<Integer> periodicTick = Optional.empty(); private Optional<EntityPredicate> vehicle = Optional.empty(); private Optional<EntityPredicate> passenger = Optional.empty(); private Optional<EntityPredicate> targetedEntity = Optional.empty(); private Optional<String> team = Optional.empty(); private Optional<SlotsPredicate> slots = Optional.empty(); private ComponentsPredicate components = ComponentsPredicate.EMPTY;
/*     */     public Builder type(RegistryEntryLookup<EntityType<?>> entityTypeRegistry, EntityType<?> type) {
/* 205 */       this.type = Optional.of(EntityTypePredicate.create(entityTypeRegistry, type));
/* 206 */       return this;
/*     */     }
/*     */     
/*     */     public Builder type(RegistryEntryLookup<EntityType<?>> entityTypeRegistry, TagKey<EntityType<?>> tag) {
/* 210 */       this.type = Optional.of(EntityTypePredicate.create(entityTypeRegistry, tag));
/* 211 */       return this;
/*     */     }
/*     */     
/*     */     public Builder type(EntityTypePredicate type) {
/* 215 */       this.type = Optional.of(type);
/* 216 */       return this;
/*     */     }
/*     */     
/*     */     public Builder distance(DistancePredicate distance) {
/* 220 */       this.distance = Optional.of(distance);
/* 221 */       return this;
/*     */     }
/*     */     
/*     */     public Builder movement(MovementPredicate movement) {
/* 225 */       this.movement = Optional.of(movement);
/* 226 */       return this;
/*     */     }
/*     */     
/*     */     public Builder location(LocationPredicate.Builder location) {
/* 230 */       this.location = Optional.of(location.build());
/* 231 */       return this;
/*     */     }
/*     */     
/*     */     public Builder steppingOn(LocationPredicate.Builder steppingOn) {
/* 235 */       this.steppingOn = Optional.of(steppingOn.build());
/* 236 */       return this;
/*     */     }
/*     */     
/*     */     public Builder movementAffectedBy(LocationPredicate.Builder movementAffectedBy) {
/* 240 */       this.movementAffectedBy = Optional.of(movementAffectedBy.build());
/* 241 */       return this;
/*     */     }
/*     */     
/*     */     public Builder effects(EntityEffectPredicate.Builder effects) {
/* 245 */       this.effects = effects.build();
/* 246 */       return this;
/*     */     }
/*     */     
/*     */     public Builder nbt(NbtPredicate nbt) {
/* 250 */       this.nbt = Optional.of(nbt);
/* 251 */       return this;
/*     */     }
/*     */     
/*     */     public Builder flags(EntityFlagsPredicate.Builder flags) {
/* 255 */       this.flags = Optional.of(flags.build());
/* 256 */       return this;
/*     */     }
/*     */     
/*     */     public Builder equipment(EntityEquipmentPredicate.Builder equipment) {
/* 260 */       this.equipment = Optional.of(equipment.build());
/* 261 */       return this;
/*     */     }
/*     */     
/*     */     public Builder equipment(EntityEquipmentPredicate equipment) {
/* 265 */       this.equipment = Optional.of(equipment);
/* 266 */       return this;
/*     */     }
/*     */     
/*     */     public Builder typeSpecific(EntitySubPredicate typeSpecific) {
/* 270 */       this.typeSpecific = Optional.of(typeSpecific);
/* 271 */       return this;
/*     */     }
/*     */     
/*     */     public Builder periodicTick(int periodicTick) {
/* 275 */       this.periodicTick = Optional.of(Integer.valueOf(periodicTick));
/* 276 */       return this;
/*     */     }
/*     */     
/*     */     public Builder vehicle(Builder vehicle) {
/* 280 */       this.vehicle = Optional.of(vehicle.build());
/* 281 */       return this;
/*     */     }
/*     */     
/*     */     public Builder passenger(Builder passenger) {
/* 285 */       this.passenger = Optional.of(passenger.build());
/* 286 */       return this;
/*     */     }
/*     */     
/*     */     public Builder targetedEntity(Builder targetedEntity) {
/* 290 */       this.targetedEntity = Optional.of(targetedEntity.build());
/* 291 */       return this;
/*     */     }
/*     */     
/*     */     public Builder team(String team) {
/* 295 */       this.team = Optional.of(team);
/* 296 */       return this;
/*     */     }
/*     */     
/*     */     public Builder slots(SlotsPredicate slots) {
/* 300 */       this.slots = Optional.of(slots);
/* 301 */       return this;
/*     */     }
/*     */     
/*     */     public Builder components(ComponentsPredicate components) {
/* 305 */       this.components = components;
/* 306 */       return this;
/*     */     }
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
/*     */     public EntityPredicate build() {
/* 338 */       return new EntityPredicate(this.type, this.distance, this.movement, new EntityPredicate.PositionalPredicates(this.location, this.steppingOn, this.movementAffectedBy), this.effects, this.nbt, this.flags, this.equipment, this.typeSpecific, this.periodicTick, this.vehicle, this.passenger, this.targetedEntity, this.team, this.slots, this.components);
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class PositionalPredicates extends Record {
/*     */     final Optional<LocationPredicate> located;
/*     */     final Optional<LocationPredicate> steppingOn;
/*     */     final Optional<LocationPredicate> affectsMovement;
/*     */     public static final MapCodec<PositionalPredicates> CODEC;
/*     */     
/*     */     public PositionalPredicates(Optional<LocationPredicate> optional, Optional<LocationPredicate> optional2, Optional<LocationPredicate> optional3) {
/*     */       this.located = optional;
/*     */       this.steppingOn = optional2;
/*     */       this.affectsMovement = optional3;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/EntityPredicate$PositionalPredicates;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/entity/EntityPredicate$PositionalPredicates;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/EntityPredicate$PositionalPredicates;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/entity/EntityPredicate$PositionalPredicates;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/EntityPredicate$PositionalPredicates;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/predicate/entity/EntityPredicate$PositionalPredicates;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Optional<LocationPredicate> located() {
/*     */       return this.located;
/*     */     }
/*     */     
/*     */     public Optional<LocationPredicate> steppingOn() {
/*     */       return this.steppingOn;
/*     */     }
/*     */     
/*     */     public Optional<LocationPredicate> affectsMovement() {
/*     */       return this.affectsMovement;
/*     */     }
/*     */     
/*     */     static {
/*     */       CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)LocationPredicate.CODEC.optionalFieldOf("location").forGetter(PositionalPredicates::located), (App)LocationPredicate.CODEC.optionalFieldOf("stepping_on").forGetter(PositionalPredicates::steppingOn), (App)LocationPredicate.CODEC.optionalFieldOf("movement_affected_by").forGetter(PositionalPredicates::affectsMovement)).apply((Applicative)instance, PositionalPredicates::new));
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\EntityPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */