/*     */ package net.minecraft.item;
/*     */ 
/*     */ import java.util.Objects;
/*     */ import net.fabricmc.fabric.api.item.v1.FabricItem;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.jukebox.JukeboxSong;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.AttributeModifiersComponent;
/*     */ import net.minecraft.component.type.ConsumableComponent;
/*     */ import net.minecraft.component.type.ConsumableComponents;
/*     */ import net.minecraft.component.type.DamageResistantComponent;
/*     */ import net.minecraft.component.type.EnchantableComponent;
/*     */ import net.minecraft.component.type.EquippableComponent;
/*     */ import net.minecraft.component.type.FoodComponent;
/*     */ import net.minecraft.component.type.JukeboxPlayableComponent;
/*     */ import net.minecraft.component.type.ProvidesTrimMaterialComponent;
/*     */ import net.minecraft.component.type.RepairableComponent;
/*     */ import net.minecraft.component.type.UseCooldownComponent;
/*     */ import net.minecraft.component.type.UseRemainderComponent;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.item.equipment.ArmorMaterial;
/*     */ import net.minecraft.item.equipment.EquipmentType;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeyedValue;
/*     */ import net.minecraft.registry.entry.LazyRegistryEntryReference;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.registry.tag.EntityTypeTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlag;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Rarity;
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Settings
/*     */   implements FabricItem.Settings
/*     */ {
/*     */   private static final RegistryKeyedValue<Item, String> BLOCK_PREFIXED_TRANSLATION_KEY;
/*     */   private static final RegistryKeyedValue<Item, String> ITEM_PREFIXED_TRANSLATION_KEY;
/*     */   private final ComponentMap.Builder components = ComponentMap.builder().addAll(DataComponentTypes.DEFAULT_ITEM_COMPONENTS);
/*     */   @Nullable
/*     */   Item recipeRemainder;
/*     */   FeatureSet requiredFeatures = FeatureFlags.VANILLA_FEATURES;
/*     */   @Nullable
/*     */   private RegistryKey<Item> registryKey;
/*     */   private RegistryKeyedValue<Item, String> translationKey = ITEM_PREFIXED_TRANSLATION_KEY;
/*     */   private RegistryKeyedValue<Item, Identifier> modelId = RegistryKey::getValue;
/*     */   
/*     */   static {
/* 617 */     BLOCK_PREFIXED_TRANSLATION_KEY = (key -> Util.createTranslationKey("block", key.getValue()));
/* 618 */     ITEM_PREFIXED_TRANSLATION_KEY = (key -> Util.createTranslationKey("item", key.getValue()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Settings food(FoodComponent foodComponent) {
/* 636 */     return food(foodComponent, ConsumableComponents.FOOD);
/*     */   }
/*     */   
/*     */   public Settings food(FoodComponent foodComponent, ConsumableComponent consumableComponent) {
/* 640 */     return component(DataComponentTypes.FOOD, foodComponent).component(DataComponentTypes.CONSUMABLE, consumableComponent);
/*     */   }
/*     */   
/*     */   public Settings useRemainder(Item convertInto) {
/* 644 */     return component(DataComponentTypes.USE_REMAINDER, new UseRemainderComponent(new ItemStack(convertInto)));
/*     */   }
/*     */   
/*     */   public Settings useCooldown(float seconds) {
/* 648 */     return component(DataComponentTypes.USE_COOLDOWN, new UseCooldownComponent(seconds));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Settings maxCount(int maxCount) {
/* 664 */     return component(DataComponentTypes.MAX_STACK_SIZE, Integer.valueOf(maxCount));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Settings maxDamage(int maxDamage) {
/* 677 */     component(DataComponentTypes.MAX_DAMAGE, Integer.valueOf(maxDamage));
/* 678 */     component(DataComponentTypes.MAX_STACK_SIZE, Integer.valueOf(1));
/* 679 */     component(DataComponentTypes.DAMAGE, Integer.valueOf(0));
/* 680 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Settings recipeRemainder(Item recipeRemainder) {
/* 690 */     this.recipeRemainder = recipeRemainder;
/* 691 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Settings rarity(Rarity rarity) {
/* 704 */     return component(DataComponentTypes.RARITY, rarity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Settings fireproof() {
/* 713 */     return component(DataComponentTypes.DAMAGE_RESISTANT, new DamageResistantComponent(DamageTypeTags.IS_FIRE));
/*     */   }
/*     */   
/*     */   public Settings jukeboxPlayable(RegistryKey<JukeboxSong> songKey) {
/* 717 */     return component(DataComponentTypes.JUKEBOX_PLAYABLE, new JukeboxPlayableComponent(new LazyRegistryEntryReference(songKey)));
/*     */   }
/*     */   
/*     */   public Settings enchantable(int enchantability) {
/* 721 */     return component(DataComponentTypes.ENCHANTABLE, new EnchantableComponent(enchantability));
/*     */   }
/*     */   
/*     */   public Settings repairable(Item repairIngredient) {
/* 725 */     return component(DataComponentTypes.REPAIRABLE, new RepairableComponent((RegistryEntryList)RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)repairIngredient.getRegistryEntry() })));
/*     */   }
/*     */   
/*     */   public Settings repairable(TagKey<Item> repairIngredientsTag) {
/* 729 */     RegistryEntryLookup<Item> registryEntryLookup = Registries.createEntryLookup((Registry)Registries.ITEM);
/* 730 */     return component(DataComponentTypes.REPAIRABLE, new RepairableComponent((RegistryEntryList)registryEntryLookup.getOrThrow(repairIngredientsTag)));
/*     */   }
/*     */   
/*     */   public Settings equippable(EquipmentSlot slot) {
/* 734 */     return component(DataComponentTypes.EQUIPPABLE, EquippableComponent.builder(slot).build());
/*     */   }
/*     */   
/*     */   public Settings equippableUnswappable(EquipmentSlot slot) {
/* 738 */     return component(DataComponentTypes.EQUIPPABLE, EquippableComponent.builder(slot).swappable(false).build());
/*     */   }
/*     */   
/*     */   public Settings tool(ToolMaterial material, TagKey<Block> effectiveBlocks, float attackDamage, float attackSpeed, float disableBlockingForSeconds) {
/* 742 */     return material.applyToolSettings(this, effectiveBlocks, attackDamage, attackSpeed, disableBlockingForSeconds);
/*     */   }
/*     */   
/*     */   public Settings pickaxe(ToolMaterial material, float attackDamage, float attackSpeed) {
/* 746 */     return tool(material, BlockTags.PICKAXE_MINEABLE, attackDamage, attackSpeed, 0.0F);
/*     */   }
/*     */   
/*     */   public Settings axe(ToolMaterial material, float attackDamage, float attackSpeed) {
/* 750 */     return tool(material, BlockTags.AXE_MINEABLE, attackDamage, attackSpeed, 5.0F);
/*     */   }
/*     */   
/*     */   public Settings hoe(ToolMaterial material, float attackDamage, float attackSpeed) {
/* 754 */     return tool(material, BlockTags.HOE_MINEABLE, attackDamage, attackSpeed, 0.0F);
/*     */   }
/*     */   
/*     */   public Settings shovel(ToolMaterial material, float attackDamage, float attackSpeed) {
/* 758 */     return tool(material, BlockTags.SHOVEL_MINEABLE, attackDamage, attackSpeed, 0.0F);
/*     */   }
/*     */   
/*     */   public Settings sword(ToolMaterial material, float attackDamage, float attackSpeed) {
/* 762 */     return material.applySwordSettings(this, attackDamage, attackSpeed);
/*     */   }
/*     */   
/*     */   public Settings armor(ArmorMaterial material, EquipmentType type) {
/* 766 */     return maxDamage(type.getMaxDamage(material.durability()))
/* 767 */       .attributeModifiers(material.createAttributeModifiers(type))
/* 768 */       .enchantable(material.enchantmentValue())
/*     */       
/* 770 */       .<EquippableComponent>component(DataComponentTypes.EQUIPPABLE, EquippableComponent.builder(type.getEquipmentSlot()).equipSound(material.equipSound()).model(material.assetId()).build())
/*     */       
/* 772 */       .repairable(material.repairIngredient());
/*     */   }
/*     */   
/*     */   public Settings wolfArmor(ArmorMaterial material) {
/* 776 */     return maxDamage(EquipmentType.BODY.getMaxDamage(material.durability()))
/* 777 */       .attributeModifiers(material.createAttributeModifiers(EquipmentType.BODY))
/* 778 */       .repairable(material.repairIngredient())
/* 779 */       .<EquippableComponent>component(DataComponentTypes.EQUIPPABLE, 
/*     */         
/* 781 */         EquippableComponent.builder(EquipmentSlot.BODY)
/* 782 */         .equipSound(material.equipSound())
/* 783 */         .model(material.assetId())
/* 784 */         .allowedEntities((RegistryEntryList)RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)EntityType.WOLF.getRegistryEntry()
/* 785 */             })).canBeSheared(true)
/* 786 */         .shearingSound(Registries.SOUND_EVENT.getEntry(SoundEvents.ITEM_ARMOR_UNEQUIP_WOLF))
/* 787 */         .build())
/*     */       
/* 789 */       .<RegistryEntry.Reference>component(DataComponentTypes.BREAK_SOUND, SoundEvents.ITEM_WOLF_ARMOR_BREAK)
/* 790 */       .maxCount(1);
/*     */   }
/*     */   
/*     */   public Settings horseArmor(ArmorMaterial material) {
/* 794 */     RegistryEntryLookup<EntityType<?>> registryEntryLookup = Registries.createEntryLookup((Registry)Registries.ENTITY_TYPE);
/* 795 */     return attributeModifiers(material.createAttributeModifiers(EquipmentType.BODY))
/* 796 */       .<EquippableComponent>component(DataComponentTypes.EQUIPPABLE, 
/*     */         
/* 798 */         EquippableComponent.builder(EquipmentSlot.BODY)
/* 799 */         .equipSound((RegistryEntry)SoundEvents.ENTITY_HORSE_ARMOR)
/* 800 */         .model(material.assetId())
/* 801 */         .allowedEntities((RegistryEntryList)registryEntryLookup.getOrThrow(EntityTypeTags.CAN_WEAR_HORSE_ARMOR))
/* 802 */         .damageOnHurt(false)
/* 803 */         .canBeSheared(true)
/* 804 */         .shearingSound((RegistryEntry)SoundEvents.ITEM_HORSE_ARMOR_UNEQUIP)
/* 805 */         .build())
/*     */       
/* 807 */       .maxCount(1);
/*     */   }
/*     */   
/*     */   public Settings trimMaterial(RegistryKey<ArmorTrimMaterial> trimMaterial) {
/* 811 */     return component(DataComponentTypes.PROVIDES_TRIM_MATERIAL, new ProvidesTrimMaterialComponent(trimMaterial));
/*     */   }
/*     */   
/*     */   public Settings requires(FeatureFlag... features) {
/* 815 */     this.requiredFeatures = FeatureFlags.FEATURE_MANAGER.featureSetOf(features);
/* 816 */     return this;
/*     */   }
/*     */   
/*     */   public Settings registryKey(RegistryKey<Item> registryKey) {
/* 820 */     this.registryKey = registryKey;
/* 821 */     return this;
/*     */   }
/*     */   
/*     */   public Settings translationKey(String translationKey) {
/* 825 */     this.translationKey = RegistryKeyedValue.fixed(translationKey);
/* 826 */     return this;
/*     */   }
/*     */   
/*     */   public Settings useBlockPrefixedTranslationKey() {
/* 830 */     this.translationKey = BLOCK_PREFIXED_TRANSLATION_KEY;
/* 831 */     return this;
/*     */   }
/*     */   
/*     */   public Settings useItemPrefixedTranslationKey() {
/* 835 */     this.translationKey = ITEM_PREFIXED_TRANSLATION_KEY;
/* 836 */     return this;
/*     */   }
/*     */   
/*     */   protected String getTranslationKey() {
/* 840 */     return (String)this.translationKey.get(Objects.<RegistryKey>requireNonNull(this.registryKey, "Item id not set"));
/*     */   }
/*     */   
/*     */   public Identifier getModelId() {
/* 844 */     return (Identifier)this.modelId.get(Objects.<RegistryKey>requireNonNull(this.registryKey, "Item id not set"));
/*     */   }
/*     */   
/*     */   public <T> Settings component(ComponentType<T> type, T value) {
/* 848 */     this.components.add(type, value);
/* 849 */     return this;
/*     */   }
/*     */   
/*     */   public Settings attributeModifiers(AttributeModifiersComponent attributeModifiersComponent) {
/* 853 */     return component(DataComponentTypes.ATTRIBUTE_MODIFIERS, attributeModifiersComponent);
/*     */   }
/*     */   
/*     */   ComponentMap getValidatedComponents(Text name, Identifier modelId) {
/* 857 */     ComponentMap componentMap = this.components.add(DataComponentTypes.ITEM_NAME, name).add(DataComponentTypes.ITEM_MODEL, modelId).build();
/* 858 */     if (componentMap.contains(DataComponentTypes.DAMAGE) && ((Integer)componentMap.getOrDefault(DataComponentTypes.MAX_STACK_SIZE, Integer.valueOf(1))).intValue() > 1) {
/* 859 */       throw new IllegalStateException("Item cannot have both durability and be stackable");
/*     */     }
/* 861 */     return componentMap;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\Item$Settings.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */