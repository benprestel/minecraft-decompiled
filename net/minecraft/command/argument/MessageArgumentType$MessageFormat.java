/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import java.util.List;
/*     */ import net.minecraft.command.EntitySelector;
/*     */ import net.minecraft.command.EntitySelectorReader;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Text;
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
/*     */ public final class MessageFormat
/*     */   extends Record
/*     */ {
/*     */   final String contents;
/*     */   private final MessageArgumentType.MessageSelector[] selectors;
/*     */   
/*     */   public MessageFormat(String contents, MessageArgumentType.MessageSelector[] selectors) {
/*     */     this.contents = contents;
/*     */     this.selectors = selectors;
/*     */   }
/*     */   
/*     */   Text format(ServerCommandSource source) throws CommandSyntaxException {
/*  93 */     return format(source, EntitySelectorReader.shouldAllowAtSelectors(source));
/*     */   }
/*     */   
/*     */   public Text format(ServerCommandSource source, boolean canUseSelectors) throws CommandSyntaxException {
/*  97 */     if (this.selectors.length == 0 || !canUseSelectors)
/*     */     {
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
/* 117 */       return (Text)Text.literal(this.contents); }  MutableText mutableText = Text.literal(this.contents.substring(0, this.selectors[0].start())); int i = this.selectors[0].start(); for (MessageArgumentType.MessageSelector messageSelector : this.selectors) {
/*     */       Text text = messageSelector.format(source); if (i < messageSelector.start())
/*     */         mutableText.append(this.contents.substring(i, messageSelector.start()));  mutableText.append(text); i = messageSelector.end();
/*     */     }  if (i < this.contents.length())
/*     */       mutableText.append(this.contents.substring(i)); 
/* 122 */     return (Text)mutableText; } public static MessageFormat parse(StringReader reader, boolean allowAtSelectors) throws CommandSyntaxException { if (reader.getRemainingLength() > 256) {
/* 123 */       throw MessageArgumentType.MESSAGE_TOO_LONG_EXCEPTION.create(Integer.valueOf(reader.getRemainingLength()), Integer.valueOf(256));
/*     */     }
/* 125 */     String string = reader.getRemaining();
/* 126 */     if (!allowAtSelectors) {
/* 127 */       reader.setCursor(reader.getTotalLength());
/* 128 */       return new MessageFormat(string, new MessageArgumentType.MessageSelector[0]);
/*     */     } 
/* 130 */     List<MessageArgumentType.MessageSelector> list = Lists.newArrayList();
/* 131 */     int i = reader.getCursor();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 137 */     while (reader.canRead()) {
/*     */ 
/*     */ 
/*     */       
/* 141 */       if (reader.peek() == '@') {
/* 142 */         EntitySelector entitySelector; int j = reader.getCursor();
/*     */         
/*     */         try {
/* 145 */           EntitySelectorReader entitySelectorReader = new EntitySelectorReader(reader, true);
/* 146 */           entitySelector = entitySelectorReader.read();
/*     */         }
/* 148 */         catch (CommandSyntaxException commandSyntaxException) {
/* 149 */           if (commandSyntaxException.getType() == EntitySelectorReader.MISSING_EXCEPTION || commandSyntaxException.getType() == EntitySelectorReader.UNKNOWN_SELECTOR_EXCEPTION) {
/*     */ 
/*     */ 
/*     */             
/* 153 */             reader.setCursor(j + 1);
/*     */             
/*     */             continue;
/*     */           } 
/*     */           
/*     */           throw commandSyntaxException;
/*     */         } 
/* 160 */         list.add(new MessageArgumentType.MessageSelector(j - i, reader.getCursor() - i, entitySelector));
/*     */         continue;
/*     */       } 
/*     */       reader.skip();
/*     */     } 
/*     */     return new MessageFormat(string, list.<MessageArgumentType.MessageSelector>toArray(new MessageArgumentType.MessageSelector[0])); }
/*     */ 
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/MessageArgumentType$MessageFormat;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/command/argument/MessageArgumentType$MessageFormat;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/MessageArgumentType$MessageFormat;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/command/argument/MessageArgumentType$MessageFormat;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/MessageArgumentType$MessageFormat;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/command/argument/MessageArgumentType$MessageFormat;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public String contents() {
/*     */     return this.contents;
/*     */   }
/*     */   
/*     */   public MessageArgumentType.MessageSelector[] selectors() {
/*     */     return this.selectors;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\MessageArgumentType$MessageFormat.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */