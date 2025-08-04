/*    */ package net.minecraft.item.map;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public final class MapFrameMarker extends Record {
/*    */   static {
/*  9 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)BlockPos.CODEC.fieldOf("pos").forGetter(MapFrameMarker::pos), (App)Codec.INT.fieldOf("rotation").forGetter(MapFrameMarker::rotation), (App)Codec.INT.fieldOf("entity_id").forGetter(MapFrameMarker::entityId)).apply((Applicative)instance, MapFrameMarker::new));
/*    */   }
/*    */   
/*    */   private final BlockPos pos;
/*    */   private final int rotation;
/*    */   private final int entityId;
/*    */   public static final Codec<MapFrameMarker> CODEC;
/*    */   
/*    */   public String getKey() {
/* 18 */     return getKey(this.pos);
/*    */   }
/*    */   
/*    */   public static String getKey(BlockPos pos) {
/* 22 */     return "frame-" + pos.getX() + "," + pos.getY() + "," + pos.getZ();
/*    */   }
/*    */   
/*    */   public MapFrameMarker(BlockPos pos, int rotation, int entityId) {
/*    */     this.pos = pos;
/*    */     this.rotation = rotation;
/*    */     this.entityId = entityId;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/map/MapFrameMarker;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/map/MapFrameMarker;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/map/MapFrameMarker;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/map/MapFrameMarker;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/map/MapFrameMarker;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/item/map/MapFrameMarker;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public BlockPos pos() {
/*    */     return this.pos;
/*    */   }
/*    */   
/*    */   public int rotation() {
/*    */     return this.rotation;
/*    */   }
/*    */   
/*    */   public int entityId() {
/*    */     return this.entityId;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\map\MapFrameMarker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */