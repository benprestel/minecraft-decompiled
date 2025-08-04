/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.nbt.StringNbtReader;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class TrialSpawnerConfigInRegistryFix extends ChoiceFix {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   
/*     */   public TrialSpawnerConfigInRegistryFix(Schema outputSchema) {
/*  26 */     super(outputSchema, false, "TrialSpawnerConfigInRegistryFix", TypeReferences.BLOCK_ENTITY, "minecraft:trial_spawner");
/*     */   }
/*     */   
/*     */   public Dynamic<?> fix(Dynamic<NbtElement> nbt) {
/*  30 */     Optional<Dynamic<NbtElement>> optional = nbt.get("normal_config").result();
/*  31 */     if (optional.isEmpty()) {
/*  32 */       return nbt;
/*     */     }
/*  34 */     Optional<Dynamic<NbtElement>> optional2 = nbt.get("ominous_config").result();
/*  35 */     if (optional2.isEmpty()) {
/*  36 */       return nbt;
/*     */     }
/*  38 */     Identifier identifier = Replacements.REPLACEMENTS.get(Pair.of(optional.get(), optional2.get()));
/*     */     
/*  40 */     if (identifier == null)
/*  41 */       return nbt; 
/*  42 */     return nbt.set("normal_config", nbt.createString(identifier.withSuffixedPath("/normal").toString()))
/*  43 */       .set("ominous_config", nbt.createString(identifier.withSuffixedPath("/ominous").toString()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Typed<?> transform(Typed<?> inputTyped) {
/*  50 */     return inputTyped.update(DSL.remainderFinder(), dynamic -> {
/*     */           DynamicOps<?> dynamicOps = dynamic.getOps();
/*     */           Dynamic<?> dynamic2 = fix(dynamic.convert((DynamicOps)NbtOps.INSTANCE));
/*     */           return dynamic2.convert(dynamicOps);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final class Replacements
/*     */   {
/*     */     private static void register(Identifier id, String normal, String ominous) {
/*     */       try {
/*  65 */         NbtCompound nbtCompound = parse(normal);
/*  66 */         NbtCompound nbtCompound2 = parse(ominous);
/*  67 */         NbtCompound nbtCompound3 = nbtCompound.copy().copyFrom(nbtCompound2);
/*  68 */         NbtCompound nbtCompound4 = removeDefaults(nbtCompound3.copy());
/*  69 */         Dynamic<NbtElement> dynamic = toDynamic(nbtCompound);
/*  70 */         REPLACEMENTS.put(Pair.of(dynamic, toDynamic(nbtCompound2)), id);
/*  71 */         REPLACEMENTS.put(Pair.of(dynamic, toDynamic(nbtCompound3)), id);
/*  72 */         REPLACEMENTS.put(Pair.of(dynamic, toDynamic(nbtCompound4)), id);
/*  73 */       } catch (RuntimeException runtimeException) {
/*  74 */         throw new IllegalStateException("Failed to parse NBT for " + String.valueOf(id), runtimeException);
/*     */       } 
/*     */     }
/*     */     
/*     */     private static Dynamic<NbtElement> toDynamic(NbtCompound nbt) {
/*  79 */       return new Dynamic((DynamicOps)NbtOps.INSTANCE, nbt);
/*     */     }
/*     */     
/*     */     private static NbtCompound parse(String nbt) {
/*     */       try {
/*  84 */         return StringNbtReader.readCompound(nbt);
/*  85 */       } catch (CommandSyntaxException commandSyntaxException) {
/*  86 */         throw new IllegalArgumentException("Failed to parse Trial Spawner NBT config: " + nbt, commandSyntaxException);
/*     */       } 
/*     */     }
/*     */     
/*     */     private static NbtCompound removeDefaults(NbtCompound nbt) {
/*  91 */       if (nbt.getInt("spawn_range", 0) == 4) {
/*  92 */         nbt.remove("spawn_range");
/*     */       }
/*     */       
/*  95 */       if (nbt.getFloat("total_mobs", 0.0F) == 6.0F) {
/*  96 */         nbt.remove("total_mobs");
/*     */       }
/*     */       
/*  99 */       if (nbt.getFloat("simultaneous_mobs", 0.0F) == 2.0F) {
/* 100 */         nbt.remove("simultaneous_mobs");
/*     */       }
/*     */       
/* 103 */       if (nbt.getFloat("total_mobs_added_per_player", 0.0F) == 2.0F) {
/* 104 */         nbt.remove("total_mobs_added_per_player");
/*     */       }
/*     */       
/* 107 */       if (nbt.getFloat("simultaneous_mobs_added_per_player", 0.0F) == 1.0F) {
/* 108 */         nbt.remove("simultaneous_mobs_added_per_player");
/*     */       }
/*     */       
/* 111 */       if (nbt.getInt("ticks_between_spawn", 0) == 40) {
/* 112 */         nbt.remove("ticks_between_spawn");
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 189 */       return nbt;
/*     */     }
/*     */     
/*     */     public static final Map<Pair<Dynamic<NbtElement>, Dynamic<NbtElement>>, Identifier> REPLACEMENTS = new HashMap<>();
/*     */     
/*     */     static {
/*     */       register(Identifier.ofVanilla("trial_chamber/breeze"), "{simultaneous_mobs: 1.0f, simultaneous_mobs_added_per_player: 0.5f, spawn_potentials: [{data: {entity: {id: \"minecraft:breeze\"}}, weight: 1}], ticks_between_spawn: 20, total_mobs: 2.0f, total_mobs_added_per_player: 1.0f}", "{loot_tables_to_eject: [{data: \"minecraft:spawners/ominous/trial_chamber/key\", weight: 3}, {data: \"minecraft:spawners/ominous/trial_chamber/consumables\", weight: 7}], simultaneous_mobs: 2.0f, total_mobs: 4.0f}");
/*     */       register(Identifier.ofVanilla("trial_chamber/melee/husk"), "{simultaneous_mobs: 3.0f, simultaneous_mobs_added_per_player: 0.5f, spawn_potentials: [{data: {entity: {id: \"minecraft:husk\"}}, weight: 1}], ticks_between_spawn: 20}", "{loot_tables_to_eject: [{data: \"minecraft:spawners/ominous/trial_chamber/key\", weight: 3}, {data: \"minecraft:spawners/ominous/trial_chamber/consumables\", weight: 7}], spawn_potentials: [{data: {entity: {id: \"minecraft:husk\"}, equipment: {loot_table: \"minecraft:equipment/trial_chamber_melee\", slot_drop_chances: 0.0f}}, weight: 1}]}");
/*     */       register(Identifier.ofVanilla("trial_chamber/melee/spider"), "{simultaneous_mobs: 3.0f, simultaneous_mobs_added_per_player: 0.5f, spawn_potentials: [{data: {entity: {id: \"minecraft:spider\"}}, weight: 1}], ticks_between_spawn: 20}", "{loot_tables_to_eject: [{data: \"minecraft:spawners/ominous/trial_chamber/key\", weight: 3}, {data: \"minecraft:spawners/ominous/trial_chamber/consumables\", weight: 7}],simultaneous_mobs: 4.0f, total_mobs: 12.0f}");
/*     */       register(Identifier.ofVanilla("trial_chamber/melee/zombie"), "{simultaneous_mobs: 3.0f, simultaneous_mobs_added_per_player: 0.5f, spawn_potentials: [{data: {entity: {id: \"minecraft:zombie\"}}, weight: 1}], ticks_between_spawn: 20}", "{loot_tables_to_eject: [{data: \"minecraft:spawners/ominous/trial_chamber/key\", weight: 3}, {data: \"minecraft:spawners/ominous/trial_chamber/consumables\", weight: 7}],spawn_potentials: [{data: {entity: {id: \"minecraft:zombie\"}, equipment: {loot_table: \"minecraft:equipment/trial_chamber_melee\", slot_drop_chances: 0.0f}}, weight: 1}]}");
/*     */       register(Identifier.ofVanilla("trial_chamber/ranged/poison_skeleton"), "{simultaneous_mobs: 3.0f, simultaneous_mobs_added_per_player: 0.5f, spawn_potentials: [{data: {entity: {id: \"minecraft:bogged\"}}, weight: 1}], ticks_between_spawn: 20}", "{loot_tables_to_eject: [{data: \"minecraft:spawners/ominous/trial_chamber/key\", weight: 3}, {data: \"minecraft:spawners/ominous/trial_chamber/consumables\", weight: 7}],spawn_potentials: [{data: {entity: {id: \"minecraft:bogged\"}, equipment: {loot_table: \"minecraft:equipment/trial_chamber_ranged\", slot_drop_chances: 0.0f}}, weight: 1}]}");
/*     */       register(Identifier.ofVanilla("trial_chamber/ranged/skeleton"), "{simultaneous_mobs: 3.0f, simultaneous_mobs_added_per_player: 0.5f, spawn_potentials: [{data: {entity: {id: \"minecraft:skeleton\"}}, weight: 1}], ticks_between_spawn: 20}", "{loot_tables_to_eject: [{data: \"minecraft:spawners/ominous/trial_chamber/key\", weight: 3}, {data: \"minecraft:spawners/ominous/trial_chamber/consumables\", weight: 7}], spawn_potentials: [{data: {entity: {id: \"minecraft:skeleton\"}, equipment: {loot_table: \"minecraft:equipment/trial_chamber_ranged\", slot_drop_chances: 0.0f}}, weight: 1}]}");
/*     */       register(Identifier.ofVanilla("trial_chamber/ranged/stray"), "{simultaneous_mobs: 3.0f, simultaneous_mobs_added_per_player: 0.5f, spawn_potentials: [{data: {entity: {id: \"minecraft:stray\"}}, weight: 1}], ticks_between_spawn: 20}", "{loot_tables_to_eject: [{data: \"minecraft:spawners/ominous/trial_chamber/key\", weight: 3}, {data: \"minecraft:spawners/ominous/trial_chamber/consumables\", weight: 7}], spawn_potentials: [{data: {entity: {id: \"minecraft:stray\"}, equipment: {loot_table: \"minecraft:equipment/trial_chamber_ranged\", slot_drop_chances: 0.0f}}, weight: 1}]}");
/*     */       register(Identifier.ofVanilla("trial_chamber/slow_ranged/poison_skeleton"), "{simultaneous_mobs: 4.0f, simultaneous_mobs_added_per_player: 2.0f, spawn_potentials: [{data: {entity: {id: \"minecraft:bogged\"}}, weight: 1}], ticks_between_spawn: 160}", "{loot_tables_to_eject: [{data: \"minecraft:spawners/ominous/trial_chamber/key\", weight: 3}, {data: \"minecraft:spawners/ominous/trial_chamber/consumables\", weight: 7}], spawn_potentials: [{data: {entity: {id: \"minecraft:bogged\"}, equipment: {loot_table: \"minecraft:equipment/trial_chamber_ranged\", slot_drop_chances: 0.0f}}, weight: 1}]}");
/*     */       register(Identifier.ofVanilla("trial_chamber/slow_ranged/skeleton"), "{simultaneous_mobs: 4.0f, simultaneous_mobs_added_per_player: 2.0f, spawn_potentials: [{data: {entity: {id: \"minecraft:skeleton\"}}, weight: 1}], ticks_between_spawn: 160}", "{loot_tables_to_eject: [{data: \"minecraft:spawners/ominous/trial_chamber/key\", weight: 3}, {data: \"minecraft:spawners/ominous/trial_chamber/consumables\", weight: 7}], spawn_potentials: [{data: {entity: {id: \"minecraft:skeleton\"}, equipment: {loot_table: \"minecraft:equipment/trial_chamber_ranged\", slot_drop_chances: 0.0f}}, weight: 1}]}");
/*     */       register(Identifier.ofVanilla("trial_chamber/slow_ranged/stray"), "{simultaneous_mobs: 4.0f, simultaneous_mobs_added_per_player: 2.0f, spawn_potentials: [{data: {entity: {id: \"minecraft:stray\"}}, weight: 1}], ticks_between_spawn: 160}", "{loot_tables_to_eject: [{data: \"minecraft:spawners/ominous/trial_chamber/key\", weight: 3}, {data: \"minecraft:spawners/ominous/trial_chamber/consumables\", weight: 7}],spawn_potentials: [{data: {entity: {id: \"minecraft:stray\"}, equipment: {loot_table: \"minecraft:equipment/trial_chamber_ranged\", slot_drop_chances: 0.0f}}, weight: 1}]}");
/*     */       register(Identifier.ofVanilla("trial_chamber/small_melee/baby_zombie"), "{simultaneous_mobs: 2.0f, simultaneous_mobs_added_per_player: 0.5f, spawn_potentials: [{data: {entity: {IsBaby: 1b, id: \"minecraft:zombie\"}}, weight: 1}], ticks_between_spawn: 20}", "{loot_tables_to_eject: [{data: \"minecraft:spawners/ominous/trial_chamber/key\", weight: 3}, {data: \"minecraft:spawners/ominous/trial_chamber/consumables\", weight: 7}], spawn_potentials: [{data: {entity: {IsBaby: 1b, id: \"minecraft:zombie\"}, equipment: {loot_table: \"minecraft:equipment/trial_chamber_melee\", slot_drop_chances: 0.0f}}, weight: 1}]}");
/*     */       register(Identifier.ofVanilla("trial_chamber/small_melee/cave_spider"), "{simultaneous_mobs: 3.0f, simultaneous_mobs_added_per_player: 0.5f, spawn_potentials: [{data: {entity: {id: \"minecraft:cave_spider\"}}, weight: 1}], ticks_between_spawn: 20}", "{loot_tables_to_eject: [{data: \"minecraft:spawners/ominous/trial_chamber/key\", weight: 3}, {data: \"minecraft:spawners/ominous/trial_chamber/consumables\", weight: 7}], simultaneous_mobs: 4.0f, total_mobs: 12.0f}");
/*     */       register(Identifier.ofVanilla("trial_chamber/small_melee/silverfish"), "{simultaneous_mobs: 3.0f, simultaneous_mobs_added_per_player: 0.5f, spawn_potentials: [{data: {entity: {id: \"minecraft:silverfish\"}}, weight: 1}], ticks_between_spawn: 20}", "{loot_tables_to_eject: [{data: \"minecraft:spawners/ominous/trial_chamber/key\", weight: 3}, {data: \"minecraft:spawners/ominous/trial_chamber/consumables\", weight: 7}], simultaneous_mobs: 4.0f, total_mobs: 12.0f}");
/*     */       register(Identifier.ofVanilla("trial_chamber/small_melee/slime"), "{simultaneous_mobs: 3.0f, simultaneous_mobs_added_per_player: 0.5f, spawn_potentials: [{data: {entity: {Size: 1, id: \"minecraft:slime\"}}, weight: 3}, {data: {entity: {Size: 2, id: \"minecraft:slime\"}}, weight: 1}], ticks_between_spawn: 20}", "{loot_tables_to_eject: [{data: \"minecraft:spawners/ominous/trial_chamber/key\", weight: 3}, {data: \"minecraft:spawners/ominous/trial_chamber/consumables\", weight: 7}], simultaneous_mobs: 4.0f, total_mobs: 12.0f}");
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\TrialSpawnerConfigInRegistryFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */