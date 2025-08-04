/*    */ package net.minecraft.dialog.body;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.item.ItemStack;
/*    */ 
/*    */ public final class ItemDialogBody extends Record implements DialogBody {
/*    */   private final ItemStack item;
/*    */   private final Optional<PlainMessageDialogBody> description;
/*    */   private final boolean showDecorations;
/*    */   
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)ItemStack.VALIDATED_CODEC.fieldOf("item").forGetter(ItemDialogBody::item), (App)PlainMessageDialogBody.ALTERNATIVE_CODEC.optionalFieldOf("description").forGetter(ItemDialogBody::description), (App)Codec.BOOL.optionalFieldOf("show_decorations", Boolean.valueOf(true)).forGetter(ItemDialogBody::showDecorations), (App)Codec.BOOL.optionalFieldOf("show_tooltip", Boolean.valueOf(true)).forGetter(ItemDialogBody::showTooltip), (App)Codecs.rangedInt(1, 256).optionalFieldOf("width", Integer.valueOf(16)).forGetter(ItemDialogBody::width), (App)Codecs.rangedInt(1, 256).optionalFieldOf("height", Integer.valueOf(16)).forGetter(ItemDialogBody::height)).apply((Applicative)instance, ItemDialogBody::new));
/*    */   } private final boolean showTooltip; private final int width; private final int height; public static final MapCodec<ItemDialogBody> CODEC; public int height() {
/*    */     return this.height;
/*    */   } public int width() {
/*    */     return this.width;
/*    */   }
/*    */   public boolean showTooltip() {
/*    */     return this.showTooltip;
/*    */   }
/*    */   public boolean showDecorations() {
/*    */     return this.showDecorations;
/*    */   }
/*    */   public MapCodec<ItemDialogBody> getTypeCodec() {
/* 26 */     return CODEC;
/*    */   }
/*    */   
/*    */   public Optional<PlainMessageDialogBody> description() {
/*    */     return this.description;
/*    */   }
/*    */   
/*    */   public ItemStack item() {
/*    */     return this.item;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/dialog/body/ItemDialogBody;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/dialog/body/ItemDialogBody;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/dialog/body/ItemDialogBody;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/body/ItemDialogBody;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/dialog/body/ItemDialogBody;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/dialog/body/ItemDialogBody;
/*    */   }
/*    */   
/*    */   public ItemDialogBody(ItemStack itemStack, Optional<PlainMessageDialogBody> optional, boolean bl, boolean bl2, int i, int j) {
/*    */     this.item = itemStack;
/*    */     this.description = optional;
/*    */     this.showDecorations = bl;
/*    */     this.showTooltip = bl2;
/*    */     this.width = i;
/*    */     this.height = j;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\dialog\body\ItemDialogBody.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */