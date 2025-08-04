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
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.inventory.SlotRange;
/*    */ import net.minecraft.inventory.SlotRanges;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class ItemSlotArgumentType
/*    */   implements ArgumentType<Integer> {
/* 22 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "container.5", "weapon" }); private static final DynamicCommandExceptionType UNKNOWN_SLOT_EXCEPTION; static { UNKNOWN_SLOT_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("slot.unknown", new Object[] { name }));
/*    */ 
/*    */     
/* 25 */     ONLY_SINGLE_ALLOWED_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("slot.only_single_allowed", new Object[] { name })); }
/*    */   
/*    */   private static final DynamicCommandExceptionType ONLY_SINGLE_ALLOWED_EXCEPTION;
/*    */   public static ItemSlotArgumentType itemSlot() {
/* 29 */     return new ItemSlotArgumentType();
/*    */   }
/*    */   
/*    */   public static int getItemSlot(CommandContext<ServerCommandSource> context, String name) {
/* 33 */     return ((Integer)context.getArgument(name, Integer.class)).intValue();
/*    */   }
/*    */   
/*    */   public Integer parse(StringReader stringReader) throws CommandSyntaxException {
/* 37 */     String string = ArgumentReaderUtils.readWhileMatching(stringReader, c -> (c != ' '));
/* 38 */     SlotRange slotRange = SlotRanges.fromName(string);
/* 39 */     if (slotRange == null)
/* 40 */       throw UNKNOWN_SLOT_EXCEPTION.createWithContext(stringReader, string); 
/* 41 */     if (slotRange.getSlotCount() != 1) {
/* 42 */       throw ONLY_SINGLE_ALLOWED_EXCEPTION.createWithContext(stringReader, string);
/*    */     }
/* 44 */     return Integer.valueOf(slotRange.getSlotIds().getInt(0));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 50 */     return CommandSource.suggestMatching(SlotRanges.streamSingleSlotNames(), builder);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 55 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ItemSlotArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */