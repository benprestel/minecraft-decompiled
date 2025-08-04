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
/*    */ import net.minecraft.util.math.Vec2f;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public class Vec2ArgumentType
/*    */   implements ArgumentType<PosArgument> {
/*    */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "0 0", "~ ~", "0.1 -0.5", "~1 ~-2" });
/*    */   
/*    */   public Vec2ArgumentType(boolean centerIntegers) {
/* 27 */     this.centerIntegers = centerIntegers;
/*    */   }
/*    */   public static final SimpleCommandExceptionType INCOMPLETE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.pos2d.incomplete")); private final boolean centerIntegers;
/*    */   public static Vec2ArgumentType vec2() {
/* 31 */     return new Vec2ArgumentType(true);
/*    */   }
/*    */   
/*    */   public static Vec2ArgumentType vec2(boolean centerIntegers) {
/* 35 */     return new Vec2ArgumentType(centerIntegers);
/*    */   }
/*    */   
/*    */   public static Vec2f getVec2(CommandContext<ServerCommandSource> context, String name) {
/* 39 */     Vec3d vec3d = ((PosArgument)context.getArgument(name, PosArgument.class)).getPos((ServerCommandSource)context.getSource());
/* 40 */     return new Vec2f((float)vec3d.x, (float)vec3d.z);
/*    */   }
/*    */   
/*    */   public PosArgument parse(StringReader stringReader) throws CommandSyntaxException {
/* 44 */     int i = stringReader.getCursor();
/* 45 */     if (!stringReader.canRead()) {
/* 46 */       throw INCOMPLETE_EXCEPTION.createWithContext(stringReader);
/*    */     }
/* 48 */     CoordinateArgument coordinateArgument = CoordinateArgument.parse(stringReader, this.centerIntegers);
/* 49 */     if (!stringReader.canRead() || stringReader.peek() != ' ') {
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 54 */       stringReader.setCursor(i);
/* 55 */       throw INCOMPLETE_EXCEPTION.createWithContext(stringReader);
/*    */     } 
/*    */     stringReader.skip();
/*    */     CoordinateArgument coordinateArgument2 = CoordinateArgument.parse(stringReader, this.centerIntegers);
/*    */     return new DefaultPosArgument(coordinateArgument, new CoordinateArgument(true, 0.0D), coordinateArgument2);
/*    */   }
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 62 */     if (context.getSource() instanceof CommandSource) {
/*    */       Collection<CommandSource.RelativePosition> collection;
/*    */       
/* 65 */       String string = builder.getRemaining();
/*    */       
/* 67 */       if (!string.isEmpty() && string.charAt(0) == '^') {
/* 68 */         collection = Collections.singleton(CommandSource.RelativePosition.ZERO_LOCAL);
/*    */       } else {
/* 70 */         collection = ((CommandSource)context.getSource()).getPositionSuggestions();
/*    */       } 
/*    */       
/* 73 */       return CommandSource.suggestColumnPositions(string, collection, builder, CommandManager.getCommandValidator(this::parse));
/*    */     } 
/*    */     return Suggestions.empty();
/*    */   }
/*    */   
/*    */   public Collection<String> getExamples() {
/* 79 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\Vec2ArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */