/*    */ package net.minecraft.dialog.action;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.text.ClickEvent;
/*    */ 
/*    */ public final class DynamicRunCommandDialogAction extends Record implements DialogAction {
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)ParsedTemplate.CODEC.fieldOf("template").forGetter(DynamicRunCommandDialogAction::template)).apply((Applicative)instance, DynamicRunCommandDialogAction::new));
/*    */   }
/*    */   private final ParsedTemplate template;
/*    */   public static final MapCodec<DynamicRunCommandDialogAction> CODEC;
/*    */   
/*    */   public MapCodec<DynamicRunCommandDialogAction> getCodec() {
/* 17 */     return CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<ClickEvent> createClickEvent(Map<String, DialogAction.ValueGetter> valueGetters) {
/* 22 */     String string = this.template.apply(DialogAction.ValueGetter.resolveAll(valueGetters));
/* 23 */     return (Optional)Optional.of(new ClickEvent.RunCommand(string));
/*    */   }
/*    */   
/*    */   public DynamicRunCommandDialogAction(ParsedTemplate parsedTemplate) {
/*    */     this.template = parsedTemplate;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/action/DynamicRunCommandDialogAction;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/action/DynamicRunCommandDialogAction;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/action/DynamicRunCommandDialogAction;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/action/DynamicRunCommandDialogAction;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/action/DynamicRunCommandDialogAction;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/dialog/action/DynamicRunCommandDialogAction;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public ParsedTemplate template() {
/*    */     return this.template;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\action\DynamicRunCommandDialogAction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */