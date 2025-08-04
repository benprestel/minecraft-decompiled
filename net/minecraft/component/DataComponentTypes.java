/*     */ package net.minecraft.component;
/*     */ import com.mojang.serialization.Codec;
/*     */ import net.minecraft.component.type.AttributeModifiersComponent;
/*     */ import net.minecraft.component.type.BeesComponent;
/*     */ import net.minecraft.component.type.BlockPredicatesComponent;
/*     */ import net.minecraft.component.type.ChargedProjectilesComponent;
/*     */ import net.minecraft.component.type.ConsumableComponent;
/*     */ import net.minecraft.component.type.ContainerComponent;
/*     */ import net.minecraft.component.type.CustomModelDataComponent;
/*     */ import net.minecraft.component.type.DamageResistantComponent;
/*     */ import net.minecraft.component.type.DeathProtectionComponent;
/*     */ import net.minecraft.component.type.DyedColorComponent;
/*     */ import net.minecraft.component.type.EnchantableComponent;
/*     */ import net.minecraft.component.type.InstrumentComponent;
/*     */ import net.minecraft.component.type.ItemEnchantmentsComponent;
/*     */ import net.minecraft.component.type.LodestoneTrackerComponent;
/*     */ import net.minecraft.component.type.LoreComponent;
/*     */ import net.minecraft.component.type.NbtComponent;
/*     */ import net.minecraft.component.type.OminousBottleAmplifierComponent;
/*     */ import net.minecraft.component.type.PotionContentsComponent;
/*     */ import net.minecraft.component.type.RepairableComponent;
/*     */ import net.minecraft.component.type.SuspiciousStewEffectsComponent;
/*     */ import net.minecraft.component.type.TooltipDisplayComponent;
/*     */ import net.minecraft.component.type.WeaponComponent;
/*     */ import net.minecraft.component.type.WrittenBookContentComponent;
/*     */ import net.minecraft.entity.decoration.painting.PaintingVariant;
/*     */ import net.minecraft.entity.passive.AxolotlEntity;
/*     */ import net.minecraft.entity.passive.CatVariant;
/*     */ import net.minecraft.entity.passive.FoxEntity;
/*     */ import net.minecraft.entity.passive.FrogVariant;
/*     */ import net.minecraft.entity.passive.HorseColor;
/*     */ import net.minecraft.entity.passive.LlamaEntity;
/*     */ import net.minecraft.entity.passive.ParrotEntity;
/*     */ import net.minecraft.entity.passive.TropicalFishEntity;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Rarity;
/*     */ import net.minecraft.util.Unit;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ 
/*     */ public class DataComponentTypes {
/*     */   public static final ComponentType<NbtComponent> CUSTOM_DATA;
/*     */   public static final ComponentType<Integer> MAX_STACK_SIZE;
/*     */   public static final ComponentType<Integer> MAX_DAMAGE;
/*     */   public static final ComponentType<Integer> DAMAGE;
/*     */   public static final ComponentType<Unit> UNBREAKABLE;
/*     */   public static final ComponentType<Text> CUSTOM_NAME;
/*     */   public static final ComponentType<Text> ITEM_NAME;
/*     */   public static final ComponentType<Identifier> ITEM_MODEL;
/*     */   public static final ComponentType<LoreComponent> LORE;
/*     */   public static final ComponentType<Rarity> RARITY;
/*     */   public static final ComponentType<ItemEnchantmentsComponent> ENCHANTMENTS;
/*     */   public static final ComponentType<BlockPredicatesComponent> CAN_PLACE_ON;
/*     */   public static final ComponentType<BlockPredicatesComponent> CAN_BREAK;
/*     */   public static final ComponentType<AttributeModifiersComponent> ATTRIBUTE_MODIFIERS;
/*     */   public static final ComponentType<CustomModelDataComponent> CUSTOM_MODEL_DATA;
/*     */   public static final ComponentType<TooltipDisplayComponent> TOOLTIP_DISPLAY;
/*     */   public static final ComponentType<Integer> REPAIR_COST;
/*     */   public static final ComponentType<Unit> CREATIVE_SLOT_LOCK;
/*     */   public static final ComponentType<Boolean> ENCHANTMENT_GLINT_OVERRIDE;
/*     */   public static final ComponentType<Unit> INTANGIBLE_PROJECTILE;
/*     */   public static final ComponentType<FoodComponent> FOOD;
/*     */   public static final ComponentType<ConsumableComponent> CONSUMABLE;
/*     */   public static final ComponentType<UseRemainderComponent> USE_REMAINDER;
/*     */   public static final ComponentType<UseCooldownComponent> USE_COOLDOWN;
/*     */   public static final ComponentType<DamageResistantComponent> DAMAGE_RESISTANT;
/*     */   public static final ComponentType<ToolComponent> TOOL;
/*     */   public static final ComponentType<WeaponComponent> WEAPON;
/*     */   public static final ComponentType<EnchantableComponent> ENCHANTABLE;
/*     */   public static final ComponentType<EquippableComponent> EQUIPPABLE;
/*     */   public static final ComponentType<RepairableComponent> REPAIRABLE;
/*     */   public static final ComponentType<Unit> GLIDER;
/*     */   public static final ComponentType<Identifier> TOOLTIP_STYLE;
/*     */   public static final ComponentType<DeathProtectionComponent> DEATH_PROTECTION;
/*     */   public static final ComponentType<BlocksAttacksComponent> BLOCKS_ATTACKS;
/*     */   public static final ComponentType<ItemEnchantmentsComponent> STORED_ENCHANTMENTS;
/*     */   public static final ComponentType<DyedColorComponent> DYED_COLOR;
/*     */   public static final ComponentType<MapColorComponent> MAP_COLOR;
/*     */   public static final ComponentType<MapIdComponent> MAP_ID;
/*     */   public static final ComponentType<MapDecorationsComponent> MAP_DECORATIONS;
/*     */   public static final ComponentType<MapPostProcessingComponent> MAP_POST_PROCESSING;
/*     */   public static final ComponentType<ChargedProjectilesComponent> CHARGED_PROJECTILES;
/*     */   public static final ComponentType<BundleContentsComponent> BUNDLE_CONTENTS;
/*     */   public static final ComponentType<PotionContentsComponent> POTION_CONTENTS;
/*     */   public static final ComponentType<Float> POTION_DURATION_SCALE;
/*     */   public static final ComponentType<SuspiciousStewEffectsComponent> SUSPICIOUS_STEW_EFFECTS;
/*     */   public static final ComponentType<WritableBookContentComponent> WRITABLE_BOOK_CONTENT;
/*     */   public static final ComponentType<WrittenBookContentComponent> WRITTEN_BOOK_CONTENT;
/*     */   public static final ComponentType<ArmorTrim> TRIM;
/*  94 */   static final CodecCache CACHE = new CodecCache(512); public static final ComponentType<DebugStickStateComponent> DEBUG_STICK_STATE; public static final ComponentType<NbtComponent> ENTITY_DATA; public static final ComponentType<NbtComponent> BUCKET_ENTITY_DATA; public static final ComponentType<NbtComponent> BLOCK_ENTITY_DATA; public static final ComponentType<InstrumentComponent> INSTRUMENT; public static final ComponentType<ProvidesTrimMaterialComponent> PROVIDES_TRIM_MATERIAL; public static final ComponentType<OminousBottleAmplifierComponent> OMINOUS_BOTTLE_AMPLIFIER; public static final ComponentType<JukeboxPlayableComponent> JUKEBOX_PLAYABLE; public static final ComponentType<TagKey<BannerPattern>> PROVIDES_BANNER_PATTERNS; public static final ComponentType<List<RegistryKey<Recipe<?>>>> RECIPES; public static final ComponentType<LodestoneTrackerComponent> LODESTONE_TRACKER; public static final ComponentType<FireworkExplosionComponent> FIREWORK_EXPLOSION; public static final ComponentType<FireworksComponent> FIREWORKS; public static final ComponentType<ProfileComponent> PROFILE; public static final ComponentType<Identifier> NOTE_BLOCK_SOUND; public static final ComponentType<BannerPatternsComponent> BANNER_PATTERNS; public static final ComponentType<DyeColor> BASE_COLOR; public static final ComponentType<Sherds> POT_DECORATIONS; public static final ComponentType<ContainerComponent> CONTAINER; public static final ComponentType<BlockStateComponent> BLOCK_STATE; public static final ComponentType<BeesComponent> BEES; public static final ComponentType<ContainerLock> LOCK; public static final ComponentType<ContainerLootComponent> CONTAINER_LOOT; public static final ComponentType<RegistryEntry<SoundEvent>> BREAK_SOUND; static { CUSTOM_DATA = register("custom_data", builder -> builder.codec(NbtComponent.CODEC));
/*     */     
/*  96 */     MAX_STACK_SIZE = register("max_stack_size", builder -> builder.codec(Codecs.rangedInt(1, 99)).packetCodec(PacketCodecs.VAR_INT));
/*     */     
/*  98 */     MAX_DAMAGE = register("max_damage", builder -> builder.codec(Codecs.POSITIVE_INT).packetCodec(PacketCodecs.VAR_INT));
/*  99 */     DAMAGE = register("damage", builder -> builder.codec(Codecs.NON_NEGATIVE_INT).packetCodec(PacketCodecs.VAR_INT));
/* 100 */     UNBREAKABLE = register("unbreakable", builder -> builder.codec(Unit.CODEC).packetCodec(Unit.PACKET_CODEC));
/*     */     
/* 102 */     CUSTOM_NAME = register("custom_name", builder -> builder.codec(TextCodecs.CODEC).packetCodec(TextCodecs.REGISTRY_PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 105 */     ITEM_NAME = register("item_name", builder -> builder.codec(TextCodecs.CODEC).packetCodec(TextCodecs.REGISTRY_PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 108 */     ITEM_MODEL = register("item_model", builder -> builder.codec(Identifier.CODEC).packetCodec(Identifier.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 111 */     LORE = register("lore", builder -> builder.codec(LoreComponent.CODEC).packetCodec(LoreComponent.PACKET_CODEC).cache());
/*     */     
/* 113 */     RARITY = register("rarity", builder -> builder.codec(Rarity.CODEC).packetCodec(Rarity.PACKET_CODEC));
/*     */     
/* 115 */     ENCHANTMENTS = register("enchantments", builder -> builder.codec(ItemEnchantmentsComponent.CODEC).packetCodec(ItemEnchantmentsComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 118 */     CAN_PLACE_ON = register("can_place_on", builder -> builder.codec(BlockPredicatesComponent.CODEC).packetCodec(BlockPredicatesComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 121 */     CAN_BREAK = register("can_break", builder -> builder.codec(BlockPredicatesComponent.CODEC).packetCodec(BlockPredicatesComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 124 */     ATTRIBUTE_MODIFIERS = register("attribute_modifiers", builder -> builder.codec(AttributeModifiersComponent.CODEC).packetCodec(AttributeModifiersComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 127 */     CUSTOM_MODEL_DATA = register("custom_model_data", builder -> builder.codec(CustomModelDataComponent.CODEC).packetCodec(CustomModelDataComponent.PACKET_CODEC));
/*     */ 
/*     */     
/* 130 */     TOOLTIP_DISPLAY = register("tooltip_display", builder -> builder.codec(TooltipDisplayComponent.CODEC).packetCodec(TooltipDisplayComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 133 */     REPAIR_COST = register("repair_cost", builder -> builder.codec(Codecs.NON_NEGATIVE_INT).packetCodec(PacketCodecs.VAR_INT));
/*     */     
/* 135 */     CREATIVE_SLOT_LOCK = register("creative_slot_lock", builder -> builder.packetCodec(Unit.PACKET_CODEC));
/*     */     
/* 137 */     ENCHANTMENT_GLINT_OVERRIDE = register("enchantment_glint_override", builder -> builder.codec((Codec)Codec.BOOL).packetCodec(PacketCodecs.BOOLEAN));
/*     */     
/* 139 */     INTANGIBLE_PROJECTILE = register("intangible_projectile", builder -> builder.codec(Unit.CODEC));
/*     */     
/* 141 */     FOOD = register("food", builder -> builder.codec(FoodComponent.CODEC).packetCodec(FoodComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 144 */     CONSUMABLE = register("consumable", builder -> builder.codec(ConsumableComponent.CODEC).packetCodec(ConsumableComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 147 */     USE_REMAINDER = register("use_remainder", builder -> builder.codec(UseRemainderComponent.CODEC).packetCodec(UseRemainderComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 150 */     USE_COOLDOWN = register("use_cooldown", builder -> builder.codec(UseCooldownComponent.CODEC).packetCodec(UseCooldownComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 153 */     DAMAGE_RESISTANT = register("damage_resistant", builder -> builder.codec(DamageResistantComponent.CODEC).packetCodec(DamageResistantComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 156 */     TOOL = register("tool", builder -> builder.codec(ToolComponent.CODEC).packetCodec(ToolComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 159 */     WEAPON = register("weapon", builder -> builder.codec(WeaponComponent.CODEC).packetCodec(WeaponComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 162 */     ENCHANTABLE = register("enchantable", builder -> builder.codec(EnchantableComponent.CODEC).packetCodec(EnchantableComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 165 */     EQUIPPABLE = register("equippable", builder -> builder.codec(EquippableComponent.CODEC).packetCodec(EquippableComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 168 */     REPAIRABLE = register("repairable", builder -> builder.codec(RepairableComponent.CODEC).packetCodec(RepairableComponent.PACKET_CODEC).cache());
/*     */     
/* 170 */     GLIDER = register("glider", builder -> builder.codec(Unit.CODEC).packetCodec(Unit.PACKET_CODEC));
/*     */     
/* 172 */     TOOLTIP_STYLE = register("tooltip_style", builder -> builder.codec(Identifier.CODEC).packetCodec(Identifier.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 175 */     DEATH_PROTECTION = register("death_protection", builder -> builder.codec(DeathProtectionComponent.CODEC).packetCodec(DeathProtectionComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 178 */     BLOCKS_ATTACKS = register("blocks_attacks", builder -> builder.codec(BlocksAttacksComponent.CODEC).packetCodec(BlocksAttacksComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 181 */     STORED_ENCHANTMENTS = register("stored_enchantments", builder -> builder.codec(ItemEnchantmentsComponent.CODEC).packetCodec(ItemEnchantmentsComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 184 */     DYED_COLOR = register("dyed_color", builder -> builder.codec(DyedColorComponent.CODEC).packetCodec(DyedColorComponent.PACKET_CODEC));
/*     */ 
/*     */     
/* 187 */     MAP_COLOR = register("map_color", builder -> builder.codec(MapColorComponent.CODEC).packetCodec(MapColorComponent.PACKET_CODEC));
/*     */ 
/*     */     
/* 190 */     MAP_ID = register("map_id", builder -> builder.codec(MapIdComponent.CODEC).packetCodec(MapIdComponent.PACKET_CODEC));
/*     */ 
/*     */     
/* 193 */     MAP_DECORATIONS = register("map_decorations", builder -> builder.codec(MapDecorationsComponent.CODEC).cache());
/*     */ 
/*     */     
/* 196 */     MAP_POST_PROCESSING = register("map_post_processing", builder -> builder.packetCodec(MapPostProcessingComponent.PACKET_CODEC));
/*     */ 
/*     */     
/* 199 */     CHARGED_PROJECTILES = register("charged_projectiles", builder -> builder.codec(ChargedProjectilesComponent.CODEC).packetCodec(ChargedProjectilesComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 202 */     BUNDLE_CONTENTS = register("bundle_contents", builder -> builder.codec(BundleContentsComponent.CODEC).packetCodec(BundleContentsComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 205 */     POTION_CONTENTS = register("potion_contents", builder -> builder.codec(PotionContentsComponent.CODEC).packetCodec(PotionContentsComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 208 */     POTION_DURATION_SCALE = register("potion_duration_scale", builder -> builder.codec(Codecs.NON_NEGATIVE_FLOAT).packetCodec(PacketCodecs.FLOAT).cache());
/*     */ 
/*     */     
/* 211 */     SUSPICIOUS_STEW_EFFECTS = register("suspicious_stew_effects", builder -> builder.codec(SuspiciousStewEffectsComponent.CODEC).packetCodec(SuspiciousStewEffectsComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 214 */     WRITABLE_BOOK_CONTENT = register("writable_book_content", builder -> builder.codec(WritableBookContentComponent.CODEC).packetCodec(WritableBookContentComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 217 */     WRITTEN_BOOK_CONTENT = register("written_book_content", builder -> builder.codec(WrittenBookContentComponent.CODEC).packetCodec(WrittenBookContentComponent.PACKET_CODEC).cache());
/*     */     
/* 219 */     TRIM = register("trim", builder -> builder.codec(ArmorTrim.CODEC).packetCodec(ArmorTrim.PACKET_CODEC).cache());
/*     */     
/* 221 */     DEBUG_STICK_STATE = register("debug_stick_state", builder -> builder.codec(DebugStickStateComponent.CODEC).cache());
/*     */ 
/*     */     
/* 224 */     ENTITY_DATA = register("entity_data", builder -> builder.codec(NbtComponent.CODEC_WITH_ID).packetCodec(NbtComponent.PACKET_CODEC));
/*     */ 
/*     */     
/* 227 */     BUCKET_ENTITY_DATA = register("bucket_entity_data", builder -> builder.codec(NbtComponent.CODEC).packetCodec(NbtComponent.PACKET_CODEC));
/*     */ 
/*     */     
/* 230 */     BLOCK_ENTITY_DATA = register("block_entity_data", builder -> builder.codec(NbtComponent.CODEC_WITH_ID).packetCodec(NbtComponent.PACKET_CODEC));
/*     */ 
/*     */     
/* 233 */     INSTRUMENT = register("instrument", builder -> builder.codec(InstrumentComponent.CODEC).packetCodec(InstrumentComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 236 */     PROVIDES_TRIM_MATERIAL = register("provides_trim_material", builder -> builder.codec(ProvidesTrimMaterialComponent.CODEC).packetCodec(ProvidesTrimMaterialComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 239 */     OMINOUS_BOTTLE_AMPLIFIER = register("ominous_bottle_amplifier", builder -> builder.codec(OminousBottleAmplifierComponent.CODEC).packetCodec(OminousBottleAmplifierComponent.PACKET_CODEC));
/*     */ 
/*     */     
/* 242 */     JUKEBOX_PLAYABLE = register("jukebox_playable", builder -> builder.codec(JukeboxPlayableComponent.CODEC).packetCodec(JukeboxPlayableComponent.PACKET_CODEC));
/*     */ 
/*     */ 
/*     */     
/* 246 */     PROVIDES_BANNER_PATTERNS = register("provides_banner_patterns", builder -> builder.codec(TagKey.codec(RegistryKeys.BANNER_PATTERN)).packetCodec(TagKey.packetCodec(RegistryKeys.BANNER_PATTERN)).cache());
/*     */     
/* 248 */     RECIPES = register("recipes", builder -> builder.codec(Recipe.KEY_CODEC.listOf()).cache());
/*     */     
/* 250 */     LODESTONE_TRACKER = register("lodestone_tracker", builder -> builder.codec(LodestoneTrackerComponent.CODEC).packetCodec(LodestoneTrackerComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 253 */     FIREWORK_EXPLOSION = register("firework_explosion", builder -> builder.codec(FireworkExplosionComponent.CODEC).packetCodec(FireworkExplosionComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 256 */     FIREWORKS = register("fireworks", builder -> builder.codec(FireworksComponent.CODEC).packetCodec(FireworksComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 259 */     PROFILE = register("profile", builder -> builder.codec(ProfileComponent.CODEC).packetCodec(ProfileComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 262 */     NOTE_BLOCK_SOUND = register("note_block_sound", builder -> builder.codec(Identifier.CODEC).packetCodec(Identifier.PACKET_CODEC));
/*     */ 
/*     */     
/* 265 */     BANNER_PATTERNS = register("banner_patterns", builder -> builder.codec(BannerPatternsComponent.CODEC).packetCodec(BannerPatternsComponent.PACKET_CODEC).cache());
/*     */     
/* 267 */     BASE_COLOR = register("base_color", builder -> builder.codec((Codec)DyeColor.CODEC).packetCodec(DyeColor.PACKET_CODEC));
/*     */     
/* 269 */     POT_DECORATIONS = register("pot_decorations", builder -> builder.codec(Sherds.CODEC).packetCodec(Sherds.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 272 */     CONTAINER = register("container", builder -> builder.codec(ContainerComponent.CODEC).packetCodec(ContainerComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 275 */     BLOCK_STATE = register("block_state", builder -> builder.codec(BlockStateComponent.CODEC).packetCodec(BlockStateComponent.PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 278 */     BEES = register("bees", builder -> builder.codec(BeesComponent.CODEC).packetCodec(BeesComponent.PACKET_CODEC).cache());
/*     */     
/* 280 */     LOCK = register("lock", builder -> builder.codec(ContainerLock.CODEC));
/* 281 */     CONTAINER_LOOT = register("container_loot", builder -> builder.codec(ContainerLootComponent.CODEC));
/*     */     
/* 283 */     BREAK_SOUND = register("break_sound", builder -> builder.codec(SoundEvent.ENTRY_CODEC).packetCodec(SoundEvent.ENTRY_PACKET_CODEC).cache());
/*     */ 
/*     */     
/* 286 */     VILLAGER_VARIANT = register("villager/variant", builder -> builder.codec(VillagerType.CODEC).packetCodec(VillagerType.PACKET_CODEC));
/*     */ 
/*     */     
/* 289 */     WOLF_VARIANT = register("wolf/variant", builder -> builder.codec(WolfVariant.ENTRY_CODEC).packetCodec(WolfVariant.ENTRY_PACKET_CODEC));
/*     */ 
/*     */     
/* 292 */     WOLF_SOUND_VARIANT = register("wolf/sound_variant", builder -> builder.codec(WolfSoundVariant.ENTRY_CODEC).packetCodec(WolfSoundVariant.PACKET_CODEC));
/*     */     
/* 294 */     WOLF_COLLAR = register("wolf/collar", builder -> builder.codec((Codec)DyeColor.CODEC).packetCodec(DyeColor.PACKET_CODEC));
/*     */     
/* 296 */     FOX_VARIANT = register("fox/variant", builder -> builder.codec((Codec)FoxEntity.Variant.CODEC).packetCodec(FoxEntity.Variant.PACKET_CODEC));
/*     */ 
/*     */     
/* 299 */     SALMON_SIZE = register("salmon/size", builder -> builder.codec((Codec)SalmonEntity.Variant.CODEC).packetCodec(SalmonEntity.Variant.PACKET_CODEC));
/*     */ 
/*     */     
/* 302 */     PARROT_VARIANT = register("parrot/variant", builder -> builder.codec(ParrotEntity.Variant.CODEC).packetCodec(ParrotEntity.Variant.PACKET_CODEC));
/*     */ 
/*     */     
/* 305 */     TROPICAL_FISH_PATTERN = register("tropical_fish/pattern", builder -> builder.codec(TropicalFishEntity.Pattern.CODEC).packetCodec(TropicalFishEntity.Pattern.PACKET_CODEC));
/*     */ 
/*     */     
/* 308 */     TROPICAL_FISH_BASE_COLOR = register("tropical_fish/base_color", builder -> builder.codec((Codec)DyeColor.CODEC).packetCodec(DyeColor.PACKET_CODEC));
/*     */ 
/*     */     
/* 311 */     TROPICAL_FISH_PATTERN_COLOR = register("tropical_fish/pattern_color", builder -> builder.codec((Codec)DyeColor.CODEC).packetCodec(DyeColor.PACKET_CODEC));
/*     */ 
/*     */     
/* 314 */     MOOSHROOM_VARIANT = register("mooshroom/variant", builder -> builder.codec(MooshroomEntity.Variant.CODEC).packetCodec(MooshroomEntity.Variant.PACKET_CODEC));
/*     */ 
/*     */     
/* 317 */     RABBIT_VARIANT = register("rabbit/variant", builder -> builder.codec(RabbitEntity.Variant.CODEC).packetCodec(RabbitEntity.Variant.PACKET_CODEC));
/*     */ 
/*     */     
/* 320 */     PIG_VARIANT = register("pig/variant", builder -> builder.codec(PigVariant.ENTRY_CODEC).packetCodec(PigVariant.ENTRY_PACKET_CODEC));
/*     */ 
/*     */     
/* 323 */     COW_VARIANT = register("cow/variant", builder -> builder.codec(CowVariant.ENTRY_CODEC).packetCodec(CowVariant.ENTRY_PACKET_CODEC));
/*     */ 
/*     */ 
/*     */     
/* 327 */     CHICKEN_VARIANT = register("chicken/variant", builder -> builder.codec(LazyRegistryEntryReference.createCodec(RegistryKeys.CHICKEN_VARIANT, ChickenVariant.ENTRY_CODEC)).packetCodec(LazyRegistryEntryReference.createPacketCodec(RegistryKeys.CHICKEN_VARIANT, ChickenVariant.ENTRY_PACKET_CODEC)));
/*     */ 
/*     */ 
/*     */     
/* 331 */     FROG_VARIANT = register("frog/variant", builder -> builder.codec(FrogVariant.ENTRY_CODEC).packetCodec(FrogVariant.PACKET_CODEC));
/*     */ 
/*     */     
/* 334 */     HORSE_VARIANT = register("horse/variant", builder -> builder.codec(HorseColor.CODEC).packetCodec(HorseColor.PACKET_CODEC));
/*     */ 
/*     */     
/* 337 */     PAINTING_VARIANT = register("painting/variant", builder -> builder.codec(PaintingVariant.ENTRY_CODEC).packetCodec(PaintingVariant.ENTRY_PACKET_CODEC));
/*     */ 
/*     */     
/* 340 */     LLAMA_VARIANT = register("llama/variant", builder -> builder.codec(LlamaEntity.Variant.CODEC).packetCodec(LlamaEntity.Variant.PACKET_CODEC));
/*     */ 
/*     */     
/* 343 */     AXOLOTL_VARIANT = register("axolotl/variant", builder -> builder.codec(AxolotlEntity.Variant.CODEC).packetCodec(AxolotlEntity.Variant.PACKET_CODEC));
/*     */ 
/*     */     
/* 346 */     CAT_VARIANT = register("cat/variant", builder -> builder.codec(CatVariant.ENTRY_CODEC).packetCodec(CatVariant.PACKET_CODEC));
/*     */     
/* 348 */     CAT_COLLAR = register("cat/collar", builder -> builder.codec((Codec)DyeColor.CODEC).packetCodec(DyeColor.PACKET_CODEC));
/* 349 */     SHEEP_COLOR = register("sheep/color", builder -> builder.codec((Codec)DyeColor.CODEC).packetCodec(DyeColor.PACKET_CODEC));
/*     */     
/* 351 */     SHULKER_COLOR = register("shulker/color", builder -> builder.codec((Codec)DyeColor.CODEC).packetCodec(DyeColor.PACKET_CODEC)); } public static final ComponentType<RegistryEntry<VillagerType>> VILLAGER_VARIANT; public static final ComponentType<RegistryEntry<WolfVariant>> WOLF_VARIANT; public static final ComponentType<RegistryEntry<WolfSoundVariant>> WOLF_SOUND_VARIANT; public static final ComponentType<DyeColor> WOLF_COLLAR; public static final ComponentType<FoxEntity.Variant> FOX_VARIANT; public static final ComponentType<SalmonEntity.Variant> SALMON_SIZE; public static final ComponentType<ParrotEntity.Variant> PARROT_VARIANT; public static final ComponentType<TropicalFishEntity.Pattern> TROPICAL_FISH_PATTERN; public static final ComponentType<DyeColor> TROPICAL_FISH_BASE_COLOR; public static final ComponentType<DyeColor> TROPICAL_FISH_PATTERN_COLOR; public static final ComponentType<MooshroomEntity.Variant> MOOSHROOM_VARIANT; public static final ComponentType<RabbitEntity.Variant> RABBIT_VARIANT; public static final ComponentType<RegistryEntry<PigVariant>> PIG_VARIANT; public static final ComponentType<RegistryEntry<CowVariant>> COW_VARIANT; public static final ComponentType<LazyRegistryEntryReference<ChickenVariant>> CHICKEN_VARIANT; public static final ComponentType<RegistryEntry<FrogVariant>> FROG_VARIANT; public static final ComponentType<HorseColor> HORSE_VARIANT; public static final ComponentType<RegistryEntry<PaintingVariant>> PAINTING_VARIANT; public static final ComponentType<LlamaEntity.Variant> LLAMA_VARIANT; public static final ComponentType<AxolotlEntity.Variant> AXOLOTL_VARIANT; public static final ComponentType<RegistryEntry<CatVariant>> CAT_VARIANT; public static final ComponentType<DyeColor> CAT_COLLAR; public static final ComponentType<DyeColor> SHEEP_COLOR; public static final ComponentType<DyeColor> SHULKER_COLOR; public static final ComponentMap DEFAULT_ITEM_COMPONENTS = ComponentMap.builder().<Integer>add(MAX_STACK_SIZE, Integer.valueOf(64)).<LoreComponent>add(LORE, LoreComponent.DEFAULT).<ItemEnchantmentsComponent>add(ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT).<Integer>add(REPAIR_COST, Integer.valueOf(0)).<AttributeModifiersComponent>add(ATTRIBUTE_MODIFIERS, AttributeModifiersComponent.DEFAULT).<Rarity>add(RARITY, Rarity.COMMON).add(BREAK_SOUND, SoundEvents.ENTITY_ITEM_BREAK).<TooltipDisplayComponent>add(TOOLTIP_DISPLAY, TooltipDisplayComponent.DEFAULT).build();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ComponentType<?> getDefault(Registry<ComponentType<?>> registry) {
/* 365 */     return CUSTOM_DATA;
/*     */   }
/*     */   
/*     */   private static <T> ComponentType<T> register(String id, UnaryOperator<ComponentType.Builder<T>> builderOperator) {
/* 369 */     return (ComponentType<T>)Registry.register(Registries.DATA_COMPONENT_TYPE, id, ((ComponentType.Builder)builderOperator.apply(ComponentType.builder())).build());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\DataComponentTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */