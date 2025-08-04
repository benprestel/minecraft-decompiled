/*    */ package net.minecraft.screen;
/*    */ 
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.Texts;
/*    */ 
/*    */ public class ScreenTexts {
/*    */   public static final Text EMPTY = (Text)Text.empty();
/*    */   public static final Text ON = (Text)Text.translatable("options.on");
/*    */   public static final Text OFF = (Text)Text.translatable("options.off");
/*    */   public static final Text DONE = (Text)Text.translatable("gui.done");
/*    */   public static final Text CANCEL = (Text)Text.translatable("gui.cancel");
/*    */   public static final Text YES = (Text)Text.translatable("gui.yes");
/*    */   public static final Text NO = (Text)Text.translatable("gui.no");
/*    */   public static final Text OK = (Text)Text.translatable("gui.ok");
/*    */   public static final Text PROCEED = (Text)Text.translatable("gui.proceed");
/*    */   public static final Text CONTINUE = (Text)Text.translatable("gui.continue");
/*    */   public static final Text BACK = (Text)Text.translatable("gui.back");
/*    */   public static final Text TO_TITLE = (Text)Text.translatable("gui.toTitle");
/*    */   public static final Text ACKNOWLEDGE = (Text)Text.translatable("gui.acknowledge");
/*    */   public static final Text OPEN_LINK = (Text)Text.translatable("chat.link.open");
/*    */   public static final Text COPY_LINK_TO_CLIPBOARD = (Text)Text.translatable("gui.copy_link_to_clipboard");
/*    */   public static final Text DISCONNECT = (Text)Text.translatable("menu.disconnect");
/*    */   public static final Text RETURN_TO_MENU = (Text)Text.translatable("menu.returnToMenu");
/*    */   public static final Text CONNECT_FAILED_TRANSFER = (Text)Text.translatable("connect.failed.transfer");
/*    */   public static final Text CONNECT_FAILED = (Text)Text.translatable("connect.failed");
/*    */   public static final Text LINE_BREAK = (Text)Text.literal("\n");
/*    */   public static final Text SENTENCE_SEPARATOR = (Text)Text.literal(". ");
/*    */   public static final Text ELLIPSIS = (Text)Text.literal("...");
/*    */   public static final Text SPACE = (Text)space();
/*    */   
/*    */   public static MutableText space() {
/* 35 */     return Text.literal(" ");
/*    */   }
/*    */   
/*    */   public static MutableText days(long days) {
/* 39 */     return Text.translatable("gui.days", new Object[] { Long.valueOf(days) });
/*    */   }
/*    */   
/*    */   public static MutableText hours(long hours) {
/* 43 */     return Text.translatable("gui.hours", new Object[] { Long.valueOf(hours) });
/*    */   }
/*    */   
/*    */   public static MutableText minutes(long minutes) {
/* 47 */     return Text.translatable("gui.minutes", new Object[] { Long.valueOf(minutes) });
/*    */   }
/*    */   
/*    */   public static Text onOrOff(boolean on) {
/* 51 */     return on ? ON : OFF;
/*    */   }
/*    */   
/*    */   public static Text returnToMenuOrDisconnect(boolean singleplayer) {
/* 55 */     return singleplayer ? RETURN_TO_MENU : DISCONNECT;
/*    */   }
/*    */   
/*    */   public static MutableText composeToggleText(Text text, boolean value) {
/* 59 */     return Text.translatable(value ? "options.on.composed" : "options.off.composed", new Object[] { text });
/*    */   }
/*    */   
/*    */   public static MutableText composeGenericOptionText(Text text, Text value) {
/* 63 */     return Text.translatable("options.generic_value", new Object[] { text, value });
/*    */   }
/*    */   
/*    */   public static MutableText joinSentences(Text... sentences) {
/* 67 */     MutableText mutableText = Text.empty();
/*    */     
/* 69 */     for (int i = 0; i < sentences.length; i++) {
/* 70 */       mutableText.append(sentences[i]);
/* 71 */       if (i != sentences.length - 1) {
/* 72 */         mutableText.append(SENTENCE_SEPARATOR);
/*    */       }
/*    */     } 
/*    */     
/* 76 */     return mutableText;
/*    */   }
/*    */   
/*    */   public static Text joinLines(Text... texts) {
/* 80 */     return joinLines(Arrays.asList(texts));
/*    */   }
/*    */   
/*    */   public static Text joinLines(Collection<? extends Text> texts) {
/* 84 */     return Texts.join(texts, LINE_BREAK);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\ScreenTexts.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */