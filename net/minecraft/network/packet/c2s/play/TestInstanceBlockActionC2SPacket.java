/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.Optional;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.block.entity.TestInstanceBlockEntity;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.test.TestInstance;
/*    */ import net.minecraft.util.BlockRotation;
/*    */ import net.minecraft.util.function.ValueLists;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class TestInstanceBlockActionC2SPacket
/*    */   extends Record
/*    */   implements Packet<ServerPlayPacketListener>
/*    */ {
/*    */   private final BlockPos pos;
/*    */   private final Action action;
/*    */   private final TestInstanceBlockEntity.Data data;
/*    */   public static final PacketCodec<RegistryByteBuf, TestInstanceBlockActionC2SPacket> CODEC = PacketCodec.tuple(BlockPos.PACKET_CODEC, TestInstanceBlockActionC2SPacket::pos, Action.CODEC, TestInstanceBlockActionC2SPacket::action, TestInstanceBlockEntity.Data.PACKET_CODEC, TestInstanceBlockActionC2SPacket::data, TestInstanceBlockActionC2SPacket::new);
/*    */   
/*    */   public TestInstanceBlockActionC2SPacket(BlockPos pos, Action actin, Optional<RegistryKey<TestInstance>> optional, Vec3i vec3i, BlockRotation blockRotation, boolean bl) {
/* 41 */     this(pos, actin, new TestInstanceBlockEntity.Data(optional, vec3i, blockRotation, bl, TestInstanceBlockEntity.Status.CLEARED, Optional.empty())); }
/*    */   public TestInstanceBlockActionC2SPacket(BlockPos blockPos, Action action, TestInstanceBlockEntity.Data data) {
/*    */     this.pos = blockPos;
/*    */     this.action = action;
/*    */     this.data = data;
/* 46 */   } public PacketType<TestInstanceBlockActionC2SPacket> getPacketType() { return PlayPackets.TEST_INSTANCE_BLOCK_ACTION; }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/play/TestInstanceBlockActionC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/TestInstanceBlockActionC2SPacket; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/play/TestInstanceBlockActionC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/TestInstanceBlockActionC2SPacket; }
/*    */   public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/play/TestInstanceBlockActionC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/play/TestInstanceBlockActionC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object; } public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 50 */     serverPlayPacketListener.onTestInstanceBlockAction(this);
/*    */   }
/*    */   public BlockPos pos() {
/*    */     return this.pos;
/*    */   }
/*    */   public Action action() {
/*    */     return this.action;
/*    */   }
/*    */   
/*    */   public TestInstanceBlockEntity.Data data() {
/*    */     return this.data;
/*    */   }
/*    */   
/* 63 */   public enum Action { INIT(0), QUERY(1), SET(2), RESET(3), SAVE(4), EXPORT(5), RUN(6); private static final IntFunction<Action> INDEX_MAPPER; public static final PacketCodec<ByteBuf, Action> CODEC; private final int index; static { INDEX_MAPPER = ValueLists.createIndexToValueFunction(action -> action.index, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO);
/*    */       
/* 65 */       CODEC = PacketCodecs.indexed(INDEX_MAPPER, action -> action.index); }
/*    */ 
/*    */     
/*    */     Action(int index) {
/* 69 */       this.index = index;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\TestInstanceBlockActionC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */