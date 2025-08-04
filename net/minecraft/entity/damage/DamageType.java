/*    */ package net.minecraft.entity.damage;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public final class DamageType extends Record {
/*    */   private final String msgId;
/*    */   private final DamageScaling scaling;
/*    */   private final float exhaustion;
/* 14 */   public static final Codec<RegistryEntry<DamageType>> ENTRY_CODEC = (Codec<RegistryEntry<DamageType>>)RegistryFixedCodec.of(RegistryKeys.DAMAGE_TYPE); private final DamageEffects effects; private final DeathMessageType deathMessageType; public static final Codec<DamageType> CODEC; public static final PacketCodec<RegistryByteBuf, RegistryEntry<DamageType>> ENTRY_PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.DAMAGE_TYPE); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("message_id").forGetter(DamageType::msgId), (App)DamageScaling.CODEC.fieldOf("scaling").forGetter(DamageType::scaling), (App)Codec.FLOAT.fieldOf("exhaustion").forGetter(DamageType::exhaustion), (App)DamageEffects.CODEC.optionalFieldOf("effects", DamageEffects.HURT).forGetter(DamageType::effects), (App)DeathMessageType.CODEC.optionalFieldOf("death_message_type", DeathMessageType.DEFAULT).forGetter(DamageType::deathMessageType)).apply((Applicative)instance, DamageType::new)); }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public DamageType(String msgId, DamageScaling scaling, float exhaustion) {
/* 27 */     this(msgId, scaling, exhaustion, DamageEffects.HURT, DeathMessageType.DEFAULT);
/*    */   }
/*    */   
/*    */   public DamageType(String msgId, DamageScaling scaling, float exhaustion, DamageEffects effects) {
/* 31 */     this(msgId, scaling, exhaustion, effects, DeathMessageType.DEFAULT);
/*    */   }
/*    */   
/*    */   public DamageType(String msgId, float exhaustion, DamageEffects effects) {
/* 35 */     this(msgId, DamageScaling.WHEN_CAUSED_BY_LIVING_NON_PLAYER, exhaustion, effects);
/*    */   }
/*    */   
/*    */   public DamageType(String msgId, float exhaustion) {
/* 39 */     this(msgId, DamageScaling.WHEN_CAUSED_BY_LIVING_NON_PLAYER, exhaustion);
/*    */   }
/*    */   
/*    */   public DamageType(String string, DamageScaling damageScaling, float f, DamageEffects damageEffects, DeathMessageType deathMessageType) {
/*    */     this.msgId = string;
/*    */     this.scaling = damageScaling;
/*    */     this.exhaustion = f;
/*    */     this.effects = damageEffects;
/*    */     this.deathMessageType = deathMessageType;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/entity/damage/DamageType;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/damage/DamageType;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/damage/DamageType;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/entity/damage/DamageType;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/entity/damage/DamageType;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/entity/damage/DamageType;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String msgId() {
/*    */     return this.msgId;
/*    */   }
/*    */   
/*    */   public DamageScaling scaling() {
/*    */     return this.scaling;
/*    */   }
/*    */   
/*    */   public float exhaustion() {
/*    */     return this.exhaustion;
/*    */   }
/*    */   
/*    */   public DamageEffects effects() {
/*    */     return this.effects;
/*    */   }
/*    */   
/*    */   public DeathMessageType deathMessageType() {
/*    */     return this.deathMessageType;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\damage\DamageType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */