/*    */ package net.minecraft.server;
/*    */ 
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import java.net.URI;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Entry
/*    */   extends Record
/*    */ {
/*    */   final Either<ServerLinks.Known, Text> type;
/*    */   final URI link;
/*    */   
/*    */   public Entry(Either<ServerLinks.Known, Text> either, URI uRI) {
/*    */     this.type = either;
/*    */     this.link = uRI;
/*    */   }
/*    */   
/*    */   public static Entry create(ServerLinks.Known known, URI link) {
/* 35 */     return new Entry(Either.left(known), link);
/*    */   }
/*    */   
/*    */   public static Entry create(Text name, URI link) {
/* 39 */     return new Entry(Either.right(name), link);
/*    */   }
/*    */   
/*    */   public Text getText() {
/* 43 */     return (Text)this.type.map(ServerLinks.Known::getText, text -> text);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/server/ServerLinks$Entry;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/ServerLinks$Entry;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/ServerLinks$Entry;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/server/ServerLinks$Entry;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/server/ServerLinks$Entry;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/server/ServerLinks$Entry;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Either<ServerLinks.Known, Text> type() {
/*    */     return this.type;
/*    */   }
/*    */   
/*    */   public URI link() {
/*    */     return this.link;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\ServerLinks$Entry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */