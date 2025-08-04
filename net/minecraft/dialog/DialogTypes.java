/*    */ package net.minecraft.dialog;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.dialog.type.ConfirmationDialog;
/*    */ import net.minecraft.dialog.type.Dialog;
/*    */ import net.minecraft.dialog.type.DialogListDialog;
/*    */ import net.minecraft.dialog.type.MultiActionDialog;
/*    */ import net.minecraft.dialog.type.NoticeDialog;
/*    */ import net.minecraft.dialog.type.ServerLinksDialog;
/*    */ import net.minecraft.registry.Registry;
/*    */ 
/*    */ public class DialogTypes {
/*    */   public static MapCodec<? extends Dialog> registerAndGetDefault(Registry<MapCodec<? extends Dialog>> registry) {
/* 14 */     Registry.register(registry, "notice", NoticeDialog.CODEC);
/* 15 */     Registry.register(registry, "server_links", ServerLinksDialog.CODEC);
/* 16 */     Registry.register(registry, "dialog_list", DialogListDialog.CODEC);
/* 17 */     Registry.register(registry, "multi_action", MultiActionDialog.CODEC);
/* 18 */     return (MapCodec<? extends Dialog>)Registry.register(registry, "confirmation", ConfirmationDialog.CODEC);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\DialogTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */