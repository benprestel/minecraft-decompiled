/*    */ package net.minecraft.command;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.suggestion.SuggestionProvider;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.command.argument.IdentifierArgumentType;
/*    */ import net.minecraft.command.argument.NbtPathArgumentType;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.nbt.NbtElement;
/*    */ import net.minecraft.nbt.NbtHelper;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.DataCommand;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class StorageDataObject implements DataCommandObject {
/*    */   static {
/* 23 */     SUGGESTION_PROVIDER = ((context, builder) -> CommandSource.suggestIdentifiers(of(context).getIds(), builder)); TYPE_FACTORY = (argumentName -> new DataCommand.ObjectType(argumentName)
/*    */       {
/*    */         public DataCommandObject getObject(CommandContext<ServerCommandSource> context) {
/* 26 */           return new StorageDataObject(StorageDataObject.of(context), IdentifierArgumentType.getIdentifier(context, this.argumentName));
/*    */         }
/*    */ 
/*    */ 
/*    */ 
/*    */         
/*    */         public ArgumentBuilder<ServerCommandSource, ?> addArgumentsToBuilder(ArgumentBuilder<ServerCommandSource, ?> argument, Function<ArgumentBuilder<ServerCommandSource, ?>, ArgumentBuilder<ServerCommandSource, ?>> argumentAdder) {
/* 33 */           return argument.then(CommandManager.literal("storage").then(argumentAdder.apply(CommandManager.argument(this.argumentName, (ArgumentType)IdentifierArgumentType.identifier()).suggests(StorageDataObject.SUGGESTION_PROVIDER))));
/*    */         }
/*    */       });
/*    */   }
/*    */ 
/*    */   
/*    */   static final SuggestionProvider<ServerCommandSource> SUGGESTION_PROVIDER;
/*    */   
/*    */   public static final Function<String, DataCommand.ObjectType> TYPE_FACTORY;
/*    */   
/*    */   private final DataCommandStorage storage;
/*    */   private final Identifier id;
/*    */   
/*    */   static DataCommandStorage of(CommandContext<ServerCommandSource> context) {
/* 47 */     return ((ServerCommandSource)context.getSource()).getServer().getDataCommandStorage();
/*    */   }
/*    */   
/*    */   StorageDataObject(DataCommandStorage storage, Identifier id) {
/* 51 */     this.storage = storage;
/* 52 */     this.id = id;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setNbt(NbtCompound nbt) {
/* 57 */     this.storage.set(this.id, nbt);
/*    */   }
/*    */ 
/*    */   
/*    */   public NbtCompound getNbt() {
/* 62 */     return this.storage.get(this.id);
/*    */   }
/*    */ 
/*    */   
/*    */   public Text feedbackModify() {
/* 67 */     return (Text)Text.translatable("commands.data.storage.modified", new Object[] { Text.of(this.id) });
/*    */   }
/*    */ 
/*    */   
/*    */   public Text feedbackQuery(NbtElement element) {
/* 72 */     return (Text)Text.translatable("commands.data.storage.query", new Object[] { Text.of(this.id), NbtHelper.toPrettyPrintedText(element) });
/*    */   }
/*    */ 
/*    */   
/*    */   public Text feedbackGet(NbtPathArgumentType.NbtPath path, double scale, int result) {
/* 77 */     return (Text)Text.translatable("commands.data.storage.get", new Object[] { path.getString(), Text.of(this.id), String.format(Locale.ROOT, "%.2f", new Object[] { Double.valueOf(scale) }), Integer.valueOf(result) });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\StorageDataObject.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */