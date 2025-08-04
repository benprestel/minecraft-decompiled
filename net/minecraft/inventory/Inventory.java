/*     */ package net.minecraft.inventory;
/*     */ 
/*     */ import java.util.NoSuchElementException;
/*     */ import java.util.Set;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.util.Clearable;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.World;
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
/*     */ public interface Inventory
/*     */   extends Clearable, Iterable<ItemStack>
/*     */ {
/*     */   public static final float DEFAULT_MAX_INTERACTION_RANGE = 4.0F;
/*     */   
/*     */   default int getMaxCountPerStack() {
/*  99 */     return 99;
/*     */   }
/*     */   
/*     */   default int getMaxCount(ItemStack stack) {
/* 103 */     return Math.min(getMaxCountPerStack(), stack.getMaxCount());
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default void onOpen(PlayerEntity player) {}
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
/*     */   default void onClose(PlayerEntity player) {}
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
/*     */   default boolean isValid(int slot, ItemStack stack) {
/* 167 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default boolean canTransferTo(Inventory hopperInventory, int slot, ItemStack stack) {
/* 177 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default int count(Item item) {
/* 185 */     int i = 0;
/*     */     
/* 187 */     for (ItemStack itemStack : this) {
/* 188 */       if (itemStack.getItem().equals(item)) {
/* 189 */         i += itemStack.getCount();
/*     */       }
/*     */     } 
/*     */     
/* 193 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default boolean containsAny(Set<Item> items) {
/* 202 */     return containsAny(stack -> (!stack.isEmpty() && set.contains(stack.getItem())));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default boolean containsAny(Predicate<ItemStack> predicate) {
/* 212 */     for (ItemStack itemStack : this) {
/* 213 */       if (predicate.test(itemStack)) {
/* 214 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 218 */     return false;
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
/*     */   
/*     */   static boolean canPlayerUse(BlockEntity blockEntity, PlayerEntity player) {
/* 233 */     return canPlayerUse(blockEntity, player, 4.0F);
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
/*     */   
/*     */   static boolean canPlayerUse(BlockEntity blockEntity, PlayerEntity player, float range) {
/* 248 */     World world = blockEntity.getWorld();
/* 249 */     BlockPos blockPos = blockEntity.getPos();
/* 250 */     if (world == null) {
/* 251 */       return false;
/*     */     }
/* 253 */     return (world.getBlockEntity(blockPos) != blockEntity) ? false : player.canInteractWithBlockAt(blockPos, range);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Iterator
/*     */     implements java.util.Iterator<ItemStack>
/*     */   {
/*     */     private final Inventory inventory;
/*     */     
/*     */     private int index;
/*     */     
/*     */     private final int size;
/*     */     
/*     */     public Iterator(Inventory inventory) {
/* 267 */       this.inventory = inventory;
/* 268 */       this.size = inventory.size();
/*     */     }
/*     */     
/*     */     public boolean hasNext() {
/* 272 */       return (this.index < this.size);
/*     */     }
/*     */     
/*     */     public ItemStack next() {
/* 276 */       if (!hasNext()) {
/* 277 */         throw new NoSuchElementException();
/*     */       }
/* 279 */       return this.inventory.getStack(this.index++); } } default java.util.Iterator<ItemStack> iterator() { return new Iterator(this); }
/*     */ 
/*     */   
/*     */   int size();
/*     */   
/*     */   boolean isEmpty();
/*     */   
/*     */   ItemStack getStack(int paramInt);
/*     */   
/*     */   ItemStack removeStack(int paramInt1, int paramInt2);
/*     */   
/*     */   ItemStack removeStack(int paramInt);
/*     */   
/*     */   void setStack(int paramInt, ItemStack paramItemStack);
/*     */   
/*     */   void markDirty();
/*     */   
/*     */   boolean canPlayerUse(PlayerEntity paramPlayerEntity);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\inventory\Inventory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */