/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.ContainerComponent;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.ContainerLock;
/*     */ import net.minecraft.inventory.Inventories;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.Nameable;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class LockableContainerBlockEntity
/*     */   extends BlockEntity implements Inventory, NamedScreenHandlerFactory, Nameable {
/*     */   private ContainerLock lock;
/*     */   
/*     */   protected LockableContainerBlockEntity(BlockEntityType<?> blockEntityType, BlockPos blockPos, BlockState blockState) {
/*  33 */     super(blockEntityType, blockPos, blockState); this.lock = ContainerLock.EMPTY;
/*     */   }
/*     */   @Nullable
/*     */   private Text customName;
/*     */   protected void readData(ReadView view) {
/*  38 */     super.readData(view);
/*  39 */     this.lock = ContainerLock.read(view);
/*  40 */     this.customName = tryParseCustomName(view, "CustomName");
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/*  45 */     super.writeData(view);
/*  46 */     this.lock.write(view);
/*  47 */     view.putNullable("CustomName", TextCodecs.CODEC, this.customName);
/*     */   }
/*     */ 
/*     */   
/*     */   public Text getName() {
/*  52 */     return (this.customName != null) ? this.customName : getContainerName();
/*     */   }
/*     */ 
/*     */   
/*     */   public Text getDisplayName() {
/*  57 */     return getName();
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Text getCustomName() {
/*  63 */     return this.customName;
/*     */   }
/*     */   
/*     */   protected abstract Text getContainerName();
/*     */   
/*     */   public boolean checkUnlocked(PlayerEntity player) {
/*  69 */     return checkUnlocked(player, this.lock, getDisplayName());
/*     */   }
/*     */   
/*     */   public static boolean checkUnlocked(PlayerEntity player, ContainerLock lock, Text containerName) {
/*  73 */     if (player.isSpectator() || lock.canOpen(player.getMainHandStack()))
/*     */     {
/*     */ 
/*     */ 
/*     */       
/*  78 */       return true; } 
/*     */     player.sendMessage((Text)Text.translatable("container.isLocked", new Object[] { containerName }), true);
/*     */     player.playSoundToPlayer(SoundEvents.BLOCK_CHEST_LOCKED, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */     return false;
/*     */   }
/*     */   protected abstract DefaultedList<ItemStack> getHeldStacks();
/*     */   
/*     */   protected abstract void setHeldStacks(DefaultedList<ItemStack> paramDefaultedList);
/*     */   
/*     */   public boolean isEmpty() {
/*  88 */     for (ItemStack itemStack : getHeldStacks()) {
/*  89 */       if (!itemStack.isEmpty()) {
/*  90 */         return false;
/*     */       }
/*     */     } 
/*     */     
/*  94 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getStack(int slot) {
/*  99 */     return (ItemStack)getHeldStacks().get(slot);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot, int amount) {
/* 104 */     ItemStack itemStack = Inventories.splitStack((List)getHeldStacks(), slot, amount);
/* 105 */     if (!itemStack.isEmpty()) {
/* 106 */       markDirty();
/*     */     }
/*     */     
/* 109 */     return itemStack;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot) {
/* 114 */     return Inventories.removeStack((List)getHeldStacks(), slot);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStack(int slot, ItemStack stack) {
/* 119 */     getHeldStacks().set(slot, stack);
/* 120 */     stack.capCount(getMaxCount(stack));
/* 121 */     markDirty();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canPlayerUse(PlayerEntity player) {
/* 126 */     return Inventory.canPlayerUse(this, player);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 131 */     getHeldStacks().clear();
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public ScreenHandler createMenu(int i, PlayerInventory playerInventory, PlayerEntity playerEntity) {
/* 137 */     return checkUnlocked(playerEntity) ? createScreenHandler(i, playerInventory) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected abstract ScreenHandler createScreenHandler(int paramInt, PlayerInventory paramPlayerInventory);
/*     */   
/*     */   protected void readComponents(ComponentsAccess components) {
/* 144 */     super.readComponents(components);
/* 145 */     this.customName = (Text)components.get(DataComponentTypes.CUSTOM_NAME);
/* 146 */     this.lock = (ContainerLock)components.getOrDefault(DataComponentTypes.LOCK, ContainerLock.EMPTY);
/* 147 */     ((ContainerComponent)components.getOrDefault(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)).copyTo(getHeldStacks());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addComponents(ComponentMap.Builder builder) {
/* 152 */     super.addComponents(builder);
/* 153 */     builder.add(DataComponentTypes.CUSTOM_NAME, this.customName);
/* 154 */     if (!this.lock.equals(ContainerLock.EMPTY)) {
/* 155 */       builder.add(DataComponentTypes.LOCK, this.lock);
/*     */     }
/*     */     
/* 158 */     builder.add(DataComponentTypes.CONTAINER, ContainerComponent.fromStacks((List)getHeldStacks()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeFromCopiedStackData(WriteView view) {
/* 163 */     view.remove("CustomName");
/* 164 */     view.remove("lock");
/* 165 */     view.remove("Items");
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\LockableContainerBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */