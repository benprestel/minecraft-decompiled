/*     */ package net.minecraft.command.argument;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.brigadier.ImmutableStringReader;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.nbt.NbtParsingRule;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Unit;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.packrat.AnyIdParsingRule;
/*     */ import net.minecraft.util.packrat.IdentifiableParsingRule;
/*     */ import net.minecraft.util.packrat.Literals;
/*     */ import net.minecraft.util.packrat.PackratParser;
/*     */ import net.minecraft.util.packrat.ParseResults;
/*     */ import net.minecraft.util.packrat.ParsingRule;
/*     */ import net.minecraft.util.packrat.ParsingRuleEntry;
/*     */ import net.minecraft.util.packrat.ParsingRules;
/*     */ import net.minecraft.util.packrat.ParsingState;
/*     */ import net.minecraft.util.packrat.Symbol;
/*     */ import net.minecraft.util.packrat.Term;
/*     */ 
/*     */ public class ItemPredicateParsing {
/*     */   public static <T, C, P> PackratParser<List<T>> createParser(Callbacks<T, C, P> callbacks) {
/*  29 */     Symbol<List<T>> symbol = Symbol.of("top");
/*  30 */     Symbol<Optional<T>> symbol2 = Symbol.of("type");
/*  31 */     Symbol<Unit> symbol3 = Symbol.of("any_type");
/*  32 */     Symbol<T> symbol4 = Symbol.of("element_type");
/*  33 */     Symbol<T> symbol5 = Symbol.of("tag_type");
/*  34 */     Symbol<List<T>> symbol6 = Symbol.of("conditions");
/*  35 */     Symbol<List<T>> symbol7 = Symbol.of("alternatives");
/*  36 */     Symbol<T> symbol8 = Symbol.of("term");
/*  37 */     Symbol<T> symbol9 = Symbol.of("negation");
/*  38 */     Symbol<T> symbol10 = Symbol.of("test");
/*  39 */     Symbol<C> symbol11 = Symbol.of("component_type");
/*  40 */     Symbol<P> symbol12 = Symbol.of("predicate_type");
/*  41 */     Symbol<Identifier> symbol13 = Symbol.of("id");
/*  42 */     Symbol<Dynamic<?>> symbol14 = Symbol.of("tag");
/*  43 */     ParsingRules<StringReader> parsingRules = new ParsingRules();
/*  44 */     ParsingRuleEntry<StringReader, Identifier> parsingRuleEntry = parsingRules.set(symbol13, AnyIdParsingRule.INSTANCE);
/*  45 */     ParsingRuleEntry<StringReader, List<T>> parsingRuleEntry2 = parsingRules.set(symbol, 
/*     */         
/*  47 */         Term.anyOf(new Term[] {
/*  48 */             Term.sequence(new Term[] { parsingRules.term(symbol2), Literals.character('['), Term.cutting(), Term.optional(parsingRules.term(symbol6)), Literals.character(']') }, ), parsingRules
/*  49 */             .term(symbol2)
/*     */           }, ), results -> {
/*     */           ImmutableList.Builder<T> builder = ImmutableList.builder();
/*     */           
/*     */           Objects.requireNonNull(builder);
/*     */           
/*     */           ((Optional)results.getOrThrow(symbol)).ifPresent(builder::add);
/*     */           
/*     */           List<T> list = (List<T>)results.get(symbol2);
/*     */           
/*     */           if (list != null) {
/*     */             builder.addAll(list);
/*     */           }
/*     */           return (List)builder.build();
/*     */         });
/*  64 */     parsingRules.set(symbol2, Term.anyOf(new Term[] { parsingRules.term(symbol4), Term.sequence(new Term[] { Literals.character('#'), Term.cutting(), parsingRules.term(symbol5) }, ), parsingRules.term(symbol3) }, ), results -> Optional.ofNullable(results.getAny(new Symbol[] { symbol, symbol2 })));
/*     */ 
/*     */     
/*  67 */     parsingRules.set(symbol3, Literals.character('*'), results -> Unit.INSTANCE);
/*  68 */     parsingRules.set(symbol4, (ParsingRule)new ItemParsingRule<>(parsingRuleEntry, callbacks));
/*  69 */     parsingRules.set(symbol5, (ParsingRule)new TagParsingRule<>(parsingRuleEntry, callbacks));
/*  70 */     parsingRules.set(symbol6, 
/*  71 */         Term.sequence(new Term[] { parsingRules.term(symbol7), Term.optional(Term.sequence(new Term[] { Literals.character(','), parsingRules.term(symbol6) }, )) }, ), results -> {
/*     */           T object = (T)callbacks.anyOf((List)results.getOrThrow(symbol));
/*     */           
/*     */           return Optional.<List>ofNullable((List)results.get(symbol2)).map(()).orElse(List.of(object));
/*     */         });
/*  76 */     parsingRules.set(symbol7, 
/*  77 */         Term.sequence(new Term[] { parsingRules.term(symbol8), Term.optional(Term.sequence(new Term[] { Literals.character('|'), parsingRules.term(symbol7) }, )) }, ), results -> {
/*     */           T object = (T)results.getOrThrow(symbol);
/*     */           
/*     */           return Optional.<List>ofNullable((List)results.get(symbol2)).map(()).orElse(List.of(object));
/*     */         });
/*  82 */     parsingRules.set(symbol8, 
/*     */         
/*  84 */         Term.anyOf(new Term[] { parsingRules.term(symbol10), Term.sequence(new Term[] { Literals.character('!'), parsingRules.term(symbol9) }, ) }, ), results -> results.getAnyOrThrow(new Symbol[] { symbol, symbol2 }));
/*     */ 
/*     */     
/*  87 */     parsingRules.set(symbol9, parsingRules.term(symbol10), results -> callbacks.negate(results.getOrThrow(symbol)));
/*  88 */     parsingRules.set(symbol10, 
/*     */         
/*  90 */         Term.anyOf(new Term[] {
/*  91 */             Term.sequence(new Term[] { parsingRules.term(symbol11), Literals.character('='), Term.cutting(), parsingRules.term(symbol14)
/*  92 */               }, ), Term.sequence(new Term[] { parsingRules.term(symbol12), Literals.character('~'), Term.cutting(), parsingRules.term(symbol14) }, ), parsingRules
/*  93 */             .term(symbol11)
/*     */           }, ), state -> {
/*     */           ParseResults parseResults = state.getResults();
/*     */           
/*     */           P object = (P)parseResults.get(symbol);
/*     */           
/*     */           try {
/*     */             if (object != null) {
/*     */               Dynamic<?> dynamic = (Dynamic)parseResults.getOrThrow(symbol2);
/*     */               
/*     */               return callbacks.subPredicatePredicate((ImmutableStringReader)state.getReader(), object, dynamic);
/*     */             } 
/*     */             
/*     */             C object2 = (C)parseResults.getOrThrow(symbol3);
/*     */             
/*     */             Dynamic<?> dynamic2 = (Dynamic)parseResults.get(symbol2);
/*     */             return (dynamic2 != null) ? callbacks.componentMatchPredicate((ImmutableStringReader)state.getReader(), object2, dynamic2) : callbacks.componentPresencePredicate((ImmutableStringReader)state.getReader(), object2);
/* 110 */           } catch (CommandSyntaxException commandSyntaxException) {
/*     */             state.getErrors().add(state.getCursor(), commandSyntaxException);
/*     */             
/*     */             return null;
/*     */           } 
/*     */         });
/* 116 */     parsingRules.set(symbol11, (ParsingRule)new ComponentParsingRule<>(parsingRuleEntry, callbacks));
/* 117 */     parsingRules.set(symbol12, (ParsingRule)new SubPredicateParsingRule<>(parsingRuleEntry, callbacks));
/* 118 */     parsingRules.set(symbol14, (ParsingRule)new NbtParsingRule((DynamicOps)NbtOps.INSTANCE));
/* 119 */     return new PackratParser(parsingRules, parsingRuleEntry2);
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
/*     */   private static class ComponentParsingRule<T, C, P>
/*     */     extends IdentifiableParsingRule<Callbacks<T, C, P>, C>
/*     */   {
/*     */     ComponentParsingRule(ParsingRuleEntry<StringReader, Identifier> idParsingRule, ItemPredicateParsing.Callbacks<T, C, P> callbacks) {
/* 152 */       super(idParsingRule, callbacks);
/*     */     }
/*     */ 
/*     */     
/*     */     protected C parse(ImmutableStringReader reader, Identifier id) throws Exception {
/* 157 */       return (C)((ItemPredicateParsing.Callbacks)this.callbacks).componentCheck(reader, id);
/*     */     }
/*     */ 
/*     */     
/*     */     public Stream<Identifier> possibleIds() {
/* 162 */       return ((ItemPredicateParsing.Callbacks)this.callbacks).streamComponentIds();
/*     */     }
/*     */   }
/*     */   
/*     */   private static class ItemParsingRule<T, C, P> extends IdentifiableParsingRule<Callbacks<T, C, P>, T> {
/*     */     ItemParsingRule(ParsingRuleEntry<StringReader, Identifier> idParsingRule, ItemPredicateParsing.Callbacks<T, C, P> callbacks) {
/* 168 */       super(idParsingRule, callbacks);
/*     */     }
/*     */ 
/*     */     
/*     */     protected T parse(ImmutableStringReader reader, Identifier id) throws Exception {
/* 173 */       return (T)((ItemPredicateParsing.Callbacks)this.callbacks).itemMatchPredicate(reader, id);
/*     */     }
/*     */ 
/*     */     
/*     */     public Stream<Identifier> possibleIds() {
/* 178 */       return ((ItemPredicateParsing.Callbacks)this.callbacks).streamItemIds();
/*     */     }
/*     */   }
/*     */   
/*     */   private static class SubPredicateParsingRule<T, C, P> extends IdentifiableParsingRule<Callbacks<T, C, P>, P> {
/*     */     SubPredicateParsingRule(ParsingRuleEntry<StringReader, Identifier> idParsingRule, ItemPredicateParsing.Callbacks<T, C, P> callbacks) {
/* 184 */       super(idParsingRule, callbacks);
/*     */     }
/*     */ 
/*     */     
/*     */     protected P parse(ImmutableStringReader reader, Identifier id) throws Exception {
/* 189 */       return (P)((ItemPredicateParsing.Callbacks)this.callbacks).subPredicateCheck(reader, id);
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
/*     */     public Stream<Identifier> possibleIds()
/*     */     {
/* 210 */       return ((ItemPredicateParsing.Callbacks)this.callbacks).streamSubPredicateIds(); } } private static class TagParsingRule<T, C, P> extends IdentifiableParsingRule<Callbacks<T, C, P>, T> { public Stream<Identifier> possibleIds() { return ((ItemPredicateParsing.Callbacks)this.callbacks).streamTags(); }
/*     */ 
/*     */     
/*     */     TagParsingRule(ParsingRuleEntry<StringReader, Identifier> idParsingRule, ItemPredicateParsing.Callbacks<T, C, P> callbacks) {
/*     */       super(idParsingRule, callbacks);
/*     */     }
/*     */     
/*     */     protected T parse(ImmutableStringReader reader, Identifier id) throws Exception {
/*     */       return (T)((ItemPredicateParsing.Callbacks)this.callbacks).tagMatchPredicate(reader, id);
/*     */     } }
/*     */ 
/*     */   
/*     */   public static interface Callbacks<T, C, P> {
/*     */     T itemMatchPredicate(ImmutableStringReader param1ImmutableStringReader, Identifier param1Identifier) throws CommandSyntaxException;
/*     */     
/*     */     Stream<Identifier> streamItemIds();
/*     */     
/*     */     T tagMatchPredicate(ImmutableStringReader param1ImmutableStringReader, Identifier param1Identifier) throws CommandSyntaxException;
/*     */     
/*     */     Stream<Identifier> streamTags();
/*     */     
/*     */     C componentCheck(ImmutableStringReader param1ImmutableStringReader, Identifier param1Identifier) throws CommandSyntaxException;
/*     */     
/*     */     Stream<Identifier> streamComponentIds();
/*     */     
/*     */     T componentMatchPredicate(ImmutableStringReader param1ImmutableStringReader, C param1C, Dynamic<?> param1Dynamic) throws CommandSyntaxException;
/*     */     
/*     */     T componentPresencePredicate(ImmutableStringReader param1ImmutableStringReader, C param1C);
/*     */     
/*     */     P subPredicateCheck(ImmutableStringReader param1ImmutableStringReader, Identifier param1Identifier) throws CommandSyntaxException;
/*     */     
/*     */     Stream<Identifier> streamSubPredicateIds();
/*     */     
/*     */     T subPredicatePredicate(ImmutableStringReader param1ImmutableStringReader, P param1P, Dynamic<?> param1Dynamic) throws CommandSyntaxException;
/*     */     
/*     */     T negate(T param1T);
/*     */     
/*     */     T anyOf(List<T> param1List);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ItemPredicateParsing.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */