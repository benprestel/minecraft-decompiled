/*   */ package net.minecraft.server.network;
/*   */ 
/*   */ import com.mojang.authlib.GameProfile;
/*   */ import net.minecraft.network.packet.c2s.common.SyncedClientOptions;
/*   */ 
/*   */ public final class ConnectedClientData extends Record {
/*   */   public static ConnectedClientData createDefault(GameProfile profile, boolean bl) {
/* 8 */     return new ConnectedClientData(profile, 0, SyncedClientOptions.createDefault(), bl);
/*   */   }
/*   */   
/*   */   private final GameProfile gameProfile;
/*   */   private final int latency;
/*   */   private final SyncedClientOptions syncedOptions;
/*   */   private final boolean transferred;
/*   */   
/*   */   public ConnectedClientData(GameProfile gameProfile, int i, SyncedClientOptions syncedClientOptions, boolean bl) {
/*   */     this.gameProfile = gameProfile;
/*   */     this.latency = i;
/*   */     this.syncedOptions = syncedClientOptions;
/*   */     this.transferred = bl;
/*   */   }
/*   */   
/*   */   public final String toString() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lnet/minecraft/server/network/ConnectedClientData;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/server/network/ConnectedClientData;
/*   */   }
/*   */   
/*   */   public final int hashCode() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/network/ConnectedClientData;)I
/*   */     //   6: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/server/network/ConnectedClientData;
/*   */   }
/*   */   
/*   */   public final boolean equals(Object object) {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lnet/minecraft/server/network/ConnectedClientData;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lnet/minecraft/server/network/ConnectedClientData;
/*   */     //   0	8	1	object	Ljava/lang/Object;
/*   */   }
/*   */   
/*   */   public GameProfile gameProfile() {
/*   */     return this.gameProfile;
/*   */   }
/*   */   
/*   */   public int latency() {
/*   */     return this.latency;
/*   */   }
/*   */   
/*   */   public SyncedClientOptions syncedOptions() {
/*   */     return this.syncedOptions;
/*   */   }
/*   */   
/*   */   public boolean transferred() {
/*   */     return this.transferred;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ConnectedClientData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */