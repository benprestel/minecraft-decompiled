/*     */ package net.minecraft.item;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import net.fabricmc.fabric.api.item.v1.FabricItem;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.jukebox.JukeboxSong;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.AttributeModifiersComponent;
/*     */ import net.minecraft.component.type.BlocksAttacksComponent;
/*     */ import net.minecraft.component.type.ConsumableComponent;
/*     */ import net.minecraft.component.type.ConsumableComponents;
/*     */ import net.minecraft.component.type.DamageResistantComponent;
/*     */ import net.minecraft.component.type.EnchantableComponent;
/*     */ import net.minecraft.component.type.EquippableComponent;
/*     */ import net.minecraft.component.type.FoodComponent;
/*     */ import net.minecraft.component.type.JukeboxPlayableComponent;
/*     */ import net.minecraft.component.type.MapIdComponent;
/*     */ import net.minecraft.component.type.ProvidesTrimMaterialComponent;
/*     */ import net.minecraft.component.type.RepairableComponent;
/*     */ import net.minecraft.component.type.ToolComponent;
/*     */ import net.minecraft.component.type.TooltipDisplayComponent;
/*     */ import net.minecraft.component.type.UseCooldownComponent;
/*     */ import net.minecraft.component.type.UseRemainderComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.StackReference;
/*     */ import net.minecraft.item.consume.UseAction;
/*     */ import net.minecraft.item.equipment.ArmorMaterial;
/*     */ import net.minecraft.item.equipment.EquipmentType;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
/*     */ import net.minecraft.item.map.MapState;
/*     */ import net.minecraft.item.tooltip.TooltipData;
/*     */ import net.minecraft.item.tooltip.TooltipType;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeyedValue;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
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
/*     */ import net.minecraft.resource.featuretoggle.ToggleableFeature;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.ClickType;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Rarity;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.RaycastContext;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Item
/*     */   implements ToggleableFeature, ItemConvertible, FabricItem
/*     */ {
/*     */   public static final Codec<RegistryEntry<Item>> ENTRY_CODEC;
/*     */   public static final PacketCodec<RegistryByteBuf, RegistryEntry<Item>> ENTRY_PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.ITEM);
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final Map<Block, Item> BLOCK_ITEMS = Maps.newHashMap();
/*     */   public static final Identifier BASE_ATTACK_DAMAGE_MODIFIER_ID = Identifier.ofVanilla("base_attack_damage");
/*     */   public static final Identifier BASE_ATTACK_SPEED_MODIFIER_ID = Identifier.ofVanilla("base_attack_speed");
/*     */   public static final int DEFAULT_MAX_COUNT = 64;
/*     */   public static final int MAX_MAX_COUNT = 99;
/*     */   public static final int ITEM_BAR_STEPS = 13;
/*     */   protected static final int DEFAULT_BLOCKS_ATTACKS_MAX_USE_TIME = 72000;
/*     */   
/*     */   public static int getRawId(Item item) {
/* 140 */     return (item == null) ? 0 : Registries.ITEM.getRawId(item);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Item byRawId(int id) {
/* 147 */     return (Item)Registries.ITEM.get(id);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public static Item fromBlock(Block block) {
/* 155 */     return BLOCK_ITEMS.getOrDefault(block, Items.AIR);
/*     */   }
/*     */ 
/*     */   
/* 159 */   private final RegistryEntry.Reference<Item> registryEntry = Registries.ITEM.createEntry(this); private final ComponentMap components; @Nullable private final Item recipeRemainder; protected final String translationKey; private final FeatureSet requiredFeatures; public Item(Settings settings) { this.translationKey = settings.getTranslationKey();
/* 160 */     this.components = settings.getValidatedComponents((Text)Text.translatable(this.translationKey), settings.getModelId());
/* 161 */     this.recipeRemainder = settings.recipeRemainder;
/* 162 */     this.requiredFeatures = settings.requiredFeatures;
/* 163 */     if (SharedConstants.isDevelopment) {
/* 164 */       String string = getClass().getSimpleName();
/* 165 */       if (!string.endsWith("Item")) {
/* 166 */         LOGGER.error("Item classes should end with Item and {} doesn't.", string);
/*     */       }
/*     */     }  }
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public RegistryEntry.Reference<Item> getRegistryEntry() {
/* 173 */     return this.registryEntry;
/*     */   }
/*     */   
/*     */   public ComponentMap getComponents() {
/* 177 */     return this.components;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMaxCount() {
/* 184 */     return ((Integer)this.components.getOrDefault(DataComponentTypes.MAX_STACK_SIZE, Integer.valueOf(1))).intValue();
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
/*     */   public void usageTick(World world, LivingEntity user, ItemStack stack, int remainingUseTicks) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void onItemEntityDestroyed(ItemEntity entity) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void postProcessComponents(ItemStack stack) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canMine(ItemStack stack, BlockState state, World world, BlockPos pos, LivingEntity user) {
/* 228 */     ToolComponent toolComponent = (ToolComponent)stack.get(DataComponentTypes.TOOL);
/* 229 */     if (toolComponent != null && !toolComponent.canDestroyBlocksInCreative())
/* 230 */     { if (user instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)user; if (!(playerEntity.getAbilities()).creativeMode); return false; }  }
/* 231 */     else { return true; }
/*     */   
/*     */   }
/*     */   
/*     */   public Item asItem() {
/* 236 */     return this;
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
/*     */   public ActionResult useOnBlock(ItemUsageContext context) {
/* 250 */     return (ActionResult)ActionResult.PASS;
/*     */   }
/*     */   
/*     */   public float getMiningSpeed(ItemStack stack, BlockState state) {
/* 254 */     ToolComponent toolComponent = (ToolComponent)stack.get(DataComponentTypes.TOOL);
/* 255 */     return (toolComponent != null) ? toolComponent.getSpeed(state) : 1.0F;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/* 280 */     ItemStack itemStack = user.getStackInHand(hand);
/* 281 */     ConsumableComponent consumableComponent = (ConsumableComponent)itemStack.get(DataComponentTypes.CONSUMABLE);
/* 282 */     if (consumableComponent != null) {
/* 283 */       return consumableComponent.consume((LivingEntity)user, itemStack, hand);
/*     */     }
/* 285 */     EquippableComponent equippableComponent = (EquippableComponent)itemStack.get(DataComponentTypes.EQUIPPABLE);
/* 286 */     if (equippableComponent != null && equippableComponent.swappable()) {
/* 287 */       return equippableComponent.equip(itemStack, user);
/*     */     }
/* 289 */     BlocksAttacksComponent blocksAttacksComponent = (BlocksAttacksComponent)itemStack.get(DataComponentTypes.BLOCKS_ATTACKS);
/* 290 */     if (blocksAttacksComponent != null) {
/* 291 */       user.setCurrentHand(hand);
/* 292 */       return (ActionResult)ActionResult.CONSUME;
/*     */     } 
/* 294 */     return (ActionResult)ActionResult.PASS;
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
/*     */ 
/*     */   
/*     */   public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
/* 314 */     ConsumableComponent consumableComponent = (ConsumableComponent)stack.get(DataComponentTypes.CONSUMABLE);
/* 315 */     return (consumableComponent != null) ? consumableComponent.finishConsumption(world, user, stack) : stack;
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
/*     */   public boolean isItemBarVisible(ItemStack stack) {
/* 327 */     return stack.isDamaged();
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
/*     */   public int getItemBarStep(ItemStack stack) {
/* 341 */     return MathHelper.clamp(Math.round(13.0F - stack.getDamage() * 13.0F / stack.getMaxDamage()), 0, 13);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getItemBarColor(ItemStack stack) {
/* 351 */     int i = stack.getMaxDamage();
/* 352 */     float f = Math.max(0.0F, (i - stack.getDamage()) / i);
/* 353 */     return MathHelper.hsvToRgb(f / 3.0F, 1.0F, 1.0F);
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
/*     */   
/*     */   public boolean onStackClicked(ItemStack stack, Slot slot, ClickType clickType, PlayerEntity player) {
/* 372 */     return false;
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
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean onClicked(ItemStack stack, ItemStack otherStack, Slot slot, ClickType clickType, PlayerEntity player, StackReference cursorStackReference) {
/* 393 */     return false;
/*     */   }
/*     */   
/*     */   public float getBonusAttackDamage(Entity target, float baseAttackDamage, DamageSource damageSource) {
/* 397 */     return 0.0F;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public DamageSource getDamageSource(LivingEntity user) {
/* 402 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void postDamageEntity(ItemStack stack, LivingEntity target, LivingEntity attacker) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean postMine(ItemStack stack, World world, BlockState state, BlockPos pos, LivingEntity miner) {
/* 430 */     ToolComponent toolComponent = (ToolComponent)stack.get(DataComponentTypes.TOOL);
/* 431 */     if (toolComponent == null) {
/* 432 */       return false;
/*     */     }
/* 434 */     if (!world.isClient && state.getHardness((BlockView)world, pos) != 0.0F && toolComponent.damagePerBlock() > 0) {
/* 435 */       stack.damage(toolComponent.damagePerBlock(), miner, EquipmentSlot.MAINHAND);
/*     */     }
/*     */     
/* 438 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isCorrectForDrops(ItemStack stack, BlockState state) {
/* 443 */     ToolComponent toolComponent = (ToolComponent)stack.get(DataComponentTypes.TOOL);
/* 444 */     return (toolComponent != null && toolComponent.isCorrectForDrops(state));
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
/*     */   public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity entity, Hand hand) {
/* 460 */     return (ActionResult)ActionResult.PASS;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 464 */     return Registries.ITEM.getEntry(this).getIdAsString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public final ItemStack getRecipeRemainder() {
/* 471 */     return (this.recipeRemainder == null) ? ItemStack.EMPTY : new ItemStack(this.recipeRemainder);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, @Nullable EquipmentSlot slot) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void onCraftByPlayer(ItemStack stack, PlayerEntity player) {
/* 488 */     onCraft(stack, player.getWorld());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void onCraft(ItemStack stack, World world) {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UseAction getUseAction(ItemStack stack) {
/* 501 */     ConsumableComponent consumableComponent = (ConsumableComponent)stack.get(DataComponentTypes.CONSUMABLE);
/* 502 */     if (consumableComponent != null) {
/* 503 */       return consumableComponent.useAction();
/*     */     }
/* 505 */     BlocksAttacksComponent blocksAttacksComponent = (BlocksAttacksComponent)stack.get(DataComponentTypes.BLOCKS_ATTACKS);
/* 506 */     return (blocksAttacksComponent != null) ? UseAction.BLOCK : UseAction.NONE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMaxUseTime(ItemStack stack, LivingEntity user) {
/* 515 */     ConsumableComponent consumableComponent = (ConsumableComponent)stack.get(DataComponentTypes.CONSUMABLE);
/* 516 */     if (consumableComponent != null) {
/* 517 */       return consumableComponent.getConsumeTicks();
/*     */     }
/* 519 */     BlocksAttacksComponent blocksAttacksComponent = (BlocksAttacksComponent)stack.get(DataComponentTypes.BLOCKS_ATTACKS);
/* 520 */     return (blocksAttacksComponent != null) ? 72000 : 0;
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
/*     */   public boolean onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) {
/* 537 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/*     */   public void appendTooltip(ItemStack stack, TooltipContext context, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer, TooltipType type) {}
/*     */ 
/*     */   
/*     */   public Optional<TooltipData> getTooltipData(ItemStack stack) {
/* 547 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   public final String getTranslationKey() {
/* 555 */     return this.translationKey;
/*     */   }
/*     */   
/*     */   public final Text getName() {
/* 559 */     return (Text)this.components.getOrDefault(DataComponentTypes.ITEM_NAME, ScreenTexts.EMPTY);
/*     */   }
/*     */   
/*     */   public Text getName(ItemStack stack) {
/* 563 */     return (Text)stack.getComponents().getOrDefault(DataComponentTypes.ITEM_NAME, ScreenTexts.EMPTY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean hasGlint(ItemStack stack) {
/* 572 */     return stack.hasEnchantments();
/*     */   }
/*     */   
/*     */   protected static BlockHitResult raycast(World world, PlayerEntity player, RaycastContext.FluidHandling fluidHandling) {
/* 576 */     Vec3d vec3d = player.getEyePos();
/* 577 */     Vec3d vec3d2 = vec3d.add(player.getRotationVector(player.getPitch(), player.getYaw()).multiply(player.getBlockInteractionRange()));
/* 578 */     return world.raycast(new RaycastContext(vec3d, vec3d2, RaycastContext.ShapeType.OUTLINE, fluidHandling, (Entity)player));
/*     */   }
/*     */   
/*     */   public boolean isUsedOnRelease(ItemStack stack) {
/* 582 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack getDefaultStack() {
/* 592 */     return new ItemStack(this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canBeNested() {
/* 599 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public FeatureSet getRequiredFeatures() {
/* 604 */     return this.requiredFeatures;
/*     */   }
/*     */   
/*     */   public boolean shouldShowOperatorBlockWarnings(ItemStack stack, @Nullable PlayerEntity player) {
/* 608 */     return false;
/*     */   }
/*     */   static {
/*     */     ENTRY_CODEC = Registries.ITEM.getEntryCodec().validate(entry -> entry.matches((RegistryEntry)Items.AIR.getRegistryEntry()) ? DataResult.error(()) : DataResult.success(entry));
/*     */   }
/*     */   public static class Settings implements FabricItem.Settings { private static final RegistryKeyedValue<Item, String> BLOCK_PREFIXED_TRANSLATION_KEY; private static final RegistryKeyedValue<Item, String> ITEM_PREFIXED_TRANSLATION_KEY; private final ComponentMap.Builder components = ComponentMap.builder().addAll(DataComponentTypes.DEFAULT_ITEM_COMPONENTS); @Nullable
/*     */     Item recipeRemainder; FeatureSet requiredFeatures = FeatureFlags.VANILLA_FEATURES; @Nullable
/*     */     private RegistryKey<Item> registryKey; private RegistryKeyedValue<Item, String> translationKey = ITEM_PREFIXED_TRANSLATION_KEY; private RegistryKeyedValue<Item, Identifier> modelId = RegistryKey::getValue;
/*     */     static {
/* 617 */       BLOCK_PREFIXED_TRANSLATION_KEY = (key -> Util.createTranslationKey("block", key.getValue()));
/* 618 */       ITEM_PREFIXED_TRANSLATION_KEY = (key -> Util.createTranslationKey("item", key.getValue()));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Settings food(FoodComponent foodComponent) {
/* 636 */       return food(foodComponent, ConsumableComponents.FOOD);
/*     */     }
/*     */     
/*     */     public Settings food(FoodComponent foodComponent, ConsumableComponent consumableComponent) {
/* 640 */       return component(DataComponentTypes.FOOD, foodComponent).component(DataComponentTypes.CONSUMABLE, consumableComponent);
/*     */     }
/*     */     
/*     */     public Settings useRemainder(Item convertInto) {
/* 644 */       return component(DataComponentTypes.USE_REMAINDER, new UseRemainderComponent(new ItemStack(convertInto)));
/*     */     }
/*     */     
/*     */     public Settings useCooldown(float seconds) {
/* 648 */       return component(DataComponentTypes.USE_COOLDOWN, new UseCooldownComponent(seconds));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Settings maxCount(int maxCount) {
/* 664 */       return component(DataComponentTypes.MAX_STACK_SIZE, Integer.valueOf(maxCount));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Settings maxDamage(int maxDamage) {
/* 677 */       component(DataComponentTypes.MAX_DAMAGE, Integer.valueOf(maxDamage));
/* 678 */       component(DataComponentTypes.MAX_STACK_SIZE, Integer.valueOf(1));
/* 679 */       component(DataComponentTypes.DAMAGE, Integer.valueOf(0));
/* 680 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Settings recipeRemainder(Item recipeRemainder) {
/* 690 */       this.recipeRemainder = recipeRemainder;
/* 691 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Settings rarity(Rarity rarity) {
/* 704 */       return component(DataComponentTypes.RARITY, rarity);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Settings fireproof() {
/* 713 */       return component(DataComponentTypes.DAMAGE_RESISTANT, new DamageResistantComponent(DamageTypeTags.IS_FIRE));
/*     */     }
/*     */     
/*     */     public Settings jukeboxPlayable(RegistryKey<JukeboxSong> songKey) {
/* 717 */       return component(DataComponentTypes.JUKEBOX_PLAYABLE, new JukeboxPlayableComponent(new LazyRegistryEntryReference(songKey)));
/*     */     }
/*     */     
/*     */     public Settings enchantable(int enchantability) {
/* 721 */       return component(DataComponentTypes.ENCHANTABLE, new EnchantableComponent(enchantability));
/*     */     }
/*     */     
/*     */     public Settings repairable(Item repairIngredient) {
/* 725 */       return component(DataComponentTypes.REPAIRABLE, new RepairableComponent((RegistryEntryList)RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)repairIngredient.getRegistryEntry() })));
/*     */     }
/*     */     
/*     */     public Settings repairable(TagKey<Item> repairIngredientsTag) {
/* 729 */       RegistryEntryLookup<Item> registryEntryLookup = Registries.createEntryLookup((Registry)Registries.ITEM);
/* 730 */       return component(DataComponentTypes.REPAIRABLE, new RepairableComponent((RegistryEntryList)registryEntryLookup.getOrThrow(repairIngredientsTag)));
/*     */     }
/*     */     
/*     */     public Settings equippable(EquipmentSlot slot) {
/* 734 */       return component(DataComponentTypes.EQUIPPABLE, EquippableComponent.builder(slot).build());
/*     */     }
/*     */     
/*     */     public Settings equippableUnswappable(EquipmentSlot slot) {
/* 738 */       return component(DataComponentTypes.EQUIPPABLE, EquippableComponent.builder(slot).swappable(false).build());
/*     */     }
/*     */     
/*     */     public Settings tool(ToolMaterial material, TagKey<Block> effectiveBlocks, float attackDamage, float attackSpeed, float disableBlockingForSeconds) {
/* 742 */       return material.applyToolSettings(this, effectiveBlocks, attackDamage, attackSpeed, disableBlockingForSeconds);
/*     */     }
/*     */     
/*     */     public Settings pickaxe(ToolMaterial material, float attackDamage, float attackSpeed) {
/* 746 */       return tool(material, BlockTags.PICKAXE_MINEABLE, attackDamage, attackSpeed, 0.0F);
/*     */     }
/*     */     
/*     */     public Settings axe(ToolMaterial material, float attackDamage, float attackSpeed) {
/* 750 */       return tool(material, BlockTags.AXE_MINEABLE, attackDamage, attackSpeed, 5.0F);
/*     */     }
/*     */     
/*     */     public Settings hoe(ToolMaterial material, float attackDamage, float attackSpeed) {
/* 754 */       return tool(material, BlockTags.HOE_MINEABLE, attackDamage, attackSpeed, 0.0F);
/*     */     }
/*     */     
/*     */     public Settings shovel(ToolMaterial material, float attackDamage, float attackSpeed) {
/* 758 */       return tool(material, BlockTags.SHOVEL_MINEABLE, attackDamage, attackSpeed, 0.0F);
/*     */     }
/*     */     
/*     */     public Settings sword(ToolMaterial material, float attackDamage, float attackSpeed) {
/* 762 */       return material.applySwordSettings(this, attackDamage, attackSpeed);
/*     */     }
/*     */     
/*     */     public Settings armor(ArmorMaterial material, EquipmentType type) {
/* 766 */       return maxDamage(type.getMaxDamage(material.durability()))
/* 767 */         .attributeModifiers(material.createAttributeModifiers(type))
/* 768 */         .enchantable(material.enchantmentValue())
/*     */         
/* 770 */         .<EquippableComponent>component(DataComponentTypes.EQUIPPABLE, EquippableComponent.builder(type.getEquipmentSlot()).equipSound(material.equipSound()).model(material.assetId()).build())
/*     */         
/* 772 */         .repairable(material.repairIngredient());
/*     */     }
/*     */     
/*     */     public Settings wolfArmor(ArmorMaterial material) {
/* 776 */       return maxDamage(EquipmentType.BODY.getMaxDamage(material.durability()))
/* 777 */         .attributeModifiers(material.createAttributeModifiers(EquipmentType.BODY))
/* 778 */         .repairable(material.repairIngredient())
/* 779 */         .<EquippableComponent>component(DataComponentTypes.EQUIPPABLE, 
/*     */           
/* 781 */           EquippableComponent.builder(EquipmentSlot.BODY)
/* 782 */           .equipSound(material.equipSound())
/* 783 */           .model(material.assetId())
/* 784 */           .allowedEntities((RegistryEntryList)RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)EntityType.WOLF.getRegistryEntry()
/* 785 */               })).canBeSheared(true)
/* 786 */           .shearingSound(Registries.SOUND_EVENT.getEntry(SoundEvents.ITEM_ARMOR_UNEQUIP_WOLF))
/* 787 */           .build())
/*     */         
/* 789 */         .<RegistryEntry.Reference>component(DataComponentTypes.BREAK_SOUND, SoundEvents.ITEM_WOLF_ARMOR_BREAK)
/* 790 */         .maxCount(1);
/*     */     }
/*     */     
/*     */     public Settings horseArmor(ArmorMaterial material) {
/* 794 */       RegistryEntryLookup<EntityType<?>> registryEntryLookup = Registries.createEntryLookup((Registry)Registries.ENTITY_TYPE);
/* 795 */       return attributeModifiers(material.createAttributeModifiers(EquipmentType.BODY))
/* 796 */         .<EquippableComponent>component(DataComponentTypes.EQUIPPABLE, 
/*     */           
/* 798 */           EquippableComponent.builder(EquipmentSlot.BODY)
/* 799 */           .equipSound((RegistryEntry)SoundEvents.ENTITY_HORSE_ARMOR)
/* 800 */           .model(material.assetId())
/* 801 */           .allowedEntities((RegistryEntryList)registryEntryLookup.getOrThrow(EntityTypeTags.CAN_WEAR_HORSE_ARMOR))
/* 802 */           .damageOnHurt(false)
/* 803 */           .canBeSheared(true)
/* 804 */           .shearingSound((RegistryEntry)SoundEvents.ITEM_HORSE_ARMOR_UNEQUIP)
/* 805 */           .build())
/*     */         
/* 807 */         .maxCount(1);
/*     */     }
/*     */     
/*     */     public Settings trimMaterial(RegistryKey<ArmorTrimMaterial> trimMaterial) {
/* 811 */       return component(DataComponentTypes.PROVIDES_TRIM_MATERIAL, new ProvidesTrimMaterialComponent(trimMaterial));
/*     */     }
/*     */     
/*     */     public Settings requires(FeatureFlag... features) {
/* 815 */       this.requiredFeatures = FeatureFlags.FEATURE_MANAGER.featureSetOf(features);
/* 816 */       return this;
/*     */     }
/*     */     
/*     */     public Settings registryKey(RegistryKey<Item> registryKey) {
/* 820 */       this.registryKey = registryKey;
/* 821 */       return this;
/*     */     }
/*     */     
/*     */     public Settings translationKey(String translationKey) {
/* 825 */       this.translationKey = RegistryKeyedValue.fixed(translationKey);
/* 826 */       return this;
/*     */     }
/*     */     
/*     */     public Settings useBlockPrefixedTranslationKey() {
/* 830 */       this.translationKey = BLOCK_PREFIXED_TRANSLATION_KEY;
/* 831 */       return this;
/*     */     }
/*     */     
/*     */     public Settings useItemPrefixedTranslationKey() {
/* 835 */       this.translationKey = ITEM_PREFIXED_TRANSLATION_KEY;
/* 836 */       return this;
/*     */     }
/*     */     
/*     */     protected String getTranslationKey() {
/* 840 */       return (String)this.translationKey.get(Objects.<RegistryKey>requireNonNull(this.registryKey, "Item id not set"));
/*     */     }
/*     */     
/*     */     public Identifier getModelId() {
/* 844 */       return (Identifier)this.modelId.get(Objects.<RegistryKey>requireNonNull(this.registryKey, "Item id not set"));
/*     */     }
/*     */     
/*     */     public <T> Settings component(ComponentType<T> type, T value) {
/* 848 */       this.components.add(type, value);
/* 849 */       return this;
/*     */     }
/*     */     
/*     */     public Settings attributeModifiers(AttributeModifiersComponent attributeModifiersComponent) {
/* 853 */       return component(DataComponentTypes.ATTRIBUTE_MODIFIERS, attributeModifiersComponent);
/*     */     }
/*     */     
/*     */     ComponentMap getValidatedComponents(Text name, Identifier modelId) {
/* 857 */       ComponentMap componentMap = this.components.add(DataComponentTypes.ITEM_NAME, name).add(DataComponentTypes.ITEM_MODEL, modelId).build();
/* 858 */       if (componentMap.contains(DataComponentTypes.DAMAGE) && ((Integer)componentMap.getOrDefault(DataComponentTypes.MAX_STACK_SIZE, Integer.valueOf(1))).intValue() > 1) {
/* 859 */         throw new IllegalStateException("Item cannot have both durability and be stackable");
/*     */       }
/* 861 */       return componentMap;
/*     */     } }
/*     */ 
/*     */ 
/*     */   
/*     */   class null
/*     */     implements TooltipContext
/*     */   {
/*     */     @Nullable
/*     */     public RegistryWrapper.WrapperLookup getRegistryLookup() {
/* 871 */       return null;
/*     */     }
/*     */ 
/*     */     
/*     */     public float getUpdateTickRate() {
/* 876 */       return 20.0F;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public MapState getMapState(MapIdComponent mapIdComponent)
/*     */     {
/* 882 */       return null; } } public static interface TooltipContext { public static final TooltipContext DEFAULT = new TooltipContext() { @Nullable public RegistryWrapper.WrapperLookup getRegistryLookup() { return null; } public float getUpdateTickRate() { return 20.0F; } @Nullable public MapState getMapState(MapIdComponent mapIdComponent) { return null; }
/*     */          }
/*     */     ;
/*     */     
/*     */     @Nullable
/*     */     RegistryWrapper.WrapperLookup getRegistryLookup();
/*     */     
/*     */     float getUpdateTickRate();
/*     */     
/*     */     @Nullable
/*     */     MapState getMapState(MapIdComponent param1MapIdComponent);
/*     */     
/*     */     static TooltipContext create(@Nullable World world) {
/* 895 */       return (world == null) ? DEFAULT : new TooltipContext(world)
/*     */         {
/*     */           public RegistryWrapper.WrapperLookup getRegistryLookup() {
/* 898 */             return (RegistryWrapper.WrapperLookup)this.field_51354.getRegistryManager();
/*     */           }
/*     */ 
/*     */           
/*     */           public float getUpdateTickRate() {
/* 903 */             return this.field_51354.getTickManager().getTickRate();
/*     */           }
/*     */ 
/*     */           
/*     */           public MapState getMapState(MapIdComponent mapIdComponent) {
/* 908 */             return this.field_51354.getMapState(mapIdComponent);
/*     */           }
/*     */         };
/*     */     }
/*     */     
/*     */     static TooltipContext create(RegistryWrapper.WrapperLookup registries) {
/* 914 */       return new TooltipContext(registries)
/*     */         {
/*     */           public RegistryWrapper.WrapperLookup getRegistryLookup() {
/* 917 */             return this.field_51355;
/*     */           }
/*     */ 
/*     */           
/*     */           public float getUpdateTickRate() {
/* 922 */             return 20.0F;
/*     */           }
/*     */           
/*     */           @Nullable
/*     */           public MapState getMapState(MapIdComponent mapIdComponent)
/*     */           {
/* 928 */             return null; } }; } } class null implements TooltipContext { null(World world) {} public RegistryWrapper.WrapperLookup getRegistryLookup() { return (RegistryWrapper.WrapperLookup)this.field_51354.getRegistryManager(); } public float getUpdateTickRate() { return this.field_51354.getTickManager().getTickRate(); } public MapState getMapState(MapIdComponent mapIdComponent) { return this.field_51354.getMapState(mapIdComponent); } } class null implements TooltipContext { @Nullable public MapState getMapState(MapIdComponent mapIdComponent) { return null; }
/*     */ 
/*     */     
/*     */     null(RegistryWrapper.WrapperLookup wrapperLookup) {}
/*     */     
/*     */     public RegistryWrapper.WrapperLookup getRegistryLookup() {
/*     */       return this.field_51355;
/*     */     }
/*     */     
/*     */     public float getUpdateTickRate() {
/*     */       return 20.0F;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\Item.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */