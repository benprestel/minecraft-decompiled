/*      */ package net.minecraft.item;
/*      */ 
/*      */ import com.google.common.collect.Lists;
/*      */ import com.mojang.datafixers.kinds.App;
/*      */ import com.mojang.datafixers.kinds.Applicative;
/*      */ import com.mojang.datafixers.util.Function3;
/*      */ import com.mojang.logging.LogUtils;
/*      */ import com.mojang.serialization.Codec;
/*      */ import com.mojang.serialization.DataResult;
/*      */ import com.mojang.serialization.DynamicOps;
/*      */ import com.mojang.serialization.MapCodec;
/*      */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*      */ import io.netty.handler.codec.DecoderException;
/*      */ import io.netty.handler.codec.EncoderException;
/*      */ import java.util.List;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.function.BiConsumer;
/*      */ import java.util.function.BiFunction;
/*      */ import java.util.function.Consumer;
/*      */ import java.util.function.Function;
/*      */ import java.util.function.Predicate;
/*      */ import java.util.function.UnaryOperator;
/*      */ import java.util.stream.Stream;
/*      */ import net.fabricmc.fabric.api.item.v1.FabricItemStack;
/*      */ import net.minecraft.advancement.criterion.Criteria;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.entity.Spawner;
/*      */ import net.minecraft.block.pattern.CachedBlockPosition;
/*      */ import net.minecraft.component.ComponentChanges;
/*      */ import net.minecraft.component.ComponentHolder;
/*      */ import net.minecraft.component.ComponentMap;
/*      */ import net.minecraft.component.ComponentType;
/*      */ import net.minecraft.component.ComponentsAccess;
/*      */ import net.minecraft.component.DataComponentTypes;
/*      */ import net.minecraft.component.MergedComponentMap;
/*      */ import net.minecraft.component.type.AttributeModifierSlot;
/*      */ import net.minecraft.component.type.AttributeModifiersComponent;
/*      */ import net.minecraft.component.type.BlockPredicatesComponent;
/*      */ import net.minecraft.component.type.ConsumableComponent;
/*      */ import net.minecraft.component.type.ContainerComponent;
/*      */ import net.minecraft.component.type.DamageResistantComponent;
/*      */ import net.minecraft.component.type.EquippableComponent;
/*      */ import net.minecraft.component.type.ItemEnchantmentsComponent;
/*      */ import net.minecraft.component.type.NbtComponent;
/*      */ import net.minecraft.component.type.RepairableComponent;
/*      */ import net.minecraft.component.type.TooltipDisplayComponent;
/*      */ import net.minecraft.component.type.UseCooldownComponent;
/*      */ import net.minecraft.component.type.UseRemainderComponent;
/*      */ import net.minecraft.component.type.WeaponComponent;
/*      */ import net.minecraft.component.type.WrittenBookContentComponent;
/*      */ import net.minecraft.enchantment.Enchantment;
/*      */ import net.minecraft.enchantment.EnchantmentHelper;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EquipmentSlot;
/*      */ import net.minecraft.entity.ItemEntity;
/*      */ import net.minecraft.entity.LivingEntity;
/*      */ import net.minecraft.entity.attribute.EntityAttribute;
/*      */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*      */ import net.minecraft.entity.damage.DamageSource;
/*      */ import net.minecraft.entity.decoration.ItemFrameEntity;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.inventory.StackReference;
/*      */ import net.minecraft.item.consume.UseAction;
/*      */ import net.minecraft.item.tooltip.TooltipAppender;
/*      */ import net.minecraft.item.tooltip.TooltipData;
/*      */ import net.minecraft.item.tooltip.TooltipType;
/*      */ import net.minecraft.network.RegistryByteBuf;
/*      */ import net.minecraft.network.codec.PacketCodec;
/*      */ import net.minecraft.network.codec.PacketCodecs;
/*      */ import net.minecraft.registry.Registries;
/*      */ import net.minecraft.registry.RegistryOps;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.entry.RegistryEntryList;
/*      */ import net.minecraft.registry.tag.TagKey;
/*      */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*      */ import net.minecraft.screen.ScreenTexts;
/*      */ import net.minecraft.screen.slot.Slot;
/*      */ import net.minecraft.server.network.ServerPlayerEntity;
/*      */ import net.minecraft.server.world.ServerWorld;
/*      */ import net.minecraft.stat.Stats;
/*      */ import net.minecraft.text.HoverEvent;
/*      */ import net.minecraft.text.MutableText;
/*      */ import net.minecraft.text.Style;
/*      */ import net.minecraft.text.Text;
/*      */ import net.minecraft.text.Texts;
/*      */ import net.minecraft.util.ActionResult;
/*      */ import net.minecraft.util.ClickType;
/*      */ import net.minecraft.util.Formatting;
/*      */ import net.minecraft.util.Hand;
/*      */ import net.minecraft.util.Rarity;
/*      */ import net.minecraft.util.StringHelper;
/*      */ import net.minecraft.util.Unit;
/*      */ import net.minecraft.util.collection.DefaultedList;
/*      */ import net.minecraft.util.dynamic.Codecs;
/*      */ import net.minecraft.util.dynamic.NullOps;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.WorldView;
/*      */ import org.apache.commons.lang3.function.TriConsumer;
/*      */ import org.apache.commons.lang3.mutable.MutableBoolean;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.slf4j.Logger;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public final class ItemStack
/*      */   implements ComponentHolder, FabricItemStack
/*      */ {
/*  153 */   private static final List<Text> OPERATOR_WARNINGS = (List)List.of(Text.translatable("item.op_warning.line1").formatted(new Formatting[] { Formatting.RED, Formatting.BOLD }, ), Text.translatable("item.op_warning.line2").formatted(Formatting.RED), Text.translatable("item.op_warning.line3").formatted(Formatting.RED)); private static final Text UNBREAKABLE_TEXT = (Text)Text.translatable("item.unbreakable").formatted(Formatting.BLUE); public static final MapCodec<ItemStack> MAP_CODEC = MapCodec.recursive("ItemStack", codec -> RecordCodecBuilder.mapCodec(())); public static final Codec<ItemStack> CODEC = Codec.lazyInitialized(MAP_CODEC::codec); static { Objects.requireNonNull(MAP_CODEC); }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  164 */   public static final Codec<ItemStack> UNCOUNTED_CODEC = Codec.lazyInitialized(() -> RecordCodecBuilder.create(())); public static final Codec<ItemStack> VALIDATED_CODEC = CODEC.validate(ItemStack::validate); public static final Codec<ItemStack> VALIDATED_UNCOUNTED_CODEC = UNCOUNTED_CODEC.validate(ItemStack::validate); public static final Codec<ItemStack> OPTIONAL_CODEC; public static final Codec<ItemStack> REGISTRY_ENTRY_CODEC = Item.ENTRY_CODEC.xmap(ItemStack::new, ItemStack::getRegistryEntry); public static final PacketCodec<RegistryByteBuf, ItemStack> OPTIONAL_PACKET_CODEC = createOptionalPacketCodec(ComponentChanges.PACKET_CODEC); public static final PacketCodec<RegistryByteBuf, ItemStack> LENGTH_PREPENDED_OPTIONAL_PACKET_CODEC = createOptionalPacketCodec(ComponentChanges.LENGTH_PREPENDED_PACKET_CODEC); public static final PacketCodec<RegistryByteBuf, ItemStack> PACKET_CODEC = new PacketCodec<RegistryByteBuf, ItemStack>()
/*      */     {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       public ItemStack decode(RegistryByteBuf registryByteBuf)
/*      */       {
/*  182 */         ItemStack itemStack = (ItemStack)ItemStack.OPTIONAL_PACKET_CODEC.decode(registryByteBuf);
/*  183 */         if (itemStack.isEmpty()) {
/*  184 */           throw new DecoderException("Empty ItemStack not allowed");
/*      */         }
/*  186 */         return itemStack;
/*      */       }
/*      */ 
/*      */       
/*      */       public void encode(RegistryByteBuf registryByteBuf, ItemStack itemStack) {
/*  191 */         if (itemStack.isEmpty()) {
/*  192 */           throw new EncoderException("Empty ItemStack not allowed");
/*      */         }
/*  194 */         ItemStack.OPTIONAL_PACKET_CODEC.encode(registryByteBuf, itemStack);
/*      */       }
/*      */     };
/*      */ 
/*      */   
/*      */   public static final PacketCodec<RegistryByteBuf, List<ItemStack>> OPTIONAL_LIST_PACKET_CODEC = OPTIONAL_PACKET_CODEC.collect(PacketCodecs.toCollection(DefaultedList::ofSize));
/*      */   
/*      */   private static final Logger LOGGER = LogUtils.getLogger();
/*      */   
/*      */   public static final ItemStack EMPTY = new ItemStack((Void)null);
/*      */   
/*      */   private static final Text DISABLED_TEXT = (Text)Text.translatable("item.disabled").formatted(Formatting.RED);
/*      */   
/*      */   private int count;
/*      */   private int bobbingAnimationTime;
/*      */   @Deprecated
/*      */   @Nullable
/*      */   private final Item item;
/*      */   final MergedComponentMap components;
/*      */   @Nullable
/*      */   private Entity holder;
/*      */   
/*      */   static {
/*      */     OPTIONAL_CODEC = Codecs.optional(CODEC).xmap(optional -> (ItemStack)optional.orElse(EMPTY), stack -> stack.isEmpty() ? Optional.empty() : Optional.<ItemStack>of(stack));
/*      */   }
/*      */   
/*      */   public static DataResult<ItemStack> validate(ItemStack stack) {
/*  221 */     DataResult<Unit> dataResult = validateComponents(stack.getComponents());
/*  222 */     if (dataResult.isError()) {
/*  223 */       return dataResult.map(v -> itemStack);
/*      */     }
/*  225 */     if (stack.getCount() > stack.getMaxCount())
/*  226 */       return DataResult.error(() -> "Item stack with stack size of " + itemStack.getCount() + " was larger than maximum: " + itemStack.getMaxCount()); 
/*  227 */     return DataResult.success(stack);
/*      */   }
/*      */ 
/*      */   
/*      */   private static PacketCodec<RegistryByteBuf, ItemStack> createOptionalPacketCodec(PacketCodec<RegistryByteBuf, ComponentChanges> componentsPacketCodec) {
/*  232 */     return new PacketCodec<RegistryByteBuf, ItemStack>(componentsPacketCodec) {
/*      */         public ItemStack decode(RegistryByteBuf registryByteBuf) {
/*  234 */           int i = registryByteBuf.readVarInt();
/*  235 */           if (i <= 0) {
/*  236 */             return ItemStack.EMPTY;
/*      */           }
/*  238 */           RegistryEntry<Item> registryEntry = (RegistryEntry<Item>)Item.ENTRY_PACKET_CODEC.decode(registryByteBuf);
/*  239 */           ComponentChanges componentChanges = (ComponentChanges)this.field_58142.decode(registryByteBuf);
/*  240 */           return new ItemStack(registryEntry, i, componentChanges);
/*      */         }
/*      */ 
/*      */         
/*      */         public void encode(RegistryByteBuf registryByteBuf, ItemStack itemStack) {
/*  245 */           if (itemStack.isEmpty()) {
/*  246 */             registryByteBuf.writeVarInt(0); return;
/*      */           } 
/*  248 */           registryByteBuf.writeVarInt(itemStack.getCount());
/*  249 */           Item.ENTRY_PACKET_CODEC.encode(registryByteBuf, itemStack.getRegistryEntry());
/*  250 */           this.field_58142.encode(registryByteBuf, itemStack.components.getChanges());
/*      */         }
/*      */       };
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static PacketCodec<RegistryByteBuf, ItemStack> createExtraValidatingPacketCodec(PacketCodec<RegistryByteBuf, ItemStack> basePacketCodec) {
/*  264 */     return new PacketCodec<RegistryByteBuf, ItemStack>(basePacketCodec) {
/*      */         public ItemStack decode(RegistryByteBuf registryByteBuf) {
/*  266 */           ItemStack itemStack = (ItemStack)this.field_51399.decode(registryByteBuf);
/*  267 */           if (!itemStack.isEmpty()) {
/*  268 */             RegistryOps<Unit> registryOps = registryByteBuf.getRegistryManager().getOps((DynamicOps)NullOps.INSTANCE);
/*  269 */             ItemStack.CODEC.encodeStart((DynamicOps)registryOps, itemStack).getOrThrow(DecoderException::new);
/*      */           } 
/*      */           
/*  272 */           return itemStack;
/*      */         }
/*      */         
/*      */         public void encode(RegistryByteBuf registryByteBuf, ItemStack itemStack) {
/*  276 */           this.field_51399.encode(registryByteBuf, itemStack);
/*      */         }
/*      */       };
/*      */   }
/*      */   
/*      */   public Optional<TooltipData> getTooltipData() {
/*  282 */     return getItem().getTooltipData(this);
/*      */   }
/*      */ 
/*      */   
/*      */   public ComponentMap getComponents() {
/*  287 */     return !isEmpty() ? (ComponentMap)this.components : ComponentMap.EMPTY;
/*      */   }
/*      */   
/*      */   public ComponentMap getDefaultComponents() {
/*  291 */     return !isEmpty() ? getItem().getComponents() : ComponentMap.EMPTY;
/*      */   }
/*      */   
/*      */   public ComponentChanges getComponentChanges() {
/*  295 */     return !isEmpty() ? this.components.getChanges() : ComponentChanges.EMPTY;
/*      */   }
/*      */   
/*      */   public ComponentMap getImmutableComponents() {
/*  299 */     return !isEmpty() ? this.components.immutableCopy() : ComponentMap.EMPTY;
/*      */   }
/*      */   
/*      */   public boolean hasChangedComponent(ComponentType<?> type) {
/*  303 */     return (!isEmpty() && this.components.hasChanged(type));
/*      */   }
/*      */   
/*      */   public ItemStack(ItemConvertible item) {
/*  307 */     this(item, 1);
/*      */   }
/*      */   
/*      */   public ItemStack(RegistryEntry<Item> entry) {
/*  311 */     this((ItemConvertible)entry.value(), 1);
/*      */   }
/*      */   
/*      */   public ItemStack(RegistryEntry<Item> item, int count, ComponentChanges changes) {
/*  315 */     this((ItemConvertible)item.value(), count, MergedComponentMap.create(((Item)item.value()).getComponents(), changes));
/*      */   }
/*      */   
/*      */   public ItemStack(RegistryEntry<Item> itemEntry, int count) {
/*  319 */     this((ItemConvertible)itemEntry.value(), count);
/*      */   }
/*      */   
/*      */   public ItemStack(ItemConvertible item, int count) {
/*  323 */     this(item, count, new MergedComponentMap(item.asItem().getComponents()));
/*      */   }
/*      */   
/*      */   private ItemStack(ItemConvertible item, int count, MergedComponentMap components) {
/*  327 */     this.item = item.asItem();
/*  328 */     this.count = count;
/*  329 */     this.components = components;
/*  330 */     getItem().postProcessComponents(this);
/*      */   }
/*      */   
/*      */   private ItemStack(@Nullable Void v) {
/*  334 */     this.item = null;
/*  335 */     this.components = new MergedComponentMap(ComponentMap.EMPTY);
/*      */   }
/*      */   
/*      */   public static DataResult<Unit> validateComponents(ComponentMap components) {
/*  339 */     if (components.contains(DataComponentTypes.MAX_DAMAGE) && ((Integer)components.getOrDefault(DataComponentTypes.MAX_STACK_SIZE, Integer.valueOf(1))).intValue() > 1) {
/*  340 */       return DataResult.error(() -> "Item cannot be both damageable and stackable");
/*      */     }
/*  342 */     ContainerComponent containerComponent = (ContainerComponent)components.getOrDefault(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT);
/*      */     
/*  344 */     for (ItemStack itemStack : containerComponent.iterateNonEmpty()) {
/*  345 */       int i = itemStack.getCount();
/*  346 */       int j = itemStack.getMaxCount();
/*  347 */       if (i > j) {
/*  348 */         return DataResult.error(() -> "Item stack with count of " + i + " was larger than maximum: " + j);
/*      */       }
/*      */     } 
/*      */     
/*  352 */     return DataResult.success(Unit.INSTANCE);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isEmpty() {
/*  360 */     return (this == EMPTY || this.item == Items.AIR || this.count <= 0);
/*      */   }
/*      */   
/*      */   public boolean isItemEnabled(FeatureSet enabledFeatures) {
/*  364 */     return (isEmpty() || getItem().isEnabled(enabledFeatures));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ItemStack split(int amount) {
/*  387 */     int i = Math.min(amount, getCount());
/*  388 */     ItemStack itemStack = copyWithCount(i);
/*  389 */     decrement(i);
/*  390 */     return itemStack;
/*      */   }
/*      */   
/*      */   public ItemStack copyAndEmpty() {
/*  394 */     if (isEmpty()) {
/*  395 */       return EMPTY;
/*      */     }
/*  397 */     ItemStack itemStack = copy();
/*  398 */     setCount(0);
/*  399 */     return itemStack;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Item getItem() {
/*  409 */     return isEmpty() ? Items.AIR : this.item;
/*      */   }
/*      */   
/*      */   public RegistryEntry<Item> getRegistryEntry() {
/*  413 */     return (RegistryEntry<Item>)getItem().getRegistryEntry();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isIn(TagKey<Item> tag) {
/*  420 */     return getItem().getRegistryEntry().isIn(tag);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isOf(Item item) {
/*  427 */     return (getItem() == item);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean itemMatches(Predicate<RegistryEntry<Item>> predicate) {
/*  437 */     return predicate.test(getItem().getRegistryEntry());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean itemMatches(RegistryEntry<Item> itemEntry) {
/*  447 */     return (getItem().getRegistryEntry() == itemEntry);
/*      */   }
/*      */   
/*      */   public boolean isIn(RegistryEntryList<Item> registryEntryList) {
/*  451 */     return registryEntryList.contains(getRegistryEntry());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Stream<TagKey<Item>> streamTags() {
/*  460 */     return getItem().getRegistryEntry().streamTags();
/*      */   }
/*      */   
/*      */   public ActionResult useOnBlock(ItemUsageContext context) {
/*  464 */     PlayerEntity playerEntity = context.getPlayer();
/*  465 */     BlockPos blockPos = context.getBlockPos();
/*  466 */     if (playerEntity != null && !(playerEntity.getAbilities()).allowModifyWorld && !canPlaceOn(new CachedBlockPosition((WorldView)context.getWorld(), blockPos, false))) {
/*  467 */       return (ActionResult)ActionResult.PASS;
/*      */     }
/*  469 */     Item item = getItem();
/*  470 */     ActionResult actionResult = item.useOnBlock(context);
/*  471 */     if (playerEntity != null && actionResult instanceof ActionResult.Success) { ActionResult.Success success = (ActionResult.Success)actionResult; if (success.shouldIncrementStat()) {
/*  472 */         playerEntity.incrementStat(Stats.USED.getOrCreateStat(item));
/*      */       } }
/*      */     
/*  475 */     return actionResult;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getMiningSpeedMultiplier(BlockState state) {
/*  480 */     return getItem().getMiningSpeed(this, state);
/*      */   }
/*      */   
/*      */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/*  484 */     ItemStack itemStack = copy();
/*  485 */     boolean bl = (getMaxUseTime((LivingEntity)user) <= 0);
/*  486 */     ActionResult actionResult = getItem().use(world, user, hand);
/*  487 */     if (bl && actionResult instanceof ActionResult.Success) { ActionResult.Success success = (ActionResult.Success)actionResult;
/*  488 */       return (ActionResult)success.withNewHandStack((success.getNewHandStack() == null) ? 
/*  489 */           applyRemainderAndCooldown((LivingEntity)user, itemStack) : success.getNewHandStack().applyRemainderAndCooldown((LivingEntity)user, itemStack)); }
/*      */     
/*  491 */     return actionResult;
/*      */   }
/*      */   
/*      */   public ItemStack finishUsing(World world, LivingEntity user) {
/*  495 */     ItemStack itemStack = copy();
/*  496 */     ItemStack itemStack2 = getItem().finishUsing(this, world, user);
/*  497 */     return itemStack2.applyRemainderAndCooldown(user, itemStack);
/*      */   }
/*      */   
/*      */   private ItemStack applyRemainderAndCooldown(LivingEntity user, ItemStack stack) {
/*  501 */     UseRemainderComponent useRemainderComponent = (UseRemainderComponent)stack.get(DataComponentTypes.USE_REMAINDER);
/*  502 */     UseCooldownComponent useCooldownComponent = (UseCooldownComponent)stack.get(DataComponentTypes.USE_COOLDOWN);
/*  503 */     int i = stack.getCount();
/*  504 */     ItemStack itemStack = this;
/*  505 */     if (useRemainderComponent != null) {
/*  506 */       Objects.requireNonNull(user); itemStack = useRemainderComponent.convert(itemStack, i, user.isInCreativeMode(), user::giveOrDropStack);
/*      */     } 
/*      */     
/*  509 */     if (useCooldownComponent != null) {
/*  510 */       useCooldownComponent.set(stack, user);
/*      */     }
/*      */     
/*  513 */     return itemStack;
/*      */   }
/*      */   
/*      */   public int getMaxCount() {
/*  517 */     return ((Integer)getOrDefault(DataComponentTypes.MAX_STACK_SIZE, Integer.valueOf(1))).intValue();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isStackable() {
/*  527 */     return (getMaxCount() > 1 && (!isDamageable() || !isDamaged()));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isDamageable() {
/*  541 */     return (contains(DataComponentTypes.MAX_DAMAGE) && !contains(DataComponentTypes.UNBREAKABLE) && contains(DataComponentTypes.DAMAGE));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isDamaged() {
/*  551 */     return (isDamageable() && getDamage() > 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getDamage() {
/*  565 */     return MathHelper.clamp(((Integer)getOrDefault(DataComponentTypes.DAMAGE, Integer.valueOf(0))).intValue(), 0, getMaxDamage());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDamage(int damage) {
/*  579 */     set(DataComponentTypes.DAMAGE, Integer.valueOf(MathHelper.clamp(damage, 0, getMaxDamage())));
/*      */   }
/*      */   
/*      */   public int getMaxDamage() {
/*  583 */     return ((Integer)getOrDefault(DataComponentTypes.MAX_DAMAGE, Integer.valueOf(0))).intValue();
/*      */   }
/*      */   
/*      */   public boolean shouldBreak() {
/*  587 */     return (isDamageable() && getDamage() >= getMaxDamage());
/*      */   }
/*      */   
/*      */   public boolean willBreakNextUse() {
/*  591 */     return (isDamageable() && getDamage() >= getMaxDamage() - 1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void damage(int amount, ServerWorld world, @Nullable ServerPlayerEntity player, Consumer<Item> breakCallback) {
/*  607 */     int i = calculateDamage(amount, world, player);
/*  608 */     if (i != 0) {
/*  609 */       onDurabilityChange(getDamage() + i, player, breakCallback);
/*      */     }
/*      */   }
/*      */   
/*      */   private int calculateDamage(int baseDamage, ServerWorld world, @Nullable ServerPlayerEntity player) {
/*  614 */     if (!isDamageable())
/*  615 */       return 0; 
/*  616 */     if (player != null && player.isInCreativeMode()) {
/*  617 */       return 0;
/*      */     }
/*  619 */     return (baseDamage > 0) ? EnchantmentHelper.getItemDamage(world, this, baseDamage) : baseDamage;
/*      */   }
/*      */ 
/*      */   
/*      */   private void onDurabilityChange(int damage, @Nullable ServerPlayerEntity player, Consumer<Item> breakCallback) {
/*  624 */     if (player != null) {
/*  625 */       Criteria.ITEM_DURABILITY_CHANGED.trigger(player, this, damage);
/*      */     }
/*      */     
/*  628 */     setDamage(damage);
/*  629 */     if (shouldBreak()) {
/*  630 */       Item item = getItem();
/*  631 */       decrement(1);
/*  632 */       breakCallback.accept(item);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void damage(int amount, PlayerEntity player) {
/*  637 */     if (player instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)player;
/*  638 */       int i = calculateDamage(amount, serverPlayerEntity.getWorld(), serverPlayerEntity);
/*  639 */       if (i == 0) {
/*      */         return;
/*      */       }
/*      */       
/*  643 */       int j = Math.min(getDamage() + i, getMaxDamage() - 1);
/*  644 */       onDurabilityChange(j, serverPlayerEntity, item -> {
/*      */           
/*      */           }); }
/*      */   
/*      */   } public void damage(int amount, LivingEntity entity, Hand hand) {
/*  649 */     damage(amount, entity, LivingEntity.getSlotForHand(hand));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void damage(int amount, LivingEntity entity, EquipmentSlot slot) {
/*  670 */     World world = entity.getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  675 */       ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity; damage(amount, serverWorld, (entity instanceof ServerPlayerEntity) ? serverPlayerEntity : null, item -> livingEntity.sendEquipmentBreakStatus(item, equipmentSlot)); }
/*      */   
/*      */   }
/*      */ 
/*      */   
/*      */   public ItemStack damage(int amount, ItemConvertible itemAfterBreaking, LivingEntity entity, EquipmentSlot slot) {
/*  681 */     damage(amount, entity, slot);
/*  682 */     if (isEmpty()) {
/*  683 */       ItemStack itemStack = copyComponentsToNewStackIgnoreEmpty(itemAfterBreaking, 1);
/*  684 */       if (itemStack.isDamageable()) {
/*  685 */         itemStack.setDamage(0);
/*      */       }
/*      */       
/*  688 */       return itemStack;
/*      */     } 
/*  690 */     return this;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isItemBarVisible() {
/*  695 */     return getItem().isItemBarVisible(this);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getItemBarStep() {
/*  702 */     return getItem().getItemBarStep(this);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getItemBarColor() {
/*  709 */     return getItem().getItemBarColor(this);
/*      */   }
/*      */   
/*      */   public boolean onStackClicked(Slot slot, ClickType clickType, PlayerEntity player) {
/*  713 */     return getItem().onStackClicked(this, slot, clickType, player);
/*      */   }
/*      */   
/*      */   public boolean onClicked(ItemStack stack, Slot slot, ClickType clickType, PlayerEntity player, StackReference cursorStackReference) {
/*  717 */     return getItem().onClicked(this, stack, slot, clickType, player, cursorStackReference);
/*      */   }
/*      */   
/*      */   public boolean postHit(LivingEntity target, LivingEntity user) {
/*  721 */     Item item = getItem();
/*  722 */     item.postHit(this, target, user);
/*  723 */     if (contains(DataComponentTypes.WEAPON)) {
/*  724 */       if (user instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)user;
/*  725 */         playerEntity.incrementStat(Stats.USED.getOrCreateStat(item)); }
/*      */ 
/*      */       
/*  728 */       return true;
/*      */     } 
/*  730 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void postDamageEntity(LivingEntity target, LivingEntity user) {
/*  735 */     getItem().postDamageEntity(this, target, user);
/*  736 */     WeaponComponent weaponComponent = (WeaponComponent)get(DataComponentTypes.WEAPON);
/*  737 */     if (weaponComponent != null) {
/*  738 */       damage(weaponComponent.itemDamagePerAttack(), user, EquipmentSlot.MAINHAND);
/*      */     }
/*      */   }
/*      */   
/*      */   public void postMine(World world, BlockState state, BlockPos pos, PlayerEntity miner) {
/*  743 */     Item item = getItem();
/*  744 */     if (item.postMine(this, world, state, pos, (LivingEntity)miner)) {
/*  745 */       miner.incrementStat(Stats.USED.getOrCreateStat(item));
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isSuitableFor(BlockState state) {
/*  759 */     return getItem().isCorrectForDrops(this, state);
/*      */   }
/*      */   
/*      */   public ActionResult useOnEntity(PlayerEntity user, LivingEntity entity, Hand hand) {
/*  763 */     EquippableComponent equippableComponent = (EquippableComponent)get(DataComponentTypes.EQUIPPABLE);
/*  764 */     if (equippableComponent != null && equippableComponent.equipOnInteract()) {
/*  765 */       ActionResult actionResult = equippableComponent.equipOnInteract(user, entity, this);
/*  766 */       if (actionResult != ActionResult.PASS) {
/*  767 */         return actionResult;
/*      */       }
/*      */     } 
/*      */     
/*  771 */     return getItem().useOnEntity(this, user, entity, hand);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ItemStack copy() {
/*  783 */     if (isEmpty()) {
/*  784 */       return EMPTY;
/*      */     }
/*  786 */     ItemStack itemStack = new ItemStack(getItem(), this.count, this.components.copy());
/*  787 */     itemStack.setBobbingAnimationTime(getBobbingAnimationTime());
/*  788 */     return itemStack;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ItemStack copyWithCount(int count) {
/*  803 */     if (isEmpty()) {
/*  804 */       return EMPTY;
/*      */     }
/*  806 */     ItemStack itemStack = copy();
/*  807 */     itemStack.setCount(count);
/*  808 */     return itemStack;
/*      */   }
/*      */ 
/*      */   
/*      */   public ItemStack withItem(ItemConvertible item) {
/*  813 */     return copyComponentsToNewStack(item, getCount());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ItemStack copyComponentsToNewStack(ItemConvertible item, int count) {
/*  827 */     return isEmpty() ? EMPTY : copyComponentsToNewStackIgnoreEmpty(item, count);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private ItemStack copyComponentsToNewStackIgnoreEmpty(ItemConvertible item, int count) {
/*  841 */     return new ItemStack((RegistryEntry<Item>)item.asItem().getRegistryEntry(), count, this.components.getChanges());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean areEqual(ItemStack left, ItemStack right) {
/*  851 */     if (left == right) {
/*  852 */       return true;
/*      */     }
/*  854 */     return (left.getCount() != right.getCount()) ? false : areItemsAndComponentsEqual(left, right);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public static boolean stacksEqual(List<ItemStack> left, List<ItemStack> right) {
/*  860 */     if (left.size() != right.size()) {
/*  861 */       return false;
/*      */     }
/*  863 */     for (int i = 0; i < left.size(); i++) {
/*  864 */       if (!areEqual(left.get(i), right.get(i))) {
/*  865 */         return false;
/*      */       }
/*      */     } 
/*      */     
/*  869 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean areItemsEqual(ItemStack left, ItemStack right) {
/*  880 */     return left.isOf(right.getItem());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static boolean areItemsAndComponentsEqual(ItemStack stack, ItemStack otherStack) {
/*  894 */     if (!stack.isOf(otherStack.getItem())) {
/*  895 */       return false;
/*      */     }
/*  897 */     return (stack.isEmpty() && otherStack.isEmpty()) ? true : Objects.equals(stack.components, otherStack.components);
/*      */   }
/*      */ 
/*      */   
/*      */   public static MapCodec<ItemStack> createOptionalCodec(String fieldName) {
/*  902 */     return CODEC.lenientOptionalFieldOf(fieldName).xmap(optional -> (ItemStack)optional.orElse(EMPTY), stack -> stack.isEmpty() ? Optional.empty() : Optional.<ItemStack>of(stack));
/*      */   }
/*      */ 
/*      */   
/*      */   public static int hashCode(@Nullable ItemStack stack) {
/*  907 */     if (stack != null) {
/*  908 */       int i = 31 + stack.getItem().hashCode();
/*  909 */       return 31 * i + stack.getComponents().hashCode();
/*      */     } 
/*  911 */     return 0;
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public static int listHashCode(List<ItemStack> stacks) {
/*  917 */     int i = 0;
/*      */     
/*  919 */     for (ItemStack itemStack : stacks) {
/*  920 */       i = i * 31 + hashCode(itemStack);
/*      */     }
/*      */     
/*  923 */     return i;
/*      */   }
/*      */   
/*      */   public String toString() {
/*  927 */     return "" + getCount() + " " + getCount();
/*      */   }
/*      */   
/*      */   public void inventoryTick(World world, Entity entity, @Nullable EquipmentSlot slot) {
/*  931 */     if (this.bobbingAnimationTime > 0) {
/*  932 */       this.bobbingAnimationTime--;
/*      */     }
/*      */     
/*  935 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  936 */       getItem().inventoryTick(this, serverWorld, entity, slot); }
/*      */   
/*      */   }
/*      */   
/*      */   public void onCraftByPlayer(PlayerEntity player, int amount) {
/*  941 */     player.increaseStat(Stats.CRAFTED.getOrCreateStat(getItem()), amount);
/*  942 */     getItem().onCraftByPlayer(this, player);
/*      */   }
/*      */   
/*      */   public void onCraftByCrafter(World world) {
/*  946 */     getItem().onCraft(this, world);
/*      */   }
/*      */   
/*      */   public int getMaxUseTime(LivingEntity user) {
/*  950 */     return getItem().getMaxUseTime(this, user);
/*      */   }
/*      */   
/*      */   public UseAction getUseAction() {
/*  954 */     return getItem().getUseAction(this);
/*      */   }
/*      */   
/*      */   public void onStoppedUsing(World world, LivingEntity user, int remainingUseTicks) {
/*  958 */     ItemStack itemStack = copy();
/*  959 */     if (getItem().onStoppedUsing(this, world, user, remainingUseTicks)) {
/*  960 */       ItemStack itemStack2 = applyRemainderAndCooldown(user, itemStack);
/*  961 */       if (itemStack2 != this) {
/*  962 */         user.setStackInHand(user.getActiveHand(), itemStack2);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public boolean isUsedOnRelease() {
/*  968 */     return getItem().isUsedOnRelease(this);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public <T> T set(ComponentType<T> type, @Nullable T value) {
/*  984 */     return (T)this.components.set(type, value);
/*      */   }
/*      */   
/*      */   public <T> void copy(ComponentType<T> type, ComponentsAccess from) {
/*  988 */     set(type, (T)from.get(type));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public <T, U> T apply(ComponentType<T> type, T defaultValue, U change, BiFunction<T, U, T> applier) {
/* 1011 */     return set(type, applier.apply((T)getOrDefault(type, defaultValue), change));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public <T> T apply(ComponentType<T> type, T defaultValue, UnaryOperator<T> applier) {
/* 1027 */     T object = (T)getOrDefault(type, defaultValue);
/* 1028 */     return set(type, applier.apply(object));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public <T> T remove(ComponentType<? extends T> type) {
/* 1040 */     return (T)this.components.remove(type);
/*      */   }
/*      */   
/*      */   public void applyChanges(ComponentChanges changes) {
/* 1044 */     ComponentChanges componentChanges = this.components.getChanges();
/* 1045 */     this.components.applyChanges(changes);
/* 1046 */     Optional<DataResult.Error<ItemStack>> optional = validate(this).error();
/* 1047 */     if (optional.isPresent()) {
/* 1048 */       LOGGER.error("Failed to apply component patch '{}' to item: '{}'", changes, ((DataResult.Error)optional.get()).message());
/* 1049 */       this.components.setChanges(componentChanges); return;
/*      */     } 
/* 1051 */     getItem().postProcessComponents(this);
/*      */   }
/*      */ 
/*      */   
/*      */   public void applyUnvalidatedChanges(ComponentChanges changes) {
/* 1056 */     this.components.applyChanges(changes);
/* 1057 */     getItem().postProcessComponents(this);
/*      */   }
/*      */   
/*      */   public void applyComponentsFrom(ComponentMap components) {
/* 1061 */     this.components.setAll(components);
/* 1062 */     getItem().postProcessComponents(this);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Text getName() {
/* 1069 */     Text text = getCustomName();
/* 1070 */     return (text != null) ? text : getItemName();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public Text getCustomName() {
/* 1078 */     Text text = (Text)get(DataComponentTypes.CUSTOM_NAME);
/* 1079 */     if (text != null) {
/* 1080 */       return text;
/*      */     }
/* 1082 */     WrittenBookContentComponent writtenBookContentComponent = (WrittenBookContentComponent)get(DataComponentTypes.WRITTEN_BOOK_CONTENT);
/* 1083 */     if (writtenBookContentComponent != null) {
/* 1084 */       String string = (String)writtenBookContentComponent.title().raw();
/* 1085 */       if (!StringHelper.isBlank(string)) {
/* 1086 */         return (Text)Text.literal(string);
/*      */       }
/*      */     } 
/*      */     
/* 1090 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public Text getItemName() {
/* 1095 */     return getItem().getName(this);
/*      */   }
/*      */   
/*      */   public Text getFormattedName() {
/* 1099 */     MutableText mutableText = Text.empty().append(getName()).formatted(getRarity().getFormatting());
/* 1100 */     if (contains(DataComponentTypes.CUSTOM_NAME)) {
/* 1101 */       mutableText.formatted(Formatting.ITALIC);
/*      */     }
/*      */     
/* 1104 */     return (Text)mutableText;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public <T extends TooltipAppender> void appendComponentTooltip(ComponentType<T> componentType, Item.TooltipContext context, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer, TooltipType type) {
/* 1110 */     TooltipAppender tooltipAppender = (TooltipAppender)get(componentType);
/* 1111 */     if (tooltipAppender != null && displayComponent.shouldDisplay(componentType)) {
/* 1112 */       tooltipAppender.appendTooltip(context, textConsumer, type, (ComponentsAccess)this.components);
/*      */     }
/*      */   }
/*      */   
/*      */   public List<Text> getTooltip(Item.TooltipContext context, @Nullable PlayerEntity player, TooltipType type) {
/* 1117 */     TooltipDisplayComponent tooltipDisplayComponent = (TooltipDisplayComponent)getOrDefault(DataComponentTypes.TOOLTIP_DISPLAY, TooltipDisplayComponent.DEFAULT);
/* 1118 */     if (!type.isCreative() && tooltipDisplayComponent.hideTooltip()) {
/* 1119 */       boolean bl = getItem().shouldShowOperatorBlockWarnings(this, player);
/* 1120 */       return bl ? OPERATOR_WARNINGS : List.<Text>of();
/*      */     } 
/* 1122 */     List<Text> list = Lists.newArrayList();
/* 1123 */     list.add(getFormattedName());
/* 1124 */     Objects.requireNonNull(list); appendTooltip(context, tooltipDisplayComponent, player, type, list::add);
/* 1125 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void appendTooltip(Item.TooltipContext context, TooltipDisplayComponent displayComponent, @Nullable PlayerEntity player, TooltipType type, Consumer<Text> textConsumer) {
/* 1132 */     getItem().appendTooltip(this, context, displayComponent, textConsumer, type);
/* 1133 */     appendComponentTooltip(DataComponentTypes.TROPICAL_FISH_PATTERN, context, displayComponent, textConsumer, type);
/* 1134 */     appendComponentTooltip(DataComponentTypes.INSTRUMENT, context, displayComponent, textConsumer, type);
/* 1135 */     appendComponentTooltip(DataComponentTypes.MAP_ID, context, displayComponent, textConsumer, type);
/* 1136 */     appendComponentTooltip(DataComponentTypes.BEES, context, displayComponent, textConsumer, type);
/* 1137 */     appendComponentTooltip(DataComponentTypes.CONTAINER_LOOT, context, displayComponent, textConsumer, type);
/* 1138 */     appendComponentTooltip(DataComponentTypes.CONTAINER, context, displayComponent, textConsumer, type);
/* 1139 */     appendComponentTooltip(DataComponentTypes.BANNER_PATTERNS, context, displayComponent, textConsumer, type);
/* 1140 */     appendComponentTooltip(DataComponentTypes.POT_DECORATIONS, context, displayComponent, textConsumer, type);
/* 1141 */     appendComponentTooltip(DataComponentTypes.WRITTEN_BOOK_CONTENT, context, displayComponent, textConsumer, type);
/* 1142 */     appendComponentTooltip(DataComponentTypes.CHARGED_PROJECTILES, context, displayComponent, textConsumer, type);
/* 1143 */     appendComponentTooltip(DataComponentTypes.FIREWORKS, context, displayComponent, textConsumer, type);
/* 1144 */     appendComponentTooltip(DataComponentTypes.FIREWORK_EXPLOSION, context, displayComponent, textConsumer, type);
/* 1145 */     appendComponentTooltip(DataComponentTypes.POTION_CONTENTS, context, displayComponent, textConsumer, type);
/* 1146 */     appendComponentTooltip(DataComponentTypes.JUKEBOX_PLAYABLE, context, displayComponent, textConsumer, type);
/* 1147 */     appendComponentTooltip(DataComponentTypes.TRIM, context, displayComponent, textConsumer, type);
/* 1148 */     appendComponentTooltip(DataComponentTypes.STORED_ENCHANTMENTS, context, displayComponent, textConsumer, type);
/* 1149 */     appendComponentTooltip(DataComponentTypes.ENCHANTMENTS, context, displayComponent, textConsumer, type);
/* 1150 */     appendComponentTooltip(DataComponentTypes.DYED_COLOR, context, displayComponent, textConsumer, type);
/* 1151 */     appendComponentTooltip(DataComponentTypes.LORE, context, displayComponent, textConsumer, type);
/* 1152 */     appendAttributeModifiersTooltip(textConsumer, displayComponent, player);
/* 1153 */     if (contains(DataComponentTypes.UNBREAKABLE) && displayComponent.shouldDisplay(DataComponentTypes.UNBREAKABLE)) {
/* 1154 */       textConsumer.accept(UNBREAKABLE_TEXT);
/*      */     }
/*      */     
/* 1157 */     appendComponentTooltip(DataComponentTypes.OMINOUS_BOTTLE_AMPLIFIER, context, displayComponent, textConsumer, type);
/* 1158 */     appendComponentTooltip(DataComponentTypes.SUSPICIOUS_STEW_EFFECTS, context, displayComponent, textConsumer, type);
/* 1159 */     appendComponentTooltip(DataComponentTypes.BLOCK_STATE, context, displayComponent, textConsumer, type);
/* 1160 */     if ((isOf(Items.SPAWNER) || isOf(Items.TRIAL_SPAWNER)) && displayComponent.shouldDisplay(DataComponentTypes.BLOCK_ENTITY_DATA)) {
/* 1161 */       NbtComponent nbtComponent = (NbtComponent)getOrDefault(DataComponentTypes.BLOCK_ENTITY_DATA, NbtComponent.DEFAULT);
/* 1162 */       Spawner.appendSpawnDataToTooltip(nbtComponent, textConsumer, "SpawnData");
/*      */     } 
/*      */     
/* 1165 */     BlockPredicatesComponent blockPredicatesComponent = (BlockPredicatesComponent)get(DataComponentTypes.CAN_BREAK);
/* 1166 */     if (blockPredicatesComponent != null && displayComponent.shouldDisplay(DataComponentTypes.CAN_BREAK)) {
/* 1167 */       textConsumer.accept(ScreenTexts.EMPTY);
/* 1168 */       textConsumer.accept(BlockPredicatesComponent.CAN_BREAK_TEXT);
/* 1169 */       blockPredicatesComponent.addTooltips(textConsumer);
/*      */     } 
/*      */     
/* 1172 */     BlockPredicatesComponent blockPredicatesComponent2 = (BlockPredicatesComponent)get(DataComponentTypes.CAN_PLACE_ON);
/* 1173 */     if (blockPredicatesComponent2 != null && displayComponent.shouldDisplay(DataComponentTypes.CAN_PLACE_ON)) {
/* 1174 */       textConsumer.accept(ScreenTexts.EMPTY);
/* 1175 */       textConsumer.accept(BlockPredicatesComponent.CAN_PLACE_TEXT);
/* 1176 */       blockPredicatesComponent2.addTooltips(textConsumer);
/*      */     } 
/*      */     
/* 1179 */     if (type.isAdvanced()) {
/* 1180 */       if (isDamaged() && displayComponent.shouldDisplay(DataComponentTypes.DAMAGE)) {
/* 1181 */         textConsumer.accept(Text.translatable("item.durability", new Object[] { Integer.valueOf(getMaxDamage() - getDamage()), Integer.valueOf(getMaxDamage()) }));
/*      */       }
/*      */       
/* 1184 */       textConsumer.accept(Text.literal(Registries.ITEM.getId(getItem()).toString()).formatted(Formatting.DARK_GRAY));
/* 1185 */       int i = this.components.size();
/* 1186 */       if (i > 0) {
/* 1187 */         textConsumer.accept(Text.translatable("item.components", new Object[] { Integer.valueOf(i) }).formatted(Formatting.DARK_GRAY));
/*      */       }
/*      */     } 
/*      */     
/* 1191 */     if (player != null && !getItem().isEnabled(player.getWorld().getEnabledFeatures())) {
/* 1192 */       textConsumer.accept(DISABLED_TEXT);
/*      */     }
/*      */     
/* 1195 */     boolean bl = getItem().shouldShowOperatorBlockWarnings(this, player);
/* 1196 */     if (bl) {
/* 1197 */       OPERATOR_WARNINGS.forEach(textConsumer);
/*      */     }
/*      */   }
/*      */   
/*      */   private void appendAttributeModifiersTooltip(Consumer<Text> textConsumer, TooltipDisplayComponent displayComponent, @Nullable PlayerEntity player) {
/* 1202 */     if (!displayComponent.shouldDisplay(DataComponentTypes.ATTRIBUTE_MODIFIERS))
/* 1203 */       return;  for (AttributeModifierSlot attributeModifierSlot : AttributeModifierSlot.values()) {
/* 1204 */       MutableBoolean mutableBoolean = new MutableBoolean(true);
/* 1205 */       applyAttributeModifier(attributeModifierSlot, (attribute, modifier, display) -> {
/*      */             if (display == AttributeModifiersComponent.Display.getHidden()) {
/*      */               return;
/*      */             }
/*      */             if (mutableBoolean.isTrue()) {
/*      */               consumer.accept(ScreenTexts.EMPTY);
/*      */               consumer.accept(Text.translatable("item.modifiers." + attributeModifierSlot.asString()).formatted(Formatting.GRAY));
/*      */               mutableBoolean.setFalse();
/*      */             } 
/*      */             display.addTooltip(consumer, playerEntity, attribute, modifier);
/*      */           });
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean hasGlint() {
/* 1221 */     Boolean boolean_ = (Boolean)get(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE);
/* 1222 */     return (boolean_ != null) ? boolean_.booleanValue() : getItem().hasGlint(this);
/*      */   }
/*      */   
/*      */   public Rarity getRarity() {
/* 1226 */     Rarity rarity = (Rarity)getOrDefault(DataComponentTypes.RARITY, Rarity.COMMON);
/* 1227 */     if (!hasEnchantments()) {
/* 1228 */       return rarity;
/*      */     }
/* 1230 */     switch (null.field_8021[rarity.ordinal()]) { case 1: case 2: case 3:  }  return 
/*      */ 
/*      */       
/* 1233 */       rarity;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isEnchantable() {
/* 1244 */     if (!contains(DataComponentTypes.ENCHANTABLE)) {
/* 1245 */       return false;
/*      */     }
/* 1247 */     ItemEnchantmentsComponent itemEnchantmentsComponent = (ItemEnchantmentsComponent)get(DataComponentTypes.ENCHANTMENTS);
/* 1248 */     return (itemEnchantmentsComponent != null && itemEnchantmentsComponent.isEmpty());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void addEnchantment(RegistryEntry<Enchantment> enchantment, int level) {
/* 1262 */     EnchantmentHelper.apply(this, builder -> builder.add(registryEntry, i));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean hasEnchantments() {
/* 1275 */     return !((ItemEnchantmentsComponent)getOrDefault(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT)).isEmpty();
/*      */   }
/*      */   
/*      */   public ItemEnchantmentsComponent getEnchantments() {
/* 1279 */     return (ItemEnchantmentsComponent)getOrDefault(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isInFrame() {
/* 1290 */     return this.holder instanceof ItemFrameEntity;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setHolder(@Nullable Entity holder) {
/* 1304 */     if (!isEmpty()) {
/* 1305 */       this.holder = holder;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public ItemFrameEntity getFrame() {
/* 1318 */     return (this.holder instanceof ItemFrameEntity) ? (ItemFrameEntity)getHolder() : null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public Entity getHolder() {
/* 1330 */     return !isEmpty() ? this.holder : null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void applyAttributeModifier(AttributeModifierSlot slot, TriConsumer<RegistryEntry<EntityAttribute>, EntityAttributeModifier, AttributeModifiersComponent.Display> attributeModifierConsumer) {
/* 1337 */     AttributeModifiersComponent attributeModifiersComponent = (AttributeModifiersComponent)getOrDefault(DataComponentTypes.ATTRIBUTE_MODIFIERS, AttributeModifiersComponent.DEFAULT);
/* 1338 */     attributeModifiersComponent.applyModifiers(slot, attributeModifierConsumer);
/*      */     
/* 1340 */     EnchantmentHelper.applyAttributeModifiers(this, slot, (attribute, modifier) -> triConsumer.accept(attribute, modifier, AttributeModifiersComponent.Display.getDefault()));
/*      */   }
/*      */ 
/*      */   
/*      */   public void applyAttributeModifiers(EquipmentSlot slot, BiConsumer<RegistryEntry<EntityAttribute>, EntityAttributeModifier> attributeModifierConsumer) {
/* 1345 */     AttributeModifiersComponent attributeModifiersComponent = (AttributeModifiersComponent)getOrDefault(DataComponentTypes.ATTRIBUTE_MODIFIERS, AttributeModifiersComponent.DEFAULT);
/* 1346 */     attributeModifiersComponent.applyModifiers(slot, attributeModifierConsumer);
/* 1347 */     EnchantmentHelper.applyAttributeModifiers(this, slot, attributeModifierConsumer);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Text toHoverableText() {
/* 1355 */     MutableText mutableText = Text.empty().append(getName());
/* 1356 */     if (contains(DataComponentTypes.CUSTOM_NAME)) {
/* 1357 */       mutableText.formatted(Formatting.ITALIC);
/*      */     }
/*      */     
/* 1360 */     MutableText mutableText2 = Texts.bracketed((Text)mutableText);
/* 1361 */     if (!isEmpty()) {
/* 1362 */       mutableText2.formatted(getRarity().getFormatting()).styled(style -> style.withHoverEvent((HoverEvent)new HoverEvent.ShowItem(this)));
/*      */     }
/*      */     
/* 1365 */     return (Text)mutableText2;
/*      */   }
/*      */   
/*      */   public boolean canPlaceOn(CachedBlockPosition pos) {
/* 1369 */     BlockPredicatesComponent blockPredicatesComponent = (BlockPredicatesComponent)get(DataComponentTypes.CAN_PLACE_ON);
/* 1370 */     return (blockPredicatesComponent != null && blockPredicatesComponent.check(pos));
/*      */   }
/*      */   
/*      */   public boolean canBreak(CachedBlockPosition pos) {
/* 1374 */     BlockPredicatesComponent blockPredicatesComponent = (BlockPredicatesComponent)get(DataComponentTypes.CAN_BREAK);
/* 1375 */     return (blockPredicatesComponent != null && blockPredicatesComponent.check(pos));
/*      */   }
/*      */   
/*      */   public int getBobbingAnimationTime() {
/* 1379 */     return this.bobbingAnimationTime;
/*      */   }
/*      */   
/*      */   public void setBobbingAnimationTime(int bobbingAnimationTime) {
/* 1383 */     this.bobbingAnimationTime = bobbingAnimationTime;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getCount() {
/* 1390 */     return isEmpty() ? 0 : this.count;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setCount(int count) {
/* 1399 */     this.count = count;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void capCount(int maxCount) {
/* 1406 */     if (!isEmpty() && getCount() > maxCount) {
/* 1407 */       setCount(maxCount);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void increment(int amount) {
/* 1417 */     setCount(getCount() + amount);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void decrement(int amount) {
/* 1426 */     increment(-amount);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void decrementUnlessCreative(int amount, @Nullable LivingEntity entity) {
/* 1434 */     if (entity == null || !entity.isInCreativeMode()) {
/* 1435 */       decrement(amount);
/*      */     }
/*      */   }
/*      */   
/*      */   public ItemStack splitUnlessCreative(int amount, @Nullable LivingEntity entity) {
/* 1440 */     ItemStack itemStack = copyWithCount(amount);
/* 1441 */     decrementUnlessCreative(amount, entity);
/* 1442 */     return itemStack;
/*      */   }
/*      */   
/*      */   public void usageTick(World world, LivingEntity user, int remainingUseTicks) {
/* 1446 */     ConsumableComponent consumableComponent = (ConsumableComponent)get(DataComponentTypes.CONSUMABLE);
/* 1447 */     if (consumableComponent != null && consumableComponent.shouldSpawnParticlesAndPlaySounds(remainingUseTicks)) {
/* 1448 */       consumableComponent.spawnParticlesAndPlaySound(user.getRandom(), user, this, 5);
/*      */     }
/*      */     
/* 1451 */     getItem().usageTick(world, user, this, remainingUseTicks);
/*      */   }
/*      */   
/*      */   public void onItemEntityDestroyed(ItemEntity entity) {
/* 1455 */     getItem().onItemEntityDestroyed(entity);
/*      */   }
/*      */   
/*      */   public boolean takesDamageFrom(DamageSource source) {
/* 1459 */     DamageResistantComponent damageResistantComponent = (DamageResistantComponent)get(DataComponentTypes.DAMAGE_RESISTANT);
/* 1460 */     return (damageResistantComponent == null || !damageResistantComponent.resists(source));
/*      */   }
/*      */   
/*      */   public boolean canRepairWith(ItemStack ingredient) {
/* 1464 */     RepairableComponent repairableComponent = (RepairableComponent)get(DataComponentTypes.REPAIRABLE);
/* 1465 */     return (repairableComponent != null && repairableComponent.matches(ingredient));
/*      */   }
/*      */   
/*      */   public boolean canMine(BlockState state, World world, BlockPos pos, PlayerEntity player) {
/* 1469 */     return getItem().canMine(this, state, world, pos, (LivingEntity)player);
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ItemStack.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */