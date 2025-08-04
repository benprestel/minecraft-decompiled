/*     */ package net.minecraft.datafixer.schema;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.DataFixUtils;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.templates.Hook;
/*     */ import com.mojang.datafixers.types.templates.TypeTemplate;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Schema99
/*     */   extends Schema
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   static final Map<String, String> BLOCKS_TO_BLOCK_ENTITIES;
/*     */   public static final Map<String, String> field_49718 = Map.of("minecraft:armor_stand", "ArmorStand", "minecraft:painting", "Painting");
/*     */   
/*     */   protected static final Hook.HookFunction field_5747 = new Hook.HookFunction()
/*     */     {
/*     */       public <T> T apply(DynamicOps<T> ops, T value) {
/*  61 */         return Schema99.updateBlockEntityTags(new Dynamic(ops, value), Schema99.BLOCKS_TO_BLOCK_ENTITIES, Schema99.field_49718);
/*     */       }
/*     */     };
/*     */   
/*     */   public Schema99(int versionKey, Schema parent) {
/*  66 */     super(versionKey, parent);
/*     */   }
/*     */   
/*     */   protected static void targetInTile(Schema schema, Map<String, Supplier<TypeTemplate>> map, String entityId) {
/*  70 */     schema.register(map, entityId, () -> DSL.optionalFields("inTile", TypeReferences.BLOCK_NAME.in(schema)));
/*     */   }
/*     */   
/*     */   protected static void targetDisplayTile(Schema schema, Map<String, Supplier<TypeTemplate>> map, String entityId) {
/*  74 */     schema.register(map, entityId, () -> DSL.optionalFields("DisplayTile", TypeReferences.BLOCK_NAME.in(schema)));
/*     */   }
/*     */   
/*     */   protected static void targetItems(Schema schema, Map<String, Supplier<TypeTemplate>> map, String entityId) {
/*  78 */     schema.register(map, entityId, () -> DSL.optionalFields("Items", DSL.list(TypeReferences.ITEM_STACK.in(schema))));
/*     */   }
/*     */ 
/*     */   
/*     */   public Map<String, Supplier<TypeTemplate>> registerEntities(Schema schema) {
/*  83 */     Map<String, Supplier<TypeTemplate>> map = Maps.newHashMap();
/*  84 */     schema.register(map, "Item", name -> DSL.optionalFields("Item", TypeReferences.ITEM_STACK.in(schema)));
/*  85 */     schema.registerSimple(map, "XPOrb");
/*  86 */     targetInTile(schema, map, "ThrownEgg");
/*  87 */     schema.registerSimple(map, "LeashKnot");
/*  88 */     schema.registerSimple(map, "Painting");
/*  89 */     schema.register(map, "Arrow", name -> DSL.optionalFields("inTile", TypeReferences.BLOCK_NAME.in(schema)));
/*  90 */     schema.register(map, "TippedArrow", name -> DSL.optionalFields("inTile", TypeReferences.BLOCK_NAME.in(schema)));
/*  91 */     schema.register(map, "SpectralArrow", name -> DSL.optionalFields("inTile", TypeReferences.BLOCK_NAME.in(schema)));
/*  92 */     targetInTile(schema, map, "Snowball");
/*  93 */     targetInTile(schema, map, "Fireball");
/*  94 */     targetInTile(schema, map, "SmallFireball");
/*  95 */     targetInTile(schema, map, "ThrownEnderpearl");
/*  96 */     schema.registerSimple(map, "EyeOfEnderSignal");
/*     */ 
/*     */ 
/*     */     
/* 100 */     schema.register(map, "ThrownPotion", name -> DSL.optionalFields("inTile", TypeReferences.BLOCK_NAME.in(schema), "Potion", TypeReferences.ITEM_STACK.in(schema)));
/*     */     
/* 102 */     targetInTile(schema, map, "ThrownExpBottle");
/* 103 */     schema.register(map, "ItemFrame", name -> DSL.optionalFields("Item", TypeReferences.ITEM_STACK.in(schema)));
/* 104 */     targetInTile(schema, map, "WitherSkull");
/* 105 */     schema.registerSimple(map, "PrimedTnt");
/*     */ 
/*     */ 
/*     */     
/* 109 */     schema.register(map, "FallingSand", name -> DSL.optionalFields("Block", TypeReferences.BLOCK_NAME.in(schema), "TileEntityData", TypeReferences.BLOCK_ENTITY.in(schema)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 114 */     schema.register(map, "FireworksRocketEntity", name -> DSL.optionalFields("FireworksItem", TypeReferences.ITEM_STACK.in(schema)));
/*     */     
/* 116 */     schema.registerSimple(map, "Boat");
/*     */ 
/*     */ 
/*     */     
/* 120 */     schema.register(map, "Minecart", () -> DSL.optionalFields("DisplayTile", TypeReferences.BLOCK_NAME.in(schema), "Items", DSL.list(TypeReferences.ITEM_STACK.in(schema))));
/*     */ 
/*     */ 
/*     */     
/* 124 */     targetDisplayTile(schema, map, "MinecartRideable");
/*     */ 
/*     */ 
/*     */     
/* 128 */     schema.register(map, "MinecartChest", name -> DSL.optionalFields("DisplayTile", TypeReferences.BLOCK_NAME.in(schema), "Items", DSL.list(TypeReferences.ITEM_STACK.in(schema))));
/*     */ 
/*     */ 
/*     */     
/* 132 */     targetDisplayTile(schema, map, "MinecartFurnace");
/* 133 */     targetDisplayTile(schema, map, "MinecartTNT");
/*     */ 
/*     */ 
/*     */     
/* 137 */     schema.register(map, "MinecartSpawner", () -> DSL.optionalFields("DisplayTile", TypeReferences.BLOCK_NAME.in(schema), TypeReferences.UNTAGGED_SPAWNER.in(schema)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 142 */     schema.register(map, "MinecartHopper", name -> DSL.optionalFields("DisplayTile", TypeReferences.BLOCK_NAME.in(schema), "Items", DSL.list(TypeReferences.ITEM_STACK.in(schema))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 149 */     schema.register(map, "MinecartCommandBlock", () -> DSL.optionalFields("DisplayTile", TypeReferences.BLOCK_NAME.in(schema), "LastOutput", TypeReferences.TEXT_COMPONENT.in(schema)));
/*     */ 
/*     */ 
/*     */     
/* 153 */     schema.registerSimple(map, "ArmorStand");
/* 154 */     schema.registerSimple(map, "Creeper");
/* 155 */     schema.registerSimple(map, "Skeleton");
/* 156 */     schema.registerSimple(map, "Spider");
/* 157 */     schema.registerSimple(map, "Giant");
/* 158 */     schema.registerSimple(map, "Zombie");
/* 159 */     schema.registerSimple(map, "Slime");
/* 160 */     schema.registerSimple(map, "Ghast");
/* 161 */     schema.registerSimple(map, "PigZombie");
/* 162 */     schema.register(map, "Enderman", name -> DSL.optionalFields("carried", TypeReferences.BLOCK_NAME.in(schema)));
/* 163 */     schema.registerSimple(map, "CaveSpider");
/* 164 */     schema.registerSimple(map, "Silverfish");
/* 165 */     schema.registerSimple(map, "Blaze");
/* 166 */     schema.registerSimple(map, "LavaSlime");
/* 167 */     schema.registerSimple(map, "EnderDragon");
/* 168 */     schema.registerSimple(map, "WitherBoss");
/* 169 */     schema.registerSimple(map, "Bat");
/* 170 */     schema.registerSimple(map, "Witch");
/* 171 */     schema.registerSimple(map, "Endermite");
/* 172 */     schema.registerSimple(map, "Guardian");
/* 173 */     schema.registerSimple(map, "Pig");
/* 174 */     schema.registerSimple(map, "Sheep");
/* 175 */     schema.registerSimple(map, "Cow");
/* 176 */     schema.registerSimple(map, "Chicken");
/* 177 */     schema.registerSimple(map, "Squid");
/* 178 */     schema.registerSimple(map, "Wolf");
/* 179 */     schema.registerSimple(map, "MushroomCow");
/* 180 */     schema.registerSimple(map, "SnowMan");
/* 181 */     schema.registerSimple(map, "Ozelot");
/* 182 */     schema.registerSimple(map, "VillagerGolem");
/*     */ 
/*     */ 
/*     */     
/* 186 */     schema.register(map, "EntityHorse", name -> DSL.optionalFields("Items", DSL.list(TypeReferences.ITEM_STACK.in(schema)), "ArmorItem", TypeReferences.ITEM_STACK.in(schema), "SaddleItem", TypeReferences.ITEM_STACK.in(schema)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 195 */     schema.registerSimple(map, "Rabbit");
/*     */ 
/*     */ 
/*     */     
/* 199 */     schema.register(map, "Villager", name -> DSL.optionalFields("Inventory", DSL.list(TypeReferences.ITEM_STACK.in(schema)), "Offers", DSL.optionalFields("Recipes", DSL.list(TypeReferences.VILLAGER_TRADE.in(schema)))));
/*     */ 
/*     */ 
/*     */     
/* 203 */     schema.registerSimple(map, "EnderCrystal");
/* 204 */     schema.register(map, "AreaEffectCloud", string -> DSL.optionalFields("Particle", TypeReferences.PARTICLE.in(schema)));
/* 205 */     schema.registerSimple(map, "ShulkerBullet");
/* 206 */     schema.registerSimple(map, "DragonFireball");
/* 207 */     schema.registerSimple(map, "Shulker");
/* 208 */     return map;
/*     */   }
/*     */ 
/*     */   
/*     */   public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema schema) {
/* 213 */     Map<String, Supplier<TypeTemplate>> map = Maps.newHashMap();
/* 214 */     targetItems(schema, map, "Furnace");
/* 215 */     targetItems(schema, map, "Chest");
/* 216 */     schema.registerSimple(map, "EnderChest");
/* 217 */     schema.register(map, "RecordPlayer", name -> DSL.optionalFields("RecordItem", TypeReferences.ITEM_STACK.in(schema)));
/* 218 */     targetItems(schema, map, "Trap");
/* 219 */     targetItems(schema, map, "Dropper");
/* 220 */     schema.register(map, "Sign", () -> method_66194(schema));
/* 221 */     schema.register(map, "MobSpawner", name -> TypeReferences.UNTAGGED_SPAWNER.in(schema));
/* 222 */     schema.registerSimple(map, "Music");
/* 223 */     schema.registerSimple(map, "Piston");
/* 224 */     targetItems(schema, map, "Cauldron");
/* 225 */     schema.registerSimple(map, "EnchantTable");
/* 226 */     schema.registerSimple(map, "Airportal");
/* 227 */     schema.register(map, "Control", () -> DSL.optionalFields("LastOutput", TypeReferences.TEXT_COMPONENT.in(schema)));
/* 228 */     schema.registerSimple(map, "Beacon");
/* 229 */     schema.register(map, "Skull", () -> DSL.optionalFields("custom_name", TypeReferences.TEXT_COMPONENT.in(schema)));
/* 230 */     schema.registerSimple(map, "DLDetector");
/* 231 */     targetItems(schema, map, "Hopper");
/* 232 */     schema.registerSimple(map, "Comparator");
/*     */ 
/*     */ 
/*     */     
/* 236 */     schema.register(map, "FlowerPot", name -> DSL.optionalFields("Item", DSL.or(DSL.constType(DSL.intType()), TypeReferences.ITEM_NAME.in(schema))));
/*     */     
/* 238 */     schema.register(map, "Banner", () -> DSL.optionalFields("CustomName", TypeReferences.TEXT_COMPONENT.in(schema)));
/* 239 */     schema.registerSimple(map, "Structure");
/* 240 */     schema.registerSimple(map, "EndGateway");
/* 241 */     return map;
/*     */   }
/*     */   
/*     */   public static TypeTemplate method_66194(Schema schema) {
/* 245 */     return DSL.optionalFields(new Pair[] {
/* 246 */           Pair.of("Text1", TypeReferences.TEXT_COMPONENT.in(schema)), 
/* 247 */           Pair.of("Text2", TypeReferences.TEXT_COMPONENT.in(schema)), 
/* 248 */           Pair.of("Text3", TypeReferences.TEXT_COMPONENT.in(schema)), 
/* 249 */           Pair.of("Text4", TypeReferences.TEXT_COMPONENT.in(schema)), 
/* 250 */           Pair.of("FilteredText1", TypeReferences.TEXT_COMPONENT.in(schema)), 
/* 251 */           Pair.of("FilteredText2", TypeReferences.TEXT_COMPONENT.in(schema)), 
/* 252 */           Pair.of("FilteredText3", TypeReferences.TEXT_COMPONENT.in(schema)), 
/* 253 */           Pair.of("FilteredText4", TypeReferences.TEXT_COMPONENT.in(schema))
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void registerTypes(Schema schema, Map<String, Supplier<TypeTemplate>> entityTypes, Map<String, Supplier<TypeTemplate>> blockEntityTypes) {
/* 262 */     schema.registerType(false, TypeReferences.LEVEL, () -> DSL.optionalFields("CustomBossEvents", DSL.compoundList(DSL.optionalFields("Name", TypeReferences.TEXT_COMPONENT.in(schema))), TypeReferences.LIGHTWEIGHT_LEVEL.in(schema)));
/*     */ 
/*     */ 
/*     */     
/* 266 */     schema.registerType(false, TypeReferences.LIGHTWEIGHT_LEVEL, DSL::remainder);
/*     */ 
/*     */ 
/*     */     
/* 270 */     schema.registerType(false, TypeReferences.PLAYER, () -> DSL.optionalFields("Inventory", DSL.list(TypeReferences.ITEM_STACK.in(schema)), "EnderItems", DSL.list(TypeReferences.ITEM_STACK.in(schema))));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 275 */     schema.registerType(false, TypeReferences.CHUNK, () -> DSL.fields("Level", DSL.optionalFields("Entities", DSL.list(TypeReferences.ENTITY_TREE.in(schema)), "TileEntities", DSL.list(DSL.or(TypeReferences.BLOCK_ENTITY.in(schema), DSL.remainder())), "TileTicks", DSL.list(DSL.fields("i", TypeReferences.BLOCK_NAME.in(schema))))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 287 */     schema.registerType(true, TypeReferences.BLOCK_ENTITY, () -> DSL.optionalFields("components", TypeReferences.DATA_COMPONENTS.in(schema), (TypeTemplate)DSL.taggedChoiceLazy("id", DSL.string(), map)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 293 */     schema.registerType(true, TypeReferences.ENTITY_TREE, () -> DSL.optionalFields("Riding", TypeReferences.ENTITY_TREE.in(schema), TypeReferences.ENTITY.in(schema)));
/*     */     
/* 295 */     schema.registerType(false, TypeReferences.ENTITY_NAME, () -> DSL.constType(IdentifierNormalizingSchema.getIdentifierType()));
/*     */ 
/*     */ 
/*     */     
/* 299 */     schema.registerType(true, TypeReferences.ENTITY, () -> DSL.and(TypeReferences.ENTITY_EQUIPMENT.in(schema), DSL.optionalFields("CustomName", DSL.constType(DSL.string()), (TypeTemplate)DSL.taggedChoiceLazy("id", DSL.string(), map))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 308 */     schema.registerType(true, TypeReferences.ITEM_STACK, () -> DSL.hook(DSL.optionalFields("id", DSL.or(DSL.constType(DSL.intType()), TypeReferences.ITEM_NAME.in(schema)), "tag", method_66195(schema)), field_5747, Hook.HookFunction.IDENTITY));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 313 */     schema.registerType(false, TypeReferences.OPTIONS, DSL::remainder);
/*     */     
/* 315 */     schema.registerType(false, TypeReferences.BLOCK_NAME, () -> DSL.or(DSL.constType(DSL.intType()), DSL.constType(IdentifierNormalizingSchema.getIdentifierType())));
/*     */     
/* 317 */     schema.registerType(false, TypeReferences.ITEM_NAME, () -> DSL.constType(IdentifierNormalizingSchema.getIdentifierType()));
/* 318 */     schema.registerType(false, TypeReferences.STATS, DSL::remainder);
/* 319 */     schema.registerType(false, TypeReferences.SAVED_DATA_COMMAND_STORAGE, DSL::remainder);
/* 320 */     schema.registerType(false, TypeReferences.TICKETS_SAVED_DATA, DSL::remainder);
/*     */ 
/*     */ 
/*     */     
/* 324 */     schema.registerType(false, TypeReferences.SAVED_DATA_MAP_DATA, () -> DSL.optionalFields("data", DSL.optionalFields("banners", DSL.list(DSL.optionalFields("Name", TypeReferences.TEXT_COMPONENT.in(schema))))));
/*     */     
/* 326 */     schema.registerType(false, TypeReferences.SAVED_DATA_IDCOUNTS, DSL::remainder);
/* 327 */     schema.registerType(false, TypeReferences.SAVED_DATA_RAIDS, DSL::remainder);
/* 328 */     schema.registerType(false, TypeReferences.SAVED_DATA_RANDOM_SEQUENCES, DSL::remainder);
/*     */ 
/*     */ 
/*     */     
/* 332 */     schema.registerType(false, TypeReferences.SAVED_DATA_SCOREBOARD, () -> DSL.optionalFields("data", DSL.optionalFields("Objectives", DSL.list(TypeReferences.OBJECTIVE.in(schema)), "Teams", DSL.list(TypeReferences.TEAM.in(schema)), "PlayerScores", DSL.list(DSL.optionalFields("display", TypeReferences.TEXT_COMPONENT.in(schema))))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 347 */     schema.registerType(false, TypeReferences.SAVED_DATA_STRUCTURE_FEATURE_INDICES, () -> DSL.optionalFields("data", DSL.optionalFields("Features", DSL.compoundList(TypeReferences.STRUCTURE_FEATURE.in(schema)))));
/*     */     
/* 349 */     schema.registerType(false, TypeReferences.STRUCTURE_FEATURE, DSL::remainder);
/* 350 */     schema.registerType(false, TypeReferences.OBJECTIVE, DSL::remainder);
/*     */ 
/*     */ 
/*     */     
/* 354 */     schema.registerType(false, TypeReferences.TEAM, () -> DSL.optionalFields("MemberNamePrefix", TypeReferences.TEXT_COMPONENT.in(schema), "MemberNameSuffix", TypeReferences.TEXT_COMPONENT.in(schema), "DisplayName", TypeReferences.TEXT_COMPONENT.in(schema)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 363 */     schema.registerType(true, TypeReferences.UNTAGGED_SPAWNER, DSL::remainder);
/* 364 */     schema.registerType(false, TypeReferences.POI_CHUNK, DSL::remainder);
/* 365 */     schema.registerType(false, TypeReferences.WORLD_GEN_SETTINGS, DSL::remainder);
/* 366 */     schema.registerType(false, TypeReferences.ENTITY_CHUNK, () -> DSL.optionalFields("Entities", DSL.list(TypeReferences.ENTITY_TREE.in(schema))));
/* 367 */     schema.registerType(true, TypeReferences.DATA_COMPONENTS, DSL::remainder);
/*     */ 
/*     */ 
/*     */     
/* 371 */     schema.registerType(true, TypeReferences.VILLAGER_TRADE, () -> DSL.optionalFields("buy", TypeReferences.ITEM_STACK.in(schema), "buyB", TypeReferences.ITEM_STACK.in(schema), "sell", TypeReferences.ITEM_STACK.in(schema)));
/*     */ 
/*     */ 
/*     */     
/* 375 */     schema.registerType(true, TypeReferences.PARTICLE, () -> DSL.constType(DSL.string()));
/* 376 */     schema.registerType(true, TypeReferences.TEXT_COMPONENT, () -> DSL.constType(DSL.string()));
/*     */ 
/*     */ 
/*     */     
/* 380 */     schema.registerType(false, TypeReferences.STRUCTURE, () -> DSL.optionalFields("entities", DSL.list(DSL.optionalFields("nbt", TypeReferences.ENTITY_TREE.in(schema))), "blocks", DSL.list(DSL.optionalFields("nbt", TypeReferences.BLOCK_ENTITY.in(schema))), "palette", DSL.list(TypeReferences.BLOCK_STATE.in(schema))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 389 */     schema.registerType(false, TypeReferences.BLOCK_STATE, DSL::remainder);
/* 390 */     schema.registerType(false, TypeReferences.FLAT_BLOCK_STATE, DSL::remainder);
/* 391 */     schema.registerType(true, TypeReferences.ENTITY_EQUIPMENT, () -> DSL.optional(DSL.field("Equipment", DSL.list(TypeReferences.ITEM_STACK.in(schema)))));
/*     */   }
/*     */   
/*     */   public static TypeTemplate method_66195(Schema schema) {
/* 395 */     return DSL.optionalFields(new Pair[] {
/* 396 */           Pair.of("EntityTag", TypeReferences.ENTITY_TREE.in(schema)), 
/* 397 */           Pair.of("BlockEntityTag", TypeReferences.BLOCK_ENTITY.in(schema)), 
/* 398 */           Pair.of("CanDestroy", DSL.list(TypeReferences.BLOCK_NAME.in(schema))), 
/* 399 */           Pair.of("CanPlaceOn", DSL.list(TypeReferences.BLOCK_NAME.in(schema))), 
/* 400 */           Pair.of("Items", DSL.list(TypeReferences.ITEM_STACK.in(schema))), 
/* 401 */           Pair.of("ChargedProjectiles", DSL.list(TypeReferences.ITEM_STACK.in(schema))), 
/* 402 */           Pair.of("pages", DSL.list(TypeReferences.TEXT_COMPONENT.in(schema))), 
/* 403 */           Pair.of("filtered_pages", DSL.compoundList(TypeReferences.TEXT_COMPONENT.in(schema))), 
/* 404 */           Pair.of("display", DSL.optionalFields("Name", TypeReferences.TEXT_COMPONENT.in(schema), "Lore", DSL.list(TypeReferences.TEXT_COMPONENT.in(schema))))
/*     */         });
/*     */   }
/*     */   
/*     */   protected static <T> T updateBlockEntityTags(Dynamic<T> stack, Map<String, String> renames, Map<String, String> map) {
/* 409 */     return (T)stack.update("tag", tag -> tag.update("BlockEntityTag", ()).update("EntityTag", ()))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 429 */       .getValue();
/*     */   }
/*     */   
/*     */   static {
/*     */     BLOCKS_TO_BLOCK_ENTITIES = (Map<String, String>)DataFixUtils.make(Maps.newHashMap(), map -> {
/*     */           map.put("minecraft:furnace", "Furnace");
/*     */           map.put("minecraft:lit_furnace", "Furnace");
/*     */           map.put("minecraft:chest", "Chest");
/*     */           map.put("minecraft:trapped_chest", "Chest");
/*     */           map.put("minecraft:ender_chest", "EnderChest");
/*     */           map.put("minecraft:jukebox", "RecordPlayer");
/*     */           map.put("minecraft:dispenser", "Trap");
/*     */           map.put("minecraft:dropper", "Dropper");
/*     */           map.put("minecraft:sign", "Sign");
/*     */           map.put("minecraft:mob_spawner", "MobSpawner");
/*     */           map.put("minecraft:noteblock", "Music");
/*     */           map.put("minecraft:brewing_stand", "Cauldron");
/*     */           map.put("minecraft:enhanting_table", "EnchantTable");
/*     */           map.put("minecraft:command_block", "CommandBlock");
/*     */           map.put("minecraft:beacon", "Beacon");
/*     */           map.put("minecraft:skull", "Skull");
/*     */           map.put("minecraft:daylight_detector", "DLDetector");
/*     */           map.put("minecraft:hopper", "Hopper");
/*     */           map.put("minecraft:banner", "Banner");
/*     */           map.put("minecraft:flower_pot", "FlowerPot");
/*     */           map.put("minecraft:repeating_command_block", "CommandBlock");
/*     */           map.put("minecraft:chain_command_block", "CommandBlock");
/*     */           map.put("minecraft:standing_sign", "Sign");
/*     */           map.put("minecraft:wall_sign", "Sign");
/*     */           map.put("minecraft:piston_head", "Piston");
/*     */           map.put("minecraft:daylight_detector_inverted", "DLDetector");
/*     */           map.put("minecraft:unpowered_comparator", "Comparator");
/*     */           map.put("minecraft:powered_comparator", "Comparator");
/*     */           map.put("minecraft:wall_banner", "Banner");
/*     */           map.put("minecraft:standing_banner", "Banner");
/*     */           map.put("minecraft:structure_block", "Structure");
/*     */           map.put("minecraft:end_portal", "Airportal");
/*     */           map.put("minecraft:end_gateway", "EndGateway");
/*     */           map.put("minecraft:shield", "Banner");
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\schema\Schema99.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */