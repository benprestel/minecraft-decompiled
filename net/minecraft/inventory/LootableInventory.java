/*     */ package net.minecraft.inventory;
/*     */ 
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootContextTypes;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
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
/*     */ 
/*     */ 
/*     */ public interface LootableInventory
/*     */   extends Inventory
/*     */ {
/*     */   public static final String LOOT_TABLE_KEY = "LootTable";
/*     */   public static final String LOOT_TABLE_SEED_KEY = "LootTableSeed";
/*     */   
/*     */   @Nullable
/*     */   RegistryKey<LootTable> getLootTable();
/*     */   
/*     */   void setLootTable(@Nullable RegistryKey<LootTable> paramRegistryKey);
/*     */   
/*     */   default void setLootTable(RegistryKey<LootTable> lootTableId, long lootTableSeed) {
/*  45 */     setLootTable(lootTableId);
/*  46 */     setLootTableSeed(lootTableSeed);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   long getLootTableSeed();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   void setLootTableSeed(long paramLong);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   BlockPos getPos();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   World getWorld();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static void setLootTable(BlockView world, Random random, BlockPos pos, RegistryKey<LootTable> lootTableId) {
/*  84 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof LootableInventory) { LootableInventory lootableInventory = (LootableInventory)blockEntity;
/*  85 */       lootableInventory.setLootTable(lootTableId, random.nextLong()); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default boolean readLootTable(ReadView view) {
/*  97 */     RegistryKey<LootTable> registryKey = view.read("LootTable", LootTable.TABLE_KEY).orElse(null);
/*  98 */     setLootTable(registryKey);
/*  99 */     setLootTableSeed(view.getLong("LootTableSeed", 0L));
/* 100 */     return (registryKey != null);
/*     */   }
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
/*     */   default boolean writeLootTable(WriteView view) {
/* 114 */     RegistryKey<LootTable> registryKey = getLootTable();
/* 115 */     if (registryKey == null) {
/* 116 */       return false;
/*     */     }
/* 118 */     view.put("LootTable", LootTable.TABLE_KEY, registryKey);
/* 119 */     long l = getLootTableSeed();
/* 120 */     if (l != 0L) {
/* 121 */       view.putLong("LootTableSeed", l);
/*     */     }
/*     */     
/* 124 */     return true;
/*     */   }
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
/*     */   default void generateLoot(@Nullable PlayerEntity player) {
/* 139 */     World world = getWorld();
/* 140 */     BlockPos blockPos = getPos();
/* 141 */     RegistryKey<LootTable> registryKey = getLootTable();
/* 142 */     if (registryKey != null && world != null && world.getServer() != null) {
/* 143 */       LootTable lootTable = world.getServer().getReloadableRegistries().getLootTable(registryKey);
/* 144 */       if (player instanceof ServerPlayerEntity) {
/* 145 */         Criteria.PLAYER_GENERATES_CONTAINER_LOOT.trigger((ServerPlayerEntity)player, registryKey);
/*     */       }
/*     */       
/* 148 */       setLootTable(null);
/* 149 */       LootWorldContext.Builder builder = (new LootWorldContext.Builder((ServerWorld)world)).add(LootContextParameters.ORIGIN, Vec3d.ofCenter((Vec3i)blockPos));
/* 150 */       if (player != null) {
/* 151 */         builder.luck(player.getLuck()).add(LootContextParameters.THIS_ENTITY, player);
/*     */       }
/*     */       
/* 154 */       lootTable.supplyInventory(this, builder.build(LootContextTypes.CHEST), getLootTableSeed());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\inventory\LootableInventory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */