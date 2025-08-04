/*     */ package net.minecraft.network.packet.s2c.custom;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketDecoder;
/*     */ import net.minecraft.network.codec.PacketEncoder;
/*     */ import net.minecraft.network.packet.CustomPayload;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class DebugBrainCustomPayload extends Record implements CustomPayload {
/*     */   private final Brain brainDump;
/*     */   public static final PacketCodec<PacketByteBuf, DebugBrainCustomPayload> CODEC = CustomPayload.codecOf(DebugBrainCustomPayload::write, DebugBrainCustomPayload::new);
/*     */   public static final CustomPayload.Id<DebugBrainCustomPayload> ID = CustomPayload.id("debug/brain");
/*     */   
/*     */   private DebugBrainCustomPayload(PacketByteBuf buf) {
/*  22 */     this(new Brain(buf));
/*     */   } public DebugBrainCustomPayload(Brain brain) {
/*     */     this.brainDump = brain;
/*     */   } private void write(PacketByteBuf buf) {
/*  26 */     this.brainDump.write(buf);
/*     */   }
/*     */ 
/*     */   
/*     */   public CustomPayload.Id<DebugBrainCustomPayload> getId() {
/*  31 */     return ID;
/*     */   }
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugBrainCustomPayload;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugBrainCustomPayload;
/*     */   }
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugBrainCustomPayload;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugBrainCustomPayload;
/*     */   }
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugBrainCustomPayload;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugBrainCustomPayload;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   public Brain brainDump() {
/*     */     return this.brainDump;
/*     */   }
/*     */   public static final class Brain extends Record { private final UUID uuid; private final int entityId;
/*     */     private final String name;
/*     */     private final String profession;
/*     */     private final int experience;
/*     */     private final float health;
/*     */     private final float maxHealth;
/*     */     private final Vec3d pos;
/*     */     private final String inventory;
/*     */     
/*     */     public Brain(PacketByteBuf buf) {
/*  55 */       this(buf
/*  56 */           .readUuid(), buf
/*  57 */           .readInt(), buf
/*  58 */           .readString(), buf
/*  59 */           .readString(), buf
/*  60 */           .readInt(), buf
/*  61 */           .readFloat(), buf
/*  62 */           .readFloat(), buf
/*  63 */           .readVec3d(), buf
/*  64 */           .readString(), (Path)buf
/*  65 */           .readNullable(Path::fromBuf), buf
/*  66 */           .readBoolean(), buf
/*  67 */           .readInt(), buf
/*  68 */           .readList(PacketByteBuf::readString), buf
/*  69 */           .readList(PacketByteBuf::readString), buf
/*  70 */           .readList(PacketByteBuf::readString), buf
/*  71 */           .readList(PacketByteBuf::readString), (Set<BlockPos>)buf
/*  72 */           .readCollection(java.util.HashSet::new, (PacketDecoder)BlockPos.PACKET_CODEC), (Set<BlockPos>)buf
/*  73 */           .readCollection(java.util.HashSet::new, (PacketDecoder)BlockPos.PACKET_CODEC));
/*     */     }
/*     */     @Nullable
/*     */     private final Path path; private final boolean wantsGolem; private final int angerLevel; private final List<String> possibleActivities; private final List<String> runningTasks; private final List<String> memories; private final List<String> gossips; private final Set<BlockPos> pois; private final Set<BlockPos> potentialPois;
/*     */     public void write(PacketByteBuf buf) {
/*  78 */       buf.writeUuid(this.uuid);
/*  79 */       buf.writeInt(this.entityId);
/*  80 */       buf.writeString(this.name);
/*  81 */       buf.writeString(this.profession);
/*  82 */       buf.writeInt(this.experience);
/*  83 */       buf.writeFloat(this.health);
/*  84 */       buf.writeFloat(this.maxHealth);
/*  85 */       buf.writeVec3d(this.pos);
/*  86 */       buf.writeString(this.inventory);
/*  87 */       buf.writeNullable(this.path, (buf, path) -> path.toBuf(buf));
/*  88 */       buf.writeBoolean(this.wantsGolem);
/*  89 */       buf.writeInt(this.angerLevel);
/*  90 */       buf.writeCollection(this.possibleActivities, PacketByteBuf::writeString);
/*  91 */       buf.writeCollection(this.runningTasks, PacketByteBuf::writeString);
/*  92 */       buf.writeCollection(this.memories, PacketByteBuf::writeString);
/*  93 */       buf.writeCollection(this.gossips, PacketByteBuf::writeString);
/*  94 */       buf.writeCollection(this.pois, (PacketEncoder)BlockPos.PACKET_CODEC);
/*  95 */       buf.writeCollection(this.potentialPois, (PacketEncoder)BlockPos.PACKET_CODEC);
/*     */     }
/*     */     
/*     */     public boolean isPointOfInterest(BlockPos pos) {
/*  99 */       return this.pois.contains(pos);
/*     */     }
/*     */     
/*     */     public boolean isPotentialJobSite(BlockPos pos) {
/* 103 */       return this.potentialPois.contains(pos);
/*     */     }
/*     */     
/*     */     public Brain(UUID uuid, int entityId, String name, String profession, int xp, float health, float maxHealth, Vec3d vec3d, String string, @Nullable Path path, boolean wantsGolem, int angerLevel, List<String> list, List<String> list2, List<String> list3, List<String> list4, Set<BlockPos> set, Set<BlockPos> set2) {
/*     */       this.uuid = uuid;
/*     */       this.entityId = entityId;
/*     */       this.name = name;
/*     */       this.profession = profession;
/*     */       this.experience = xp;
/*     */       this.health = health;
/*     */       this.maxHealth = maxHealth;
/*     */       this.pos = vec3d;
/*     */       this.inventory = string;
/*     */       this.path = path;
/*     */       this.wantsGolem = wantsGolem;
/*     */       this.angerLevel = angerLevel;
/*     */       this.possibleActivities = list;
/*     */       this.runningTasks = list2;
/*     */       this.memories = list3;
/*     */       this.gossips = list4;
/*     */       this.pois = set;
/*     */       this.potentialPois = set2;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugBrainCustomPayload$Brain;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugBrainCustomPayload$Brain;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugBrainCustomPayload$Brain;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugBrainCustomPayload$Brain;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugBrainCustomPayload$Brain;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugBrainCustomPayload$Brain;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public UUID uuid() {
/*     */       return this.uuid;
/*     */     }
/*     */     
/*     */     public int entityId() {
/*     */       return this.entityId;
/*     */     }
/*     */     
/*     */     public String name() {
/*     */       return this.name;
/*     */     }
/*     */     
/*     */     public String profession() {
/*     */       return this.profession;
/*     */     }
/*     */     
/*     */     public int experience() {
/*     */       return this.experience;
/*     */     }
/*     */     
/*     */     public float health() {
/*     */       return this.health;
/*     */     }
/*     */     
/*     */     public float maxHealth() {
/*     */       return this.maxHealth;
/*     */     }
/*     */     
/*     */     public Vec3d pos() {
/*     */       return this.pos;
/*     */     }
/*     */     
/*     */     public String inventory() {
/*     */       return this.inventory;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public Path path() {
/*     */       return this.path;
/*     */     }
/*     */     
/*     */     public boolean wantsGolem() {
/*     */       return this.wantsGolem;
/*     */     }
/*     */     
/*     */     public int angerLevel() {
/*     */       return this.angerLevel;
/*     */     }
/*     */     
/*     */     public List<String> possibleActivities() {
/*     */       return this.possibleActivities;
/*     */     }
/*     */     
/*     */     public List<String> runningTasks() {
/*     */       return this.runningTasks;
/*     */     }
/*     */     
/*     */     public List<String> memories() {
/*     */       return this.memories;
/*     */     }
/*     */     
/*     */     public List<String> gossips() {
/*     */       return this.gossips;
/*     */     }
/*     */     
/*     */     public Set<BlockPos> pois() {
/*     */       return this.pois;
/*     */     }
/*     */     
/*     */     public Set<BlockPos> potentialPois() {
/*     */       return this.potentialPois;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\custom\DebugBrainCustomPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */