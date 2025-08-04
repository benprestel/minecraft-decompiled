/*     */ package net.minecraft.entity.vehicle;
/*     */ 
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.StackReference;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.ItemScatterer;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class StorageMinecartEntity extends AbstractMinecartEntity implements VehicleInventory {
/*     */   private DefaultedList<ItemStack> inventory;
/*     */   @Nullable
/*     */   private RegistryKey<LootTable> lootTable;
/*     */   private long lootTableSeed;
/*     */   
/*     */   protected StorageMinecartEntity(EntityType<?> entityType, World world) {
/*  31 */     super(entityType, world); this.inventory = DefaultedList.ofSize(36, ItemStack.EMPTY);
/*     */   }
/*     */ 
/*     */   
/*     */   public void killAndDropSelf(ServerWorld world, DamageSource damageSource) {
/*  36 */     super.killAndDropSelf(world, damageSource);
/*  37 */     onBroken(damageSource, world, this);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getStack(int slot) {
/*  42 */     return getInventoryStack(slot);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot, int amount) {
/*  47 */     return removeInventoryStack(slot, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot) {
/*  52 */     return removeInventoryStack(slot);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStack(int slot, ItemStack stack) {
/*  57 */     setInventoryStack(slot, stack);
/*     */   }
/*     */ 
/*     */   
/*     */   public StackReference getStackReference(int mappedIndex) {
/*  62 */     return getInventoryStackReference(mappedIndex);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void markDirty() {}
/*     */ 
/*     */   
/*     */   public boolean canPlayerUse(PlayerEntity player) {
/*  71 */     return canPlayerAccess(player);
/*     */   }
/*     */ 
/*     */   
/*     */   public void remove(Entity.RemovalReason reason) {
/*  76 */     if (!(getWorld()).isClient && reason.shouldDestroy()) {
/*  77 */       ItemScatterer.spawn(getWorld(), this, this);
/*     */     }
/*     */     
/*  80 */     super.remove(reason);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  85 */     super.writeCustomData(view);
/*  86 */     writeInventoryToData(view);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  91 */     super.readCustomData(view);
/*  92 */     readInventoryFromData(view);
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interact(PlayerEntity player, Hand hand) {
/*  97 */     return open(player);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Vec3d applySlowdown(Vec3d velocity) {
/* 102 */     float f = 0.98F;
/* 103 */     if (this.lootTable == null) {
/* 104 */       int i = 15 - ScreenHandler.calculateComparatorOutput(this);
/* 105 */       f += i * 0.001F;
/*     */     } 
/*     */     
/* 108 */     if (isTouchingWater()) {
/* 109 */       f *= 0.95F;
/*     */     }
/*     */     
/* 112 */     return velocity.multiply(f, 0.0D, f);
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 117 */     clearInventory();
/*     */   }
/*     */   
/*     */   public void setLootTable(RegistryKey<LootTable> lootTable, long lootSeed) {
/* 121 */     this.lootTable = lootTable;
/* 122 */     this.lootTableSeed = lootSeed;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public ScreenHandler createMenu(int i, PlayerInventory playerInventory, PlayerEntity playerEntity) {
/* 128 */     if (this.lootTable == null || !playerEntity.isSpectator()) {
/*     */ 
/*     */       
/* 131 */       generateInventoryLoot(playerInventory.player);
/* 132 */       return getScreenHandler(i, playerInventory);
/*     */     } 
/*     */     return null;
/*     */   }
/*     */   
/*     */   protected abstract ScreenHandler getScreenHandler(int paramInt, PlayerInventory paramPlayerInventory);
/*     */   
/*     */   @Nullable
/*     */   public RegistryKey<LootTable> getLootTable() {
/* 141 */     return this.lootTable;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLootTable(@Nullable RegistryKey<LootTable> lootTable) {
/* 146 */     this.lootTable = lootTable;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getLootTableSeed() {
/* 151 */     return this.lootTableSeed;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLootTableSeed(long lootTableSeed) {
/* 156 */     this.lootTableSeed = lootTableSeed;
/*     */   }
/*     */ 
/*     */   
/*     */   public DefaultedList<ItemStack> getInventory() {
/* 161 */     return this.inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   public void resetInventory() {
/* 166 */     this.inventory = DefaultedList.ofSize(size(), ItemStack.EMPTY);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\StorageMinecartEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */