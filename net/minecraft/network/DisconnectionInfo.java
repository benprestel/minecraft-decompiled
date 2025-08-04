/*    */ package net.minecraft.network;
/*    */ 
/*    */ import java.net.URI;
/*    */ import java.nio.file.Path;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public final class DisconnectionInfo extends Record {
/*    */   public DisconnectionInfo(Text reason) {
/* 10 */     this(reason, Optional.empty(), Optional.empty());
/*    */   }
/*    */   
/*    */   private final Text reason;
/*    */   private final Optional<Path> report;
/*    */   private final Optional<URI> bugReportLink;
/*    */   
/*    */   public DisconnectionInfo(Text text, Optional<Path> optional, Optional<URI> optional2) {
/*    */     this.reason = text;
/*    */     this.report = optional;
/*    */     this.bugReportLink = optional2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/DisconnectionInfo;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/DisconnectionInfo;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/DisconnectionInfo;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/DisconnectionInfo;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/DisconnectionInfo;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/DisconnectionInfo;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Text reason() {
/*    */     return this.reason;
/*    */   }
/*    */   
/*    */   public Optional<Path> report() {
/*    */     return this.report;
/*    */   }
/*    */   
/*    */   public Optional<URI> bugReportLink() {
/*    */     return this.bugReportLink;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\DisconnectionInfo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */