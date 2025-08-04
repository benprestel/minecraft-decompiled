/*     */ package net.minecraft.entity.player;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityEquipment;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.inventory.Inventories;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.StackWithSlot;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.SetPlayerInventoryS2CPacket;
/*     */ import net.minecraft.recipe.RecipeFinder;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Nameable;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import net.minecraft.util.crash.CrashException;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import net.minecraft.util.crash.CrashReportSection;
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
/*     */ public class PlayerInventory
/*     */   implements Inventory, Nameable
/*     */ {
/*     */   public static final int ITEM_USAGE_COOLDOWN = 5;
/*     */   public static final int MAIN_SIZE = 36;
/*     */   public static final int HOTBAR_SIZE = 9;
/*     */   public static final int OFF_HAND_SLOT = 40;
/*     */   public static final int BODY_SLOT = 41;
/*     */   public static final int SADDLE_SLOT = 42;
/*     */   public static final int NOT_FOUND = -1;
/*     */   public static final Int2ObjectMap<EquipmentSlot> EQUIPMENT_SLOTS = (Int2ObjectMap<EquipmentSlot>)new Int2ObjectArrayMap(Map.of(Integer.valueOf(EquipmentSlot.FEET.getOffsetEntitySlotId(36)), EquipmentSlot.FEET, Integer.valueOf(EquipmentSlot.LEGS.getOffsetEntitySlotId(36)), EquipmentSlot.LEGS, Integer.valueOf(EquipmentSlot.CHEST.getOffsetEntitySlotId(36)), EquipmentSlot.CHEST, Integer.valueOf(EquipmentSlot.HEAD.getOffsetEntitySlotId(36)), EquipmentSlot.HEAD, Integer.valueOf(40), EquipmentSlot.OFFHAND, Integer.valueOf(41), EquipmentSlot.BODY, Integer.valueOf(42), EquipmentSlot.SADDLE));
/*     */   private final DefaultedList<ItemStack> main;
/*     */   private int selectedSlot;
/*     */   public final PlayerEntity player;
/*     */   private final EntityEquipment equipment;
/*     */   private int changeCount;
/*     */   
/*     */   public PlayerInventory(PlayerEntity player, EntityEquipment equipment) {
/*  90 */     this.main = DefaultedList.ofSize(36, ItemStack.EMPTY); this.player = player;
/*  91 */     this.equipment = equipment;
/*     */   }
/*     */   
/*     */   public int getSelectedSlot() {
/*  95 */     return this.selectedSlot;
/*     */   }
/*     */   
/*     */   public void setSelectedSlot(int slot) {
/*  99 */     if (!isValidHotbarIndex(slot)) {
/* 100 */       throw new IllegalArgumentException("Invalid selected slot");
/*     */     }
/* 102 */     this.selectedSlot = slot;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getSelectedStack() {
/* 107 */     return (ItemStack)this.main.get(this.selectedSlot);
/*     */   }
/*     */   
/*     */   public ItemStack setSelectedStack(ItemStack stack) {
/* 111 */     return (ItemStack)this.main.set(this.selectedSlot, stack);
/*     */   }
/*     */   
/*     */   public static int getHotbarSize() {
/* 115 */     return 9;
/*     */   }
/*     */   
/*     */   public DefaultedList<ItemStack> getMainStacks() {
/* 119 */     return this.main;
/*     */   }
/*     */   
/*     */   private boolean canStackAddMore(ItemStack existingStack, ItemStack stack) {
/* 123 */     return (!existingStack.isEmpty() && 
/* 124 */       ItemStack.areItemsAndComponentsEqual(existingStack, stack) && existingStack
/* 125 */       .isStackable() && existingStack
/* 126 */       .getCount() < getMaxCount(existingStack));
/*     */   }
/*     */   
/*     */   public int getEmptySlot() {
/* 130 */     for (int i = 0; i < this.main.size(); i++) {
/* 131 */       if (((ItemStack)this.main.get(i)).isEmpty()) {
/* 132 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 136 */     return -1;
/*     */   }
/*     */   
/*     */   public void swapStackWithHotbar(ItemStack stack) {
/* 140 */     setSelectedSlot(getSwappableHotbarSlot());
/* 141 */     if (!((ItemStack)this.main.get(this.selectedSlot)).isEmpty()) {
/* 142 */       int i = getEmptySlot();
/* 143 */       if (i != -1) {
/* 144 */         this.main.set(i, this.main.get(this.selectedSlot));
/*     */       }
/*     */     } 
/*     */     
/* 148 */     this.main.set(this.selectedSlot, stack);
/*     */   }
/*     */   
/*     */   public void swapSlotWithHotbar(int slot) {
/* 152 */     setSelectedSlot(getSwappableHotbarSlot());
/* 153 */     ItemStack itemStack = (ItemStack)this.main.get(this.selectedSlot);
/* 154 */     this.main.set(this.selectedSlot, this.main.get(slot));
/* 155 */     this.main.set(slot, itemStack);
/*     */   }
/*     */   
/*     */   public static boolean isValidHotbarIndex(int slot) {
/* 159 */     return (slot >= 0 && slot < 9);
/*     */   }
/*     */   
/*     */   public int getSlotWithStack(ItemStack stack) {
/* 163 */     for (int i = 0; i < this.main.size(); i++) {
/* 164 */       if (!((ItemStack)this.main.get(i)).isEmpty() && ItemStack.areItemsAndComponentsEqual(stack, (ItemStack)this.main.get(i))) {
/* 165 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 169 */     return -1;
/*     */   }
/*     */   
/*     */   public static boolean usableWhenFillingSlot(ItemStack stack) {
/* 173 */     return (!stack.isDamaged() && !stack.hasEnchantments() && !stack.contains(DataComponentTypes.CUSTOM_NAME));
/*     */   }
/*     */   
/*     */   public int getMatchingSlot(RegistryEntry<Item> item, ItemStack stack) {
/* 177 */     for (int i = 0; i < this.main.size(); i++) {
/* 178 */       ItemStack itemStack = (ItemStack)this.main.get(i);
/* 179 */       if (!itemStack.isEmpty() && itemStack
/* 180 */         .itemMatches(item) && 
/* 181 */         usableWhenFillingSlot(itemStack) && (stack
/* 182 */         .isEmpty() || ItemStack.areItemsAndComponentsEqual(stack, itemStack))) {
/* 183 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 187 */     return -1;
/*     */   }
/*     */   public int getSwappableHotbarSlot() {
/*     */     int i;
/* 191 */     for (i = 0; i < 9; i++) {
/* 192 */       int j = (this.selectedSlot + i) % 9;
/* 193 */       if (((ItemStack)this.main.get(j)).isEmpty()) {
/* 194 */         return j;
/*     */       }
/*     */     } 
/*     */     
/* 198 */     for (i = 0; i < 9; i++) {
/* 199 */       int j = (this.selectedSlot + i) % 9;
/* 200 */       if (!((ItemStack)this.main.get(j)).hasEnchantments()) {
/* 201 */         return j;
/*     */       }
/*     */     } 
/*     */     
/* 205 */     return this.selectedSlot;
/*     */   }
/*     */   
/*     */   public int remove(Predicate<ItemStack> shouldRemove, int maxCount, Inventory craftingInventory) {
/* 209 */     int i = 0;
/* 210 */     boolean bl = (maxCount == 0);
/* 211 */     i += Inventories.remove(this, shouldRemove, maxCount - i, bl);
/* 212 */     i += Inventories.remove(craftingInventory, shouldRemove, maxCount - i, bl);
/* 213 */     ItemStack itemStack = this.player.currentScreenHandler.getCursorStack();
/* 214 */     i += Inventories.remove(itemStack, shouldRemove, maxCount - i, bl);
/* 215 */     if (itemStack.isEmpty()) {
/* 216 */       this.player.currentScreenHandler.setCursorStack(ItemStack.EMPTY);
/*     */     }
/*     */     
/* 219 */     return i;
/*     */   }
/*     */   
/*     */   private int addStack(ItemStack stack) {
/* 223 */     int i = getOccupiedSlotWithRoomForStack(stack);
/* 224 */     if (i == -1) {
/* 225 */       i = getEmptySlot();
/*     */     }
/*     */     
/* 228 */     return (i == -1) ? stack.getCount() : addStack(i, stack);
/*     */   }
/*     */   
/*     */   private int addStack(int slot, ItemStack stack) {
/* 232 */     int i = stack.getCount();
/* 233 */     ItemStack itemStack = getStack(slot);
/* 234 */     if (itemStack.isEmpty()) {
/* 235 */       itemStack = stack.copyWithCount(0);
/* 236 */       setStack(slot, itemStack);
/*     */     } 
/*     */     
/* 239 */     int j = getMaxCount(itemStack) - itemStack.getCount();
/* 240 */     int k = Math.min(i, j);
/* 241 */     if (k == 0) {
/* 242 */       return i;
/*     */     }
/* 244 */     i -= k;
/* 245 */     itemStack.increment(k);
/* 246 */     itemStack.setBobbingAnimationTime(5);
/* 247 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getOccupiedSlotWithRoomForStack(ItemStack stack) {
/* 252 */     if (canStackAddMore(getStack(this.selectedSlot), stack))
/* 253 */       return this.selectedSlot; 
/* 254 */     if (canStackAddMore(getStack(40), stack)) {
/* 255 */       return 40;
/*     */     }
/* 257 */     for (int i = 0; i < this.main.size(); i++) {
/* 258 */       if (canStackAddMore((ItemStack)this.main.get(i), stack)) {
/* 259 */         return i;
/*     */       }
/*     */     } 
/*     */     
/* 263 */     return -1;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateItems() {
/* 268 */     for (int i = 0; i < this.main.size(); i++) {
/* 269 */       ItemStack itemStack = getStack(i);
/* 270 */       if (!itemStack.isEmpty()) {
/* 271 */         itemStack.inventoryTick(this.player.getWorld(), (Entity)this.player, (i == this.selectedSlot) ? EquipmentSlot.MAINHAND : null);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean insertStack(ItemStack stack) {
/* 277 */     return insertStack(-1, stack);
/*     */   }
/*     */   
/*     */   public boolean insertStack(int slot, ItemStack stack) {
/* 281 */     if (stack.isEmpty()) {
/* 282 */       return false;
/*     */     }
/*     */     try {
/* 285 */       if (!stack.isDamaged())
/*     */       { int i;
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
/*     */         do {
/* 303 */           i = stack.getCount();
/* 304 */           if (slot == -1) {
/* 305 */             stack.setCount(addStack(stack));
/*     */           } else {
/* 307 */             stack.setCount(addStack(slot, stack));
/*     */           } 
/* 309 */         } while (!stack.isEmpty() && stack.getCount() < i);
/*     */         
/* 311 */         if (stack.getCount() == i && this.player.isInCreativeMode()) {
/* 312 */           stack.setCount(0);
/* 313 */           return true;
/*     */         } 
/* 315 */         return (stack.getCount() < i); }  if (slot == -1)
/*     */         slot = getEmptySlot();  if (slot >= 0) { this.main.set(slot, stack.copyAndEmpty()); ((ItemStack)this.main.get(slot)).setBobbingAnimationTime(5); return true; }  if (this.player.isInCreativeMode()) { stack.setCount(0); return true; }
/*     */        return false;
/* 318 */     } catch (Throwable throwable) {
/* 319 */       CrashReport crashReport = CrashReport.create(throwable, "Adding item to inventory");
/* 320 */       CrashReportSection crashReportSection = crashReport.addElement("Item being added");
/* 321 */       crashReportSection.add("Item ID", Integer.valueOf(Item.getRawId(stack.getItem())));
/* 322 */       crashReportSection.add("Item data", Integer.valueOf(stack.getDamage()));
/* 323 */       crashReportSection.add("Item name", () -> itemStack.getName().getString());
/* 324 */       throw new CrashException(crashReport);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void offerOrDrop(ItemStack stack) {
/* 330 */     offer(stack, true);
/*     */   }
/*     */   
/*     */   public void offer(ItemStack stack, boolean notifiesClient) {
/* 334 */     while (!stack.isEmpty()) {
/* 335 */       int i = getOccupiedSlotWithRoomForStack(stack);
/* 336 */       if (i == -1) {
/* 337 */         i = getEmptySlot();
/*     */       }
/*     */       
/* 340 */       if (i == -1) {
/* 341 */         this.player.dropItem(stack, false);
/*     */         
/*     */         break;
/*     */       } 
/* 345 */       int j = stack.getMaxCount() - getStack(i).getCount();
/* 346 */       if (insertStack(i, stack.split(j)) && notifiesClient) { PlayerEntity playerEntity = this.player; if (playerEntity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)playerEntity;
/* 347 */           serverPlayerEntity.networkHandler.sendPacket((Packet)createSlotSetPacket(i)); }
/*     */          }
/*     */     
/*     */     } 
/*     */   }
/*     */   public SetPlayerInventoryS2CPacket createSlotSetPacket(int slot) {
/* 353 */     return new SetPlayerInventoryS2CPacket(slot, getStack(slot).copy());
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot, int amount) {
/* 358 */     if (slot < this.main.size()) {
/* 359 */       return Inventories.splitStack((List)this.main, slot, amount);
/*     */     }
/* 361 */     EquipmentSlot equipmentSlot = (EquipmentSlot)EQUIPMENT_SLOTS.get(slot);
/* 362 */     if (equipmentSlot != null) {
/* 363 */       ItemStack itemStack = this.equipment.get(equipmentSlot);
/* 364 */       if (!itemStack.isEmpty()) {
/* 365 */         return itemStack.split(amount);
/*     */       }
/*     */     } 
/*     */     
/* 369 */     return ItemStack.EMPTY;
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeOne(ItemStack stack) {
/* 374 */     for (int i = 0; i < this.main.size(); i++) {
/* 375 */       if (this.main.get(i) == stack) {
/* 376 */         this.main.set(i, ItemStack.EMPTY);
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/* 381 */     for (ObjectIterator<EquipmentSlot> objectIterator = EQUIPMENT_SLOTS.values().iterator(); objectIterator.hasNext(); ) { EquipmentSlot equipmentSlot = objectIterator.next();
/* 382 */       ItemStack itemStack = this.equipment.get(equipmentSlot);
/* 383 */       if (itemStack == stack) {
/* 384 */         this.equipment.put(equipmentSlot, ItemStack.EMPTY);
/*     */         return;
/*     */       }  }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot) {
/* 392 */     if (slot < this.main.size()) {
/* 393 */       ItemStack itemStack = (ItemStack)this.main.get(slot);
/* 394 */       this.main.set(slot, ItemStack.EMPTY);
/* 395 */       return itemStack;
/*     */     } 
/* 397 */     EquipmentSlot equipmentSlot = (EquipmentSlot)EQUIPMENT_SLOTS.get(slot);
/* 398 */     return (equipmentSlot != null) ? this.equipment.put(equipmentSlot, ItemStack.EMPTY) : ItemStack.EMPTY;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setStack(int slot, ItemStack stack) {
/* 404 */     if (slot < this.main.size()) {
/* 405 */       this.main.set(slot, stack);
/*     */     }
/*     */     
/* 408 */     EquipmentSlot equipmentSlot = (EquipmentSlot)EQUIPMENT_SLOTS.get(slot);
/* 409 */     if (equipmentSlot != null) {
/* 410 */       this.equipment.put(equipmentSlot, stack);
/*     */     }
/*     */   }
/*     */   
/*     */   public void writeData(WriteView.ListAppender<StackWithSlot> list) {
/* 415 */     for (int i = 0; i < this.main.size(); i++) {
/* 416 */       ItemStack itemStack = (ItemStack)this.main.get(i);
/* 417 */       if (!itemStack.isEmpty()) {
/* 418 */         list.add(new StackWithSlot(i, itemStack));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void readData(ReadView.TypedListReadView<StackWithSlot> list) {
/* 424 */     this.main.clear();
/*     */     
/* 426 */     for (StackWithSlot stackWithSlot : list) {
/* 427 */       if (stackWithSlot.isValidSlot(this.main.size())) {
/* 428 */         setStack(stackWithSlot.slot(), stackWithSlot.stack());
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 435 */     return this.main.size() + EQUIPMENT_SLOTS.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 440 */     for (ItemStack itemStack : this.main) {
/* 441 */       if (!itemStack.isEmpty()) {
/* 442 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 446 */     for (ObjectIterator<EquipmentSlot> objectIterator = EQUIPMENT_SLOTS.values().iterator(); objectIterator.hasNext(); ) { EquipmentSlot equipmentSlot = objectIterator.next();
/* 447 */       if (!this.equipment.get(equipmentSlot).isEmpty()) {
/* 448 */         return false;
/*     */       } }
/*     */ 
/*     */     
/* 452 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getStack(int slot) {
/* 457 */     if (slot < this.main.size()) {
/* 458 */       return (ItemStack)this.main.get(slot);
/*     */     }
/* 460 */     EquipmentSlot equipmentSlot = (EquipmentSlot)EQUIPMENT_SLOTS.get(slot);
/* 461 */     return (equipmentSlot != null) ? this.equipment.get(equipmentSlot) : ItemStack.EMPTY;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Text getName() {
/* 467 */     return (Text)Text.translatable("container.inventory");
/*     */   }
/*     */   
/*     */   public void dropAll() {
/* 471 */     for (int i = 0; i < this.main.size(); i++) {
/* 472 */       ItemStack itemStack = (ItemStack)this.main.get(i);
/* 473 */       if (!itemStack.isEmpty()) {
/* 474 */         this.player.dropItem(itemStack, true, false);
/* 475 */         this.main.set(i, ItemStack.EMPTY);
/*     */       } 
/*     */     } 
/*     */     
/* 479 */     this.equipment.dropAll(this.player);
/*     */   }
/*     */ 
/*     */   
/*     */   public void markDirty() {
/* 484 */     this.changeCount++;
/*     */   }
/*     */   
/*     */   public int getChangeCount() {
/* 488 */     return this.changeCount;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canPlayerUse(PlayerEntity player) {
/* 493 */     return true;
/*     */   }
/*     */   
/*     */   public boolean contains(ItemStack stack) {
/* 497 */     for (ItemStack itemStack : this) {
/* 498 */       if (!itemStack.isEmpty() && ItemStack.areItemsAndComponentsEqual(itemStack, stack)) {
/* 499 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 503 */     return false;
/*     */   }
/*     */   
/*     */   public boolean contains(TagKey<Item> tag) {
/* 507 */     for (ItemStack itemStack : this) {
/* 508 */       if (!itemStack.isEmpty() && itemStack.isIn(tag)) {
/* 509 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 513 */     return false;
/*     */   }
/*     */   
/*     */   public boolean contains(Predicate<ItemStack> predicate) {
/* 517 */     for (ItemStack itemStack : this) {
/* 518 */       if (predicate.test(itemStack)) {
/* 519 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 523 */     return false;
/*     */   }
/*     */   
/*     */   public void clone(PlayerInventory other) {
/* 527 */     for (int i = 0; i < size(); i++) {
/* 528 */       setStack(i, other.getStack(i));
/*     */     }
/*     */     
/* 531 */     setSelectedSlot(other.getSelectedSlot());
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 536 */     this.main.clear();
/* 537 */     this.equipment.clear();
/*     */   }
/*     */   
/*     */   public void populateRecipeFinder(RecipeFinder finder) {
/* 541 */     for (ItemStack itemStack : this.main) {
/* 542 */       finder.addInputIfUsable(itemStack);
/*     */     }
/*     */   }
/*     */   
/*     */   public ItemStack dropSelectedItem(boolean entireStack) {
/* 547 */     ItemStack itemStack = getSelectedStack();
/* 548 */     return itemStack.isEmpty() ? ItemStack.EMPTY : removeStack(this.selectedSlot, entireStack ? itemStack.getCount() : 1);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\player\PlayerInventory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */