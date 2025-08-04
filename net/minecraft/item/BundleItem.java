/*     */ package net.minecraft.item;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.BundleContentsComponent;
/*     */ import net.minecraft.component.type.TooltipDisplayComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.StackReference;
/*     */ import net.minecraft.item.consume.UseAction;
/*     */ import net.minecraft.item.tooltip.TooltipData;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.screen.slot.Slot;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.ClickType;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.ColorHelper;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.World;
/*     */ import org.apache.commons.lang3.math.Fraction;
/*     */ 
/*     */ public class BundleItem extends Item {
/*     */   public static final int TOOLTIP_STACKS_COLUMNS = 4;
/*     */   public static final int TOOLTIP_STACKS_ROWS = 3;
/*     */   public static final int MAX_TOOLTIP_STACKS_SHOWN = 12;
/*     */   public static final int MAX_TOOLTIP_STACKS_SHOWN_WHEN_TOO_MANY_TYPES = 11;
/*     */   private static final int FULL_ITEM_BAR_COLOR = ColorHelper.fromFloats(1.0F, 1.0F, 0.33F, 0.33F);
/*     */   private static final int ITEM_BAR_COLOR = ColorHelper.fromFloats(1.0F, 0.44F, 0.53F, 1.0F);
/*     */   private static final int field_54109 = 10;
/*     */   private static final int field_54110 = 2;
/*     */   private static final int MAX_USE_TIME = 200;
/*     */   
/*     */   public BundleItem(Item.Settings settings) {
/*  43 */     super(settings);
/*     */   }
/*     */   
/*     */   public static float getAmountFilled(ItemStack stack) {
/*  47 */     BundleContentsComponent bundleContentsComponent = (BundleContentsComponent)stack.getOrDefault(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT);
/*  48 */     return bundleContentsComponent.getOccupancy().floatValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean onStackClicked(ItemStack stack, Slot slot, ClickType clickType, PlayerEntity player) {
/*  53 */     BundleContentsComponent bundleContentsComponent = (BundleContentsComponent)stack.get(DataComponentTypes.BUNDLE_CONTENTS);
/*  54 */     if (bundleContentsComponent == null) {
/*  55 */       return false;
/*     */     }
/*  57 */     ItemStack itemStack = slot.getStack();
/*  58 */     BundleContentsComponent.Builder builder = new BundleContentsComponent.Builder(bundleContentsComponent);
/*  59 */     if (clickType == ClickType.LEFT && !itemStack.isEmpty()) {
/*  60 */       if (builder.add(slot, player) > 0) {
/*  61 */         playInsertSound((Entity)player);
/*     */       } else {
/*  63 */         playInsertFailSound((Entity)player);
/*     */       } 
/*     */       
/*  66 */       stack.set(DataComponentTypes.BUNDLE_CONTENTS, builder.build());
/*  67 */       onContentChanged(player);
/*  68 */       return true;
/*  69 */     }  if (clickType == ClickType.RIGHT && itemStack.isEmpty()) {
/*  70 */       ItemStack itemStack2 = builder.removeSelected();
/*  71 */       if (itemStack2 != null) {
/*  72 */         ItemStack itemStack3 = slot.insertStack(itemStack2);
/*  73 */         if (itemStack3.getCount() > 0) {
/*  74 */           builder.add(itemStack3);
/*     */         } else {
/*  76 */           playRemoveOneSound((Entity)player);
/*     */         } 
/*     */       } 
/*     */       
/*  80 */       stack.set(DataComponentTypes.BUNDLE_CONTENTS, builder.build());
/*  81 */       onContentChanged(player);
/*  82 */       return true;
/*     */     } 
/*  84 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean onClicked(ItemStack stack, ItemStack otherStack, Slot slot, ClickType clickType, PlayerEntity player, StackReference cursorStackReference) {
/*  91 */     if (clickType == ClickType.LEFT && otherStack.isEmpty()) {
/*  92 */       setSelectedStackIndex(stack, -1);
/*  93 */       return false;
/*     */     } 
/*  95 */     BundleContentsComponent bundleContentsComponent = (BundleContentsComponent)stack.get(DataComponentTypes.BUNDLE_CONTENTS);
/*  96 */     if (bundleContentsComponent == null) {
/*  97 */       return false;
/*     */     }
/*  99 */     BundleContentsComponent.Builder builder = new BundleContentsComponent.Builder(bundleContentsComponent);
/* 100 */     if (clickType == ClickType.LEFT && !otherStack.isEmpty()) {
/* 101 */       if (slot.canTakePartial(player) && builder.add(otherStack) > 0) {
/* 102 */         playInsertSound((Entity)player);
/*     */       } else {
/* 104 */         playInsertFailSound((Entity)player);
/*     */       } 
/*     */       
/* 107 */       stack.set(DataComponentTypes.BUNDLE_CONTENTS, builder.build());
/* 108 */       onContentChanged(player);
/* 109 */       return true;
/* 110 */     }  if (clickType == ClickType.RIGHT && otherStack.isEmpty()) {
/* 111 */       if (slot.canTakePartial(player)) {
/* 112 */         ItemStack itemStack = builder.removeSelected();
/* 113 */         if (itemStack != null) {
/* 114 */           playRemoveOneSound((Entity)player);
/* 115 */           cursorStackReference.set(itemStack);
/*     */         } 
/*     */       } 
/*     */       
/* 119 */       stack.set(DataComponentTypes.BUNDLE_CONTENTS, builder.build());
/* 120 */       onContentChanged(player);
/* 121 */       return true;
/*     */     } 
/* 123 */     setSelectedStackIndex(stack, -1);
/* 124 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ActionResult use(World world, PlayerEntity user, Hand hand) {
/* 132 */     user.setCurrentHand(hand);
/* 133 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */   
/*     */   private void dropContentsOnUse(World world, PlayerEntity player, ItemStack stack) {
/* 137 */     if (dropFirstBundledStack(stack, player)) {
/* 138 */       playDropContentsSound(world, (Entity)player);
/* 139 */       player.incrementStat(Stats.USED.getOrCreateStat(this));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isItemBarVisible(ItemStack stack) {
/* 145 */     BundleContentsComponent bundleContentsComponent = (BundleContentsComponent)stack.getOrDefault(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT);
/* 146 */     return (bundleContentsComponent.getOccupancy().compareTo(Fraction.ZERO) > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getItemBarStep(ItemStack stack) {
/* 151 */     BundleContentsComponent bundleContentsComponent = (BundleContentsComponent)stack.getOrDefault(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT);
/* 152 */     return Math.min(1 + MathHelper.multiplyFraction(bundleContentsComponent.getOccupancy(), 12), 13);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getItemBarColor(ItemStack stack) {
/* 157 */     BundleContentsComponent bundleContentsComponent = (BundleContentsComponent)stack.getOrDefault(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT);
/* 158 */     return (bundleContentsComponent.getOccupancy().compareTo(Fraction.ONE) >= 0) ? FULL_ITEM_BAR_COLOR : ITEM_BAR_COLOR;
/*     */   }
/*     */   
/*     */   public static void setSelectedStackIndex(ItemStack stack, int selectedStackIndex) {
/* 162 */     BundleContentsComponent bundleContentsComponent = (BundleContentsComponent)stack.get(DataComponentTypes.BUNDLE_CONTENTS);
/* 163 */     if (bundleContentsComponent == null)
/* 164 */       return;  BundleContentsComponent.Builder builder = new BundleContentsComponent.Builder(bundleContentsComponent);
/* 165 */     builder.setSelectedStackIndex(selectedStackIndex);
/* 166 */     stack.set(DataComponentTypes.BUNDLE_CONTENTS, builder.build());
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean hasSelectedStack(ItemStack stack) {
/* 171 */     BundleContentsComponent bundleContentsComponent = (BundleContentsComponent)stack.get(DataComponentTypes.BUNDLE_CONTENTS);
/* 172 */     return (bundleContentsComponent != null && bundleContentsComponent.getSelectedStackIndex() != -1);
/*     */   }
/*     */   
/*     */   public static int getSelectedStackIndex(ItemStack stack) {
/* 176 */     BundleContentsComponent bundleContentsComponent = (BundleContentsComponent)stack.getOrDefault(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT);
/* 177 */     return bundleContentsComponent.getSelectedStackIndex();
/*     */   }
/*     */   
/*     */   public static ItemStack getSelectedStack(ItemStack stack) {
/* 181 */     BundleContentsComponent bundleContentsComponent = (BundleContentsComponent)stack.get(DataComponentTypes.BUNDLE_CONTENTS);
/* 182 */     if (bundleContentsComponent != null && bundleContentsComponent.getSelectedStackIndex() != -1)
/* 183 */       return bundleContentsComponent.get(bundleContentsComponent.getSelectedStackIndex()); 
/* 184 */     return ItemStack.EMPTY;
/*     */   }
/*     */   
/*     */   public static int getNumberOfStacksShown(ItemStack stack) {
/* 188 */     BundleContentsComponent bundleContentsComponent = (BundleContentsComponent)stack.getOrDefault(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT);
/* 189 */     return bundleContentsComponent.getNumberOfStacksShown();
/*     */   }
/*     */   
/*     */   private boolean dropFirstBundledStack(ItemStack stack, PlayerEntity player) {
/* 193 */     BundleContentsComponent bundleContentsComponent = (BundleContentsComponent)stack.get(DataComponentTypes.BUNDLE_CONTENTS);
/* 194 */     if (bundleContentsComponent == null || bundleContentsComponent.isEmpty())
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 203 */       return false; }  Optional<ItemStack> optional = popFirstBundledStack(stack, player, bundleContentsComponent);
/*     */     if (optional.isPresent()) {
/*     */       player.dropItem(optional.get(), true);
/*     */       return true;
/*     */     } 
/* 208 */     return false; } private static Optional<ItemStack> popFirstBundledStack(ItemStack stack, PlayerEntity player, BundleContentsComponent contents) { BundleContentsComponent.Builder builder = new BundleContentsComponent.Builder(contents);
/* 209 */     ItemStack itemStack = builder.removeSelected();
/* 210 */     if (itemStack != null) {
/* 211 */       playRemoveOneSound((Entity)player);
/* 212 */       stack.set(DataComponentTypes.BUNDLE_CONTENTS, builder.build());
/* 213 */       return Optional.of(itemStack);
/*     */     } 
/* 215 */     return Optional.empty(); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void usageTick(World world, LivingEntity user, ItemStack stack, int remainingUseTicks) {
/* 221 */     if (user instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)user;
/* 222 */       int i = getMaxUseTime(stack, user);
/* 223 */       boolean bl = (remainingUseTicks == i);
/* 224 */       if (bl || (remainingUseTicks < i - 10 && remainingUseTicks % 2 == 0)) {
/* 225 */         dropContentsOnUse(world, playerEntity, stack);
/*     */       } }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxUseTime(ItemStack stack, LivingEntity user) {
/* 232 */     return 200;
/*     */   }
/*     */ 
/*     */   
/*     */   public UseAction getUseAction(ItemStack stack) {
/* 237 */     return UseAction.BUNDLE;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<TooltipData> getTooltipData(ItemStack stack) {
/* 242 */     TooltipDisplayComponent tooltipDisplayComponent = (TooltipDisplayComponent)stack.getOrDefault(DataComponentTypes.TOOLTIP_DISPLAY, TooltipDisplayComponent.DEFAULT);
/* 243 */     if (!tooltipDisplayComponent.shouldDisplay(DataComponentTypes.BUNDLE_CONTENTS))
/* 244 */       return Optional.empty(); 
/* 245 */     return Optional.<BundleContentsComponent>ofNullable((BundleContentsComponent)stack.get(DataComponentTypes.BUNDLE_CONTENTS)).map(net.minecraft.item.tooltip.BundleTooltipData::new);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onItemEntityDestroyed(ItemEntity entity) {
/* 250 */     BundleContentsComponent bundleContentsComponent = (BundleContentsComponent)entity.getStack().get(DataComponentTypes.BUNDLE_CONTENTS);
/* 251 */     if (bundleContentsComponent == null)
/* 252 */       return;  entity.getStack().set(DataComponentTypes.BUNDLE_CONTENTS, BundleContentsComponent.DEFAULT);
/* 253 */     ItemUsage.spawnItemContents(entity, bundleContentsComponent.iterateCopy());
/*     */   }
/*     */ 
/*     */   
/*     */   public static List<BundleItem> getBundles() {
/* 258 */     return Stream.<Item>of(new Item[] { Items.BUNDLE, Items.WHITE_BUNDLE, Items.ORANGE_BUNDLE, Items.MAGENTA_BUNDLE, Items.LIGHT_BLUE_BUNDLE, Items.YELLOW_BUNDLE, Items.LIME_BUNDLE, Items.PINK_BUNDLE, Items.GRAY_BUNDLE, Items.LIGHT_GRAY_BUNDLE, Items.CYAN_BUNDLE, Items.BLACK_BUNDLE, Items.BROWN_BUNDLE, Items.GREEN_BUNDLE, Items.RED_BUNDLE, Items.BLUE_BUNDLE, Items.PURPLE_BUNDLE
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 277 */         }).map(item -> (BundleItem)item)
/* 278 */       .toList();
/*     */   }
/*     */   
/*     */   public static Item getBundle(DyeColor color) {
/* 282 */     switch (null.field_54301[color.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: case 4: case 5: case 6: case 7: case 8: case 9: case 10: case 11: case 12: case 13: case 14: case 15: case 16: break; }  return 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 298 */       Items.PURPLE_BUNDLE;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void playRemoveOneSound(Entity entity) {
/* 303 */     entity.playSound(SoundEvents.ITEM_BUNDLE_REMOVE_ONE, 0.8F, 0.8F + entity.getWorld().getRandom().nextFloat() * 0.4F);
/*     */   }
/*     */   
/*     */   private static void playInsertSound(Entity entity) {
/* 307 */     entity.playSound(SoundEvents.ITEM_BUNDLE_INSERT, 0.8F, 0.8F + entity.getWorld().getRandom().nextFloat() * 0.4F);
/*     */   }
/*     */   
/*     */   private static void playInsertFailSound(Entity entity) {
/* 311 */     entity.playSound(SoundEvents.ITEM_BUNDLE_INSERT_FAIL, 1.0F, 1.0F);
/*     */   }
/*     */   
/*     */   private static void playDropContentsSound(World world, Entity entity) {
/* 315 */     world.playSound(null, entity.getBlockPos(), SoundEvents.ITEM_BUNDLE_DROP_CONTENTS, SoundCategory.PLAYERS, 0.8F, 0.8F + entity.getWorld().getRandom().nextFloat() * 0.4F);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void onContentChanged(PlayerEntity user) {
/* 321 */     ScreenHandler screenHandler = user.currentScreenHandler;
/* 322 */     if (screenHandler != null)
/* 323 */       screenHandler.onContentChanged((Inventory)user.getInventory()); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\BundleItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */