/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import net.minecraft.command.CommandRegistryAccess;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.nbt.NbtOps;
/*    */ import net.minecraft.nbt.SnbtParsing;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Style;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.packrat.Parser;
/*    */ 
/*    */ public class StyleArgumentType
/*    */   extends ParserBackedArgumentType<Style> {
/* 21 */   private static final Collection<String> EXAMPLES = List.of("{bold: true}", "{color: 'red'}", "{}"); public static final DynamicCommandExceptionType INVALID_STYLE_EXCEPTION; private static final DynamicOps<NbtElement> OPS = (DynamicOps<NbtElement>)NbtOps.INSTANCE; private static final Parser<NbtElement> PARSER = (Parser<NbtElement>)SnbtParsing.createParser(OPS); static { INVALID_STYLE_EXCEPTION = new DynamicCommandExceptionType(style -> Text.stringifiedTranslatable("argument.style.invalid", new Object[] { style })); }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private StyleArgumentType(RegistryWrapper.WrapperLookup registries) {
/* 27 */     super(PARSER.withDecoding((DynamicOps)registries.getOps(OPS), PARSER, Style.Codecs.CODEC, INVALID_STYLE_EXCEPTION));
/*    */   }
/*    */   
/*    */   public static Style getStyle(CommandContext<ServerCommandSource> context, String style) {
/* 31 */     return (Style)context.getArgument(style, Style.class);
/*    */   }
/*    */   
/*    */   public static StyleArgumentType style(CommandRegistryAccess registryAccess) {
/* 35 */     return new StyleArgumentType((RegistryWrapper.WrapperLookup)registryAccess);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 40 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\StyleArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */