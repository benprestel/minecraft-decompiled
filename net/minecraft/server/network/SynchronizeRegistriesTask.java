/*    */ package net.minecraft.server.network;
/*    */ 
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.nbt.NbtOps;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.s2c.common.SynchronizeTagsS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.config.DynamicRegistriesS2CPacket;
/*    */ import net.minecraft.network.packet.s2c.config.SelectKnownPacksS2CPacket;
/*    */ import net.minecraft.registry.CombinedDynamicRegistries;
/*    */ import net.minecraft.registry.DynamicRegistryManager;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryOps;
/*    */ import net.minecraft.registry.SerializableRegistries;
/*    */ import net.minecraft.registry.ServerDynamicRegistryType;
/*    */ import net.minecraft.registry.VersionedIdentifier;
/*    */ import net.minecraft.registry.tag.TagPacketSerializer;
/*    */ 
/*    */ public class SynchronizeRegistriesTask implements ServerPlayerConfigurationTask {
/*    */   public static final ServerPlayerConfigurationTask.Key KEY = new ServerPlayerConfigurationTask.Key("synchronize_registries");
/*    */   
/*    */   public SynchronizeRegistriesTask(List<VersionedIdentifier> knownPacks, CombinedDynamicRegistries<ServerDynamicRegistryType> registries) {
/* 25 */     this.knownPacks = knownPacks;
/* 26 */     this.registries = registries;
/*    */   }
/*    */   private final List<VersionedIdentifier> knownPacks; private final CombinedDynamicRegistries<ServerDynamicRegistryType> registries;
/*    */   
/*    */   public void sendPacket(Consumer<Packet<?>> sender) {
/* 31 */     sender.accept(new SelectKnownPacksS2CPacket(this.knownPacks));
/*    */   }
/*    */   
/*    */   private void syncRegistryAndTags(Consumer<Packet<?>> sender, Set<VersionedIdentifier> commonKnownPacks) {
/* 35 */     RegistryOps registryOps = this.registries.getCombinedRegistryManager().getOps((DynamicOps)NbtOps.INSTANCE);
/*    */     
/* 37 */     SerializableRegistries.forEachSyncedRegistry((DynamicOps)registryOps, (DynamicRegistryManager)this.registries.getSucceedingRegistryManagers(ServerDynamicRegistryType.WORLDGEN), commonKnownPacks, (key, entries) -> consumer.accept(new DynamicRegistriesS2CPacket(key, entries)));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 42 */     sender.accept(new SynchronizeTagsS2CPacket(TagPacketSerializer.serializeTags(this.registries)));
/*    */   }
/*    */   
/*    */   public void onSelectKnownPacks(List<VersionedIdentifier> clientKnownPacks, Consumer<Packet<?>> sender) {
/* 46 */     if (clientKnownPacks.equals(this.knownPacks)) {
/* 47 */       syncRegistryAndTags(sender, Set.copyOf(this.knownPacks));
/*    */     } else {
/* 49 */       syncRegistryAndTags(sender, Set.of());
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public ServerPlayerConfigurationTask.Key getKey() {
/* 55 */     return KEY;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\SynchronizeRegistriesTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */