/*     */ package net.minecraft.command;
/*     */ 
/*     */ import com.google.common.base.CharMatcher;
/*     */ import com.google.common.base.Strings;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public interface CommandSource
/*     */ {
/*     */   public static final CharMatcher SUGGESTION_MATCH_PREFIX = CharMatcher.anyOf("._/");
/*     */   
/*     */   default Collection<String> getChatSuggestions() {
/*  35 */     return getPlayerNames();
/*     */   }
/*     */   
/*     */   default Collection<String> getEntitySuggestions() {
/*  39 */     return Collections.emptyList();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default Collection<RelativePosition> getBlockPositionSuggestions() {
/*  49 */     return Collections.singleton(RelativePosition.ZERO_WORLD);
/*     */   }
/*     */   
/*     */   default Collection<RelativePosition> getPositionSuggestions() {
/*  53 */     return Collections.singleton(RelativePosition.ZERO_WORLD);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default void suggestIdentifiers(RegistryWrapper<?> registry, SuggestedIdType suggestedIdType, SuggestionsBuilder builder) {
/*  63 */     if (suggestedIdType.canSuggestTags()) {
/*  64 */       suggestIdentifiers(registry.streamTagKeys().map(TagKey::id), builder, "#");
/*     */     }
/*     */     
/*  67 */     if (suggestedIdType.canSuggestElements()) {
/*  68 */       suggestIdentifiers(registry.streamKeys().map(RegistryKey::getValue), builder);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder, RegistryKey<? extends Registry<?>> registryRef, SuggestedIdType suggestedIdType) {
/*  75 */     Object object = context.getSource(); if (object instanceof CommandSource) { CommandSource commandSource = (CommandSource)object;
/*  76 */       return commandSource.listIdSuggestions(registryRef, suggestedIdType, builder, context); }
/*  77 */      return builder.buildFuture();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <T> void forEachMatching(Iterable<T> candidates, String remaining, Function<T, Identifier> identifier, Consumer<T> action) {
/*  85 */     boolean bl = (remaining.indexOf(':') > -1);
/*     */     
/*  87 */     for (T object : candidates) {
/*  88 */       Identifier identifier2 = identifier.apply(object);
/*  89 */       if (bl) {
/*  90 */         String string = identifier2.toString();
/*  91 */         if (shouldSuggest(remaining, string))
/*  92 */           action.accept(object);  continue;
/*     */       } 
/*  94 */       if (shouldSuggest(remaining, identifier2.getNamespace()) || (identifier2.getNamespace().equals("minecraft") && shouldSuggest(remaining, identifier2.getPath())))
/*     */       {
/*  96 */         action.accept(object);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   static <T> void forEachMatching(Iterable<T> candidates, String remaining, String prefix, Function<T, Identifier> identifier, Consumer<T> action) {
/* 102 */     if (remaining.isEmpty()) {
/* 103 */       candidates.forEach(action);
/*     */     } else {
/* 105 */       String string = Strings.commonPrefix(remaining, prefix);
/* 106 */       if (!string.isEmpty()) {
/* 107 */         String string2 = remaining.substring(string.length());
/* 108 */         forEachMatching(candidates, string2, identifier, action);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   static CompletableFuture<Suggestions> suggestIdentifiers(Iterable<Identifier> candidates, SuggestionsBuilder builder, String prefix) {
/* 114 */     String string = builder.getRemaining().toLowerCase(Locale.ROOT);
/* 115 */     forEachMatching(candidates, string, prefix, id -> id, id -> suggestionsBuilder.suggest(string + string));
/* 116 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   static CompletableFuture<Suggestions> suggestIdentifiers(Stream<Identifier> candidates, SuggestionsBuilder builder, String prefix) {
/* 120 */     Objects.requireNonNull(candidates); return suggestIdentifiers(candidates::iterator, builder, prefix);
/*     */   }
/*     */   
/*     */   static CompletableFuture<Suggestions> suggestIdentifiers(Iterable<Identifier> candidates, SuggestionsBuilder builder) {
/* 124 */     String string = builder.getRemaining().toLowerCase(Locale.ROOT);
/* 125 */     forEachMatching(candidates, string, id -> id, id -> suggestionsBuilder.suggest(id.toString()));
/* 126 */     return builder.buildFuture();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static <T> CompletableFuture<Suggestions> suggestFromIdentifier(Iterable<T> candidates, SuggestionsBuilder builder, Function<T, Identifier> identifier, Function<T, Message> tooltip) {
/* 132 */     String string = builder.getRemaining().toLowerCase(Locale.ROOT);
/* 133 */     forEachMatching(candidates, string, identifier, object -> suggestionsBuilder.suggest(((Identifier)function.apply(object)).toString(), function2.apply(object)));
/* 134 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   static CompletableFuture<Suggestions> suggestIdentifiers(Stream<Identifier> candidates, SuggestionsBuilder builder) {
/* 138 */     Objects.requireNonNull(candidates); return suggestIdentifiers(candidates::iterator, builder);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static <T> CompletableFuture<Suggestions> suggestFromIdentifier(Stream<T> candidates, SuggestionsBuilder builder, Function<T, Identifier> identifier, Function<T, Message> tooltip) {
/* 144 */     Objects.requireNonNull(candidates); return suggestFromIdentifier(candidates::iterator, builder, identifier, tooltip);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static CompletableFuture<Suggestions> suggestPositions(String remaining, Collection<RelativePosition> candidates, SuggestionsBuilder builder, Predicate<String> predicate) {
/* 150 */     List<String> list = Lists.newArrayList();
/* 151 */     if (Strings.isNullOrEmpty(remaining)) {
/* 152 */       for (RelativePosition relativePosition : candidates) {
/* 153 */         String string = relativePosition.x + " " + relativePosition.x + " " + relativePosition.y;
/* 154 */         if (predicate.test(string)) {
/* 155 */           list.add(relativePosition.x);
/* 156 */           list.add(relativePosition.x + " " + relativePosition.x);
/* 157 */           list.add(string);
/*     */         } 
/*     */       } 
/*     */     } else {
/* 161 */       String[] strings = remaining.split(" ");
/* 162 */       if (strings.length == 1) {
/* 163 */         for (RelativePosition relativePosition2 : candidates) {
/* 164 */           String string2 = strings[0] + " " + strings[0] + " " + relativePosition2.y;
/* 165 */           if (predicate.test(string2)) {
/* 166 */             list.add(strings[0] + " " + strings[0]);
/* 167 */             list.add(string2);
/*     */           } 
/*     */         } 
/* 170 */       } else if (strings.length == 2) {
/* 171 */         for (RelativePosition relativePosition2 : candidates) {
/* 172 */           String string2 = strings[0] + " " + strings[0] + " " + strings[1];
/* 173 */           if (predicate.test(string2)) {
/* 174 */             list.add(string2);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 180 */     return suggestMatching(list, builder);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static CompletableFuture<Suggestions> suggestColumnPositions(String remaining, Collection<RelativePosition> candidates, SuggestionsBuilder builder, Predicate<String> predicate) {
/* 186 */     List<String> list = Lists.newArrayList();
/* 187 */     if (Strings.isNullOrEmpty(remaining)) {
/* 188 */       for (RelativePosition relativePosition : candidates) {
/* 189 */         String string = relativePosition.x + " " + relativePosition.x;
/* 190 */         if (predicate.test(string)) {
/* 191 */           list.add(relativePosition.x);
/* 192 */           list.add(string);
/*     */         } 
/*     */       } 
/*     */     } else {
/* 196 */       String[] strings = remaining.split(" ");
/* 197 */       if (strings.length == 1) {
/* 198 */         for (RelativePosition relativePosition2 : candidates) {
/* 199 */           String string2 = strings[0] + " " + strings[0];
/* 200 */           if (predicate.test(string2)) {
/* 201 */             list.add(string2);
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 207 */     return suggestMatching(list, builder);
/*     */   }
/*     */   
/*     */   static CompletableFuture<Suggestions> suggestMatching(Iterable<String> candidates, SuggestionsBuilder builder) {
/* 211 */     String string = builder.getRemaining().toLowerCase(Locale.ROOT);
/*     */     
/* 213 */     for (String string2 : candidates) {
/* 214 */       if (shouldSuggest(string, string2.toLowerCase(Locale.ROOT))) {
/* 215 */         builder.suggest(string2);
/*     */       }
/*     */     } 
/*     */     
/* 219 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   static CompletableFuture<Suggestions> suggestMatching(Stream<String> candidates, SuggestionsBuilder builder) {
/* 223 */     String string = builder.getRemaining().toLowerCase(Locale.ROOT);
/* 224 */     Objects.requireNonNull(builder); candidates.filter(candidate -> shouldSuggest(string, candidate.toLowerCase(Locale.ROOT))).forEach(builder::suggest);
/* 225 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   static CompletableFuture<Suggestions> suggestMatching(String[] candidates, SuggestionsBuilder builder) {
/* 229 */     String string = builder.getRemaining().toLowerCase(Locale.ROOT);
/*     */     
/* 231 */     for (String string2 : candidates) {
/* 232 */       if (shouldSuggest(string, string2.toLowerCase(Locale.ROOT))) {
/* 233 */         builder.suggest(string2);
/*     */       }
/*     */     } 
/*     */     
/* 237 */     return builder.buildFuture();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static <T> CompletableFuture<Suggestions> suggestMatching(Iterable<T> candidates, SuggestionsBuilder builder, Function<T, String> suggestionText, Function<T, Message> tooltip) {
/* 243 */     String string = builder.getRemaining().toLowerCase(Locale.ROOT);
/*     */     
/* 245 */     for (T object : candidates) {
/* 246 */       String string2 = suggestionText.apply(object);
/* 247 */       if (shouldSuggest(string, string2.toLowerCase(Locale.ROOT))) {
/* 248 */         builder.suggest(string2, tooltip.apply(object));
/*     */       }
/*     */     } 
/*     */     
/* 252 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   Collection<String> getPlayerNames();
/*     */   Collection<String> getTeamNames();
/*     */   Stream<Identifier> getSoundIds();
/*     */   CompletableFuture<Suggestions> getCompletions(CommandContext<?> paramCommandContext);
/*     */   Set<RegistryKey<World>> getWorldKeys();
/*     */   DynamicRegistryManager getRegistryManager();
/*     */   FeatureSet getEnabledFeatures();
/*     */   
/* 263 */   static boolean shouldSuggest(String remaining, String candidate) { int i = 0;
/*     */     
/* 265 */     while (!candidate.startsWith(remaining, i)) {
/* 266 */       int j = SUGGESTION_MATCH_PREFIX.indexIn(candidate, i);
/* 267 */       if (j < 0) {
/* 268 */         return false;
/*     */       }
/*     */       
/* 271 */       i = j + 1;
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
/* 301 */     return true; } CompletableFuture<Suggestions> listIdSuggestions(RegistryKey<? extends Registry<?>> paramRegistryKey, SuggestedIdType paramSuggestedIdType, SuggestionsBuilder paramSuggestionsBuilder, CommandContext<?> paramCommandContext); public static class RelativePosition { public static final RelativePosition ZERO_LOCAL = new RelativePosition("^", "^", "^"); public static final RelativePosition ZERO_WORLD = new RelativePosition("~", "~", "~"); public final String x; public final String y; public final String z; public RelativePosition(String x, String y, String z) { this.x = x; this.y = y; this.z = z; } } public enum SuggestedIdType { public boolean canSuggestElements() { return (this == ELEMENTS || this == ALL); }
/*     */ 
/*     */     
/*     */     TAGS, ELEMENTS, ALL;
/*     */     
/*     */     public boolean canSuggestTags() {
/*     */       return (this == TAGS || this == ALL);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\CommandSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */