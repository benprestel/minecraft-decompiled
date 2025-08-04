/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*    */ import com.mojang.brigadier.suggestion.Suggestions;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.inventory.SlotRange;
/*    */ import net.minecraft.inventory.SlotRanges;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class SlotRangeArgumentType
/*    */   implements ArgumentType<SlotRange> {
/* 22 */   private static final Collection<String> EXAMPLES = List.of("container.*", "container.5", "weapon"); static { UNKNOWN_SLOT_EXCEPTION = new DynamicCommandExceptionType(slotRange -> Text.stringifiedTranslatable("slot.unknown", new Object[] { slotRange })); }
/*    */   
/*    */   private static final DynamicCommandExceptionType UNKNOWN_SLOT_EXCEPTION;
/*    */   public static SlotRangeArgumentType slotRange() {
/* 26 */     return new SlotRangeArgumentType();
/*    */   }
/*    */   
/*    */   public static SlotRange getSlotRange(CommandContext<ServerCommandSource> context, String name) {
/* 30 */     return (SlotRange)context.getArgument(name, SlotRange.class);
/*    */   }
/*    */   
/*    */   public SlotRange parse(StringReader stringReader) throws CommandSyntaxException {
/* 34 */     String string = ArgumentReaderUtils.readWhileMatching(stringReader, c -> (c != ' '));
/* 35 */     SlotRange slotRange = SlotRanges.fromName(string);
/* 36 */     if (slotRange == null) {
/* 37 */       throw UNKNOWN_SLOT_EXCEPTION.createWithContext(stringReader, string);
/*    */     }
/* 39 */     return slotRange;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder suggestionsBuilder) {
/* 45 */     return CommandSource.suggestMatching(SlotRanges.streamNames(), suggestionsBuilder);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 50 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\SlotRangeArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */