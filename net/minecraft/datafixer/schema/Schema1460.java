/*     */ package net.minecraft.datafixer.schema;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.templates.Hook;
/*     */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.Map;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ 
/*     */ public class Schema1460
/*     */   extends IdentifierNormalizingSchema {
/*     */   public Schema1460(int i, Schema schema) {
/*  16 */     super(i, schema);
/*     */   }
/*     */   
/*     */   protected static void targetEntityItems(Schema schema, Map<String, Supplier<TypeTemplate>> map, String entityId) {
/*  20 */     schema.registerSimple(map, entityId);
/*     */   }
/*     */   
/*     */   protected static void registerInventory(Schema schema, Map<String, Supplier<TypeTemplate>> map, String name) {
/*  24 */     schema.register(map, name, () -> Schema1458.itemsAndCustomName(schema));
/*     */   }
/*     */ 
/*     */   
/*     */   public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) {
/*  29 */     Map<String, Supplier<TypeTemplate>> map = Maps.newHashMap();
/*     */     
/*  31 */     schema.register(map, "minecraft:area_effect_cloud", string -> DSL.optionalFields("Particle", TypeReferences.PARTICLE.in(schema)));
/*     */     
/*  33 */     targetEntityItems(schema, map, "minecraft:armor_stand");
/*  34 */     schema.register(map, "minecraft:arrow", name -> DSL.optionalFields("inBlockState", TypeReferences.BLOCK_STATE.in(schema)));
/*  35 */     targetEntityItems(schema, map, "minecraft:bat");
/*  36 */     targetEntityItems(schema, map, "minecraft:blaze");
/*  37 */     schema.registerSimple(map, "minecraft:boat");
/*  38 */     targetEntityItems(schema, map, "minecraft:cave_spider");
/*     */ 
/*     */ 
/*     */     
/*  42 */     schema.register(map, "minecraft:chest_minecart", name -> DSL.optionalFields("DisplayState", TypeReferences.BLOCK_STATE.in(schema), "Items", DSL.list(TypeReferences.ITEM_STACK.in(schema))));
/*     */ 
/*     */ 
/*     */     
/*  46 */     targetEntityItems(schema, map, "minecraft:chicken");
/*     */ 
/*     */ 
/*     */     
/*  50 */     schema.register(map, "minecraft:commandblock_minecart", name -> DSL.optionalFields("DisplayState", TypeReferences.BLOCK_STATE.in(schema), "LastOutput", TypeReferences.TEXT_COMPONENT.in(schema)));
/*     */ 
/*     */ 
/*     */     
/*  54 */     targetEntityItems(schema, map, "minecraft:cow");
/*  55 */     targetEntityItems(schema, map, "minecraft:creeper");
/*     */ 
/*     */ 
/*     */     
/*  59 */     schema.register(map, "minecraft:donkey", name -> DSL.optionalFields("Items", DSL.list(TypeReferences.ITEM_STACK.in(schema)), "SaddleItem", TypeReferences.ITEM_STACK.in(schema)));
/*     */ 
/*     */ 
/*     */     
/*  63 */     schema.registerSimple(map, "minecraft:dragon_fireball");
/*  64 */     schema.registerSimple(map, "minecraft:egg");
/*  65 */     targetEntityItems(schema, map, "minecraft:elder_guardian");
/*  66 */     schema.registerSimple(map, "minecraft:ender_crystal");
/*  67 */     targetEntityItems(schema, map, "minecraft:ender_dragon");
/*     */     
/*  69 */     schema.register(map, "minecraft:enderman", name -> DSL.optionalFields("carriedBlockState", TypeReferences.BLOCK_STATE.in(schema)));
/*     */     
/*  71 */     targetEntityItems(schema, map, "minecraft:endermite");
/*  72 */     schema.registerSimple(map, "minecraft:ender_pearl");
/*  73 */     schema.registerSimple(map, "minecraft:evocation_fangs");
/*  74 */     targetEntityItems(schema, map, "minecraft:evocation_illager");
/*  75 */     schema.registerSimple(map, "minecraft:eye_of_ender_signal");
/*     */ 
/*     */ 
/*     */     
/*  79 */     schema.register(map, "minecraft:falling_block", name -> DSL.optionalFields("BlockState", TypeReferences.BLOCK_STATE.in(schema), "TileEntityData", TypeReferences.BLOCK_ENTITY.in(schema)));
/*     */ 
/*     */ 
/*     */     
/*  83 */     schema.registerSimple(map, "minecraft:fireball");
/*     */     
/*  85 */     schema.register(map, "minecraft:fireworks_rocket", name -> DSL.optionalFields("FireworksItem", TypeReferences.ITEM_STACK.in(schema)));
/*     */ 
/*     */     
/*  88 */     schema.register(map, "minecraft:furnace_minecart", name -> DSL.optionalFields("DisplayState", TypeReferences.BLOCK_STATE.in(schema)));
/*     */     
/*  90 */     targetEntityItems(schema, map, "minecraft:ghast");
/*  91 */     targetEntityItems(schema, map, "minecraft:giant");
/*  92 */     targetEntityItems(schema, map, "minecraft:guardian");
/*     */ 
/*     */ 
/*     */     
/*  96 */     schema.register(map, "minecraft:hopper_minecart", name -> DSL.optionalFields("DisplayState", TypeReferences.BLOCK_STATE.in(schema), "Items", DSL.list(TypeReferences.ITEM_STACK.in(schema))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 103 */     schema.register(map, "minecraft:horse", string -> DSL.optionalFields("ArmorItem", TypeReferences.ITEM_STACK.in(schema), "SaddleItem", TypeReferences.ITEM_STACK.in(schema)));
/*     */ 
/*     */ 
/*     */     
/* 107 */     targetEntityItems(schema, map, "minecraft:husk");
/* 108 */     targetEntityItems(schema, map, "minecraft:illusion_illager");
/* 109 */     schema.register(map, "minecraft:item", name -> DSL.optionalFields("Item", TypeReferences.ITEM_STACK.in(schema)));
/* 110 */     schema.register(map, "minecraft:item_frame", name -> DSL.optionalFields("Item", TypeReferences.ITEM_STACK.in(schema)));
/* 111 */     schema.registerSimple(map, "minecraft:leash_knot");
/*     */ 
/*     */ 
/*     */     
/* 115 */     schema.register(map, "minecraft:llama", name -> DSL.optionalFields("Items", DSL.list(TypeReferences.ITEM_STACK.in(schema)), "SaddleItem", TypeReferences.ITEM_STACK.in(schema), "DecorItem", TypeReferences.ITEM_STACK.in(schema)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 124 */     schema.registerSimple(map, "minecraft:llama_spit");
/* 125 */     targetEntityItems(schema, map, "minecraft:magma_cube");
/*     */     
/* 127 */     schema.register(map, "minecraft:minecart", name -> DSL.optionalFields("DisplayState", TypeReferences.BLOCK_STATE.in(schema)));
/*     */     
/* 129 */     targetEntityItems(schema, map, "minecraft:mooshroom");
/*     */ 
/*     */ 
/*     */     
/* 133 */     schema.register(map, "minecraft:mule", name -> DSL.optionalFields("Items", DSL.list(TypeReferences.ITEM_STACK.in(schema)), "SaddleItem", TypeReferences.ITEM_STACK.in(schema)));
/*     */ 
/*     */ 
/*     */     
/* 137 */     targetEntityItems(schema, map, "minecraft:ocelot");
/* 138 */     schema.registerSimple(map, "minecraft:painting");
/* 139 */     targetEntityItems(schema, map, "minecraft:parrot");
/* 140 */     targetEntityItems(schema, map, "minecraft:pig");
/* 141 */     targetEntityItems(schema, map, "minecraft:polar_bear");
/* 142 */     schema.register(map, "minecraft:potion", name -> DSL.optionalFields("Potion", TypeReferences.ITEM_STACK.in(schema)));
/* 143 */     targetEntityItems(schema, map, "minecraft:rabbit");
/* 144 */     targetEntityItems(schema, map, "minecraft:sheep");
/* 145 */     targetEntityItems(schema, map, "minecraft:shulker");
/* 146 */     schema.registerSimple(map, "minecraft:shulker_bullet");
/* 147 */     targetEntityItems(schema, map, "minecraft:silverfish");
/* 148 */     targetEntityItems(schema, map, "minecraft:skeleton");
/*     */     
/* 150 */     schema.register(map, "minecraft:skeleton_horse", string -> DSL.optionalFields("SaddleItem", TypeReferences.ITEM_STACK.in(schema)));
/*     */     
/* 152 */     targetEntityItems(schema, map, "minecraft:slime");
/* 153 */     schema.registerSimple(map, "minecraft:small_fireball");
/* 154 */     schema.registerSimple(map, "minecraft:snowball");
/* 155 */     targetEntityItems(schema, map, "minecraft:snowman");
/*     */ 
/*     */ 
/*     */     
/* 159 */     schema.register(map, "minecraft:spawner_minecart", name -> DSL.optionalFields("DisplayState", TypeReferences.BLOCK_STATE.in(schema), TypeReferences.UNTAGGED_SPAWNER.in(schema)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 164 */     schema.register(map, "minecraft:spectral_arrow", name -> DSL.optionalFields("inBlockState", TypeReferences.BLOCK_STATE.in(schema)));
/*     */     
/* 166 */     targetEntityItems(schema, map, "minecraft:spider");
/* 167 */     targetEntityItems(schema, map, "minecraft:squid");
/* 168 */     targetEntityItems(schema, map, "minecraft:stray");
/* 169 */     schema.registerSimple(map, "minecraft:tnt");
/*     */     
/* 171 */     schema.register(map, "minecraft:tnt_minecart", name -> DSL.optionalFields("DisplayState", TypeReferences.BLOCK_STATE.in(schema)));
/*     */     
/* 173 */     targetEntityItems(schema, map, "minecraft:vex");
/*     */ 
/*     */ 
/*     */     
/* 177 */     schema.register(map, "minecraft:villager", name -> DSL.optionalFields("Inventory", DSL.list(TypeReferences.ITEM_STACK.in(schema)), "Offers", DSL.optionalFields("Recipes", DSL.list(TypeReferences.VILLAGER_TRADE.in(schema)))));
/*     */ 
/*     */ 
/*     */     
/* 181 */     targetEntityItems(schema, map, "minecraft:villager_golem");
/* 182 */     targetEntityItems(schema, map, "minecraft:vindication_illager");
/* 183 */     targetEntityItems(schema, map, "minecraft:witch");
/* 184 */     targetEntityItems(schema, map, "minecraft:wither");
/* 185 */     targetEntityItems(schema, map, "minecraft:wither_skeleton");
/* 186 */     schema.registerSimple(map, "minecraft:wither_skull");
/* 187 */     targetEntityItems(schema, map, "minecraft:wolf");
/* 188 */     schema.registerSimple(map, "minecraft:xp_bottle");
/* 189 */     schema.registerSimple(map, "minecraft:xp_orb");
/* 190 */     targetEntityItems(schema, map, "minecraft:zombie");
/*     */     
/* 192 */     schema.register(map, "minecraft:zombie_horse", string -> DSL.optionalFields("SaddleItem", TypeReferences.ITEM_STACK.in(schema)));
/*     */     
/* 194 */     targetEntityItems(schema, map, "minecraft:zombie_pigman");
/*     */ 
/*     */ 
/*     */     
/* 198 */     schema.register(map, "minecraft:zombie_villager", string -> DSL.optionalFields("Offers", DSL.optionalFields("Recipes", DSL.list(TypeReferences.VILLAGER_TRADE.in(schema)))));
/*     */     
/* 200 */     return map;
/*     */   }
/*     */ 
/*     */   
/*     */   public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) {
/* 205 */     Map<String, Supplier<TypeTemplate>> map = Maps.newHashMap();
/* 206 */     registerInventory(schema, map, "minecraft:furnace");
/* 207 */     registerInventory(schema, map, "minecraft:chest");
/* 208 */     registerInventory(schema, map, "minecraft:trapped_chest");
/* 209 */     schema.registerSimple(map, "minecraft:ender_chest");
/* 210 */     schema.register(map, "minecraft:jukebox", name -> DSL.optionalFields("RecordItem", TypeReferences.ITEM_STACK.in(schema)));
/* 211 */     registerInventory(schema, map, "minecraft:dispenser");
/* 212 */     registerInventory(schema, map, "minecraft:dropper");
/* 213 */     schema.register(map, "minecraft:sign", () -> Schema99.method_66194(schema));
/* 214 */     schema.register(map, "minecraft:mob_spawner", name -> TypeReferences.UNTAGGED_SPAWNER.in(schema));
/* 215 */     schema.register(map, "minecraft:piston", name -> DSL.optionalFields("blockState", TypeReferences.BLOCK_STATE.in(schema)));
/* 216 */     registerInventory(schema, map, "minecraft:brewing_stand");
/* 217 */     schema.register(map, "minecraft:enchanting_table", () -> Schema1458.customName(schema));
/* 218 */     schema.registerSimple(map, "minecraft:end_portal");
/* 219 */     schema.register(map, "minecraft:beacon", () -> Schema1458.customName(schema));
/* 220 */     schema.register(map, "minecraft:skull", () -> DSL.optionalFields("custom_name", TypeReferences.TEXT_COMPONENT.in(schema)));
/* 221 */     schema.registerSimple(map, "minecraft:daylight_detector");
/* 222 */     registerInventory(schema, map, "minecraft:hopper");
/* 223 */     schema.registerSimple(map, "minecraft:comparator");
/* 224 */     schema.register(map, "minecraft:banner", () -> Schema1458.customName(schema));
/* 225 */     schema.registerSimple(map, "minecraft:structure_block");
/* 226 */     schema.registerSimple(map, "minecraft:end_gateway");
/* 227 */     schema.register(map, "minecraft:command_block", () -> DSL.optionalFields("LastOutput", TypeReferences.TEXT_COMPONENT.in(schema)));
/* 228 */     registerInventory(schema, map, "minecraft:shulker_box");
/* 229 */     schema.registerSimple(map, "minecraft:bed");
/* 230 */     return map;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void registerTypes(Schema schema, Map<String, Supplier<TypeTemplate>> entityTypes, Map<String, Supplier<TypeTemplate>> blockEntityTypes) {
/* 238 */     schema.registerType(false, TypeReferences.LEVEL, () -> DSL.optionalFields("CustomBossEvents", DSL.compoundList(DSL.optionalFields("Name", TypeReferences.TEXT_COMPONENT.in(schema))), TypeReferences.LIGHTWEIGHT_LEVEL.in(schema)));
/*     */ 
/*     */ 
/*     */     
/* 242 */     schema.registerType(false, TypeReferences.LIGHTWEIGHT_LEVEL, DSL::remainder);
/* 243 */     schema.registerType(false, TypeReferences.RECIPE, () -> DSL.constType(getIdentifierType()));
/*     */ 
/*     */ 
/*     */     
/* 247 */     schema.registerType(false, TypeReferences.PLAYER, () -> DSL.optionalFields(new Pair[] { Pair.of("RootVehicle", DSL.optionalFields("Entity", TypeReferences.ENTITY_TREE.in(schema))), Pair.of("ender_pearls", DSL.list(TypeReferences.ENTITY_TREE.in(schema))), Pair.of("Inventory", DSL.list(TypeReferences.ITEM_STACK.in(schema))), Pair.of("EnderItems", DSL.list(TypeReferences.ITEM_STACK.in(schema))), Pair.of("ShoulderEntityLeft", TypeReferences.ENTITY_TREE.in(schema)), Pair.of("ShoulderEntityRight", TypeReferences.ENTITY_TREE.in(schema)), Pair.of("recipeBook", DSL.optionalFields("recipes", DSL.list(TypeReferences.RECIPE.in(schema)), "toBeDisplayed", DSL.list(TypeReferences.RECIPE.in(schema)))) }));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 262 */     schema.registerType(false, TypeReferences.CHUNK, () -> DSL.fields("Level", DSL.optionalFields("Entities", DSL.list(TypeReferences.ENTITY_TREE.in(schema)), "TileEntities", DSL.list(DSL.or(TypeReferences.BLOCK_ENTITY.in(schema), DSL.remainder())), "TileTicks", DSL.list(DSL.fields("i", TypeReferences.BLOCK_NAME.in(schema))), "Sections", DSL.list(DSL.optionalFields("Palette", DSL.list(TypeReferences.BLOCK_STATE.in(schema)))))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 279 */     schema.registerType(true, TypeReferences.BLOCK_ENTITY, () -> DSL.optionalFields("components", TypeReferences.DATA_COMPONENTS.in(schema), (TypeTemplate)DSL.taggedChoiceLazy("id", getIdentifierType(), map)));
/*     */ 
/*     */     
/* 282 */     schema.registerType(true, TypeReferences.ENTITY_TREE, () -> DSL.optionalFields("Passengers", DSL.list(TypeReferences.ENTITY_TREE.in(schema)), TypeReferences.ENTITY.in(schema)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 287 */     schema.registerType(true, TypeReferences.ENTITY, () -> DSL.and(TypeReferences.ENTITY_EQUIPMENT.in(schema), DSL.optionalFields("CustomName", TypeReferences.TEXT_COMPONENT.in(schema), (TypeTemplate)DSL.taggedChoiceLazy("id", getIdentifierType(), map))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 296 */     schema.registerType(true, TypeReferences.ITEM_STACK, () -> DSL.hook(DSL.optionalFields("id", TypeReferences.ITEM_NAME.in(schema), "tag", Schema99.method_66195(schema)), Schema705.field_5746, Hook.HookFunction.IDENTITY));
/*     */ 
/*     */     
/* 299 */     schema.registerType(false, TypeReferences.HOTBAR, () -> DSL.compoundList(DSL.list(TypeReferences.ITEM_STACK.in(schema))));
/* 300 */     schema.registerType(false, TypeReferences.OPTIONS, DSL::remainder);
/*     */ 
/*     */ 
/*     */     
/* 304 */     schema.registerType(false, TypeReferences.STRUCTURE, () -> DSL.optionalFields("entities", DSL.list(DSL.optionalFields("nbt", TypeReferences.ENTITY_TREE.in(schema))), "blocks", DSL.list(DSL.optionalFields("nbt", TypeReferences.BLOCK_ENTITY.in(schema))), "palette", DSL.list(TypeReferences.BLOCK_STATE.in(schema))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 313 */     schema.registerType(false, TypeReferences.BLOCK_NAME, () -> DSL.constType(getIdentifierType()));
/* 314 */     schema.registerType(false, TypeReferences.ITEM_NAME, () -> DSL.constType(getIdentifierType()));
/* 315 */     schema.registerType(false, TypeReferences.BLOCK_STATE, DSL::remainder);
/* 316 */     schema.registerType(false, TypeReferences.FLAT_BLOCK_STATE, DSL::remainder);
/* 317 */     Supplier<TypeTemplate> supplier = () -> DSL.compoundList(TypeReferences.ITEM_NAME.in(schema), DSL.constType(DSL.intType()));
/*     */ 
/*     */ 
/*     */     
/* 321 */     schema.registerType(false, TypeReferences.STATS, () -> DSL.optionalFields("stats", DSL.optionalFields(new Pair[] { Pair.of("minecraft:mined", DSL.compoundList(TypeReferences.BLOCK_NAME.in(schema), DSL.constType(DSL.intType()))), Pair.of("minecraft:crafted", supplier.get()), Pair.of("minecraft:used", supplier.get()), Pair.of("minecraft:broken", supplier.get()), Pair.of("minecraft:picked_up", supplier.get()), Pair.of("minecraft:dropped", supplier.get()), Pair.of("minecraft:killed", DSL.compoundList(TypeReferences.ENTITY_NAME.in(schema), DSL.constType(DSL.intType()))), Pair.of("minecraft:killed_by", DSL.compoundList(TypeReferences.ENTITY_NAME.in(schema), DSL.constType(DSL.intType()))), Pair.of("minecraft:custom", DSL.compoundList(DSL.constType(getIdentifierType()), DSL.constType(DSL.intType()))) })));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 336 */     schema.registerType(false, TypeReferences.SAVED_DATA_COMMAND_STORAGE, DSL::remainder);
/* 337 */     schema.registerType(false, TypeReferences.TICKETS_SAVED_DATA, DSL::remainder);
/*     */ 
/*     */ 
/*     */     
/* 341 */     schema.registerType(false, TypeReferences.SAVED_DATA_MAP_DATA, () -> DSL.optionalFields("data", DSL.optionalFields("banners", DSL.list(DSL.optionalFields("Name", TypeReferences.TEXT_COMPONENT.in(schema))))));
/*     */     
/* 343 */     schema.registerType(false, TypeReferences.SAVED_DATA_IDCOUNTS, DSL::remainder);
/* 344 */     schema.registerType(false, TypeReferences.SAVED_DATA_RAIDS, DSL::remainder);
/* 345 */     schema.registerType(false, TypeReferences.SAVED_DATA_RANDOM_SEQUENCES, DSL::remainder);
/*     */ 
/*     */ 
/*     */     
/* 349 */     schema.registerType(false, TypeReferences.SAVED_DATA_SCOREBOARD, () -> DSL.optionalFields("data", DSL.optionalFields("Objectives", DSL.list(TypeReferences.OBJECTIVE.in(schema)), "Teams", DSL.list(TypeReferences.TEAM.in(schema)), "PlayerScores", DSL.list(DSL.optionalFields("display", TypeReferences.TEXT_COMPONENT.in(schema))))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 364 */     schema.registerType(false, TypeReferences.SAVED_DATA_STRUCTURE_FEATURE_INDICES, () -> DSL.optionalFields("data", DSL.optionalFields("Features", DSL.compoundList(TypeReferences.STRUCTURE_FEATURE.in(schema)))));
/*     */     
/* 366 */     schema.registerType(false, TypeReferences.STRUCTURE_FEATURE, DSL::remainder);
/* 367 */     Map<String, Supplier<TypeTemplate>> map = Schema1451v6.method_37389(schema);
/*     */ 
/*     */ 
/*     */     
/* 371 */     schema.registerType(false, TypeReferences.OBJECTIVE, () -> DSL.hook(DSL.optionalFields("CriteriaType", (TypeTemplate)DSL.taggedChoiceLazy("type", DSL.string(), map), "DisplayName", TypeReferences.TEXT_COMPONENT.in(schema)), Schema1451v6.field_34014, Schema1451v6.field_34015));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 380 */     schema.registerType(false, TypeReferences.TEAM, () -> DSL.optionalFields("MemberNamePrefix", TypeReferences.TEXT_COMPONENT.in(schema), "MemberNameSuffix", TypeReferences.TEXT_COMPONENT.in(schema), "DisplayName", TypeReferences.TEXT_COMPONENT.in(schema)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 392 */     schema.registerType(true, TypeReferences.UNTAGGED_SPAWNER, () -> DSL.optionalFields("SpawnPotentials", DSL.list(DSL.fields("Entity", TypeReferences.ENTITY_TREE.in(schema))), "SpawnData", TypeReferences.ENTITY_TREE.in(schema)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 399 */     schema.registerType(false, TypeReferences.ADVANCEMENTS, () -> DSL.optionalFields("minecraft:adventure/adventuring_time", DSL.optionalFields("criteria", DSL.compoundList(TypeReferences.BIOME.in(schema), DSL.constType(DSL.string()))), "minecraft:adventure/kill_a_mob", DSL.optionalFields("criteria", DSL.compoundList(TypeReferences.ENTITY_NAME.in(schema), DSL.constType(DSL.string()))), "minecraft:adventure/kill_all_mobs", DSL.optionalFields("criteria", DSL.compoundList(TypeReferences.ENTITY_NAME.in(schema), DSL.constType(DSL.string()))), "minecraft:husbandry/bred_all_animals", DSL.optionalFields("criteria", DSL.compoundList(TypeReferences.ENTITY_NAME.in(schema), DSL.constType(DSL.string())))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 410 */     schema.registerType(false, TypeReferences.BIOME, () -> DSL.constType(getIdentifierType()));
/* 411 */     schema.registerType(false, TypeReferences.ENTITY_NAME, () -> DSL.constType(getIdentifierType()));
/* 412 */     schema.registerType(false, TypeReferences.POI_CHUNK, DSL::remainder);
/* 413 */     schema.registerType(false, TypeReferences.WORLD_GEN_SETTINGS, DSL::remainder);
/* 414 */     schema.registerType(false, TypeReferences.ENTITY_CHUNK, () -> DSL.optionalFields("Entities", DSL.list(TypeReferences.ENTITY_TREE.in(schema))));
/* 415 */     schema.registerType(true, TypeReferences.DATA_COMPONENTS, DSL::remainder);
/*     */ 
/*     */ 
/*     */     
/* 419 */     schema.registerType(true, TypeReferences.VILLAGER_TRADE, () -> DSL.optionalFields("buy", TypeReferences.ITEM_STACK.in(schema), "buyB", TypeReferences.ITEM_STACK.in(schema), "sell", TypeReferences.ITEM_STACK.in(schema)));
/*     */ 
/*     */ 
/*     */     
/* 423 */     schema.registerType(true, TypeReferences.PARTICLE, () -> DSL.constType(DSL.string()));
/* 424 */     schema.registerType(true, TypeReferences.TEXT_COMPONENT, () -> DSL.constType(DSL.string()));
/*     */ 
/*     */ 
/*     */     
/* 428 */     schema.registerType(true, TypeReferences.ENTITY_EQUIPMENT, () -> DSL.and(DSL.optional(DSL.field("ArmorItems", DSL.list(TypeReferences.ITEM_STACK.in(schema)))), new TypeTemplate[] { DSL.optional(DSL.field("HandItems", DSL.list(TypeReferences.ITEM_STACK.in(schema)))), DSL.optional(DSL.field("body_armor_item", TypeReferences.ITEM_STACK.in(schema))), DSL.optional(DSL.field("saddle", TypeReferences.ITEM_STACK.in(schema))) }));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema1460.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */