/*    */ package net.minecraft.network.packet.s2c.custom;
/*    */ 
/*    */ import java.util.Set;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.packet.CustomPayload;
/*    */ import net.minecraft.util.math.ChunkSectionPos;
/*    */ 
/*    */ public final class DebugVillageSectionsCustomPayload
/*    */   extends Record implements CustomPayload {
/*    */   private final Set<ChunkSectionPos> villageChunks;
/*    */   private final Set<ChunkSectionPos> notVillageChunks;
/*    */   
/*    */   private DebugVillageSectionsCustomPayload(PacketByteBuf buf) {
/* 17 */     this((Set<ChunkSectionPos>)buf.readCollection(java.util.HashSet::new, PacketByteBuf::readChunkSectionPos), (Set<ChunkSectionPos>)buf.readCollection(java.util.HashSet::new, PacketByteBuf::readChunkSectionPos));
/*    */   }
/*    */   public static final PacketCodec<PacketByteBuf, DebugVillageSectionsCustomPayload> CODEC = CustomPayload.codecOf(DebugVillageSectionsCustomPayload::write, DebugVillageSectionsCustomPayload::new); public static final CustomPayload.Id<DebugVillageSectionsCustomPayload> ID = CustomPayload.id("debug/village_sections");
/*    */   private void write(PacketByteBuf buf) {
/* 21 */     buf.writeCollection(this.villageChunks, PacketByteBuf::writeChunkSectionPos);
/* 22 */     buf.writeCollection(this.notVillageChunks, PacketByteBuf::writeChunkSectionPos);
/*    */   }
/*    */ 
/*    */   
/*    */   public CustomPayload.Id<DebugVillageSectionsCustomPayload> getId() {
/* 27 */     return ID;
/*    */   }
/*    */   
/*    */   public DebugVillageSectionsCustomPayload(Set<ChunkSectionPos> set, Set<ChunkSectionPos> set2) {
/*    */     this.villageChunks = set;
/*    */     this.notVillageChunks = set2;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugVillageSectionsCustomPayload;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugVillageSectionsCustomPayload;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugVillageSectionsCustomPayload;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugVillageSectionsCustomPayload;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugVillageSectionsCustomPayload;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugVillageSectionsCustomPayload;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Set<ChunkSectionPos> villageChunks() {
/*    */     return this.villageChunks;
/*    */   }
/*    */   
/*    */   public Set<ChunkSectionPos> notVillageChunks() {
/*    */     return this.notVillageChunks;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\custom\DebugVillageSectionsCustomPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */