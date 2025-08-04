/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.VaultBlock;
/*     */ import net.minecraft.block.enums.VaultState;
/*     */ import net.minecraft.block.vault.VaultConfig;
/*     */ import net.minecraft.block.vault.VaultServerData;
/*     */ import net.minecraft.block.vault.VaultSharedData;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootContextTypes;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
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
/*     */ public final class Server
/*     */ {
/*     */   private static final int UNLOCK_TIME = 14;
/*     */   private static final int DISPLAY_UPDATE_INTERVAL = 20;
/*     */   private static final int FAILED_UNLOCK_COOLDOWN = 15;
/*     */   
/*     */   public static void tick(ServerWorld world, BlockPos pos, BlockState state, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData) {
/* 217 */     VaultState vaultState = (VaultState)state.get(VaultBlock.VAULT_STATE);
/* 218 */     if (shouldUpdateDisplayItem(world.getTime(), vaultState)) {
/* 219 */       updateDisplayItem(world, vaultState, config, sharedData, pos);
/*     */     }
/*     */     
/* 222 */     BlockState blockState = state;
/* 223 */     if (world.getTime() >= serverData.getStateUpdatingResumeTime()) {
/* 224 */       blockState = (BlockState)blockState.with(VaultBlock.VAULT_STATE, (Comparable)vaultState.update(world, pos, config, serverData, sharedData));
/* 225 */       if (state != blockState) {
/* 226 */         changeVaultState(world, pos, state, blockState, config, sharedData);
/*     */       }
/*     */     } 
/*     */     
/* 230 */     if (serverData.dirty || sharedData.dirty) {
/* 231 */       VaultBlockEntity.method_56732((World)world, pos, state);
/* 232 */       if (sharedData.dirty) {
/* 233 */         world.updateListeners(pos, state, blockState, 2);
/*     */       }
/*     */       
/* 236 */       serverData.dirty = false;
/* 237 */       sharedData.dirty = false;
/*     */     } 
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
/*     */   public static void tryUnlock(ServerWorld world, BlockPos pos, BlockState state, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData, PlayerEntity player, ItemStack stack) {
/* 251 */     VaultState vaultState = (VaultState)state.get(VaultBlock.VAULT_STATE);
/* 252 */     if (!canBeUnlocked(config, vaultState))
/* 253 */       return;  if (!isValidKey(config, stack)) {
/* 254 */       playFailedUnlockSound(world, serverData, pos, SoundEvents.BLOCK_VAULT_INSERT_ITEM_FAIL); return;
/* 255 */     }  if (serverData.hasRewardedPlayer(player)) {
/* 256 */       playFailedUnlockSound(world, serverData, pos, SoundEvents.BLOCK_VAULT_REJECT_REWARDED_PLAYER); return;
/*     */     } 
/* 258 */     List<ItemStack> list = generateLoot(world, config, pos, player, stack);
/* 259 */     if (list.isEmpty())
/* 260 */       return;  player.incrementStat(Stats.USED.getOrCreateStat(stack.getItem()));
/* 261 */     stack.decrementUnlessCreative(config.keyItem().getCount(), (LivingEntity)player);
/* 262 */     unlock(world, state, pos, config, serverData, sharedData, list);
/* 263 */     serverData.markPlayerAsRewarded(player);
/* 264 */     sharedData.updateConnectedPlayers(world, pos, serverData, config, config.deactivationRange());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static void changeVaultState(ServerWorld world, BlockPos pos, BlockState oldState, BlockState newState, VaultConfig config, VaultSharedData sharedData) {
/* 271 */     VaultState vaultState = (VaultState)oldState.get(VaultBlock.VAULT_STATE);
/* 272 */     VaultState vaultState2 = (VaultState)newState.get(VaultBlock.VAULT_STATE);
/* 273 */     world.setBlockState(pos, newState, 3);
/* 274 */     vaultState.onStateChange(world, pos, vaultState2, config, sharedData, ((Boolean)newState.get((Property)VaultBlock.OMINOUS)).booleanValue());
/*     */   }
/*     */   
/*     */   static void updateDisplayItem(ServerWorld world, VaultState state, VaultConfig config, VaultSharedData sharedData, BlockPos pos) {
/* 278 */     if (!canBeUnlocked(config, state)) {
/* 279 */       sharedData.setDisplayItem(ItemStack.EMPTY); return;
/*     */     } 
/* 281 */     ItemStack itemStack = generateDisplayItem(world, pos, config.overrideLootTableToDisplay().orElse(config.lootTable()));
/* 282 */     sharedData.setDisplayItem(itemStack);
/*     */   }
/*     */ 
/*     */   
/*     */   private static ItemStack generateDisplayItem(ServerWorld world, BlockPos pos, RegistryKey<LootTable> lootTable) {
/* 287 */     LootTable lootTable2 = world.getServer().getReloadableRegistries().getLootTable(lootTable);
/* 288 */     LootWorldContext lootWorldContext = (new LootWorldContext.Builder(world)).add(LootContextParameters.ORIGIN, Vec3d.ofCenter((Vec3i)pos)).build(LootContextTypes.VAULT);
/* 289 */     ObjectArrayList objectArrayList = lootTable2.generateLoot(lootWorldContext, world.getRandom());
/* 290 */     return objectArrayList.isEmpty() ? ItemStack.EMPTY : (ItemStack)Util.getRandom((List)objectArrayList, world.getRandom());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void unlock(ServerWorld world, BlockState state, BlockPos pos, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData, List<ItemStack> itemsToEject) {
/* 296 */     serverData.setItemsToEject(itemsToEject);
/* 297 */     sharedData.setDisplayItem(serverData.getItemToDisplay());
/* 298 */     serverData.setStateUpdatingResumeTime(world.getTime() + 14L);
/* 299 */     changeVaultState(world, pos, state, (BlockState)state.with(VaultBlock.VAULT_STATE, (Comparable)VaultState.UNLOCKING), config, sharedData);
/*     */   }
/*     */   
/*     */   private static List<ItemStack> generateLoot(ServerWorld world, VaultConfig config, BlockPos pos, PlayerEntity player, ItemStack key) {
/* 303 */     LootTable lootTable = world.getServer().getReloadableRegistries().getLootTable(config.lootTable());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 309 */     LootWorldContext lootWorldContext = (new LootWorldContext.Builder(world)).add(LootContextParameters.ORIGIN, Vec3d.ofCenter((Vec3i)pos)).luck(player.getLuck()).add(LootContextParameters.THIS_ENTITY, player).add(LootContextParameters.TOOL, key).build(LootContextTypes.VAULT);
/* 310 */     return (List<ItemStack>)lootTable.generateLoot(lootWorldContext);
/*     */   }
/*     */   
/*     */   private static boolean canBeUnlocked(VaultConfig config, VaultState state) {
/* 314 */     return (!config.keyItem().isEmpty() && state != VaultState.INACTIVE);
/*     */   }
/*     */   
/*     */   private static boolean isValidKey(VaultConfig config, ItemStack stack) {
/* 318 */     return (ItemStack.areItemsAndComponentsEqual(stack, config.keyItem()) && stack.getCount() >= config.keyItem().getCount());
/*     */   }
/*     */   
/*     */   private static boolean shouldUpdateDisplayItem(long time, VaultState state) {
/* 322 */     return (time % 20L == 0L && state == VaultState.ACTIVE);
/*     */   }
/*     */   
/*     */   private static void playFailedUnlockSound(ServerWorld world, VaultServerData serverData, BlockPos pos, SoundEvent sound) {
/* 326 */     if (world.getTime() >= serverData.getLastFailedUnlockTime() + 15L) {
/* 327 */       world.playSound(null, pos, sound, SoundCategory.BLOCKS);
/* 328 */       serverData.setLastFailedUnlockTime(world.getTime());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\VaultBlockEntity$Server.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */