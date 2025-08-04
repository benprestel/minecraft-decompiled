/*     */ package net.minecraft.screen;
/*     */ 
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.passive.AbstractHorseEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.tag.EntityTypeTags;
/*     */ import net.minecraft.screen.slot.ArmorSlot;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ 
/*     */ public class HorseScreenHandler
/*     */   extends ScreenHandler
/*     */ {
/*     */   private static final Identifier EMPTY_SADDLE_SLOT_TEXTURE = Identifier.ofVanilla("container/slot/saddle");
/*     */   private static final Identifier EMPTY_LLAMA_ARMOR_SLOT_TEXTURE = Identifier.ofVanilla("container/slot/llama_armor");
/*     */   private static final Identifier EMPTY_HORSE_ARMOR_SLOT_TEXTURE = Identifier.ofVanilla("container/slot/horse_armor");
/*     */   private final Inventory inventory;
/*     */   
/*     */   public HorseScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory, AbstractHorseEntity entity, int slotColumnCount) {
/*  26 */     super(null, syncId);
/*  27 */     this.inventory = inventory;
/*  28 */     this.entity = entity;
/*  29 */     inventory.onOpen(playerInventory.player);
/*  30 */     Inventory inventory2 = entity.createEquipmentInventory(EquipmentSlot.SADDLE);
/*  31 */     addSlot((Slot)new ArmorSlot(this, inventory2, (LivingEntity)entity, EquipmentSlot.SADDLE, 0, 8, 18, EMPTY_SADDLE_SLOT_TEXTURE, entity)
/*     */         {
/*     */           public boolean isEnabled() {
/*  34 */             return (this.field_56295.canUseSlot(EquipmentSlot.SADDLE) && this.field_56295.getType().isIn(EntityTypeTags.CAN_EQUIP_SADDLE));
/*     */           }
/*     */         });
/*  37 */     boolean bl = entity instanceof net.minecraft.entity.passive.LlamaEntity;
/*  38 */     Identifier identifier = bl ? EMPTY_LLAMA_ARMOR_SLOT_TEXTURE : EMPTY_HORSE_ARMOR_SLOT_TEXTURE;
/*  39 */     Inventory inventory3 = entity.createEquipmentInventory(EquipmentSlot.BODY);
/*  40 */     addSlot((Slot)new ArmorSlot(this, inventory3, (LivingEntity)entity, EquipmentSlot.BODY, 0, 8, 36, identifier, entity, bl)
/*     */         {
/*     */           public boolean isEnabled() {
/*  43 */             return (this.field_56446.canUseSlot(EquipmentSlot.BODY) && (this.field_56446.getType().isIn(EntityTypeTags.CAN_WEAR_HORSE_ARMOR) || this.field_56447));
/*     */           }
/*     */         });
/*  46 */     if (slotColumnCount > 0) {
/*  47 */       for (int i = 0; i < 3; i++) {
/*  48 */         for (int j = 0; j < slotColumnCount; j++) {
/*  49 */           addSlot(new Slot(inventory, j + i * slotColumnCount, 80 + j * 18, 18 + i * 18));
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/*  54 */     addPlayerSlots((Inventory)playerInventory, 8, 84);
/*     */   }
/*     */   private final AbstractHorseEntity entity; private static final int field_55978 = 0; private static final int field_48835 = 1; private static final int field_48836 = 2;
/*     */   
/*     */   public boolean canUse(PlayerEntity player) {
/*  59 */     return (!this.entity.areInventoriesDifferent(this.inventory) && this.inventory.canPlayerUse(player) && this.entity.isAlive() && player.canInteractWithEntity((Entity)this.entity, 4.0D));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack quickMove(PlayerEntity player, int slot) {
/*  67 */     ItemStack itemStack = ItemStack.EMPTY;
/*  68 */     Slot slot2 = (Slot)this.slots.get(slot);
/*  69 */     if (slot2 != null && slot2.hasStack()) {
/*  70 */       ItemStack itemStack2 = slot2.getStack();
/*  71 */       itemStack = itemStack2.copy();
/*  72 */       int i = 2 + this.inventory.size();
/*  73 */       if (slot < i) {
/*  74 */         if (!insertItem(itemStack2, i, this.slots.size(), true)) {
/*  75 */           return ItemStack.EMPTY;
/*     */         }
/*  77 */       } else if (getSlot(1).canInsert(itemStack2) && !getSlot(1).hasStack()) {
/*  78 */         if (!insertItem(itemStack2, 1, 2, false)) {
/*  79 */           return ItemStack.EMPTY;
/*     */         }
/*  81 */       } else if (getSlot(0).canInsert(itemStack2) && !getSlot(0).hasStack()) {
/*  82 */         if (!insertItem(itemStack2, 0, 1, false)) {
/*  83 */           return ItemStack.EMPTY;
/*     */         }
/*  85 */       } else if (this.inventory.size() == 0 || !insertItem(itemStack2, 2, i, false)) {
/*  86 */         int j = i + 27;
/*  87 */         int k = j, l = k + 9;
/*  88 */         if (slot >= k && slot < l) {
/*  89 */           if (!insertItem(itemStack2, i, j, false)) {
/*  90 */             return ItemStack.EMPTY;
/*     */           }
/*  92 */         } else if (slot >= i && slot < j) {
/*  93 */           if (!insertItem(itemStack2, k, l, false)) {
/*  94 */             return ItemStack.EMPTY;
/*     */           }
/*  96 */         } else if (!insertItem(itemStack2, k, j, false)) {
/*  97 */           return ItemStack.EMPTY;
/*     */         } 
/*     */         
/* 100 */         return ItemStack.EMPTY;
/*     */       } 
/*     */       
/* 103 */       if (itemStack2.isEmpty()) {
/* 104 */         slot2.setStack(ItemStack.EMPTY);
/*     */       } else {
/* 106 */         slot2.markDirty();
/*     */       } 
/*     */     } 
/*     */     
/* 110 */     return itemStack;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClosed(PlayerEntity player) {
/* 115 */     super.onClosed(player);
/* 116 */     this.inventory.onClose(player);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\HorseScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */