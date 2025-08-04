/*    */ package net.minecraft.dialog.type;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.dialog.DialogActionButtonData;
/*    */ import net.minecraft.dialog.DialogCommonData;
/*    */ 
/*    */ public final class ConfirmationDialog extends Record implements SimpleDialog {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DialogCommonData.CODEC.forGetter(ConfirmationDialog::common), (App)DialogActionButtonData.CODEC.fieldOf("yes").forGetter(ConfirmationDialog::yesButton), (App)DialogActionButtonData.CODEC.fieldOf("no").forGetter(ConfirmationDialog::noButton)).apply((Applicative)instance, ConfirmationDialog::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final DialogCommonData common;
/*    */   private final DialogActionButtonData yesButton;
/*    */   private final DialogActionButtonData noButton;
/*    */   public static final MapCodec<ConfirmationDialog> CODEC;
/*    */   
/*    */   public MapCodec<ConfirmationDialog> getCodec() {
/* 23 */     return CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<DialogAction> getCancelAction() {
/* 28 */     return this.noButton.action();
/*    */   }
/*    */ 
/*    */   
/*    */   public List<DialogActionButtonData> getButtons() {
/* 33 */     return List.of(this.yesButton, this.noButton);
/*    */   }
/*    */   
/*    */   public ConfirmationDialog(DialogCommonData dialogCommonData, DialogActionButtonData dialogActionButtonData, DialogActionButtonData dialogActionButtonData2) {
/*    */     this.common = dialogCommonData;
/*    */     this.yesButton = dialogActionButtonData;
/*    */     this.noButton = dialogActionButtonData2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/type/ConfirmationDialog;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/type/ConfirmationDialog;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/type/ConfirmationDialog;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/type/ConfirmationDialog;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/type/ConfirmationDialog;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/dialog/type/ConfirmationDialog;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public DialogCommonData common() {
/*    */     return this.common;
/*    */   }
/*    */   
/*    */   public DialogActionButtonData yesButton() {
/*    */     return this.yesButton;
/*    */   }
/*    */   
/*    */   public DialogActionButtonData noButton() {
/*    */     return this.noButton;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\type\ConfirmationDialog.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */