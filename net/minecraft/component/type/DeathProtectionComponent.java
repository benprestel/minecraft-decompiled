/*    */ package net.minecraft.component.type;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.entity.effect.StatusEffects;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.consume.ClearAllEffectsConsumeEffect;
/*    */ import net.minecraft.item.consume.ConsumeEffect;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ 
/*    */ public final class DeathProtectionComponent extends Record {
/*    */   private final List<ConsumeEffect> deathEffects;
/* 19 */   public static final PacketCodec<RegistryByteBuf, DeathProtectionComponent> PACKET_CODEC = PacketCodec.tuple(ConsumeEffect.PACKET_CODEC.collect(PacketCodecs.toList()), DeathProtectionComponent::deathEffects, DeathProtectionComponent::new); public static final Codec<DeathProtectionComponent> CODEC; public static final DeathProtectionComponent TOTEM_OF_UNDYING = new DeathProtectionComponent((List)List.of(new ClearAllEffectsConsumeEffect(), new ApplyEffectsConsumeEffect(List.of(new StatusEffectInstance(StatusEffects.REGENERATION, 900, 1), new StatusEffectInstance(StatusEffects.ABSORPTION, 100, 1), new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 800, 0))))); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)ConsumeEffect.CODEC.listOf().optionalFieldOf("death_effects", List.of()).forGetter(DeathProtectionComponent::deathEffects)).apply((Applicative)instance, DeathProtectionComponent::new)); }
/*    */ 
/*    */   
/*    */   public List<ConsumeEffect> deathEffects() {
/*    */     return this.deathEffects;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/DeathProtectionComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/DeathProtectionComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/DeathProtectionComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/DeathProtectionComponent;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/DeathProtectionComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/DeathProtectionComponent;
/*    */   }
/*    */   
/*    */   public void applyDeathEffects(ItemStack stack, LivingEntity entity) {
/* 39 */     for (ConsumeEffect consumeEffect : this.deathEffects)
/* 40 */       consumeEffect.onConsume(entity.getWorld(), stack, entity); 
/*    */   }
/*    */   
/*    */   public DeathProtectionComponent(List<ConsumeEffect> list) {
/*    */     this.deathEffects = list;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\DeathProtectionComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */