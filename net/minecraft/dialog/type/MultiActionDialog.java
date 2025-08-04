/*    */ package net.minecraft.dialog.type;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.dialog.DialogActionButtonData;
/*    */ import net.minecraft.dialog.DialogCommonData;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class MultiActionDialog extends Record implements ColumnsDialog {
/*    */   private final DialogCommonData common;
/*    */   private final List<DialogActionButtonData> actions;
/*    */   
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)DialogCommonData.CODEC.forGetter(MultiActionDialog::common), (App)Codecs.nonEmptyList(DialogActionButtonData.CODEC.listOf()).fieldOf("actions").forGetter(MultiActionDialog::actions), (App)DialogActionButtonData.CODEC.optionalFieldOf("exit_action").forGetter(MultiActionDialog::exitAction), (App)Codecs.POSITIVE_INT.optionalFieldOf("columns", Integer.valueOf(2)).forGetter(MultiActionDialog::columns)).apply((Applicative)instance, MultiActionDialog::new));
/*    */   } private final Optional<DialogActionButtonData> exitAction; private final int columns; public static final MapCodec<MultiActionDialog> CODEC; public int columns() {
/*    */     return this.columns;
/*    */   }
/*    */   public Optional<DialogActionButtonData> exitAction() {
/*    */     return this.exitAction;
/*    */   }
/*    */   public List<DialogActionButtonData> actions() {
/*    */     return this.actions;
/*    */   }
/*    */   public MapCodec<MultiActionDialog> getCodec() {
/* 25 */     return CODEC;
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
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/type/MultiActionDialog;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/dialog/type/MultiActionDialog;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/type/MultiActionDialog;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/type/MultiActionDialog;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/type/MultiActionDialog;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/type/MultiActionDialog;
/*    */   }
/*    */   
/*    */   public MultiActionDialog(DialogCommonData dialogCommonData, List<DialogActionButtonData> list, Optional<DialogActionButtonData> optional, int i) {
/*    */     this.common = dialogCommonData;
/*    */     this.actions = list;
/*    */     this.exitAction = optional;
/*    */     this.columns = i;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\type\MultiActionDialog.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */