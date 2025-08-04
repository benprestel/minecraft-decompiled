/*     */ package net.minecraft.block.entity;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.ChiseledBookshelfBlock;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.ContainerComponent;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.Inventories;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ChiseledBookshelfBlockEntity extends BlockEntity implements Inventory {
/*     */   public static final int MAX_BOOKS = 6;
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int DEFAULT_LAST_INTERACTED_SLOT = -1;
/*     */   private final DefaultedList<ItemStack> inventory;
/*     */   private int lastInteractedSlot;
/*     */   
/*     */   public ChiseledBookshelfBlockEntity(BlockPos pos, BlockState state) {
/*  35 */     super(BlockEntityType.CHISELED_BOOKSHELF, pos, state); this.inventory = DefaultedList.ofSize(6, ItemStack.EMPTY); this.lastInteractedSlot = -1;
/*     */   }
/*     */   
/*     */   private void updateState(int interactedSlot) {
/*  39 */     if (interactedSlot < 0 || interactedSlot >= 6) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  52 */       LOGGER.error("Expected slot 0-5, got {}", Integer.valueOf(interactedSlot)); return;
/*     */     }  this.lastInteractedSlot = interactedSlot; BlockState blockState = getCachedState(); for (int i = 0; i < ChiseledBookshelfBlock.SLOT_OCCUPIED_PROPERTIES.size(); i++) {
/*     */       boolean bl = !getStack(i).isEmpty(); BooleanProperty booleanProperty = ChiseledBookshelfBlock.SLOT_OCCUPIED_PROPERTIES.get(i);
/*     */       blockState = (BlockState)blockState.with((Property)booleanProperty, Boolean.valueOf(bl));
/*     */     } 
/*     */     ((World)Objects.<World>requireNonNull(this.world)).setBlockState(this.pos, blockState, 3);
/*  58 */     this.world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, this.pos, GameEvent.Emitter.of(blockState)); } protected void readData(ReadView view) { super.readData(view);
/*  59 */     this.inventory.clear();
/*  60 */     Inventories.readData(view, this.inventory);
/*  61 */     this.lastInteractedSlot = view.getInt("last_interacted_slot", -1); }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/*  66 */     super.writeData(view);
/*  67 */     Inventories.writeData(view, this.inventory, true);
/*  68 */     view.putInt("last_interacted_slot", this.lastInteractedSlot);
/*     */   }
/*     */   
/*     */   public int getFilledSlotCount() {
/*  72 */     return (int)this.inventory.stream().filter(Predicate.not(ItemStack::isEmpty)).count();
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/*  77 */     this.inventory.clear();
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/*  82 */     return 6;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/*  87 */     return this.inventory.stream().allMatch(ItemStack::isEmpty);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getStack(int slot) {
/*  92 */     return (ItemStack)this.inventory.get(slot);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot, int amount) {
/*  97 */     ItemStack itemStack = Objects.<ItemStack>requireNonNullElse((ItemStack)this.inventory.get(slot), ItemStack.EMPTY);
/*  98 */     this.inventory.set(slot, ItemStack.EMPTY);
/*  99 */     if (!itemStack.isEmpty()) {
/* 100 */       updateState(slot);
/*     */     }
/*     */     
/* 103 */     return itemStack;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot) {
/* 108 */     return removeStack(slot, 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStack(int slot, ItemStack stack) {
/* 113 */     if (stack.isIn(ItemTags.BOOKSHELF_BOOKS)) {
/* 114 */       this.inventory.set(slot, stack);
/* 115 */       updateState(slot);
/* 116 */     } else if (stack.isEmpty()) {
/* 117 */       removeStack(slot, 1);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canTransferTo(Inventory hopperInventory, int slot, ItemStack stack) {
/* 123 */     return hopperInventory.containsAny(stack2 -> stack2.isEmpty() ? true : (
/*     */ 
/*     */         
/* 126 */         (ItemStack.areItemsAndComponentsEqual(itemStack, stack2) && stack2.getCount() + itemStack.getCount() <= inventory.getMaxCount(stack2))));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMaxCountPerStack() {
/* 132 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canPlayerUse(PlayerEntity player) {
/* 137 */     return Inventory.canPlayerUse(this, player);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isValid(int slot, ItemStack stack) {
/* 142 */     return (stack.isIn(ItemTags.BOOKSHELF_BOOKS) && getStack(slot).isEmpty() && stack.getCount() == getMaxCountPerStack());
/*     */   }
/*     */   
/*     */   public int getLastInteractedSlot() {
/* 146 */     return this.lastInteractedSlot;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readComponents(ComponentsAccess components) {
/* 151 */     super.readComponents(components);
/* 152 */     ((ContainerComponent)components.getOrDefault(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)).copyTo(this.inventory);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addComponents(ComponentMap.Builder builder) {
/* 157 */     super.addComponents(builder);
/* 158 */     builder.add(DataComponentTypes.CONTAINER, ContainerComponent.fromStacks((List)this.inventory));
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeFromCopiedStackData(WriteView view) {
/* 163 */     view.remove("Items");
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\ChiseledBookshelfBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */