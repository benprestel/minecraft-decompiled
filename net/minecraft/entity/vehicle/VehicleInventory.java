/*     */ package net.minecraft.entity.vehicle;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.mob.PiglinBrain;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.Inventories;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.StackReference;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootContextTypes;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.ItemScatterer;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public interface VehicleInventory extends Inventory, NamedScreenHandlerFactory {
/*     */   Vec3d getPos();
/*     */   
/*     */   Box getBoundingBox();
/*     */   
/*     */   @Nullable
/*     */   RegistryKey<LootTable> getLootTable();
/*     */   
/*     */   void setLootTable(@Nullable RegistryKey<LootTable> paramRegistryKey);
/*     */   
/*     */   long getLootTableSeed();
/*     */   
/*     */   void setLootTableSeed(long paramLong);
/*     */   
/*     */   DefaultedList<ItemStack> getInventory();
/*     */   
/*     */   void resetInventory();
/*     */   
/*     */   World getWorld();
/*     */   
/*     */   boolean isRemoved();
/*     */   
/*     */   default boolean isEmpty() {
/*  57 */     return isInventoryEmpty();
/*     */   }
/*     */   
/*     */   default void writeInventoryToData(WriteView view) {
/*  61 */     if (getLootTable() != null) {
/*  62 */       view.putString("LootTable", getLootTable().getValue().toString());
/*  63 */       if (getLootTableSeed() != 0L) {
/*  64 */         view.putLong("LootTableSeed", getLootTableSeed());
/*     */       }
/*     */     } else {
/*  67 */       Inventories.writeData(view, getInventory());
/*     */     } 
/*     */   }
/*     */   
/*     */   default void readInventoryFromData(ReadView view) {
/*  72 */     resetInventory();
/*  73 */     RegistryKey<LootTable> registryKey = view.read("LootTable", LootTable.TABLE_KEY).orElse(null);
/*  74 */     setLootTable(registryKey);
/*  75 */     setLootTableSeed(view.getLong("LootTableSeed", 0L));
/*  76 */     if (registryKey == null) {
/*  77 */       Inventories.readData(view, getInventory());
/*     */     }
/*     */   }
/*     */   
/*     */   default void onBroken(DamageSource source, ServerWorld world, Entity vehicle) {
/*  82 */     if (!world.getGameRules().getBoolean(GameRules.DO_ENTITY_DROPS))
/*  83 */       return;  ItemScatterer.spawn((World)world, vehicle, this);
/*  84 */     Entity entity = source.getSource();
/*  85 */     if (entity != null && entity.getType() == EntityType.PLAYER) {
/*  86 */       PiglinBrain.onGuardedBlockInteracted(world, (PlayerEntity)entity, true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   default ActionResult open(PlayerEntity player) {
/*  92 */     player.openHandledScreen(this);
/*  93 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */   
/*     */   default void generateInventoryLoot(@Nullable PlayerEntity player) {
/*  97 */     MinecraftServer minecraftServer = getWorld().getServer();
/*  98 */     if (getLootTable() != null && minecraftServer != null) {
/*  99 */       LootTable lootTable = minecraftServer.getReloadableRegistries().getLootTable(getLootTable());
/* 100 */       if (player != null) {
/* 101 */         Criteria.PLAYER_GENERATES_CONTAINER_LOOT.trigger((ServerPlayerEntity)player, getLootTable());
/*     */       }
/*     */       
/* 104 */       setLootTable((RegistryKey<LootTable>)null);
/* 105 */       LootWorldContext.Builder builder = (new LootWorldContext.Builder((ServerWorld)getWorld())).add(LootContextParameters.ORIGIN, getPos());
/* 106 */       if (player != null) {
/* 107 */         builder.luck(player.getLuck()).add(LootContextParameters.THIS_ENTITY, player);
/*     */       }
/*     */       
/* 110 */       lootTable.supplyInventory(this, builder.build(LootContextTypes.CHEST), getLootTableSeed());
/*     */     } 
/*     */   }
/*     */   
/*     */   default void clearInventory() {
/* 115 */     generateInventoryLoot((PlayerEntity)null);
/* 116 */     getInventory().clear();
/*     */   }
/*     */   
/*     */   default boolean isInventoryEmpty() {
/* 120 */     for (ItemStack itemStack : getInventory()) {
/* 121 */       if (!itemStack.isEmpty()) {
/* 122 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 126 */     return true;
/*     */   }
/*     */   
/*     */   default ItemStack removeInventoryStack(int slot) {
/* 130 */     generateInventoryLoot((PlayerEntity)null);
/* 131 */     ItemStack itemStack = (ItemStack)getInventory().get(slot);
/* 132 */     if (itemStack.isEmpty()) {
/* 133 */       return ItemStack.EMPTY;
/*     */     }
/* 135 */     getInventory().set(slot, ItemStack.EMPTY);
/* 136 */     return itemStack;
/*     */   }
/*     */ 
/*     */   
/*     */   default ItemStack getInventoryStack(int slot) {
/* 141 */     generateInventoryLoot((PlayerEntity)null);
/* 142 */     return (ItemStack)getInventory().get(slot);
/*     */   }
/*     */   
/*     */   default ItemStack removeInventoryStack(int slot, int amount) {
/* 146 */     generateInventoryLoot((PlayerEntity)null);
/* 147 */     return Inventories.splitStack((List)getInventory(), slot, amount);
/*     */   }
/*     */   
/*     */   default void setInventoryStack(int slot, ItemStack stack) {
/* 151 */     generateInventoryLoot((PlayerEntity)null);
/* 152 */     getInventory().set(slot, stack);
/* 153 */     stack.capCount(getMaxCount(stack));
/*     */   }
/*     */   
/*     */   default StackReference getInventoryStackReference(int slot) {
/* 157 */     if (slot >= 0 && slot < size()) return new StackReference(this, slot)
/*     */         {
/*     */           public ItemStack get() {
/* 160 */             return this.field_38210.getInventoryStack(this.field_38209);
/*     */           }
/*     */ 
/*     */           
/*     */           public boolean set(ItemStack stack) {
/* 165 */             this.field_38210.setInventoryStack(this.field_38209, stack);
/* 166 */             return true; }
/*     */         }; 
/* 168 */     return StackReference.EMPTY;
/*     */   }
/*     */   
/*     */   default boolean canPlayerAccess(PlayerEntity player) {
/* 172 */     return (!isRemoved() && player.canInteractWithEntityIn(getBoundingBox(), 4.0D));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\VehicleInventory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */