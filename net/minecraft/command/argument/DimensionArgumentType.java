/*    */ package net.minecraft.command.argument;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*    */ import com.mojang.brigadier.suggestion.Suggestions;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import java.util.Collection;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Identifier;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class DimensionArgumentType implements ArgumentType<Identifier> {
/*    */   private static final Collection<String> EXAMPLES;
/*    */   
/*    */   static {
/* 25 */     EXAMPLES = (Collection<String>)Stream.<RegistryKey>of(new RegistryKey[] { World.OVERWORLD, World.NETHER }).map(key -> key.getValue().toString()).collect(Collectors.toList());
/*    */ 
/*    */     
/* 28 */     INVALID_DIMENSION_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("argument.dimension.invalid", new Object[] { id }));
/*    */   }
/*    */   private static final DynamicCommandExceptionType INVALID_DIMENSION_EXCEPTION;
/*    */   public Identifier parse(StringReader stringReader) throws CommandSyntaxException {
/* 32 */     return Identifier.fromCommandInput(stringReader);
/*    */   }
/*    */ 
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 37 */     if (context.getSource() instanceof CommandSource)
/* 38 */       return CommandSource.suggestIdentifiers(((CommandSource)context.getSource()).getWorldKeys().stream().map(RegistryKey::getValue), builder); 
/* 39 */     return Suggestions.empty();
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 44 */     return EXAMPLES;
/*    */   }
/*    */   
/*    */   public static DimensionArgumentType dimension() {
/* 48 */     return new DimensionArgumentType();
/*    */   }
/*    */   
/*    */   public static ServerWorld getDimensionArgument(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/* 52 */     Identifier identifier = (Identifier)context.getArgument(name, Identifier.class);
/* 53 */     RegistryKey<World> registryKey = RegistryKey.of(RegistryKeys.WORLD, identifier);
/* 54 */     ServerWorld serverWorld = ((ServerCommandSource)context.getSource()).getServer().getWorld(registryKey);
/* 55 */     if (serverWorld == null) {
/* 56 */       throw INVALID_DIMENSION_EXCEPTION.create(identifier);
/*    */     }
/* 58 */     return serverWorld;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\DimensionArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */