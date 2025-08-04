/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.effect.StatusEffect;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.world.World;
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
/*     */ public class BeaconScreenHandler
/*     */   extends ScreenHandler
/*     */ {
/*     */   private static final int PAYMENT_SLOT_ID = 0;
/*     */   private static final int BEACON_INVENTORY_SIZE = 1;
/*     */   private static final int PROPERTY_COUNT = 3;
/*     */   private static final int INVENTORY_START = 1;
/*     */   private static final int INVENTORY_END = 28;
/*     */   private static final int HOTBAR_START = 28;
/*     */   private static final int HOTBAR_END = 37;
/*     */   private static final int field_45758 = 0;
/*     */   private final Inventory payment;
/*     */   private final PaymentSlot paymentSlot;
/*     */   private final ScreenHandlerContext context;
/*     */   private final PropertyDelegate propertyDelegate;
/*     */   
/*     */   public BeaconScreenHandler(int syncId, Inventory inventory) {
/*  42 */     this(syncId, inventory, new ArrayPropertyDelegate(3), ScreenHandlerContext.EMPTY);
/*     */   }
/*     */   
/*     */   public BeaconScreenHandler(int syncId, Inventory inventory, PropertyDelegate propertyDelegate, ScreenHandlerContext context) {
/*  46 */     super(ScreenHandlerType.BEACON, syncId); this.payment = (Inventory)new SimpleInventory(this, 1) { public boolean isValid(int slot, ItemStack stack) { return stack.isIn(ItemTags.BEACON_PAYMENT_ITEMS); } public int getMaxCountPerStack() { return 1; } }
/*  47 */       ; checkDataCount(propertyDelegate, 3);
/*  48 */     this.propertyDelegate = propertyDelegate;
/*  49 */     this.context = context;
/*  50 */     this.paymentSlot = new PaymentSlot(this.payment, 0, 136, 110);
/*  51 */     addSlot(this.paymentSlot);
/*  52 */     addProperties(propertyDelegate);
/*  53 */     addPlayerSlots(inventory, 36, 137);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClosed(PlayerEntity player) {
/*  58 */     super.onClosed(player);
/*  59 */     if ((player.getWorld()).isClient)
/*  60 */       return;  ItemStack itemStack = this.paymentSlot.takeStack(this.paymentSlot.getMaxItemCount());
/*  61 */     if (!itemStack.isEmpty()) {
/*  62 */       player.dropItem(itemStack, false);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canUse(PlayerEntity player) {
/*  69 */     return canUse(this.context, player, Blocks.BEACON);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setProperty(int id, int value) {
/*  74 */     super.setProperty(id, value);
/*  75 */     sendContentUpdates();
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack quickMove(PlayerEntity player, int slot) {
/*  80 */     ItemStack itemStack = ItemStack.EMPTY;
/*  81 */     Slot slot2 = (Slot)this.slots.get(slot);
/*  82 */     if (slot2 != null && slot2.hasStack()) {
/*  83 */       ItemStack itemStack2 = slot2.getStack();
/*  84 */       itemStack = itemStack2.copy();
/*  85 */       if (slot == 0) {
/*  86 */         if (!insertItem(itemStack2, 1, 37, true)) {
/*  87 */           return ItemStack.EMPTY;
/*     */         }
/*     */         
/*  90 */         slot2.onQuickTransfer(itemStack2, itemStack);
/*  91 */       } else if (!this.paymentSlot.hasStack() && this.paymentSlot.canInsert(itemStack2) && itemStack2.getCount() == 1) {
/*  92 */         if (!insertItem(itemStack2, 0, 1, false)) {
/*  93 */           return ItemStack.EMPTY;
/*     */         }
/*  95 */       } else if (slot >= 1 && slot < 28) {
/*  96 */         if (!insertItem(itemStack2, 28, 37, false)) {
/*  97 */           return ItemStack.EMPTY;
/*     */         }
/*  99 */       } else if (slot >= 28 && slot < 37) {
/* 100 */         if (!insertItem(itemStack2, 1, 28, false)) {
/* 101 */           return ItemStack.EMPTY;
/*     */         }
/* 103 */       } else if (!insertItem(itemStack2, 1, 37, false)) {
/* 104 */         return ItemStack.EMPTY;
/*     */       } 
/*     */       
/* 107 */       if (itemStack2.isEmpty()) {
/* 108 */         slot2.setStack(ItemStack.EMPTY);
/*     */       } else {
/* 110 */         slot2.markDirty();
/*     */       } 
/*     */       
/* 113 */       if (itemStack2.getCount() == itemStack.getCount()) {
/* 114 */         return ItemStack.EMPTY;
/*     */       }
/*     */       
/* 117 */       slot2.onTakeItem(player, itemStack2);
/*     */     } 
/*     */     
/* 120 */     return itemStack;
/*     */   }
/*     */   
/*     */   public int getProperties() {
/* 124 */     return this.propertyDelegate.get(0);
/*     */   }
/*     */   
/*     */   public static int getRawIdForStatusEffect(@Nullable RegistryEntry<StatusEffect> effect) {
/* 128 */     return (effect == null) ? 0 : (Registries.STATUS_EFFECT.getIndexedEntries().getRawId(effect) + 1);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static RegistryEntry<StatusEffect> getStatusEffectForRawId(int id) {
/* 133 */     return (id == 0) ? null : (RegistryEntry<StatusEffect>)Registries.STATUS_EFFECT.getIndexedEntries().get(id - 1);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public RegistryEntry<StatusEffect> getPrimaryEffect() {
/* 138 */     return getStatusEffectForRawId(this.propertyDelegate.get(1));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public RegistryEntry<StatusEffect> getSecondaryEffect() {
/* 143 */     return getStatusEffectForRawId(this.propertyDelegate.get(2));
/*     */   }
/*     */   
/*     */   public void setEffects(Optional<RegistryEntry<StatusEffect>> primary, Optional<RegistryEntry<StatusEffect>> secondary) {
/* 147 */     if (this.paymentSlot.hasStack()) {
/* 148 */       this.propertyDelegate.set(1, getRawIdForStatusEffect(primary.orElse(null)));
/* 149 */       this.propertyDelegate.set(2, getRawIdForStatusEffect(secondary.orElse(null)));
/* 150 */       this.paymentSlot.takeStack(1);
/* 151 */       this.context.run(World::markDirty);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean hasPayment() {
/* 156 */     return !this.payment.getStack(0).isEmpty();
/*     */   }
/*     */   
/*     */   private static class PaymentSlot extends Slot {
/*     */     public PaymentSlot(Inventory inventory, int i, int j, int k) {
/* 161 */       super(inventory, i, j, k);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canInsert(ItemStack stack) {
/* 166 */       return stack.isIn(ItemTags.BEACON_PAYMENT_ITEMS);
/*     */     }
/*     */ 
/*     */     
/*     */     public int getMaxItemCount() {
/* 171 */       return 1;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\BeaconScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */