/*    */ package net.minecraft.advancement;
/*    */ 
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class AdvancementEntry
/*    */   extends Record {
/*    */   private final Identifier id;
/*    */   private final Advancement value;
/*    */   
/*    */   public boolean equals(Object o) {
/* 16 */     if (this == o) return true;  if (o instanceof AdvancementEntry) { AdvancementEntry advancementEntry = (AdvancementEntry)o; if (this.id.equals(advancementEntry.id)); }  return false; } public static final PacketCodec<RegistryByteBuf, AdvancementEntry> PACKET_CODEC = PacketCodec.tuple(Identifier.PACKET_CODEC, AdvancementEntry::id, Advancement.PACKET_CODEC, AdvancementEntry::value, AdvancementEntry::new); public static final PacketCodec<RegistryByteBuf, List<AdvancementEntry>> LIST_PACKET_CODEC = PACKET_CODEC.collect(PacketCodecs.toList()); public AdvancementEntry(Identifier identifier, Advancement advancement) {
/*    */     this.id = identifier;
/*    */     this.value = advancement;
/*    */   } public int hashCode() {
/* 20 */     return this.id.hashCode();
/*    */   }
/*    */   
/*    */   public String toString() {
/* 24 */     return this.id.toString();
/*    */   }
/*    */   
/*    */   public Identifier id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public Advancement value() {
/*    */     return this.value;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\advancement\AdvancementEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */