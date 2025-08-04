/*    */ package net.minecraft.dialog;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.dialog.action.DialogAction;
/*    */ import net.minecraft.dialog.action.DynamicCustomDialogAction;
/*    */ import net.minecraft.dialog.action.DynamicRunCommandDialogAction;
/*    */ import net.minecraft.dialog.action.SimpleDialogAction;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.text.ClickEvent;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class DialogActionTypes {
/*    */   public static MapCodec<? extends DialogAction> registerAndGetDefault(Registry<MapCodec<? extends DialogAction>> registry) {
/* 13 */     SimpleDialogAction.CODECS.forEach((clickEventAction, codec) -> Registry.register(registry, Identifier.ofVanilla(clickEventAction.asString()), codec));
/* 14 */     Registry.register(registry, Identifier.ofVanilla("dynamic/run_command"), DynamicRunCommandDialogAction.CODEC);
/* 15 */     return (MapCodec<? extends DialogAction>)Registry.register(registry, Identifier.ofVanilla("dynamic/custom"), DynamicCustomDialogAction.CODEC);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\DialogActionTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */