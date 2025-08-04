/*    */ package net.minecraft.dialog.action;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.Collections;
/*    */ import java.util.EnumMap;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.text.ClickEvent;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class SimpleDialogAction
/*    */   extends Record
/*    */   implements DialogAction
/*    */ {
/*    */   private final ClickEvent value;
/*    */   public static final Map<ClickEvent.Action, MapCodec<SimpleDialogAction>> CODECS;
/*    */   
/*    */   public MapCodec<SimpleDialogAction> getCodec() {
/* 27 */     return CODECS.get(this.value.getAction());
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<ClickEvent> createClickEvent(Map<String, DialogAction.ValueGetter> valueGetters) {
/* 32 */     return Optional.of(this.value);
/*    */   }
/*    */   
/*    */   public SimpleDialogAction(ClickEvent clickEvent) {
/*    */     this.value = clickEvent;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/action/SimpleDialogAction;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/action/SimpleDialogAction;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/action/SimpleDialogAction;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/action/SimpleDialogAction;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/action/SimpleDialogAction;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/dialog/action/SimpleDialogAction;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public ClickEvent value() {
/*    */     return this.value;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODECS = (Map<ClickEvent.Action, MapCodec<SimpleDialogAction>>)Util.make(() -> {
/*    */           Map<ClickEvent.Action, MapCodec<SimpleDialogAction>> map = new EnumMap<>(ClickEvent.Action.class);
/*    */           for (ClickEvent.Action action : (ClickEvent.Action[])ClickEvent.Action.class.getEnumConstants()) {
/*    */             if (action.isUserDefinable()) {
/*    */               MapCodec<ClickEvent> mapCodec = action.getCodec();
/*    */               map.put(action, mapCodec.xmap(SimpleDialogAction::new, SimpleDialogAction::value));
/*    */             } 
/*    */           } 
/*    */           return (Supplier)Collections.unmodifiableMap(map);
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\action\SimpleDialogAction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */