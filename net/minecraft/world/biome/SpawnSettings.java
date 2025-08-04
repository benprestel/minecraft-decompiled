/*     */ package net.minecraft.world.biome;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.Keyable;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnGroup;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.collection.Pool;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class SpawnSettings {
/*  28 */   private static final Logger LOGGER = LogUtils.getLogger(); private static final float field_30983 = 0.1F; public static final Pool<SpawnEntry> EMPTY_ENTRY_POOL = Pool.empty(); public static final SpawnSettings INSTANCE = (new Builder()).build(); public static final MapCodec<SpawnSettings> CODEC; private final float creatureSpawnProbability; private final Map<SpawnGroup, Pool<SpawnEntry>> spawners; private final Map<EntityType<?>, SpawnDensity> spawnCosts; static { CODEC = RecordCodecBuilder.mapCodec(instance -> {
/*     */           Objects.requireNonNull(LOGGER);
/*     */           return (Function)instance.group((App)Codec.floatRange(0.0F, 0.9999999F).optionalFieldOf("creature_spawn_probability", Float.valueOf(0.1F)).forGetter(()), (App)Codec.simpleMap(SpawnGroup.CODEC, Pool.createCodec(SpawnEntry.CODEC).promotePartial(Util.addPrefix("Spawn data: ", LOGGER::error)), StringIdentifiable.toKeyable((StringIdentifiable[])SpawnGroup.values())).fieldOf("spawners").forGetter(()), (App)Codec.simpleMap(Registries.ENTITY_TYPE.getCodec(), SpawnDensity.CODEC, (Keyable)Registries.ENTITY_TYPE).fieldOf("spawn_costs").forGetter(())).apply((Applicative)instance, SpawnSettings::new);
/*     */         }); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   SpawnSettings(float creatureSpawnProbability, Map<SpawnGroup, Pool<SpawnEntry>> spawners, Map<EntityType<?>, SpawnDensity> spawnCosts) {
/*  50 */     this.creatureSpawnProbability = creatureSpawnProbability;
/*  51 */     this.spawners = (Map<SpawnGroup, Pool<SpawnEntry>>)ImmutableMap.copyOf(spawners);
/*  52 */     this.spawnCosts = (Map<EntityType<?>, SpawnDensity>)ImmutableMap.copyOf(spawnCosts);
/*     */   }
/*     */   
/*     */   public Pool<SpawnEntry> getSpawnEntries(SpawnGroup spawnGroup) {
/*  56 */     return this.spawners.getOrDefault(spawnGroup, EMPTY_ENTRY_POOL);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public SpawnDensity getSpawnDensity(EntityType<?> entityType) {
/*  61 */     return this.spawnCosts.get(entityType);
/*     */   }
/*     */   
/*     */   public float getCreatureSpawnProbability() {
/*  65 */     return this.creatureSpawnProbability;
/*     */   }
/*     */   
/*     */   public static class Builder {
/*  69 */     private final Map<SpawnGroup, Pool.Builder<SpawnSettings.SpawnEntry>> spawners = Util.mapEnum(SpawnGroup.class, group -> Pool.builder()); private final Map<EntityType<?>, SpawnSettings.SpawnDensity> spawnCosts = Maps.newLinkedHashMap(); private float creatureSpawnProbability = 0.1F;
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder spawn(SpawnGroup spawnGroup, int weight, SpawnSettings.SpawnEntry entry) {
/*  74 */       ((Pool.Builder)this.spawners.get(spawnGroup)).add(entry, weight);
/*  75 */       return this;
/*     */     }
/*     */     
/*     */     public Builder spawnCost(EntityType<?> entityType, double mass, double gravityLimit) {
/*  79 */       this.spawnCosts.put(entityType, new SpawnSettings.SpawnDensity(gravityLimit, mass));
/*  80 */       return this;
/*     */     }
/*     */     
/*     */     public Builder creatureSpawnProbability(float probability) {
/*  84 */       this.creatureSpawnProbability = probability;
/*  85 */       return this;
/*     */     }
/*     */     
/*     */     public SpawnSettings build() {
/*  89 */       return new SpawnSettings(this.creatureSpawnProbability, (Map<SpawnGroup, Pool<SpawnSettings.SpawnEntry>>)this.spawners
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  94 */           .entrySet().stream().collect(ImmutableMap.toImmutableMap(Map.Entry::getKey, spawner -> ((Pool.Builder)spawner.getValue()).build())), 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 138 */           (Map<EntityType<?>, SpawnSettings.SpawnDensity>)ImmutableMap.copyOf(this.spawnCosts)); } } public static final class SpawnDensity extends Record { private final double gravityLimit; private final double mass; public static final Codec<SpawnDensity> CODEC; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.DOUBLE.fieldOf("energy_budget").forGetter(()), (App)Codec.DOUBLE.fieldOf("charge").forGetter(())).apply((Applicative)instance, SpawnDensity::new)); } public SpawnDensity(double gravityLimit, double mass) { this.gravityLimit = gravityLimit; this.mass = mass; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/biome/SpawnSettings$SpawnDensity;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/SpawnSettings$SpawnDensity; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/biome/SpawnSettings$SpawnDensity;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/SpawnSettings$SpawnDensity; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/biome/SpawnSettings$SpawnDensity;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/biome/SpawnSettings$SpawnDensity;
/* 138 */       //   0	8	1	object	Ljava/lang/Object; } public double gravityLimit() { return this.gravityLimit; } public double mass() { return this.mass; } } public static final class SpawnEntry extends Record { public String toString() { return String.valueOf(EntityType.getId(this.type)) + "*(" + String.valueOf(EntityType.getId(this.type)) + "-" + this.minGroupSize + ")"; }
/*     */ 
/*     */     
/*     */     private final EntityType<?> type;
/*     */     private final int minGroupSize;
/*     */     private final int maxGroupSize;
/*     */     public static final MapCodec<SpawnEntry> CODEC;
/*     */     
/*     */     static {
/*     */       CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Registries.ENTITY_TYPE.getCodec().fieldOf("type").forGetter(()), (App)Codecs.POSITIVE_INT.fieldOf("minCount").forGetter(()), (App)Codecs.POSITIVE_INT.fieldOf("maxCount").forGetter(())).apply((Applicative)instance, SpawnEntry::new)).validate(spawnEntry -> (spawnEntry.minGroupSize > spawnEntry.maxGroupSize) ? DataResult.error(()) : DataResult.success(spawnEntry));
/*     */     }
/*     */     
/*     */     public SpawnEntry(EntityType<?> type, int i, int minGroupSize) {
/*     */       type = (type.getSpawnGroup() == SpawnGroup.MISC) ? EntityType.PIG : type;
/*     */       this.type = type;
/*     */       this.minGroupSize = i;
/*     */       this.maxGroupSize = minGroupSize;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/biome/SpawnSettings$SpawnEntry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/biome/SpawnSettings$SpawnEntry;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/biome/SpawnSettings$SpawnEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/biome/SpawnSettings$SpawnEntry;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public EntityType<?> type() {
/*     */       return this.type;
/*     */     }
/*     */     
/*     */     public int minGroupSize() {
/*     */       return this.minGroupSize;
/*     */     }
/*     */     
/*     */     public int maxGroupSize() {
/*     */       return this.maxGroupSize;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\SpawnSettings.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */