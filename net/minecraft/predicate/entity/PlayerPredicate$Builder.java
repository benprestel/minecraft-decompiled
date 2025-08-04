/*     */ package net.minecraft.predicate.entity;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Maps;
/*     */ import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.predicate.NumberRange;
/*     */ import net.minecraft.recipe.Recipe;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.stat.StatType;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.world.GameModeList;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Builder
/*     */ {
/*     */   private NumberRange.IntRange experienceLevel = NumberRange.IntRange.ANY;
/*     */   private GameModeList gameMode = GameModeList.ALL;
/*     */   private final ImmutableList.Builder<PlayerPredicate.StatMatcher<?>> stats = ImmutableList.builder();
/*     */   private final Object2BooleanMap<RegistryKey<Recipe<?>>> recipes = (Object2BooleanMap<RegistryKey<Recipe<?>>>)new Object2BooleanOpenHashMap();
/*     */   private final Map<Identifier, PlayerPredicate.AdvancementPredicate> advancements = Maps.newHashMap();
/*     */   private Optional<EntityPredicate> lookingAt = Optional.empty();
/*     */   private Optional<InputPredicate> input = Optional.empty();
/*     */   
/*     */   public static Builder create() {
/* 175 */     return new Builder();
/*     */   }
/*     */   
/*     */   public Builder experienceLevel(NumberRange.IntRange experienceLevel) {
/* 179 */     this.experienceLevel = experienceLevel;
/* 180 */     return this;
/*     */   }
/*     */   
/*     */   public <T> Builder stat(StatType<T> statType, RegistryEntry.Reference<T> value, NumberRange.IntRange range) {
/* 184 */     this.stats.add(new PlayerPredicate.StatMatcher<>(statType, (RegistryEntry<T>)value, range));
/* 185 */     return this;
/*     */   }
/*     */   
/*     */   public Builder recipe(RegistryKey<Recipe<?>> recipeKey, boolean unlocked) {
/* 189 */     this.recipes.put(recipeKey, unlocked);
/* 190 */     return this;
/*     */   }
/*     */   
/*     */   public Builder gameMode(GameModeList gameMode) {
/* 194 */     this.gameMode = gameMode;
/* 195 */     return this;
/*     */   }
/*     */   
/*     */   public Builder lookingAt(EntityPredicate.Builder lookingAt) {
/* 199 */     this.lookingAt = Optional.of(lookingAt.build());
/* 200 */     return this;
/*     */   }
/*     */   
/*     */   public Builder advancement(Identifier id, boolean done) {
/* 204 */     this.advancements.put(id, new PlayerPredicate.CompletedAdvancementPredicate(done));
/* 205 */     return this;
/*     */   }
/*     */   
/*     */   public Builder advancement(Identifier id, Map<String, Boolean> criteria) {
/* 209 */     this.advancements.put(id, new PlayerPredicate.AdvancementCriteriaPredicate((Object2BooleanMap<String>)new Object2BooleanOpenHashMap(criteria)));
/* 210 */     return this;
/*     */   }
/*     */   
/*     */   public Builder input(InputPredicate input) {
/* 214 */     this.input = Optional.of(input);
/* 215 */     return this;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PlayerPredicate build() {
/* 252 */     return new PlayerPredicate(this.experienceLevel, this.gameMode, (List<PlayerPredicate.StatMatcher<?>>)this.stats.build(), this.recipes, this.advancements, this.lookingAt, this.input);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\PlayerPredicate$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */