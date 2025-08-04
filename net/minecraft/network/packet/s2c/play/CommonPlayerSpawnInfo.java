/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.math.GlobalPos;
/*    */ import net.minecraft.world.GameMode;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.dimension.DimensionType;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class CommonPlayerSpawnInfo
/*    */   extends Record
/*    */ {
/*    */   private final RegistryEntry<DimensionType> dimensionType;
/*    */   private final RegistryKey<World> dimension;
/*    */   private final long seed;
/*    */   private final GameMode gameMode;
/*    */   @Nullable
/*    */   private final GameMode lastGameMode;
/*    */   
/*    */   public CommonPlayerSpawnInfo(RegistryByteBuf buf) {
/* 28 */     this((RegistryEntry<DimensionType>)DimensionType.PACKET_CODEC
/* 29 */         .decode(buf), buf
/* 30 */         .readRegistryKey(RegistryKeys.WORLD), buf
/* 31 */         .readLong(), 
/* 32 */         GameMode.byIndex(buf.readByte()), 
/* 33 */         GameMode.getOrNull(buf.readByte()), buf
/* 34 */         .readBoolean(), buf
/* 35 */         .readBoolean(), buf
/* 36 */         .readOptional(PacketByteBuf::readGlobalPos), buf
/* 37 */         .readVarInt(), buf
/* 38 */         .readVarInt());
/*    */   }
/*    */   private final boolean isDebug; private final boolean isFlat; private final Optional<GlobalPos> lastDeathLocation; private final int portalCooldown; private final int seaLevel;
/*    */   
/*    */   public void write(RegistryByteBuf buf) {
/* 43 */     DimensionType.PACKET_CODEC.encode(buf, this.dimensionType);
/* 44 */     buf.writeRegistryKey(this.dimension);
/* 45 */     buf.writeLong(this.seed);
/* 46 */     buf.writeByte(this.gameMode.getIndex());
/* 47 */     buf.writeByte(GameMode.getId(this.lastGameMode));
/* 48 */     buf.writeBoolean(this.isDebug);
/* 49 */     buf.writeBoolean(this.isFlat);
/* 50 */     buf.writeOptional(this.lastDeathLocation, PacketByteBuf::writeGlobalPos);
/* 51 */     buf.writeVarInt(this.portalCooldown);
/* 52 */     buf.writeVarInt(this.seaLevel);
/*    */   }
/*    */   
/*    */   public CommonPlayerSpawnInfo(RegistryEntry<DimensionType> registryEntry, RegistryKey<World> registryKey, long l, GameMode gameMode, @Nullable GameMode gameMode2, boolean bl, boolean bl2, Optional<GlobalPos> optional, int i, int j) {
/*    */     this.dimensionType = registryEntry;
/*    */     this.dimension = registryKey;
/*    */     this.seed = l;
/*    */     this.gameMode = gameMode;
/*    */     this.lastGameMode = gameMode2;
/*    */     this.isDebug = bl;
/*    */     this.isFlat = bl2;
/*    */     this.lastDeathLocation = optional;
/*    */     this.portalCooldown = i;
/*    */     this.seaLevel = j;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/CommonPlayerSpawnInfo;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/CommonPlayerSpawnInfo;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/CommonPlayerSpawnInfo;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/CommonPlayerSpawnInfo;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/CommonPlayerSpawnInfo;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/CommonPlayerSpawnInfo;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<DimensionType> dimensionType() {
/*    */     return this.dimensionType;
/*    */   }
/*    */   
/*    */   public RegistryKey<World> dimension() {
/*    */     return this.dimension;
/*    */   }
/*    */   
/*    */   public long seed() {
/*    */     return this.seed;
/*    */   }
/*    */   
/*    */   public GameMode gameMode() {
/*    */     return this.gameMode;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public GameMode lastGameMode() {
/*    */     return this.lastGameMode;
/*    */   }
/*    */   
/*    */   public boolean isDebug() {
/*    */     return this.isDebug;
/*    */   }
/*    */   
/*    */   public boolean isFlat() {
/*    */     return this.isFlat;
/*    */   }
/*    */   
/*    */   public Optional<GlobalPos> lastDeathLocation() {
/*    */     return this.lastDeathLocation;
/*    */   }
/*    */   
/*    */   public int portalCooldown() {
/*    */     return this.portalCooldown;
/*    */   }
/*    */   
/*    */   public int seaLevel() {
/*    */     return this.seaLevel;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\CommonPlayerSpawnInfo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */