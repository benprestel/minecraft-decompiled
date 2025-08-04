/*    */ package net.minecraft.text;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.Supplier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class KeybindTextContent
/*    */   implements TextContent {
/*    */   public static final MapCodec<KeybindTextContent> CODEC;
/* 16 */   public static final TextContent.Type<KeybindTextContent> TYPE = new TextContent.Type<>(CODEC, "keybind"); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.STRING.fieldOf("keybind").forGetter(())).apply((Applicative)instance, KeybindTextContent::new)); }
/*    */ 
/*    */   
/*    */   private final String key;
/*    */   @Nullable
/*    */   private Supplier<Text> translated;
/*    */   
/*    */   public KeybindTextContent(String key) {
/* 24 */     this.key = key;
/*    */   }
/*    */   
/*    */   private Text getTranslated() {
/* 28 */     if (this.translated == null) {
/* 29 */       this.translated = KeybindTranslations.factory.apply(this.key);
/*    */     }
/*    */     
/* 32 */     return this.translated.get();
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> Optional<T> visit(StringVisitable.Visitor<T> visitor) {
/* 37 */     return getTranslated().visit(visitor);
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> Optional<T> visit(StringVisitable.StyledVisitor<T> visitor, Style style) {
/* 42 */     return getTranslated().visit(visitor, style);
/*    */   }
/*    */   
/*    */   public boolean equals(Object o) {
/* 46 */     if (this == o) return true;  if (o instanceof KeybindTextContent) { KeybindTextContent keybindTextContent = (KeybindTextContent)o; if (this.key.equals(keybindTextContent.key)); }  return false;
/*    */   }
/*    */   
/*    */   public int hashCode() {
/* 50 */     return this.key.hashCode();
/*    */   }
/*    */   
/*    */   public String toString() {
/* 54 */     return "keybind{" + this.key + "}";
/*    */   }
/*    */   
/*    */   public String getKey() {
/* 58 */     return this.key;
/*    */   }
/*    */ 
/*    */   
/*    */   public TextContent.Type<?> getType() {
/* 63 */     return TYPE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\KeybindTextContent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */