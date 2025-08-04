/*     */ package net.minecraft.block.enums;
/*     */ import net.minecraft.block.dispenser.ItemDispenserBehavior;
/*     */ import net.minecraft.block.entity.VaultBlockEntity;
/*     */ import net.minecraft.block.vault.VaultConfig;
/*     */ import net.minecraft.block.vault.VaultServerData;
/*     */ import net.minecraft.block.vault.VaultSharedData;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ public enum VaultState implements StringIdentifiable {
/*     */   INACTIVE("inactive", Light.HALF_LIT) {
/*     */     protected void onChangedTo(ServerWorld world, BlockPos pos, VaultConfig config, VaultSharedData sharedData, boolean ominous) {
/*  22 */       sharedData.setDisplayItem(ItemStack.EMPTY);
/*  23 */       world.syncWorldEvent(3016, pos, ominous ? 1 : 0);
/*     */     }
/*     */   },
/*     */   ACTIVE("active", Light.LIT)
/*     */   {
/*     */     protected void onChangedTo(ServerWorld world, BlockPos pos, VaultConfig config, VaultSharedData sharedData, boolean ominous) {
/*  29 */       if (!sharedData.hasDisplayItem()) {
/*  30 */         VaultBlockEntity.Server.updateDisplayItem(world, this, config, sharedData, pos);
/*     */       }
/*     */       
/*  33 */       world.syncWorldEvent(3015, pos, ominous ? 1 : 0);
/*     */     }
/*     */   },
/*     */   UNLOCKING("unlocking", Light.LIT)
/*     */   {
/*     */     protected void onChangedTo(ServerWorld world, BlockPos pos, VaultConfig config, VaultSharedData sharedData, boolean ominous) {
/*  39 */       world.playSound(null, pos, SoundEvents.BLOCK_VAULT_INSERT_ITEM, SoundCategory.BLOCKS);
/*     */     }
/*     */   },
/*     */   EJECTING("ejecting", Light.LIT)
/*     */   {
/*     */     protected void onChangedTo(ServerWorld world, BlockPos pos, VaultConfig config, VaultSharedData sharedData, boolean ominous) {
/*  45 */       world.playSound(null, pos, SoundEvents.BLOCK_VAULT_OPEN_SHUTTER, SoundCategory.BLOCKS);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void onChangedFrom(ServerWorld world, BlockPos pos, VaultConfig config, VaultSharedData sharedData) {
/*  50 */       world.playSound(null, pos, SoundEvents.BLOCK_VAULT_CLOSE_SHUTTER, SoundCategory.BLOCKS);
/*     */     }
/*     */   };
/*     */   
/*     */   private static final int field_48903 = 20;
/*     */   private static final int field_48904 = 20;
/*     */   private static final int field_48905 = 20;
/*     */   private static final int field_48906 = 20;
/*     */   private final String id;
/*     */   private final Light light;
/*     */   
/*     */   VaultState(String id, Light light) {
/*  62 */     this.id = id;
/*  63 */     this.light = light;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/*  68 */     return this.id;
/*     */   }
/*     */   
/*     */   public int getLuminance() {
/*  72 */     return this.light.luminance;
/*     */   }
/*     */   
/*     */   public VaultState update(ServerWorld world, BlockPos pos, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData) {
/*  76 */     switch (ordinal()) { default: throw new MatchException(null, null);
/*     */       case 0: 
/*     */       case 1: 
/*     */       case 2:
/*  80 */         serverData.setStateUpdatingResumeTime(world.getTime() + 20L);
/*     */       
/*     */       case 3:
/*     */         break; }
/*     */     
/*  85 */     serverData.finishEjecting();
/*     */ 
/*     */     
/*  88 */     float f = serverData.getEjectSoundPitchModifier();
/*  89 */     ejectItem(world, pos, serverData.getItemToEject(), f);
/*  90 */     sharedData.setDisplayItem(serverData.getItemToDisplay());
/*  91 */     boolean bl = serverData.getItemsToEject().isEmpty();
/*  92 */     int i = bl ? 20 : 20;
/*  93 */     serverData.setStateUpdatingResumeTime(world.getTime() + i);
/*  94 */     return serverData.getItemsToEject().isEmpty() ? updateActiveState(world, pos, config, serverData, sharedData, config.deactivationRange()) : EJECTING;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static VaultState updateActiveState(ServerWorld world, BlockPos pos, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData, double radius) {
/* 103 */     sharedData.updateConnectedPlayers(world, pos, serverData, config, radius);
/* 104 */     serverData.setStateUpdatingResumeTime(world.getTime() + 20L);
/* 105 */     return sharedData.hasConnectedPlayers() ? ACTIVE : INACTIVE;
/*     */   }
/*     */   
/*     */   public void onStateChange(ServerWorld world, BlockPos pos, VaultState newState, VaultConfig config, VaultSharedData sharedData, boolean ominous) {
/* 109 */     onChangedFrom(world, pos, config, sharedData);
/* 110 */     newState.onChangedTo(world, pos, config, sharedData, ominous);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onChangedTo(ServerWorld world, BlockPos pos, VaultConfig config, VaultSharedData sharedData, boolean ominous) {}
/*     */ 
/*     */   
/*     */   protected void onChangedFrom(ServerWorld world, BlockPos pos, VaultConfig config, VaultSharedData sharedData) {}
/*     */   
/*     */   private void ejectItem(ServerWorld world, BlockPos pos, ItemStack stack, float pitchModifier) {
/* 120 */     ItemDispenserBehavior.spawnItem((World)world, stack, 2, Direction.UP, (Position)Vec3d.ofBottomCenter((Vec3i)pos).offset(Direction.UP, 1.2D));
/* 121 */     world.syncWorldEvent(3017, pos, 0);
/* 122 */     world.playSound(null, pos, SoundEvents.BLOCK_VAULT_EJECT_ITEM, SoundCategory.BLOCKS, 1.0F, 0.8F + 0.4F * pitchModifier);
/*     */   }
/*     */   
/*     */   private enum Light
/*     */   {
/*     */     HALF_LIT(6),
/*     */     LIT(12);
/*     */     final int luminance;
/*     */     
/*     */     Light(int luminance) {
/* 132 */       this.luminance = luminance;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\enums\VaultState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */