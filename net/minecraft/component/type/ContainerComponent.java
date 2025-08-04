/*     */ package net.minecraft.component.type;
/*     */ 
/*     */ import com.google.common.collect.Iterables;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.OptionalInt;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.tooltip.TooltipAppender;
/*     */ import net.minecraft.item.tooltip.TooltipType;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class ContainerComponent
/*     */   implements TooltipAppender
/*     */ {
/*     */   private static final int ALL_SLOTS_EMPTY = -1;
/*     */   private static final int MAX_SLOTS = 256;
/*  38 */   public static final ContainerComponent DEFAULT = new ContainerComponent(DefaultedList.of()); public static final Codec<ContainerComponent> CODEC = Slot.CODEC.sizeLimitedListOf(256).xmap(ContainerComponent::fromSlots, ContainerComponent::collectSlots); public static final PacketCodec<RegistryByteBuf, ContainerComponent> PACKET_CODEC; static { PACKET_CODEC = ItemStack.OPTIONAL_PACKET_CODEC.collect(PacketCodecs.toList(256)).xmap(ContainerComponent::new, component -> component.stacks); }
/*     */   
/*     */   private final DefaultedList<ItemStack> stacks; private final int hashCode;
/*     */   
/*     */   private ContainerComponent(DefaultedList<ItemStack> stacks) {
/*  43 */     if (stacks.size() > 256) {
/*  44 */       throw new IllegalArgumentException("Got " + stacks.size() + " items, but maximum is 256");
/*     */     }
/*  46 */     this.stacks = stacks;
/*  47 */     this.hashCode = ItemStack.listHashCode((List)stacks);
/*     */   }
/*     */ 
/*     */   
/*     */   private ContainerComponent(int size) {
/*  52 */     this(DefaultedList.ofSize(size, ItemStack.EMPTY));
/*     */   }
/*     */   
/*     */   private ContainerComponent(List<ItemStack> stacks) {
/*  56 */     this(stacks.size());
/*     */     
/*  58 */     for (int i = 0; i < stacks.size(); i++) {
/*  59 */       this.stacks.set(i, stacks.get(i));
/*     */     }
/*     */   }
/*     */   
/*     */   private static ContainerComponent fromSlots(List<Slot> slots) {
/*  64 */     OptionalInt optionalInt = slots.stream().mapToInt(Slot::index).max();
/*  65 */     if (optionalInt.isEmpty()) {
/*  66 */       return DEFAULT;
/*     */     }
/*  68 */     ContainerComponent containerComponent = new ContainerComponent(optionalInt.getAsInt() + 1);
/*     */     
/*  70 */     for (Slot slot : slots) {
/*  71 */       containerComponent.stacks.set(slot.index(), slot.item());
/*     */     }
/*     */     
/*  74 */     return containerComponent;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ContainerComponent fromStacks(List<ItemStack> stacks) {
/*  88 */     int i = findLastNonEmptyIndex(stacks);
/*  89 */     if (i == -1) {
/*  90 */       return DEFAULT;
/*     */     }
/*  92 */     ContainerComponent containerComponent = new ContainerComponent(i + 1);
/*     */     
/*  94 */     for (int j = 0; j <= i; j++) {
/*  95 */       containerComponent.stacks.set(j, ((ItemStack)stacks.get(j)).copy());
/*     */     }
/*     */     
/*  98 */     return containerComponent;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int findLastNonEmptyIndex(List<ItemStack> stacks) {
/* 103 */     for (int i = stacks.size() - 1; i >= 0; i--) {
/* 104 */       if (!((ItemStack)stacks.get(i)).isEmpty()) {
/* 105 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 109 */     return -1;
/*     */   }
/*     */   
/*     */   private List<Slot> collectSlots() {
/* 113 */     List<Slot> list = new ArrayList<>();
/*     */     
/* 115 */     for (int i = 0; i < this.stacks.size(); i++) {
/* 116 */       ItemStack itemStack = (ItemStack)this.stacks.get(i);
/* 117 */       if (!itemStack.isEmpty()) {
/* 118 */         list.add(new Slot(i, itemStack));
/*     */       }
/*     */     } 
/*     */     
/* 122 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void copyTo(DefaultedList<ItemStack> stacks) {
/* 134 */     for (int i = 0; i < stacks.size(); i++) {
/* 135 */       ItemStack itemStack = (i < this.stacks.size()) ? (ItemStack)this.stacks.get(i) : ItemStack.EMPTY;
/* 136 */       stacks.set(i, itemStack.copy());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack copyFirstStack() {
/* 146 */     return this.stacks.isEmpty() ? ItemStack.EMPTY : ((ItemStack)this.stacks.get(0)).copy();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Stream<ItemStack> stream() {
/* 153 */     return this.stacks.stream().map(ItemStack::copy);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Stream<ItemStack> streamNonEmpty() {
/* 160 */     return this.stacks.stream().filter(stack -> !stack.isEmpty()).map(ItemStack::copy);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterable<ItemStack> iterateNonEmpty() {
/* 171 */     return Iterables.filter((Iterable)this.stacks, stack -> !stack.isEmpty());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Iterable<ItemStack> iterateNonEmptyCopy() {
/* 178 */     return Iterables.transform(iterateNonEmpty(), ItemStack::copy);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 182 */     if (this == o) return true;  if (o instanceof ContainerComponent) { ContainerComponent containerComponent = (ContainerComponent)o; if (ItemStack.stacksEqual((List)this.stacks, (List)containerComponent.stacks)); }  return false;
/*     */   }
/*     */   
/*     */   public int hashCode() {
/* 186 */     return this.hashCode;
/*     */   }
/*     */   
/*     */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components)
/*     */   {
/* 191 */     int i = 0;
/* 192 */     int j = 0;
/*     */     
/* 194 */     for (ItemStack itemStack : iterateNonEmpty()) {
/* 195 */       j++;
/* 196 */       if (i > 4)
/* 197 */         continue;  i++;
/* 198 */       textConsumer.accept(Text.translatable("item.container.item_count", new Object[] { itemStack.getName(), Integer.valueOf(itemStack.getCount()) }));
/*     */     } 
/*     */ 
/*     */     
/* 202 */     if (j - i > 0)
/* 203 */       textConsumer.accept(Text.translatable("item.container.more_items", new Object[] { Integer.valueOf(j - i) }).formatted(Formatting.ITALIC)); 
/*     */   }
/*     */   private static final class Slot extends Record { private final int index;
/*     */     private final ItemStack item;
/*     */     
/*     */     static {
/* 209 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.intRange(0, 255).fieldOf("slot").forGetter(Slot::index), (App)ItemStack.CODEC.fieldOf("item").forGetter(Slot::item)).apply((Applicative)instance, Slot::new));
/*     */     }
/*     */     
/*     */     public static final Codec<Slot> CODEC;
/*     */     
/*     */     Slot(int i, ItemStack itemStack) {
/*     */       this.index = i;
/*     */       this.item = itemStack;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/ContainerComponent$Slot;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/ContainerComponent$Slot;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/ContainerComponent$Slot;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/component/type/ContainerComponent$Slot;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/ContainerComponent$Slot;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/component/type/ContainerComponent$Slot;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public int index() {
/*     */       return this.index;
/*     */     }
/*     */     
/*     */     public ItemStack item() {
/*     */       return this.item;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\ContainerComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */