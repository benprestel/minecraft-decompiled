/*    */ package net.minecraft.village;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.UnaryOperator;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.predicate.component.ComponentMapPredicate;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ 
/*    */ public final class TradedItem extends Record {
/*    */   private final RegistryEntry<Item> item;
/*    */   private final int count;
/* 20 */   public static final PacketCodec<RegistryByteBuf, TradedItem> PACKET_CODEC = PacketCodec.tuple(Item.ENTRY_PACKET_CODEC, TradedItem::item, PacketCodecs.VAR_INT, TradedItem::count, ComponentMapPredicate.PACKET_CODEC, TradedItem::components, TradedItem::new); private final ComponentMapPredicate components; private final ItemStack itemStack; public static final Codec<TradedItem> CODEC; public static final PacketCodec<RegistryByteBuf, Optional<TradedItem>> OPTIONAL_PACKET_CODEC = PACKET_CODEC.collect(PacketCodecs::optional); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Item.ENTRY_CODEC.fieldOf("id").forGetter(TradedItem::item), (App)Codecs.POSITIVE_INT.fieldOf("count").orElse(Integer.valueOf(1)).forGetter(TradedItem::count), (App)ComponentMapPredicate.CODEC.optionalFieldOf("components", ComponentMapPredicate.EMPTY).forGetter(TradedItem::components)).apply((Applicative)instance, TradedItem::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TradedItem(ItemConvertible item) {
/* 39 */     this(item, 1);
/*    */   }
/*    */   
/*    */   public TradedItem(ItemConvertible item, int count) {
/* 43 */     this((RegistryEntry<Item>)item.asItem().getRegistryEntry(), count, ComponentMapPredicate.EMPTY);
/*    */   }
/*    */   
/*    */   public TradedItem(RegistryEntry<Item> item, int count, ComponentMapPredicate components) {
/* 47 */     this(item, count, components, createDisplayStack(item, count, components));
/*    */   }
/*    */   
/*    */   public TradedItem withComponents(UnaryOperator<ComponentMapPredicate.Builder> builderCallback) {
/* 51 */     return new TradedItem(this.item, this.count, ((ComponentMapPredicate.Builder)builderCallback.apply(ComponentMapPredicate.builder())).build());
/*    */   }
/*    */   
/*    */   private static ItemStack createDisplayStack(RegistryEntry<Item> item, int count, ComponentMapPredicate components) {
/* 55 */     return new ItemStack(item, count, components.toChanges());
/*    */   }
/*    */   
/*    */   public boolean matches(ItemStack stack) {
/* 59 */     return (stack.itemMatches(this.item) && this.components.test((ComponentsAccess)stack));
/*    */   }
/*    */   
/*    */   public TradedItem(RegistryEntry<Item> registryEntry, int i, ComponentMapPredicate componentMapPredicate, ItemStack itemStack) {
/*    */     this.item = registryEntry;
/*    */     this.count = i;
/*    */     this.components = componentMapPredicate;
/*    */     this.itemStack = itemStack;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/village/TradedItem;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/village/TradedItem;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/village/TradedItem;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/village/TradedItem;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/village/TradedItem;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/village/TradedItem;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<Item> item() {
/*    */     return this.item;
/*    */   }
/*    */   
/*    */   public int count() {
/*    */     return this.count;
/*    */   }
/*    */   
/*    */   public ComponentMapPredicate components() {
/*    */     return this.components;
/*    */   }
/*    */   
/*    */   public ItemStack itemStack() {
/*    */     return this.itemStack;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\village\TradedItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */