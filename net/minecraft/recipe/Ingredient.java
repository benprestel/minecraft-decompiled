/*     */ package net.minecraft.recipe;
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ import net.fabricmc.fabric.api.recipe.v1.ingredient.FabricIngredient;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.recipe.display.SlotDisplay;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.entry.RegistryEntryListCodec;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ 
/*     */ public final class Ingredient implements RecipeMatcher.RawIngredient<RegistryEntry<Item>>, Predicate<ItemStack>, FabricIngredient {
/*     */   public static final PacketCodec<RegistryByteBuf, Ingredient> PACKET_CODEC;
/*  26 */   public static final Codec<RegistryEntryList<Item>> ENTRIES_CODEC = RegistryEntryListCodec.create(RegistryKeys.ITEM, Item.ENTRY_CODEC, false); public static final PacketCodec<RegistryByteBuf, Optional<Ingredient>> OPTIONAL_PACKET_CODEC; static { PACKET_CODEC = PacketCodecs.registryEntryList(RegistryKeys.ITEM).xmap(Ingredient::new, ingredient -> ingredient.entries); OPTIONAL_PACKET_CODEC = PacketCodecs.registryEntryList(RegistryKeys.ITEM).xmap(entries -> (entries.size() == 0) ? Optional.empty() : Optional.<Ingredient>of(new Ingredient(entries)), optional -> (RegistryEntryList)optional.map(()).orElse(RegistryEntryList.of(new RegistryEntry[0]))); }
/*     */ 
/*     */   
/*     */   public static final Codec<Ingredient> CODEC;
/*     */   private final RegistryEntryList<Item> entries;
/*     */   
/*     */   static {
/*  33 */     CODEC = Codecs.nonEmptyEntryList(ENTRIES_CODEC).xmap(Ingredient::new, ingredient -> ingredient.entries);
/*     */   }
/*     */   
/*     */   private Ingredient(RegistryEntryList<Item> entries) {
/*  37 */     entries.getStorage().ifRight(list -> {
/*     */           if (list.isEmpty()) {
/*     */             throw new UnsupportedOperationException("Ingredients can't be empty");
/*     */           }
/*     */           if (list.contains(Items.AIR.getRegistryEntry()))
/*     */             throw new UnsupportedOperationException("Ingredient can't contain air"); 
/*     */         });
/*  44 */     this.entries = entries;
/*     */   }
/*     */   
/*     */   public static boolean matches(Optional<Ingredient> ingredient, ItemStack stack) {
/*  48 */     Objects.requireNonNull(stack); return ((Boolean)ingredient.<Boolean>map(ingredient2 -> Boolean.valueOf(ingredient2.test(itemStack))).orElseGet(stack::isEmpty)).booleanValue();
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public Stream<RegistryEntry<Item>> getMatchingItems() {
/*  53 */     return this.entries.stream();
/*     */   }
/*     */   
/*     */   public boolean isEmpty() {
/*  57 */     return (this.entries.size() == 0);
/*     */   }
/*     */   
/*     */   public boolean test(ItemStack itemStack) {
/*  61 */     return itemStack.isIn(this.entries);
/*     */   }
/*     */   
/*     */   public boolean acceptsItem(RegistryEntry<Item> registryEntry) {
/*  65 */     return this.entries.contains(registryEntry);
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/*  69 */     if (o instanceof Ingredient) { Ingredient ingredient = (Ingredient)o; return Objects.equals(this.entries, ingredient.entries); }  return false;
/*     */   }
/*     */   
/*     */   public static Ingredient ofItem(ItemConvertible item) {
/*  73 */     return new Ingredient((RegistryEntryList<Item>)RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)item.asItem().getRegistryEntry() }));
/*     */   }
/*     */   
/*     */   public static Ingredient ofItems(ItemConvertible... items) {
/*  77 */     return ofItems(Arrays.stream(items));
/*     */   }
/*     */   
/*     */   public static Ingredient ofItems(Stream<? extends ItemConvertible> stacks) {
/*  81 */     return new Ingredient((RegistryEntryList<Item>)RegistryEntryList.of(stacks.map(item -> item.asItem().getRegistryEntry()).toList()));
/*     */   }
/*     */   
/*     */   public static Ingredient ofTag(RegistryEntryList<Item> tag) {
/*  85 */     return new Ingredient(tag);
/*     */   }
/*     */   
/*     */   public SlotDisplay toDisplay() {
/*  89 */     return (SlotDisplay)this.entries.getStorage().map(net.minecraft.recipe.display.SlotDisplay.TagSlotDisplay::new, items -> new SlotDisplay.CompositeSlotDisplay(items.stream().map(Ingredient::createDisplayWithRemainder).toList()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static SlotDisplay toDisplay(Optional<Ingredient> ingredient) {
/*  95 */     return (SlotDisplay)ingredient.map(Ingredient::toDisplay).orElse(SlotDisplay.EmptySlotDisplay.INSTANCE);
/*     */   }
/*     */   
/*     */   private static SlotDisplay createDisplayWithRemainder(RegistryEntry<Item> displayedItem) {
/*  99 */     SlotDisplay.ItemSlotDisplay itemSlotDisplay = new SlotDisplay.ItemSlotDisplay(displayedItem);
/* 100 */     ItemStack itemStack = ((Item)displayedItem.value()).getRecipeRemainder();
/* 101 */     if (!itemStack.isEmpty()) {
/* 102 */       SlotDisplay.StackSlotDisplay stackSlotDisplay = new SlotDisplay.StackSlotDisplay(itemStack);
/* 103 */       return (SlotDisplay)new SlotDisplay.WithRemainderSlotDisplay((SlotDisplay)itemSlotDisplay, (SlotDisplay)stackSlotDisplay);
/*     */     } 
/* 105 */     return (SlotDisplay)itemSlotDisplay;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\Ingredient.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */