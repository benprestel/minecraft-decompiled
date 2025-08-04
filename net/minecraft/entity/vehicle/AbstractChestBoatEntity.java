/*     */ package net.minecraft.entity.vehicle;
/*     */ 
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.RideableInventory;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.mob.PiglinBrain;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.StackReference;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.screen.GenericContainerScreenHandler;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.ItemScatterer;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class AbstractChestBoatEntity
/*     */   extends AbstractBoatEntity
/*     */   implements RideableInventory, VehicleInventory {
/*     */   private static final int INVENTORY_SIZE = 27;
/*     */   private DefaultedList<ItemStack> inventory;
/*     */   
/*     */   public AbstractChestBoatEntity(EntityType<? extends AbstractChestBoatEntity> entityType, World world, Supplier<Item> supplier) {
/*  37 */     super((EntityType)entityType, world, supplier); this.inventory = DefaultedList.ofSize(27, ItemStack.EMPTY);
/*     */   }
/*     */   @Nullable
/*     */   private RegistryKey<LootTable> lootTable; private long lootTableSeed;
/*     */   protected float getPassengerHorizontalOffset() {
/*  42 */     return 0.15F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getMaxPassengers() {
/*  47 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  52 */     super.writeCustomData(view);
/*  53 */     writeInventoryToData(view);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  58 */     super.readCustomData(view);
/*  59 */     readInventoryFromData(view);
/*     */   }
/*     */ 
/*     */   
/*     */   public void killAndDropSelf(ServerWorld world, DamageSource damageSource) {
/*  64 */     killAndDropItem(world, asItem());
/*  65 */     onBroken(damageSource, world, this);
/*     */   }
/*     */ 
/*     */   
/*     */   public void remove(Entity.RemovalReason reason) {
/*  70 */     if (!(getWorld()).isClient && reason.shouldDestroy()) {
/*  71 */       ItemScatterer.spawn(getWorld(), this, this);
/*     */     }
/*     */     
/*  74 */     super.remove(reason);
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interact(PlayerEntity player, Hand hand) {
/*  79 */     ActionResult actionResult = super.interact(player, hand);
/*  80 */     if (actionResult != ActionResult.PASS)
/*  81 */       return actionResult; 
/*  82 */     if (!canAddPassenger((Entity)player) || player.shouldCancelInteraction()) {
/*     */ 
/*     */       
/*  85 */       ActionResult actionResult2 = open(player);
/*  86 */       if (actionResult2.isAccepted()) { World world = player.getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  87 */           emitGameEvent((RegistryEntry)GameEvent.CONTAINER_OPEN, (Entity)player);
/*  88 */           PiglinBrain.onGuardedBlockInteracted(serverWorld, player, true); }
/*     */          }
/*     */       
/*  91 */       return actionResult2;
/*     */     } 
/*     */     return (ActionResult)ActionResult.PASS;
/*     */   }
/*     */   
/*     */   public void openInventory(PlayerEntity player) {
/*  97 */     player.openHandledScreen(this);
/*  98 */     World world = player.getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  99 */       emitGameEvent((RegistryEntry)GameEvent.CONTAINER_OPEN, (Entity)player);
/* 100 */       PiglinBrain.onGuardedBlockInteracted(serverWorld, player, true); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 106 */     clearInventory();
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/* 111 */     return 27;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getStack(int slot) {
/* 116 */     return getInventoryStack(slot);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot, int amount) {
/* 121 */     return removeInventoryStack(slot, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot) {
/* 126 */     return removeInventoryStack(slot);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStack(int slot, ItemStack stack) {
/* 131 */     setInventoryStack(slot, stack);
/*     */   }
/*     */ 
/*     */   
/*     */   public StackReference getStackReference(int mappedIndex) {
/* 136 */     return getInventoryStackReference(mappedIndex);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void markDirty() {}
/*     */ 
/*     */   
/*     */   public boolean canPlayerUse(PlayerEntity player) {
/* 145 */     return canPlayerAccess(player);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public ScreenHandler createMenu(int i, PlayerInventory playerInventory, PlayerEntity playerEntity) {
/* 151 */     if (this.lootTable == null || !playerEntity.isSpectator()) {
/*     */ 
/*     */       
/* 154 */       generateLoot(playerInventory.player);
/* 155 */       return (ScreenHandler)GenericContainerScreenHandler.createGeneric9x3(i, playerInventory, this);
/*     */     } 
/*     */     return null;
/*     */   }
/*     */   public void generateLoot(@Nullable PlayerEntity player) {
/* 160 */     generateInventoryLoot(player);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public RegistryKey<LootTable> getLootTable() {
/* 166 */     return this.lootTable;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLootTable(@Nullable RegistryKey<LootTable> lootTable) {
/* 171 */     this.lootTable = lootTable;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getLootTableSeed() {
/* 176 */     return this.lootTableSeed;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLootTableSeed(long lootTableSeed) {
/* 181 */     this.lootTableSeed = lootTableSeed;
/*     */   }
/*     */ 
/*     */   
/*     */   public DefaultedList<ItemStack> getInventory() {
/* 186 */     return this.inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   public void resetInventory() {
/* 191 */     this.inventory = DefaultedList.ofSize(size(), ItemStack.EMPTY);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClose(PlayerEntity player) {
/* 196 */     getWorld().emitGameEvent((RegistryEntry)GameEvent.CONTAINER_CLOSE, getPos(), GameEvent.Emitter.of((Entity)player));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\AbstractChestBoatEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */