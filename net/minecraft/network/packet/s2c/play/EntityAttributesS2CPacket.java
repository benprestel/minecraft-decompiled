/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.entity.attribute.EntityAttribute;
/*    */ import net.minecraft.entity.attribute.EntityAttributeInstance;
/*    */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ public class EntityAttributesS2CPacket
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   public static final PacketCodec<RegistryByteBuf, EntityAttributesS2CPacket> CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, EntityAttributesS2CPacket::getEntityId, Entry.CODEC.collect(PacketCodecs.toList()), EntityAttributesS2CPacket::getEntries, EntityAttributesS2CPacket::new);
/*    */   private final int entityId;
/*    */   private final List<Entry> entries;
/*    */   
/*    */   public EntityAttributesS2CPacket(int entityId, Collection<EntityAttributeInstance> attributes) {
/* 33 */     this.entityId = entityId;
/* 34 */     this.entries = Lists.newArrayList();
/*    */     
/* 36 */     for (EntityAttributeInstance entityAttributeInstance : attributes) {
/* 37 */       this.entries.add(new Entry(entityAttributeInstance.getAttribute(), entityAttributeInstance.getBaseValue(), entityAttributeInstance.getModifiers()));
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private EntityAttributesS2CPacket(int entityId, List<Entry> attributes) {
/* 45 */     this.entityId = entityId;
/* 46 */     this.entries = attributes;
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<EntityAttributesS2CPacket> getPacketType() {
/* 51 */     return PlayPackets.UPDATE_ATTRIBUTES;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 55 */     clientPlayPacketListener.onEntityAttributes(this);
/*    */   }
/*    */   
/*    */   public int getEntityId() {
/* 59 */     return this.entityId;
/*    */   }
/*    */   
/*    */   public List<Entry> getEntries() {
/* 63 */     return this.entries; } public static final class Entry extends Record { private final RegistryEntry<EntityAttribute> attribute; private final double base; private final Collection<EntityAttributeModifier> modifiers; public static final PacketCodec<ByteBuf, EntityAttributeModifier> MODIFIER_CODEC = PacketCodec.tuple(Identifier.PACKET_CODEC, EntityAttributeModifier::id, PacketCodecs.DOUBLE, EntityAttributeModifier::value, EntityAttributeModifier.Operation.PACKET_CODEC, EntityAttributeModifier::operation, EntityAttributeModifier::new); public static final PacketCodec<RegistryByteBuf, Entry> CODEC = PacketCodec.tuple(EntityAttribute.PACKET_CODEC, Entry::attribute, PacketCodecs.DOUBLE, Entry::base, MODIFIER_CODEC.collect(PacketCodecs.toCollection(java.util.ArrayList::new)), Entry::modifiers, Entry::new); public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/EntityAttributesS2CPacket$Entry;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #63	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/EntityAttributesS2CPacket$Entry; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/EntityAttributesS2CPacket$Entry;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #63	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/* 63 */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/EntityAttributesS2CPacket$Entry; } public Entry(RegistryEntry<EntityAttribute> registryEntry, double baseValue, Collection<EntityAttributeModifier> modifiers) { this.attribute = registryEntry; this.base = baseValue; this.modifiers = modifiers; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/EntityAttributesS2CPacket$Entry;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #63	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/EntityAttributesS2CPacket$Entry;
/* 63 */       //   0	8	1	object	Ljava/lang/Object; } public RegistryEntry<EntityAttribute> attribute() { return this.attribute; } public double base() { return this.base; } public Collection<EntityAttributeModifier> modifiers() { return this.modifiers; }
/*    */      }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\EntityAttributesS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */