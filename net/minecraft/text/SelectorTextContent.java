/*    */ package net.minecraft.text;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class SelectorTextContent extends Record implements TextContent {
/*    */   private final ParsedSelector selector;
/* 13 */   public static final TextContent.Type<SelectorTextContent> TYPE = new TextContent.Type<>(CODEC, "selector"); private final Optional<Text> separator; public static final MapCodec<SelectorTextContent> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)ParsedSelector.CODEC.fieldOf("selector").forGetter(SelectorTextContent::selector), (App)TextCodecs.CODEC.optionalFieldOf("separator").forGetter(SelectorTextContent::separator)).apply((Applicative)instance, SelectorTextContent::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TextContent.Type<?> getType() {
/* 23 */     return TYPE;
/*    */   }
/*    */ 
/*    */   
/*    */   public MutableText parse(@Nullable ServerCommandSource source, @Nullable Entity sender, int depth) throws CommandSyntaxException {
/* 28 */     if (source == null) {
/* 29 */       return Text.empty();
/*    */     }
/* 31 */     Optional<? extends Text> optional = (Optional)Texts.parse(source, this.separator, sender, depth);
/* 32 */     return Texts.join(this.selector.comp_3068().getEntities(source), optional, Entity::getDisplayName);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public <T> Optional<T> visit(StringVisitable.StyledVisitor<T> visitor, Style style) {
/* 38 */     return visitor.accept(style, this.selector.comp_3067());
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> Optional<T> visit(StringVisitable.Visitor<T> visitor) {
/* 43 */     return visitor.accept(this.selector.comp_3067());
/*    */   }
/*    */   
/*    */   public String toString() {
/* 47 */     return "pattern{" + String.valueOf(this.selector) + "}";
/*    */   }
/*    */   
/*    */   public SelectorTextContent(ParsedSelector parsedSelector, Optional<Text> separator) {
/*    */     this.selector = parsedSelector;
/*    */     this.separator = separator;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/SelectorTextContent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/text/SelectorTextContent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/text/SelectorTextContent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/text/SelectorTextContent;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public ParsedSelector selector() {
/*    */     return this.selector;
/*    */   }
/*    */   
/*    */   public Optional<Text> separator() {
/*    */     return this.separator;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\SelectorTextContent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */