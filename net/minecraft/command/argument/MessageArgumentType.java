/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.command.EntitySelector;
/*     */ import net.minecraft.command.EntitySelectorReader;
/*     */ import net.minecraft.network.message.MessageDecorator;
/*     */ import net.minecraft.network.message.SignedCommandArguments;
/*     */ import net.minecraft.network.message.SignedMessage;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.filter.FilteredMessage;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Text;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class MessageArgumentType
/*     */   implements SignedArgumentType<MessageArgumentType.MessageFormat> {
/*  29 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "Hello world!", "foo", "@e", "Hello @p :)" }); static final Dynamic2CommandExceptionType MESSAGE_TOO_LONG_EXCEPTION; static { MESSAGE_TOO_LONG_EXCEPTION = new Dynamic2CommandExceptionType((length, maxLength) -> Text.stringifiedTranslatable("argument.message.too_long", new Object[] { length, maxLength })); }
/*     */ 
/*     */   
/*     */   public static MessageArgumentType message() {
/*  33 */     return new MessageArgumentType();
/*     */   }
/*     */   
/*     */   public static Text getMessage(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/*  37 */     MessageFormat messageFormat = (MessageFormat)context.getArgument(name, MessageFormat.class);
/*  38 */     return messageFormat.format((ServerCommandSource)context.getSource());
/*     */   }
/*     */   
/*     */   public static void getSignedMessage(CommandContext<ServerCommandSource> context, String name, Consumer<SignedMessage> callback) throws CommandSyntaxException {
/*  42 */     MessageFormat messageFormat = (MessageFormat)context.getArgument(name, MessageFormat.class);
/*  43 */     ServerCommandSource serverCommandSource = (ServerCommandSource)context.getSource();
/*  44 */     Text text = messageFormat.format(serverCommandSource);
/*  45 */     SignedCommandArguments signedCommandArguments = serverCommandSource.getSignedArguments();
/*  46 */     SignedMessage signedMessage = signedCommandArguments.getMessage(name);
/*  47 */     if (signedMessage != null) {
/*  48 */       chain(callback, serverCommandSource, signedMessage.withUnsignedContent(text));
/*     */     } else {
/*  50 */       chainUnsigned(callback, serverCommandSource, SignedMessage.ofUnsigned(messageFormat.contents).withUnsignedContent(text));
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void chain(Consumer<SignedMessage> callback, ServerCommandSource source, SignedMessage message) {
/*  55 */     MinecraftServer minecraftServer = source.getServer();
/*  56 */     CompletableFuture<FilteredMessage> completableFuture = filterText(source, message);
/*  57 */     Text text = minecraftServer.getMessageDecorator().decorate(source.getPlayer(), message.getContent());
/*  58 */     source.getMessageChainTaskQueue().append(completableFuture, filtered -> {
/*     */           SignedMessage signedMessage2 = signedMessage.withUnsignedContent(text).withFilterMask(filtered.mask());
/*     */           consumer.accept(signedMessage2);
/*     */         });
/*     */   }
/*     */   
/*     */   private static void chainUnsigned(Consumer<SignedMessage> callback, ServerCommandSource source, SignedMessage message) {
/*  65 */     MessageDecorator messageDecorator = source.getServer().getMessageDecorator();
/*  66 */     Text text = messageDecorator.decorate(source.getPlayer(), message.getContent());
/*  67 */     callback.accept(message.withUnsignedContent(text));
/*     */   }
/*     */   
/*     */   private static CompletableFuture<FilteredMessage> filterText(ServerCommandSource source, SignedMessage message) {
/*  71 */     ServerPlayerEntity serverPlayerEntity = source.getPlayer();
/*  72 */     if (serverPlayerEntity != null && message.canVerifyFrom(serverPlayerEntity.getUuid()))
/*  73 */       return serverPlayerEntity.getTextStream().filterText(message.getSignedContent()); 
/*  74 */     return CompletableFuture.completedFuture(FilteredMessage.permitted(message.getSignedContent()));
/*     */   }
/*     */   
/*     */   public MessageFormat parse(StringReader stringReader) throws CommandSyntaxException {
/*  78 */     return MessageFormat.parse(stringReader, true);
/*     */   }
/*     */   
/*     */   public <S> MessageFormat parse(StringReader stringReader, @Nullable S object) throws CommandSyntaxException {
/*  82 */     return MessageFormat.parse(stringReader, EntitySelectorReader.shouldAllowAtSelectors(object));
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<String> getExamples() {
/*  87 */     return EXAMPLES;
/*     */   } public static final class MessageFormat extends Record {
/*     */     final String contents; private final MessageArgumentType.MessageSelector[] selectors; public MessageFormat(String contents, MessageArgumentType.MessageSelector[] selectors) {
/*     */       this.contents = contents;
/*     */       this.selectors = selectors;
/*     */     }
/*  93 */     Text format(ServerCommandSource source) throws CommandSyntaxException { return format(source, EntitySelectorReader.shouldAllowAtSelectors(source)); }
/*     */     public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/MessageArgumentType$MessageFormat;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/MessageArgumentType$MessageFormat; }
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/MessageArgumentType$MessageFormat;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/MessageArgumentType$MessageFormat;
/*  97 */     } public Text format(ServerCommandSource source, boolean canUseSelectors) throws CommandSyntaxException { if (this.selectors.length == 0 || !canUseSelectors)
/*     */       {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 117 */         return (Text)Text.literal(this.contents); }  MutableText mutableText = Text.literal(this.contents.substring(0, this.selectors[0].start())); int i = this.selectors[0].start(); for (MessageArgumentType.MessageSelector messageSelector : this.selectors) {
/*     */         Text text = messageSelector.format(source); if (i < messageSelector.start())
/*     */           mutableText.append(this.contents.substring(i, messageSelector.start()));  mutableText.append(text); i = messageSelector.end();
/*     */       }  if (i < this.contents.length())
/*     */         mutableText.append(this.contents.substring(i));  return (Text)mutableText; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/MessageArgumentType$MessageFormat;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/MessageArgumentType$MessageFormat;
/* 122 */       //   0	8	1	object	Ljava/lang/Object; } public static MessageFormat parse(StringReader reader, boolean allowAtSelectors) throws CommandSyntaxException { if (reader.getRemainingLength() > 256) {
/* 123 */         throw MessageArgumentType.MESSAGE_TOO_LONG_EXCEPTION.create(Integer.valueOf(reader.getRemainingLength()), Integer.valueOf(256));
/*     */       }
/* 125 */       String string = reader.getRemaining();
/* 126 */       if (!allowAtSelectors) {
/* 127 */         reader.setCursor(reader.getTotalLength());
/* 128 */         return new MessageFormat(string, new MessageArgumentType.MessageSelector[0]);
/*     */       } 
/* 130 */       List<MessageArgumentType.MessageSelector> list = Lists.newArrayList();
/* 131 */       int i = reader.getCursor();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 137 */       while (reader.canRead()) {
/*     */ 
/*     */ 
/*     */         
/* 141 */         if (reader.peek() == '@') {
/* 142 */           EntitySelector entitySelector; int j = reader.getCursor();
/*     */           
/*     */           try {
/* 145 */             EntitySelectorReader entitySelectorReader = new EntitySelectorReader(reader, true);
/* 146 */             entitySelector = entitySelectorReader.read();
/*     */           }
/* 148 */           catch (CommandSyntaxException commandSyntaxException) {
/* 149 */             if (commandSyntaxException.getType() == EntitySelectorReader.MISSING_EXCEPTION || commandSyntaxException.getType() == EntitySelectorReader.UNKNOWN_SELECTOR_EXCEPTION) {
/*     */ 
/*     */ 
/*     */               
/* 153 */               reader.setCursor(j + 1);
/*     */               
/*     */               continue;
/*     */             } 
/*     */             
/*     */             throw commandSyntaxException;
/*     */           } 
/* 160 */           list.add(new MessageArgumentType.MessageSelector(j - i, reader.getCursor() - i, entitySelector));
/*     */           continue;
/*     */         } 
/*     */         reader.skip();
/*     */       } 
/*     */       return new MessageFormat(string, list.<MessageArgumentType.MessageSelector>toArray(new MessageArgumentType.MessageSelector[0])); } public String contents() { return this.contents; } public MessageArgumentType.MessageSelector[] selectors() {
/*     */       return this.selectors;
/*     */     } }
/*     */   public static final class MessageSelector extends Record { public Text format(ServerCommandSource source) throws CommandSyntaxException {
/* 169 */       return EntitySelector.getNames(this.selector.getEntities(source));
/*     */     }
/*     */     
/*     */     private final int start;
/*     */     private final int end;
/*     */     private final EntitySelector selector;
/*     */     
/*     */     public MessageSelector(int start, int end, EntitySelector selector) {
/*     */       this.start = start;
/*     */       this.end = end;
/*     */       this.selector = selector;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/MessageArgumentType$MessageSelector;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/MessageArgumentType$MessageSelector;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/MessageArgumentType$MessageSelector;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/MessageArgumentType$MessageSelector;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/MessageArgumentType$MessageSelector;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/MessageArgumentType$MessageSelector;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public int start() {
/*     */       return this.start;
/*     */     }
/*     */     
/*     */     public int end() {
/*     */       return this.end;
/*     */     }
/*     */     
/*     */     public EntitySelector selector() {
/*     */       return this.selector;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\MessageArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */