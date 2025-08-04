/*     */ package net.minecraft.component.type;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.item.consume.ConsumeEffect;
/*     */ import net.minecraft.item.consume.PlaySoundConsumeEffect;
/*     */ import net.minecraft.item.consume.UseAction;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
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
/*     */ public class Builder
/*     */ {
/* 139 */   private float consumeSeconds = 1.6F; private UseAction useAction = UseAction.EAT; private RegistryEntry<SoundEvent> sound = (RegistryEntry<SoundEvent>)SoundEvents.ENTITY_GENERIC_EAT; private final List<ConsumeEffect> consumeEffects = new ArrayList<>(); private boolean consumeParticles = true;
/*     */   
/*     */   public Builder consumeSeconds(float consumeSeconds) {
/* 142 */     this.consumeSeconds = consumeSeconds;
/* 143 */     return this;
/*     */   }
/*     */   
/*     */   public Builder useAction(UseAction useAction) {
/* 147 */     this.useAction = useAction;
/* 148 */     return this;
/*     */   }
/*     */   
/*     */   public Builder sound(RegistryEntry<SoundEvent> sound) {
/* 152 */     this.sound = sound;
/* 153 */     return this;
/*     */   }
/*     */   
/*     */   public Builder finishSound(RegistryEntry<SoundEvent> finishSound) {
/* 157 */     return consumeEffect((ConsumeEffect)new PlaySoundConsumeEffect(finishSound));
/*     */   }
/*     */   
/*     */   public Builder consumeParticles(boolean consumeParticles) {
/* 161 */     this.consumeParticles = consumeParticles;
/* 162 */     return this;
/*     */   }
/*     */   
/*     */   public Builder consumeEffect(ConsumeEffect consumeEffect) {
/* 166 */     this.consumeEffects.add(consumeEffect);
/* 167 */     return this;
/*     */   }
/*     */   
/*     */   public ConsumableComponent build() {
/* 171 */     return new ConsumableComponent(this.consumeSeconds, this.useAction, this.sound, this.consumeParticles, this.consumeEffects);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\ConsumableComponent$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */