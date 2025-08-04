/*    */ package net.minecraft.dialog;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function7;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.dialog.body.DialogBody;
/*    */ import net.minecraft.dialog.type.DialogInput;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ 
/*    */ 
/*    */ public final class DialogCommonData
/*    */   extends Record
/*    */ {
/*    */   private final Text title;
/*    */   private final Optional<Text> externalTitle;
/*    */   private final boolean canCloseWithEscape;
/*    */   private final boolean pause;
/*    */   
/*    */   static {
/* 27 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)TextCodecs.CODEC.fieldOf("title").forGetter(DialogCommonData::title), (App)TextCodecs.CODEC.optionalFieldOf("external_title").forGetter(DialogCommonData::externalTitle), (App)Codec.BOOL.optionalFieldOf("can_close_with_escape", Boolean.valueOf(true)).forGetter(DialogCommonData::canCloseWithEscape), (App)Codec.BOOL.optionalFieldOf("pause", Boolean.valueOf(true)).forGetter(DialogCommonData::pause), (App)AfterAction.CODEC.optionalFieldOf("after_action", AfterAction.CLOSE).forGetter(DialogCommonData::afterAction), (App)DialogBody.LIST_CODEC.optionalFieldOf("body", List.of()).forGetter(DialogCommonData::body), (App)DialogInput.CODEC.listOf().optionalFieldOf("inputs", List.of()).forGetter(DialogCommonData::inputs)).apply((Applicative)instance, DialogCommonData::new)).validate(data -> 
/*    */ 
/*    */         
/* 30 */         (data.pause && !data.afterAction.canUnpause()) ? DataResult.error(()) : DataResult.success(data));
/*    */   }
/*    */   private final AfterAction afterAction; private final List<DialogBody> body; private final List<DialogInput> inputs;
/*    */   public static final MapCodec<DialogCommonData> CODEC;
/*    */   
/*    */   public Text getExternalTitle() {
/* 36 */     return this.externalTitle.orElse(this.title);
/*    */   }
/*    */   
/*    */   public DialogCommonData(Text text, Optional<Text> optional, boolean bl, boolean bl2, AfterAction afterAction, List<DialogBody> list, List<DialogInput> list2) {
/*    */     this.title = text;
/*    */     this.externalTitle = optional;
/*    */     this.canCloseWithEscape = bl;
/*    */     this.pause = bl2;
/*    */     this.afterAction = afterAction;
/*    */     this.body = list;
/*    */     this.inputs = list2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/DialogCommonData;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/DialogCommonData;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/DialogCommonData;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/DialogCommonData;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/DialogCommonData;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/dialog/DialogCommonData;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Text title() {
/*    */     return this.title;
/*    */   }
/*    */   
/*    */   public Optional<Text> externalTitle() {
/*    */     return this.externalTitle;
/*    */   }
/*    */   
/*    */   public boolean canCloseWithEscape() {
/*    */     return this.canCloseWithEscape;
/*    */   }
/*    */   
/*    */   public boolean pause() {
/*    */     return this.pause;
/*    */   }
/*    */   
/*    */   public AfterAction afterAction() {
/*    */     return this.afterAction;
/*    */   }
/*    */   
/*    */   public List<DialogBody> body() {
/*    */     return this.body;
/*    */   }
/*    */   
/*    */   public List<DialogInput> inputs() {
/*    */     return this.inputs;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\DialogCommonData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */