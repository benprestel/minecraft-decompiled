/*    */ package net.minecraft.item.map;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class MapDecoration
/*    */   extends Record
/*    */ {
/*    */   private final RegistryEntry<MapDecorationType> type;
/*    */   private final byte x;
/*    */   private final byte z;
/*    */   private final byte rotation;
/*    */   private final Optional<Text> name;
/*    */   public static final PacketCodec<RegistryByteBuf, MapDecoration> CODEC = PacketCodec.tuple(MapDecorationType.PACKET_CODEC, MapDecoration::type, PacketCodecs.BYTE, MapDecoration::x, PacketCodecs.BYTE, MapDecoration::z, PacketCodecs.BYTE, MapDecoration::rotation, TextCodecs.OPTIONAL_PACKET_CODEC, MapDecoration::name, MapDecoration::new);
/*    */   
/*    */   public MapDecoration(RegistryEntry<MapDecorationType> registryEntry, byte x, byte z, byte rotation, Optional<Text> optional) {
/* 28 */     rotation = (byte)(rotation & 0xF);
/* 29 */     this.type = registryEntry; this.x = x; this.z = z; this.rotation = rotation; this.name = optional;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Identifier getAssetId() {
/* 37 */     return ((MapDecorationType)this.type.value()).assetId();
/*    */   }
/*    */   
/*    */   public boolean isAlwaysRendered() {
/* 41 */     return ((MapDecorationType)this.type.value()).showOnItemFrame();
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/map/MapDecoration;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/map/MapDecoration;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/map/MapDecoration;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/map/MapDecoration;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/map/MapDecoration;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/item/map/MapDecoration;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<MapDecorationType> type() {
/*    */     return this.type;
/*    */   }
/*    */   
/*    */   public byte x() {
/*    */     return this.x;
/*    */   }
/*    */   
/*    */   public byte z() {
/*    */     return this.z;
/*    */   }
/*    */   
/*    */   public byte rotation() {
/*    */     return this.rotation;
/*    */   }
/*    */   
/*    */   public Optional<Text> name() {
/*    */     return this.name;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\map\MapDecoration.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */