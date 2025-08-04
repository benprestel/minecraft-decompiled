/*    */ package net.minecraft.network.message;
/*    */ 
/*    */ import java.util.Map;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface SignedCommandArguments
/*    */ {
/*    */   public static final SignedCommandArguments EMPTY = new SignedCommandArguments()
/*    */     {
/*    */       @Nullable
/*    */       public SignedMessage getMessage(String argumentName) {
/* 18 */         return null;
/*    */       }
/*    */     };
/*    */   
/*    */   @Nullable
/*    */   SignedMessage getMessage(String paramString);
/*    */   
/*    */   public static final class Impl
/*    */     extends Record
/*    */     implements SignedCommandArguments {
/*    */     private final Map<String, SignedMessage> arguments;
/*    */     
/*    */     @Nullable
/*    */     public SignedMessage getMessage(String argumentName) {
/* 32 */       return this.arguments.get(argumentName);
/*    */     }
/*    */     
/*    */     public Impl(Map<String, SignedMessage> map) {
/*    */       this.arguments = map;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/SignedCommandArguments$Impl;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/message/SignedCommandArguments$Impl;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/SignedCommandArguments$Impl;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/message/SignedCommandArguments$Impl;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/SignedCommandArguments$Impl;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/network/message/SignedCommandArguments$Impl;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Map<String, SignedMessage> arguments() {
/*    */       return this.arguments;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\SignedCommandArguments.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */