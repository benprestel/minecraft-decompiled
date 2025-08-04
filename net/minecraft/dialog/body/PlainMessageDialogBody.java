/*    */ package net.minecraft.dialog.body;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ 
/*    */ public final class PlainMessageDialogBody extends Record implements DialogBody {
/*    */   private final Text contents;
/*    */   private final int width;
/*    */   
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)TextCodecs.CODEC.fieldOf("contents").forGetter(PlainMessageDialogBody::contents), (App)Dialog.WIDTH_CODEC.optionalFieldOf("width", Integer.valueOf(200)).forGetter(PlainMessageDialogBody::width)).apply((Applicative)instance, PlainMessageDialogBody::new)); ALTERNATIVE_CODEC = Codec.withAlternative(CODEC.codec(), TextCodecs.CODEC, contents -> new PlainMessageDialogBody(contents, 200));
/*    */   }
/*    */   public static final int DEFAULT_WIDTH = 200; public static final MapCodec<PlainMessageDialogBody> CODEC; public static final Codec<PlainMessageDialogBody> ALTERNATIVE_CODEC;
/*    */   public int width() {
/*    */     return this.width;
/*    */   }
/*    */   
/*    */   public Text contents() {
/*    */     return this.contents;
/*    */   }
/*    */   
/*    */   public MapCodec<PlainMessageDialogBody> getTypeCodec() {
/* 25 */     return CODEC;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/body/PlainMessageDialogBody;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/dialog/body/PlainMessageDialogBody;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/body/PlainMessageDialogBody;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/body/PlainMessageDialogBody;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/body/PlainMessageDialogBody;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/body/PlainMessageDialogBody;
/*    */   }
/*    */   
/*    */   public PlainMessageDialogBody(Text text, int i) {
/*    */     this.contents = text;
/*    */     this.width = i;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\body\PlainMessageDialogBody.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */