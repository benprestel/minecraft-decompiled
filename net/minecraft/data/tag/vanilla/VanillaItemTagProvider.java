/*     */ package net.minecraft.data.tag.vanilla;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.data.DataOutput;
/*     */ import net.minecraft.data.tag.ProvidedTagBuilder;
/*     */ import net.minecraft.data.tag.ValueLookupTagProvider;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ public class VanillaItemTagProvider extends ValueLookupTagProvider<Item> {
/*     */   public VanillaItemTagProvider(DataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
/*  21 */     super(output, RegistryKeys.ITEM, registriesFuture, value -> value.getRegistryEntry().registryKey());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void configure(RegistryWrapper.WrapperLookup registries) {
/*  31 */     (new VanillaBlockItemTags(this) { protected ProvidedTagBuilder<Block, Block> builder(TagKey<Block> blockTag, TagKey<Item> itemTag) { return new VanillaItemTagProvider.ItemTagBuilder(this.field_60487.builder(itemTag)); } }).configure();
/*  32 */     builder(ItemTags.BANNERS).add((Object[])new Item[] { Items.WHITE_BANNER, Items.ORANGE_BANNER, Items.MAGENTA_BANNER, Items.LIGHT_BLUE_BANNER, Items.YELLOW_BANNER, Items.LIME_BANNER, Items.PINK_BANNER, Items.GRAY_BANNER, Items.LIGHT_GRAY_BANNER, Items.CYAN_BANNER, Items.PURPLE_BANNER, Items.BLUE_BANNER, Items.BROWN_BANNER, Items.GREEN_BANNER, Items.RED_BANNER, Items.BLACK_BANNER });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  51 */     builder(ItemTags.BOATS).add((Object[])new Item[] { Items.OAK_BOAT, Items.SPRUCE_BOAT, Items.BIRCH_BOAT, Items.JUNGLE_BOAT, Items.ACACIA_BOAT, Items.DARK_OAK_BOAT, Items.PALE_OAK_BOAT, Items.MANGROVE_BOAT, Items.BAMBOO_RAFT, Items.CHERRY_BOAT }).addTag(ItemTags.CHEST_BOATS);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  65 */     builder(ItemTags.BUNDLES).add((Object[])new Item[] { Items.BUNDLE, Items.BLACK_BUNDLE, Items.BLUE_BUNDLE, Items.BROWN_BUNDLE, Items.CYAN_BUNDLE, Items.GRAY_BUNDLE, Items.GREEN_BUNDLE, Items.LIGHT_BLUE_BUNDLE, Items.LIGHT_GRAY_BUNDLE, Items.LIME_BUNDLE, Items.MAGENTA_BUNDLE, Items.ORANGE_BUNDLE, Items.PINK_BUNDLE, Items.PURPLE_BUNDLE, Items.RED_BUNDLE, Items.YELLOW_BUNDLE, Items.WHITE_BUNDLE });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  85 */     builder(ItemTags.CHEST_BOATS).add((Object[])new Item[] { Items.OAK_CHEST_BOAT, Items.SPRUCE_CHEST_BOAT, Items.BIRCH_CHEST_BOAT, Items.JUNGLE_CHEST_BOAT, Items.ACACIA_CHEST_BOAT, Items.DARK_OAK_CHEST_BOAT, Items.PALE_OAK_CHEST_BOAT, Items.MANGROVE_CHEST_BOAT, Items.BAMBOO_CHEST_RAFT, Items.CHERRY_CHEST_BOAT });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  98 */     builder(ItemTags.EGGS).add((Object[])new Item[] { Items.EGG, Items.BLUE_EGG, Items.BROWN_EGG });
/*  99 */     builder(ItemTags.FISHES).add((Object[])new Item[] { Items.COD, Items.COOKED_COD, Items.SALMON, Items.COOKED_SALMON, Items.PUFFERFISH, Items.TROPICAL_FISH });
/* 100 */     builder(ItemTags.CREEPER_DROP_MUSIC_DISCS).add((Object[])new Item[] { Items.MUSIC_DISC_13, Items.MUSIC_DISC_CAT, Items.MUSIC_DISC_BLOCKS, Items.MUSIC_DISC_CHIRP, Items.MUSIC_DISC_FAR, Items.MUSIC_DISC_MALL, Items.MUSIC_DISC_MELLOHI, Items.MUSIC_DISC_STAL, Items.MUSIC_DISC_STRAD, Items.MUSIC_DISC_WARD, Items.MUSIC_DISC_11, Items.MUSIC_DISC_WAIT });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 115 */     builder(ItemTags.COALS).add((Object[])new Item[] { Items.COAL, Items.CHARCOAL });
/* 116 */     builder(ItemTags.ARROWS).add((Object[])new Item[] { Items.ARROW, Items.TIPPED_ARROW, Items.SPECTRAL_ARROW });
/* 117 */     builder(ItemTags.LECTERN_BOOKS).add((Object[])new Item[] { Items.WRITTEN_BOOK, Items.WRITABLE_BOOK });
/* 118 */     builder(ItemTags.BEACON_PAYMENT_ITEMS).add((Object[])new Item[] { Items.NETHERITE_INGOT, Items.EMERALD, Items.DIAMOND, Items.GOLD_INGOT, Items.IRON_INGOT });
/* 119 */     builder(ItemTags.PIGLIN_REPELLENTS).add(Items.SOUL_TORCH).add(Items.SOUL_LANTERN).add(Items.SOUL_CAMPFIRE);
/* 120 */     builder(ItemTags.PIGLIN_LOVED).addTag(ItemTags.GOLD_ORES).add((Object[])new Item[] { Items.GOLD_BLOCK, Items.GILDED_BLACKSTONE, Items.LIGHT_WEIGHTED_PRESSURE_PLATE, Items.GOLD_INGOT, Items.BELL, Items.CLOCK, Items.GOLDEN_CARROT, Items.GLISTERING_MELON_SLICE, Items.GOLDEN_APPLE, Items.ENCHANTED_GOLDEN_APPLE, Items.GOLDEN_HELMET, Items.GOLDEN_CHESTPLATE, Items.GOLDEN_LEGGINGS, Items.GOLDEN_BOOTS, Items.GOLDEN_HORSE_ARMOR, Items.GOLDEN_SWORD, Items.GOLDEN_PICKAXE, Items.GOLDEN_SHOVEL, Items.GOLDEN_AXE, Items.GOLDEN_HOE, Items.RAW_GOLD, Items.RAW_GOLD_BLOCK });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 146 */     builder(ItemTags.IGNORED_BY_PIGLIN_BABIES).add(Items.LEATHER);
/* 147 */     builder(ItemTags.PIGLIN_FOOD).add((Object[])new Item[] { Items.PORKCHOP, Items.COOKED_PORKCHOP });
/* 148 */     builder(ItemTags.PIGLIN_SAFE_ARMOR).add((Object[])new Item[] { Items.GOLDEN_HELMET, Items.GOLDEN_CHESTPLATE, Items.GOLDEN_LEGGINGS, Items.GOLDEN_BOOTS });
/* 149 */     builder(ItemTags.FOX_FOOD).add((Object[])new Item[] { Items.SWEET_BERRIES, Items.GLOW_BERRIES });
/* 150 */     builder(ItemTags.DUPLICATES_ALLAYS).add(Items.AMETHYST_SHARD);
/* 151 */     builder(ItemTags.BREWING_FUEL).add(Items.BLAZE_POWDER);
/* 152 */     builder(ItemTags.NON_FLAMMABLE_WOOD).add((Object[])new Item[] { Items.WARPED_STEM, Items.STRIPPED_WARPED_STEM, Items.WARPED_HYPHAE, Items.STRIPPED_WARPED_HYPHAE, Items.CRIMSON_STEM, Items.STRIPPED_CRIMSON_STEM, Items.CRIMSON_HYPHAE, Items.STRIPPED_CRIMSON_HYPHAE, Items.CRIMSON_PLANKS, Items.WARPED_PLANKS, Items.CRIMSON_SLAB, Items.WARPED_SLAB, Items.CRIMSON_PRESSURE_PLATE, Items.WARPED_PRESSURE_PLATE, Items.CRIMSON_FENCE, Items.WARPED_FENCE, Items.CRIMSON_TRAPDOOR, Items.WARPED_TRAPDOOR, Items.CRIMSON_FENCE_GATE, Items.WARPED_FENCE_GATE, Items.CRIMSON_STAIRS, Items.WARPED_STAIRS, Items.CRIMSON_BUTTON, Items.WARPED_BUTTON, Items.CRIMSON_DOOR, Items.WARPED_DOOR, Items.CRIMSON_SIGN, Items.WARPED_SIGN, Items.WARPED_HANGING_SIGN, Items.CRIMSON_HANGING_SIGN });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 185 */     builder(ItemTags.WOODEN_TOOL_MATERIALS).addTag(ItemTags.PLANKS);
/* 186 */     builder(ItemTags.STONE_TOOL_MATERIALS).add((Object[])new Item[] { Items.COBBLESTONE, Items.BLACKSTONE, Items.COBBLED_DEEPSLATE });
/* 187 */     builder(ItemTags.IRON_TOOL_MATERIALS).add(Items.IRON_INGOT);
/* 188 */     builder(ItemTags.GOLD_TOOL_MATERIALS).add(Items.GOLD_INGOT);
/* 189 */     builder(ItemTags.DIAMOND_TOOL_MATERIALS).add(Items.DIAMOND);
/* 190 */     builder(ItemTags.NETHERITE_TOOL_MATERIALS).add(Items.NETHERITE_INGOT);
/* 191 */     builder(ItemTags.REPAIRS_LEATHER_ARMOR).add(Items.LEATHER);
/* 192 */     builder(ItemTags.REPAIRS_CHAIN_ARMOR).add(Items.IRON_INGOT);
/* 193 */     builder(ItemTags.REPAIRS_IRON_ARMOR).add(Items.IRON_INGOT);
/* 194 */     builder(ItemTags.REPAIRS_GOLD_ARMOR).add(Items.GOLD_INGOT);
/* 195 */     builder(ItemTags.REPAIRS_DIAMOND_ARMOR).add(Items.DIAMOND);
/* 196 */     builder(ItemTags.REPAIRS_NETHERITE_ARMOR).add(Items.NETHERITE_INGOT);
/* 197 */     builder(ItemTags.REPAIRS_TURTLE_HELMET).add(Items.TURTLE_SCUTE);
/* 198 */     builder(ItemTags.REPAIRS_WOLF_ARMOR).add(Items.ARMADILLO_SCUTE);
/* 199 */     builder(ItemTags.STONE_CRAFTING_MATERIALS).add((Object[])new Item[] { Items.COBBLESTONE, Items.BLACKSTONE, Items.COBBLED_DEEPSLATE });
/* 200 */     builder(ItemTags.FREEZE_IMMUNE_WEARABLES).add((Object[])new Item[] { Items.LEATHER_BOOTS, Items.LEATHER_LEGGINGS, Items.LEATHER_CHESTPLATE, Items.LEATHER_HELMET, Items.LEATHER_HORSE_ARMOR });
/*     */     
/* 202 */     builder(ItemTags.AXOLOTL_FOOD).add(Items.TROPICAL_FISH_BUCKET);
/* 203 */     builder(ItemTags.CLUSTER_MAX_HARVESTABLES).add((Object[])new Item[] { Items.DIAMOND_PICKAXE, Items.GOLDEN_PICKAXE, Items.IRON_PICKAXE, Items.NETHERITE_PICKAXE, Items.STONE_PICKAXE, Items.WOODEN_PICKAXE });
/*     */     
/* 205 */     builder(ItemTags.COMPASSES).add(Items.COMPASS).add(Items.RECOVERY_COMPASS);
/* 206 */     builder(ItemTags.CREEPER_IGNITERS).add(Items.FLINT_AND_STEEL).add(Items.FIRE_CHARGE);
/* 207 */     builder(ItemTags.SWORDS).add(Items.DIAMOND_SWORD).add(Items.STONE_SWORD).add(Items.GOLDEN_SWORD).add(Items.NETHERITE_SWORD).add(Items.WOODEN_SWORD).add(Items.IRON_SWORD);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 214 */     builder(ItemTags.AXES).add(Items.DIAMOND_AXE).add(Items.STONE_AXE).add(Items.GOLDEN_AXE).add(Items.NETHERITE_AXE).add(Items.WOODEN_AXE).add(Items.IRON_AXE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 221 */     builder(ItemTags.PICKAXES).add(Items.DIAMOND_PICKAXE).add(Items.STONE_PICKAXE).add(Items.GOLDEN_PICKAXE).add(Items.NETHERITE_PICKAXE).add(Items.WOODEN_PICKAXE).add(Items.IRON_PICKAXE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 228 */     builder(ItemTags.SHOVELS).add(Items.DIAMOND_SHOVEL).add(Items.STONE_SHOVEL).add(Items.GOLDEN_SHOVEL).add(Items.NETHERITE_SHOVEL).add(Items.WOODEN_SHOVEL).add(Items.IRON_SHOVEL);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 235 */     builder(ItemTags.HOES).add(Items.DIAMOND_HOE).add(Items.STONE_HOE).add(Items.GOLDEN_HOE).add(Items.NETHERITE_HOE).add(Items.WOODEN_HOE).add(Items.IRON_HOE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 242 */     builder(ItemTags.BREAKS_DECORATED_POTS).addTag(ItemTags.SWORDS).addTag(ItemTags.AXES).addTag(ItemTags.PICKAXES).addTag(ItemTags.SHOVELS).addTag(ItemTags.HOES).add(Items.TRIDENT).add(Items.MACE);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 250 */     builder(ItemTags.SKELETON_PREFERRED_WEAPONS).add(Items.BOW);
/* 251 */     builder(ItemTags.DROWNED_PREFERRED_WEAPONS).add(Items.TRIDENT);
/* 252 */     builder(ItemTags.PIGLIN_PREFERRED_WEAPONS).add(Items.CROSSBOW);
/* 253 */     builder(ItemTags.PILLAGER_PREFERRED_WEAPONS).add(Items.CROSSBOW);
/* 254 */     builder(ItemTags.WITHER_SKELETON_DISLIKED_WEAPONS).add(Items.BOW).add(Items.CROSSBOW);
/* 255 */     builder(ItemTags.DECORATED_POT_SHERDS).add((Object[])new Item[] { Items.ANGLER_POTTERY_SHERD, Items.ARCHER_POTTERY_SHERD, Items.ARMS_UP_POTTERY_SHERD, Items.BLADE_POTTERY_SHERD, Items.BREWER_POTTERY_SHERD, Items.BURN_POTTERY_SHERD, Items.DANGER_POTTERY_SHERD, Items.EXPLORER_POTTERY_SHERD, Items.FRIEND_POTTERY_SHERD, Items.HEART_POTTERY_SHERD, Items.HEARTBREAK_POTTERY_SHERD, Items.HOWL_POTTERY_SHERD, Items.MINER_POTTERY_SHERD, Items.MOURNER_POTTERY_SHERD, Items.PLENTY_POTTERY_SHERD, Items.PRIZE_POTTERY_SHERD, Items.SHEAF_POTTERY_SHERD, Items.SHELTER_POTTERY_SHERD, Items.SKULL_POTTERY_SHERD, Items.SNORT_POTTERY_SHERD, Items.FLOW_POTTERY_SHERD, Items.GUSTER_POTTERY_SHERD, Items.SCRAPE_POTTERY_SHERD });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 281 */     builder(ItemTags.DECORATED_POT_INGREDIENTS).add(Items.BRICK).addTag(ItemTags.DECORATED_POT_SHERDS);
/* 282 */     builder(ItemTags.FOOT_ARMOR).add((Object[])new Item[] { Items.LEATHER_BOOTS, Items.CHAINMAIL_BOOTS, Items.GOLDEN_BOOTS, Items.IRON_BOOTS, Items.DIAMOND_BOOTS, Items.NETHERITE_BOOTS });
/*     */     
/* 284 */     builder(ItemTags.LEG_ARMOR).add((Object[])new Item[] { Items.LEATHER_LEGGINGS, Items.CHAINMAIL_LEGGINGS, Items.GOLDEN_LEGGINGS, Items.IRON_LEGGINGS, Items.DIAMOND_LEGGINGS, Items.NETHERITE_LEGGINGS });
/*     */     
/* 286 */     builder(ItemTags.CHEST_ARMOR).add((Object[])new Item[] { Items.LEATHER_CHESTPLATE, Items.CHAINMAIL_CHESTPLATE, Items.GOLDEN_CHESTPLATE, Items.IRON_CHESTPLATE, Items.DIAMOND_CHESTPLATE, Items.NETHERITE_CHESTPLATE });
/*     */ 
/*     */ 
/*     */     
/* 290 */     builder(ItemTags.HEAD_ARMOR).add((Object[])new Item[] { Items.LEATHER_HELMET, Items.CHAINMAIL_HELMET, Items.GOLDEN_HELMET, Items.IRON_HELMET, Items.DIAMOND_HELMET, Items.NETHERITE_HELMET, Items.TURTLE_HELMET });
/*     */     
/* 292 */     builder(ItemTags.SKULLS).add((Object[])new Item[] { Items.PLAYER_HEAD, Items.CREEPER_HEAD, Items.ZOMBIE_HEAD, Items.SKELETON_SKULL, Items.WITHER_SKELETON_SKULL, Items.DRAGON_HEAD, Items.PIGLIN_HEAD });
/*     */     
/* 294 */     builder(ItemTags.TRIMMABLE_ARMOR).addTag(ItemTags.FOOT_ARMOR).addTag(ItemTags.LEG_ARMOR).addTag(ItemTags.CHEST_ARMOR).addTag(ItemTags.HEAD_ARMOR);
/*     */     
/* 296 */     builder(ItemTags.TRIM_MATERIALS).add(registries.getOrThrow(RegistryKeys.ITEM).streamEntries()
/*     */ 
/*     */         
/* 299 */         .filter(entry -> ((Item)entry.value()).getComponents().contains(DataComponentTypes.PROVIDES_TRIM_MATERIAL))
/* 300 */         .sorted(Comparator.comparing(entry -> entry.registryKey().getValue()))
/* 301 */         .map(RegistryEntry.Reference::value));
/*     */     
/* 303 */     builder(ItemTags.BOOKSHELF_BOOKS).add((Object[])new Item[] { Items.BOOK, Items.WRITTEN_BOOK, Items.ENCHANTED_BOOK, Items.WRITABLE_BOOK, Items.KNOWLEDGE_BOOK });
/* 304 */     builder(ItemTags.NOTEBLOCK_TOP_INSTRUMENTS).add((Object[])new Item[] { Items.ZOMBIE_HEAD, Items.SKELETON_SKULL, Items.CREEPER_HEAD, Items.DRAGON_HEAD, Items.WITHER_SKELETON_SKULL, Items.PIGLIN_HEAD, Items.PLAYER_HEAD });
/*     */     
/* 306 */     builder(ItemTags.SNIFFER_FOOD).add(Items.TORCHFLOWER_SEEDS);
/* 307 */     builder(ItemTags.VILLAGER_PLANTABLE_SEEDS).add((Object[])new Item[] { Items.WHEAT_SEEDS, Items.POTATO, Items.CARROT, Items.BEETROOT_SEEDS, Items.TORCHFLOWER_SEEDS, Items.PITCHER_POD });
/*     */     
/* 309 */     builder(ItemTags.VILLAGER_PICKS_UP).addTag(ItemTags.VILLAGER_PLANTABLE_SEEDS).add((Object[])new Item[] { Items.BREAD, Items.WHEAT, Items.BEETROOT });
/* 310 */     builder(ItemTags.BOOK_CLONING_TARGET).add(Items.WRITABLE_BOOK);
/* 311 */     builder(ItemTags.FOOT_ARMOR_ENCHANTABLE).addTag(ItemTags.FOOT_ARMOR);
/* 312 */     builder(ItemTags.LEG_ARMOR_ENCHANTABLE).addTag(ItemTags.LEG_ARMOR);
/* 313 */     builder(ItemTags.CHEST_ARMOR_ENCHANTABLE).addTag(ItemTags.CHEST_ARMOR);
/* 314 */     builder(ItemTags.HEAD_ARMOR_ENCHANTABLE).addTag(ItemTags.HEAD_ARMOR);
/* 315 */     builder(ItemTags.ARMOR_ENCHANTABLE).addTag(ItemTags.FOOT_ARMOR_ENCHANTABLE).addTag(ItemTags.LEG_ARMOR_ENCHANTABLE).addTag(ItemTags.CHEST_ARMOR_ENCHANTABLE).addTag(ItemTags.HEAD_ARMOR_ENCHANTABLE);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 320 */     builder(ItemTags.SWORD_ENCHANTABLE).addTag(ItemTags.SWORDS);
/* 321 */     builder(ItemTags.FIRE_ASPECT_ENCHANTABLE).addTag(ItemTags.SWORD_ENCHANTABLE).add(Items.MACE);
/* 322 */     builder(ItemTags.SHARP_WEAPON_ENCHANTABLE).addTag(ItemTags.SWORDS).addTag(ItemTags.AXES);
/* 323 */     builder(ItemTags.WEAPON_ENCHANTABLE).addTag(ItemTags.SHARP_WEAPON_ENCHANTABLE).add(Items.MACE);
/* 324 */     builder(ItemTags.MACE_ENCHANTABLE).add(Items.MACE);
/* 325 */     builder(ItemTags.MINING_ENCHANTABLE).addTag(ItemTags.AXES).addTag(ItemTags.PICKAXES).addTag(ItemTags.SHOVELS).addTag(ItemTags.HOES).add(Items.SHEARS);
/* 326 */     builder(ItemTags.MINING_LOOT_ENCHANTABLE).addTag(ItemTags.AXES).addTag(ItemTags.PICKAXES).addTag(ItemTags.SHOVELS).addTag(ItemTags.HOES);
/* 327 */     builder(ItemTags.FISHING_ENCHANTABLE).add(Items.FISHING_ROD);
/* 328 */     builder(ItemTags.TRIDENT_ENCHANTABLE).add(Items.TRIDENT);
/* 329 */     builder(ItemTags.DURABILITY_ENCHANTABLE)
/* 330 */       .addTag(ItemTags.FOOT_ARMOR).addTag(ItemTags.LEG_ARMOR).addTag(ItemTags.CHEST_ARMOR).addTag(ItemTags.HEAD_ARMOR)
/*     */ 
/*     */ 
/*     */       
/* 334 */       .add(Items.ELYTRA).add(Items.SHIELD)
/*     */       
/* 336 */       .addTag(ItemTags.SWORDS).addTag(ItemTags.AXES).addTag(ItemTags.PICKAXES).addTag(ItemTags.SHOVELS).addTag(ItemTags.HOES)
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 341 */       .add(Items.BOW).add(Items.CROSSBOW).add(Items.TRIDENT)
/*     */ 
/*     */       
/* 344 */       .add(Items.FLINT_AND_STEEL).add(Items.SHEARS).add(Items.BRUSH)
/*     */ 
/*     */       
/* 347 */       .add(Items.FISHING_ROD).add((Object[])new Item[] { Items.CARROT_ON_A_STICK, Items.WARPED_FUNGUS_ON_A_STICK
/*     */         
/* 349 */         }).add(Items.MACE);
/* 350 */     builder(ItemTags.BOW_ENCHANTABLE).add(Items.BOW);
/* 351 */     builder(ItemTags.EQUIPPABLE_ENCHANTABLE)
/* 352 */       .addTag(ItemTags.FOOT_ARMOR).addTag(ItemTags.LEG_ARMOR).addTag(ItemTags.CHEST_ARMOR).addTag(ItemTags.HEAD_ARMOR)
/*     */ 
/*     */ 
/*     */       
/* 356 */       .add(Items.ELYTRA)
/* 357 */       .addTag(ItemTags.SKULLS)
/* 358 */       .add(Items.CARVED_PUMPKIN);
/* 359 */     builder(ItemTags.CROSSBOW_ENCHANTABLE).add(Items.CROSSBOW);
/* 360 */     builder(ItemTags.VANISHING_ENCHANTABLE).addTag(ItemTags.DURABILITY_ENCHANTABLE).add(Items.COMPASS).add(Items.CARVED_PUMPKIN).addTag(ItemTags.SKULLS);
/* 361 */     builder(ItemTags.DYEABLE).add((Object[])new Item[] { Items.LEATHER_HELMET, Items.LEATHER_CHESTPLATE, Items.LEATHER_LEGGINGS, Items.LEATHER_BOOTS, Items.LEATHER_HORSE_ARMOR, Items.WOLF_ARMOR });
/*     */     
/* 363 */     builder(ItemTags.FURNACE_MINECART_FUEL).add((Object[])new Item[] { Items.COAL, Items.CHARCOAL });
/* 364 */     builder(ItemTags.MEAT).add((Object[])new Item[] { Items.BEEF, Items.CHICKEN, Items.COOKED_BEEF, Items.COOKED_CHICKEN, Items.COOKED_MUTTON, Items.COOKED_PORKCHOP, Items.COOKED_RABBIT, Items.MUTTON, Items.PORKCHOP, Items.RABBIT, Items.ROTTEN_FLESH });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 378 */     builder(ItemTags.WOLF_FOOD).addTag(ItemTags.MEAT).add((Object[])new Item[] { Items.COD, Items.COOKED_COD, Items.SALMON, Items.COOKED_SALMON, Items.TROPICAL_FISH, Items.PUFFERFISH, Items.RABBIT_STEW });
/*     */ 
/*     */     
/* 381 */     builder(ItemTags.OCELOT_FOOD).add((Object[])new Item[] { Items.COD, Items.SALMON });
/* 382 */     builder(ItemTags.CAT_FOOD).add((Object[])new Item[] { Items.COD, Items.SALMON });
/* 383 */     builder(ItemTags.HORSE_FOOD).add((Object[])new Item[] { Items.WHEAT, Items.SUGAR, Items.HAY_BLOCK, Items.APPLE, Items.CARROT, Items.GOLDEN_CARROT, Items.GOLDEN_APPLE, Items.ENCHANTED_GOLDEN_APPLE });
/*     */     
/* 385 */     builder(ItemTags.HORSE_TEMPT_ITEMS).add((Object[])new Item[] { Items.GOLDEN_CARROT, Items.GOLDEN_APPLE, Items.ENCHANTED_GOLDEN_APPLE });
/* 386 */     builder(ItemTags.HARNESSES).add((Object[])new Item[] { Items.WHITE_HARNESS, Items.ORANGE_HARNESS, Items.MAGENTA_HARNESS, Items.LIGHT_BLUE_HARNESS, Items.YELLOW_HARNESS, Items.LIME_HARNESS, Items.PINK_HARNESS, Items.GRAY_HARNESS, Items.LIGHT_GRAY_HARNESS, Items.CYAN_HARNESS, Items.PURPLE_HARNESS, Items.BLUE_HARNESS, Items.BROWN_HARNESS, Items.GREEN_HARNESS, Items.RED_HARNESS, Items.BLACK_HARNESS });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 405 */     builder(ItemTags.HAPPY_GHAST_FOOD).add(Items.SNOWBALL);
/* 406 */     builder(ItemTags.HAPPY_GHAST_TEMPT_ITEMS).addTag(ItemTags.HAPPY_GHAST_FOOD).addTag(ItemTags.HARNESSES);
/* 407 */     builder(ItemTags.CAMEL_FOOD).add(Items.CACTUS);
/* 408 */     builder(ItemTags.ARMADILLO_FOOD).add(Items.SPIDER_EYE);
/* 409 */     builder(ItemTags.CHICKEN_FOOD).add((Object[])new Item[] { Items.WHEAT_SEEDS, Items.MELON_SEEDS, Items.PUMPKIN_SEEDS, Items.BEETROOT_SEEDS, Items.TORCHFLOWER_SEEDS, Items.PITCHER_POD });
/*     */     
/* 411 */     builder(ItemTags.FROG_FOOD).add(Items.SLIME_BALL);
/* 412 */     builder(ItemTags.HOGLIN_FOOD).add(Items.CRIMSON_FUNGUS);
/* 413 */     builder(ItemTags.LLAMA_FOOD).add((Object[])new Item[] { Items.WHEAT, Items.HAY_BLOCK });
/* 414 */     builder(ItemTags.LLAMA_TEMPT_ITEMS).add(Items.HAY_BLOCK);
/* 415 */     builder(ItemTags.PANDA_FOOD).add(Items.BAMBOO);
/* 416 */     builder(ItemTags.PANDA_EATS_FROM_GROUND).addTag(ItemTags.PANDA_FOOD).add(Items.CAKE);
/* 417 */     builder(ItemTags.PIG_FOOD).add((Object[])new Item[] { Items.CARROT, Items.POTATO, Items.BEETROOT });
/* 418 */     builder(ItemTags.RABBIT_FOOD).add((Object[])new Item[] { Items.CARROT, Items.GOLDEN_CARROT, Items.DANDELION });
/* 419 */     builder(ItemTags.STRIDER_FOOD).add(Items.WARPED_FUNGUS);
/* 420 */     builder(ItemTags.STRIDER_TEMPT_ITEMS).addTag(ItemTags.STRIDER_FOOD).add(Items.WARPED_FUNGUS_ON_A_STICK);
/* 421 */     builder(ItemTags.TURTLE_FOOD).add(Items.SEAGRASS);
/* 422 */     builder(ItemTags.PARROT_FOOD).add((Object[])new Item[] { Items.WHEAT_SEEDS, Items.MELON_SEEDS, Items.PUMPKIN_SEEDS, Items.BEETROOT_SEEDS, Items.TORCHFLOWER_SEEDS, Items.PITCHER_POD });
/*     */     
/* 424 */     builder(ItemTags.PARROT_POISONOUS_FOOD).add(Items.COOKIE);
/* 425 */     builder(ItemTags.COW_FOOD).add(Items.WHEAT);
/* 426 */     builder(ItemTags.SHEEP_FOOD).add(Items.WHEAT);
/* 427 */     builder(ItemTags.GOAT_FOOD).add(Items.WHEAT);
/* 428 */     builder(ItemTags.MAP_INVISIBILITY_EQUIPMENT).add(Items.CARVED_PUMPKIN);
/* 429 */     builder(ItemTags.GAZE_DISGUISE_EQUIPMENT).add(Items.CARVED_PUMPKIN);
/*     */   }
/*     */   
/*     */   private static class ItemTagBuilder implements ProvidedTagBuilder<Block, Block> {
/*     */     private final ProvidedTagBuilder<Item, Item> parent;
/*     */     
/*     */     public ItemTagBuilder(ProvidedTagBuilder<Item, Item> parent) {
/* 436 */       this.parent = parent;
/*     */     }
/*     */     
/*     */     public ProvidedTagBuilder<Block, Block> add(Block block) {
/* 440 */       this.parent.add(Objects.<Item>requireNonNull(block.asItem()));
/* 441 */       return this;
/*     */     }
/*     */     
/*     */     public ProvidedTagBuilder<Block, Block> addOptional(Block block) {
/* 445 */       this.parent.addOptional(Objects.<Item>requireNonNull(block.asItem()));
/* 446 */       return this;
/*     */     }
/*     */     
/*     */     private static TagKey<Item> getItemTag(TagKey<Block> tag) {
/* 450 */       return TagKey.of(RegistryKeys.ITEM, tag.id());
/*     */     }
/*     */ 
/*     */     
/*     */     public ProvidedTagBuilder<Block, Block> addTag(TagKey<Block> tag) {
/* 455 */       this.parent.addTag(getItemTag(tag));
/* 456 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public ProvidedTagBuilder<Block, Block> addOptionalTag(TagKey<Block> tag) {
/* 461 */       this.parent.addOptionalTag(getItemTag(tag));
/* 462 */       return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\tag\vanilla\VanillaItemTagProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */