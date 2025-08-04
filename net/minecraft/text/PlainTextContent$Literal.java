/*    */ package net.minecraft.text;
/*    */ 
/*    */ import java.util.Optional;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Literal
/*    */   extends Record
/*    */   implements PlainTextContent
/*    */ {
/*    */   private final String string;
/*    */   
/*    */   public Literal(String string) {
/*    */     this.string = string;
/*    */   }
/*    */   
/*    */   public <T> Optional<T> visit(StringVisitable.Visitor<T> visitor) {
/* 38 */     return visitor.accept(this.string);
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> Optional<T> visit(StringVisitable.StyledVisitor<T> visitor, Style style) {
/* 43 */     return visitor.accept(style, this.string);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 47 */     return "literal{" + this.string + "}";
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/PlainTextContent$Literal;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/text/PlainTextContent$Literal;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/text/PlainTextContent$Literal;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/text/PlainTextContent$Literal;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String string() {
/*    */     return this.string;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\PlainTextContent$Literal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */