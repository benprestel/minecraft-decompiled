/*    */ package net.minecraft.text;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.scoreboard.ReadableScoreboardScore;
/*    */ import net.minecraft.scoreboard.ScoreHolder;
/*    */ import net.minecraft.scoreboard.ScoreboardObjective;
/*    */ import net.minecraft.scoreboard.ServerScoreboard;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class ScoreTextContent extends Record implements TextContent {
/*    */   private final Either<ParsedSelector, String> name;
/* 23 */   public static final MapCodec<ScoreTextContent> CODEC = INNER_CODEC.fieldOf("score"); private final String objective; public static final MapCodec<ScoreTextContent> INNER_CODEC; public static final TextContent.Type<ScoreTextContent> TYPE = new TextContent.Type<>(CODEC, "score"); static { INNER_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.either(ParsedSelector.CODEC, (Codec)Codec.STRING).fieldOf("name").forGetter(ScoreTextContent::name), (App)Codec.STRING.fieldOf("objective").forGetter(ScoreTextContent::objective)).apply((Applicative)instance, ScoreTextContent::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TextContent.Type<?> getType() {
/* 34 */     return TYPE;
/*    */   }
/*    */   
/*    */   private ScoreHolder getScoreHolder(ServerCommandSource source) throws CommandSyntaxException {
/* 38 */     Optional<ParsedSelector> optional = this.name.left();
/* 39 */     if (optional.isPresent()) {
/* 40 */       List<? extends Entity> list = ((ParsedSelector)optional.get()).comp_3068().getEntities(source);
/* 41 */       if (!list.isEmpty()) {
/* 42 */         if (list.size() != 1) {
/* 43 */           throw EntityArgumentType.TOO_MANY_ENTITIES_EXCEPTION.create();
/*    */         }
/* 45 */         return (ScoreHolder)list.getFirst();
/*    */       } 
/*    */       
/* 48 */       return ScoreHolder.fromName(((ParsedSelector)optional.get()).comp_3067());
/*    */     } 
/*    */     
/* 51 */     return ScoreHolder.fromName(this.name.right().orElseThrow());
/*    */   }
/*    */ 
/*    */   
/*    */   private MutableText getScore(ScoreHolder scoreHolder, ServerCommandSource source) {
/* 56 */     MinecraftServer minecraftServer = source.getServer();
/* 57 */     if (minecraftServer != null) {
/* 58 */       ServerScoreboard serverScoreboard = minecraftServer.getScoreboard();
/* 59 */       ScoreboardObjective scoreboardObjective = serverScoreboard.getNullableObjective(this.objective);
/* 60 */       if (scoreboardObjective != null) {
/* 61 */         ReadableScoreboardScore readableScoreboardScore = serverScoreboard.getScore(scoreHolder, scoreboardObjective);
/* 62 */         if (readableScoreboardScore != null) {
/* 63 */           return readableScoreboardScore.getFormattedScore(scoreboardObjective.getNumberFormatOr((NumberFormat)StyledNumberFormat.EMPTY));
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 68 */     return Text.empty();
/*    */   }
/*    */ 
/*    */   
/*    */   public MutableText parse(@Nullable ServerCommandSource source, @Nullable Entity sender, int depth) throws CommandSyntaxException {
/* 73 */     if (source == null) {
/* 74 */       return Text.empty();
/*    */     }
/* 76 */     ScoreHolder scoreHolder = getScoreHolder(source);
/* 77 */     ScoreHolder scoreHolder2 = (sender != null && scoreHolder.equals(ScoreHolder.WILDCARD)) ? (ScoreHolder)sender : scoreHolder;
/* 78 */     return getScore(scoreHolder2, source);
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 83 */     return "score{name='" + String.valueOf(this.name) + "', objective='" + this.objective + "'}";
/*    */   }
/*    */   
/*    */   public ScoreTextContent(Either<ParsedSelector, String> either, String objective) {
/*    */     this.name = either;
/*    */     this.objective = objective;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/ScoreTextContent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/text/ScoreTextContent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/text/ScoreTextContent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/text/ScoreTextContent;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Either<ParsedSelector, String> name() {
/*    */     return this.name;
/*    */   }
/*    */   
/*    */   public String objective() {
/*    */     return this.objective;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\ScoreTextContent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */