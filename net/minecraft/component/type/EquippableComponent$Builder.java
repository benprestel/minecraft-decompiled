/*     */ package net.minecraft.component.type;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.item.equipment.EquipmentAsset;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.Identifier;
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
/*     */   private final EquipmentSlot slot;
/*     */   private RegistryEntry<SoundEvent> equipSound;
/*     */   private Optional<RegistryKey<EquipmentAsset>> model;
/*     */   private Optional<Identifier> cameraOverlay;
/*     */   private Optional<RegistryEntryList<EntityType<?>>> allowedEntities;
/*     */   private boolean dispensable;
/*     */   private boolean swappable;
/*     */   private boolean damageOnHurt;
/*     */   private boolean equipOnInteract;
/*     */   private boolean canBeSheared;
/*     */   private RegistryEntry<SoundEvent> shearingSound;
/*     */   
/*     */   Builder(EquipmentSlot slot) {
/* 194 */     this.equipSound = SoundEvents.ITEM_ARMOR_EQUIP_GENERIC; this.model = Optional.empty(); this.cameraOverlay = Optional.empty(); this.allowedEntities = Optional.empty(); this.dispensable = true; this.swappable = true; this.damageOnHurt = true; this.shearingSound = Registries.SOUND_EVENT.getEntry(SoundEvents.ITEM_SHEARS_SNIP); this.slot = slot;
/*     */   }
/*     */   
/*     */   public Builder equipSound(RegistryEntry<SoundEvent> equipSound) {
/* 198 */     this.equipSound = equipSound;
/* 199 */     return this;
/*     */   }
/*     */   
/*     */   public Builder model(RegistryKey<EquipmentAsset> model) {
/* 203 */     this.model = Optional.of(model);
/* 204 */     return this;
/*     */   }
/*     */   
/*     */   public Builder cameraOverlay(Identifier cameraOverlay) {
/* 208 */     this.cameraOverlay = Optional.of(cameraOverlay);
/* 209 */     return this;
/*     */   }
/*     */   
/*     */   public Builder allowedEntities(EntityType<?>... allowedEntities) {
/* 213 */     return allowedEntities((RegistryEntryList<EntityType<?>>)RegistryEntryList.of(EntityType::getRegistryEntry, (Object[])allowedEntities));
/*     */   }
/*     */   
/*     */   public Builder allowedEntities(RegistryEntryList<EntityType<?>> allowedEntities) {
/* 217 */     this.allowedEntities = Optional.of(allowedEntities);
/* 218 */     return this;
/*     */   }
/*     */   
/*     */   public Builder dispensable(boolean dispensable) {
/* 222 */     this.dispensable = dispensable;
/* 223 */     return this;
/*     */   }
/*     */   
/*     */   public Builder swappable(boolean swappable) {
/* 227 */     this.swappable = swappable;
/* 228 */     return this;
/*     */   }
/*     */   
/*     */   public Builder damageOnHurt(boolean damageOnHurt) {
/* 232 */     this.damageOnHurt = damageOnHurt;
/* 233 */     return this;
/*     */   }
/*     */   
/*     */   public Builder equipOnInteract(boolean equipOnInteract) {
/* 237 */     this.equipOnInteract = equipOnInteract;
/* 238 */     return this;
/*     */   }
/*     */   
/*     */   public Builder canBeSheared(boolean canBeSheared) {
/* 242 */     this.canBeSheared = canBeSheared;
/* 243 */     return this;
/*     */   }
/*     */   
/*     */   public Builder shearingSound(RegistryEntry<SoundEvent> shearingSound) {
/* 247 */     this.shearingSound = shearingSound;
/* 248 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public EquippableComponent build() {
/* 253 */     return new EquippableComponent(this.slot, this.equipSound, this.model, this.cameraOverlay, this.allowedEntities, this.dispensable, this.swappable, this.damageOnHurt, this.equipOnInteract, this.canBeSheared, this.shearingSound);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\EquippableComponent$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */