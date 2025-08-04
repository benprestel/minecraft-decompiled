/*    */ package net.minecraft.world.event;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.Optional;
/*    */ import java.util.UUID;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.Uuids;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class EntityPositionSource implements PositionSource {
/*    */   static {
/* 21 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Uuids.INT_STREAM_CODEC.fieldOf("source_entity").forGetter(EntityPositionSource::getUuid), (App)Codec.FLOAT.fieldOf("y_offset").orElse(Float.valueOf(0.0F)).forGetter(())).apply((Applicative)instance, ())); PACKET_CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, EntityPositionSource::getEntityId, PacketCodecs.FLOAT, source -> Float.valueOf(source.yOffset), (entityId, yOffset) -> new EntityPositionSource(Either.right(Either.right(entityId)), yOffset.floatValue()));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<EntityPositionSource> CODEC;
/*    */ 
/*    */   
/*    */   public static final PacketCodec<ByteBuf, EntityPositionSource> PACKET_CODEC;
/*    */ 
/*    */   
/*    */   private Either<Entity, Either<UUID, Integer>> source;
/*    */   
/*    */   private final float yOffset;
/*    */ 
/*    */   
/*    */   public EntityPositionSource(Entity entity, float yOffset) {
/* 38 */     this(Either.left(entity), yOffset);
/*    */   }
/*    */   
/*    */   private EntityPositionSource(Either<Entity, Either<UUID, Integer>> source, float yOffset) {
/* 42 */     this.source = source;
/* 43 */     this.yOffset = yOffset;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<Vec3d> getPos(World world) {
/* 48 */     if (this.source.left().isEmpty()) {
/* 49 */       findEntityInWorld(world);
/*    */     }
/*    */     
/* 52 */     return this.source.left().map(entity -> entity.getPos().add(0.0D, this.yOffset, 0.0D));
/*    */   }
/*    */   
/*    */   private void findEntityInWorld(World world) {
/* 56 */     ((Optional)this.source.map(Optional::of, entityId -> {
/*    */           Objects.requireNonNull(world);
/*    */ 
/*    */ 
/*    */ 
/*    */           
/*    */           return Optional.ofNullable((Entity)entityId.map((), world::getEntityById));
/* 63 */         })).ifPresent(entity -> this.source = Either.left(entity));
/*    */   }
/*    */   
/*    */   private UUID getUuid() {
/* 67 */     return (UUID)this.source.map(Entity::getUuid, entityId -> (UUID)entityId.map(Function.identity(), ()));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private int getEntityId() {
/* 73 */     return ((Integer)this.source.map(Entity::getId, entityId -> (Integer)entityId.map((), Function.identity()))).intValue();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public PositionSourceType<EntityPositionSource> getType() {
/* 80 */     return PositionSourceType.ENTITY;
/*    */   }
/*    */   
/*    */   public static class Type
/*    */     implements PositionSourceType<EntityPositionSource> {
/*    */     public MapCodec<EntityPositionSource> getCodec() {
/* 86 */       return EntityPositionSource.CODEC;
/*    */     }
/*    */ 
/*    */     
/*    */     public PacketCodec<ByteBuf, EntityPositionSource> getPacketCodec() {
/* 91 */       return EntityPositionSource.PACKET_CODEC;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\EntityPositionSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */