/*     */ package net.minecraft.network.packet.c2s.play;
/*     */ 
/*     */ import net.minecraft.block.entity.StructureBlockBlockEntity;
/*     */ import net.minecraft.block.enums.StructureBlockMode;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketDecoder;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.PacketType;
/*     */ import net.minecraft.network.packet.PlayPackets;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UpdateStructureBlockC2SPacket
/*     */   implements Packet<ServerPlayPacketListener>
/*     */ {
/*     */   public static final PacketCodec<PacketByteBuf, UpdateStructureBlockC2SPacket> CODEC = Packet.createCodec(UpdateStructureBlockC2SPacket::write, UpdateStructureBlockC2SPacket::new);
/*     */   private static final int IGNORE_ENTITIES_MASK = 1;
/*     */   private static final int SHOW_AIR_MASK = 2;
/*     */   private static final int SHOW_BOUNDING_BOX_MASK = 4;
/*     */   private static final int STRICT_MASK = 8;
/*     */   private final BlockPos pos;
/*     */   private final StructureBlockBlockEntity.Action action;
/*     */   private final StructureBlockMode mode;
/*     */   private final String templateName;
/*     */   private final BlockPos offset;
/*     */   private final Vec3i size;
/*     */   private final BlockMirror mirror;
/*     */   private final BlockRotation rotation;
/*     */   private final String metadata;
/*     */   private final boolean ignoreEntities;
/*     */   private final boolean strict;
/*     */   private final boolean showAir;
/*     */   private final boolean showBoundingBox;
/*     */   private final float integrity;
/*     */   private final long seed;
/*     */   
/*     */   public UpdateStructureBlockC2SPacket(BlockPos pos, StructureBlockBlockEntity.Action action, StructureBlockMode mode, String templateName, BlockPos offset, Vec3i size, BlockMirror mirror, BlockRotation rotation, String metadata, boolean ignoreEntities, boolean strict, boolean showAir, boolean showBoundingBox, float integrity, long seed) {
/*  58 */     this.pos = pos;
/*  59 */     this.action = action;
/*  60 */     this.mode = mode;
/*  61 */     this.templateName = templateName;
/*  62 */     this.offset = offset;
/*  63 */     this.size = size;
/*  64 */     this.mirror = mirror;
/*  65 */     this.rotation = rotation;
/*  66 */     this.metadata = metadata;
/*  67 */     this.ignoreEntities = ignoreEntities;
/*  68 */     this.strict = strict;
/*  69 */     this.showAir = showAir;
/*  70 */     this.showBoundingBox = showBoundingBox;
/*  71 */     this.integrity = integrity;
/*  72 */     this.seed = seed;
/*     */   }
/*     */   
/*     */   private UpdateStructureBlockC2SPacket(PacketByteBuf buf) {
/*  76 */     this.pos = buf.readBlockPos();
/*  77 */     this.action = (StructureBlockBlockEntity.Action)buf.readEnumConstant(StructureBlockBlockEntity.Action.class);
/*  78 */     this.mode = (StructureBlockMode)buf.readEnumConstant(StructureBlockMode.class);
/*  79 */     this.templateName = buf.readString();
/*  80 */     int i = 48;
/*  81 */     this.offset = new BlockPos(MathHelper.clamp(buf.readByte(), -48, 48), MathHelper.clamp(buf.readByte(), -48, 48), MathHelper.clamp(buf.readByte(), -48, 48));
/*  82 */     int j = 48;
/*  83 */     this.size = new Vec3i(MathHelper.clamp(buf.readByte(), 0, 48), MathHelper.clamp(buf.readByte(), 0, 48), MathHelper.clamp(buf.readByte(), 0, 48));
/*  84 */     this.mirror = (BlockMirror)buf.readEnumConstant(BlockMirror.class);
/*  85 */     this.rotation = (BlockRotation)buf.readEnumConstant(BlockRotation.class);
/*  86 */     this.metadata = buf.readString(128);
/*  87 */     this.integrity = MathHelper.clamp(buf.readFloat(), 0.0F, 1.0F);
/*  88 */     this.seed = buf.readVarLong();
/*  89 */     int k = buf.readByte();
/*  90 */     this.ignoreEntities = ((k & 0x1) != 0);
/*  91 */     this.strict = ((k & 0x8) != 0);
/*  92 */     this.showAir = ((k & 0x2) != 0);
/*  93 */     this.showBoundingBox = ((k & 0x4) != 0);
/*     */   }
/*     */   
/*     */   private void write(PacketByteBuf buf) {
/*  97 */     buf.writeBlockPos(this.pos);
/*  98 */     buf.writeEnumConstant((Enum)this.action);
/*  99 */     buf.writeEnumConstant((Enum)this.mode);
/* 100 */     buf.writeString(this.templateName);
/* 101 */     buf.writeByte(this.offset.getX());
/* 102 */     buf.writeByte(this.offset.getY());
/* 103 */     buf.writeByte(this.offset.getZ());
/* 104 */     buf.writeByte(this.size.getX());
/* 105 */     buf.writeByte(this.size.getY());
/* 106 */     buf.writeByte(this.size.getZ());
/* 107 */     buf.writeEnumConstant((Enum)this.mirror);
/* 108 */     buf.writeEnumConstant((Enum)this.rotation);
/* 109 */     buf.writeString(this.metadata);
/* 110 */     buf.writeFloat(this.integrity);
/* 111 */     buf.writeVarLong(this.seed);
/* 112 */     int i = 0;
/* 113 */     if (this.ignoreEntities) {
/* 114 */       i |= 0x1;
/*     */     }
/*     */     
/* 117 */     if (this.showAir) {
/* 118 */       i |= 0x2;
/*     */     }
/*     */     
/* 121 */     if (this.showBoundingBox) {
/* 122 */       i |= 0x4;
/*     */     }
/*     */     
/* 125 */     if (this.strict) {
/* 126 */       i |= 0x8;
/*     */     }
/*     */     
/* 129 */     buf.writeByte(i);
/*     */   }
/*     */ 
/*     */   
/*     */   public PacketType<UpdateStructureBlockC2SPacket> getPacketType() {
/* 134 */     return PlayPackets.SET_STRUCTURE_BLOCK;
/*     */   }
/*     */   
/*     */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 138 */     serverPlayPacketListener.onUpdateStructureBlock(this);
/*     */   }
/*     */   
/*     */   public BlockPos getPos() {
/* 142 */     return this.pos;
/*     */   }
/*     */   
/*     */   public StructureBlockBlockEntity.Action getAction() {
/* 146 */     return this.action;
/*     */   }
/*     */   
/*     */   public StructureBlockMode getMode() {
/* 150 */     return this.mode;
/*     */   }
/*     */   
/*     */   public String getTemplateName() {
/* 154 */     return this.templateName;
/*     */   }
/*     */   
/*     */   public BlockPos getOffset() {
/* 158 */     return this.offset;
/*     */   }
/*     */   
/*     */   public Vec3i getSize() {
/* 162 */     return this.size;
/*     */   }
/*     */   
/*     */   public BlockMirror getMirror() {
/* 166 */     return this.mirror;
/*     */   }
/*     */   
/*     */   public BlockRotation getRotation() {
/* 170 */     return this.rotation;
/*     */   }
/*     */   
/*     */   public String getMetadata() {
/* 174 */     return this.metadata;
/*     */   }
/*     */   
/*     */   public boolean shouldIgnoreEntities() {
/* 178 */     return this.ignoreEntities;
/*     */   }
/*     */   
/*     */   public boolean isStrict() {
/* 182 */     return this.strict;
/*     */   }
/*     */   
/*     */   public boolean shouldShowAir() {
/* 186 */     return this.showAir;
/*     */   }
/*     */   
/*     */   public boolean shouldShowBoundingBox() {
/* 190 */     return this.showBoundingBox;
/*     */   }
/*     */   
/*     */   public float getIntegrity() {
/* 194 */     return this.integrity;
/*     */   }
/*     */   
/*     */   public long getSeed() {
/* 198 */     return this.seed;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\UpdateStructureBlockC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */