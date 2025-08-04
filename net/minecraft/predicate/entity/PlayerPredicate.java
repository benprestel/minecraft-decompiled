/*     */ package net.minecraft.predicate.entity;
/*     */ import com.google.common.base.Suppliers;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.datafixers.util.Function7;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2BooleanMaps;
/*     */ import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.advancement.AdvancementEntry;
/*     */ import net.minecraft.advancement.AdvancementProgress;
/*     */ import net.minecraft.advancement.PlayerAdvancementTracker;
/*     */ import net.minecraft.advancement.criterion.CriterionProgress;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.projectile.ProjectileUtil;
/*     */ import net.minecraft.predicate.NumberRange;
/*     */ import net.minecraft.recipe.Recipe;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.ServerAdvancementLoader;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.network.ServerRecipeBook;
/*     */ import net.minecraft.stat.ServerStatHandler;
/*     */ import net.minecraft.stat.Stat;
/*     */ import net.minecraft.stat.StatHandler;
/*     */ import net.minecraft.stat.StatType;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.hit.EntityHitResult;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.GameModeList;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class PlayerPredicate extends Record implements EntitySubPredicate {
/*     */   private final NumberRange.IntRange experienceLevel;
/*     */   private final GameModeList gameMode;
/*     */   private final List<StatMatcher<?>> stats;
/*     */   private final Object2BooleanMap<RegistryKey<Recipe<?>>> recipes;
/*     */   private final Map<Identifier, AdvancementPredicate> advancements;
/*     */   private final Optional<EntityPredicate> lookingAt;
/*     */   private final Optional<InputPredicate> input;
/*     */   public static final int LOOKING_AT_DISTANCE = 100;
/*     */   public static final MapCodec<PlayerPredicate> CODEC;
/*     */   
/*     */   static {
/*  57 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)NumberRange.IntRange.CODEC.optionalFieldOf("level", NumberRange.IntRange.ANY).forGetter(PlayerPredicate::experienceLevel), (App)GameModeList.CODEC.optionalFieldOf("gamemode", GameModeList.ALL).forGetter(PlayerPredicate::gameMode), (App)StatMatcher.CODEC.listOf().optionalFieldOf("stats", List.of()).forGetter(PlayerPredicate::stats), (App)Codecs.object2BooleanMap(Recipe.KEY_CODEC).optionalFieldOf("recipes", Object2BooleanMaps.emptyMap()).forGetter(PlayerPredicate::recipes), (App)Codec.unboundedMap(Identifier.CODEC, AdvancementPredicate.CODEC).optionalFieldOf("advancements", Map.of()).forGetter(PlayerPredicate::advancements), (App)EntityPredicate.CODEC.optionalFieldOf("looking_at").forGetter(PlayerPredicate::lookingAt), (App)InputPredicate.CODEC.optionalFieldOf("input").forGetter(PlayerPredicate::input)).apply((Applicative)instance, PlayerPredicate::new));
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
/*     */   public boolean test(Entity entity, ServerWorld world, @Nullable Vec3d pos) {
/*     */     ServerPlayerEntity serverPlayerEntity;
/*  73 */     if (entity instanceof ServerPlayerEntity) { serverPlayerEntity = (ServerPlayerEntity)entity; }
/*  74 */     else { return false; }
/*  75 */      if (!this.experienceLevel.test(serverPlayerEntity.experienceLevel))
/*  76 */       return false; 
/*  77 */     if (!this.gameMode.contains(serverPlayerEntity.getGameMode())) {
/*  78 */       return false;
/*     */     }
/*  80 */     ServerStatHandler serverStatHandler = serverPlayerEntity.getStatHandler();
/*     */     
/*  82 */     for (StatMatcher<?> statMatcher : this.stats) {
/*  83 */       if (!statMatcher.test((StatHandler)serverStatHandler)) {
/*  84 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  88 */     ServerRecipeBook serverRecipeBook = serverPlayerEntity.getRecipeBook();
/*     */     
/*  90 */     for (ObjectIterator<Object2BooleanMap.Entry<RegistryKey<Recipe<?>>>> objectIterator = this.recipes.object2BooleanEntrySet().iterator(); objectIterator.hasNext(); ) { Object2BooleanMap.Entry<RegistryKey<Recipe<?>>> entry = objectIterator.next();
/*  91 */       if (serverRecipeBook.isUnlocked((RegistryKey)entry.getKey()) != entry.getBooleanValue()) {
/*  92 */         return false;
/*     */       } }
/*     */ 
/*     */     
/*  96 */     if (!this.advancements.isEmpty()) {
/*  97 */       PlayerAdvancementTracker playerAdvancementTracker = serverPlayerEntity.getAdvancementTracker();
/*  98 */       ServerAdvancementLoader serverAdvancementLoader = serverPlayerEntity.getServer().getAdvancementLoader();
/*     */       
/* 100 */       for (Map.Entry<Identifier, AdvancementPredicate> entry2 : this.advancements.entrySet()) {
/* 101 */         AdvancementEntry advancementEntry = serverAdvancementLoader.get(entry2.getKey());
/* 102 */         if (advancementEntry == null || !((AdvancementPredicate)entry2.getValue()).test(playerAdvancementTracker.getProgress(advancementEntry))) {
/* 103 */           return false;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 108 */     if (this.lookingAt.isPresent()) {
/* 109 */       Vec3d vec3d = serverPlayerEntity.getEyePos();
/* 110 */       Vec3d vec3d2 = serverPlayerEntity.getRotationVec(1.0F);
/* 111 */       Vec3d vec3d3 = vec3d.add(vec3d2.x * 100.0D, vec3d2.y * 100.0D, vec3d2.z * 100.0D);
/*     */       
/* 113 */       EntityHitResult entityHitResult = ProjectileUtil.getEntityCollision((World)serverPlayerEntity.getWorld(), (Entity)serverPlayerEntity, vec3d, vec3d3, (new Box(vec3d, vec3d3)).expand(1.0D), hitEntity -> !hitEntity.isSpectator(), 0.0F);
/*     */       
/* 115 */       if (entityHitResult == null || entityHitResult.getType() != HitResult.Type.ENTITY) {
/* 116 */         return false;
/*     */       }
/*     */       
/* 119 */       Entity entity2 = entityHitResult.getEntity();
/* 120 */       if (!((EntityPredicate)this.lookingAt.get()).test(serverPlayerEntity, entity2) || !serverPlayerEntity.canSee(entity2)) {
/* 121 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 125 */     return !(this.input.isPresent() && !((InputPredicate)this.input.get()).matches(serverPlayerEntity.getPlayerInput()));
/*     */   } public PlayerPredicate(NumberRange.IntRange experienceLevel, GameModeList gameModeList, List<StatMatcher<?>> list, Object2BooleanMap<RegistryKey<Recipe<?>>> recipes, Map<Identifier, AdvancementPredicate> advancements, Optional<EntityPredicate> optional, Optional<InputPredicate> optional2) { this.experienceLevel = experienceLevel; this.gameMode = gameModeList; this.stats = list; this.recipes = recipes; this.advancements = advancements; this.lookingAt = optional; this.input = optional2; } public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/PlayerPredicate;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/PlayerPredicate;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate; }
/*     */   public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/PlayerPredicate;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate;
/*     */     //   0	8	1	object	Ljava/lang/Object; }
/*     */   public NumberRange.IntRange experienceLevel() { return this.experienceLevel; }
/*     */   public GameModeList gameMode() { return this.gameMode; }
/* 131 */   public MapCodec<PlayerPredicate> getCodec() { return EntitySubPredicateTypes.PLAYER; } public List<StatMatcher<?>> stats() { return this.stats; } public Object2BooleanMap<RegistryKey<Recipe<?>>> recipes() { return this.recipes; } public Map<Identifier, AdvancementPredicate> advancements() { return this.advancements; }
/*     */   public Optional<EntityPredicate> lookingAt() { return this.lookingAt; }
/*     */   public Optional<InputPredicate> input() { return this.input; }
/*     */   private static final class AdvancementCriteriaPredicate extends Record implements AdvancementPredicate { private final Object2BooleanMap<String> criteria; public static final Codec<AdvancementCriteriaPredicate> CODEC = Codecs.object2BooleanMap((Codec)Codec.STRING).xmap(AdvancementCriteriaPredicate::new, AdvancementCriteriaPredicate::criteria);
/*     */     AdvancementCriteriaPredicate(Object2BooleanMap<String> criteria) {
/*     */       this.criteria = criteria;
/*     */     }
/*     */     public boolean test(AdvancementProgress advancementProgress) {
/* 139 */       for (ObjectIterator<Object2BooleanMap.Entry<String>> objectIterator = this.criteria.object2BooleanEntrySet().iterator(); objectIterator.hasNext(); ) { Object2BooleanMap.Entry<String> entry = objectIterator.next();
/* 140 */         CriterionProgress criterionProgress = advancementProgress.getCriterionProgress((String)entry.getKey());
/* 141 */         if (criterionProgress == null || criterionProgress.isObtained() != entry.getBooleanValue()) {
/* 142 */           return false;
/*     */         } }
/*     */ 
/*     */       
/* 146 */       return true;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/PlayerPredicate$AdvancementCriteriaPredicate;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate$AdvancementCriteriaPredicate;
/*     */     }
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/PlayerPredicate$AdvancementCriteriaPredicate;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate$AdvancementCriteriaPredicate;
/*     */     }
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/PlayerPredicate$AdvancementCriteriaPredicate;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate$AdvancementCriteriaPredicate;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     public Object2BooleanMap<String> criteria() {
/*     */       return this.criteria;
/*     */     } }
/*     */   private static interface AdvancementPredicate extends Predicate<AdvancementProgress> { public static final Codec<AdvancementPredicate> CODEC;
/*     */     static {
/*     */       CODEC = Codec.either(PlayerPredicate.CompletedAdvancementPredicate.CODEC, PlayerPredicate.AdvancementCriteriaPredicate.CODEC).xmap(Either::unwrap, predicate -> {
/*     */             if (predicate instanceof PlayerPredicate.CompletedAdvancementPredicate) {
/*     */               PlayerPredicate.CompletedAdvancementPredicate completedAdvancementPredicate = (PlayerPredicate.CompletedAdvancementPredicate)predicate;
/*     */               return (Function)Either.left(completedAdvancementPredicate);
/*     */             } 
/*     */             if (predicate instanceof PlayerPredicate.AdvancementCriteriaPredicate) {
/*     */               PlayerPredicate.AdvancementCriteriaPredicate advancementCriteriaPredicate = (PlayerPredicate.AdvancementCriteriaPredicate)predicate;
/*     */               return (Function)Either.right(advancementCriteriaPredicate);
/*     */             } 
/*     */             throw new UnsupportedOperationException();
/*     */           });
/*     */     } }
/*     */   public static class Builder { private NumberRange.IntRange experienceLevel = NumberRange.IntRange.ANY; private GameModeList gameMode = GameModeList.ALL; private final ImmutableList.Builder<PlayerPredicate.StatMatcher<?>> stats = ImmutableList.builder(); private final Object2BooleanMap<RegistryKey<Recipe<?>>> recipes = (Object2BooleanMap<RegistryKey<Recipe<?>>>)new Object2BooleanOpenHashMap(); private final Map<Identifier, PlayerPredicate.AdvancementPredicate> advancements = Maps.newHashMap(); private Optional<EntityPredicate> lookingAt = Optional.empty(); private Optional<InputPredicate> input = Optional.empty();
/*     */     public static Builder create() {
/* 175 */       return new Builder();
/*     */     }
/*     */     
/*     */     public Builder experienceLevel(NumberRange.IntRange experienceLevel) {
/* 179 */       this.experienceLevel = experienceLevel;
/* 180 */       return this;
/*     */     }
/*     */     
/*     */     public <T> Builder stat(StatType<T> statType, RegistryEntry.Reference<T> value, NumberRange.IntRange range) {
/* 184 */       this.stats.add(new PlayerPredicate.StatMatcher<>(statType, (RegistryEntry<T>)value, range));
/* 185 */       return this;
/*     */     }
/*     */     
/*     */     public Builder recipe(RegistryKey<Recipe<?>> recipeKey, boolean unlocked) {
/* 189 */       this.recipes.put(recipeKey, unlocked);
/* 190 */       return this;
/*     */     }
/*     */     
/*     */     public Builder gameMode(GameModeList gameMode) {
/* 194 */       this.gameMode = gameMode;
/* 195 */       return this;
/*     */     }
/*     */     
/*     */     public Builder lookingAt(EntityPredicate.Builder lookingAt) {
/* 199 */       this.lookingAt = Optional.of(lookingAt.build());
/* 200 */       return this;
/*     */     }
/*     */     
/*     */     public Builder advancement(Identifier id, boolean done) {
/* 204 */       this.advancements.put(id, new PlayerPredicate.CompletedAdvancementPredicate(done));
/* 205 */       return this;
/*     */     }
/*     */     
/*     */     public Builder advancement(Identifier id, Map<String, Boolean> criteria) {
/* 209 */       this.advancements.put(id, new PlayerPredicate.AdvancementCriteriaPredicate((Object2BooleanMap<String>)new Object2BooleanOpenHashMap(criteria)));
/* 210 */       return this;
/*     */     }
/*     */     
/*     */     public Builder input(InputPredicate input) {
/* 214 */       this.input = Optional.of(input);
/* 215 */       return this;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public PlayerPredicate build()
/*     */     {
/* 252 */       return new PlayerPredicate(this.experienceLevel, this.gameMode, (List<PlayerPredicate.StatMatcher<?>>)this.stats.build(), this.recipes, this.advancements, this.lookingAt, this.input); } } private static final class CompletedAdvancementPredicate extends Record implements AdvancementPredicate { private final boolean done; public static final Codec<CompletedAdvancementPredicate> CODEC = Codec.BOOL.xmap(CompletedAdvancementPredicate::new, CompletedAdvancementPredicate::done); CompletedAdvancementPredicate(boolean done) { this.done = done; } public boolean test(AdvancementProgress advancementProgress) { return (advancementProgress.isDone() == this.done); } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/PlayerPredicate$CompletedAdvancementPredicate;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate$CompletedAdvancementPredicate; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/PlayerPredicate$CompletedAdvancementPredicate;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate$CompletedAdvancementPredicate; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/PlayerPredicate$CompletedAdvancementPredicate;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate$CompletedAdvancementPredicate;
/* 252 */       //   0	8	1	object	Ljava/lang/Object; } public boolean done() { return this.done; } } private static final class StatMatcher<T> extends Record { public boolean test(StatHandler statHandler) { return this.range.test(statHandler.getStat(this.stat.get())); }
/*     */ 
/*     */     
/*     */     private final StatType<T> type;
/*     */     private final RegistryEntry<T> value;
/*     */     private final NumberRange.IntRange range;
/*     */     private final Supplier<Stat<T>> stat;
/*     */     public static final Codec<StatMatcher<?>> CODEC = Registries.STAT_TYPE.getCodec().dispatch(StatMatcher::type, StatMatcher::createCodec);
/*     */     
/*     */     public StatMatcher(StatType<T> type, RegistryEntry<T> value, NumberRange.IntRange range) {
/*     */       this(type, value, range, (Supplier<Stat<T>>)Suppliers.memoize(() -> statType.getOrCreateStat(registryEntry.value())));
/*     */     }
/*     */     
/*     */     private static <T> MapCodec<StatMatcher<T>> createCodec(StatType<T> type) {
/*     */       return RecordCodecBuilder.mapCodec(instance -> instance.group((App)statType.getRegistry().getEntryCodec().fieldOf("stat").forGetter(StatMatcher::value), (App)NumberRange.IntRange.CODEC.optionalFieldOf("value", NumberRange.IntRange.ANY).forGetter(StatMatcher::range)).apply((Applicative)instance, ()));
/*     */     }
/*     */     
/*     */     private StatMatcher(StatType<T> statType, RegistryEntry<T> registryEntry, NumberRange.IntRange intRange, Supplier<Stat<T>> supplier) {
/*     */       this.type = statType;
/*     */       this.value = registryEntry;
/*     */       this.range = intRange;
/*     */       this.stat = supplier;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/entity/PlayerPredicate$StatMatcher;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate$StatMatcher;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate$StatMatcher<TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/entity/PlayerPredicate$StatMatcher;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate$StatMatcher;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate$StatMatcher<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/entity/PlayerPredicate$StatMatcher;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate$StatMatcher;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/predicate/entity/PlayerPredicate$StatMatcher<TT;>;
/*     */     }
/*     */     
/*     */     public StatType<T> type() {
/*     */       return this.type;
/*     */     }
/*     */     
/*     */     public RegistryEntry<T> value() {
/*     */       return this.value;
/*     */     }
/*     */     
/*     */     public NumberRange.IntRange range() {
/*     */       return this.range;
/*     */     }
/*     */     
/*     */     public Supplier<Stat<T>> stat() {
/*     */       return this.stat;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\PlayerPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */