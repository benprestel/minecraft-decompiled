/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import com.mojang.brigadier.suggestion.Suggestions;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import java.util.Collections;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class BlockPosArgumentType
/*    */   implements ArgumentType<PosArgument> {
/*    */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "0 0 0", "~ ~ ~", "^ ^ ^", "^1 ^ ^-5", "~0.5 ~1 ~-5" });
/*    */   public static final SimpleCommandExceptionType UNLOADED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.pos.unloaded"));
/*    */   
/*    */   public static BlockPosArgumentType blockPos() {
/* 29 */     return new BlockPosArgumentType();
/*    */   }
/*    */   public static final SimpleCommandExceptionType OUT_OF_WORLD_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.pos.outofworld")); public static final SimpleCommandExceptionType OUT_OF_BOUNDS_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.pos.outofbounds"));
/*    */   public static BlockPos getLoadedBlockPos(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/* 33 */     ServerWorld serverWorld = ((ServerCommandSource)context.getSource()).getWorld();
/* 34 */     return getLoadedBlockPos(context, serverWorld, name);
/*    */   }
/*    */   
/*    */   public static BlockPos getLoadedBlockPos(CommandContext<ServerCommandSource> context, ServerWorld world, String name) throws CommandSyntaxException {
/* 38 */     BlockPos blockPos = getBlockPos(context, name);
/* 39 */     if (!world.isChunkLoaded(blockPos))
/* 40 */       throw UNLOADED_EXCEPTION.create(); 
/* 41 */     if (!world.isInBuildLimit(blockPos)) {
/* 42 */       throw OUT_OF_WORLD_EXCEPTION.create();
/*    */     }
/* 44 */     return blockPos;
/*    */   }
/*    */ 
/*    */   
/*    */   public static BlockPos getBlockPos(CommandContext<ServerCommandSource> context, String name) {
/* 49 */     return ((PosArgument)context.getArgument(name, PosArgument.class)).toAbsoluteBlockPos((ServerCommandSource)context.getSource());
/*    */   }
/*    */   
/*    */   public static BlockPos getValidBlockPos(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/* 53 */     BlockPos blockPos = getBlockPos(context, name);
/* 54 */     if (!World.isValid(blockPos)) {
/* 55 */       throw OUT_OF_BOUNDS_EXCEPTION.create();
/*    */     }
/* 57 */     return blockPos;
/*    */   }
/*    */ 
/*    */   
/*    */   public PosArgument parse(StringReader stringReader) throws CommandSyntaxException {
/* 62 */     return (PosArgument)((stringReader.canRead() && stringReader.peek() == '^') ? LookingPosArgument.parse(stringReader) : DefaultPosArgument.parse(stringReader));
/*    */   }
/*    */ 
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 67 */     if (context.getSource() instanceof CommandSource) {
/*    */       Collection<CommandSource.RelativePosition> collection;
/*    */       
/* 70 */       String string = builder.getRemaining();
/*    */       
/* 72 */       if (!string.isEmpty() && string.charAt(0) == '^') {
/* 73 */         collection = Collections.singleton(CommandSource.RelativePosition.ZERO_LOCAL);
/*    */       } else {
/* 75 */         collection = ((CommandSource)context.getSource()).getBlockPositionSuggestions();
/*    */       } 
/*    */       
/* 78 */       return CommandSource.suggestPositions(string, collection, builder, CommandManager.getCommandValidator(this::parse));
/*    */     } 
/*    */     return Suggestions.empty();
/*    */   }
/*    */   
/*    */   public Collection<String> getExamples() {
/* 84 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\BlockPosArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */