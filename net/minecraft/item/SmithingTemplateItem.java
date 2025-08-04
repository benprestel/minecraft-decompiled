/*     */ package net.minecraft.item;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.component.type.TooltipDisplayComponent;
/*     */ import net.minecraft.item.tooltip.TooltipType;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SmithingTemplateItem
/*     */   extends Item
/*     */ {
/*     */   private static final Formatting TITLE_FORMATTING = Formatting.GRAY;
/*     */   private static final Formatting DESCRIPTION_FORMATTING = Formatting.BLUE;
/*     */   private static final Text INGREDIENTS_TEXT = (Text)Text.translatable(Util.createTranslationKey("item", Identifier.ofVanilla("smithing_template.ingredients"))).formatted(TITLE_FORMATTING);
/*     */   private static final Text APPLIES_TO_TEXT = (Text)Text.translatable(Util.createTranslationKey("item", Identifier.ofVanilla("smithing_template.applies_to"))).formatted(TITLE_FORMATTING);
/*     */   private static final Text SMITHING_TEMPLATE_TEXT = (Text)Text.translatable(Util.createTranslationKey("item", Identifier.ofVanilla("smithing_template"))).formatted(TITLE_FORMATTING);
/*     */   private static final Text ARMOR_TRIM_APPLIES_TO_TEXT = (Text)Text.translatable(Util.createTranslationKey("item", Identifier.ofVanilla("smithing_template.armor_trim.applies_to"))).formatted(DESCRIPTION_FORMATTING);
/*     */   private static final Text ARMOR_TRIM_INGREDIENTS_TEXT = (Text)Text.translatable(Util.createTranslationKey("item", Identifier.ofVanilla("smithing_template.armor_trim.ingredients"))).formatted(DESCRIPTION_FORMATTING);
/*     */   private static final Text ARMOR_TRIM_BASE_SLOT_DESCRIPTION_TEXT = (Text)Text.translatable(Util.createTranslationKey("item", Identifier.ofVanilla("smithing_template.armor_trim.base_slot_description")));
/*     */   private static final Text ARMOR_TRIM_ADDITIONS_SLOT_DESCRIPTION_TEXT = (Text)Text.translatable(Util.createTranslationKey("item", Identifier.ofVanilla("smithing_template.armor_trim.additions_slot_description")));
/*     */   private static final Text NETHERITE_UPGRADE_APPLIES_TO_TEXT = (Text)Text.translatable(Util.createTranslationKey("item", Identifier.ofVanilla("smithing_template.netherite_upgrade.applies_to"))).formatted(DESCRIPTION_FORMATTING);
/*     */   private static final Text NETHERITE_UPGRADE_INGREDIENTS_TEXT = (Text)Text.translatable(Util.createTranslationKey("item", Identifier.ofVanilla("smithing_template.netherite_upgrade.ingredients"))).formatted(DESCRIPTION_FORMATTING);
/*     */   private static final Text NETHERITE_UPGRADE_BASE_SLOT_DESCRIPTION_TEXT = (Text)Text.translatable(Util.createTranslationKey("item", Identifier.ofVanilla("smithing_template.netherite_upgrade.base_slot_description")));
/*     */   private static final Text NETHERITE_UPGRADE_ADDITIONS_SLOT_DESCRIPTION_TEXT = (Text)Text.translatable(Util.createTranslationKey("item", Identifier.ofVanilla("smithing_template.netherite_upgrade.additions_slot_description")));
/*     */   private static final Identifier EMPTY_ARMOR_SLOT_HELMET_TEXTURE = Identifier.ofVanilla("container/slot/helmet");
/*     */   private static final Identifier EMPTY_ARMOR_SLOT_CHESTPLATE_TEXTURE = Identifier.ofVanilla("container/slot/chestplate");
/*     */   private static final Identifier EMPTY_ARMOR_SLOT_LEGGINGS_TEXTURE = Identifier.ofVanilla("container/slot/leggings");
/*     */   private static final Identifier EMPTY_ARMOR_SLOT_BOOTS_TEXTURE = Identifier.ofVanilla("container/slot/boots");
/*     */   private static final Identifier EMPTY_SLOT_HOE_TEXTURE = Identifier.ofVanilla("container/slot/hoe");
/*     */   private static final Identifier EMPTY_SLOT_AXE_TEXTURE = Identifier.ofVanilla("container/slot/axe");
/*     */   private static final Identifier EMPTY_SLOT_SWORD_TEXTURE = Identifier.ofVanilla("container/slot/sword");
/*     */   private static final Identifier EMPTY_SLOT_SHOVEL_TEXTURE = Identifier.ofVanilla("container/slot/shovel");
/*     */   private static final Identifier EMPTY_SLOT_PICKAXE_TEXTURE = Identifier.ofVanilla("container/slot/pickaxe");
/*     */   private static final Identifier EMPTY_SLOT_INGOT_TEXTURE = Identifier.ofVanilla("container/slot/ingot");
/*     */   private static final Identifier EMPTY_SLOT_REDSTONE_DUST_TEXTURE = Identifier.ofVanilla("container/slot/redstone_dust");
/*     */   private static final Identifier EMPTY_SLOT_QUARTZ_TEXTURE = Identifier.ofVanilla("container/slot/quartz");
/*     */   private static final Identifier EMPTY_SLOT_EMERALD_TEXTURE = Identifier.ofVanilla("container/slot/emerald");
/*     */   private static final Identifier EMPTY_SLOT_DIAMOND_TEXTURE = Identifier.ofVanilla("container/slot/diamond");
/*     */   private static final Identifier EMPTY_SLOT_LAPIS_LAZULI_TEXTURE = Identifier.ofVanilla("container/slot/lapis_lazuli");
/*     */   private static final Identifier EMPTY_SLOT_AMETHYST_SHARD_TEXTURE = Identifier.ofVanilla("container/slot/amethyst_shard");
/*     */   private final Text appliesToText;
/*     */   private final Text ingredientsText;
/*     */   private final Text baseSlotDescriptionText;
/*     */   private final Text additionsSlotDescriptionText;
/*     */   private final List<Identifier> emptyBaseSlotTextures;
/*     */   private final List<Identifier> emptyAdditionsSlotTextures;
/*     */   
/*     */   public SmithingTemplateItem(Text appliesToText, Text ingredientsText, Text baseSlotDescriptionText, Text additionsSlotDescriptionText, List<Identifier> emptyBaseSlotTextures, List<Identifier> emptyAdditionsSlotTextures, Item.Settings settings) {
/*  82 */     super(settings);
/*  83 */     this.appliesToText = appliesToText;
/*  84 */     this.ingredientsText = ingredientsText;
/*  85 */     this.baseSlotDescriptionText = baseSlotDescriptionText;
/*  86 */     this.additionsSlotDescriptionText = additionsSlotDescriptionText;
/*  87 */     this.emptyBaseSlotTextures = emptyBaseSlotTextures;
/*  88 */     this.emptyAdditionsSlotTextures = emptyAdditionsSlotTextures;
/*     */   }
/*     */ 
/*     */   
/*     */   public static SmithingTemplateItem of(Item.Settings settings) {
/*  93 */     return new SmithingTemplateItem(ARMOR_TRIM_APPLIES_TO_TEXT, ARMOR_TRIM_INGREDIENTS_TEXT, ARMOR_TRIM_BASE_SLOT_DESCRIPTION_TEXT, ARMOR_TRIM_ADDITIONS_SLOT_DESCRIPTION_TEXT, getArmorTrimEmptyBaseSlotTextures(), getArmorTrimEmptyAdditionsSlotTextures(), settings);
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
/*     */   public static SmithingTemplateItem createNetheriteUpgrade(Item.Settings settings) {
/* 105 */     return new SmithingTemplateItem(NETHERITE_UPGRADE_APPLIES_TO_TEXT, NETHERITE_UPGRADE_INGREDIENTS_TEXT, NETHERITE_UPGRADE_BASE_SLOT_DESCRIPTION_TEXT, NETHERITE_UPGRADE_ADDITIONS_SLOT_DESCRIPTION_TEXT, getNetheriteUpgradeEmptyBaseSlotTextures(), getNetheriteUpgradeEmptyAdditionsSlotTextures(), settings);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static List<Identifier> getArmorTrimEmptyBaseSlotTextures() {
/* 116 */     return List.of(EMPTY_ARMOR_SLOT_HELMET_TEXTURE, EMPTY_ARMOR_SLOT_CHESTPLATE_TEXTURE, EMPTY_ARMOR_SLOT_LEGGINGS_TEXTURE, EMPTY_ARMOR_SLOT_BOOTS_TEXTURE);
/*     */   }
/*     */ 
/*     */   
/*     */   private static List<Identifier> getArmorTrimEmptyAdditionsSlotTextures() {
/* 121 */     return List.of(EMPTY_SLOT_INGOT_TEXTURE, EMPTY_SLOT_REDSTONE_DUST_TEXTURE, EMPTY_SLOT_LAPIS_LAZULI_TEXTURE, EMPTY_SLOT_QUARTZ_TEXTURE, EMPTY_SLOT_DIAMOND_TEXTURE, EMPTY_SLOT_EMERALD_TEXTURE, EMPTY_SLOT_AMETHYST_SHARD_TEXTURE);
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
/*     */   private static List<Identifier> getNetheriteUpgradeEmptyBaseSlotTextures() {
/* 133 */     return List.of(EMPTY_ARMOR_SLOT_HELMET_TEXTURE, EMPTY_SLOT_SWORD_TEXTURE, EMPTY_ARMOR_SLOT_CHESTPLATE_TEXTURE, EMPTY_SLOT_PICKAXE_TEXTURE, EMPTY_ARMOR_SLOT_LEGGINGS_TEXTURE, EMPTY_SLOT_AXE_TEXTURE, EMPTY_ARMOR_SLOT_BOOTS_TEXTURE, EMPTY_SLOT_HOE_TEXTURE, EMPTY_SLOT_SHOVEL_TEXTURE);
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
/*     */   private static List<Identifier> getNetheriteUpgradeEmptyAdditionsSlotTextures() {
/* 146 */     return List.of(EMPTY_SLOT_INGOT_TEXTURE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void appendTooltip(ItemStack stack, Item.TooltipContext context, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer, TooltipType type) {
/* 153 */     textConsumer.accept(SMITHING_TEMPLATE_TEXT);
/* 154 */     textConsumer.accept(ScreenTexts.EMPTY);
/* 155 */     textConsumer.accept(APPLIES_TO_TEXT);
/* 156 */     textConsumer.accept(ScreenTexts.space().append(this.appliesToText));
/* 157 */     textConsumer.accept(INGREDIENTS_TEXT);
/* 158 */     textConsumer.accept(ScreenTexts.space().append(this.ingredientsText));
/*     */   }
/*     */   
/*     */   public Text getBaseSlotDescription() {
/* 162 */     return this.baseSlotDescriptionText;
/*     */   }
/*     */   
/*     */   public Text getAdditionsSlotDescription() {
/* 166 */     return this.additionsSlotDescriptionText;
/*     */   }
/*     */   
/*     */   public List<Identifier> getEmptyBaseSlotTextures() {
/* 170 */     return this.emptyBaseSlotTextures;
/*     */   }
/*     */   
/*     */   public List<Identifier> getEmptyAdditionsSlotTextures() {
/* 174 */     return this.emptyAdditionsSlotTextures;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\SmithingTemplateItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */