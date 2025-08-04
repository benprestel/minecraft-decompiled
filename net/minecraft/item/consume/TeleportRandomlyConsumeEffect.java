/*    */ package net.minecraft.item.consume;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.event.GameEvent;
/*    */ 
/*    */ public final class TeleportRandomlyConsumeEffect extends Record implements ConsumeEffect {
/*    */   private final float diameter;
/* 25 */   public static final PacketCodec<RegistryByteBuf, TeleportRandomlyConsumeEffect> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.FLOAT, TeleportRandomlyConsumeEffect::diameter, TeleportRandomlyConsumeEffect::new); private static final float DEFAULT_DIAMETER = 16.0F; public static final MapCodec<TeleportRandomlyConsumeEffect> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codecs.POSITIVE_FLOAT.optionalFieldOf("diameter", Float.valueOf(16.0F)).forGetter(TeleportRandomlyConsumeEffect::diameter)).apply((Applicative)instance, TeleportRandomlyConsumeEffect::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TeleportRandomlyConsumeEffect() {
/* 33 */     this(16.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ConsumeEffect.Type<TeleportRandomlyConsumeEffect> getType() {
/* 38 */     return ConsumeEffect.Type.TELEPORT_RANDOMLY;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean onConsume(World world, ItemStack stack, LivingEntity user) {
/* 43 */     boolean bl = false;
/*    */     
/* 45 */     for (int i = 0; i < 16; i++) {
/* 46 */       double d = user.getX() + (user.getRandom().nextDouble() - 0.5D) * this.diameter;
/*    */       
/* 48 */       double e = MathHelper.clamp(user.getY() + (user.getRandom().nextDouble() - 0.5D) * this.diameter, world.getBottomY(), (world.getBottomY() + ((ServerWorld)world).getLogicalHeight() - 1));
/*    */ 
/*    */ 
/*    */       
/* 52 */       double f = user.getZ() + (user.getRandom().nextDouble() - 0.5D) * this.diameter;
/* 53 */       if (user.hasVehicle()) {
/* 54 */         user.stopRiding();
/*    */       }
/*    */       
/* 57 */       Vec3d vec3d = user.getPos();
/* 58 */       if (user.teleport(d, e, f, true)) {
/* 59 */         SoundCategory soundCategory; SoundEvent soundEvent; world.emitGameEvent((RegistryEntry)GameEvent.TELEPORT, vec3d, GameEvent.Emitter.of((Entity)user));
/*    */ 
/*    */         
/* 62 */         if (user instanceof net.minecraft.entity.passive.FoxEntity) {
/* 63 */           soundEvent = SoundEvents.ENTITY_FOX_TELEPORT;
/* 64 */           soundCategory = SoundCategory.NEUTRAL;
/*    */         } else {
/* 66 */           soundEvent = SoundEvents.ITEM_CHORUS_FRUIT_TELEPORT;
/* 67 */           soundCategory = SoundCategory.PLAYERS;
/*    */         } 
/*    */         
/* 70 */         world.playSound(null, user.getX(), user.getY(), user.getZ(), soundEvent, soundCategory);
/* 71 */         user.onLanding();
/* 72 */         bl = true;
/*    */         
/*    */         break;
/*    */       } 
/*    */     } 
/* 77 */     if (bl && user instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)user;
/* 78 */       playerEntity.clearCurrentExplosion(); }
/*    */ 
/*    */     
/* 81 */     return bl;
/*    */   }
/*    */   
/*    */   public TeleportRandomlyConsumeEffect(float f) {
/*    */     this.diameter = f;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/consume/TeleportRandomlyConsumeEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/consume/TeleportRandomlyConsumeEffect;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/consume/TeleportRandomlyConsumeEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/consume/TeleportRandomlyConsumeEffect;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/consume/TeleportRandomlyConsumeEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/item/consume/TeleportRandomlyConsumeEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public float diameter() {
/*    */     return this.diameter;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\consume\TeleportRandomlyConsumeEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */