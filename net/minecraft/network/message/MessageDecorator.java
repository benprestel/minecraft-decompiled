/*    */ package net.minecraft.network.message;
/*    */ 
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.Text;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @FunctionalInterface
/*    */ public interface MessageDecorator
/*    */ {
/*    */   public static final MessageDecorator NOOP;
/*    */   
/*    */   Text decorate(@Nullable ServerPlayerEntity paramServerPlayerEntity, Text paramText);
/*    */   
/*    */   static {
/* 23 */     NOOP = ((sender, message) -> message);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\MessageDecorator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */