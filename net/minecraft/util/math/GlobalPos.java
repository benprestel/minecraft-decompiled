/*    */ package net.minecraft.util.math;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public final class GlobalPos extends Record {
/*    */   private final RegistryKey<World> dimension;
/* 14 */   public static final Codec<GlobalPos> CODEC = MAP_CODEC.codec(); private final BlockPos pos; public static final MapCodec<GlobalPos> MAP_CODEC; public static final PacketCodec<ByteBuf, GlobalPos> PACKET_CODEC = PacketCodec.tuple(RegistryKey.createPacketCodec(RegistryKeys.WORLD), GlobalPos::dimension, BlockPos.PACKET_CODEC, GlobalPos::pos, GlobalPos::create); static { MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)World.CODEC.fieldOf("dimension").forGetter(GlobalPos::dimension), (App)BlockPos.CODEC.fieldOf("pos").forGetter(GlobalPos::pos)).apply((Applicative)instance, GlobalPos::create)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static GlobalPos create(RegistryKey<World> dimension, BlockPos pos) {
/* 23 */     return new GlobalPos(dimension, pos);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 27 */     return String.valueOf(this.dimension) + " " + String.valueOf(this.dimension);
/*    */   }
/*    */   
/*    */   public boolean isWithinRange(RegistryKey<World> dimension, BlockPos otherPos, int maxDistance) {
/* 31 */     return (this.dimension.equals(dimension) && this.pos.getChebyshevDistance(otherPos) <= maxDistance);
/*    */   }
/*    */   
/*    */   public GlobalPos(RegistryKey<World> dimension, BlockPos pos) {
/*    */     this.dimension = dimension;
/*    */     this.pos = pos;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/math/GlobalPos;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/math/GlobalPos;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/math/GlobalPos;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/math/GlobalPos;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryKey<World> dimension() {
/*    */     return this.dimension;
/*    */   }
/*    */   
/*    */   public BlockPos pos() {
/*    */     return this.pos;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\GlobalPos.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */