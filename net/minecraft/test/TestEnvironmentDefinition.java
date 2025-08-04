/*     */ package net.minecraft.test;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryElementCodec;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.function.CommandFunction;
/*     */ import net.minecraft.server.function.CommandFunctionManager;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public interface TestEnvironmentDefinition {
/*     */   public static final Codec<TestEnvironmentDefinition> CODEC;
/*  26 */   public static final Codec<RegistryEntry<TestEnvironmentDefinition>> ENTRY_CODEC = (Codec<RegistryEntry<TestEnvironmentDefinition>>)RegistryElementCodec.of(RegistryKeys.TEST_ENVIRONMENT, CODEC); static { CODEC = Registries.TEST_ENVIRONMENT_DEFINITION_TYPE.getCodec().dispatch(TestEnvironmentDefinition::getCodec, codec -> codec); }
/*     */ 
/*     */   
/*     */   static MapCodec<? extends TestEnvironmentDefinition> registerAndGetDefault(Registry<MapCodec<? extends TestEnvironmentDefinition>> registry) {
/*  30 */     Registry.register(registry, "all_of", AllOf.CODEC);
/*  31 */     Registry.register(registry, "game_rules", GameRules.CODEC);
/*  32 */     Registry.register(registry, "time_of_day", TimeOfDay.CODEC);
/*  33 */     Registry.register(registry, "weather", Weather.CODEC);
/*  34 */     return (MapCodec<? extends TestEnvironmentDefinition>)Registry.register(registry, "function", Function.CODEC);
/*     */   }
/*     */   default void teardown(ServerWorld world) {}
/*     */   
/*     */   void setup(ServerWorld paramServerWorld);
/*     */   
/*     */   MapCodec<? extends TestEnvironmentDefinition> getCodec();
/*     */   
/*     */   public static final class AllOf extends Record implements TestEnvironmentDefinition { private final List<RegistryEntry<TestEnvironmentDefinition>> definitions;
/*     */     public static final MapCodec<AllOf> CODEC;
/*     */     
/*     */     static {
/*  46 */       CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)TestEnvironmentDefinition.ENTRY_CODEC.listOf().fieldOf("definitions").forGetter(AllOf::definitions)).apply((Applicative)instance, AllOf::new));
/*     */     }
/*     */ 
/*     */     
/*     */     public AllOf(TestEnvironmentDefinition... definitionTypes) {
/*  51 */       this(Arrays.<TestEnvironmentDefinition>stream(definitionTypes).map(RegistryEntry::of).toList());
/*     */     }
/*     */ 
/*     */     
/*     */     public void setup(ServerWorld world) {
/*  56 */       this.definitions.forEach(definition -> ((TestEnvironmentDefinition)definition.value()).setup(serverWorld));
/*     */     }
/*     */ 
/*     */     
/*     */     public void teardown(ServerWorld world) {
/*  61 */       this.definitions.forEach(definition -> ((TestEnvironmentDefinition)definition.value()).teardown(serverWorld));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public AllOf(List<RegistryEntry<TestEnvironmentDefinition>> list) {
/*     */       this.definitions = list;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/test/TestEnvironmentDefinition$AllOf;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$AllOf;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/test/TestEnvironmentDefinition$AllOf;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$AllOf;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/test/TestEnvironmentDefinition$AllOf;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$AllOf;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public List<RegistryEntry<TestEnvironmentDefinition>> definitions() {
/*     */       return this.definitions;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public MapCodec<AllOf> getCodec()
/*     */     {
/* 244 */       return CODEC; } } public static final class Function extends Record implements TestEnvironmentDefinition { private final Optional<Identifier> setupFunction; private final Optional<Identifier> teardownFunction; private static final Logger LOGGER = LogUtils.getLogger(); public static final MapCodec<Function> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Identifier.CODEC.optionalFieldOf("setup").forGetter(Function::setupFunction), (App)Identifier.CODEC.optionalFieldOf("teardown").forGetter(Function::teardownFunction)).apply((Applicative)instance, Function::new)); } public void setup(ServerWorld world) { this.setupFunction.ifPresent(functionId -> executeFunction(serverWorld, functionId)); } public void teardown(ServerWorld world) { this.teardownFunction.ifPresent(functionId -> executeFunction(serverWorld, functionId)); } private static void executeFunction(ServerWorld world, Identifier functionId) { MinecraftServer minecraftServer = world.getServer(); CommandFunctionManager commandFunctionManager = minecraftServer.getCommandFunctionManager(); Optional<CommandFunction<ServerCommandSource>> optional = commandFunctionManager.getFunction(functionId); if (optional.isPresent()) { ServerCommandSource serverCommandSource = minecraftServer.getCommandSource().withLevel(2).withSilent().withWorld(world); commandFunctionManager.execute(optional.get(), serverCommandSource); } else { LOGGER.error("Test Batch failed for non-existent function {}", functionId); }  } public MapCodec<Function> getCodec() { return CODEC; } public Function(Optional<Identifier> optional, Optional<Identifier> optional2) { this.setupFunction = optional; this.teardownFunction = optional2; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/test/TestEnvironmentDefinition$Function;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$Function; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/test/TestEnvironmentDefinition$Function;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$Function; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/test/TestEnvironmentDefinition$Function;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$Function;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public Optional<Identifier> setupFunction() { return this.setupFunction; } public Optional<Identifier> teardownFunction() { return this.teardownFunction; } } public static final class GameRules extends Record implements TestEnvironmentDefinition { private final List<RuleValue<Boolean, net.minecraft.world.GameRules.BooleanRule>> boolRules; private final List<RuleValue<Integer, net.minecraft.world.GameRules.IntRule>> intRules; public static final MapCodec<GameRules> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RuleValue.<S, net.minecraft.world.GameRules.BooleanRule>createCodec(net.minecraft.world.GameRules.BooleanRule.class, (Codec<S>)Codec.BOOL).listOf().fieldOf("bool_rules").forGetter(GameRules::boolRules), (App)RuleValue.<S, net.minecraft.world.GameRules.IntRule>createCodec(net.minecraft.world.GameRules.IntRule.class, (Codec<S>)Codec.INT).listOf().fieldOf("int_rules").forGetter(GameRules::intRules)).apply((Applicative)instance, GameRules::new)); } public void setup(ServerWorld world) { net.minecraft.world.GameRules gameRules = world.getGameRules(); MinecraftServer minecraftServer = world.getServer(); for (RuleValue<Boolean, net.minecraft.world.GameRules.BooleanRule> ruleValue : this.boolRules) ((net.minecraft.world.GameRules.BooleanRule)gameRules.get(ruleValue.key())).set(((Boolean)ruleValue.value()).booleanValue(), minecraftServer);  for (RuleValue<Integer, net.minecraft.world.GameRules.IntRule> ruleValue : this.intRules) ((net.minecraft.world.GameRules.IntRule)gameRules.get(ruleValue.key())).set(((Integer)ruleValue.value()).intValue(), minecraftServer);  } public void teardown(ServerWorld world) { net.minecraft.world.GameRules gameRules = world.getGameRules(); MinecraftServer minecraftServer = world.getServer(); for (RuleValue<Boolean, net.minecraft.world.GameRules.BooleanRule> ruleValue : this.boolRules) ((net.minecraft.world.GameRules.BooleanRule)gameRules.get(ruleValue.key())).setValue((net.minecraft.world.GameRules.BooleanRule)net.minecraft.world.GameRules.getRuleType(ruleValue.key()).createRule(), minecraftServer);  for (RuleValue<Integer, net.minecraft.world.GameRules.IntRule> ruleValue : this.intRules) ((net.minecraft.world.GameRules.IntRule)gameRules.get(ruleValue.key())).setValue((net.minecraft.world.GameRules.IntRule)net.minecraft.world.GameRules.getRuleType(ruleValue.key()).createRule(), minecraftServer);  } public MapCodec<GameRules> getCodec() { return CODEC; } public static <S, T extends net.minecraft.world.GameRules.Rule<T>> RuleValue<S, T> ruleValue(net.minecraft.world.GameRules.Key<T> key, S value) { return new RuleValue<>(key, value); } public GameRules(List<RuleValue<Boolean, net.minecraft.world.GameRules.BooleanRule>> list, List<RuleValue<Integer, net.minecraft.world.GameRules.IntRule>> list2) { this.boolRules = list; this.intRules = list2; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/test/TestEnvironmentDefinition$GameRules;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/test/TestEnvironmentDefinition$GameRules;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/test/TestEnvironmentDefinition$GameRules;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public List<RuleValue<Boolean, net.minecraft.world.GameRules.BooleanRule>> boolRules() { return this.boolRules; } public List<RuleValue<Integer, net.minecraft.world.GameRules.IntRule>> intRules() { return this.intRules; } public static final class RuleValue<S, T extends net.minecraft.world.GameRules.Rule<T>> extends Record { private final net.minecraft.world.GameRules.Key<T> key; private final S value; public RuleValue(net.minecraft.world.GameRules.Key<T> key, S object) { this.key = key; this.value = object; } public static <S, T extends net.minecraft.world.GameRules.Rule<T>> Codec<RuleValue<S, T>> createCodec(Class<T> ruleClass, Codec<S> valueCodec) { return RecordCodecBuilder.create(instance -> instance.group((App)net.minecraft.world.GameRules.createKeyCodec(class_).fieldOf("rule").forGetter(RuleValue::key), (App)codec.fieldOf("value").forGetter(RuleValue::value)).apply((Applicative)instance, RuleValue::new)); } public final String toString() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> toString : (Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;)Ljava/lang/String;
/*     */         //   6: areturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;
/*     */         // Local variable type table:
/*     */         //   start	length	slot	name	signature
/*     */         //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue<TS;TT;>; } public final int hashCode() { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: <illegal opcode> hashCode : (Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;)I
/*     */         //   6: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;
/*     */         // Local variable type table:
/*     */         //   start	length	slot	name	signature
/*     */         //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue<TS;TT;>; } public final boolean equals(Object object) { // Byte code:
/*     */         //   0: aload_0
/*     */         //   1: aload_1
/*     */         //   2: <illegal opcode> equals : (Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;Ljava/lang/Object;)Z
/*     */         //   7: ireturn
/*     */         // Local variable table:
/*     */         //   start	length	slot	name	descriptor
/*     */         //   0	8	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;
/*     */         //   0	8	1	object	Ljava/lang/Object;
/*     */         // Local variable type table:
/*     */         //   start	length	slot	name	signature
/*     */         //   0	8	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue<TS;TT;>; } public net.minecraft.world.GameRules.Key<T> key() { return this.key; } public S value() { return this.value; } } } public static final class RuleValue<S, T extends net.minecraft.world.GameRules.Rule<T>> extends Record { private final net.minecraft.world.GameRules.Key<T> key; private final S value; public RuleValue(net.minecraft.world.GameRules.Key<T> key, S object) { this.key = key; this.value = object; } public static <S, T extends net.minecraft.world.GameRules.Rule<T>> Codec<RuleValue<S, T>> createCodec(Class<T> ruleClass, Codec<S> valueCodec) { return RecordCodecBuilder.create(instance -> instance.group((App)net.minecraft.world.GameRules.createKeyCodec(class_).fieldOf("rule").forGetter(RuleValue::key), (App)codec.fieldOf("value").forGetter(RuleValue::value)).apply((Applicative)instance, RuleValue::new)); } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue<TS;TT;>; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue<TS;TT;>; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$GameRules$RuleValue<TS;TT;>; } public net.minecraft.world.GameRules.Key<T> key() { return this.key; } public S value() { return this.value; } } public static final class TimeOfDay extends Record implements TestEnvironmentDefinition { private final int time; public static final MapCodec<TimeOfDay> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codecs.NON_NEGATIVE_INT.fieldOf("time").forGetter(TimeOfDay::time)).apply((Applicative)instance, TimeOfDay::new)); } public void setup(ServerWorld world) { world.setTimeOfDay(this.time); } public MapCodec<TimeOfDay> getCodec() { return CODEC; } public TimeOfDay(int i) { this.time = i; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/test/TestEnvironmentDefinition$TimeOfDay;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$TimeOfDay; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/test/TestEnvironmentDefinition$TimeOfDay;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$TimeOfDay; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/test/TestEnvironmentDefinition$TimeOfDay;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$TimeOfDay;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public int time() { return this.time; } } public static final class Weather extends Record implements TestEnvironmentDefinition { private final State weather; public static final MapCodec<Weather> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)State.CODEC.fieldOf("weather").forGetter(Weather::weather)).apply((Applicative)instance, Weather::new)); } public void setup(ServerWorld world) { this.weather.apply(world); } public void teardown(ServerWorld world) { world.resetWeather(); } public MapCodec<Weather> getCodec() { return CODEC; } public Weather(State state) { this.weather = state; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/test/TestEnvironmentDefinition$Weather;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$Weather; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/test/TestEnvironmentDefinition$Weather;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$Weather; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/test/TestEnvironmentDefinition$Weather;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/test/TestEnvironmentDefinition$Weather;
/* 244 */       //   0	8	1	object	Ljava/lang/Object; } public State weather() { return this.weather; } public enum State implements StringIdentifiable { CLEAR("clear", 100000, 0, false, false), RAIN("rain", 0, 100000, true, false), THUNDER("thunder", 0, 100000, true, true); public static final Codec<State> CODEC = (Codec<State>)StringIdentifiable.createCodec(State::values); private final String name; private final int clearDuration; public String asString() { return this.name; } private final int rainDuration; private final boolean raining; private final boolean thundering; State(String name, int clearDuration, int rainDuration, boolean raining, boolean thundering) { this.name = name; this.clearDuration = clearDuration; this.rainDuration = rainDuration; this.raining = raining; this.thundering = thundering; } void apply(ServerWorld world) { world.setWeather(this.clearDuration, this.rainDuration, this.raining, this.thundering); } static {  } } } public enum State implements StringIdentifiable { CLEAR("clear", 100000, 0, false, false), RAIN("rain", 0, 100000, true, false), THUNDER("thunder", 0, 100000, true, true); public static final Codec<State> CODEC = (Codec<State>)StringIdentifiable.createCodec(State::values); private final String name; private final int clearDuration; private final int rainDuration; private final boolean raining; private final boolean thundering; State(String name, int clearDuration, int rainDuration, boolean raining, boolean thundering) { this.name = name; this.clearDuration = clearDuration; this.rainDuration = rainDuration; this.raining = raining; this.thundering = thundering; } void apply(ServerWorld world) { world.setWeather(this.clearDuration, this.rainDuration, this.raining, this.thundering); } public String asString() { return this.name; }
/*     */ 
/*     */     
/*     */     static {
/*     */     
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestEnvironmentDefinition.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */