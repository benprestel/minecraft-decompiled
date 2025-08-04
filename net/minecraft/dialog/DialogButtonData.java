/*    */ package net.minecraft.dialog;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ 
/*    */ public final class DialogButtonData extends Record {
/*    */   private final Text label;
/*    */   private final Optional<Text> tooltip;
/*    */   
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)TextCodecs.CODEC.fieldOf("label").forGetter(DialogButtonData::label), (App)TextCodecs.CODEC.optionalFieldOf("tooltip").forGetter(DialogButtonData::tooltip), (App)Dialog.WIDTH_CODEC.optionalFieldOf("width", Integer.valueOf(150)).forGetter(DialogButtonData::width)).apply((Applicative)instance, DialogButtonData::new));
/*    */   } private final int width; public static final int DEFAULT_WIDTH = 150; public static final MapCodec<DialogButtonData> CODEC; public int width() {
/*    */     return this.width;
/*    */   } public Optional<Text> tooltip() {
/*    */     return this.tooltip;
/*    */   } public Text label() {
/*    */     return this.label;
/*    */   }
/*    */   public DialogButtonData(Text label, int width) {
/* 22 */     this(label, Optional.empty(), width);
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/DialogButtonData;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/dialog/DialogButtonData;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/DialogButtonData;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/DialogButtonData;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/DialogButtonData;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/DialogButtonData;
/*    */   }
/*    */   
/*    */   public DialogButtonData(Text text, Optional<Text> optional, int i) {
/*    */     this.label = text;
/*    */     this.tooltip = optional;
/*    */     this.width = i;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\DialogButtonData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */