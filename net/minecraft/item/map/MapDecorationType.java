/*    */ package net.minecraft.item.map;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class MapDecorationType
/*    */   extends Record {
/*    */   private final Identifier assetId;
/*    */   private final boolean showOnItemFrame;
/*    */   
/*    */   public boolean hasMapColor() {
/* 18 */     return (this.mapColor != -1);
/*    */   }
/*    */   
/*    */   private final int mapColor;
/*    */   private final boolean explorationMapElement;
/*    */   private final boolean trackCount;
/*    */   public static final int NO_MAP_COLOR = -1;
/*    */   public static final Codec<RegistryEntry<MapDecorationType>> CODEC = Registries.MAP_DECORATION_TYPE.getEntryCodec();
/*    */   public static final PacketCodec<RegistryByteBuf, RegistryEntry<MapDecorationType>> PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.MAP_DECORATION_TYPE);
/*    */   
/*    */   public MapDecorationType(Identifier identifier, boolean bl, int i, boolean bl2, boolean bl3) {
/*    */     this.assetId = identifier;
/*    */     this.showOnItemFrame = bl;
/*    */     this.mapColor = i;
/*    */     this.explorationMapElement = bl2;
/*    */     this.trackCount = bl3;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/map/MapDecorationType;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/map/MapDecorationType;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/map/MapDecorationType;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/map/MapDecorationType;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/map/MapDecorationType;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/item/map/MapDecorationType;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Identifier assetId() {
/*    */     return this.assetId;
/*    */   }
/*    */   
/*    */   public boolean showOnItemFrame() {
/*    */     return this.showOnItemFrame;
/*    */   }
/*    */   
/*    */   public int mapColor() {
/*    */     return this.mapColor;
/*    */   }
/*    */   
/*    */   public boolean explorationMapElement() {
/*    */     return this.explorationMapElement;
/*    */   }
/*    */   
/*    */   public boolean trackCount() {
/*    */     return this.trackCount;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\map\MapDecorationType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */