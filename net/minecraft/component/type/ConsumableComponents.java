/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.entity.effect.StatusEffects;
/*    */ import net.minecraft.item.consume.ApplyEffectsConsumeEffect;
/*    */ import net.minecraft.item.consume.ClearAllEffectsConsumeEffect;
/*    */ import net.minecraft.item.consume.ConsumeEffect;
/*    */ import net.minecraft.item.consume.RemoveEffectsConsumeEffect;
/*    */ import net.minecraft.item.consume.TeleportRandomlyConsumeEffect;
/*    */ import net.minecraft.item.consume.UseAction;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.sound.SoundEvents;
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
/*    */ public class ConsumableComponents
/*    */ {
/*    */   public static final ConsumableComponent FOOD = food().build();
/*    */   public static final ConsumableComponent DRINK = drink().build();
/*    */   public static final ConsumableComponent HONEY_BOTTLE = drink().consumeSeconds(2.0F).sound((RegistryEntry<SoundEvent>)SoundEvents.ITEM_HONEY_BOTTLE_DRINK).consumeEffect((ConsumeEffect)new RemoveEffectsConsumeEffect(StatusEffects.POISON)).build();
/*    */   public static final ConsumableComponent OMINOUS_BOTTLE = drink().finishSound((RegistryEntry<SoundEvent>)SoundEvents.ITEM_OMINOUS_BOTTLE_DISPOSE).build();
/*    */   public static final ConsumableComponent DRIED_KELP = food().consumeSeconds(0.8F).build();
/*    */   public static final ConsumableComponent RAW_CHICKEN = food().consumeEffect((ConsumeEffect)new ApplyEffectsConsumeEffect(new StatusEffectInstance(StatusEffects.HUNGER, 600, 0), 0.3F)).build();
/*    */   public static final ConsumableComponent ENCHANTED_GOLDEN_APPLE = food().consumeEffect((ConsumeEffect)new ApplyEffectsConsumeEffect(List.of(new StatusEffectInstance(StatusEffects.REGENERATION, 400, 1), new StatusEffectInstance(StatusEffects.RESISTANCE, 6000, 0), new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 6000, 0), new StatusEffectInstance(StatusEffects.ABSORPTION, 2400, 3)))).build();
/*    */   public static final ConsumableComponent GOLDEN_APPLE = food().consumeEffect((ConsumeEffect)new ApplyEffectsConsumeEffect(List.of(new StatusEffectInstance(StatusEffects.REGENERATION, 100, 1), new StatusEffectInstance(StatusEffects.ABSORPTION, 2400, 0)))).build();
/*    */   public static final ConsumableComponent POISONOUS_POTATO = food().consumeEffect((ConsumeEffect)new ApplyEffectsConsumeEffect(new StatusEffectInstance(StatusEffects.POISON, 100, 0), 0.6F)).build();
/*    */   public static final ConsumableComponent PUFFERFISH = food().consumeEffect((ConsumeEffect)new ApplyEffectsConsumeEffect(List.of(new StatusEffectInstance(StatusEffects.POISON, 1200, 1), new StatusEffectInstance(StatusEffects.HUNGER, 300, 2), new StatusEffectInstance(StatusEffects.NAUSEA, 300, 0)))).build();
/*    */   public static final ConsumableComponent ROTTEN_FLESH = food().consumeEffect((ConsumeEffect)new ApplyEffectsConsumeEffect(new StatusEffectInstance(StatusEffects.HUNGER, 600, 0), 0.8F)).build();
/*    */   public static final ConsumableComponent SPIDER_EYE = food().consumeEffect((ConsumeEffect)new ApplyEffectsConsumeEffect(new StatusEffectInstance(StatusEffects.POISON, 100, 0))).build();
/*    */   public static final ConsumableComponent MILK_BUCKET = drink().consumeEffect((ConsumeEffect)ClearAllEffectsConsumeEffect.INSTANCE).build();
/*    */   public static final ConsumableComponent CHORUS_FRUIT = food().consumeEffect((ConsumeEffect)new TeleportRandomlyConsumeEffect()).build();
/*    */   
/*    */   public static ConsumableComponent.Builder food() {
/* 69 */     return ConsumableComponent.builder().consumeSeconds(1.6F).useAction(UseAction.EAT).sound((RegistryEntry<SoundEvent>)SoundEvents.ENTITY_GENERIC_EAT).consumeParticles(true);
/*    */   }
/*    */   
/*    */   public static ConsumableComponent.Builder drink() {
/* 73 */     return ConsumableComponent.builder().consumeSeconds(1.6F).useAction(UseAction.DRINK).sound((RegistryEntry<SoundEvent>)SoundEvents.ENTITY_GENERIC_DRINK).consumeParticles(false);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\ConsumableComponents.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */