/*    */ package net.minecraft.dialog.type;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.dialog.DialogActionButtonData;
/*    */ import net.minecraft.dialog.DialogButtonData;
/*    */ import net.minecraft.dialog.DialogCommonData;
/*    */ import net.minecraft.dialog.action.DialogAction;
/*    */ 
/*    */ public final class NoticeDialog extends Record implements SimpleDialog {
/*    */   private final DialogCommonData common;
/* 16 */   public static final DialogActionButtonData OK_BUTTON = new DialogActionButtonData(new DialogButtonData(ScreenTexts.OK, 150), Optional.empty()); private final DialogActionButtonData action; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DialogCommonData.CODEC.forGetter(NoticeDialog::common), (App)DialogActionButtonData.CODEC.optionalFieldOf("action", OK_BUTTON).forGetter(NoticeDialog::action)).apply((Applicative)instance, NoticeDialog::new)); }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<NoticeDialog> CODEC;
/*    */ 
/*    */   
/*    */   public MapCodec<NoticeDialog> getCodec() {
/* 24 */     return CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<DialogAction> getCancelAction() {
/* 29 */     return this.action.action();
/*    */   }
/*    */ 
/*    */   
/*    */   public List<DialogActionButtonData> getButtons() {
/* 34 */     return List.of(this.action);
/*    */   }
/*    */   
/*    */   public NoticeDialog(DialogCommonData dialogCommonData, DialogActionButtonData dialogActionButtonData) {
/*    */     this.common = dialogCommonData;
/*    */     this.action = dialogActionButtonData;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/type/NoticeDialog;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/type/NoticeDialog;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/type/NoticeDialog;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/type/NoticeDialog;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/type/NoticeDialog;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/dialog/type/NoticeDialog;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public DialogCommonData common() {
/*    */     return this.common;
/*    */   }
/*    */   
/*    */   public DialogActionButtonData action() {
/*    */     return this.action;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\type\NoticeDialog.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */