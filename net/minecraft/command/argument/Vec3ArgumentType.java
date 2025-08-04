/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import com.mojang.brigadier.suggestion.Suggestions;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import java.util.Collections;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public class Vec3ArgumentType
/*    */   implements ArgumentType<PosArgument> {
/*    */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "0 0 0", "~ ~ ~", "^ ^ ^", "^1 ^ ^-5", "0.1 -0.5 .9", "~0.5 ~1 ~-5" });
/*    */   public static final SimpleCommandExceptionType INCOMPLETE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.pos3d.incomplete"));
/*    */   
/*    */   public Vec3ArgumentType(boolean centerIntegers) {
/* 27 */     this.centerIntegers = centerIntegers;
/*    */   }
/*    */   public static final SimpleCommandExceptionType MIXED_COORDINATE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.pos.mixed")); private final boolean centerIntegers;
/*    */   public static Vec3ArgumentType vec3() {
/* 31 */     return new Vec3ArgumentType(true);
/*    */   }
/*    */   
/*    */   public static Vec3ArgumentType vec3(boolean centerIntegers) {
/* 35 */     return new Vec3ArgumentType(centerIntegers);
/*    */   }
/*    */   
/*    */   public static Vec3d getVec3(CommandContext<ServerCommandSource> context, String name) {
/* 39 */     return ((PosArgument)context.getArgument(name, PosArgument.class)).getPos((ServerCommandSource)context.getSource());
/*    */   }
/*    */   
/*    */   public static PosArgument getPosArgument(CommandContext<ServerCommandSource> context, String name) {
/* 43 */     return (PosArgument)context.getArgument(name, PosArgument.class);
/*    */   }
/*    */   
/*    */   public PosArgument parse(StringReader stringReader) throws CommandSyntaxException {
/* 47 */     if (stringReader.canRead() && stringReader.peek() == '^')
/* 48 */       return LookingPosArgument.parse(stringReader); 
/* 49 */     return DefaultPosArgument.parse(stringReader, this.centerIntegers);
/*    */   }
/*    */ 
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 54 */     if (context.getSource() instanceof CommandSource) {
/*    */       Collection<CommandSource.RelativePosition> collection;
/*    */       
/* 57 */       String string = builder.getRemaining();
/*    */       
/* 59 */       if (!string.isEmpty() && string.charAt(0) == '^') {
/* 60 */         collection = Collections.singleton(CommandSource.RelativePosition.ZERO_LOCAL);
/*    */       } else {
/* 62 */         collection = ((CommandSource)context.getSource()).getPositionSuggestions();
/*    */       } 
/*    */       
/* 65 */       return CommandSource.suggestPositions(string, collection, builder, CommandManager.getCommandValidator(this::parse));
/*    */     } 
/*    */     return Suggestions.empty();
/*    */   }
/*    */   
/*    */   public Collection<String> getExamples() {
/* 71 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\Vec3ArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */