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
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.command.CommandRegistryAccess;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ 
/*    */ public class BlockStateArgumentType implements ArgumentType<BlockStateArgument> {
/*    */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "stone", "minecraft:stone", "stone[foo=bar]", "foo{bar=baz}" });
/*    */   private final RegistryWrapper<Block> registryWrapper;
/*    */   
/*    */   public BlockStateArgumentType(CommandRegistryAccess commandRegistryAccess) {
/* 23 */     this.registryWrapper = (RegistryWrapper<Block>)commandRegistryAccess.getOrThrow(RegistryKeys.BLOCK);
/*    */   }
/*    */   
/*    */   public static BlockStateArgumentType blockState(CommandRegistryAccess commandRegistryAccess) {
/* 27 */     return new BlockStateArgumentType(commandRegistryAccess);
/*    */   }
/*    */   
/*    */   public BlockStateArgument parse(StringReader stringReader) throws CommandSyntaxException {
/* 31 */     BlockArgumentParser.BlockResult blockResult = BlockArgumentParser.block(this.registryWrapper, stringReader, true);
/* 32 */     return new BlockStateArgument(blockResult.blockState(), blockResult.properties().keySet(), blockResult.nbt());
/*    */   }
/*    */   
/*    */   public static BlockStateArgument getBlockState(CommandContext<ServerCommandSource> context, String name) {
/* 36 */     return (BlockStateArgument)context.getArgument(name, BlockStateArgument.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 41 */     return BlockArgumentParser.getSuggestions(this.registryWrapper, builder, false, true);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 46 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\BlockStateArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */