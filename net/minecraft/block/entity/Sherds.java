/*    */ package net.minecraft.block.entity;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Consumer;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.item.tooltip.TooltipAppender;
/*    */ import net.minecraft.item.tooltip.TooltipType;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.screen.ScreenTexts;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Formatting;
/*    */ 
/*    */ public final class Sherds
/*    */   extends Record implements TooltipAppender {
/*    */   private final Optional<Item> back;
/*    */   private final Optional<Item> left;
/*    */   private final Optional<Item> right;
/*    */   
/*    */   private Sherds(List<Item> sherds) {
/* 32 */     this(getSherd(sherds, 0), getSherd(sherds, 1), getSherd(sherds, 2), getSherd(sherds, 3));
/*    */   }
/*    */   private final Optional<Item> front; public static final Sherds DEFAULT = new Sherds(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()); public static final Codec<Sherds> CODEC = Registries.ITEM.getCodec().sizeLimitedListOf(4).xmap(Sherds::new, Sherds::toList); public static final PacketCodec<RegistryByteBuf, Sherds> PACKET_CODEC = PacketCodecs.registryValue(RegistryKeys.ITEM).collect(PacketCodecs.toList(4)).xmap(Sherds::new, Sherds::toList);
/*    */   public Sherds(Item back, Item left, Item right, Item front) {
/* 36 */     this(List.of(back, left, right, front));
/*    */   }
/*    */   
/*    */   private static Optional<Item> getSherd(List<Item> sherds, int index) {
/* 40 */     if (index >= sherds.size()) {
/* 41 */       return Optional.empty();
/*    */     }
/* 43 */     Item item = sherds.get(index);
/* 44 */     return (item == Items.BRICK) ? Optional.<Item>empty() : Optional.<Item>of(item);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Item> toList() {
/* 49 */     return Stream.<Optional>of(new Optional[] { this.back, this.left, this.right, this.front }).map(item -> (Item)item.orElse(Items.BRICK)).toList();
/*    */   }
/*    */ 
/*    */   
/*    */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 54 */     if (equals(DEFAULT))
/* 55 */       return;  textConsumer.accept(ScreenTexts.EMPTY);
/* 56 */     appendSherdTooltip(textConsumer, this.front);
/* 57 */     appendSherdTooltip(textConsumer, this.left);
/* 58 */     appendSherdTooltip(textConsumer, this.right);
/* 59 */     appendSherdTooltip(textConsumer, this.back);
/*    */   }
/*    */ 
/*    */   
/*    */   private static void appendSherdTooltip(Consumer<Text> textConsumer, Optional<Item> sherdItem) {
/* 64 */     textConsumer.accept((new ItemStack((ItemConvertible)sherdItem.orElse(Items.BRICK), 1)).getName().copyContentOnly().formatted(Formatting.GRAY));
/*    */   }
/*    */   
/*    */   public Sherds(Optional<Item> optional, Optional<Item> optional2, Optional<Item> optional3, Optional<Item> optional4) {
/*    */     this.back = optional;
/*    */     this.left = optional2;
/*    */     this.right = optional3;
/*    */     this.front = optional4;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/block/entity/Sherds;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/block/entity/Sherds;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/entity/Sherds;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/block/entity/Sherds;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/block/entity/Sherds;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/block/entity/Sherds;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Optional<Item> back() {
/*    */     return this.back;
/*    */   }
/*    */   
/*    */   public Optional<Item> left() {
/*    */     return this.left;
/*    */   }
/*    */   
/*    */   public Optional<Item> right() {
/*    */     return this.right;
/*    */   }
/*    */   
/*    */   public Optional<Item> front() {
/*    */     return this.front;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\Sherds.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */