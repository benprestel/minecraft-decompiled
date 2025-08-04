/*    */ package net.minecraft.dialog.type;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.dialog.DialogActionButtonData;
/*    */ import net.minecraft.dialog.DialogCommonData;
/*    */ 
/*    */ public final class ServerLinksDialog extends Record implements ColumnsDialog {
/*    */   private final DialogCommonData common;
/*    */   private final Optional<DialogActionButtonData> exitAction;
/*    */   
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DialogCommonData.CODEC.forGetter(ServerLinksDialog::common), (App)DialogActionButtonData.CODEC.optionalFieldOf("exit_action").forGetter(ServerLinksDialog::exitAction), (App)Codecs.POSITIVE_INT.optionalFieldOf("columns", Integer.valueOf(2)).forGetter(ServerLinksDialog::columns), (App)WIDTH_CODEC.optionalFieldOf("button_width", Integer.valueOf(150)).forGetter(ServerLinksDialog::buttonWidth)).apply((Applicative)instance, ServerLinksDialog::new));
/*    */   } private final int columns; private final int buttonWidth; public static final MapCodec<ServerLinksDialog> CODEC; public int buttonWidth() {
/*    */     return this.buttonWidth;
/*    */   }
/*    */   public int columns() {
/*    */     return this.columns;
/*    */   }
/*    */   public Optional<DialogActionButtonData> exitAction() {
/*    */     return this.exitAction;
/*    */   }
/*    */   public MapCodec<ServerLinksDialog> getCodec() {
/* 23 */     return CODEC;
/*    */   }
/*    */   
/*    */   public DialogCommonData common() {
/*    */     return this.common;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/type/ServerLinksDialog;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/dialog/type/ServerLinksDialog;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/type/ServerLinksDialog;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/type/ServerLinksDialog;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/type/ServerLinksDialog;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/type/ServerLinksDialog;
/*    */   }
/*    */   
/*    */   public ServerLinksDialog(DialogCommonData dialogCommonData, Optional<DialogActionButtonData> optional, int i, int j) {
/*    */     this.common = dialogCommonData;
/*    */     this.exitAction = optional;
/*    */     this.columns = i;
/*    */     this.buttonWidth = j;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\type\ServerLinksDialog.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */