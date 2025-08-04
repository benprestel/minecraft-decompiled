/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.DataFixUtils;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.Type;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import net.minecraft.datafixer.schema.Schema1451v6;
/*     */ import net.minecraft.util.Util;
/*     */ import org.apache.commons.lang3.StringUtils;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StatsCounterFix
/*     */   extends DataFix
/*     */ {
/*     */   private static final Set<String> SKIPPED_STATS = Set.of(new String[] { 
/*     */         "dummy", "trigger", "deathCount", "playerKillCount", "totalKillCount", "health", "food", "air", "armor", "xp", 
/*     */         "level", "killedByTeam.aqua", "killedByTeam.black", "killedByTeam.blue", "killedByTeam.dark_aqua", "killedByTeam.dark_blue", "killedByTeam.dark_gray", "killedByTeam.dark_green", "killedByTeam.dark_purple", "killedByTeam.dark_red", 
/*     */         "killedByTeam.gold", "killedByTeam.gray", "killedByTeam.green", "killedByTeam.light_purple", "killedByTeam.red", "killedByTeam.white", "killedByTeam.yellow", "teamkill.aqua", "teamkill.black", "teamkill.blue", 
/*     */         "teamkill.dark_aqua", "teamkill.dark_blue", "teamkill.dark_gray", "teamkill.dark_green", "teamkill.dark_purple", "teamkill.dark_red", "teamkill.gold", "teamkill.gray", "teamkill.green", "teamkill.light_purple", 
/*     */         "teamkill.red", "teamkill.white", "teamkill.yellow" });
/*     */   private static final Set<String> REMOVED_STATS = (Set<String>)ImmutableSet.builder().add("stat.craftItem.minecraft.spawn_egg").add("stat.useItem.minecraft.spawn_egg").add("stat.breakItem.minecraft.spawn_egg").add("stat.pickup.minecraft.spawn_egg").add("stat.drop.minecraft.spawn_egg").build();
/*     */   private static final Map<String, String> RENAMED_GENERAL_STATS = (Map<String, String>)ImmutableMap.builder().put("stat.leaveGame", "minecraft:leave_game").put("stat.playOneMinute", "minecraft:play_one_minute").put("stat.timeSinceDeath", "minecraft:time_since_death").put("stat.sneakTime", "minecraft:sneak_time").put("stat.walkOneCm", "minecraft:walk_one_cm").put("stat.crouchOneCm", "minecraft:crouch_one_cm").put("stat.sprintOneCm", "minecraft:sprint_one_cm").put("stat.swimOneCm", "minecraft:swim_one_cm").put("stat.fallOneCm", "minecraft:fall_one_cm").put("stat.climbOneCm", "minecraft:climb_one_cm").put("stat.flyOneCm", "minecraft:fly_one_cm").put("stat.diveOneCm", "minecraft:dive_one_cm").put("stat.minecartOneCm", "minecraft:minecart_one_cm").put("stat.boatOneCm", "minecraft:boat_one_cm").put("stat.pigOneCm", "minecraft:pig_one_cm").put("stat.horseOneCm", "minecraft:horse_one_cm").put("stat.aviateOneCm", "minecraft:aviate_one_cm").put("stat.jump", "minecraft:jump").put("stat.drop", "minecraft:drop").put("stat.damageDealt", "minecraft:damage_dealt").put("stat.damageTaken", "minecraft:damage_taken").put("stat.deaths", "minecraft:deaths").put("stat.mobKills", "minecraft:mob_kills").put("stat.animalsBred", "minecraft:animals_bred").put("stat.playerKills", "minecraft:player_kills").put("stat.fishCaught", "minecraft:fish_caught").put("stat.talkedToVillager", "minecraft:talked_to_villager").put("stat.tradedWithVillager", "minecraft:traded_with_villager").put("stat.cakeSlicesEaten", "minecraft:eat_cake_slice").put("stat.cauldronFilled", "minecraft:fill_cauldron").put("stat.cauldronUsed", "minecraft:use_cauldron").put("stat.armorCleaned", "minecraft:clean_armor").put("stat.bannerCleaned", "minecraft:clean_banner").put("stat.brewingstandInteraction", "minecraft:interact_with_brewingstand").put("stat.beaconInteraction", "minecraft:interact_with_beacon").put("stat.dropperInspected", "minecraft:inspect_dropper").put("stat.hopperInspected", "minecraft:inspect_hopper").put("stat.dispenserInspected", "minecraft:inspect_dispenser").put("stat.noteblockPlayed", "minecraft:play_noteblock").put("stat.noteblockTuned", "minecraft:tune_noteblock").put("stat.flowerPotted", "minecraft:pot_flower").put("stat.trappedChestTriggered", "minecraft:trigger_trapped_chest").put("stat.enderchestOpened", "minecraft:open_enderchest").put("stat.itemEnchanted", "minecraft:enchant_item").put("stat.recordPlayed", "minecraft:play_record").put("stat.furnaceInteraction", "minecraft:interact_with_furnace").put("stat.craftingTableInteraction", "minecraft:interact_with_crafting_table").put("stat.chestOpened", "minecraft:open_chest").put("stat.sleepInBed", "minecraft:sleep_in_bed").put("stat.shulkerBoxOpened", "minecraft:open_shulker_box").build();
/*     */   private static final String OLD_MINE_BLOCK_ID = "stat.mineBlock";
/*     */   private static final String NEW_MINE_BLOCK_ID = "minecraft:mined";
/*     */   private static final Map<String, String> RENAMED_ITEM_STATS = (Map<String, String>)ImmutableMap.builder().put("stat.craftItem", "minecraft:crafted").put("stat.useItem", "minecraft:used").put("stat.breakItem", "minecraft:broken").put("stat.pickup", "minecraft:picked_up").put("stat.drop", "minecraft:dropped").build();
/*     */   private static final Map<String, String> RENAMED_ENTITY_STATS = (Map<String, String>)ImmutableMap.builder().put("stat.entityKilledBy", "minecraft:killed_by").put("stat.killEntity", "minecraft:killed").build();
/*     */   private static final Map<String, String> RENAMED_ENTITIES = (Map<String, String>)ImmutableMap.builder().put("Bat", "minecraft:bat").put("Blaze", "minecraft:blaze").put("CaveSpider", "minecraft:cave_spider").put("Chicken", "minecraft:chicken").put("Cow", "minecraft:cow").put("Creeper", "minecraft:creeper").put("Donkey", "minecraft:donkey").put("ElderGuardian", "minecraft:elder_guardian").put("Enderman", "minecraft:enderman").put("Endermite", "minecraft:endermite").put("EvocationIllager", "minecraft:evocation_illager").put("Ghast", "minecraft:ghast").put("Guardian", "minecraft:guardian").put("Horse", "minecraft:horse").put("Husk", "minecraft:husk").put("Llama", "minecraft:llama").put("LavaSlime", "minecraft:magma_cube").put("MushroomCow", "minecraft:mooshroom").put("Mule", "minecraft:mule").put("Ozelot", "minecraft:ocelot").put("Parrot", "minecraft:parrot").put("Pig", "minecraft:pig").put("PolarBear", "minecraft:polar_bear").put("Rabbit", "minecraft:rabbit").put("Sheep", "minecraft:sheep").put("Shulker", "minecraft:shulker").put("Silverfish", "minecraft:silverfish").put("SkeletonHorse", "minecraft:skeleton_horse").put("Skeleton", "minecraft:skeleton").put("Slime", "minecraft:slime").put("Spider", "minecraft:spider").put("Squid", "minecraft:squid").put("Stray", "minecraft:stray").put("Vex", "minecraft:vex").put("Villager", "minecraft:villager").put("VindicationIllager", "minecraft:vindication_illager").put("Witch", "minecraft:witch").put("WitherSkeleton", "minecraft:wither_skeleton").put("Wolf", "minecraft:wolf").put("ZombieHorse", "minecraft:zombie_horse").put("PigZombie", "minecraft:zombie_pigman").put("ZombieVillager", "minecraft:zombie_villager").put("Zombie", "minecraft:zombie").build();
/*     */   private static final String CUSTOM = "minecraft:custom";
/*     */   
/*     */   public StatsCounterFix(Schema schema, boolean bl) {
/* 189 */     super(schema, bl);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static Stat rename(String old) {
/* 194 */     if (REMOVED_STATS.contains(old)) {
/* 195 */       return null;
/*     */     }
/* 197 */     String string = RENAMED_GENERAL_STATS.get(old);
/* 198 */     if (string != null) {
/* 199 */       return new Stat("minecraft:custom", string);
/*     */     }
/* 201 */     int i = StringUtils.ordinalIndexOf(old, ".", 2);
/* 202 */     if (i < 0) {
/* 203 */       return null;
/*     */     }
/* 205 */     String string2 = old.substring(0, i);
/* 206 */     if ("stat.mineBlock".equals(string2)) {
/* 207 */       String str = getBlock(old.substring(i + 1).replace('.', ':'));
/* 208 */       return new Stat("minecraft:mined", str);
/*     */     } 
/* 210 */     String string3 = RENAMED_ITEM_STATS.get(string2);
/* 211 */     if (string3 != null) {
/* 212 */       String str1 = old.substring(i + 1).replace('.', ':');
/* 213 */       String string5 = getItem(str1);
/* 214 */       String string6 = (string5 == null) ? str1 : string5;
/* 215 */       return new Stat(string3, string6);
/*     */     } 
/* 217 */     String string4 = RENAMED_ENTITY_STATS.get(string2);
/* 218 */     if (string4 != null) {
/* 219 */       String string5 = old.substring(i + 1).replace('.', ':');
/* 220 */       String string6 = RENAMED_ENTITIES.getOrDefault(string5, string5);
/* 221 */       return new Stat(string4, string6);
/*     */     } 
/* 223 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TypeRewriteRule makeRule() {
/* 234 */     return TypeRewriteRule.seq(makeFirstRoundRule(), makeSecondRoundRule());
/*     */   }
/*     */   
/*     */   private TypeRewriteRule makeFirstRoundRule() {
/* 238 */     Type<?> type = getInputSchema().getType(TypeReferences.STATS);
/* 239 */     Type<?> type2 = getOutputSchema().getType(TypeReferences.STATS);
/* 240 */     return fixTypeEverywhereTyped("StatsCounterFix", type, type2, statsTyped -> {
/*     */           Dynamic<?> dynamic = (Dynamic)statsTyped.get(DSL.remainderFinder());
/*     */           Map<Dynamic<?>, Dynamic<?>> map = Maps.newHashMap();
/*     */           Optional<? extends Map<? extends Dynamic<?>, ? extends Dynamic<?>>> optional = dynamic.getMapValues().result();
/*     */           if (optional.isPresent()) {
/*     */             for (Map.Entry<? extends Dynamic<?>, ? extends Dynamic<?>> entry : (Iterable<Map.Entry<? extends Dynamic<?>, ? extends Dynamic<?>>>)((Map)optional.get()).entrySet()) {
/*     */               if (((Dynamic)entry.getValue()).asNumber().result().isPresent()) {
/*     */                 String string = ((Dynamic)entry.getKey()).asString("");
/*     */                 Stat stat = rename(string);
/*     */                 if (stat != null) {
/*     */                   Dynamic<?> dynamic2 = dynamic.createString(stat.type());
/*     */                   Dynamic<?> dynamic3 = map.computeIfAbsent(dynamic2, ());
/*     */                   map.put(dynamic2, dynamic3.set(stat.typeKey(), entry.getValue()));
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           }
/*     */           return Util.readTyped(type, dynamic.emptyMap().set("stats", dynamic.createMap(map)));
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   private TypeRewriteRule makeSecondRoundRule() {
/* 263 */     Type<?> type = getInputSchema().getType(TypeReferences.OBJECTIVE);
/* 264 */     Type<?> type2 = getOutputSchema().getType(TypeReferences.OBJECTIVE);
/* 265 */     return fixTypeEverywhereTyped("ObjectiveStatFix", type, type2, objectiveTyped -> {
/*     */           Dynamic<?> dynamic = (Dynamic)objectiveTyped.get(DSL.remainderFinder());
/*     */           Dynamic<?> dynamic2 = dynamic.update("CriteriaName", ());
/*     */           return Util.readTyped(type, dynamic2);
/*     */         });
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
/*     */   @Nullable
/*     */   private static String getItem(String id) {
/* 283 */     return ItemInstanceTheFlatteningFix.getItem(id, 0);
/*     */   }
/*     */   
/*     */   private static String getBlock(String id) {
/* 287 */     return BlockStateFlattening.lookupBlock(id);
/*     */   }
/*     */   
/*     */   private static final class Stat extends Record {
/*     */     final String type;
/*     */     final String typeKey;
/*     */     
/*     */     Stat(String string, String string2) {
/*     */       this.type = string;
/*     */       this.typeKey = string2;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/datafixer/fix/StatsCounterFix$Stat;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/datafixer/fix/StatsCounterFix$Stat;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/datafixer/fix/StatsCounterFix$Stat;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/datafixer/fix/StatsCounterFix$Stat;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/datafixer/fix/StatsCounterFix$Stat;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/datafixer/fix/StatsCounterFix$Stat;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public String type() {
/*     */       return this.type;
/*     */     }
/*     */     
/*     */     public String typeKey() {
/*     */       return this.typeKey;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\StatsCounterFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */