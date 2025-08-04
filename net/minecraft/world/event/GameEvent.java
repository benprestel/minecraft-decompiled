/*     */ package net.minecraft.world.event;
/*     */ import com.mojang.serialization.Codec;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.event.listener.GameEventListener;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class GameEvent extends Record {
/*     */   private final int notificationRadius;
/*     */   public static final RegistryEntry.Reference<GameEvent> BLOCK_ACTIVATE = register("block_activate");
/*     */   public static final RegistryEntry.Reference<GameEvent> BLOCK_ATTACH = register("block_attach");
/*     */   public static final RegistryEntry.Reference<GameEvent> BLOCK_CHANGE = register("block_change");
/*     */   public static final RegistryEntry.Reference<GameEvent> BLOCK_CLOSE = register("block_close");
/*     */   public static final RegistryEntry.Reference<GameEvent> BLOCK_DEACTIVATE = register("block_deactivate");
/*     */   public static final RegistryEntry.Reference<GameEvent> BLOCK_DESTROY = register("block_destroy");
/*     */   public static final RegistryEntry.Reference<GameEvent> BLOCK_DETACH = register("block_detach");
/*     */   public static final RegistryEntry.Reference<GameEvent> BLOCK_OPEN = register("block_open");
/*     */   public static final RegistryEntry.Reference<GameEvent> BLOCK_PLACE = register("block_place");
/*     */   public static final RegistryEntry.Reference<GameEvent> CONTAINER_CLOSE = register("container_close");
/*     */   public static final RegistryEntry.Reference<GameEvent> CONTAINER_OPEN = register("container_open");
/*     */   public static final RegistryEntry.Reference<GameEvent> DRINK = register("drink");
/*     */   public static final RegistryEntry.Reference<GameEvent> EAT = register("eat");
/*     */   public static final RegistryEntry.Reference<GameEvent> ELYTRA_GLIDE = register("elytra_glide");
/*     */   public static final RegistryEntry.Reference<GameEvent> ENTITY_DAMAGE = register("entity_damage");
/*     */   public static final RegistryEntry.Reference<GameEvent> ENTITY_DIE = register("entity_die");
/*     */   public static final RegistryEntry.Reference<GameEvent> ENTITY_DISMOUNT = register("entity_dismount");
/*     */   public static final RegistryEntry.Reference<GameEvent> ENTITY_INTERACT = register("entity_interact");
/*     */   public static final RegistryEntry.Reference<GameEvent> ENTITY_MOUNT = register("entity_mount");
/*     */   public static final RegistryEntry.Reference<GameEvent> ENTITY_PLACE = register("entity_place");
/*     */   public static final RegistryEntry.Reference<GameEvent> ENTITY_ACTION = register("entity_action");
/*     */   public static final RegistryEntry.Reference<GameEvent> EQUIP = register("equip");
/*     */   public static final RegistryEntry.Reference<GameEvent> EXPLODE = register("explode");
/*     */   public static final RegistryEntry.Reference<GameEvent> FLAP = register("flap");
/*     */   public static final RegistryEntry.Reference<GameEvent> FLUID_PICKUP = register("fluid_pickup");
/*     */   public static final RegistryEntry.Reference<GameEvent> FLUID_PLACE = register("fluid_place");
/*     */   public static final RegistryEntry.Reference<GameEvent> HIT_GROUND = register("hit_ground");
/*     */   public static final RegistryEntry.Reference<GameEvent> INSTRUMENT_PLAY = register("instrument_play");
/*     */   public static final RegistryEntry.Reference<GameEvent> ITEM_INTERACT_FINISH = register("item_interact_finish");
/*     */   public static final RegistryEntry.Reference<GameEvent> ITEM_INTERACT_START = register("item_interact_start");
/*     */   public static final RegistryEntry.Reference<GameEvent> JUKEBOX_PLAY = register("jukebox_play", 10);
/*     */   public static final RegistryEntry.Reference<GameEvent> JUKEBOX_STOP_PLAY = register("jukebox_stop_play", 10);
/*     */   public static final RegistryEntry.Reference<GameEvent> LIGHTNING_STRIKE = register("lightning_strike");
/*     */   public static final RegistryEntry.Reference<GameEvent> NOTE_BLOCK_PLAY = register("note_block_play");
/*     */   public static final RegistryEntry.Reference<GameEvent> PRIME_FUSE = register("prime_fuse");
/*     */   public static final RegistryEntry.Reference<GameEvent> PROJECTILE_LAND = register("projectile_land");
/*     */   public static final RegistryEntry.Reference<GameEvent> PROJECTILE_SHOOT = register("projectile_shoot");
/*     */   public static final RegistryEntry.Reference<GameEvent> SCULK_SENSOR_TENDRILS_CLICKING = register("sculk_sensor_tendrils_clicking");
/*     */   public static final RegistryEntry.Reference<GameEvent> SHEAR = register("shear");
/*     */   public static final RegistryEntry.Reference<GameEvent> SHRIEK = register("shriek", 32);
/*     */   public static final RegistryEntry.Reference<GameEvent> SPLASH = register("splash");
/*     */   public static final RegistryEntry.Reference<GameEvent> STEP = register("step");
/*     */   public static final RegistryEntry.Reference<GameEvent> SWIM = register("swim");
/*     */   public static final RegistryEntry.Reference<GameEvent> TELEPORT = register("teleport");
/*     */   public static final RegistryEntry.Reference<GameEvent> UNEQUIP = register("unequip");
/*     */   public static final RegistryEntry.Reference<GameEvent> RESONATE_1 = register("resonate_1");
/*     */   public static final RegistryEntry.Reference<GameEvent> RESONATE_2 = register("resonate_2");
/*     */   public static final RegistryEntry.Reference<GameEvent> RESONATE_3 = register("resonate_3");
/*     */   public static final RegistryEntry.Reference<GameEvent> RESONATE_4 = register("resonate_4");
/*     */   public static final RegistryEntry.Reference<GameEvent> RESONATE_5 = register("resonate_5");
/*     */   public static final RegistryEntry.Reference<GameEvent> RESONATE_6 = register("resonate_6");
/*     */   public static final RegistryEntry.Reference<GameEvent> RESONATE_7 = register("resonate_7");
/*     */   public static final RegistryEntry.Reference<GameEvent> RESONATE_8 = register("resonate_8");
/*     */   public static final RegistryEntry.Reference<GameEvent> RESONATE_9 = register("resonate_9");
/*     */   public static final RegistryEntry.Reference<GameEvent> RESONATE_10 = register("resonate_10");
/*     */   public static final RegistryEntry.Reference<GameEvent> RESONATE_11 = register("resonate_11");
/*     */   public static final RegistryEntry.Reference<GameEvent> RESONATE_12 = register("resonate_12");
/*     */   public static final RegistryEntry.Reference<GameEvent> RESONATE_13 = register("resonate_13");
/*     */   public static final RegistryEntry.Reference<GameEvent> RESONATE_14 = register("resonate_14");
/*     */   public static final RegistryEntry.Reference<GameEvent> RESONATE_15 = register("resonate_15");
/*     */   public static final int DEFAULT_RANGE = 16;
/*     */   public static final Codec<RegistryEntry<GameEvent>> CODEC = (Codec<RegistryEntry<GameEvent>>)RegistryFixedCodec.of(RegistryKeys.GAME_EVENT);
/*     */   
/*     */   public GameEvent(int range) {
/*     */     this.notificationRadius = range;
/*     */   }
/*     */   
/*     */   public static RegistryEntry<GameEvent> registerAndGetDefault(Registry<GameEvent> registry) {
/*  81 */     return (RegistryEntry<GameEvent>)BLOCK_ACTIVATE;
/*     */   } public int notificationRadius() {
/*     */     return this.notificationRadius;
/*     */   } private static RegistryEntry.Reference<GameEvent> register(String id) {
/*  85 */     return register(id, 16);
/*     */   }
/*     */   
/*     */   private static RegistryEntry.Reference<GameEvent> register(String id, int range) {
/*  89 */     return Registry.registerReference((Registry)Registries.GAME_EVENT, Identifier.ofVanilla(id), new GameEvent(range));
/*     */   }
/*     */   public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/event/GameEvent;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/event/GameEvent; } public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/event/GameEvent;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/event/GameEvent; } public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/event/GameEvent;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/world/event/GameEvent;
/*     */     //   0	8	1	object	Ljava/lang/Object; } public static final class Emitter extends Record
/*     */   {
/*     */     @Nullable
/*  94 */     private final Entity sourceEntity; public static Emitter of(@Nullable Entity sourceEntity) { return new Emitter(sourceEntity, null); }
/*     */     @Nullable
/*     */     private final BlockState affectedState; public Emitter(@Nullable Entity entity, @Nullable BlockState blockState) { this.sourceEntity = entity;
/*     */       this.affectedState = blockState; } public static Emitter of(@Nullable BlockState affectedState) {
/*  98 */       return new Emitter(null, affectedState);
/*     */     }
/*     */     
/*     */     public static Emitter of(@Nullable Entity sourceEntity, @Nullable BlockState affectedState) {
/* 102 */       return new Emitter(sourceEntity, affectedState);
/*     */     } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/event/GameEvent$Emitter;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/event/GameEvent$Emitter; } public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/event/GameEvent$Emitter;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/event/GameEvent$Emitter;
/*     */     } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/event/GameEvent$Emitter;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/event/GameEvent$Emitter;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } @Nullable
/*     */     public Entity sourceEntity() {
/*     */       return this.sourceEntity;
/*     */     } @Nullable
/*     */     public BlockState affectedState() {
/*     */       return this.affectedState;
/*     */     } } public static final class Message implements Comparable<Message> { private final RegistryEntry<GameEvent> event; private final Vec3d emitterPos; private final GameEvent.Emitter emitter; private final GameEventListener listener; private final double distanceTraveled; public Message(RegistryEntry<GameEvent> event, Vec3d emitterPos, GameEvent.Emitter emitter, GameEventListener listener, Vec3d listenerPos) {
/* 114 */       this.event = event;
/* 115 */       this.emitterPos = emitterPos;
/* 116 */       this.emitter = emitter;
/* 117 */       this.listener = listener;
/* 118 */       this.distanceTraveled = emitterPos.squaredDistanceTo(listenerPos);
/*     */     }
/*     */     
/*     */     public int compareTo(Message message) {
/* 122 */       return Double.compare(this.distanceTraveled, message.distanceTraveled);
/*     */     }
/*     */     
/*     */     public RegistryEntry<GameEvent> getEvent() {
/* 126 */       return this.event;
/*     */     }
/*     */     
/*     */     public Vec3d getEmitterPos() {
/* 130 */       return this.emitterPos;
/*     */     }
/*     */     
/*     */     public GameEvent.Emitter getEmitter() {
/* 134 */       return this.emitter;
/*     */     }
/*     */     
/*     */     public GameEventListener getListener() {
/* 138 */       return this.listener;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\event\GameEvent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */