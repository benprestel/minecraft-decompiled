/*     */ package net.minecraft.component.type;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.List;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.tooltip.TooltipAppender;
/*     */ import net.minecraft.item.tooltip.TooltipType;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Formatting;
/*     */ 
/*     */ public final class ChargedProjectilesComponent
/*     */   implements TooltipAppender {
/*  23 */   public static final ChargedProjectilesComponent DEFAULT = new ChargedProjectilesComponent(List.of()); public static final Codec<ChargedProjectilesComponent> CODEC; static { CODEC = ItemStack.CODEC.listOf().xmap(ChargedProjectilesComponent::new, chargedProjectilesComponent -> chargedProjectilesComponent.projectiles);
/*     */ 
/*     */     
/*  26 */     PACKET_CODEC = ItemStack.PACKET_CODEC.collect(PacketCodecs.toList()).xmap(ChargedProjectilesComponent::new, component -> component.projectiles); }
/*     */   
/*     */   public static final PacketCodec<RegistryByteBuf, ChargedProjectilesComponent> PACKET_CODEC; private final List<ItemStack> projectiles;
/*     */   private ChargedProjectilesComponent(List<ItemStack> projectiles) {
/*  30 */     this.projectiles = projectiles;
/*     */   }
/*     */   
/*     */   public static ChargedProjectilesComponent of(ItemStack projectile) {
/*  34 */     return new ChargedProjectilesComponent(List.of(projectile.copy()));
/*     */   }
/*     */   
/*     */   public static ChargedProjectilesComponent of(List<ItemStack> projectiles) {
/*  38 */     return new ChargedProjectilesComponent(List.copyOf(Lists.transform(projectiles, ItemStack::copy)));
/*     */   }
/*     */   
/*     */   public boolean contains(Item item) {
/*  42 */     for (ItemStack itemStack : this.projectiles) {
/*  43 */       if (itemStack.isOf(item)) {
/*  44 */         return true;
/*     */       }
/*     */     } 
/*     */     
/*  48 */     return false;
/*     */   }
/*     */   
/*     */   public List<ItemStack> getProjectiles() {
/*  52 */     return Lists.transform(this.projectiles, ItemStack::copy);
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/*  56 */     return this.projectiles.isEmpty();
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/*  60 */     if (this == o)
/*  61 */       return true; 
/*  62 */     if (o instanceof ChargedProjectilesComponent) { ChargedProjectilesComponent chargedProjectilesComponent = (ChargedProjectilesComponent)o; if (ItemStack.stacksEqual(this.projectiles, chargedProjectilesComponent.projectiles)); }  return false;
/*     */   }
/*     */   
/*     */   public int hashCode() {
/*  66 */     return ItemStack.listHashCode(this.projectiles);
/*     */   }
/*     */   
/*     */   public String toString() {
/*  70 */     return "ChargedProjectiles[items=" + String.valueOf(this.projectiles) + "]";
/*     */   }
/*     */ 
/*     */   
/*     */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/*  75 */     ItemStack itemStack = null;
/*  76 */     int i = 0;
/*     */     
/*  78 */     for (ItemStack itemStack2 : this.projectiles) {
/*  79 */       if (itemStack == null) {
/*  80 */         itemStack = itemStack2;
/*  81 */         i = 1; continue;
/*  82 */       }  if (ItemStack.areEqual(itemStack, itemStack2)) {
/*  83 */         i++; continue;
/*     */       } 
/*  85 */       appendProjectileTooltip(context, textConsumer, itemStack, i);
/*  86 */       itemStack = itemStack2;
/*  87 */       i = 1;
/*     */     } 
/*     */ 
/*     */     
/*  91 */     if (itemStack != null) {
/*  92 */       appendProjectileTooltip(context, textConsumer, itemStack, i);
/*     */     }
/*     */   }
/*     */   
/*     */   private static void appendProjectileTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, ItemStack projectile, int count) {
/*  97 */     if (count == 1) {
/*  98 */       textConsumer.accept(Text.translatable("item.minecraft.crossbow.projectile.single", new Object[] { projectile.toHoverableText() }));
/*     */     } else {
/* 100 */       textConsumer.accept(Text.translatable("item.minecraft.crossbow.projectile.multiple", new Object[] { Integer.valueOf(count), projectile.toHoverableText() }));
/*     */     } 
/*     */     
/* 103 */     TooltipDisplayComponent tooltipDisplayComponent = (TooltipDisplayComponent)projectile.getOrDefault(DataComponentTypes.TOOLTIP_DISPLAY, TooltipDisplayComponent.DEFAULT);
/*     */     
/* 105 */     projectile.appendTooltip(context, tooltipDisplayComponent, null, (TooltipType)TooltipType.BASIC, tooltip -> consumer.accept(Text.literal("  ").append(tooltip).formatted(Formatting.GRAY)));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\ChargedProjectilesComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */