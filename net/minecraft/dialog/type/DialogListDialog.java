/*    */ package net.minecraft.dialog.type;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.dialog.DialogActionButtonData;
/*    */ import net.minecraft.dialog.DialogCommonData;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ 
/*    */ public final class DialogListDialog extends Record implements ColumnsDialog {
/*    */   private final DialogCommonData common;
/*    */   private final RegistryEntryList<Dialog> dialogs;
/*    */   private final Optional<DialogActionButtonData> exitAction;
/*    */   
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DialogCommonData.CODEC.forGetter(DialogListDialog::common), (App)Dialog.ENTRY_LIST_CODEC.fieldOf("dialogs").forGetter(DialogListDialog::dialogs), (App)DialogActionButtonData.CODEC.optionalFieldOf("exit_action").forGetter(DialogListDialog::exitAction), (App)Codecs.POSITIVE_INT.optionalFieldOf("columns", Integer.valueOf(2)).forGetter(DialogListDialog::columns), (App)WIDTH_CODEC.optionalFieldOf("button_width", Integer.valueOf(150)).forGetter(DialogListDialog::buttonWidth)).apply((Applicative)instance, DialogListDialog::new));
/*    */   } private final int columns; private final int buttonWidth; public static final MapCodec<DialogListDialog> CODEC; public int buttonWidth() {
/*    */     return this.buttonWidth;
/*    */   } public int columns() {
/*    */     return this.columns;
/*    */   } public Optional<DialogActionButtonData> exitAction() {
/*    */     return this.exitAction;
/*    */   }
/*    */   public RegistryEntryList<Dialog> dialogs() {
/*    */     return this.dialogs;
/*    */   }
/*    */   public MapCodec<DialogListDialog> getCodec() {
/* 27 */     return CODEC;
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
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/type/DialogListDialog;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/dialog/type/DialogListDialog;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/type/DialogListDialog;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/type/DialogListDialog;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/type/DialogListDialog;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/type/DialogListDialog;
/*    */   }
/*    */   
/*    */   public DialogListDialog(DialogCommonData dialogCommonData, RegistryEntryList<Dialog> registryEntryList, Optional<DialogActionButtonData> optional, int i, int j) {
/*    */     this.common = dialogCommonData;
/*    */     this.dialogs = registryEntryList;
/*    */     this.exitAction = optional;
/*    */     this.columns = i;
/*    */     this.buttonWidth = j;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\type\DialogListDialog.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */