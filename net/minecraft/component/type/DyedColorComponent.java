/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.List;
/*    */ import java.util.Locale;
/*    */ import java.util.function.Consumer;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.item.DyeItem;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.tooltip.TooltipAppender;
/*    */ import net.minecraft.item.tooltip.TooltipType;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.tag.ItemTags;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Formatting;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.ColorHelper;
/*    */ 
/*    */ public final class DyedColorComponent
/*    */   extends Record
/*    */   implements TooltipAppender {
/*    */   private final int rgb;
/*    */   public static final Codec<DyedColorComponent> CODEC = Codecs.RGB.xmap(DyedColorComponent::new, DyedColorComponent::rgb);
/*    */   
/*    */   public static int getColor(ItemStack stack, int defaultColor) {
/* 31 */     DyedColorComponent dyedColorComponent = (DyedColorComponent)stack.get(DataComponentTypes.DYED_COLOR);
/* 32 */     return (dyedColorComponent != null) ? ColorHelper.fullAlpha(dyedColorComponent.rgb()) : defaultColor;
/*    */   } public static final PacketCodec<ByteBuf, DyedColorComponent> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.INTEGER, DyedColorComponent::rgb, DyedColorComponent::new); public static final int DEFAULT_COLOR = -6265536; public DyedColorComponent(int i) {
/*    */     this.rgb = i;
/*    */   } public static ItemStack setColor(ItemStack stack, List<DyeItem> dyes) {
/* 36 */     if (!stack.isIn(ItemTags.DYEABLE)) {
/* 37 */       return ItemStack.EMPTY;
/*    */     }
/* 39 */     ItemStack itemStack = stack.copyWithCount(1);
/* 40 */     int i = 0;
/* 41 */     int j = 0;
/* 42 */     int k = 0;
/* 43 */     int l = 0;
/* 44 */     int m = 0;
/* 45 */     DyedColorComponent dyedColorComponent = (DyedColorComponent)itemStack.get(DataComponentTypes.DYED_COLOR);
/* 46 */     if (dyedColorComponent != null) {
/* 47 */       int i1 = ColorHelper.getRed(dyedColorComponent.rgb());
/* 48 */       int i2 = ColorHelper.getGreen(dyedColorComponent.rgb());
/* 49 */       int i3 = ColorHelper.getBlue(dyedColorComponent.rgb());
/* 50 */       l += Math.max(i1, Math.max(i2, i3));
/* 51 */       i += i1;
/* 52 */       j += i2;
/* 53 */       k += i3;
/* 54 */       m++;
/*    */     } 
/*    */     
/* 57 */     for (DyeItem dyeItem : dyes) {
/* 58 */       int i1 = dyeItem.getColor().getEntityColor();
/* 59 */       int q = ColorHelper.getRed(i1);
/* 60 */       int r = ColorHelper.getGreen(i1);
/* 61 */       int i2 = ColorHelper.getBlue(i1);
/* 62 */       l += Math.max(q, Math.max(r, i2));
/* 63 */       i += q;
/* 64 */       j += r;
/* 65 */       k += i2;
/* 66 */       m++;
/*    */     } 
/*    */     
/* 69 */     int n = i / m;
/* 70 */     int o = j / m;
/* 71 */     int p = k / m;
/* 72 */     float f = l / m;
/* 73 */     float g = Math.max(n, Math.max(o, p));
/* 74 */     n = (int)(n * f / g);
/* 75 */     o = (int)(o * f / g);
/* 76 */     p = (int)(p * f / g);
/* 77 */     int s = ColorHelper.getArgb(0, n, o, p);
/* 78 */     itemStack.set(DataComponentTypes.DYED_COLOR, new DyedColorComponent(s));
/* 79 */     return itemStack;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 85 */     if (type.isAdvanced()) {
/* 86 */       textConsumer.accept(Text.translatable("item.color", new Object[] { String.format(Locale.ROOT, "#%06X", new Object[] { Integer.valueOf(this.rgb) }) }).formatted(Formatting.GRAY));
/*    */     } else {
/* 88 */       textConsumer.accept(Text.translatable("item.dyed").formatted(new Formatting[] { Formatting.GRAY, Formatting.ITALIC }));
/*    */     } 
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/DyedColorComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/DyedColorComponent;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/DyedColorComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/DyedColorComponent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/DyedColorComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/DyedColorComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int rgb() {
/*    */     return this.rgb;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\DyedColorComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */