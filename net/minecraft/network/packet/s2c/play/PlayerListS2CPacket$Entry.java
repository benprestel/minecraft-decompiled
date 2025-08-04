/*     */ package net.minecraft.network.packet.s2c.play;
/*     */ 
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.entity.player.PlayerModelPart;
/*     */ import net.minecraft.network.encryption.PublicPlayerSession;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Nullables;
/*     */ import net.minecraft.world.GameMode;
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
/*     */ public final class Entry
/*     */   extends Record
/*     */ {
/*     */   private final UUID profileId;
/*     */   @Nullable
/*     */   private final GameProfile profile;
/*     */   private final boolean listed;
/*     */   private final int latency;
/*     */   private final GameMode gameMode;
/*     */   @Nullable
/*     */   private final Text displayName;
/*     */   final boolean showHat;
/*     */   final int listOrder;
/*     */   @Nullable
/*     */   final PublicPlayerSession.Serialized chatSession;
/*     */   
/*     */   Entry(ServerPlayerEntity player) {
/* 159 */     this(player
/* 160 */         .getUuid(), player
/* 161 */         .getGameProfile(), true, player.networkHandler
/*     */         
/* 163 */         .getLatency(), player
/* 164 */         .getGameMode(), player
/* 165 */         .getPlayerListName(), player
/* 166 */         .isPartVisible(PlayerModelPart.HAT), player
/* 167 */         .getPlayerListOrder(), 
/* 168 */         (PublicPlayerSession.Serialized)Nullables.map(player.getSession(), PublicPlayerSession::toSerialized));
/*     */   }
/*     */   
/*     */   public Entry(UUID uUID, @Nullable GameProfile gameProfile, boolean bl, int i, GameMode gameMode, @Nullable Text text, boolean bl2, int j, @Nullable PublicPlayerSession.Serialized serialized) {
/*     */     this.profileId = uUID;
/*     */     this.profile = gameProfile;
/*     */     this.listed = bl;
/*     */     this.latency = i;
/*     */     this.gameMode = gameMode;
/*     */     this.displayName = text;
/*     */     this.showHat = bl2;
/*     */     this.listOrder = j;
/*     */     this.chatSession = serialized;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/PlayerListS2CPacket$Entry;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerListS2CPacket$Entry;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/PlayerListS2CPacket$Entry;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerListS2CPacket$Entry;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/PlayerListS2CPacket$Entry;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/PlayerListS2CPacket$Entry;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public UUID profileId() {
/*     */     return this.profileId;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public GameProfile profile() {
/*     */     return this.profile;
/*     */   }
/*     */   
/*     */   public boolean listed() {
/*     */     return this.listed;
/*     */   }
/*     */   
/*     */   public int latency() {
/*     */     return this.latency;
/*     */   }
/*     */   
/*     */   public GameMode gameMode() {
/*     */     return this.gameMode;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Text displayName() {
/*     */     return this.displayName;
/*     */   }
/*     */   
/*     */   public boolean showHat() {
/*     */     return this.showHat;
/*     */   }
/*     */   
/*     */   public int listOrder() {
/*     */     return this.listOrder;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public PublicPlayerSession.Serialized chatSession() {
/*     */     return this.chatSession;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\PlayerListS2CPacket$Entry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */