/*    */ package net.minecraft.network.message;
/*    */ 
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.util.TranslatableOption;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ 
/*    */ 
/*    */ public enum ChatVisibility
/*    */   implements TranslatableOption
/*    */ {
/*    */   FULL(0, "options.chat.visibility.full"),
/*    */   SYSTEM(1, "options.chat.visibility.system"),
/*    */   HIDDEN(2, "options.chat.visibility.hidden");
/*    */   private static final IntFunction<ChatVisibility> BY_ID;
/*    */   private final int id;
/*    */   private final String translationKey;
/*    */   
/*    */   ChatVisibility(int id, String translationKey) {
/* 19 */     this.id = id;
/* 20 */     this.translationKey = translationKey;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getId() {
/* 25 */     return this.id;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTranslationKey() {
/* 30 */     return this.translationKey;
/*    */   }
/*    */   
/*    */   public static ChatVisibility byId(int id) {
/* 34 */     return BY_ID.apply(id);
/*    */   }
/*    */   
/*    */   static {
/*    */     BY_ID = ValueLists.createIndexToValueFunction(ChatVisibility::getId, (Object[])values(), ValueLists.OutOfBoundsHandling.WRAP);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\ChatVisibility.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */