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
/*    */ import java.util.UUID;
/*    */ import java.util.regex.Matcher;
/*    */ import java.util.regex.Pattern;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class UuidArgumentType
/*    */   implements ArgumentType<UUID> {
/*    */   public static final SimpleCommandExceptionType INVALID_UUID = new SimpleCommandExceptionType((Message)Text.translatable("argument.uuid.invalid"));
/*    */   
/*    */   public static UUID getUuid(CommandContext<ServerCommandSource> context, String name) {
/* 22 */     return (UUID)context.getArgument(name, UUID.class);
/*    */   }
/*    */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "dd12be42-52a9-4a91-a8a1-11c01849e498" }); private static final Pattern VALID_CHARACTERS = Pattern.compile("^([-A-Fa-f0-9]+)");
/*    */   public static UuidArgumentType uuid() {
/* 26 */     return new UuidArgumentType();
/*    */   }
/*    */   
/*    */   public UUID parse(StringReader stringReader) throws CommandSyntaxException {
/* 30 */     String string = stringReader.getRemaining();
/* 31 */     Matcher matcher = VALID_CHARACTERS.matcher(string);
/* 32 */     if (matcher.find()) {
/* 33 */       String string2 = matcher.group(1);
/*    */       
/*    */       try {
/* 36 */         UUID uUID = UUID.fromString(string2);
/* 37 */         stringReader.setCursor(stringReader.getCursor() + string2.length());
/* 38 */         return uUID;
/* 39 */       } catch (IllegalArgumentException illegalArgumentException) {}
/*    */     } 
/*    */ 
/*    */     
/* 43 */     throw INVALID_UUID.createWithContext(stringReader);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 48 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\UuidArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */