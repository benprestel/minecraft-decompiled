/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import com.mojang.brigadier.ImmutableStringReader;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*    */ import com.mojang.brigadier.suggestion.Suggestions;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.scoreboard.ScoreboardCriterion;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.stat.Stat;
/*    */ import net.minecraft.stat.StatType;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class ScoreboardCriterionArgumentType implements ArgumentType<ScoreboardCriterion> {
/* 26 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "foo", "foo.bar.baz", "minecraft:foo" }); static { INVALID_CRITERION_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("argument.criteria.invalid", new Object[] { name })); }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final DynamicCommandExceptionType INVALID_CRITERION_EXCEPTION;
/*    */   
/*    */   public static ScoreboardCriterionArgumentType scoreboardCriterion() {
/* 33 */     return new ScoreboardCriterionArgumentType();
/*    */   }
/*    */   
/*    */   public static ScoreboardCriterion getCriterion(CommandContext<ServerCommandSource> context, String name) {
/* 37 */     return (ScoreboardCriterion)context.getArgument(name, ScoreboardCriterion.class);
/*    */   }
/*    */   
/*    */   public ScoreboardCriterion parse(StringReader stringReader) throws CommandSyntaxException {
/* 41 */     int i = stringReader.getCursor();
/*    */     
/* 43 */     while (stringReader.canRead() && stringReader.peek() != ' ') {
/* 44 */       stringReader.skip();
/*    */     }
/*    */     
/* 47 */     String string = stringReader.getString().substring(i, stringReader.getCursor());
/* 48 */     return (ScoreboardCriterion)ScoreboardCriterion.getOrCreateStatCriterion(string).orElseThrow(() -> {
/*    */           stringReader.setCursor(i);
/*    */           return INVALID_CRITERION_EXCEPTION.createWithContext((ImmutableStringReader)stringReader, string);
/*    */         });
/*    */   }
/*    */ 
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 56 */     List<String> list = Lists.newArrayList(ScoreboardCriterion.getAllSimpleCriteria());
/*    */     
/* 58 */     for (StatType<?> statType : (Iterable<StatType<?>>)Registries.STAT_TYPE) {
/* 59 */       for (Object object : statType.getRegistry()) {
/* 60 */         String string = getStatName(statType, object);
/* 61 */         list.add(string);
/*    */       } 
/*    */     } 
/*    */     
/* 65 */     return CommandSource.suggestMatching(list, builder);
/*    */   }
/*    */   
/*    */   public <T> String getStatName(StatType<T> stat, Object value) {
/* 69 */     return Stat.getName(stat, value);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 74 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ScoreboardCriterionArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */