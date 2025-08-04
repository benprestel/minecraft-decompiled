/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class IdentifierArgumentType implements ArgumentType<Identifier> {
/*    */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "foo", "foo:bar", "012" });
/*    */   
/*    */   public static IdentifierArgumentType identifier() {
/* 16 */     return new IdentifierArgumentType();
/*    */   }
/*    */   
/*    */   public static Identifier getIdentifier(CommandContext<ServerCommandSource> context, String name) {
/* 20 */     return (Identifier)context.getArgument(name, Identifier.class);
/*    */   }
/*    */   
/*    */   public Identifier parse(StringReader stringReader) throws CommandSyntaxException {
/* 24 */     return Identifier.fromCommandInput(stringReader);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 29 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\IdentifierArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */