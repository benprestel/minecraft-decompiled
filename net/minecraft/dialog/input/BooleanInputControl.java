/*    */ package net.minecraft.dialog.input;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ 
/*    */ public final class BooleanInputControl extends Record implements InputControl {
/*    */   private final Text label;
/*    */   private final boolean initial;
/*    */   
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)TextCodecs.CODEC.fieldOf("label").forGetter(BooleanInputControl::label), (App)Codec.BOOL.optionalFieldOf("initial", Boolean.valueOf(false)).forGetter(BooleanInputControl::initial), (App)Codec.STRING.optionalFieldOf("on_true", "true").forGetter(BooleanInputControl::onTrue), (App)Codec.STRING.optionalFieldOf("on_false", "false").forGetter(BooleanInputControl::onFalse)).apply((Applicative)instance, BooleanInputControl::new));
/*    */   } private final String onTrue; private final String onFalse; public static final MapCodec<BooleanInputControl> CODEC; public String onFalse() {
/*    */     return this.onFalse;
/*    */   }
/*    */   public String onTrue() {
/*    */     return this.onTrue;
/*    */   }
/*    */   public boolean initial() {
/*    */     return this.initial;
/*    */   }
/*    */   public MapCodec<BooleanInputControl> getCodec() {
/* 22 */     return CODEC;
/*    */   }
/*    */   
/*    */   public Text label() {
/*    */     return this.label;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/input/BooleanInputControl;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/dialog/input/BooleanInputControl;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/input/BooleanInputControl;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/input/BooleanInputControl;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/input/BooleanInputControl;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/input/BooleanInputControl;
/*    */   }
/*    */   
/*    */   public BooleanInputControl(Text text, boolean bl, String string, String string2) {
/*    */     this.label = text;
/*    */     this.initial = bl;
/*    */     this.onTrue = string;
/*    */     this.onFalse = string2;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\input\BooleanInputControl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */