/*    */ package net.minecraft.network.packet.s2c.custom;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import java.util.UUID;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.entity.ai.pathing.Path;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.codec.PacketEncoder;
/*    */ import net.minecraft.network.packet.CustomPayload;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class DebugBeeCustomPayload extends Record implements CustomPayload {
/*    */   private final Bee beeInfo;
/*    */   public static final PacketCodec<PacketByteBuf, DebugBeeCustomPayload> CODEC = CustomPayload.codecOf(DebugBeeCustomPayload::write, DebugBeeCustomPayload::new);
/*    */   public static final CustomPayload.Id<DebugBeeCustomPayload> ID = CustomPayload.id("debug/bee");
/*    */   
/*    */   private DebugBeeCustomPayload(PacketByteBuf buf) {
/* 22 */     this(new Bee(buf));
/*    */   } public DebugBeeCustomPayload(Bee bee) {
/*    */     this.beeInfo = bee;
/*    */   } private void write(PacketByteBuf buf) {
/* 26 */     this.beeInfo.write(buf);
/*    */   }
/*    */ 
/*    */   
/*    */   public CustomPayload.Id<DebugBeeCustomPayload> getId() {
/* 31 */     return ID;
/*    */   } public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugBeeCustomPayload;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugBeeCustomPayload;
/*    */   } public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugBeeCustomPayload;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugBeeCustomPayload;
/*    */   }
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugBeeCustomPayload;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugBeeCustomPayload;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   public Bee beeInfo() {
/*    */     return this.beeInfo;
/*    */   }
/*    */   public static final class Bee extends Record { private final UUID uuid; private final int entityId; private final Vec3d pos; @Nullable
/*    */     private final Path path;
/*    */     public Bee(PacketByteBuf buf) {
/* 46 */       this(buf
/* 47 */           .readUuid(), buf
/* 48 */           .readInt(), buf
/* 49 */           .readVec3d(), (Path)buf
/* 50 */           .readNullable(Path::fromBuf), (BlockPos)buf
/* 51 */           .readNullable((PacketDecoder)BlockPos.PACKET_CODEC), (BlockPos)buf
/* 52 */           .readNullable((PacketDecoder)BlockPos.PACKET_CODEC), buf
/* 53 */           .readInt(), (Set<String>)buf
/* 54 */           .readCollection(java.util.HashSet::new, PacketByteBuf::readString), buf
/* 55 */           .readList((PacketDecoder)BlockPos.PACKET_CODEC));
/*    */     } @Nullable
/*    */     private final BlockPos hivePos; @Nullable
/*    */     private final BlockPos flowerPos; private final int travelTicks; private final Set<String> goals; private final List<BlockPos> disallowedHives;
/*    */     public void write(PacketByteBuf buf) {
/* 60 */       buf.writeUuid(this.uuid);
/* 61 */       buf.writeInt(this.entityId);
/* 62 */       buf.writeVec3d(this.pos);
/* 63 */       buf.writeNullable(this.path, (buf, path) -> path.toBuf(buf));
/* 64 */       buf.writeNullable(this.hivePos, (PacketEncoder)BlockPos.PACKET_CODEC);
/* 65 */       buf.writeNullable(this.flowerPos, (PacketEncoder)BlockPos.PACKET_CODEC);
/* 66 */       buf.writeInt(this.travelTicks);
/* 67 */       buf.writeCollection(this.goals, PacketByteBuf::writeString);
/* 68 */       buf.writeCollection(this.disallowedHives, (PacketEncoder)BlockPos.PACKET_CODEC);
/*    */     }
/*    */     
/*    */     public boolean isHiveAt(BlockPos pos) {
/* 72 */       return Objects.equals(pos, this.hivePos);
/*    */     }
/*    */     
/*    */     public String getName() {
/* 76 */       return NameGenerator.name(this.uuid);
/*    */     }
/*    */     
/*    */     public String toString() {
/* 80 */       return getName();
/*    */     }
/*    */     
/*    */     public Bee(UUID uuid, int entityId, Vec3d vec3d, @Nullable Path path, @Nullable BlockPos hive, @Nullable BlockPos flower, int travelTicks, Set<String> set, List<BlockPos> list) {
/*    */       this.uuid = uuid;
/*    */       this.entityId = entityId;
/*    */       this.pos = vec3d;
/*    */       this.path = path;
/*    */       this.hivePos = hive;
/*    */       this.flowerPos = flower;
/*    */       this.travelTicks = travelTicks;
/*    */       this.goals = set;
/*    */       this.disallowedHives = list;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugBeeCustomPayload$Bee;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugBeeCustomPayload$Bee;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugBeeCustomPayload$Bee;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugBeeCustomPayload$Bee;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public UUID uuid() {
/*    */       return this.uuid;
/*    */     }
/*    */     
/*    */     public int entityId() {
/*    */       return this.entityId;
/*    */     }
/*    */     
/*    */     public Vec3d pos() {
/*    */       return this.pos;
/*    */     }
/*    */     
/*    */     @Nullable
/*    */     public Path path() {
/*    */       return this.path;
/*    */     }
/*    */     
/*    */     @Nullable
/*    */     public BlockPos hivePos() {
/*    */       return this.hivePos;
/*    */     }
/*    */     
/*    */     @Nullable
/*    */     public BlockPos flowerPos() {
/*    */       return this.flowerPos;
/*    */     }
/*    */     
/*    */     public int travelTicks() {
/*    */       return this.travelTicks;
/*    */     }
/*    */     
/*    */     public Set<String> goals() {
/*    */       return this.goals;
/*    */     }
/*    */     
/*    */     public List<BlockPos> disallowedHives() {
/*    */       return this.disallowedHives;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\custom\DebugBeeCustomPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */