/*     */ package net.minecraft.component.type;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function11;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.component.EnchantmentEffectComponentTypes;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.equipment.EquipmentAsset;
/*     */ import net.minecraft.item.equipment.EquipmentAssetKeys;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryCodecs;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.EntityTypeTags;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ public final class EquippableComponent extends Record {
/*     */   private final EquipmentSlot slot;
/*     */   private final RegistryEntry<SoundEvent> equipSound;
/*     */   private final Optional<RegistryKey<EquipmentAsset>> assetId;
/*     */   private final Optional<Identifier> cameraOverlay;
/*     */   private final Optional<RegistryEntryList<EntityType<?>>> allowedEntities;
/*     */   private final boolean dispensable;
/*     */   private final boolean swappable;
/*     */   private final boolean damageOnHurt;
/*     */   private final boolean equipOnInteract;
/*     */   private final boolean canBeSheared;
/*     */   private final RegistryEntry<SoundEvent> shearingSound;
/*     */   public static final Codec<EquippableComponent> CODEC;
/*  48 */   public static final PacketCodec<RegistryByteBuf, EquippableComponent> PACKET_CODEC = PacketCodec.tuple(EquipmentSlot.PACKET_CODEC, EquippableComponent::slot, SoundEvent.ENTRY_PACKET_CODEC, EquippableComponent::equipSound, RegistryKey.createPacketCodec(EquipmentAssetKeys.REGISTRY_KEY).collect(PacketCodecs::optional), EquippableComponent::assetId, Identifier.PACKET_CODEC.collect(PacketCodecs::optional), EquippableComponent::cameraOverlay, PacketCodecs.registryEntryList(RegistryKeys.ENTITY_TYPE).collect(PacketCodecs::optional), EquippableComponent::allowedEntities, PacketCodecs.BOOLEAN, EquippableComponent::dispensable, PacketCodecs.BOOLEAN, EquippableComponent::swappable, PacketCodecs.BOOLEAN, EquippableComponent::damageOnHurt, PacketCodecs.BOOLEAN, EquippableComponent::equipOnInteract, PacketCodecs.BOOLEAN, EquippableComponent::canBeSheared, SoundEvent.ENTRY_PACKET_CODEC, EquippableComponent::shearingSound, EquippableComponent::new); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)EquipmentSlot.CODEC.fieldOf("slot").forGetter(EquippableComponent::slot), (App)SoundEvent.ENTRY_CODEC.optionalFieldOf("equip_sound", SoundEvents.ITEM_ARMOR_EQUIP_GENERIC).forGetter(EquippableComponent::equipSound), (App)RegistryKey.createCodec(EquipmentAssetKeys.REGISTRY_KEY).optionalFieldOf("asset_id").forGetter(EquippableComponent::assetId), (App)Identifier.CODEC.optionalFieldOf("camera_overlay").forGetter(EquippableComponent::cameraOverlay), (App)RegistryCodecs.entryList(RegistryKeys.ENTITY_TYPE).optionalFieldOf("allowed_entities").forGetter(EquippableComponent::allowedEntities), (App)Codec.BOOL.optionalFieldOf("dispensable", Boolean.valueOf(true)).forGetter(EquippableComponent::dispensable), (App)Codec.BOOL.optionalFieldOf("swappable", Boolean.valueOf(true)).forGetter(EquippableComponent::swappable), (App)Codec.BOOL.optionalFieldOf("damage_on_hurt", Boolean.valueOf(true)).forGetter(EquippableComponent::damageOnHurt), (App)Codec.BOOL.optionalFieldOf("equip_on_interact", Boolean.valueOf(false)).forGetter(EquippableComponent::equipOnInteract), (App)Codec.BOOL.optionalFieldOf("can_be_sheared", Boolean.valueOf(false)).forGetter(EquippableComponent::canBeSheared), (App)SoundEvent.ENTRY_CODEC.optionalFieldOf("shearing_sound", Registries.SOUND_EVENT.getEntry(SoundEvents.ITEM_SHEARS_SNIP)).forGetter(EquippableComponent::shearingSound)).apply((Applicative)instance, EquippableComponent::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static EquippableComponent ofCarpet(DyeColor color) {
/*  92 */     return builder(EquipmentSlot.BODY)
/*  93 */       .equipSound((RegistryEntry<SoundEvent>)SoundEvents.ENTITY_LLAMA_SWAG)
/*  94 */       .model((RegistryKey<EquipmentAsset>)EquipmentAssetKeys.CARPET_FROM_COLOR.get(color))
/*  95 */       .allowedEntities((EntityType<?>[])new EntityType[] { EntityType.LLAMA, EntityType.TRADER_LLAMA
/*  96 */         }).canBeSheared(true)
/*  97 */       .shearingSound((RegistryEntry<SoundEvent>)SoundEvents.ITEM_LLAMA_CARPET_UNEQUIP)
/*  98 */       .build();
/*     */   }
/*     */   
/*     */   public static EquippableComponent ofSaddle() {
/* 102 */     RegistryEntryLookup<EntityType<?>> registryEntryLookup = Registries.createEntryLookup((Registry)Registries.ENTITY_TYPE);
/* 103 */     return builder(EquipmentSlot.SADDLE)
/* 104 */       .equipSound((RegistryEntry<SoundEvent>)SoundEvents.ENTITY_HORSE_SADDLE)
/* 105 */       .model(EquipmentAssetKeys.SADDLE)
/* 106 */       .allowedEntities((RegistryEntryList<EntityType<?>>)registryEntryLookup.getOrThrow(EntityTypeTags.CAN_EQUIP_SADDLE))
/* 107 */       .equipOnInteract(true)
/* 108 */       .canBeSheared(true)
/* 109 */       .shearingSound((RegistryEntry<SoundEvent>)SoundEvents.ITEM_SADDLE_UNEQUIP)
/* 110 */       .build();
/*     */   }
/*     */   
/*     */   public static EquippableComponent ofHarness(DyeColor color) {
/* 114 */     RegistryEntryLookup<EntityType<?>> registryEntryLookup = Registries.createEntryLookup((Registry)Registries.ENTITY_TYPE);
/* 115 */     return builder(EquipmentSlot.BODY)
/* 116 */       .equipSound((RegistryEntry<SoundEvent>)SoundEvents.ENTITY_HAPPY_GHAST_EQUIP)
/* 117 */       .model((RegistryKey<EquipmentAsset>)EquipmentAssetKeys.HARNESS_FROM_COLOR.get(color))
/* 118 */       .allowedEntities((RegistryEntryList<EntityType<?>>)registryEntryLookup.getOrThrow(EntityTypeTags.CAN_EQUIP_HARNESS))
/* 119 */       .equipOnInteract(true)
/* 120 */       .canBeSheared(true)
/* 121 */       .shearingSound(Registries.SOUND_EVENT.getEntry(SoundEvents.ENTITY_HAPPY_GHAST_UNEQUIP))
/* 122 */       .build();
/*     */   }
/*     */   
/*     */   public static Builder builder(EquipmentSlot slot) {
/* 126 */     return new Builder(slot);
/*     */   }
/*     */   
/*     */   public ActionResult equip(ItemStack stack, PlayerEntity player) {
/* 130 */     if (!player.canUseSlot(this.slot) || !allows(player.getType()))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 157 */       return (ActionResult)ActionResult.PASS; }  ItemStack itemStack = player.getEquippedStack(this.slot); if ((EnchantmentHelper.hasAnyEnchantmentsWith(itemStack, EnchantmentEffectComponentTypes.PREVENT_ARMOR_CHANGE) && !player.isCreative()) || ItemStack.areItemsAndComponentsEqual(stack, itemStack))
/*     */       return (ActionResult)ActionResult.FAIL;  if (!player.getWorld().isClient())
/*     */       player.incrementStat(Stats.USED.getOrCreateStat(stack.getItem()));  if (stack.getCount() <= 1) {
/*     */       ItemStack itemStack1 = itemStack.isEmpty() ? stack : itemStack.copyAndEmpty(); ItemStack itemStack4 = player.isCreative() ? stack.copy() : stack.copyAndEmpty(); player.equipStack(this.slot, itemStack4); return (ActionResult)ActionResult.SUCCESS.withNewHandStack(itemStack1);
/*     */     }  ItemStack itemStack2 = itemStack.copyAndEmpty(); ItemStack itemStack3 = stack.splitUnlessCreative(1, (LivingEntity)player); player.equipStack(this.slot, itemStack3); if (!player.getInventory().insertStack(itemStack2))
/* 162 */       player.dropItem(itemStack2, false);  return (ActionResult)ActionResult.SUCCESS.withNewHandStack(stack); } public ActionResult equipOnInteract(PlayerEntity player, LivingEntity entity, ItemStack stack) { if (!entity.canEquip(stack, this.slot) || entity.hasStackEquipped(this.slot) || !entity.isAlive())
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 172 */       return (ActionResult)ActionResult.PASS; }  if (!player.getWorld().isClient()) {
/*     */       entity.equipStack(this.slot, stack.split(1)); if (entity instanceof MobEntity) {
/*     */         MobEntity mobEntity = (MobEntity)entity; mobEntity.setDropGuaranteed(this.slot);
/*     */       } 
/*     */     } 
/* 177 */     return (ActionResult)ActionResult.SUCCESS; } public boolean allows(EntityType<?> entityType) { return (this.allowedEntities.isEmpty() || ((RegistryEntryList)this.allowedEntities.get()).contains((RegistryEntry)entityType.getRegistryEntry())); }
/*     */   public EquippableComponent(EquipmentSlot equipmentSlot, RegistryEntry<SoundEvent> registryEntry, Optional<RegistryKey<EquipmentAsset>> optional, Optional<Identifier> optional2, Optional<RegistryEntryList<EntityType<?>>> optional3, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, RegistryEntry<SoundEvent> registryEntry2) { this.slot = equipmentSlot; this.equipSound = registryEntry; this.assetId = optional; this.cameraOverlay = optional2; this.allowedEntities = optional3; this.dispensable = bl; this.swappable = bl2; this.damageOnHurt = bl3; this.equipOnInteract = bl4;
/*     */     this.canBeSheared = bl5;
/*     */     this.shearingSound = registryEntry2; }
/*     */   public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/EquippableComponent;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/component/type/EquippableComponent; }
/*     */   public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/EquippableComponent;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/component/type/EquippableComponent; }
/*     */   public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/EquippableComponent;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/component/type/EquippableComponent;
/*     */     //   0	8	1	object	Ljava/lang/Object; }
/*     */   public EquipmentSlot slot() { return this.slot; }
/*     */   public RegistryEntry<SoundEvent> equipSound() { return this.equipSound; }
/*     */   public Optional<RegistryKey<EquipmentAsset>> assetId() { return this.assetId; }
/*     */   public Optional<Identifier> cameraOverlay() { return this.cameraOverlay; }
/*     */   public Optional<RegistryEntryList<EntityType<?>>> allowedEntities() { return this.allowedEntities; }
/*     */   public boolean dispensable() { return this.dispensable; }
/*     */   public boolean swappable() { return this.swappable; }
/*     */   public boolean damageOnHurt() { return this.damageOnHurt; }
/*     */   public boolean equipOnInteract() { return this.equipOnInteract; } public boolean canBeSheared() { return this.canBeSheared; } public RegistryEntry<SoundEvent> shearingSound() { return this.shearingSound; } public static class Builder
/*     */   {
/* 194 */     private final EquipmentSlot slot; private RegistryEntry<SoundEvent> equipSound; private Optional<RegistryKey<EquipmentAsset>> model; private Optional<Identifier> cameraOverlay; private Optional<RegistryEntryList<EntityType<?>>> allowedEntities; Builder(EquipmentSlot slot) { this.equipSound = SoundEvents.ITEM_ARMOR_EQUIP_GENERIC; this.model = Optional.empty(); this.cameraOverlay = Optional.empty(); this.allowedEntities = Optional.empty(); this.dispensable = true; this.swappable = true; this.damageOnHurt = true; this.shearingSound = Registries.SOUND_EVENT.getEntry(SoundEvents.ITEM_SHEARS_SNIP); this.slot = slot; }
/*     */     
/*     */     private boolean dispensable; private boolean swappable; private boolean damageOnHurt; private boolean equipOnInteract; private boolean canBeSheared; private RegistryEntry<SoundEvent> shearingSound;
/*     */     public Builder equipSound(RegistryEntry<SoundEvent> equipSound) {
/* 198 */       this.equipSound = equipSound;
/* 199 */       return this;
/*     */     }
/*     */     
/*     */     public Builder model(RegistryKey<EquipmentAsset> model) {
/* 203 */       this.model = Optional.of(model);
/* 204 */       return this;
/*     */     }
/*     */     
/*     */     public Builder cameraOverlay(Identifier cameraOverlay) {
/* 208 */       this.cameraOverlay = Optional.of(cameraOverlay);
/* 209 */       return this;
/*     */     }
/*     */     
/*     */     public Builder allowedEntities(EntityType<?>... allowedEntities) {
/* 213 */       return allowedEntities((RegistryEntryList<EntityType<?>>)RegistryEntryList.of(EntityType::getRegistryEntry, (Object[])allowedEntities));
/*     */     }
/*     */     
/*     */     public Builder allowedEntities(RegistryEntryList<EntityType<?>> allowedEntities) {
/* 217 */       this.allowedEntities = Optional.of(allowedEntities);
/* 218 */       return this;
/*     */     }
/*     */     
/*     */     public Builder dispensable(boolean dispensable) {
/* 222 */       this.dispensable = dispensable;
/* 223 */       return this;
/*     */     }
/*     */     
/*     */     public Builder swappable(boolean swappable) {
/* 227 */       this.swappable = swappable;
/* 228 */       return this;
/*     */     }
/*     */     
/*     */     public Builder damageOnHurt(boolean damageOnHurt) {
/* 232 */       this.damageOnHurt = damageOnHurt;
/* 233 */       return this;
/*     */     }
/*     */     
/*     */     public Builder equipOnInteract(boolean equipOnInteract) {
/* 237 */       this.equipOnInteract = equipOnInteract;
/* 238 */       return this;
/*     */     }
/*     */     
/*     */     public Builder canBeSheared(boolean canBeSheared) {
/* 242 */       this.canBeSheared = canBeSheared;
/* 243 */       return this;
/*     */     }
/*     */     
/*     */     public Builder shearingSound(RegistryEntry<SoundEvent> shearingSound) {
/* 247 */       this.shearingSound = shearingSound;
/* 248 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public EquippableComponent build() {
/* 253 */       return new EquippableComponent(this.slot, this.equipSound, this.model, this.cameraOverlay, this.allowedEntities, this.dispensable, this.swappable, this.damageOnHurt, this.equipOnInteract, this.canBeSheared, this.shearingSound);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\EquippableComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */