/*    */ package net.minecraft.world.event.listener;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.projectile.ProjectileEntity;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.Uuids;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class Vibration extends Record {
/*    */   static {
/* 20 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)GameEvent.CODEC.fieldOf("game_event").forGetter(Vibration::gameEvent), (App)Codec.floatRange(0.0F, Float.MAX_VALUE).fieldOf("distance").forGetter(Vibration::distance), (App)Vec3d.CODEC.fieldOf("pos").forGetter(Vibration::pos), (App)Uuids.INT_STREAM_CODEC.lenientOptionalFieldOf("source").forGetter(()), (App)Uuids.INT_STREAM_CODEC.lenientOptionalFieldOf("projectile_owner").forGetter(())).apply((Applicative)instance, ()));
/*    */   }
/*    */   private final RegistryEntry<GameEvent> gameEvent;
/*    */   private final float distance;
/*    */   private final Vec3d pos;
/*    */   @Nullable
/*    */   private final UUID uuid;
/*    */   @Nullable
/*    */   private final UUID projectileOwnerUuid;
/*    */   @Nullable
/*    */   private final Entity entity;
/*    */   public static final Codec<Vibration> CODEC;
/*    */   
/*    */   public Vibration(RegistryEntry<GameEvent> gameEvent, float distance, Vec3d pos, @Nullable UUID uuid, @Nullable UUID projectileOwnerUuid) {
/* 34 */     this(gameEvent, distance, pos, uuid, projectileOwnerUuid, null);
/*    */   }
/*    */   
/*    */   public Vibration(RegistryEntry<GameEvent> gameEvent, float distance, Vec3d pos, @Nullable Entity entity) {
/* 38 */     this(gameEvent, distance, pos, (entity == null) ? null : entity.getUuid(), getOwnerUuid(entity), entity);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   private static UUID getOwnerUuid(@Nullable Entity entity) {
/* 43 */     if (entity instanceof ProjectileEntity) { ProjectileEntity projectileEntity = (ProjectileEntity)entity; if (projectileEntity.getOwner() != null) return projectileEntity.getOwner().getUuid();  }  return null;
/*    */   }
/*    */   
/*    */   public Optional<Entity> getEntity(ServerWorld world) {
/* 47 */     return Optional.<Entity>ofNullable(this.entity).or(() -> {
/*    */           Objects.requireNonNull(serverWorld);
/*    */           return Optional.<UUID>ofNullable(this.uuid).map(serverWorld::getEntity);
/*    */         }); } public Optional<Entity> getOwner(ServerWorld world) {
/* 51 */     return getEntity(world)
/* 52 */       .filter(entity -> entity instanceof ProjectileEntity)
/* 53 */       .map(entity -> (ProjectileEntity)entity)
/* 54 */       .map(ProjectileEntity::getOwner)
/* 55 */       .or(() -> {
/*    */           Objects.requireNonNull(serverWorld);
/*    */           return Optional.<UUID>ofNullable(this.projectileOwnerUuid).map(serverWorld::getEntity);
/*    */         });
/*    */   }
/*    */   
/*    */   public Vibration(RegistryEntry<GameEvent> registryEntry, float f, Vec3d vec3d, @Nullable UUID uUID, @Nullable UUID uUID2, @Nullable Entity entity) {
/*    */     this.gameEvent = registryEntry;
/*    */     this.distance = f;
/*    */     this.pos = vec3d;
/*    */     this.uuid = uUID;
/*    */     this.projectileOwnerUuid = uUID2;
/*    */     this.entity = entity;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/event/listener/Vibration;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/event/listener/Vibration;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/event/listener/Vibration;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/world/event/listener/Vibration;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/event/listener/Vibration;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/world/event/listener/Vibration;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryEntry<GameEvent> gameEvent() {
/*    */     return this.gameEvent;
/*    */   }
/*    */   
/*    */   public float distance() {
/*    */     return this.distance;
/*    */   }
/*    */   
/*    */   public Vec3d pos() {
/*    */     return this.pos;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public UUID uuid() {
/*    */     return this.uuid;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public UUID projectileOwnerUuid() {
/*    */     return this.projectileOwnerUuid;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Entity entity() {
/*    */     return this.entity;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\listener\Vibration.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */