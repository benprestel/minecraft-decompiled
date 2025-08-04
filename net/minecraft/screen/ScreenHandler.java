/*      */ package net.minecraft.screen;
/*      */ 
/*      */ import com.google.common.base.Supplier;
/*      */ import com.google.common.base.Suppliers;
/*      */ import com.google.common.collect.HashBasedTable;
/*      */ import com.google.common.collect.Lists;
/*      */ import com.google.common.collect.Sets;
/*      */ import com.mojang.logging.LogUtils;
/*      */ import it.unimi.dsi.fastutil.ints.IntArrayList;
/*      */ import it.unimi.dsi.fastutil.ints.IntList;
/*      */ import java.util.ArrayList;
/*      */ import java.util.List;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.OptionalInt;
/*      */ import java.util.Set;
/*      */ import java.util.function.Supplier;
/*      */ import net.minecraft.block.Block;
/*      */ import net.minecraft.block.entity.BlockEntity;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.entity.player.PlayerInventory;
/*      */ import net.minecraft.inventory.Inventory;
/*      */ import net.minecraft.inventory.StackReference;
/*      */ import net.minecraft.item.BundleItem;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.registry.Registries;
/*      */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*      */ import net.minecraft.screen.slot.Slot;
/*      */ import net.minecraft.screen.slot.SlotActionType;
/*      */ import net.minecraft.screen.sync.ItemStackHash;
/*      */ import net.minecraft.screen.sync.TrackedSlot;
/*      */ import net.minecraft.util.ClickType;
/*      */ import net.minecraft.util.collection.DefaultedList;
/*      */ import net.minecraft.util.crash.CrashException;
/*      */ import net.minecraft.util.crash.CrashReport;
/*      */ import net.minecraft.util.crash.CrashReportSection;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.world.World;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.slf4j.Logger;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public abstract class ScreenHandler
/*      */ {
/*      */   private static final Logger LOGGER = LogUtils.getLogger();
/*      */   public static final int EMPTY_SPACE_SLOT_INDEX = -999;
/*      */   public static final int field_30731 = 0;
/*      */   public static final int field_30732 = 1;
/*      */   public static final int field_30733 = 2;
/*      */   public static final int field_30734 = 0;
/*      */   public static final int field_30735 = 1;
/*      */   public static final int field_30736 = 2;
/*      */   public static final int field_30737 = 2147483647;
/*      */   public static final int field_52557 = 9;
/*      */   public static final int field_52558 = 18;
/*      */   private final DefaultedList<ItemStack> trackedStacks;
/*      */   public final DefaultedList<Slot> slots;
/*      */   private final List<Property> properties;
/*      */   private ItemStack cursorStack;
/*      */   private final DefaultedList<TrackedSlot> trackedSlots;
/*      */   private final IntList trackedPropertyValues;
/*      */   private TrackedSlot trackedCursorSlot;
/*      */   private int revision;
/*      */   @Nullable
/*      */   private final ScreenHandlerType<?> type;
/*      */   public final int syncId;
/*      */   private int quickCraftButton;
/*      */   private int quickCraftStage;
/*      */   private final Set<Slot> quickCraftSlots;
/*      */   private final List<ScreenHandlerListener> listeners;
/*      */   @Nullable
/*      */   private ScreenHandlerSyncHandler syncHandler;
/*      */   private boolean disableSync;
/*      */   
/*      */   protected ScreenHandler(@Nullable ScreenHandlerType<?> type, int syncId) {
/*  208 */     this.trackedStacks = DefaultedList.of(); this.slots = DefaultedList.of(); this.properties = Lists.newArrayList(); this.cursorStack = ItemStack.EMPTY; this.trackedSlots = DefaultedList.of(); this.trackedPropertyValues = (IntList)new IntArrayList(); this.trackedCursorSlot = TrackedSlot.ALWAYS_IN_SYNC; this.quickCraftButton = -1; this.quickCraftSlots = Sets.newHashSet(); this.listeners = Lists.newArrayList(); this.type = type;
/*  209 */     this.syncId = syncId;
/*      */   }
/*      */   
/*      */   protected void addPlayerHotbarSlots(Inventory playerInventory, int left, int y) {
/*  213 */     for (int i = 0; i < 9; i++) {
/*  214 */       addSlot(new Slot(playerInventory, i, left + i * 18, y));
/*      */     }
/*      */   }
/*      */   
/*      */   protected void addPlayerInventorySlots(Inventory playerInventory, int left, int top) {
/*  219 */     for (int i = 0; i < 3; i++) {
/*  220 */       for (int j = 0; j < 9; j++) {
/*  221 */         addSlot(new Slot(playerInventory, j + (i + 1) * 9, left + j * 18, top + i * 18));
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void addPlayerSlots(Inventory playerInventory, int left, int top) {
/*  231 */     addPlayerInventorySlots(playerInventory, left, top);
/*  232 */     int i = 4;
/*  233 */     int j = 58;
/*  234 */     addPlayerHotbarSlots(playerInventory, left, top + 58);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected static boolean canUse(ScreenHandlerContext context, PlayerEntity player, Block block) {
/*  248 */     return ((Boolean)context.<Boolean>get((world, pos) -> !world.getBlockState(pos).isOf(block) ? Boolean.valueOf(false) : Boolean.valueOf(playerEntity.canInteractWithBlockAt(pos, 4.0D)), Boolean.valueOf(true))).booleanValue();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ScreenHandlerType<?> getType() {
/*  259 */     if (this.type == null) {
/*  260 */       throw new UnsupportedOperationException("Unable to construct this menu by type");
/*      */     }
/*  262 */     return this.type;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected static void checkSize(Inventory inventory, int expectedSize) {
/*  272 */     int i = inventory.size();
/*  273 */     if (i < expectedSize) {
/*  274 */       throw new IllegalArgumentException("Container size " + i + " is smaller than expected " + expectedSize);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected static void checkDataCount(PropertyDelegate data, int expectedCount) {
/*  284 */     int i = data.size();
/*  285 */     if (i < expectedCount) {
/*  286 */       throw new IllegalArgumentException("Container data count " + i + " is smaller than expected " + expectedCount);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isValid(int slot) {
/*  297 */     return (slot == -1 || slot == -999 || slot < this.slots.size());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected Slot addSlot(Slot slot) {
/*  307 */     slot.id = this.slots.size();
/*  308 */     this.slots.add(slot);
/*  309 */     this.trackedStacks.add(ItemStack.EMPTY);
/*  310 */     this.trackedSlots.add((this.syncHandler != null) ? this.syncHandler.createTrackedSlot() : TrackedSlot.ALWAYS_IN_SYNC);
/*  311 */     return slot;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected Property addProperty(Property property) {
/*  326 */     this.properties.add(property);
/*  327 */     this.trackedPropertyValues.add(0);
/*  328 */     return property;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void addProperties(PropertyDelegate propertyDelegate) {
/*  338 */     for (int i = 0; i < propertyDelegate.size(); i++) {
/*  339 */       addProperty(Property.create(propertyDelegate, i));
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addListener(ScreenHandlerListener listener) {
/*  350 */     if (this.listeners.contains(listener))
/*  351 */       return;  this.listeners.add(listener);
/*  352 */     sendContentUpdates();
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateSyncHandler(ScreenHandlerSyncHandler handler) {
/*  357 */     this.syncHandler = handler;
/*  358 */     this.trackedCursorSlot = handler.createTrackedSlot();
/*  359 */     this.trackedSlots.replaceAll(slot -> screenHandlerSyncHandler.createTrackedSlot());
/*  360 */     syncState();
/*      */   }
/*      */   
/*      */   public void syncState() {
/*  364 */     List<ItemStack> list = new ArrayList<>(this.slots.size());
/*      */     
/*      */     int j;
/*  367 */     for (int i = 0; i < j; i++) {
/*  368 */       ItemStack itemStack = ((Slot)this.slots.get(i)).getStack();
/*  369 */       list.add(itemStack.copy());
/*  370 */       ((TrackedSlot)this.trackedSlots.get(i)).setReceivedStack(itemStack);
/*      */     } 
/*      */     
/*  373 */     ItemStack itemStack2 = getCursorStack();
/*  374 */     this.trackedCursorSlot.setReceivedStack(itemStack2);
/*      */     
/*      */     int k;
/*  377 */     for (j = 0, k = this.properties.size(); j < k; j++) {
/*  378 */       this.trackedPropertyValues.set(j, ((Property)this.properties.get(j)).get());
/*      */     }
/*      */     
/*  381 */     if (this.syncHandler != null) {
/*  382 */       this.syncHandler.updateState(this, list, itemStack2.copy(), this.trackedPropertyValues.toIntArray());
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void removeListener(ScreenHandlerListener listener) {
/*  390 */     this.listeners.remove(listener);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public DefaultedList<ItemStack> getStacks() {
/*  400 */     DefaultedList<ItemStack> defaultedList = DefaultedList.of();
/*      */     
/*  402 */     for (Slot slot : this.slots) {
/*  403 */       defaultedList.add(slot.getStack());
/*      */     }
/*      */     
/*  406 */     return defaultedList;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void sendContentUpdates() {
/*      */     int i;
/*  413 */     for (i = 0; i < this.slots.size(); i++) {
/*  414 */       ItemStack itemStack = ((Slot)this.slots.get(i)).getStack();
/*  415 */       Objects.requireNonNull(itemStack); Supplier supplier = Suppliers.memoize(itemStack::copy);
/*  416 */       updateTrackedSlot(i, itemStack, (Supplier<ItemStack>)supplier);
/*  417 */       checkSlotUpdates(i, itemStack, (Supplier<ItemStack>)supplier);
/*      */     } 
/*      */     
/*  420 */     checkCursorStackUpdates();
/*      */     
/*  422 */     for (i = 0; i < this.properties.size(); i++) {
/*  423 */       Property property = this.properties.get(i);
/*  424 */       int j = property.get();
/*  425 */       if (property.hasChanged()) {
/*  426 */         notifyPropertyUpdate(i, j);
/*      */       }
/*      */       
/*  429 */       checkPropertyUpdates(i, j);
/*      */     } 
/*      */   }
/*      */   public void updateToClient() {
/*      */     int i;
/*  434 */     for (i = 0; i < this.slots.size(); i++) {
/*  435 */       ItemStack itemStack = ((Slot)this.slots.get(i)).getStack();
/*  436 */       Objects.requireNonNull(itemStack); updateTrackedSlot(i, itemStack, itemStack::copy);
/*      */     } 
/*      */     
/*  439 */     for (i = 0; i < this.properties.size(); i++) {
/*  440 */       Property property = this.properties.get(i);
/*  441 */       if (property.hasChanged()) {
/*  442 */         notifyPropertyUpdate(i, property.get());
/*      */       }
/*      */     } 
/*      */     
/*  446 */     syncState();
/*      */   }
/*      */   
/*      */   private void notifyPropertyUpdate(int index, int value) {
/*  450 */     for (ScreenHandlerListener screenHandlerListener : this.listeners) {
/*  451 */       screenHandlerListener.onPropertyUpdate(this, index, value);
/*      */     }
/*      */   }
/*      */   
/*      */   private void updateTrackedSlot(int slot, ItemStack stack, Supplier<ItemStack> copySupplier) {
/*  456 */     ItemStack itemStack = (ItemStack)this.trackedStacks.get(slot);
/*  457 */     if (!ItemStack.areEqual(itemStack, stack)) {
/*  458 */       ItemStack itemStack2 = copySupplier.get();
/*  459 */       this.trackedStacks.set(slot, itemStack2);
/*      */       
/*  461 */       for (ScreenHandlerListener screenHandlerListener : this.listeners) {
/*  462 */         screenHandlerListener.onSlotUpdate(this, slot, itemStack2);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   private void checkSlotUpdates(int slot, ItemStack stack, Supplier<ItemStack> copySupplier) {
/*  468 */     if (this.disableSync)
/*  469 */       return;  TrackedSlot trackedSlot = (TrackedSlot)this.trackedSlots.get(slot);
/*  470 */     if (!trackedSlot.isInSync(stack)) {
/*  471 */       trackedSlot.setReceivedStack(stack);
/*  472 */       if (this.syncHandler != null) {
/*  473 */         this.syncHandler.updateSlot(this, slot, copySupplier.get());
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void checkPropertyUpdates(int id, int value) {
/*  480 */     if (this.disableSync)
/*  481 */       return;  int i = this.trackedPropertyValues.getInt(id);
/*  482 */     if (i != value) {
/*  483 */       this.trackedPropertyValues.set(id, value);
/*  484 */       if (this.syncHandler != null) {
/*  485 */         this.syncHandler.updateProperty(this, id, value);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void checkCursorStackUpdates() {
/*  492 */     if (this.disableSync)
/*  493 */       return;  ItemStack itemStack = getCursorStack();
/*  494 */     if (!this.trackedCursorSlot.isInSync(itemStack)) {
/*  495 */       this.trackedCursorSlot.setReceivedStack(itemStack);
/*  496 */       if (this.syncHandler != null) {
/*  497 */         this.syncHandler.updateCursorStack(this, itemStack.copy());
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setReceivedStack(int slot, ItemStack stack) {
/*  504 */     ((TrackedSlot)this.trackedSlots.get(slot)).setReceivedStack(stack);
/*      */   }
/*      */   
/*      */   public void setReceivedHash(int slot, ItemStackHash hash) {
/*  508 */     if (slot < 0 || slot >= this.trackedSlots.size()) {
/*      */ 
/*      */       
/*  511 */       LOGGER.debug("Incorrect slot index: {} available slots: {}", Integer.valueOf(slot), Integer.valueOf(this.trackedSlots.size()));
/*      */       return;
/*      */     } 
/*      */     ((TrackedSlot)this.trackedSlots.get(slot)).setReceivedHash(hash);
/*      */   } public void setReceivedCursorHash(ItemStackHash cursorStackHash) {
/*  516 */     this.trackedCursorSlot.setReceivedHash(cursorStackHash);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean onButtonClick(PlayerEntity player, int id) {
/*  533 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Slot getSlot(int index) {
/*  540 */     return (Slot)this.slots.get(index);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void selectBundleStack(int slot, int selectedStack) {
/*  567 */     if (slot >= 0 && slot < this.slots.size()) {
/*  568 */       ItemStack itemStack = ((Slot)this.slots.get(slot)).getStack();
/*  569 */       BundleItem.setSelectedStackIndex(itemStack, selectedStack);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onSlotClick(int slotIndex, int button, SlotActionType actionType, PlayerEntity player) {
/*      */     try {
/*  580 */       internalOnSlotClick(slotIndex, button, actionType, player);
/*  581 */     } catch (Exception exception) {
/*  582 */       CrashReport crashReport = CrashReport.create(exception, "Container click");
/*  583 */       CrashReportSection crashReportSection = crashReport.addElement("Click info");
/*  584 */       crashReportSection.add("Menu Type", () -> (this.type != null) ? Registries.SCREEN_HANDLER.getId(this.type).toString() : "<no type>");
/*  585 */       crashReportSection.add("Menu Class", () -> getClass().getCanonicalName());
/*  586 */       crashReportSection.add("Slot Count", Integer.valueOf(this.slots.size()));
/*  587 */       crashReportSection.add("Slot", Integer.valueOf(slotIndex));
/*  588 */       crashReportSection.add("Button", Integer.valueOf(button));
/*  589 */       crashReportSection.add("Type", actionType);
/*  590 */       throw new CrashException(crashReport);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void internalOnSlotClick(int slotIndex, int button, SlotActionType actionType, PlayerEntity player) {
/*  600 */     PlayerInventory playerInventory = player.getInventory();
/*  601 */     if (actionType == SlotActionType.QUICK_CRAFT) {
/*  602 */       int i = this.quickCraftStage;
/*  603 */       this.quickCraftStage = unpackQuickCraftStage(button);
/*  604 */       if ((i != 1 || this.quickCraftStage != 2) && i != this.quickCraftStage) {
/*  605 */         endQuickCraft();
/*  606 */       } else if (getCursorStack().isEmpty()) {
/*  607 */         endQuickCraft();
/*  608 */       } else if (this.quickCraftStage == 0) {
/*  609 */         this.quickCraftButton = unpackQuickCraftButton(button);
/*  610 */         if (shouldQuickCraftContinue(this.quickCraftButton, player)) {
/*  611 */           this.quickCraftStage = 1;
/*  612 */           this.quickCraftSlots.clear();
/*      */         } else {
/*  614 */           endQuickCraft();
/*      */         } 
/*  616 */       } else if (this.quickCraftStage == 1) {
/*  617 */         Slot slot = (Slot)this.slots.get(slotIndex);
/*  618 */         ItemStack itemStack = getCursorStack();
/*  619 */         if (canInsertItemIntoSlot(slot, itemStack, true) && slot.canInsert(itemStack) && (this.quickCraftButton == 2 || itemStack.getCount() > this.quickCraftSlots.size()) && canInsertIntoSlot(slot))
/*      */         {
/*      */ 
/*      */           
/*  623 */           this.quickCraftSlots.add(slot);
/*      */         }
/*  625 */       } else if (this.quickCraftStage == 2) {
/*  626 */         if (!this.quickCraftSlots.isEmpty()) {
/*  627 */           if (this.quickCraftSlots.size() == 1) {
/*  628 */             int j = ((Slot)this.quickCraftSlots.iterator().next()).id;
/*  629 */             endQuickCraft();
/*  630 */             internalOnSlotClick(j, this.quickCraftButton, SlotActionType.PICKUP, player);
/*      */             
/*      */             return;
/*      */           } 
/*  634 */           ItemStack itemStack2 = getCursorStack().copy();
/*  635 */           if (itemStack2.isEmpty()) {
/*  636 */             endQuickCraft();
/*      */             
/*      */             return;
/*      */           } 
/*  640 */           int k = getCursorStack().getCount();
/*      */           
/*  642 */           for (Slot slot2 : this.quickCraftSlots) {
/*  643 */             ItemStack itemStack3 = getCursorStack();
/*  644 */             if (slot2 != null && canInsertItemIntoSlot(slot2, itemStack3, true) && slot2.canInsert(itemStack3) && (this.quickCraftButton == 2 || itemStack3.getCount() >= this.quickCraftSlots.size()) && canInsertIntoSlot(slot2)) {
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  649 */               int l = slot2.hasStack() ? slot2.getStack().getCount() : 0;
/*  650 */               int m = Math.min(itemStack2.getMaxCount(), slot2.getMaxItemCount(itemStack2));
/*  651 */               int n = Math.min(calculateStackSize(this.quickCraftSlots, this.quickCraftButton, itemStack2) + l, m);
/*  652 */               k -= n - l;
/*  653 */               slot2.setStack(itemStack2.copyWithCount(n));
/*      */             } 
/*      */           } 
/*      */           
/*  657 */           itemStack2.setCount(k);
/*  658 */           setCursorStack(itemStack2);
/*      */         } 
/*      */         
/*  661 */         endQuickCraft();
/*      */       } else {
/*  663 */         endQuickCraft();
/*      */       } 
/*  665 */     } else if (this.quickCraftStage != 0) {
/*  666 */       endQuickCraft();
/*  667 */     } else if ((actionType == SlotActionType.PICKUP || actionType == SlotActionType.QUICK_MOVE) && (button == 0 || button == 1)) {
/*  668 */       ClickType clickType = (button == 0) ? ClickType.LEFT : ClickType.RIGHT;
/*  669 */       if (slotIndex == -999) {
/*  670 */         if (!getCursorStack().isEmpty()) {
/*  671 */           if (clickType == ClickType.LEFT) {
/*  672 */             player.dropItem(getCursorStack(), true);
/*  673 */             setCursorStack(ItemStack.EMPTY);
/*      */           } else {
/*  675 */             player.dropItem(getCursorStack().split(1), true);
/*      */           } 
/*      */         }
/*  678 */       } else if (actionType == SlotActionType.QUICK_MOVE) {
/*  679 */         if (slotIndex < 0) {
/*      */           return;
/*      */         }
/*      */         
/*  683 */         Slot slot = (Slot)this.slots.get(slotIndex);
/*  684 */         if (!slot.canTakeItems(player)) {
/*      */           return;
/*      */         }
/*      */         
/*  688 */         ItemStack itemStack = quickMove(player, slotIndex);
/*      */         
/*  690 */         while (!itemStack.isEmpty() && ItemStack.areItemsEqual(slot.getStack(), itemStack)) {
/*  691 */           itemStack = quickMove(player, slotIndex);
/*      */         }
/*      */       } else {
/*  694 */         if (slotIndex < 0) {
/*      */           return;
/*      */         }
/*      */         
/*  698 */         Slot slot = (Slot)this.slots.get(slotIndex);
/*  699 */         ItemStack itemStack = slot.getStack();
/*  700 */         ItemStack itemStack4 = getCursorStack();
/*  701 */         player.onPickupSlotClick(itemStack4, slot.getStack(), clickType);
/*  702 */         if (!handleSlotClick(player, clickType, slot, itemStack, itemStack4)) {
/*  703 */           if (itemStack.isEmpty()) {
/*  704 */             if (!itemStack4.isEmpty()) {
/*  705 */               int o = (clickType == ClickType.LEFT) ? itemStack4.getCount() : 1;
/*  706 */               setCursorStack(slot.insertStack(itemStack4, o));
/*      */             } 
/*  708 */           } else if (slot.canTakeItems(player)) {
/*  709 */             if (itemStack4.isEmpty()) {
/*  710 */               int o = (clickType == ClickType.LEFT) ? itemStack.getCount() : ((itemStack.getCount() + 1) / 2);
/*  711 */               Optional<ItemStack> optional = slot.tryTakeStackRange(o, 2147483647, player);
/*  712 */               optional.ifPresent(stack -> {
/*      */                     setCursorStack(stack);
/*      */                     slot.onTakeItem(playerEntity, stack);
/*      */                   });
/*  716 */             } else if (slot.canInsert(itemStack4)) {
/*  717 */               if (ItemStack.areItemsAndComponentsEqual(itemStack, itemStack4)) {
/*  718 */                 int o = (clickType == ClickType.LEFT) ? itemStack4.getCount() : 1;
/*  719 */                 setCursorStack(slot.insertStack(itemStack4, o));
/*  720 */               } else if (itemStack4.getCount() <= slot.getMaxItemCount(itemStack4)) {
/*  721 */                 setCursorStack(itemStack);
/*  722 */                 slot.setStack(itemStack4);
/*      */               } 
/*  724 */             } else if (ItemStack.areItemsAndComponentsEqual(itemStack, itemStack4)) {
/*  725 */               Optional<ItemStack> optional2 = slot.tryTakeStackRange(itemStack.getCount(), itemStack4.getMaxCount() - itemStack4.getCount(), player);
/*  726 */               optional2.ifPresent(stack -> {
/*      */                     itemStack.increment(stack.getCount());
/*      */                     
/*      */                     slot.onTakeItem(playerEntity, stack);
/*      */                   });
/*      */             } 
/*      */           } 
/*      */         }
/*  734 */         slot.markDirty();
/*      */       } 
/*  736 */     } else if (actionType == SlotActionType.SWAP && ((button >= 0 && button < 9) || button == 40)) {
/*  737 */       ItemStack itemStack5 = playerInventory.getStack(button);
/*  738 */       Slot slot = (Slot)this.slots.get(slotIndex);
/*  739 */       ItemStack itemStack = slot.getStack();
/*  740 */       if (!itemStack5.isEmpty() || !itemStack.isEmpty()) {
/*  741 */         if (itemStack5.isEmpty()) {
/*  742 */           if (slot.canTakeItems(player)) {
/*  743 */             playerInventory.setStack(button, itemStack);
/*  744 */             slot.onTake(itemStack.getCount());
/*  745 */             slot.setStack(ItemStack.EMPTY);
/*  746 */             slot.onTakeItem(player, itemStack);
/*      */           } 
/*  748 */         } else if (itemStack.isEmpty()) {
/*  749 */           if (slot.canInsert(itemStack5)) {
/*  750 */             int p = slot.getMaxItemCount(itemStack5);
/*  751 */             if (itemStack5.getCount() > p) {
/*  752 */               slot.setStack(itemStack5.split(p));
/*      */             } else {
/*  754 */               playerInventory.setStack(button, ItemStack.EMPTY);
/*  755 */               slot.setStack(itemStack5);
/*      */             } 
/*      */           } 
/*  758 */         } else if (slot.canTakeItems(player) && slot.canInsert(itemStack5)) {
/*  759 */           int p = slot.getMaxItemCount(itemStack5);
/*  760 */           if (itemStack5.getCount() > p) {
/*  761 */             slot.setStack(itemStack5.split(p));
/*  762 */             slot.onTakeItem(player, itemStack);
/*  763 */             if (!playerInventory.insertStack(itemStack)) {
/*  764 */               player.dropItem(itemStack, true);
/*      */             }
/*      */           } else {
/*  767 */             playerInventory.setStack(button, itemStack);
/*  768 */             slot.setStack(itemStack5);
/*  769 */             slot.onTakeItem(player, itemStack);
/*      */           } 
/*      */         } 
/*      */       }
/*  773 */     } else if (actionType == SlotActionType.CLONE && player.isInCreativeMode() && getCursorStack().isEmpty() && slotIndex >= 0) {
/*  774 */       Slot slot3 = (Slot)this.slots.get(slotIndex);
/*  775 */       if (slot3.hasStack()) {
/*  776 */         ItemStack itemStack2 = slot3.getStack();
/*  777 */         setCursorStack(itemStack2.copyWithCount(itemStack2.getMaxCount()));
/*      */       } 
/*  779 */     } else if (actionType == SlotActionType.THROW && getCursorStack().isEmpty() && slotIndex >= 0) {
/*  780 */       Slot slot3 = (Slot)this.slots.get(slotIndex);
/*  781 */       int j = (button == 0) ? 1 : slot3.getStack().getCount();
/*  782 */       if (!player.canDropItems()) {
/*      */         return;
/*      */       }
/*      */       
/*  786 */       ItemStack itemStack = slot3.takeStackRange(j, 2147483647, player);
/*  787 */       player.dropItem(itemStack, true);
/*  788 */       player.dropCreativeStack(itemStack);
/*  789 */       if (button == 1) {
/*  790 */         while (!itemStack.isEmpty() && ItemStack.areItemsEqual(slot3.getStack(), itemStack)) {
/*  791 */           if (!player.canDropItems()) {
/*      */             return;
/*      */           }
/*      */           
/*  795 */           itemStack = slot3.takeStackRange(j, 2147483647, player);
/*  796 */           player.dropItem(itemStack, true);
/*  797 */           player.dropCreativeStack(itemStack);
/*      */         } 
/*      */       }
/*  800 */     } else if (actionType == SlotActionType.PICKUP_ALL && slotIndex >= 0) {
/*  801 */       Slot slot3 = (Slot)this.slots.get(slotIndex);
/*  802 */       ItemStack itemStack2 = getCursorStack();
/*  803 */       if (!itemStack2.isEmpty() && (!slot3.hasStack() || !slot3.canTakeItems(player))) {
/*  804 */         int k = (button == 0) ? 0 : (this.slots.size() - 1);
/*  805 */         int p = (button == 0) ? 1 : -1;
/*      */         
/*  807 */         for (int o = 0; o < 2; o++) {
/*  808 */           int q; for (q = k; q >= 0 && q < this.slots.size() && itemStack2.getCount() < itemStack2.getMaxCount(); q += p) {
/*  809 */             Slot slot4 = (Slot)this.slots.get(q);
/*  810 */             if (slot4.hasStack() && canInsertItemIntoSlot(slot4, itemStack2, true) && slot4.canTakeItems(player) && canInsertIntoSlot(itemStack2, slot4)) {
/*  811 */               ItemStack itemStack6 = slot4.getStack();
/*  812 */               if (o != 0 || itemStack6.getCount() != itemStack6.getMaxCount()) {
/*  813 */                 ItemStack itemStack7 = slot4.takeStackRange(itemStack6.getCount(), itemStack2.getMaxCount() - itemStack2.getCount(), player);
/*  814 */                 itemStack2.increment(itemStack7.getCount());
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private boolean handleSlotClick(PlayerEntity player, ClickType clickType, Slot slot, ItemStack stack, ItemStack cursorStack) {
/*  824 */     FeatureSet featureSet = player.getWorld().getEnabledFeatures();
/*  825 */     if (cursorStack.isItemEnabled(featureSet) && cursorStack.onStackClicked(slot, clickType, player))
/*  826 */       return true; 
/*  827 */     return (stack.isItemEnabled(featureSet) && stack.onClicked(cursorStack, slot, clickType, player, getCursorStackReference()));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private StackReference getCursorStackReference() {
/*  834 */     return new StackReference(this)
/*      */       {
/*      */         public ItemStack get() {
/*  837 */           return this.field_29210.getCursorStack();
/*      */         }
/*      */ 
/*      */         
/*      */         public boolean set(ItemStack stack) {
/*  842 */           this.field_29210.setCursorStack(stack);
/*  843 */           return true;
/*      */         }
/*      */       };
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean canInsertIntoSlot(ItemStack stack, Slot slot) {
/*  855 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onClosed(PlayerEntity player) {
/*  868 */     if (!(player instanceof net.minecraft.server.network.ServerPlayerEntity))
/*  869 */       return;  ItemStack itemStack = getCursorStack();
/*  870 */     if (!itemStack.isEmpty()) {
/*  871 */       offerOrDropStack(player, itemStack);
/*  872 */       setCursorStack(ItemStack.EMPTY);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static void offerOrDropStack(PlayerEntity player, ItemStack stack) {
/*      */     // Byte code:
/*      */     //   0: aload_0
/*      */     //   1: invokevirtual isRemoved : ()Z
/*      */     //   4: ifeq -> 21
/*      */     //   7: aload_0
/*      */     //   8: invokevirtual getRemovalReason : ()Lnet/minecraft/entity/Entity$RemovalReason;
/*      */     //   11: getstatic net/minecraft/entity/Entity$RemovalReason.CHANGED_DIMENSION : Lnet/minecraft/entity/Entity$RemovalReason;
/*      */     //   14: if_acmpeq -> 21
/*      */     //   17: iconst_1
/*      */     //   18: goto -> 22
/*      */     //   21: iconst_0
/*      */     //   22: istore_2
/*      */     //   23: aload_0
/*      */     //   24: instanceof net/minecraft/server/network/ServerPlayerEntity
/*      */     //   27: ifeq -> 48
/*      */     //   30: aload_0
/*      */     //   31: checkcast net/minecraft/server/network/ServerPlayerEntity
/*      */     //   34: astore #4
/*      */     //   36: aload #4
/*      */     //   38: invokevirtual isDisconnected : ()Z
/*      */     //   41: ifeq -> 48
/*      */     //   44: iconst_1
/*      */     //   45: goto -> 49
/*      */     //   48: iconst_0
/*      */     //   49: istore_3
/*      */     //   50: iload_2
/*      */     //   51: ifne -> 58
/*      */     //   54: iload_3
/*      */     //   55: ifeq -> 68
/*      */     //   58: aload_0
/*      */     //   59: aload_1
/*      */     //   60: iconst_0
/*      */     //   61: invokevirtual dropItem : (Lnet/minecraft/item/ItemStack;Z)Lnet/minecraft/entity/ItemEntity;
/*      */     //   64: pop
/*      */     //   65: goto -> 83
/*      */     //   68: aload_0
/*      */     //   69: instanceof net/minecraft/server/network/ServerPlayerEntity
/*      */     //   72: ifeq -> 83
/*      */     //   75: aload_0
/*      */     //   76: invokevirtual getInventory : ()Lnet/minecraft/entity/player/PlayerInventory;
/*      */     //   79: aload_1
/*      */     //   80: invokevirtual offerOrDrop : (Lnet/minecraft/item/ItemStack;)V
/*      */     //   83: return
/*      */     // Line number table:
/*      */     //   Java source line number -> byte code offset
/*      */     //   #878	-> 0
/*      */     //   #879	-> 23
/*      */     //   #880	-> 50
/*      */     //   #881	-> 58
/*      */     //   #882	-> 68
/*      */     //   #883	-> 75
/*      */     //   #885	-> 83
/*      */     // Local variable table:
/*      */     //   start	length	slot	name	descriptor
/*      */     //   0	84	0	player	Lnet/minecraft/entity/player/PlayerEntity;
/*      */     //   0	84	1	stack	Lnet/minecraft/item/ItemStack;
/*      */     //   23	61	2	bl	Z
/*      */     //   36	12	4	serverPlayerEntity	Lnet/minecraft/server/network/ServerPlayerEntity;
/*      */     //   50	34	3	bl2	Z
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void dropInventory(PlayerEntity player, Inventory inventory) {
/*  888 */     for (int i = 0; i < inventory.size(); i++) {
/*  889 */       offerOrDropStack(player, inventory.removeStack(i));
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onContentChanged(Inventory inventory) {
/*  903 */     sendContentUpdates();
/*      */   }
/*      */   
/*      */   public void setStackInSlot(int slot, int revision, ItemStack stack) {
/*  907 */     getSlot(slot).setStackNoCallbacks(stack);
/*  908 */     this.revision = revision;
/*      */   }
/*      */   
/*      */   public void updateSlotStacks(int revision, List<ItemStack> stacks, ItemStack cursorStack) {
/*  912 */     for (int i = 0; i < stacks.size(); i++) {
/*  913 */       getSlot(i).setStackNoCallbacks(stacks.get(i));
/*      */     }
/*      */     
/*  916 */     this.cursorStack = cursorStack;
/*  917 */     this.revision = revision;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setProperty(int id, int value) {
/*  927 */     ((Property)this.properties.get(id)).set(value);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean insertItem(ItemStack stack, int startIndex, int endIndex, boolean fromLast) {
/*  950 */     boolean bl = false;
/*  951 */     int i = startIndex;
/*  952 */     if (fromLast) {
/*  953 */       i = endIndex - 1;
/*      */     }
/*      */     
/*  956 */     if (stack.isStackable()) {
/*  957 */       while (!stack.isEmpty() && (fromLast ? (i >= startIndex) : (i < endIndex))) {
/*  958 */         Slot slot = (Slot)this.slots.get(i);
/*  959 */         ItemStack itemStack = slot.getStack();
/*  960 */         if (!itemStack.isEmpty() && ItemStack.areItemsAndComponentsEqual(stack, itemStack)) {
/*  961 */           int j = itemStack.getCount() + stack.getCount();
/*  962 */           int k = slot.getMaxItemCount(itemStack);
/*  963 */           if (j <= k) {
/*  964 */             stack.setCount(0);
/*  965 */             itemStack.setCount(j);
/*  966 */             slot.markDirty();
/*  967 */             bl = true;
/*  968 */           } else if (itemStack.getCount() < k) {
/*  969 */             stack.decrement(k - itemStack.getCount());
/*  970 */             itemStack.setCount(k);
/*  971 */             slot.markDirty();
/*  972 */             bl = true;
/*      */           } 
/*      */         } 
/*      */         
/*  976 */         if (fromLast) {
/*  977 */           i--; continue;
/*      */         } 
/*  979 */         i++;
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*  984 */     if (!stack.isEmpty()) {
/*  985 */       if (fromLast) {
/*  986 */         i = endIndex - 1;
/*      */       } else {
/*  988 */         i = startIndex;
/*      */       } 
/*      */       
/*  991 */       while (fromLast ? (i >= startIndex) : (i < endIndex)) {
/*  992 */         Slot slot = (Slot)this.slots.get(i);
/*  993 */         ItemStack itemStack = slot.getStack();
/*  994 */         if (itemStack.isEmpty() && slot.canInsert(stack)) {
/*  995 */           int j = slot.getMaxItemCount(stack);
/*  996 */           slot.setStack(stack.split(Math.min(stack.getCount(), j)));
/*  997 */           slot.markDirty();
/*  998 */           bl = true;
/*      */           
/*      */           break;
/*      */         } 
/* 1002 */         if (fromLast) {
/* 1003 */           i--; continue;
/*      */         } 
/* 1005 */         i++;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1010 */     return bl;
/*      */   }
/*      */   
/*      */   public static int unpackQuickCraftButton(int quickCraftData) {
/* 1014 */     return quickCraftData >> 2 & 0x3;
/*      */   }
/*      */   
/*      */   public static int unpackQuickCraftStage(int quickCraftData) {
/* 1018 */     return quickCraftData & 0x3;
/*      */   }
/*      */   
/*      */   public static int packQuickCraftData(int quickCraftStage, int buttonId) {
/* 1022 */     return quickCraftStage & 0x3 | (buttonId & 0x3) << 2;
/*      */   }
/*      */   
/*      */   public static boolean shouldQuickCraftContinue(int stage, PlayerEntity player) {
/* 1026 */     if (stage == 0) {
/* 1027 */       return true;
/*      */     }
/* 1029 */     return (stage == 1) ? true : ((stage == 2 && player.isInCreativeMode()));
/*      */   }
/*      */ 
/*      */   
/*      */   protected void endQuickCraft() {
/* 1034 */     this.quickCraftStage = 0;
/* 1035 */     this.quickCraftSlots.clear();
/*      */   }
/*      */   
/*      */   public static boolean canInsertItemIntoSlot(@Nullable Slot slot, ItemStack stack, boolean allowOverflow) {
/* 1039 */     boolean bl = (slot == null || !slot.hasStack());
/* 1040 */     if (!bl && ItemStack.areItemsAndComponentsEqual(stack, slot.getStack()))
/* 1041 */       return (slot.getStack().getCount() + (allowOverflow ? 0 : stack.getCount()) <= stack.getMaxCount()); 
/* 1042 */     return bl;
/*      */   }
/*      */   
/*      */   public static int calculateStackSize(Set<Slot> slots, int mode, ItemStack stack) {
/* 1046 */     switch (mode) { case 0: case 1: case 2:  }  return 
/*      */ 
/*      */ 
/*      */       
/* 1050 */       stack.getCount();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canInsertIntoSlot(Slot slot) {
/* 1055 */     return true;
/*      */   }
/*      */   
/*      */   public static int calculateComparatorOutput(@Nullable BlockEntity entity) {
/* 1059 */     return (entity instanceof Inventory) ? calculateComparatorOutput((Inventory)entity) : 0;
/*      */   }
/*      */   
/*      */   public static int calculateComparatorOutput(@Nullable Inventory inventory) {
/* 1063 */     if (inventory == null) {
/* 1064 */       return 0;
/*      */     }
/* 1066 */     float f = 0.0F;
/*      */     
/* 1068 */     for (int i = 0; i < inventory.size(); i++) {
/* 1069 */       ItemStack itemStack = inventory.getStack(i);
/* 1070 */       if (!itemStack.isEmpty()) {
/* 1071 */         f += itemStack.getCount() / inventory.getMaxCount(itemStack);
/*      */       }
/*      */     } 
/*      */     
/* 1075 */     f /= inventory.size();
/* 1076 */     return MathHelper.lerpPositive(f, 0, 15);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setCursorStack(ItemStack stack) {
/* 1081 */     this.cursorStack = stack;
/*      */   }
/*      */   
/*      */   public ItemStack getCursorStack() {
/* 1085 */     return this.cursorStack;
/*      */   }
/*      */   
/*      */   public void disableSyncing() {
/* 1089 */     this.disableSync = true;
/*      */   }
/*      */   
/*      */   public void enableSyncing() {
/* 1093 */     this.disableSync = false;
/*      */   }
/*      */   
/*      */   public void copySharedSlots(ScreenHandler handler) {
/* 1097 */     HashBasedTable hashBasedTable = HashBasedTable.create();
/*      */     int i;
/* 1099 */     for (i = 0; i < handler.slots.size(); i++) {
/* 1100 */       Slot slot = (Slot)handler.slots.get(i);
/* 1101 */       hashBasedTable.put(slot.inventory, Integer.valueOf(slot.getIndex()), Integer.valueOf(i));
/*      */     } 
/*      */     
/* 1104 */     for (i = 0; i < this.slots.size(); i++) {
/* 1105 */       Slot slot = (Slot)this.slots.get(i);
/* 1106 */       Integer integer = (Integer)hashBasedTable.get(slot.inventory, Integer.valueOf(slot.getIndex()));
/* 1107 */       if (integer != null) {
/* 1108 */         this.trackedStacks.set(i, handler.trackedStacks.get(integer.intValue()));
/* 1109 */         TrackedSlot trackedSlot = (TrackedSlot)handler.trackedSlots.get(integer.intValue());
/* 1110 */         TrackedSlot trackedSlot2 = (TrackedSlot)this.trackedSlots.get(i);
/* 1111 */         if (trackedSlot instanceof TrackedSlot.Impl) { TrackedSlot.Impl impl = (TrackedSlot.Impl)trackedSlot; if (trackedSlot2 instanceof TrackedSlot.Impl) { TrackedSlot.Impl impl2 = (TrackedSlot.Impl)trackedSlot2;
/* 1112 */             impl2.copyFrom(impl); }
/*      */            }
/*      */       
/*      */       } 
/*      */     } 
/*      */   }
/*      */   public OptionalInt getSlotIndex(Inventory inventory, int index) {
/* 1119 */     for (int i = 0; i < this.slots.size(); i++) {
/* 1120 */       Slot slot = (Slot)this.slots.get(i);
/* 1121 */       if (slot.inventory == inventory && index == slot.getIndex()) {
/* 1122 */         return OptionalInt.of(i);
/*      */       }
/*      */     } 
/*      */     
/* 1126 */     return OptionalInt.empty();
/*      */   }
/*      */   
/*      */   public int getRevision() {
/* 1130 */     return this.revision;
/*      */   }
/*      */   
/*      */   public int nextRevision() {
/* 1134 */     this.revision = this.revision + 1 & 0x7FFF;
/* 1135 */     return this.revision;
/*      */   }
/*      */   
/*      */   public abstract ItemStack quickMove(PlayerEntity paramPlayerEntity, int paramInt);
/*      */   
/*      */   public abstract boolean canUse(PlayerEntity paramPlayerEntity);
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\ScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */