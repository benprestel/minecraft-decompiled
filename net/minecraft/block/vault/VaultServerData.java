/*     */ package net.minecraft.block.vault;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function4;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ 
/*     */ public class VaultServerData {
/*     */   static {
/*  21 */     codec = RecordCodecBuilder.create(instance -> instance.group((App)Uuids.LINKED_SET_CODEC.lenientOptionalFieldOf("rewarded_players", Set.of()).forGetter(()), (App)Codec.LONG.lenientOptionalFieldOf("state_updating_resumes_at", Long.valueOf(0L)).forGetter(()), (App)ItemStack.CODEC.listOf().lenientOptionalFieldOf("items_to_eject", List.of()).forGetter(()), (App)Codec.INT.lenientOptionalFieldOf("total_ejections_needed", Integer.valueOf(0)).forGetter(())).apply((Applicative)instance, VaultServerData::new));
/*     */   }
/*     */ 
/*     */   
/*     */   static final String SERVER_DATA_KEY = "server_data";
/*     */   
/*     */   static Codec<VaultServerData> codec;
/*     */   
/*     */   private static final int MAX_STORED_REWARDED_PLAYERS = 128;
/*     */   private final Set<UUID> rewardedPlayers;
/*     */   private long stateUpdatingResumesAt;
/*     */   private final List<ItemStack> itemsToEject;
/*     */   private long lastFailedUnlockTime;
/*     */   private int totalEjectionsNeeded;
/*     */   boolean dirty;
/*     */   
/*     */   VaultServerData(Set<UUID> rewardedPlayers, long stateUpdatingResumesAt, List<ItemStack> itemsToEject, int totalEjectionsNeeded) {
/*  38 */     this.rewardedPlayers = (Set<UUID>)new ObjectLinkedOpenHashSet(); this.itemsToEject = (List<ItemStack>)new ObjectArrayList(); this.rewardedPlayers.addAll(rewardedPlayers);
/*  39 */     this.stateUpdatingResumesAt = stateUpdatingResumesAt;
/*  40 */     this.itemsToEject.addAll(itemsToEject);
/*  41 */     this.totalEjectionsNeeded = totalEjectionsNeeded;
/*     */   }
/*     */   
/*     */   VaultServerData() {
/*  45 */     this.rewardedPlayers = (Set<UUID>)new ObjectLinkedOpenHashSet(); this.itemsToEject = (List<ItemStack>)new ObjectArrayList();
/*     */   }
/*     */   void setLastFailedUnlockTime(long lastFailedUnlockTime) {
/*  48 */     this.lastFailedUnlockTime = lastFailedUnlockTime;
/*     */   }
/*     */   
/*     */   long getLastFailedUnlockTime() {
/*  52 */     return this.lastFailedUnlockTime;
/*     */   }
/*     */   
/*     */   Set<UUID> getRewardedPlayers() {
/*  56 */     return this.rewardedPlayers;
/*     */   }
/*     */   
/*     */   boolean hasRewardedPlayer(PlayerEntity player) {
/*  60 */     return this.rewardedPlayers.contains(player.getUuid());
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public void markPlayerAsRewarded(PlayerEntity player) {
/*  65 */     this.rewardedPlayers.add(player.getUuid());
/*  66 */     if (this.rewardedPlayers.size() > 128) {
/*  67 */       Iterator<UUID> iterator = this.rewardedPlayers.iterator();
/*  68 */       if (iterator.hasNext()) {
/*  69 */         iterator.next();
/*  70 */         iterator.remove();
/*     */       } 
/*     */     } 
/*     */     
/*  74 */     markDirty();
/*     */   }
/*     */   
/*     */   long getStateUpdatingResumeTime() {
/*  78 */     return this.stateUpdatingResumesAt;
/*     */   }
/*     */   
/*     */   void setStateUpdatingResumeTime(long stateUpdatingResumesAt) {
/*  82 */     this.stateUpdatingResumesAt = stateUpdatingResumesAt;
/*  83 */     markDirty();
/*     */   }
/*     */   
/*     */   List<ItemStack> getItemsToEject() {
/*  87 */     return this.itemsToEject;
/*     */   }
/*     */   
/*     */   void finishEjecting() {
/*  91 */     this.totalEjectionsNeeded = 0;
/*  92 */     markDirty();
/*     */   }
/*     */   
/*     */   void setItemsToEject(List<ItemStack> itemsToEject) {
/*  96 */     this.itemsToEject.clear();
/*  97 */     this.itemsToEject.addAll(itemsToEject);
/*  98 */     this.totalEjectionsNeeded = this.itemsToEject.size();
/*  99 */     markDirty();
/*     */   }
/*     */   
/*     */   ItemStack getItemToDisplay() {
/* 103 */     if (this.itemsToEject.isEmpty())
/* 104 */       return ItemStack.EMPTY; 
/* 105 */     return Objects.<ItemStack>requireNonNullElse(this.itemsToEject.get(this.itemsToEject.size() - 1), ItemStack.EMPTY);
/*     */   }
/*     */   
/*     */   ItemStack getItemToEject() {
/* 109 */     if (this.itemsToEject.isEmpty()) {
/* 110 */       return ItemStack.EMPTY;
/*     */     }
/* 112 */     markDirty();
/* 113 */     return Objects.<ItemStack>requireNonNullElse(this.itemsToEject.remove(this.itemsToEject.size() - 1), ItemStack.EMPTY);
/*     */   }
/*     */ 
/*     */   
/*     */   void copyFrom(VaultServerData data) {
/* 118 */     this.stateUpdatingResumesAt = data.getStateUpdatingResumeTime();
/* 119 */     this.itemsToEject.clear();
/* 120 */     this.itemsToEject.addAll(data.itemsToEject);
/* 121 */     this.rewardedPlayers.clear();
/* 122 */     this.rewardedPlayers.addAll(data.rewardedPlayers);
/*     */   }
/*     */   
/*     */   private void markDirty() {
/* 126 */     this.dirty = true;
/*     */   }
/*     */   
/*     */   public float getEjectSoundPitchModifier() {
/* 130 */     if (this.totalEjectionsNeeded == 1)
/* 131 */       return 1.0F; 
/* 132 */     return 1.0F - MathHelper.getLerpProgress(getItemsToEject().size(), 1.0F, this.totalEjectionsNeeded);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\vault\VaultServerData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */