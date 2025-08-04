/*    */ package net.minecraft.dialog.body;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.List;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public interface DialogBody {
/*    */   public static final Codec<DialogBody> CODEC;
/* 10 */   public static final Codec<List<DialogBody>> LIST_CODEC = Codecs.listOrSingle(CODEC); static { CODEC = Registries.DIALOG_BODY_TYPE.getCodec().dispatch(DialogBody::getTypeCodec, mapCodec -> mapCodec); }
/*    */ 
/*    */   
/*    */   MapCodec<? extends DialogBody> getTypeCodec();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\body\DialogBody.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */