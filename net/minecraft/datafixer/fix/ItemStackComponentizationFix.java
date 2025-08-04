/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.google.common.base.Splitter;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.DataFixUtils;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.MapLike;
/*     */ import com.mojang.serialization.OptionalDynamic;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.UnaryOperator;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.datafixer.FixUtil;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*     */ import net.minecraft.util.math.MathHelper;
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
/*     */ public class ItemStackComponentizationFix
/*     */   extends DataFix
/*     */ {
/*     */   private static final int HIDE_ENCHANTMENTS_FLAG = 1;
/*     */   private static final int HIDE_MODIFIERS_FLAG = 2;
/*     */   private static final int HIDE_UNBREAKABLE_FLAG = 4;
/*     */   private static final int HIDE_CAN_DESTROY_FLAG = 8;
/*     */   private static final int HIDE_CAN_PLACE_FLAG = 16;
/*     */   private static final int HIDE_ADDITIONAL_FLAG = 32;
/*     */   private static final int HIDE_DYED_FLAG = 64;
/*     */   private static final int HIDE_UPGRADE_FLAG = 128;
/*     */   private static final Set<String> POTION_ITEM_IDS = Set.of("minecraft:potion", "minecraft:splash_potion", "minecraft:lingering_potion", "minecraft:tipped_arrow");
/*     */   private static final Set<String> ENTITY_BUCKET_ITEM_IDS = Set.of("minecraft:pufferfish_bucket", "minecraft:salmon_bucket", "minecraft:cod_bucket", "minecraft:tropical_fish_bucket", "minecraft:axolotl_bucket", "minecraft:tadpole_bucket");
/*     */   private static final List<String> RELEVANT_ENTITY_NBT_KEYS = List.of("NoAI", "Silent", "NoGravity", "Glowing", "Invulnerable", "Health", "Age", "Variant", "HuntingCooldown", "BucketVariantTag");
/*     */   private static final Set<String> BOOLEAN_BLOCK_STATE_PROPERTIES = Set.of(new String[] { 
/*     */         "attached", "bottom", "conditional", "disarmed", "drag", "enabled", "extended", "eye", "falling", "hanging", 
/*     */         "has_bottle_0", "has_bottle_1", "has_bottle_2", "has_record", "has_book", "inverted", "in_wall", "lit", "locked", "occupied", 
/*     */         "open", "persistent", "powered", "short", "signal_fire", "snowy", "triggered", "unstable", "waterlogged", "berries", 
/*     */         "bloom", "shrieking", "can_summon", "up", "down", "north", "east", "south", "west", "slot_0_occupied", 
/*     */         "slot_1_occupied", "slot_2_occupied", "slot_3_occupied", "slot_4_occupied", "slot_5_occupied", "cracked", "crafting" });
/*     */   private static final Splitter COMMA_SPLITTER = Splitter.on(',');
/*     */   
/*     */   public ItemStackComponentizationFix(Schema outputSchema) {
/* 102 */     super(outputSchema, true);
/*     */   }
/*     */   
/*     */   private static void fixStack(StackData data, Dynamic<?> dynamic) {
/* 106 */     int i = data.getAndRemove("HideFlags").asInt(0);
/* 107 */     data.moveToComponent("Damage", "minecraft:damage", dynamic.createInt(0));
/* 108 */     data.moveToComponent("RepairCost", "minecraft:repair_cost", dynamic.createInt(0));
/* 109 */     data.moveToComponent("CustomModelData", "minecraft:custom_model_data");
/* 110 */     data.getAndRemove("BlockStateTag").result()
/*     */       
/* 112 */       .ifPresent(blockStateTagDynamic -> stackData.setComponent("minecraft:block_state", fixBlockStateTag(blockStateTagDynamic)));
/* 113 */     data.moveToComponent("EntityTag", "minecraft:entity_data");
/* 114 */     data.applyFixer("BlockEntityTag", false, blockEntityTagDynamic -> {
/*     */           String string = IdentifierNormalizingSchema.normalize(blockEntityTagDynamic.get("id").asString(""));
/*     */           blockEntityTagDynamic = fixBlockEntityData(stackData, blockEntityTagDynamic, string);
/*     */           Dynamic<?> dynamic = blockEntityTagDynamic.remove("id");
/*     */           return dynamic.equals(blockEntityTagDynamic.emptyMap()) ? dynamic : blockEntityTagDynamic;
/*     */         });
/* 120 */     data.moveToComponent("BlockEntityTag", "minecraft:block_entity_data");
/* 121 */     if (data.getAndRemove("Unbreakable").asBoolean(false)) {
/* 122 */       Dynamic<?> dynamic2 = dynamic.emptyMap();
/* 123 */       if ((i & 0x4) != 0) {
/* 124 */         dynamic2 = dynamic2.set("show_in_tooltip", dynamic.createBoolean(false));
/*     */       }
/*     */       
/* 127 */       data.setComponent("minecraft:unbreakable", dynamic2);
/*     */     } 
/*     */     
/* 130 */     fixEnchantments(data, dynamic, "Enchantments", "minecraft:enchantments", ((i & 0x1) != 0));
/* 131 */     if (data.itemEquals("minecraft:enchanted_book")) {
/* 132 */       fixEnchantments(data, dynamic, "StoredEnchantments", "minecraft:stored_enchantments", ((i & 0x20) != 0));
/*     */     }
/*     */     
/* 135 */     data.applyFixer("display", false, displayDynamic -> fixDisplay(stackData, displayDynamic, i));
/* 136 */     fixAdventureModePredicates(data, dynamic, i);
/* 137 */     fixAttributeModifiers(data, dynamic, i);
/* 138 */     Optional<? extends Dynamic<?>> optional = data.getAndRemove("Trim").result();
/* 139 */     if (optional.isPresent()) {
/* 140 */       Dynamic<?> dynamic3 = optional.get();
/* 141 */       if ((i & 0x80) != 0) {
/* 142 */         dynamic3 = dynamic3.set("show_in_tooltip", dynamic3.createBoolean(false));
/*     */       }
/*     */       
/* 145 */       data.setComponent("minecraft:trim", dynamic3);
/*     */     } 
/*     */     
/* 148 */     if ((i & 0x20) != 0) {
/* 149 */       data.setComponent("minecraft:hide_additional_tooltip", dynamic.emptyMap());
/*     */     }
/*     */     
/* 152 */     if (data.itemEquals("minecraft:crossbow")) {
/* 153 */       data.getAndRemove("Charged");
/* 154 */       data.moveToComponent("ChargedProjectiles", "minecraft:charged_projectiles", dynamic.createList(Stream.empty()));
/*     */     } 
/*     */     
/* 157 */     if (data.itemEquals("minecraft:bundle")) {
/* 158 */       data.moveToComponent("Items", "minecraft:bundle_contents", dynamic.createList(Stream.empty()));
/*     */     }
/*     */     
/* 161 */     if (data.itemEquals("minecraft:filled_map")) {
/* 162 */       data.moveToComponent("map", "minecraft:map_id");
/*     */ 
/*     */ 
/*     */       
/* 166 */       Map<? extends Dynamic<?>, ? extends Dynamic<?>> map = (Map<? extends Dynamic<?>, ? extends Dynamic<?>>)data.getAndRemove("Decorations").asStream().map(ItemStackComponentizationFix::fixMapDecorations).collect(Collectors.toMap(Pair::getFirst, Pair::getSecond, (dynamic, dynamic2) -> dynamic));
/* 167 */       if (!map.isEmpty()) {
/* 168 */         data.setComponent("minecraft:map_decorations", dynamic.createMap(map));
/*     */       }
/*     */     } 
/*     */     
/* 172 */     if (data.itemMatches(POTION_ITEM_IDS)) {
/* 173 */       fixPotionContents(data, dynamic);
/*     */     }
/*     */     
/* 176 */     if (data.itemEquals("minecraft:writable_book")) {
/* 177 */       fixWritableBookContent(data, dynamic);
/*     */     }
/*     */     
/* 180 */     if (data.itemEquals("minecraft:written_book")) {
/* 181 */       fixWrittenBookContent(data, dynamic);
/*     */     }
/*     */     
/* 184 */     if (data.itemEquals("minecraft:suspicious_stew")) {
/* 185 */       data.moveToComponent("effects", "minecraft:suspicious_stew_effects");
/*     */     }
/*     */     
/* 188 */     if (data.itemEquals("minecraft:debug_stick")) {
/* 189 */       data.moveToComponent("DebugProperty", "minecraft:debug_stick_state");
/*     */     }
/*     */     
/* 192 */     if (data.itemMatches(ENTITY_BUCKET_ITEM_IDS)) {
/* 193 */       fixBucketEntityData(data, dynamic);
/*     */     }
/*     */     
/* 196 */     if (data.itemEquals("minecraft:goat_horn")) {
/* 197 */       data.moveToComponent("instrument", "minecraft:instrument");
/*     */     }
/*     */     
/* 200 */     if (data.itemEquals("minecraft:knowledge_book")) {
/* 201 */       data.moveToComponent("Recipes", "minecraft:recipes");
/*     */     }
/*     */     
/* 204 */     if (data.itemEquals("minecraft:compass")) {
/* 205 */       fixLodestoneTarget(data, dynamic);
/*     */     }
/*     */     
/* 208 */     if (data.itemEquals("minecraft:firework_rocket")) {
/* 209 */       fixFireworks(data);
/*     */     }
/*     */     
/* 212 */     if (data.itemEquals("minecraft:firework_star")) {
/* 213 */       fixExplosion(data);
/*     */     }
/*     */     
/* 216 */     if (data.itemEquals("minecraft:player_head")) {
/* 217 */       data.getAndRemove("SkullOwner").result().ifPresent(skullOwnerDynamic -> stackData.setComponent("minecraft:profile", createProfileDynamic(skullOwnerDynamic)));
/*     */     }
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
/*     */   private static Dynamic<?> fixBlockStateTag(Dynamic<?> dynamic) {
/* 234 */     Objects.requireNonNull(dynamic); return (Dynamic)DataFixUtils.orElse(dynamic.asMapOpt().result().map(stream -> (Map)stream.collect(Collectors.toMap(Pair::getFirst, ()))).map(dynamic::createMap), dynamic);
/*     */   }
/*     */   
/*     */   private static Dynamic<?> fixDisplay(StackData data, Dynamic<?> dynamic, int hideFlags) {
/* 238 */     data.setComponent("minecraft:custom_name", dynamic.get("Name"));
/* 239 */     data.setComponent("minecraft:lore", dynamic.get("Lore"));
/* 240 */     Optional<Integer> optional = dynamic.get("color").asNumber().result().map(Number::intValue);
/* 241 */     boolean bl = ((hideFlags & 0x40) != 0);
/* 242 */     if (optional.isPresent() || bl) {
/* 243 */       Dynamic<?> dynamic2 = dynamic.emptyMap().set("rgb", dynamic.createInt(((Integer)optional.orElse(Integer.valueOf(10511680))).intValue()));
/* 244 */       if (bl) {
/* 245 */         dynamic2 = dynamic2.set("show_in_tooltip", dynamic.createBoolean(false));
/*     */       }
/*     */       
/* 248 */       data.setComponent("minecraft:dyed_color", dynamic2);
/*     */     } 
/*     */     
/* 251 */     Optional<String> optional2 = dynamic.get("LocName").asString().result();
/* 252 */     if (optional2.isPresent()) {
/* 253 */       data.setComponent("minecraft:item_name", TextFixes.translate(dynamic.getOps(), optional2.get()));
/*     */     }
/*     */     
/* 256 */     if (data.itemEquals("minecraft:filled_map")) {
/* 257 */       data.setComponent("minecraft:map_color", dynamic.get("MapColor"));
/* 258 */       dynamic = dynamic.remove("MapColor");
/*     */     } 
/*     */     
/* 261 */     return dynamic.remove("Name").remove("Lore").remove("color").remove("LocName"); } private static <T> Dynamic<T> fixBlockEntityData(StackData data, Dynamic<T> dynamic, String blockEntityId) {
/*     */     Optional<Dynamic<T>> optional1;
/*     */     Optional<Number> optional2;
/*     */     List<Dynamic<T>> list;
/* 265 */     data.setComponent("minecraft:lock", dynamic.get("Lock"));
/* 266 */     dynamic = dynamic.remove("Lock");
/* 267 */     Optional<Dynamic<T>> optional = dynamic.get("LootTable").result();
/* 268 */     if (optional.isPresent()) {
/* 269 */       Dynamic<T> dynamic2 = dynamic.emptyMap().set("loot_table", optional.get());
/* 270 */       long l = dynamic.get("LootTableSeed").asLong(0L);
/* 271 */       if (l != 0L) {
/* 272 */         dynamic2 = dynamic2.set("seed", dynamic.createLong(l));
/*     */       }
/*     */       
/* 275 */       data.setComponent("minecraft:container_loot", dynamic2);
/* 276 */       dynamic = dynamic.remove("LootTable").remove("LootTableSeed");
/*     */     } 
/* 278 */     switch (blockEntityId) {
/*     */       case "minecraft:skull":
/* 280 */         data.setComponent("minecraft:note_block_sound", dynamic.get("note_block_sound"));
/*     */ 
/*     */       
/*     */       case "minecraft:decorated_pot":
/* 284 */         data.setComponent("minecraft:pot_decorations", dynamic.get("sherds"));
/* 285 */         optional1 = dynamic.get("item").result();
/* 286 */         if (optional1.isPresent())
/*     */         {
/* 288 */           data.setComponent("minecraft:container", dynamic.createList(Stream.of(dynamic.emptyMap().set("slot", dynamic.createInt(0)).set("item", optional1.get()))));
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       case "minecraft:banner":
/* 295 */         data.setComponent("minecraft:banner_patterns", dynamic.get("patterns"));
/* 296 */         optional2 = dynamic.get("Base").asNumber().result();
/* 297 */         if (optional2.isPresent())
/* 298 */           data.setComponent("minecraft:base_color", dynamic.createString(FixUtil.getColorName(((Number)optional2.get()).intValue()))); 
/*     */       case "minecraft:shulker_box": case "minecraft:chest": case "minecraft:trapped_chest": case "minecraft:furnace": case "minecraft:ender_chest": case "minecraft:dispenser": case "minecraft:dropper": case "minecraft:brewing_stand": case "minecraft:hopper": case "minecraft:barrel": case "minecraft:smoker":
/*     */       case "minecraft:blast_furnace":
/*     */       case "minecraft:campfire":
/*     */       case "minecraft:chiseled_bookshelf":
/*     */       case "minecraft:crafter":
/* 304 */         list = dynamic.get("Items").asList(itemsDynamic -> itemsDynamic.emptyMap().set("slot", itemsDynamic.createInt(itemsDynamic.get("Slot").asByte((byte)0) & 0xFF)).set("item", itemsDynamic.remove("Slot")));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 310 */         if (!list.isEmpty()) {
/* 311 */           data.setComponent("minecraft:container", dynamic.createList(list.stream()));
/*     */         }
/*     */ 
/*     */ 
/*     */       
/*     */       case "minecraft:beehive":
/* 317 */         data.setComponent("minecraft:bees", dynamic.get("bees"));
/*     */     } 
/*     */     
/* 320 */     return dynamic;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void fixEnchantments(StackData data, Dynamic<?> dynamic, String nbtKey, String componentId, boolean hideInTooltip) {
/* 325 */     OptionalDynamic<?> optionalDynamic = data.getAndRemove(nbtKey);
/*     */ 
/*     */ 
/*     */     
/* 329 */     List<Pair<String, Integer>> list = optionalDynamic.asList(Function.identity()).stream().flatMap(enchantmentsDynamic -> getEnchantmentAndLevelPair(enchantmentsDynamic).stream()).toList();
/* 330 */     if (!list.isEmpty() || hideInTooltip) {
/* 331 */       Dynamic<?> dynamic2 = dynamic.emptyMap();
/* 332 */       Dynamic<?> dynamic3 = dynamic.emptyMap();
/*     */       
/* 334 */       for (Pair<String, Integer> pair : list) {
/* 335 */         dynamic3 = dynamic3.set((String)pair.getFirst(), dynamic.createInt(((Integer)pair.getSecond()).intValue()));
/*     */       }
/*     */       
/* 338 */       dynamic2 = dynamic2.set("levels", dynamic3);
/* 339 */       if (hideInTooltip) {
/* 340 */         dynamic2 = dynamic2.set("show_in_tooltip", dynamic.createBoolean(false));
/*     */       }
/*     */       
/* 343 */       data.setComponent(componentId, dynamic2);
/*     */     } 
/*     */     
/* 346 */     if (optionalDynamic.result().isPresent() && list.isEmpty()) {
/* 347 */       data.setComponent("minecraft:enchantment_glint_override", dynamic.createBoolean(true));
/*     */     }
/*     */   }
/*     */   
/*     */   private static Optional<Pair<String, Integer>> getEnchantmentAndLevelPair(Dynamic<?> dynamic) {
/* 352 */     return dynamic.get("id").asString().apply2stable((enchantmentId, level) -> Pair.of(enchantmentId, Integer.valueOf(MathHelper.clamp(level.intValue(), 0, 255))), dynamic
/*     */ 
/*     */         
/* 355 */         .get("lvl").asNumber())
/*     */       
/* 357 */       .result();
/*     */   }
/*     */   
/*     */   private static void fixAdventureModePredicates(StackData data, Dynamic<?> dynamic, int hideFlags) {
/* 361 */     fixBlockPredicateList(data, dynamic, "CanDestroy", "minecraft:can_break", ((hideFlags & 0x8) != 0));
/* 362 */     fixBlockPredicateList(data, dynamic, "CanPlaceOn", "minecraft:can_place_on", ((hideFlags & 0x10) != 0));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void fixBlockPredicateList(StackData data, Dynamic<?> dynamic, String nbtKey, String componentId, boolean hideInTooltip) {
/* 368 */     Optional<? extends Dynamic<?>> optional = data.getAndRemove(nbtKey).result();
/* 369 */     if (optional.isEmpty()) {
/*     */       return;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 377 */     Dynamic<?> dynamic2 = dynamic.emptyMap().set("predicates", dynamic.createList(((Dynamic)optional.get()).asStream().map(predicatesDynamic -> (Dynamic)DataFixUtils.orElse(predicatesDynamic.asString().map(()).result(), predicatesDynamic))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 383 */     if (hideInTooltip) {
/* 384 */       dynamic2 = dynamic2.set("show_in_tooltip", dynamic.createBoolean(false));
/*     */     }
/*     */     
/* 387 */     data.setComponent(componentId, dynamic2);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Dynamic<?> createBlockPredicateListDynamic(Dynamic<?> dynamic, String listAsString) {
/* 392 */     int i = listAsString.indexOf('[');
/* 393 */     int j = listAsString.indexOf('{');
/* 394 */     int k = listAsString.length();
/* 395 */     if (i != -1) {
/* 396 */       k = i;
/*     */     }
/*     */     
/* 399 */     if (j != -1) {
/* 400 */       k = Math.min(k, j);
/*     */     }
/*     */     
/* 403 */     String string = listAsString.substring(0, k);
/* 404 */     Dynamic<?> dynamic2 = dynamic.emptyMap().set("blocks", dynamic.createString(string.trim()));
/* 405 */     int l = listAsString.indexOf(']');
/* 406 */     if (i != -1 && l != -1) {
/* 407 */       Dynamic<?> dynamic3 = dynamic.emptyMap();
/*     */       
/* 409 */       Iterable<String> iterable = COMMA_SPLITTER.split(listAsString.substring(i + 1, l)); for (String string2 : iterable) {
/* 410 */         int m = string2.indexOf('=');
/* 411 */         if (m == -1)
/* 412 */           continue;  String string3 = string2.substring(0, m).trim();
/* 413 */         String string4 = string2.substring(m + 1).trim();
/* 414 */         dynamic3 = dynamic3.set(string3, dynamic.createString(string4));
/*     */       } 
/*     */ 
/*     */       
/* 418 */       dynamic2 = dynamic2.set("state", dynamic3);
/*     */     } 
/*     */     
/* 421 */     int n = listAsString.indexOf('}');
/* 422 */     if (j != -1 && n != -1) {
/* 423 */       dynamic2 = dynamic2.set("nbt", dynamic.createString(listAsString.substring(j, n + 1)));
/*     */     }
/*     */     
/* 426 */     return dynamic2;
/*     */   }
/*     */   
/*     */   private static void fixAttributeModifiers(StackData data, Dynamic<?> dynamic, int hideFlags) {
/* 430 */     OptionalDynamic<?> optionalDynamic = data.getAndRemove("AttributeModifiers");
/* 431 */     if (optionalDynamic.result().isEmpty())
/* 432 */       return;  boolean bl = ((hideFlags & 0x2) != 0);
/* 433 */     List<? extends Dynamic<?>> list = optionalDynamic.asList(ItemStackComponentizationFix::fixAttributeModifier);
/* 434 */     Dynamic<?> dynamic2 = dynamic.emptyMap().set("modifiers", dynamic.createList(list.stream()));
/* 435 */     if (bl) {
/* 436 */       dynamic2 = dynamic2.set("show_in_tooltip", dynamic.createBoolean(false));
/*     */     }
/*     */     
/* 439 */     data.setComponent("minecraft:attribute_modifiers", dynamic2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Dynamic<?> fixAttributeModifier(Dynamic<?> dynamic) {
/* 447 */     dynamic2 = dynamic.emptyMap().set("name", dynamic.createString("")).set("amount", dynamic.createDouble(0.0D)).set("operation", dynamic.createString("add_value"));
/* 448 */     dynamic2 = Dynamic.copyField(dynamic, "AttributeName", dynamic2, "type");
/* 449 */     dynamic2 = Dynamic.copyField(dynamic, "Slot", dynamic2, "slot");
/* 450 */     dynamic2 = Dynamic.copyField(dynamic, "UUID", dynamic2, "uuid");
/* 451 */     dynamic2 = Dynamic.copyField(dynamic, "Name", dynamic2, "name");
/* 452 */     dynamic2 = Dynamic.copyField(dynamic, "Amount", dynamic2, "amount");
/* 453 */     return Dynamic.copyAndFixField(dynamic, "Operation", dynamic2, "operation", operationDynamic -> {
/*     */           switch (operationDynamic.asInt(0)) {
/*     */             default:
/*     */             
/*     */             case 1:
/*     */             
/*     */             case 2:
/*     */               break;
/*     */           } 
/*     */           return operationDynamic.createString("add_multiplied_total");
/* 463 */         }); } private static Pair<Dynamic<?>, Dynamic<?>> fixMapDecorations(Dynamic<?> dynamic) { Dynamic<?> dynamic2 = (Dynamic)DataFixUtils.orElseGet(dynamic.get("id").result(), () -> dynamic.createString(""));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 468 */     Dynamic<?> dynamic3 = dynamic.emptyMap().set("type", dynamic.createString(getMapDecorationName(dynamic.get("type").asInt(0)))).set("x", dynamic.createDouble(dynamic.get("x").asDouble(0.0D))).set("z", dynamic.createDouble(dynamic.get("z").asDouble(0.0D))).set("rotation", dynamic.createFloat((float)dynamic.get("rot").asDouble(0.0D)));
/* 469 */     return Pair.of(dynamic2, dynamic3); }
/*     */ 
/*     */   
/*     */   private static String getMapDecorationName(int index) {
/* 473 */     switch (index) { default: case 1: case 2: case 3: case 4: case 5: case 6: case 7: case 8: case 9: case 10: case 11: case 12: case 13: case 14: case 15: case 16: case 17: case 18: case 19: case 20: case 21: case 22: case 23: case 24: case 25: case 26: case 27: case 28: case 29: case 30: case 31: case 32: case 33: break; }  return 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 506 */       "swamp_hut";
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void fixPotionContents(StackData data, Dynamic<?> dynamic) {
/* 512 */     Dynamic<?> dynamic2 = dynamic.emptyMap();
/* 513 */     Optional<String> optional = data.getAndRemove("Potion").asString().result().filter(potionId -> !potionId.equals("minecraft:empty"));
/* 514 */     if (optional.isPresent()) {
/* 515 */       dynamic2 = dynamic2.set("potion", dynamic.createString(optional.get()));
/*     */     }
/*     */     
/* 518 */     dynamic2 = data.moveToComponent("CustomPotionColor", dynamic2, "custom_color");
/* 519 */     dynamic2 = data.moveToComponent("custom_potion_effects", dynamic2, "custom_effects");
/* 520 */     if (!dynamic2.equals(dynamic.emptyMap())) {
/* 521 */       data.setComponent("minecraft:potion_contents", dynamic2);
/*     */     }
/*     */   }
/*     */   
/*     */   private static void fixWritableBookContent(StackData data, Dynamic<?> dynamic) {
/* 526 */     Dynamic<?> dynamic2 = fixBookPages(data, dynamic);
/* 527 */     if (dynamic2 != null) {
/* 528 */       data.setComponent("minecraft:writable_book_content", dynamic.emptyMap().set("pages", dynamic2));
/*     */     }
/*     */   }
/*     */   
/*     */   private static void fixWrittenBookContent(StackData data, Dynamic<?> dynamic) {
/* 533 */     Dynamic<?> dynamic2 = fixBookPages(data, dynamic);
/* 534 */     String string = data.getAndRemove("title").asString("");
/* 535 */     Optional<String> optional = data.getAndRemove("filtered_title").asString().result();
/* 536 */     Dynamic<?> dynamic3 = dynamic.emptyMap();
/* 537 */     dynamic3 = dynamic3.set("title", createFilterableTextDynamic(dynamic, string, optional));
/* 538 */     dynamic3 = data.moveToComponent("author", dynamic3, "author");
/* 539 */     dynamic3 = data.moveToComponent("resolved", dynamic3, "resolved");
/* 540 */     dynamic3 = data.moveToComponent("generation", dynamic3, "generation");
/* 541 */     if (dynamic2 != null) {
/* 542 */       dynamic3 = dynamic3.set("pages", dynamic2);
/*     */     }
/*     */     
/* 545 */     data.setComponent("minecraft:written_book_content", dynamic3);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static Dynamic<?> fixBookPages(StackData data, Dynamic<?> dynamic) {
/* 550 */     List<String> list = data.getAndRemove("pages").asList(pagesDynamic -> pagesDynamic.asString(""));
/*     */     
/* 552 */     Map<String, String> map = data.getAndRemove("filtered_pages").asMap(filteredPagesKeyDynamic -> filteredPagesKeyDynamic.asString("0"), filteredPagesValueDynamic -> filteredPagesValueDynamic.asString(""));
/* 553 */     if (list.isEmpty()) {
/* 554 */       return null;
/*     */     }
/* 556 */     List<Dynamic<?>> list2 = new ArrayList<>(list.size());
/*     */     
/* 558 */     for (int i = 0; i < list.size(); i++) {
/* 559 */       String string = list.get(i);
/* 560 */       String string2 = map.get(String.valueOf(i));
/* 561 */       list2.add(createFilterableTextDynamic(dynamic, string, Optional.ofNullable(string2)));
/*     */     } 
/*     */     
/* 564 */     return dynamic.createList(list2.stream());
/*     */   }
/*     */ 
/*     */   
/*     */   private static Dynamic<?> createFilterableTextDynamic(Dynamic<?> dynamic, String unfiltered, Optional<String> filtered) {
/* 569 */     Dynamic<?> dynamic2 = dynamic.emptyMap().set("raw", dynamic.createString(unfiltered));
/* 570 */     if (filtered.isPresent()) {
/* 571 */       dynamic2 = dynamic2.set("filtered", dynamic.createString(filtered.get()));
/*     */     }
/*     */     
/* 574 */     return dynamic2;
/*     */   }
/*     */   
/*     */   private static void fixBucketEntityData(StackData data, Dynamic<?> dynamic) {
/* 578 */     Dynamic<?> dynamic2 = dynamic.emptyMap();
/*     */     
/* 580 */     for (String string : RELEVANT_ENTITY_NBT_KEYS) {
/* 581 */       dynamic2 = data.moveToComponent(string, dynamic2, string);
/*     */     }
/*     */     
/* 584 */     if (!dynamic2.equals(dynamic.emptyMap())) {
/* 585 */       data.setComponent("minecraft:bucket_entity_data", dynamic2);
/*     */     }
/*     */   }
/*     */   
/*     */   private static void fixLodestoneTarget(StackData data, Dynamic<?> dynamic) {
/* 590 */     Optional<? extends Dynamic<?>> optional = data.getAndRemove("LodestonePos").result();
/* 591 */     Optional<? extends Dynamic<?>> optional2 = data.getAndRemove("LodestoneDimension").result();
/* 592 */     if (optional.isEmpty() && optional2.isEmpty())
/* 593 */       return;  boolean bl = data.getAndRemove("LodestoneTracked").asBoolean(true);
/* 594 */     Dynamic<?> dynamic2 = dynamic.emptyMap();
/* 595 */     if (optional.isPresent() && optional2.isPresent()) {
/* 596 */       dynamic2 = dynamic2.set("target", dynamic.emptyMap().set("pos", optional.get()).set("dimension", optional2.get()));
/*     */     }
/*     */     
/* 599 */     if (!bl) {
/* 600 */       dynamic2 = dynamic2.set("tracked", dynamic.createBoolean(false));
/*     */     }
/*     */     
/* 603 */     data.setComponent("minecraft:lodestone_tracker", dynamic2);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void fixExplosion(StackData data) {
/* 608 */     data.applyFixer("Explosion", true, explosionDynamic -> {
/*     */           stackData.setComponent("minecraft:firework_explosion", fixExplosion(explosionDynamic));
/*     */           return explosionDynamic.remove("Type").remove("Colors").remove("FadeColors").remove("Trail").remove("Flicker");
/*     */         });
/*     */   }
/*     */   
/*     */   private static void fixFireworks(StackData data) {
/* 615 */     data.applyFixer("Fireworks", true, fireworksDynamic -> {
/*     */           Stream<? extends Dynamic<?>> stream = fireworksDynamic.get("Explosions").asStream().map(ItemStackComponentizationFix::fixExplosion);
/*     */           int i = fireworksDynamic.get("Flight").asInt(0);
/*     */           stackData.setComponent("minecraft:fireworks", fireworksDynamic.emptyMap().set("explosions", fireworksDynamic.createList(stream)).set("flight_duration", fireworksDynamic.createByte((byte)i)));
/*     */           return fireworksDynamic.remove("Explosions").remove("Flight");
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
/*     */   private static Dynamic<?> fixExplosion(Dynamic<?> dynamic) {
/* 631 */     switch (dynamic.get("Type").asInt(0)) { default: 
/*     */       case 1: 
/*     */       case 2: 
/*     */       case 3:
/*     */       
/*     */       case 4:
/* 637 */         break; }  dynamic = dynamic.set("shape", dynamic.createString("burst")).remove("Type");
/* 638 */     dynamic = dynamic.renameField("Colors", "colors");
/* 639 */     dynamic = dynamic.renameField("FadeColors", "fade_colors");
/* 640 */     dynamic = dynamic.renameField("Trail", "has_trail");
/* 641 */     return dynamic.renameField("Flicker", "has_twinkle");
/*     */   }
/*     */   
/*     */   public static Dynamic<?> createProfileDynamic(Dynamic<?> dynamic) {
/* 645 */     Optional<String> optional = dynamic.asString().result();
/* 646 */     if (optional.isPresent()) {
/* 647 */       return isValidUsername(optional.get()) ? dynamic.emptyMap().set("name", dynamic.createString(optional.get())) : dynamic.emptyMap();
/*     */     }
/* 649 */     String string = dynamic.get("Name").asString("");
/* 650 */     Optional<? extends Dynamic<?>> optional2 = dynamic.get("Id").result();
/* 651 */     Dynamic<?> dynamic2 = createPropertiesDynamic(dynamic.get("Properties"));
/* 652 */     Dynamic<?> dynamic3 = dynamic.emptyMap();
/* 653 */     if (isValidUsername(string)) {
/* 654 */       dynamic3 = dynamic3.set("name", dynamic.createString(string));
/*     */     }
/*     */     
/* 657 */     if (optional2.isPresent()) {
/* 658 */       dynamic3 = dynamic3.set("id", optional2.get());
/*     */     }
/*     */     
/* 661 */     if (dynamic2 != null) {
/* 662 */       dynamic3 = dynamic3.set("properties", dynamic2);
/*     */     }
/*     */     
/* 665 */     return dynamic3;
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isValidUsername(String username) {
/* 670 */     return (username.length() > 16) ? false : username.chars().filter(c -> (c <= 32 || c >= 127)).findAny().isEmpty();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static Dynamic<?> createPropertiesDynamic(OptionalDynamic<?> propertiesDynamic) {
/* 675 */     Map<String, List<Pair<String, Optional<String>>>> map = propertiesDynamic.asMap(dynamic -> dynamic.asString(""), dynamic -> dynamic.asList(()));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 680 */     if (map.isEmpty())
/* 681 */       return null; 
/* 682 */     return propertiesDynamic.createList(map.entrySet().stream()
/*     */ 
/*     */ 
/*     */         
/* 686 */         .flatMap(entry -> ((List)entry.getValue()).stream().map(())));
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
/*     */   protected TypeRewriteRule makeRule() {
/* 703 */     return writeFixAndRead("ItemStack componentization", getInputSchema().getType(TypeReferences.ITEM_STACK), getOutputSchema().getType(TypeReferences.ITEM_STACK), dynamic -> {
/*     */           Optional<? extends Dynamic<?>> optional = StackData.fromDynamic(dynamic).map(());
/*     */           return (Dynamic)DataFixUtils.orElse(optional, dynamic);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static class StackData
/*     */   {
/*     */     private final String itemId;
/*     */     
/*     */     private final int count;
/*     */     
/*     */     private Dynamic<?> components;
/*     */     
/*     */     private final Dynamic<?> leftoverNbt;
/*     */     
/*     */     Dynamic<?> nbt;
/*     */ 
/*     */     
/*     */     private StackData(String itemId, int count, Dynamic<?> dynamic) {
/* 725 */       this.itemId = IdentifierNormalizingSchema.normalize(itemId);
/* 726 */       this.count = count;
/* 727 */       this.components = dynamic.emptyMap();
/* 728 */       this.nbt = dynamic.get("tag").orElseEmptyMap();
/* 729 */       this.leftoverNbt = dynamic.remove("tag");
/*     */     }
/*     */     
/*     */     public static Optional<StackData> fromDynamic(Dynamic<?> dynamic) {
/* 733 */       return dynamic.get("id").asString().apply2stable((itemId, count) -> new StackData(itemId, count.intValue(), dynamic.remove("id").remove("Count")), dynamic
/*     */ 
/*     */ 
/*     */           
/* 737 */           .get("Count").asNumber())
/*     */         
/* 739 */         .result();
/*     */     }
/*     */     
/*     */     public OptionalDynamic<?> getAndRemove(String key) {
/* 743 */       OptionalDynamic<?> optionalDynamic = this.nbt.get(key);
/* 744 */       this.nbt = this.nbt.remove(key);
/* 745 */       return optionalDynamic;
/*     */     }
/*     */     
/*     */     public void setComponent(String key, Dynamic<?> value) {
/* 749 */       this.components = this.components.set(key, value);
/*     */     }
/*     */     
/*     */     public void setComponent(String key, OptionalDynamic<?> optionalValue) {
/* 753 */       optionalValue.result().ifPresent(value -> this.components = this.components.set(string, value));
/*     */     }
/*     */     
/*     */     public Dynamic<?> moveToComponent(String nbtKey, Dynamic<?> components, String componentId) {
/* 757 */       Optional<? extends Dynamic<?>> optional = getAndRemove(nbtKey).result();
/* 758 */       return optional.isPresent() ? components.set(componentId, optional.get()) : components;
/*     */     }
/*     */     
/*     */     public void moveToComponent(String nbtKey, String componentId, Dynamic<?> defaultValue) {
/* 762 */       Optional<? extends Dynamic<?>> optional = getAndRemove(nbtKey).result();
/* 763 */       if (optional.isPresent() && !((Dynamic)optional.get()).equals(defaultValue)) {
/* 764 */         setComponent(componentId, optional.get());
/*     */       }
/*     */     }
/*     */     
/*     */     public void moveToComponent(String nbtKey, String componentId) {
/* 769 */       getAndRemove(nbtKey).result().ifPresent(nbt -> setComponent(string, nbt));
/*     */     }
/*     */     
/*     */     public void applyFixer(String nbtKey, boolean removeIfEmpty, UnaryOperator<Dynamic<?>> fixer) {
/* 773 */       OptionalDynamic<?> optionalDynamic = this.nbt.get(nbtKey);
/* 774 */       if (removeIfEmpty && optionalDynamic.result().isEmpty())
/* 775 */         return;  Dynamic<?> dynamic = optionalDynamic.orElseEmptyMap();
/* 776 */       dynamic = fixer.apply(dynamic);
/* 777 */       if (dynamic.equals(dynamic.emptyMap())) {
/* 778 */         this.nbt = this.nbt.remove(nbtKey);
/*     */       } else {
/* 780 */         this.nbt = this.nbt.set(nbtKey, dynamic);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public Dynamic<?> finalize() {
/* 786 */       Dynamic<?> dynamic = this.nbt.emptyMap().set("id", this.nbt.createString(this.itemId)).set("count", this.nbt.createInt(this.count));
/* 787 */       if (!this.nbt.equals(this.nbt.emptyMap())) {
/* 788 */         this.components = this.components.set("minecraft:custom_data", this.nbt);
/*     */       }
/*     */       
/* 791 */       if (!this.components.equals(this.nbt.emptyMap())) {
/* 792 */         dynamic = dynamic.set("components", this.components);
/*     */       }
/*     */       
/* 795 */       return mergeLeftoverNbt(dynamic, this.leftoverNbt);
/*     */     }
/*     */     
/*     */     private static <T> Dynamic<T> mergeLeftoverNbt(Dynamic<T> data, Dynamic<?> leftoverNbt) {
/* 799 */       DynamicOps<T> dynamicOps = data.getOps();
/* 800 */       return dynamicOps.getMap(data.getValue())
/* 801 */         .flatMap(mapLike -> dynamicOps.mergeToMap(dynamic.convert(dynamicOps).getValue(), mapLike))
/* 802 */         .map(object -> new Dynamic(dynamicOps, object))
/* 803 */         .result().orElse(data);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean itemEquals(String itemId) {
/* 808 */       return this.itemId.equals(itemId);
/*     */     }
/*     */     
/*     */     public boolean itemMatches(Set<String> itemIds) {
/* 812 */       return itemIds.contains(this.itemId);
/*     */     }
/*     */     
/*     */     public boolean itemContains(String componentId) {
/* 816 */       return this.components.get(componentId).result().isPresent();
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ItemStackComponentizationFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */