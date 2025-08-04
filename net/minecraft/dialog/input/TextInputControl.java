/*    */ package net.minecraft.dialog.input;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class TextInputControl extends Record implements InputControl {
/*    */   private final int width;
/*    */   private final Text label;
/*    */   private final boolean labelVisible;
/*    */   
/*    */   static {
/* 16 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Dialog.WIDTH_CODEC.optionalFieldOf("width", Integer.valueOf(200)).forGetter(TextInputControl::width), (App)TextCodecs.CODEC.fieldOf("label").forGetter(TextInputControl::label), (App)Codec.BOOL.optionalFieldOf("label_visible", Boolean.valueOf(true)).forGetter(TextInputControl::labelVisible), (App)Codec.STRING.optionalFieldOf("initial", "").forGetter(TextInputControl::initial), (App)Codecs.POSITIVE_INT.optionalFieldOf("max_length", Integer.valueOf(32)).forGetter(TextInputControl::maxLength), (App)Multiline.CODEC.optionalFieldOf("multiline").forGetter(TextInputControl::multiline)).apply((Applicative)instance, TextInputControl::new)).validate(inputControl -> (inputControl.initial.length() > inputControl.maxLength()) ? DataResult.error(()) : DataResult.success(inputControl));
/*    */   }
/*    */   private final String initial; private final int maxLength; private final Optional<Multiline> multiline; public static final MapCodec<TextInputControl> CODEC;
/*    */   public static final class Multiline extends Record { private final Optional<Integer> maxLines; private final Optional<Integer> height; public static final int MAX_HEIGHT = 512; public static final Codec<Multiline> CODEC;
/*    */     public Multiline(Optional<Integer> optional, Optional<Integer> optional2) {
/*    */       this.maxLines = optional;
/*    */       this.height = optional2;
/*    */     }
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/input/TextInputControl$Multiline;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/dialog/input/TextInputControl$Multiline;
/*    */     }
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/input/TextInputControl$Multiline;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/dialog/input/TextInputControl$Multiline;
/*    */     }
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/input/TextInputControl$Multiline;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/dialog/input/TextInputControl$Multiline;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     public Optional<Integer> maxLines() {
/*    */       return this.maxLines;
/*    */     }
/*    */     public Optional<Integer> height() {
/*    */       return this.height;
/*    */     }
/*    */     static {
/* 40 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codecs.POSITIVE_INT.optionalFieldOf("max_lines").forGetter(Multiline::maxLines), (App)Codecs.rangedInt(1, 512).optionalFieldOf("height").forGetter(Multiline::height)).apply((Applicative)instance, Multiline::new));
/*    */     } }
/*    */   
/*    */   public MapCodec<TextInputControl> getCodec() {
/* 44 */     return CODEC;
/*    */   }
/*    */   
/*    */   public TextInputControl(int i, Text text, boolean bl, String string, int j, Optional<Multiline> optional) {
/*    */     this.width = i;
/*    */     this.label = text;
/*    */     this.labelVisible = bl;
/*    */     this.initial = string;
/*    */     this.maxLength = j;
/*    */     this.multiline = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/input/TextInputControl;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/input/TextInputControl;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/input/TextInputControl;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/input/TextInputControl;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/input/TextInputControl;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/dialog/input/TextInputControl;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int width() {
/*    */     return this.width;
/*    */   }
/*    */   
/*    */   public Text label() {
/*    */     return this.label;
/*    */   }
/*    */   
/*    */   public boolean labelVisible() {
/*    */     return this.labelVisible;
/*    */   }
/*    */   
/*    */   public String initial() {
/*    */     return this.initial;
/*    */   }
/*    */   
/*    */   public int maxLength() {
/*    */     return this.maxLength;
/*    */   }
/*    */   
/*    */   public Optional<Multiline> multiline() {
/*    */     return this.multiline;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\input\TextInputControl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */