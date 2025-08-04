/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class RotationArgumentType
/*    */   implements ArgumentType<PosArgument> {
/*    */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "0 0", "~ ~", "~-5 ~5" });
/*    */   public static final SimpleCommandExceptionType INCOMPLETE_ROTATION_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.rotation.incomplete"));
/*    */   
/*    */   public static RotationArgumentType rotation() {
/* 20 */     return new RotationArgumentType();
/*    */   }
/*    */   
/*    */   public static PosArgument getRotation(CommandContext<ServerCommandSource> context, String name) {
/* 24 */     return (PosArgument)context.getArgument(name, PosArgument.class);
/*    */   }
/*    */   
/*    */   public PosArgument parse(StringReader stringReader) throws CommandSyntaxException {
/* 28 */     int i = stringReader.getCursor();
/* 29 */     if (!stringReader.canRead()) {
/* 30 */       throw INCOMPLETE_ROTATION_EXCEPTION.createWithContext(stringReader);
/*    */     }
/* 32 */     CoordinateArgument coordinateArgument = CoordinateArgument.parse(stringReader, false);
/* 33 */     if (!stringReader.canRead() || stringReader.peek() != ' ') {
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 38 */       stringReader.setCursor(i);
/* 39 */       throw INCOMPLETE_ROTATION_EXCEPTION.createWithContext(stringReader);
/*    */     } 
/*    */     stringReader.skip();
/*    */     CoordinateArgument coordinateArgument2 = CoordinateArgument.parse(stringReader, false);
/*    */     return new DefaultPosArgument(coordinateArgument2, coordinateArgument, new CoordinateArgument(true, 0.0D));
/*    */   }
/*    */   public Collection<String> getExamples() {
/* 46 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\RotationArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */