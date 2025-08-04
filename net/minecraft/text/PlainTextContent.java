/*    */ package net.minecraft.text;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ 
/*    */ public interface PlainTextContent extends TextContent {
/*    */   public static final MapCodec<PlainTextContent> CODEC;
/* 10 */   public static final TextContent.Type<PlainTextContent> TYPE = new TextContent.Type<>(CODEC, "text"); public static final PlainTextContent EMPTY = new PlainTextContent()
/*    */     {
/*    */       
/*    */       public String toString()
/*    */       {
/* 15 */         return "empty";
/*    */       }
/*    */ 
/*    */       
/*    */       public String string() {
/* 20 */         return "";
/*    */       }
/*    */     }; static {
/*    */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.STRING.fieldOf("text").forGetter(PlainTextContent::string)).apply((Applicative)instance, PlainTextContent::of));
/*    */   } static PlainTextContent of(String string) {
/* 25 */     return string.isEmpty() ? EMPTY : new Literal(string);
/*    */   }
/*    */   
/*    */   public static final class Literal
/*    */     extends Record
/*    */     implements PlainTextContent {
/*    */     private final String string;
/*    */     
/*    */     public Literal(String string) {
/*    */       this.string = string;
/*    */     }
/*    */     
/*    */     public <T> Optional<T> visit(StringVisitable.Visitor<T> visitor) {
/* 38 */       return visitor.accept(this.string);
/*    */     }
/*    */ 
/*    */     
/*    */     public <T> Optional<T> visit(StringVisitable.StyledVisitor<T> visitor, Style style) {
/* 43 */       return visitor.accept(style, this.string); }
/*    */     public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/PlainTextContent$Literal;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/text/PlainTextContent$Literal; }
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/text/PlainTextContent$Literal;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/text/PlainTextContent$Literal;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/* 47 */     } public String toString() { return "literal{" + this.string + "}"; } public String string() { return this.string; } } default TextContent.Type<?> getType() { return TYPE; }
/*    */ 
/*    */   
/*    */   String string();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\PlainTextContent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */