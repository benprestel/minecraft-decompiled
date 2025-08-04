/*     */ package net.minecraft.component.type;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import org.apache.commons.lang3.math.Fraction;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Builder
/*     */ {
/*     */   private final List<ItemStack> stacks;
/*     */   private Fraction occupancy;
/*     */   private int selectedStackIndex;
/*     */   
/*     */   public Builder(BundleContentsComponent base) {
/* 147 */     this.stacks = new ArrayList<>(base.stacks);
/* 148 */     this.occupancy = base.occupancy;
/* 149 */     this.selectedStackIndex = base.selectedStackIndex;
/*     */   }
/*     */   
/*     */   public Builder clear() {
/* 153 */     this.stacks.clear();
/* 154 */     this.occupancy = Fraction.ZERO;
/* 155 */     this.selectedStackIndex = -1;
/* 156 */     return this;
/*     */   }
/*     */   
/*     */   private int getInsertionIndex(ItemStack stack) {
/* 160 */     if (!stack.isStackable()) {
/* 161 */       return -1;
/*     */     }
/* 163 */     for (int i = 0; i < this.stacks.size(); i++) {
/* 164 */       if (ItemStack.areItemsAndComponentsEqual(this.stacks.get(i), stack)) {
/* 165 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 169 */     return -1;
/*     */   }
/*     */ 
/*     */   
/*     */   private int getMaxAllowed(ItemStack stack) {
/* 174 */     Fraction fraction = Fraction.ONE.subtract(this.occupancy);
/* 175 */     return Math.max(fraction.divideBy(BundleContentsComponent.getOccupancy(stack)).intValue(), 0);
/*     */   }
/*     */   
/*     */   public int add(ItemStack stack) {
/* 179 */     if (!BundleContentsComponent.canBeBundled(stack)) {
/* 180 */       return 0;
/*     */     }
/* 182 */     int i = Math.min(stack.getCount(), getMaxAllowed(stack));
/* 183 */     if (i == 0) {
/* 184 */       return 0;
/*     */     }
/* 186 */     this.occupancy = this.occupancy.add(BundleContentsComponent.getOccupancy(stack).multiplyBy(Fraction.getFraction(i, 1)));
/* 187 */     int j = getInsertionIndex(stack);
/* 188 */     if (j != -1) {
/* 189 */       ItemStack itemStack = this.stacks.remove(j);
/* 190 */       ItemStack itemStack2 = itemStack.copyWithCount(itemStack.getCount() + i);
/* 191 */       stack.decrement(i);
/* 192 */       this.stacks.add(0, itemStack2);
/*     */     } else {
/* 194 */       this.stacks.add(0, stack.split(i));
/*     */     } 
/*     */     
/* 197 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int add(Slot slot, PlayerEntity player) {
/* 203 */     ItemStack itemStack = slot.getStack();
/* 204 */     int i = getMaxAllowed(itemStack);
/* 205 */     return BundleContentsComponent.canBeBundled(itemStack) ? add(slot.takeStackRange(itemStack.getCount(), i, player)) : 0;
/*     */   }
/*     */   
/*     */   public void setSelectedStackIndex(int selectedStackIndex) {
/* 209 */     this.selectedStackIndex = (this.selectedStackIndex == selectedStackIndex || isOutOfBounds(selectedStackIndex)) ? -1 : selectedStackIndex;
/*     */   }
/*     */   
/*     */   private boolean isOutOfBounds(int index) {
/* 213 */     return (index < 0 || index >= this.stacks.size());
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ItemStack removeSelected() {
/* 218 */     if (this.stacks.isEmpty()) {
/* 219 */       return null;
/*     */     }
/* 221 */     int i = isOutOfBounds(this.selectedStackIndex) ? 0 : this.selectedStackIndex;
/* 222 */     ItemStack itemStack = ((ItemStack)this.stacks.remove(i)).copy();
/* 223 */     this.occupancy = this.occupancy.subtract(BundleContentsComponent.getOccupancy(itemStack).multiplyBy(Fraction.getFraction(itemStack.getCount(), 1)));
/* 224 */     setSelectedStackIndex(-1);
/* 225 */     return itemStack;
/*     */   }
/*     */ 
/*     */   
/*     */   public Fraction getOccupancy() {
/* 230 */     return this.occupancy;
/*     */   }
/*     */   
/*     */   public BundleContentsComponent build() {
/* 234 */     return new BundleContentsComponent(List.copyOf(this.stacks), this.occupancy, this.selectedStackIndex);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\BundleContentsComponent$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */