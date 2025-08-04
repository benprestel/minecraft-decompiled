/*    */ package net.minecraft.dialog;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.dialog.body.DialogBody;
/*    */ import net.minecraft.dialog.body.ItemDialogBody;
/*    */ import net.minecraft.dialog.body.PlainMessageDialogBody;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class DialogBodyTypes {
/*    */   public static MapCodec<? extends DialogBody> registerAndGetDefault(Registry<MapCodec<? extends DialogBody>> registry) {
/* 12 */     Registry.register(registry, Identifier.ofVanilla("item"), ItemDialogBody.CODEC);
/* 13 */     return (MapCodec<? extends DialogBody>)Registry.register(registry, Identifier.ofVanilla("plain_message"), PlainMessageDialogBody.CODEC);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\DialogBodyTypes.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */