/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.ContainerLootComponent;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.LootableInventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class LootableContainerBlockEntity extends LockableContainerBlockEntity implements LootableInventory {
/*     */   @Nullable
/*     */   protected RegistryKey<LootTable> lootTable;
/*     */   protected long lootTableSeed;
/*     */   
/*     */   protected LootableContainerBlockEntity(BlockEntityType<?> blockEntityType, BlockPos blockPos, BlockState blockState) {
/*  25 */     super(blockEntityType, blockPos, blockState); this.lootTableSeed = 0L;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public RegistryKey<LootTable> getLootTable() {
/*  31 */     return this.lootTable;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLootTable(@Nullable RegistryKey<LootTable> lootTable) {
/*  36 */     this.lootTable = lootTable;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getLootTableSeed() {
/*  41 */     return this.lootTableSeed;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLootTableSeed(long lootTableSeed) {
/*  46 */     this.lootTableSeed = lootTableSeed;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/*  51 */     generateLoot(null);
/*  52 */     return super.isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getStack(int slot) {
/*  57 */     generateLoot(null);
/*  58 */     return super.getStack(slot);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot, int amount) {
/*  63 */     generateLoot(null);
/*  64 */     return super.removeStack(slot, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot) {
/*  69 */     generateLoot(null);
/*  70 */     return super.removeStack(slot);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStack(int slot, ItemStack stack) {
/*  75 */     generateLoot(null);
/*  76 */     super.setStack(slot, stack);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean checkUnlocked(PlayerEntity player) {
/*  81 */     return (super.checkUnlocked(player) && (this.lootTable == null || !player.isSpectator()));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public ScreenHandler createMenu(int i, PlayerInventory playerInventory, PlayerEntity playerEntity) {
/*  87 */     if (checkUnlocked(playerEntity)) {
/*  88 */       generateLoot(playerInventory.player);
/*  89 */       return createScreenHandler(i, playerInventory);
/*     */     } 
/*  91 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void readComponents(ComponentsAccess components) {
/*  97 */     super.readComponents(components);
/*  98 */     ContainerLootComponent containerLootComponent = (ContainerLootComponent)components.get(DataComponentTypes.CONTAINER_LOOT);
/*  99 */     if (containerLootComponent != null) {
/* 100 */       this.lootTable = containerLootComponent.lootTable();
/* 101 */       this.lootTableSeed = containerLootComponent.seed();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addComponents(ComponentMap.Builder builder) {
/* 107 */     super.addComponents(builder);
/* 108 */     if (this.lootTable != null) {
/* 109 */       builder.add(DataComponentTypes.CONTAINER_LOOT, new ContainerLootComponent(this.lootTable, this.lootTableSeed));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeFromCopiedStackData(WriteView view) {
/* 115 */     super.removeFromCopiedStackData(view);
/* 116 */     view.remove("LootTable");
/* 117 */     view.remove("LootTableSeed");
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\LootableContainerBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */