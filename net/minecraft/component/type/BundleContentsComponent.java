/*     */ package net.minecraft.component.type;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.block.entity.BeehiveBlockEntity;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.tooltip.TooltipData;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import org.apache.commons.lang3.math.Fraction;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class BundleContentsComponent implements TooltipData {
/*     */   public static final Codec<BundleContentsComponent> CODEC;
/*     */   public static final PacketCodec<RegistryByteBuf, BundleContentsComponent> PACKET_CODEC;
/*  25 */   public static final BundleContentsComponent DEFAULT = new BundleContentsComponent(List.of()); static { CODEC = ItemStack.CODEC.listOf().flatXmap(BundleContentsComponent::validateOccupancy, component -> DataResult.success(component.stacks));
/*     */ 
/*     */     
/*  28 */     PACKET_CODEC = ItemStack.PACKET_CODEC.collect(PacketCodecs.toList()).xmap(BundleContentsComponent::new, component -> component.stacks); } private static final Fraction NESTED_BUNDLE_OCCUPANCY = Fraction.getFraction(1, 16);
/*     */   
/*     */   private static final int ADD_TO_NEW_SLOT = -1;
/*     */   public static final int field_52591 = -1;
/*     */   final List<ItemStack> stacks;
/*     */   final Fraction occupancy;
/*     */   final int selectedStackIndex;
/*     */   
/*     */   BundleContentsComponent(List<ItemStack> stacks, Fraction occupancy, int selectedStackIndex) {
/*  37 */     this.stacks = stacks;
/*  38 */     this.occupancy = occupancy;
/*  39 */     this.selectedStackIndex = selectedStackIndex;
/*     */   }
/*     */   
/*     */   private static DataResult<BundleContentsComponent> validateOccupancy(List<ItemStack> stacks) {
/*     */     try {
/*  44 */       Fraction fraction = calculateOccupancy(stacks);
/*  45 */       return DataResult.success(new BundleContentsComponent(stacks, fraction, -1));
/*  46 */     } catch (ArithmeticException arithmeticException) {
/*  47 */       return DataResult.error(() -> "Excessive total bundle weight");
/*     */     } 
/*     */   }
/*     */   
/*     */   public BundleContentsComponent(List<ItemStack> stacks) {
/*  52 */     this(stacks, calculateOccupancy(stacks), -1);
/*     */   }
/*     */   
/*     */   private static Fraction calculateOccupancy(List<ItemStack> stacks) {
/*  56 */     Fraction fraction = Fraction.ZERO;
/*     */     
/*  58 */     for (ItemStack itemStack : stacks) {
/*  59 */       fraction = fraction.add(getOccupancy(itemStack).multiplyBy(Fraction.getFraction(itemStack.getCount(), 1)));
/*     */     }
/*     */     
/*  62 */     return fraction;
/*     */   }
/*     */   
/*     */   static Fraction getOccupancy(ItemStack stack) {
/*  66 */     BundleContentsComponent bundleContentsComponent = (BundleContentsComponent)stack.get(DataComponentTypes.BUNDLE_CONTENTS);
/*  67 */     if (bundleContentsComponent != null) {
/*  68 */       return NESTED_BUNDLE_OCCUPANCY.add(bundleContentsComponent.getOccupancy());
/*     */     }
/*  70 */     List<BeehiveBlockEntity.BeeData> list = ((BeesComponent)stack.getOrDefault(DataComponentTypes.BEES, BeesComponent.DEFAULT)).bees();
/*  71 */     return !list.isEmpty() ? Fraction.ONE : Fraction.getFraction(1, stack.getMaxCount());
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean canBeBundled(ItemStack stack) {
/*  76 */     return (!stack.isEmpty() && stack.getItem().canBeNested());
/*     */   }
/*     */   
/*     */   public int getNumberOfStacksShown() {
/*  80 */     int i = size();
/*  81 */     int j = (i > 12) ? 11 : 12;
/*  82 */     int k = i % 4;
/*  83 */     int l = (k == 0) ? 0 : (4 - k);
/*  84 */     return Math.min(i, j - l);
/*     */   }
/*     */   
/*     */   public ItemStack get(int index) {
/*  88 */     return this.stacks.get(index);
/*     */   }
/*     */   
/*     */   public Stream<ItemStack> stream() {
/*  92 */     return this.stacks.stream().map(ItemStack::copy);
/*     */   }
/*     */   
/*     */   public Iterable<ItemStack> iterate() {
/*  96 */     return this.stacks;
/*     */   }
/*     */   
/*     */   public Iterable<ItemStack> iterateCopy() {
/* 100 */     return Lists.transform(this.stacks, ItemStack::copy);
/*     */   }
/*     */   
/*     */   public int size() {
/* 104 */     return this.stacks.size();
/*     */   }
/*     */   
/*     */   public Fraction getOccupancy() {
/* 108 */     return this.occupancy;
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/* 112 */     return this.stacks.isEmpty();
/*     */   }
/*     */   
/*     */   public int getSelectedStackIndex() {
/* 116 */     return this.selectedStackIndex;
/*     */   }
/*     */   
/*     */   public boolean hasSelectedStack() {
/* 120 */     return (this.selectedStackIndex != -1);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/* 124 */     if (this == o) {
/* 125 */       return true;
/*     */     }
/* 127 */     if (o instanceof BundleContentsComponent) { BundleContentsComponent bundleContentsComponent = (BundleContentsComponent)o;
/*     */       
/* 129 */       return (this.occupancy.equals(bundleContentsComponent.occupancy) && ItemStack.stacksEqual(this.stacks, bundleContentsComponent.stacks)); }
/*     */     
/*     */     return false;
/*     */   }
/*     */   public int hashCode() {
/* 134 */     return ItemStack.listHashCode(this.stacks);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 138 */     return "BundleContents" + String.valueOf(this.stacks);
/*     */   }
/*     */   
/*     */   public static class Builder {
/*     */     private final List<ItemStack> stacks;
/*     */     private Fraction occupancy;
/*     */     private int selectedStackIndex;
/*     */     
/*     */     public Builder(BundleContentsComponent base) {
/* 147 */       this.stacks = new ArrayList<>(base.stacks);
/* 148 */       this.occupancy = base.occupancy;
/* 149 */       this.selectedStackIndex = base.selectedStackIndex;
/*     */     }
/*     */     
/*     */     public Builder clear() {
/* 153 */       this.stacks.clear();
/* 154 */       this.occupancy = Fraction.ZERO;
/* 155 */       this.selectedStackIndex = -1;
/* 156 */       return this;
/*     */     }
/*     */     
/*     */     private int getInsertionIndex(ItemStack stack) {
/* 160 */       if (!stack.isStackable()) {
/* 161 */         return -1;
/*     */       }
/* 163 */       for (int i = 0; i < this.stacks.size(); i++) {
/* 164 */         if (ItemStack.areItemsAndComponentsEqual(this.stacks.get(i), stack)) {
/* 165 */           return i;
/*     */         }
/*     */       } 
/*     */       
/* 169 */       return -1;
/*     */     }
/*     */ 
/*     */     
/*     */     private int getMaxAllowed(ItemStack stack) {
/* 174 */       Fraction fraction = Fraction.ONE.subtract(this.occupancy);
/* 175 */       return Math.max(fraction.divideBy(BundleContentsComponent.getOccupancy(stack)).intValue(), 0);
/*     */     }
/*     */     
/*     */     public int add(ItemStack stack) {
/* 179 */       if (!BundleContentsComponent.canBeBundled(stack)) {
/* 180 */         return 0;
/*     */       }
/* 182 */       int i = Math.min(stack.getCount(), getMaxAllowed(stack));
/* 183 */       if (i == 0) {
/* 184 */         return 0;
/*     */       }
/* 186 */       this.occupancy = this.occupancy.add(BundleContentsComponent.getOccupancy(stack).multiplyBy(Fraction.getFraction(i, 1)));
/* 187 */       int j = getInsertionIndex(stack);
/* 188 */       if (j != -1) {
/* 189 */         ItemStack itemStack = this.stacks.remove(j);
/* 190 */         ItemStack itemStack2 = itemStack.copyWithCount(itemStack.getCount() + i);
/* 191 */         stack.decrement(i);
/* 192 */         this.stacks.add(0, itemStack2);
/*     */       } else {
/* 194 */         this.stacks.add(0, stack.split(i));
/*     */       } 
/*     */       
/* 197 */       return i;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public int add(Slot slot, PlayerEntity player) {
/* 203 */       ItemStack itemStack = slot.getStack();
/* 204 */       int i = getMaxAllowed(itemStack);
/* 205 */       return BundleContentsComponent.canBeBundled(itemStack) ? add(slot.takeStackRange(itemStack.getCount(), i, player)) : 0;
/*     */     }
/*     */     
/*     */     public void setSelectedStackIndex(int selectedStackIndex) {
/* 209 */       this.selectedStackIndex = (this.selectedStackIndex == selectedStackIndex || isOutOfBounds(selectedStackIndex)) ? -1 : selectedStackIndex;
/*     */     }
/*     */     
/*     */     private boolean isOutOfBounds(int index) {
/* 213 */       return (index < 0 || index >= this.stacks.size());
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public ItemStack removeSelected() {
/* 218 */       if (this.stacks.isEmpty()) {
/* 219 */         return null;
/*     */       }
/* 221 */       int i = isOutOfBounds(this.selectedStackIndex) ? 0 : this.selectedStackIndex;
/* 222 */       ItemStack itemStack = ((ItemStack)this.stacks.remove(i)).copy();
/* 223 */       this.occupancy = this.occupancy.subtract(BundleContentsComponent.getOccupancy(itemStack).multiplyBy(Fraction.getFraction(itemStack.getCount(), 1)));
/* 224 */       setSelectedStackIndex(-1);
/* 225 */       return itemStack;
/*     */     }
/*     */ 
/*     */     
/*     */     public Fraction getOccupancy() {
/* 230 */       return this.occupancy;
/*     */     }
/*     */     
/*     */     public BundleContentsComponent build() {
/* 234 */       return new BundleContentsComponent(List.copyOf(this.stacks), this.occupancy, this.selectedStackIndex);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\BundleContentsComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */