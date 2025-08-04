/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.command.CommandRegistryAccess;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.nbt.NbtOps;
/*    */ import net.minecraft.nbt.SnbtParsing;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ import net.minecraft.text.Texts;
/*    */ import net.minecraft.util.packrat.Parser;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class TextArgumentType
/*    */   extends ParserBackedArgumentType<Text> {
/* 25 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "\"hello world\"", "'hello world'", "\"\"", "{text:\"hello world\"}", "[\"\"]" }); public static final DynamicCommandExceptionType INVALID_COMPONENT_EXCEPTION; private static final DynamicOps<NbtElement> OPS = (DynamicOps<NbtElement>)NbtOps.INSTANCE; private static final Parser<NbtElement> PARSER = (Parser<NbtElement>)SnbtParsing.createParser(OPS); static { INVALID_COMPONENT_EXCEPTION = new DynamicCommandExceptionType(text -> Text.stringifiedTranslatable("argument.component.invalid", new Object[] { text })); }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private TextArgumentType(RegistryWrapper.WrapperLookup registries) {
/* 31 */     super(PARSER.withDecoding((DynamicOps)registries.getOps(OPS), PARSER, TextCodecs.CODEC, INVALID_COMPONENT_EXCEPTION));
/*    */   }
/*    */   
/*    */   public static Text getTextArgument(CommandContext<ServerCommandSource> context, String name) {
/* 35 */     return (Text)context.getArgument(name, Text.class);
/*    */   }
/*    */   
/*    */   public static Text parseTextArgument(CommandContext<ServerCommandSource> context, String name, @Nullable Entity sender) throws CommandSyntaxException {
/* 39 */     return (Text)Texts.parse((ServerCommandSource)context.getSource(), getTextArgument(context, name), sender, 0);
/*    */   }
/*    */   
/*    */   public static Text parseTextArgument(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/* 43 */     return parseTextArgument(context, name, ((ServerCommandSource)context.getSource()).getEntity());
/*    */   }
/*    */   
/*    */   public static TextArgumentType text(CommandRegistryAccess registryAccess) {
/* 47 */     return new TextArgumentType((RegistryWrapper.WrapperLookup)registryAccess);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 52 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\TextArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */