/*    */ package net.minecraft.world.level.storage;
/*    */ 
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class LevelStorageException extends RuntimeException {
/*    */   private final Text messageText;
/*    */   
/*    */   public LevelStorageException(Text messageText) {
/*  9 */     super(messageText.getString());
/* 10 */     this.messageText = messageText;
/*    */   }
/*    */   
/*    */   public Text getMessageText() {
/* 14 */     return this.messageText;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\level\storage\LevelStorageException.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */