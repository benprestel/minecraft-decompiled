/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.suggestion.Suggestions;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.command.CommandRegistryAccess;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ 
/*    */ public class ItemStackArgumentType implements ArgumentType<ItemStackArgument> {
/*    */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "stick", "minecraft:stick", "stick{foo=bar}" });
/*    */   
/*    */   public ItemStackArgumentType(CommandRegistryAccess commandRegistryAccess) {
/* 19 */     this.reader = new ItemStringReader((RegistryWrapper.WrapperLookup)commandRegistryAccess);
/*    */   }
/*    */   private final ItemStringReader reader;
/*    */   public static ItemStackArgumentType itemStack(CommandRegistryAccess commandRegistryAccess) {
/* 23 */     return new ItemStackArgumentType(commandRegistryAccess);
/*    */   }
/*    */   
/*    */   public ItemStackArgument parse(StringReader stringReader) throws CommandSyntaxException {
/* 27 */     ItemStringReader.ItemResult itemResult = this.reader.consume(stringReader);
/* 28 */     return new ItemStackArgument(itemResult.item(), itemResult.components());
/*    */   }
/*    */   
/*    */   public static <S> ItemStackArgument getItemStackArgument(CommandContext<S> context, String name) {
/* 32 */     return (ItemStackArgument)context.getArgument(name, ItemStackArgument.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 37 */     return this.reader.getSuggestions(builder);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 42 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ItemStackArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */