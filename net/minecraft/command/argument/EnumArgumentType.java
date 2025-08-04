/*    */ package net.minecraft.command.argument;
/*    */ import com.google.gson.JsonPrimitive;
/*    */ import com.mojang.brigadier.ImmutableStringReader;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*    */ import com.mojang.brigadier.suggestion.Suggestions;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.function.Supplier;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.StringIdentifiable;
/*    */ 
/*    */ public class EnumArgumentType<T extends Enum<T> & StringIdentifiable> implements ArgumentType<T> {
/*    */   static {
/* 24 */     INVALID_ENUM_EXCEPTION = new DynamicCommandExceptionType(value -> Text.stringifiedTranslatable("argument.enum.invalid", new Object[] { value }));
/*    */   }
/*    */   private static final DynamicCommandExceptionType INVALID_ENUM_EXCEPTION; private final Codec<T> codec;
/*    */   private final Supplier<T[]> valuesSupplier;
/*    */   
/*    */   protected EnumArgumentType(Codec<T> codec, Supplier<T[]> valuesSupplier) {
/* 30 */     this.codec = codec;
/* 31 */     this.valuesSupplier = valuesSupplier;
/*    */   }
/*    */   
/*    */   public T parse(StringReader stringReader) throws CommandSyntaxException {
/* 35 */     String string = stringReader.readUnquotedString();
/*    */ 
/*    */ 
/*    */     
/* 39 */     return (T)this.codec.parse((DynamicOps)JsonOps.INSTANCE, new JsonPrimitive(string)).result().orElseThrow(() -> INVALID_ENUM_EXCEPTION.createWithContext((ImmutableStringReader)stringReader, string));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 46 */     return CommandSource.suggestMatching((Iterable)Arrays.<Enum>stream((Enum[])this.valuesSupplier.get()).map(enum_ -> ((StringIdentifiable)enum_).asString()).map(this::transformValueName).collect(Collectors.toList()), builder);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 56 */     return (Collection<String>)Arrays.<Enum>stream((Enum[])this.valuesSupplier.get()).map(enum_ -> ((StringIdentifiable)enum_).asString()).map(this::transformValueName).limit(2L).collect(Collectors.toList());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected String transformValueName(String name) {
/* 63 */     return name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\EnumArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */