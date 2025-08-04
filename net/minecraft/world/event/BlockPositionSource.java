/*    */ package net.minecraft.world.event;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public class BlockPositionSource implements PositionSource {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)BlockPos.CODEC.fieldOf("pos").forGetter(())).apply((Applicative)instance, BlockPositionSource::new)); PACKET_CODEC = PacketCodec.tuple(BlockPos.PACKET_CODEC, source -> source.pos, BlockPositionSource::new);
/*    */   }
/*    */   
/*    */   public static final MapCodec<BlockPositionSource> CODEC;
/*    */   public static final PacketCodec<ByteBuf, BlockPositionSource> PACKET_CODEC;
/*    */   private final BlockPos pos;
/*    */   
/*    */   public BlockPositionSource(BlockPos pos) {
/* 22 */     this.pos = pos;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<Vec3d> getPos(World world) {
/* 27 */     return Optional.of(Vec3d.ofCenter((Vec3i)this.pos));
/*    */   }
/*    */ 
/*    */   
/*    */   public PositionSourceType<BlockPositionSource> getType() {
/* 32 */     return PositionSourceType.BLOCK;
/*    */   }
/*    */   
/*    */   public static class Type
/*    */     implements PositionSourceType<BlockPositionSource> {
/*    */     public MapCodec<BlockPositionSource> getCodec() {
/* 38 */       return BlockPositionSource.CODEC;
/*    */     }
/*    */ 
/*    */     
/*    */     public PacketCodec<ByteBuf, BlockPositionSource> getPacketCodec() {
/* 43 */       return BlockPositionSource.PACKET_CODEC;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\BlockPositionSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */