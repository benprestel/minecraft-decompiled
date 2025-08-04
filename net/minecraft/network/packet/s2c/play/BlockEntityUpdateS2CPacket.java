/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.block.entity.BlockEntityType;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.registry.DynamicRegistryManager;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BlockEntityUpdateS2CPacket
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   public static final PacketCodec<RegistryByteBuf, BlockEntityUpdateS2CPacket> CODEC = PacketCodec.tuple(BlockPos.PACKET_CODEC, BlockEntityUpdateS2CPacket::getPos, PacketCodecs.registryValue(RegistryKeys.BLOCK_ENTITY_TYPE), BlockEntityUpdateS2CPacket::getBlockEntityType, PacketCodecs.UNLIMITED_NBT_COMPOUND, BlockEntityUpdateS2CPacket::getNbt, BlockEntityUpdateS2CPacket::new);
/*    */   private final BlockPos pos;
/*    */   private final BlockEntityType<?> blockEntityType;
/*    */   private final NbtCompound nbt;
/*    */   
/*    */   public static BlockEntityUpdateS2CPacket create(BlockEntity blockEntity, BiFunction<BlockEntity, DynamicRegistryManager, NbtCompound> nbtGetter) {
/* 33 */     DynamicRegistryManager dynamicRegistryManager = blockEntity.getWorld().getRegistryManager();
/* 34 */     return new BlockEntityUpdateS2CPacket(blockEntity.getPos(), blockEntity.getType(), nbtGetter.apply(blockEntity, dynamicRegistryManager));
/*    */   }
/*    */   
/*    */   public static BlockEntityUpdateS2CPacket create(BlockEntity blockEntity) {
/* 38 */     return create(blockEntity, BlockEntity::toInitialChunkDataNbt);
/*    */   }
/*    */   
/*    */   private BlockEntityUpdateS2CPacket(BlockPos pos, BlockEntityType<?> blockEntityType, NbtCompound nbt) {
/* 42 */     this.pos = pos;
/* 43 */     this.blockEntityType = blockEntityType;
/* 44 */     this.nbt = nbt;
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<BlockEntityUpdateS2CPacket> getPacketType() {
/* 49 */     return PlayPackets.BLOCK_ENTITY_DATA;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 53 */     clientPlayPacketListener.onBlockEntityUpdate(this);
/*    */   }
/*    */   
/*    */   public BlockPos getPos() {
/* 57 */     return this.pos;
/*    */   }
/*    */   
/*    */   public BlockEntityType<?> getBlockEntityType() {
/* 61 */     return this.blockEntityType;
/*    */   }
/*    */   
/*    */   public NbtCompound getNbt() {
/* 65 */     return this.nbt;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\BlockEntityUpdateS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */