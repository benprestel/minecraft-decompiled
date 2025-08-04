/*    */ package net.minecraft.dialog.type;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.dialog.DialogActionButtonData;
/*    */ import net.minecraft.dialog.action.DialogAction;
/*    */ 
/*    */ public interface ColumnsDialog
/*    */   extends Dialog
/*    */ {
/*    */   MapCodec<? extends ColumnsDialog> getCodec();
/*    */   
/*    */   int columns();
/*    */   
/*    */   Optional<DialogActionButtonData> exitAction();
/*    */   
/*    */   default Optional<DialogAction> getCancelAction() {
/* 18 */     return exitAction().flatMap(DialogActionButtonData::action);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\type\ColumnsDialog.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */