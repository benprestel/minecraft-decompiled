/*     */ package net.minecraft.datafixer;
/*     */ 
/*     */ import com.mojang.datafixers.DSL;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TypeReferences
/*     */ {
/*     */   public static DSL.TypeReference create(String typeName) {
/* 105 */     return new DSL.TypeReference(typeName)
/*     */       {
/*     */         public String typeName() {
/* 108 */           return this.field_51348;
/*     */         }
/*     */         
/*     */         public String toString() {
/* 112 */           return "@" + this.field_51348; } }; } public static final DSL.TypeReference LEVEL = create("level"), LIGHTWEIGHT_LEVEL = create("lightweight_level"), PLAYER = create("player"), CHUNK = create("chunk"), HOTBAR = create("hotbar"), OPTIONS = create("options"), STRUCTURE = create("structure"), STATS = create("stats"), SAVED_DATA_COMMAND_STORAGE = create("saved_data/command_storage"), TICKETS_SAVED_DATA = create("saved_data/tickets"), SAVED_DATA_MAP_DATA = create("saved_data/map_data"), SAVED_DATA_IDCOUNTS = create("saved_data/idcounts"), SAVED_DATA_RAIDS = create("saved_data/raids"), SAVED_DATA_RANDOM_SEQUENCES = create("saved_data/random_sequences"), SAVED_DATA_STRUCTURE_FEATURE_INDICES = create("saved_data/structure_feature_indices"), SAVED_DATA_SCOREBOARD = create("saved_data/scoreboard"), ADVANCEMENTS = create("advancements"), POI_CHUNK = create("poi_chunk"), ENTITY_CHUNK = create("entity_chunk"), BLOCK_ENTITY = create("block_entity"), ITEM_STACK = create("item_stack"), BLOCK_STATE = create("block_state"), FLAT_BLOCK_STATE = create("flat_block_state"), DATA_COMPONENTS = create("data_components"), VILLAGER_TRADE = create("villager_trade"), PARTICLE = create("particle"), TEXT_COMPONENT = create("text_component"), ENTITY_EQUIPMENT = create("entity_equipment"), ENTITY_NAME = create("entity_name"), ENTITY_TREE = create("entity_tree"), ENTITY = create("entity"), BLOCK_NAME = create("block_name"), ITEM_NAME = create("item_name"), GAME_EVENT_NAME = create("game_event_name"), UNTAGGED_SPAWNER = create("untagged_spawner"), STRUCTURE_FEATURE = create("structure_feature"), OBJECTIVE = create("objective"), TEAM = create("team"), RECIPE = create("recipe"), BIOME = create("biome"), MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST = create("multi_noise_biome_source_parameter_list"), WORLD_GEN_SETTINGS = create("world_gen_settings");
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\TypeReferences.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */