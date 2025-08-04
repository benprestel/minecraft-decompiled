/*    */ package net.minecraft.item.consume;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public final class ApplyEffectsConsumeEffect extends Record implements ConsumeEffect {
/*    */   private final List<StatusEffectInstance> effects;
/* 17 */   public static final PacketCodec<RegistryByteBuf, ApplyEffectsConsumeEffect> PACKET_CODEC = PacketCodec.tuple(StatusEffectInstance.PACKET_CODEC.collect(PacketCodecs.toList()), ApplyEffectsConsumeEffect::effects, PacketCodecs.FLOAT, ApplyEffectsConsumeEffect::probability, ApplyEffectsConsumeEffect::new); private final float probability; public static final MapCodec<ApplyEffectsConsumeEffect> CODEC; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)StatusEffectInstance.CODEC.listOf().fieldOf("effects").forGetter(ApplyEffectsConsumeEffect::effects), (App)Codec.floatRange(0.0F, 1.0F).optionalFieldOf("probability", Float.valueOf(1.0F)).forGetter(ApplyEffectsConsumeEffect::probability)).apply((Applicative)instance, ApplyEffectsConsumeEffect::new)); }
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
/*    */ 
/*    */   
/*    */   public ApplyEffectsConsumeEffect(StatusEffectInstance effect, float probability) {
/* 32 */     this(List.of(effect), probability);
/*    */   }
/*    */   
/*    */   public ApplyEffectsConsumeEffect(List<StatusEffectInstance> effects) {
/* 36 */     this(effects, 1.0F);
/*    */   }
/*    */   
/*    */   public ApplyEffectsConsumeEffect(StatusEffectInstance effect) {
/* 40 */     this(effect, 1.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public ConsumeEffect.Type<ApplyEffectsConsumeEffect> getType() {
/* 45 */     return ConsumeEffect.Type.APPLY_EFFECTS;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean onConsume(World world, ItemStack stack, LivingEntity user) {
/* 50 */     if (user.getRandom().nextFloat() >= this.probability) {
/* 51 */       return false;
/*    */     }
/* 53 */     boolean bl = false;
/*    */     
/* 55 */     for (StatusEffectInstance statusEffectInstance : this.effects) {
/* 56 */       if (user.addStatusEffect(new StatusEffectInstance(statusEffectInstance))) {
/* 57 */         bl = true;
/*    */       }
/*    */     } 
/*    */     
/* 61 */     return bl;
/*    */   }
/*    */   
/*    */   public ApplyEffectsConsumeEffect(List<StatusEffectInstance> list, float f) {
/*    */     this.effects = list;
/*    */     this.probability = f;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/consume/ApplyEffectsConsumeEffect;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/consume/ApplyEffectsConsumeEffect;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/consume/ApplyEffectsConsumeEffect;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/consume/ApplyEffectsConsumeEffect;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/consume/ApplyEffectsConsumeEffect;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/item/consume/ApplyEffectsConsumeEffect;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public List<StatusEffectInstance> effects() {
/*    */     return this.effects;
/*    */   }
/*    */   
/*    */   public float probability() {
/*    */     return this.probability;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\consume\ApplyEffectsConsumeEffect.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */