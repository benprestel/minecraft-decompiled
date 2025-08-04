/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.BoolArgumentType;
/*     */ import com.mojang.brigadier.arguments.DoubleArgumentType;
/*     */ import com.mojang.brigadier.arguments.FloatArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.arguments.LongArgumentType;
/*     */ import com.mojang.brigadier.arguments.StringArgumentType;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import net.minecraft.command.argument.serialize.ArgumentSerializer;
/*     */ import net.minecraft.command.argument.serialize.ConstantArgumentSerializer;
/*     */ import net.minecraft.command.argument.serialize.DoubleArgumentSerializer;
/*     */ import net.minecraft.command.argument.serialize.FloatArgumentSerializer;
/*     */ import net.minecraft.command.argument.serialize.IntegerArgumentSerializer;
/*     */ import net.minecraft.command.argument.serialize.LongArgumentSerializer;
/*     */ import net.minecraft.command.argument.serialize.StringArgumentSerializer;
/*     */ import net.minecraft.registry.Registry;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ArgumentTypes
/*     */ {
/*     */   private static final Map<Class<?>, ArgumentSerializer<?, ?>> CLASS_MAP = Maps.newHashMap();
/*     */   
/*     */   private static <A extends ArgumentType<?>, T extends ArgumentSerializer.ArgumentTypeProperties<A>> ArgumentSerializer<A, T> register(Registry<ArgumentSerializer<?, ?>> registry, String id, Class<? extends A> clazz, ArgumentSerializer<A, T> serializer) {
/*  31 */     CLASS_MAP.put(clazz, serializer);
/*  32 */     return (ArgumentSerializer<A, T>)Registry.register(registry, id, serializer);
/*     */   }
/*     */   
/*     */   public static ArgumentSerializer<?, ?> register(Registry<ArgumentSerializer<?, ?>> registry) {
/*  36 */     register(registry, "brigadier:bool", BoolArgumentType.class, (ArgumentSerializer<BoolArgumentType, ArgumentSerializer.ArgumentTypeProperties<BoolArgumentType>>)ConstantArgumentSerializer.of(BoolArgumentType::bool));
/*  37 */     register(registry, "brigadier:float", FloatArgumentType.class, (ArgumentSerializer<FloatArgumentType, ArgumentSerializer.ArgumentTypeProperties<FloatArgumentType>>)new FloatArgumentSerializer());
/*  38 */     register(registry, "brigadier:double", DoubleArgumentType.class, (ArgumentSerializer<DoubleArgumentType, ArgumentSerializer.ArgumentTypeProperties<DoubleArgumentType>>)new DoubleArgumentSerializer());
/*  39 */     register(registry, "brigadier:integer", IntegerArgumentType.class, (ArgumentSerializer<IntegerArgumentType, ArgumentSerializer.ArgumentTypeProperties<IntegerArgumentType>>)new IntegerArgumentSerializer());
/*  40 */     register(registry, "brigadier:long", LongArgumentType.class, (ArgumentSerializer<LongArgumentType, ArgumentSerializer.ArgumentTypeProperties<LongArgumentType>>)new LongArgumentSerializer());
/*  41 */     register(registry, "brigadier:string", StringArgumentType.class, (ArgumentSerializer<StringArgumentType, ArgumentSerializer.ArgumentTypeProperties<StringArgumentType>>)new StringArgumentSerializer());
/*  42 */     register(registry, "entity", EntityArgumentType.class, new EntityArgumentType.Serializer());
/*  43 */     register(registry, "game_profile", GameProfileArgumentType.class, (ArgumentSerializer<GameProfileArgumentType, ArgumentSerializer.ArgumentTypeProperties<GameProfileArgumentType>>)ConstantArgumentSerializer.of(GameProfileArgumentType::gameProfile));
/*  44 */     register(registry, "block_pos", BlockPosArgumentType.class, (ArgumentSerializer<BlockPosArgumentType, ArgumentSerializer.ArgumentTypeProperties<BlockPosArgumentType>>)ConstantArgumentSerializer.of(BlockPosArgumentType::blockPos));
/*  45 */     register(registry, "column_pos", ColumnPosArgumentType.class, (ArgumentSerializer<ColumnPosArgumentType, ArgumentSerializer.ArgumentTypeProperties<ColumnPosArgumentType>>)ConstantArgumentSerializer.of(ColumnPosArgumentType::columnPos));
/*  46 */     register(registry, "vec3", Vec3ArgumentType.class, (ArgumentSerializer<Vec3ArgumentType, ArgumentSerializer.ArgumentTypeProperties<Vec3ArgumentType>>)ConstantArgumentSerializer.of(Vec3ArgumentType::vec3));
/*  47 */     register(registry, "vec2", Vec2ArgumentType.class, (ArgumentSerializer<Vec2ArgumentType, ArgumentSerializer.ArgumentTypeProperties<Vec2ArgumentType>>)ConstantArgumentSerializer.of(Vec2ArgumentType::vec2));
/*  48 */     register(registry, "block_state", BlockStateArgumentType.class, (ArgumentSerializer<BlockStateArgumentType, ArgumentSerializer.ArgumentTypeProperties<BlockStateArgumentType>>)ConstantArgumentSerializer.of(BlockStateArgumentType::blockState));
/*  49 */     register(registry, "block_predicate", BlockPredicateArgumentType.class, (ArgumentSerializer<BlockPredicateArgumentType, ArgumentSerializer.ArgumentTypeProperties<BlockPredicateArgumentType>>)ConstantArgumentSerializer.of(BlockPredicateArgumentType::blockPredicate));
/*  50 */     register(registry, "item_stack", ItemStackArgumentType.class, (ArgumentSerializer<ItemStackArgumentType, ArgumentSerializer.ArgumentTypeProperties<ItemStackArgumentType>>)ConstantArgumentSerializer.of(ItemStackArgumentType::itemStack));
/*  51 */     register(registry, "item_predicate", ItemPredicateArgumentType.class, (ArgumentSerializer<ItemPredicateArgumentType, ArgumentSerializer.ArgumentTypeProperties<ItemPredicateArgumentType>>)ConstantArgumentSerializer.of(ItemPredicateArgumentType::itemPredicate));
/*  52 */     register(registry, "color", ColorArgumentType.class, (ArgumentSerializer<ColorArgumentType, ArgumentSerializer.ArgumentTypeProperties<ColorArgumentType>>)ConstantArgumentSerializer.of(ColorArgumentType::color));
/*  53 */     register(registry, "hex_color", HexColorArgumentType.class, (ArgumentSerializer<HexColorArgumentType, ArgumentSerializer.ArgumentTypeProperties<HexColorArgumentType>>)ConstantArgumentSerializer.of(HexColorArgumentType::hexColor));
/*  54 */     register(registry, "component", TextArgumentType.class, (ArgumentSerializer<TextArgumentType, ArgumentSerializer.ArgumentTypeProperties<TextArgumentType>>)ConstantArgumentSerializer.of(TextArgumentType::text));
/*  55 */     register(registry, "style", StyleArgumentType.class, (ArgumentSerializer<StyleArgumentType, ArgumentSerializer.ArgumentTypeProperties<StyleArgumentType>>)ConstantArgumentSerializer.of(StyleArgumentType::style));
/*  56 */     register(registry, "message", MessageArgumentType.class, (ArgumentSerializer<MessageArgumentType, ArgumentSerializer.ArgumentTypeProperties<MessageArgumentType>>)ConstantArgumentSerializer.of(MessageArgumentType::message));
/*  57 */     register(registry, "nbt_compound_tag", NbtCompoundArgumentType.class, (ArgumentSerializer<NbtCompoundArgumentType, ArgumentSerializer.ArgumentTypeProperties<NbtCompoundArgumentType>>)ConstantArgumentSerializer.of(NbtCompoundArgumentType::nbtCompound));
/*  58 */     register(registry, "nbt_tag", NbtElementArgumentType.class, (ArgumentSerializer<NbtElementArgumentType, ArgumentSerializer.ArgumentTypeProperties<NbtElementArgumentType>>)ConstantArgumentSerializer.of(NbtElementArgumentType::nbtElement));
/*  59 */     register(registry, "nbt_path", NbtPathArgumentType.class, (ArgumentSerializer<NbtPathArgumentType, ArgumentSerializer.ArgumentTypeProperties<NbtPathArgumentType>>)ConstantArgumentSerializer.of(NbtPathArgumentType::nbtPath));
/*  60 */     register(registry, "objective", ScoreboardObjectiveArgumentType.class, (ArgumentSerializer<ScoreboardObjectiveArgumentType, ArgumentSerializer.ArgumentTypeProperties<ScoreboardObjectiveArgumentType>>)ConstantArgumentSerializer.of(ScoreboardObjectiveArgumentType::scoreboardObjective));
/*     */     
/*  62 */     register(registry, "objective_criteria", ScoreboardCriterionArgumentType.class, (ArgumentSerializer<ScoreboardCriterionArgumentType, ArgumentSerializer.ArgumentTypeProperties<ScoreboardCriterionArgumentType>>)ConstantArgumentSerializer.of(ScoreboardCriterionArgumentType::scoreboardCriterion));
/*     */     
/*  64 */     register(registry, "operation", OperationArgumentType.class, (ArgumentSerializer<OperationArgumentType, ArgumentSerializer.ArgumentTypeProperties<OperationArgumentType>>)ConstantArgumentSerializer.of(OperationArgumentType::operation));
/*  65 */     register(registry, "particle", ParticleEffectArgumentType.class, (ArgumentSerializer<ParticleEffectArgumentType, ArgumentSerializer.ArgumentTypeProperties<ParticleEffectArgumentType>>)ConstantArgumentSerializer.of(ParticleEffectArgumentType::particleEffect));
/*  66 */     register(registry, "angle", AngleArgumentType.class, (ArgumentSerializer<AngleArgumentType, ArgumentSerializer.ArgumentTypeProperties<AngleArgumentType>>)ConstantArgumentSerializer.of(AngleArgumentType::angle));
/*  67 */     register(registry, "rotation", RotationArgumentType.class, (ArgumentSerializer<RotationArgumentType, ArgumentSerializer.ArgumentTypeProperties<RotationArgumentType>>)ConstantArgumentSerializer.of(RotationArgumentType::rotation));
/*  68 */     register(registry, "scoreboard_slot", ScoreboardSlotArgumentType.class, (ArgumentSerializer<ScoreboardSlotArgumentType, ArgumentSerializer.ArgumentTypeProperties<ScoreboardSlotArgumentType>>)ConstantArgumentSerializer.of(ScoreboardSlotArgumentType::scoreboardSlot));
/*  69 */     register(registry, "score_holder", ScoreHolderArgumentType.class, new ScoreHolderArgumentType.Serializer());
/*  70 */     register(registry, "swizzle", SwizzleArgumentType.class, (ArgumentSerializer<SwizzleArgumentType, ArgumentSerializer.ArgumentTypeProperties<SwizzleArgumentType>>)ConstantArgumentSerializer.of(SwizzleArgumentType::swizzle));
/*  71 */     register(registry, "team", TeamArgumentType.class, (ArgumentSerializer<TeamArgumentType, ArgumentSerializer.ArgumentTypeProperties<TeamArgumentType>>)ConstantArgumentSerializer.of(TeamArgumentType::team));
/*  72 */     register(registry, "item_slot", ItemSlotArgumentType.class, (ArgumentSerializer<ItemSlotArgumentType, ArgumentSerializer.ArgumentTypeProperties<ItemSlotArgumentType>>)ConstantArgumentSerializer.of(ItemSlotArgumentType::itemSlot));
/*  73 */     register(registry, "item_slots", SlotRangeArgumentType.class, (ArgumentSerializer<SlotRangeArgumentType, ArgumentSerializer.ArgumentTypeProperties<SlotRangeArgumentType>>)ConstantArgumentSerializer.of(SlotRangeArgumentType::slotRange));
/*  74 */     register(registry, "resource_location", IdentifierArgumentType.class, (ArgumentSerializer<IdentifierArgumentType, ArgumentSerializer.ArgumentTypeProperties<IdentifierArgumentType>>)ConstantArgumentSerializer.of(IdentifierArgumentType::identifier));
/*  75 */     register(registry, "function", CommandFunctionArgumentType.class, (ArgumentSerializer<CommandFunctionArgumentType, ArgumentSerializer.ArgumentTypeProperties<CommandFunctionArgumentType>>)ConstantArgumentSerializer.of(CommandFunctionArgumentType::commandFunction));
/*  76 */     register(registry, "entity_anchor", EntityAnchorArgumentType.class, (ArgumentSerializer<EntityAnchorArgumentType, ArgumentSerializer.ArgumentTypeProperties<EntityAnchorArgumentType>>)ConstantArgumentSerializer.of(EntityAnchorArgumentType::entityAnchor));
/*  77 */     register(registry, "int_range", NumberRangeArgumentType.IntRangeArgumentType.class, (ArgumentSerializer<NumberRangeArgumentType.IntRangeArgumentType, ArgumentSerializer.ArgumentTypeProperties<NumberRangeArgumentType.IntRangeArgumentType>>)ConstantArgumentSerializer.of(NumberRangeArgumentType::intRange));
/*  78 */     register(registry, "float_range", NumberRangeArgumentType.FloatRangeArgumentType.class, (ArgumentSerializer<NumberRangeArgumentType.FloatRangeArgumentType, ArgumentSerializer.ArgumentTypeProperties<NumberRangeArgumentType.FloatRangeArgumentType>>)ConstantArgumentSerializer.of(NumberRangeArgumentType::floatRange));
/*  79 */     register(registry, "dimension", DimensionArgumentType.class, (ArgumentSerializer<DimensionArgumentType, ArgumentSerializer.ArgumentTypeProperties<DimensionArgumentType>>)ConstantArgumentSerializer.of(DimensionArgumentType::dimension));
/*  80 */     register(registry, "gamemode", GameModeArgumentType.class, (ArgumentSerializer<GameModeArgumentType, ArgumentSerializer.ArgumentTypeProperties<GameModeArgumentType>>)ConstantArgumentSerializer.of(GameModeArgumentType::gameMode));
/*  81 */     register(registry, "time", TimeArgumentType.class, new TimeArgumentType.Serializer());
/*  82 */     register(registry, "resource_or_tag", upcast((Class)RegistryEntryPredicateArgumentType.class), new RegistryEntryPredicateArgumentType.Serializer());
/*  83 */     register(registry, "resource_or_tag_key", upcast((Class)RegistryPredicateArgumentType.class), new RegistryPredicateArgumentType.Serializer());
/*  84 */     register(registry, "resource", upcast((Class)RegistryEntryReferenceArgumentType.class), new RegistryEntryReferenceArgumentType.Serializer());
/*  85 */     register(registry, "resource_key", upcast((Class)RegistryKeyArgumentType.class), new RegistryKeyArgumentType.Serializer());
/*  86 */     register(registry, "resource_selector", upcast((Class)RegistrySelectorArgumentType.class), new RegistrySelectorArgumentType.Serializer());
/*  87 */     register(registry, "template_mirror", BlockMirrorArgumentType.class, (ArgumentSerializer<BlockMirrorArgumentType, ArgumentSerializer.ArgumentTypeProperties<BlockMirrorArgumentType>>)ConstantArgumentSerializer.of(BlockMirrorArgumentType::blockMirror));
/*  88 */     register(registry, "template_rotation", BlockRotationArgumentType.class, (ArgumentSerializer<BlockRotationArgumentType, ArgumentSerializer.ArgumentTypeProperties<BlockRotationArgumentType>>)ConstantArgumentSerializer.of(BlockRotationArgumentType::blockRotation));
/*  89 */     register(registry, "heightmap", HeightmapArgumentType.class, (ArgumentSerializer<HeightmapArgumentType, ArgumentSerializer.ArgumentTypeProperties<HeightmapArgumentType>>)ConstantArgumentSerializer.of(HeightmapArgumentType::heightmap));
/*  90 */     register(registry, "loot_table", RegistryEntryArgumentType.LootTableArgumentType.class, (ArgumentSerializer<RegistryEntryArgumentType.LootTableArgumentType, ArgumentSerializer.ArgumentTypeProperties<RegistryEntryArgumentType.LootTableArgumentType>>)ConstantArgumentSerializer.of(RegistryEntryArgumentType::lootTable));
/*     */     
/*  92 */     register(registry, "loot_predicate", RegistryEntryArgumentType.LootConditionArgumentType.class, (ArgumentSerializer<RegistryEntryArgumentType.LootConditionArgumentType, ArgumentSerializer.ArgumentTypeProperties<RegistryEntryArgumentType.LootConditionArgumentType>>)ConstantArgumentSerializer.of(RegistryEntryArgumentType::lootCondition));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  98 */     register(registry, "loot_modifier", RegistryEntryArgumentType.LootFunctionArgumentType.class, (ArgumentSerializer<RegistryEntryArgumentType.LootFunctionArgumentType, ArgumentSerializer.ArgumentTypeProperties<RegistryEntryArgumentType.LootFunctionArgumentType>>)ConstantArgumentSerializer.of(RegistryEntryArgumentType::lootFunction));
/*     */     
/* 100 */     register(registry, "dialog", RegistryEntryArgumentType.DialogArgumentType.class, (ArgumentSerializer<RegistryEntryArgumentType.DialogArgumentType, ArgumentSerializer.ArgumentTypeProperties<RegistryEntryArgumentType.DialogArgumentType>>)ConstantArgumentSerializer.of(RegistryEntryArgumentType::dialog));
/* 101 */     return register(registry, "uuid", UuidArgumentType.class, (ArgumentSerializer<?, ?>)ConstantArgumentSerializer.of(UuidArgumentType::uuid));
/*     */   }
/*     */   
/*     */   private static <T extends ArgumentType<?>> Class<T> upcast(Class<? super T> clazz) {
/* 105 */     return (Class)clazz;
/*     */   }
/*     */   
/*     */   public static boolean has(Class<?> clazz) {
/* 109 */     return CLASS_MAP.containsKey(clazz);
/*     */   }
/*     */   
/*     */   public static <A extends ArgumentType<?>> ArgumentSerializer<A, ?> get(A argumentType) {
/* 113 */     ArgumentSerializer<?, ?> argumentSerializer = CLASS_MAP.get(argumentType.getClass());
/* 114 */     if (argumentSerializer == null) {
/* 115 */       throw new IllegalArgumentException(String.format(Locale.ROOT, "Unrecognized argument type %s (%s)", new Object[] { argumentType, argumentType.getClass() }));
/*     */     }
/* 117 */     return (ArgumentSerializer)argumentSerializer;
/*     */   }
/*     */ 
/*     */   
/*     */   public static <A extends ArgumentType<?>> ArgumentSerializer.ArgumentTypeProperties<A> getArgumentTypeProperties(A argumentType) {
/* 122 */     return get(argumentType).getArgumentTypeProperties((ArgumentType)argumentType);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ArgumentTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */