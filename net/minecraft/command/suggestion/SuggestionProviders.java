/*    */ package net.minecraft.command.suggestion;
/*    */ 
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.suggestion.SuggestionProvider;
/*    */ import com.mojang.brigadier.suggestion.Suggestions;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ public class SuggestionProviders
/*    */ {
/* 19 */   private static final Map<Identifier, SuggestionProvider<CommandSource>> REGISTRY = new HashMap<>(); private static final Identifier ASK_SERVER_ID = Identifier.ofVanilla("ask_server"); static { ASK_SERVER = register(ASK_SERVER_ID, (context, builder) -> ((CommandSource)context.getSource()).getCompletions(context));
/*    */     
/* 21 */     AVAILABLE_SOUNDS = register(Identifier.ofVanilla("available_sounds"), (context, builder) -> CommandSource.suggestIdentifiers(((CommandSource)context.getSource()).getSoundIds(), builder));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 26 */     SUMMONABLE_ENTITIES = register(Identifier.ofVanilla("summonable_entities"), (context, builder) -> CommandSource.suggestFromIdentifier(Registries.ENTITY_TYPE.stream().filter(()), builder, EntityType::getId, EntityType::getName)); }
/*    */ 
/*    */   
/*    */   public static final SuggestionProvider<CommandSource> ASK_SERVER;
/*    */   public static final SuggestionProvider<CommandSource> AVAILABLE_SOUNDS;
/*    */   public static final SuggestionProvider<CommandSource> SUMMONABLE_ENTITIES;
/*    */   
/*    */   public static <S extends CommandSource> SuggestionProvider<S> register(Identifier id, SuggestionProvider<CommandSource> provider) {
/* 34 */     SuggestionProvider<CommandSource> suggestionProvider = REGISTRY.putIfAbsent(id, provider);
/* 35 */     if (suggestionProvider != null) {
/* 36 */       throw new IllegalArgumentException("A command suggestion provider is already registered with the name '" + String.valueOf(id) + "'");
/*    */     }
/* 38 */     return new LocalProvider(id, provider);
/*    */   }
/*    */ 
/*    */   
/*    */   public static <S extends CommandSource> SuggestionProvider<S> cast(SuggestionProvider<CommandSource> suggestionProvider) {
/* 43 */     return (SuggestionProvider)suggestionProvider;
/*    */   }
/*    */   
/*    */   public static <S extends CommandSource> SuggestionProvider<S> byId(Identifier id) {
/* 47 */     return cast(REGISTRY.getOrDefault(id, ASK_SERVER));
/*    */   }
/*    */   
/*    */   public static Identifier computeId(SuggestionProvider<?> provider) {
/* 51 */     LocalProvider localProvider = (LocalProvider)provider; return (provider instanceof LocalProvider) ? localProvider.id : ASK_SERVER_ID;
/*    */   }
/*    */   
/*    */   private static final class LocalProvider extends Record implements SuggestionProvider<CommandSource> {
/*    */     final Identifier id;
/*    */     
/*    */     public CompletableFuture<Suggestions> getSuggestions(CommandContext<CommandSource> context, SuggestionsBuilder builder) throws CommandSyntaxException {
/* 58 */       return this.provider.getSuggestions(context, builder);
/*    */     }
/*    */     
/*    */     private final SuggestionProvider<CommandSource> provider;
/*    */     
/*    */     LocalProvider(Identifier identifier, SuggestionProvider<CommandSource> suggestionProvider) {
/*    */       this.id = identifier;
/*    */       this.provider = suggestionProvider;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/command/suggestion/SuggestionProviders$LocalProvider;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/command/suggestion/SuggestionProviders$LocalProvider;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/suggestion/SuggestionProviders$LocalProvider;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/command/suggestion/SuggestionProviders$LocalProvider;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/command/suggestion/SuggestionProviders$LocalProvider;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/command/suggestion/SuggestionProviders$LocalProvider;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Identifier id() {
/*    */       return this.id;
/*    */     }
/*    */     
/*    */     public SuggestionProvider<CommandSource> provider() {
/*    */       return this.provider;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\suggestion\SuggestionProviders.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */