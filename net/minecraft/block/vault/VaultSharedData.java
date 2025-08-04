/*    */ package net.minecraft.block.vault;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet;
/*    */ import java.util.Set;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.Uuids;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class VaultSharedData {
/*    */   static {
/* 17 */     codec = RecordCodecBuilder.create(instance -> instance.group((App)ItemStack.createOptionalCodec("display_item").forGetter(()), (App)Uuids.LINKED_SET_CODEC.lenientOptionalFieldOf("connected_players", Set.of()).forGetter(()), (App)Codec.DOUBLE.lenientOptionalFieldOf("connected_particles_range", Double.valueOf(VaultConfig.DEFAULT.deactivationRange())).forGetter(())).apply((Applicative)instance, VaultSharedData::new));
/*    */   }
/*    */ 
/*    */   
/*    */   static final String SHARED_DATA_KEY = "shared_data";
/*    */   
/*    */   static Codec<VaultSharedData> codec;
/*    */   private ItemStack displayItem;
/*    */   private Set<UUID> connectedPlayers;
/*    */   private double connectedParticlesRange;
/*    */   boolean dirty;
/*    */   
/*    */   VaultSharedData(ItemStack displayItem, Set<UUID> connectedPlayers, double connectedParticlesRange) {
/* 30 */     this.displayItem = ItemStack.EMPTY; this.connectedPlayers = (Set<UUID>)new ObjectLinkedOpenHashSet(); this.connectedParticlesRange = VaultConfig.DEFAULT.deactivationRange(); this.displayItem = displayItem;
/* 31 */     this.connectedPlayers.addAll(connectedPlayers);
/* 32 */     this.connectedParticlesRange = connectedParticlesRange;
/*    */   }
/*    */   
/*    */   VaultSharedData() {
/* 36 */     this.displayItem = ItemStack.EMPTY; this.connectedPlayers = (Set<UUID>)new ObjectLinkedOpenHashSet(); this.connectedParticlesRange = VaultConfig.DEFAULT.deactivationRange();
/*    */   }
/*    */   public ItemStack getDisplayItem() {
/* 39 */     return this.displayItem;
/*    */   }
/*    */   
/*    */   public boolean hasDisplayItem() {
/* 43 */     return !this.displayItem.isEmpty();
/*    */   }
/*    */   
/*    */   public void setDisplayItem(ItemStack stack) {
/* 47 */     if (ItemStack.areEqual(this.displayItem, stack))
/* 48 */       return;  this.displayItem = stack.copy();
/* 49 */     markDirty();
/*    */   }
/*    */ 
/*    */   
/*    */   boolean hasConnectedPlayers() {
/* 54 */     return !this.connectedPlayers.isEmpty();
/*    */   }
/*    */   
/*    */   Set<UUID> getConnectedPlayers() {
/* 58 */     return this.connectedPlayers;
/*    */   }
/*    */   
/*    */   double getConnectedParticlesRange() {
/* 62 */     return this.connectedParticlesRange;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   void updateConnectedPlayers(ServerWorld world, BlockPos pos, VaultServerData serverData, VaultConfig config, double radius) {
/* 70 */     Set<UUID> set = (Set<UUID>)config.playerDetector().detect(world, config.entitySelector(), pos, radius, false).stream().filter(uuid -> !vaultServerData.getRewardedPlayers().contains(uuid)).collect(Collectors.toSet());
/* 71 */     if (!this.connectedPlayers.equals(set)) {
/* 72 */       this.connectedPlayers = set;
/* 73 */       markDirty();
/*    */     } 
/*    */   }
/*    */   
/*    */   private void markDirty() {
/* 78 */     this.dirty = true;
/*    */   }
/*    */   
/*    */   void copyFrom(VaultSharedData data) {
/* 82 */     this.displayItem = data.displayItem;
/* 83 */     this.connectedPlayers = data.connectedPlayers;
/* 84 */     this.connectedParticlesRange = data.connectedParticlesRange;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\vault\VaultSharedData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */