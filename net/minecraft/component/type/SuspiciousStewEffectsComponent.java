/*    */ package net.minecraft.component.type;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ import java.util.function.Consumer;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.effect.StatusEffect;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.tooltip.TooltipType;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public final class SuspiciousStewEffectsComponent extends Record implements Consumable, TooltipAppender {
/*    */   private final List<StewEffect> effects;
/*    */   public static final SuspiciousStewEffectsComponent DEFAULT = new SuspiciousStewEffectsComponent(List.of());
/*    */   public static final int DEFAULT_DURATION = 160;
/*    */   public static final Codec<SuspiciousStewEffectsComponent> CODEC = StewEffect.CODEC.listOf().xmap(SuspiciousStewEffectsComponent::new, SuspiciousStewEffectsComponent::effects);
/*    */   public static final PacketCodec<RegistryByteBuf, SuspiciousStewEffectsComponent> PACKET_CODEC = StewEffect.PACKET_CODEC.collect(PacketCodecs.toList()).xmap(SuspiciousStewEffectsComponent::new, SuspiciousStewEffectsComponent::effects);
/*    */   
/*    */   public SuspiciousStewEffectsComponent(List<StewEffect> list) {
/*    */     this.effects = list;
/*    */   }
/*    */   
/*    */   public SuspiciousStewEffectsComponent with(StewEffect stewEffect) {
/* 35 */     return new SuspiciousStewEffectsComponent(Util.withAppended(this.effects, stewEffect));
/*    */   }
/*    */ 
/*    */   
/*    */   public void onConsume(World world, LivingEntity user, ItemStack stack, ConsumableComponent consumable) {
/* 40 */     for (StewEffect stewEffect : this.effects)
/* 41 */       user.addStatusEffect(stewEffect.createStatusEffectInstance()); 
/*    */   } public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/SuspiciousStewEffectsComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/SuspiciousStewEffectsComponent;
/*    */   } public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/SuspiciousStewEffectsComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/SuspiciousStewEffectsComponent;
/*    */   } public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 47 */     if (type.isCreative()) {
/* 48 */       List<StatusEffectInstance> list = new ArrayList<>();
/*    */       
/* 50 */       for (StewEffect stewEffect : this.effects) {
/* 51 */         list.add(stewEffect.createStatusEffectInstance());
/*    */       }
/*    */       
/* 54 */       PotionContentsComponent.buildTooltip(list, textConsumer, 1.0F, context.getUpdateTickRate());
/*    */     } 
/*    */   } public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/SuspiciousStewEffectsComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/SuspiciousStewEffectsComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   } public List<StewEffect> effects() {
/*    */     return this.effects;
/* 60 */   } public static final class StewEffect extends Record { private final RegistryEntry<StatusEffect> effect; public static final PacketCodec<RegistryByteBuf, StewEffect> PACKET_CODEC = PacketCodec.tuple(StatusEffect.ENTRY_PACKET_CODEC, StewEffect::effect, PacketCodecs.VAR_INT, StewEffect::duration, StewEffect::new); private final int duration; public static final Codec<StewEffect> CODEC; static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)StatusEffect.ENTRY_CODEC.fieldOf("id").forGetter(StewEffect::effect), (App)Codec.INT.lenientOptionalFieldOf("duration", Integer.valueOf(160)).forGetter(StewEffect::duration)).apply((Applicative)instance, StewEffect::new)); }
/*    */      public int duration() {
/*    */       return this.duration;
/*    */     } public RegistryEntry<StatusEffect> effect() {
/*    */       return this.effect;
/*    */     } public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/SuspiciousStewEffectsComponent$StewEffect;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/component/type/SuspiciousStewEffectsComponent$StewEffect;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/SuspiciousStewEffectsComponent$StewEffect;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/component/type/SuspiciousStewEffectsComponent$StewEffect;
/*    */     }
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/SuspiciousStewEffectsComponent$StewEffect;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/component/type/SuspiciousStewEffectsComponent$StewEffect;
/*    */     }
/*    */     public StatusEffectInstance createStatusEffectInstance() {
/* 75 */       return new StatusEffectInstance(this.effect, this.duration);
/*    */     }
/*    */     
/*    */     public StewEffect(RegistryEntry<StatusEffect> registryEntry, int i) {
/*    */       this.effect = registryEntry;
/*    */       this.duration = i;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\SuspiciousStewEffectsComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */