/*     */ package net.minecraft.world.waypoint;
/*     */ 
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.Objects;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.network.PacketByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketDecoder;
/*     */ import net.minecraft.network.codec.PacketEncoder;
/*     */ import net.minecraft.network.encoding.VarInts;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
/*     */ import org.apache.commons.lang3.function.TriFunction;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public abstract class TrackedWaypoint implements Waypoint {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static PacketCodec<ByteBuf, TrackedWaypoint> PACKET_CODEC = PacketCodec.of(TrackedWaypoint::writeBuf, TrackedWaypoint::fromBuf);
/*     */   
/*     */   TrackedWaypoint(Either<UUID, String> source, Waypoint.Config config, Type type) {
/*  28 */     this.source = source;
/*  29 */     this.config = config;
/*  30 */     this.type = type;
/*     */   }
/*     */   protected final Either<UUID, String> source; private final Waypoint.Config config; private final Type type;
/*     */   public Either<UUID, String> getSource() {
/*  34 */     return this.source;
/*     */   }
/*     */   
/*     */   public abstract void handleUpdate(TrackedWaypoint paramTrackedWaypoint);
/*     */   
/*     */   public void writeBuf(ByteBuf buf) {
/*  40 */     PacketByteBuf packetByteBuf = new PacketByteBuf(buf);
/*  41 */     packetByteBuf.writeEither(this.source, (PacketEncoder)Uuids.PACKET_CODEC, PacketByteBuf::writeString);
/*  42 */     Waypoint.Config.PACKET_CODEC.encode(packetByteBuf, this.config);
/*  43 */     packetByteBuf.writeEnumConstant(this.type);
/*  44 */     writeAdditionalDataToBuf(buf);
/*     */   }
/*     */   
/*     */   public abstract void writeAdditionalDataToBuf(ByteBuf paramByteBuf);
/*     */   
/*     */   private static TrackedWaypoint fromBuf(ByteBuf buf) {
/*  50 */     PacketByteBuf packetByteBuf = new PacketByteBuf(buf);
/*  51 */     Either<UUID, String> either = packetByteBuf.readEither((PacketDecoder)Uuids.PACKET_CODEC, PacketByteBuf::readString);
/*  52 */     Waypoint.Config config = (Waypoint.Config)Waypoint.Config.PACKET_CODEC.decode(packetByteBuf);
/*  53 */     Type type = (Type)packetByteBuf.readEnumConstant(Type.class);
/*  54 */     return (TrackedWaypoint)type.factory.apply(either, config, packetByteBuf);
/*     */   }
/*     */   
/*     */   public static TrackedWaypoint ofPos(UUID source, Waypoint.Config config, Vec3i pos) {
/*  58 */     return new Positional(source, config, pos);
/*     */   }
/*     */   
/*     */   public static TrackedWaypoint ofChunk(UUID source, Waypoint.Config config, ChunkPos chunkPos) {
/*  62 */     return new ChunkBased(source, config, chunkPos);
/*     */   }
/*     */   
/*     */   public static TrackedWaypoint ofAzimuth(UUID source, Waypoint.Config config, float azimuth) {
/*  66 */     return new Azimuth(source, config, azimuth);
/*     */   }
/*     */   
/*     */   public static TrackedWaypoint empty(UUID uuid) {
/*  70 */     return new Empty(uuid);
/*     */   }
/*     */   
/*     */   public abstract double getRelativeYaw(World paramWorld, YawProvider paramYawProvider);
/*     */   
/*     */   public abstract Pitch getPitch(World paramWorld, PitchProvider paramPitchProvider);
/*     */   
/*     */   public abstract double squaredDistanceTo(Entity paramEntity);
/*     */   
/*     */   public Waypoint.Config getConfig() {
/*  80 */     return this.config;
/*     */   }
/*     */   
/*     */   private static class Azimuth extends TrackedWaypoint {
/*     */     private float azimuth;
/*     */     
/*     */     public Azimuth(UUID source, Waypoint.Config config, float azimuth) {
/*  87 */       super(Either.left(source), config, TrackedWaypoint.Type.AZIMUTH);
/*  88 */       this.azimuth = azimuth;
/*     */     }
/*     */     
/*     */     public Azimuth(Either<UUID, String> source, Waypoint.Config config, PacketByteBuf buf) {
/*  92 */       super(source, config, TrackedWaypoint.Type.AZIMUTH);
/*  93 */       this.azimuth = buf.readFloat();
/*     */     }
/*     */ 
/*     */     
/*     */     public void handleUpdate(TrackedWaypoint waypoint) {
/*  98 */       if (waypoint instanceof Azimuth) { Azimuth azimuth = (Azimuth)waypoint;
/*  99 */         this.azimuth = azimuth.azimuth; }
/*     */       else
/* 101 */       { TrackedWaypoint.LOGGER.warn("Unsupported Waypoint update operation: {}", waypoint.getClass()); }
/*     */     
/*     */     }
/*     */ 
/*     */     
/*     */     public void writeAdditionalDataToBuf(ByteBuf buf) {
/* 107 */       buf.writeFloat(this.azimuth);
/*     */     }
/*     */ 
/*     */     
/*     */     public double getRelativeYaw(World world, TrackedWaypoint.YawProvider yawProvider) {
/* 112 */       return MathHelper.subtractAngles(yawProvider.getCameraYaw(), this.azimuth * 57.295776F);
/*     */     }
/*     */ 
/*     */     
/*     */     public TrackedWaypoint.Pitch getPitch(World world, TrackedWaypoint.PitchProvider cameraProvider) {
/* 117 */       double d = cameraProvider.getPitch();
/* 118 */       if (d < -1.0D) {
/* 119 */         return TrackedWaypoint.Pitch.DOWN;
/*     */       }
/* 121 */       return (d > 1.0D) ? TrackedWaypoint.Pitch.UP : TrackedWaypoint.Pitch.NONE;
/*     */     }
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
/*     */     public double squaredDistanceTo(Entity receiver) {
/* 316 */       return Double.POSITIVE_INFINITY;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class ChunkBased extends TrackedWaypoint {
/*     */     private ChunkPos chunkPos;
/*     */     
/*     */     public ChunkBased(UUID source, Waypoint.Config config, ChunkPos chunkPos) {
/*     */       super(Either.left(source), config, TrackedWaypoint.Type.CHUNK);
/*     */       this.chunkPos = chunkPos;
/*     */     }
/*     */     
/*     */     public ChunkBased(Either<UUID, String> source, Waypoint.Config config, PacketByteBuf buf) {
/*     */       super(source, config, TrackedWaypoint.Type.CHUNK);
/*     */       this.chunkPos = new ChunkPos(buf.readVarInt(), buf.readVarInt());
/*     */     }
/*     */     
/*     */     public void handleUpdate(TrackedWaypoint waypoint) {
/*     */       if (waypoint instanceof ChunkBased) {
/*     */         ChunkBased chunkBased = (ChunkBased)waypoint;
/*     */         this.chunkPos = chunkBased.chunkPos;
/*     */       } else {
/*     */         TrackedWaypoint.LOGGER.warn("Unsupported Waypoint update operation: {}", waypoint.getClass());
/*     */       } 
/*     */     }
/*     */     
/*     */     public void writeAdditionalDataToBuf(ByteBuf buf) {
/*     */       VarInts.write(buf, this.chunkPos.x);
/*     */       VarInts.write(buf, this.chunkPos.z);
/*     */     }
/*     */     
/*     */     private Vec3d getChunkCenterPos(double y) {
/*     */       return Vec3d.ofCenter((Vec3i)this.chunkPos.getCenterAtY((int)y));
/*     */     }
/*     */     
/*     */     public double getRelativeYaw(World world, TrackedWaypoint.YawProvider yawProvider) {
/*     */       Vec3d vec3d = yawProvider.getCameraPos();
/*     */       Vec3d vec3d2 = vec3d.subtract(getChunkCenterPos(vec3d.getY())).rotateYClockwise();
/*     */       float f = (float)MathHelper.atan2(vec3d2.getZ(), vec3d2.getX()) * 57.295776F;
/*     */       return MathHelper.subtractAngles(yawProvider.getCameraYaw(), f);
/*     */     }
/*     */     
/*     */     public TrackedWaypoint.Pitch getPitch(World world, TrackedWaypoint.PitchProvider cameraProvider) {
/*     */       double d = cameraProvider.getPitch();
/*     */       if (d < -1.0D)
/*     */         return TrackedWaypoint.Pitch.DOWN; 
/*     */       return (d > 1.0D) ? TrackedWaypoint.Pitch.UP : TrackedWaypoint.Pitch.NONE;
/*     */     }
/*     */     
/*     */     public double squaredDistanceTo(Entity receiver) {
/*     */       return receiver.squaredDistanceTo(Vec3d.ofCenter((Vec3i)this.chunkPos.getCenterAtY(receiver.getBlockY())));
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Empty extends TrackedWaypoint {
/*     */     private Empty(Either<UUID, String> source, Waypoint.Config config, PacketByteBuf buf) {
/*     */       super(source, config, TrackedWaypoint.Type.EMPTY);
/*     */     }
/*     */     
/*     */     Empty(UUID source) {
/*     */       super(Either.left(source), Waypoint.Config.DEFAULT, TrackedWaypoint.Type.EMPTY);
/*     */     }
/*     */     
/*     */     public void handleUpdate(TrackedWaypoint waypoint) {}
/*     */     
/*     */     public void writeAdditionalDataToBuf(ByteBuf buf) {}
/*     */     
/*     */     public double getRelativeYaw(World world, TrackedWaypoint.YawProvider yawProvider) {
/*     */       return Double.NaN;
/*     */     }
/*     */     
/*     */     public TrackedWaypoint.Pitch getPitch(World world, TrackedWaypoint.PitchProvider cameraProvider) {
/*     */       return TrackedWaypoint.Pitch.NONE;
/*     */     }
/*     */     
/*     */     public double squaredDistanceTo(Entity receiver) {
/*     */       return Double.POSITIVE_INFINITY;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Positional extends TrackedWaypoint {
/*     */     private Vec3i pos;
/*     */     
/*     */     public Positional(UUID uuid, Waypoint.Config config, Vec3i pos) {
/*     */       super(Either.left(uuid), config, TrackedWaypoint.Type.VEC3I);
/*     */       this.pos = pos;
/*     */     }
/*     */     
/*     */     public Positional(Either<UUID, String> source, Waypoint.Config config, PacketByteBuf buf) {
/*     */       super(source, config, TrackedWaypoint.Type.VEC3I);
/*     */       this.pos = new Vec3i(buf.readVarInt(), buf.readVarInt(), buf.readVarInt());
/*     */     }
/*     */     
/*     */     public void handleUpdate(TrackedWaypoint waypoint) {
/*     */       if (waypoint instanceof Positional) {
/*     */         Positional positional = (Positional)waypoint;
/*     */         this.pos = positional.pos;
/*     */       } else {
/*     */         TrackedWaypoint.LOGGER.warn("Unsupported Waypoint update operation: {}", waypoint.getClass());
/*     */       } 
/*     */     }
/*     */     
/*     */     public void writeAdditionalDataToBuf(ByteBuf buf) {
/*     */       VarInts.write(buf, this.pos.getX());
/*     */       VarInts.write(buf, this.pos.getY());
/*     */       VarInts.write(buf, this.pos.getZ());
/*     */     }
/*     */     
/*     */     private Vec3d getSourcePos(World world) {
/*     */       Objects.requireNonNull(world);
/*     */       return this.source.left().map(world::getEntity).map(entity -> (entity.getBlockPos().getManhattanDistance(this.pos) > 3) ? null : entity.getEyePos()).orElseGet(() -> Vec3d.ofCenter(this.pos));
/*     */     }
/*     */     
/*     */     public double getRelativeYaw(World world, TrackedWaypoint.YawProvider yawProvider) {
/*     */       Vec3d vec3d = yawProvider.getCameraPos().subtract(getSourcePos(world)).rotateYClockwise();
/*     */       float f = (float)MathHelper.atan2(vec3d.getZ(), vec3d.getX()) * 57.295776F;
/*     */       return MathHelper.subtractAngles(yawProvider.getCameraYaw(), f);
/*     */     }
/*     */     
/*     */     public TrackedWaypoint.Pitch getPitch(World world, TrackedWaypoint.PitchProvider cameraProvider) {
/*     */       Vec3d vec3d = cameraProvider.project(getSourcePos(world));
/*     */       boolean bl = (vec3d.z > 1.0D);
/*     */       double d = bl ? -vec3d.y : vec3d.y;
/*     */       if (d < -1.0D)
/*     */         return TrackedWaypoint.Pitch.DOWN; 
/*     */       if (d > 1.0D)
/*     */         return TrackedWaypoint.Pitch.UP; 
/*     */       if (bl) {
/*     */         if (vec3d.y > 0.0D)
/*     */           return TrackedWaypoint.Pitch.UP; 
/*     */         if (vec3d.y < 0.0D)
/*     */           return TrackedWaypoint.Pitch.DOWN; 
/*     */       } 
/*     */       return TrackedWaypoint.Pitch.NONE;
/*     */     }
/*     */     
/*     */     public double squaredDistanceTo(Entity receiver) {
/*     */       return receiver.squaredDistanceTo(Vec3d.ofCenter(this.pos));
/*     */     }
/*     */   }
/*     */   
/*     */   private enum Type {
/*     */     EMPTY((String)Empty::new),
/*     */     VEC3I((String)Positional::new),
/*     */     CHUNK((String)ChunkBased::new),
/*     */     AZIMUTH((String)Azimuth::new);
/*     */     final TriFunction<Either<UUID, String>, Waypoint.Config, PacketByteBuf, TrackedWaypoint> factory;
/*     */     
/*     */     Type(TriFunction<Either<UUID, String>, Waypoint.Config, PacketByteBuf, TrackedWaypoint> factory) {
/*     */       this.factory = factory;
/*     */     }
/*     */   }
/*     */   
/*     */   public static interface YawProvider {
/*     */     float getCameraYaw();
/*     */     
/*     */     Vec3d getCameraPos();
/*     */   }
/*     */   
/*     */   public static interface PitchProvider {
/*     */     Vec3d project(Vec3d param1Vec3d);
/*     */     
/*     */     double getPitch();
/*     */   }
/*     */   
/*     */   public enum Pitch {
/*     */     NONE, UP, DOWN;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\waypoint\TrackedWaypoint.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */