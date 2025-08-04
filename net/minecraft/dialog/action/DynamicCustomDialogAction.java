/*    */ package net.minecraft.dialog.action;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.text.ClickEvent;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class DynamicCustomDialogAction extends Record implements DialogAction {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Identifier.CODEC.fieldOf("id").forGetter(DynamicCustomDialogAction::id), (App)NbtCompound.CODEC.optionalFieldOf("additions").forGetter(DynamicCustomDialogAction::additions)).apply((Applicative)instance, DynamicCustomDialogAction::new));
/*    */   }
/*    */ 
/*    */   
/*    */   private final Identifier id;
/*    */   private final Optional<NbtCompound> additions;
/*    */   public static final MapCodec<DynamicCustomDialogAction> CODEC;
/*    */   
/*    */   public MapCodec<DynamicCustomDialogAction> getCodec() {
/* 22 */     return CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<ClickEvent> createClickEvent(Map<String, DialogAction.ValueGetter> valueGetters) {
/* 27 */     NbtCompound nbtCompound = this.additions.<NbtCompound>map(NbtCompound::copy).orElseGet(NbtCompound::new);
/* 28 */     valueGetters.forEach((string, valueGetter) -> nbtCompound.put(string, valueGetter.getAsNbt()));
/* 29 */     return (Optional)Optional.of(new ClickEvent.Custom(this.id, Optional.of(nbtCompound)));
/*    */   }
/*    */   
/*    */   public DynamicCustomDialogAction(Identifier identifier, Optional<NbtCompound> optional) {
/*    */     this.id = identifier;
/*    */     this.additions = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/action/DynamicCustomDialogAction;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/action/DynamicCustomDialogAction;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/action/DynamicCustomDialogAction;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/action/DynamicCustomDialogAction;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/action/DynamicCustomDialogAction;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/dialog/action/DynamicCustomDialogAction;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Identifier id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public Optional<NbtCompound> additions() {
/*    */     return this.additions;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\action\DynamicCustomDialogAction.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */