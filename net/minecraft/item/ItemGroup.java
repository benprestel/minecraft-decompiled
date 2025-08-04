/*     */ package net.minecraft.item;
/*     */ 
/*     */ import java.util.Collection;
/*     */ import java.util.Set;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ItemGroup
/*     */ {
/*     */   static final Identifier ITEMS = getTabTextureId("items");
/*     */   private final Text displayName;
/*     */   Identifier texture;
/*     */   boolean scrollbar;
/*     */   boolean renderName;
/*     */   boolean special;
/*     */   private final Row row;
/*     */   private final int column;
/*     */   private final Type type;
/*     */   @Nullable
/*     */   private ItemStack icon;
/*     */   private Collection<ItemStack> displayStacks;
/*     */   private Set<ItemStack> searchTabStacks;
/*     */   private final Supplier<ItemStack> iconSupplier;
/*     */   private final EntryCollector entryCollector;
/*     */   
/*     */   ItemGroup(Row row, int column, Type type, Text displayName, Supplier<ItemStack> iconSupplier, EntryCollector entryCollector) {
/*  35 */     this.texture = ITEMS; this.scrollbar = true; this.renderName = true; this.special = false; this.displayStacks = ItemStackSet.create(); this.searchTabStacks = ItemStackSet.create(); this.row = row;
/*  36 */     this.column = column;
/*  37 */     this.displayName = displayName;
/*  38 */     this.iconSupplier = iconSupplier;
/*  39 */     this.entryCollector = entryCollector;
/*  40 */     this.type = type;
/*     */   }
/*     */   
/*     */   public static Identifier getTabTextureId(String name) {
/*  44 */     return Identifier.ofVanilla("textures/gui/container/creative_inventory/tab_" + name + ".png");
/*     */   }
/*     */   
/*     */   public static Builder create(Row location, int column) {
/*  48 */     return new Builder(location, column);
/*     */   }
/*     */   
/*     */   public Text getDisplayName() {
/*  52 */     return this.displayName;
/*     */   }
/*     */   
/*     */   public ItemStack getIcon() {
/*  56 */     if (this.icon == null) {
/*  57 */       this.icon = this.iconSupplier.get();
/*     */     }
/*     */     
/*  60 */     return this.icon;
/*     */   }
/*     */   
/*     */   public Identifier getTexture() {
/*  64 */     return this.texture;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldRenderName() {
/*  73 */     return this.renderName;
/*     */   }
/*     */   
/*     */   public boolean hasScrollbar() {
/*  77 */     return this.scrollbar;
/*     */   }
/*     */   
/*     */   public int getColumn() {
/*  81 */     return this.column;
/*     */   }
/*     */   
/*     */   public Row getRow() {
/*  85 */     return this.row;
/*     */   }
/*     */   
/*     */   public boolean hasStacks() {
/*  89 */     return !this.displayStacks.isEmpty();
/*     */   }
/*     */   
/*     */   public boolean shouldDisplay() {
/*  93 */     return (this.type != Type.CATEGORY || hasStacks());
/*     */   }
/*     */   
/*     */   public boolean isSpecial() {
/*  97 */     return this.special;
/*     */   }
/*     */   
/*     */   public Type getType() {
/* 101 */     return this.type;
/*     */   }
/*     */   
/*     */   public void updateEntries(DisplayContext displayContext) {
/* 105 */     EntriesImpl entriesImpl = new EntriesImpl(this, displayContext.enabledFeatures);
/*     */ 
/*     */     
/* 108 */     RegistryKey<ItemGroup> registryKey = (RegistryKey<ItemGroup>)Registries.ITEM_GROUP.getKey(this).orElseThrow(() -> new IllegalStateException("Unregistered creative tab: " + String.valueOf(this)));
/* 109 */     this.entryCollector.accept(displayContext, entriesImpl);
/* 110 */     this.displayStacks = entriesImpl.parentTabStacks;
/* 111 */     this.searchTabStacks = entriesImpl.searchTabStacks;
/*     */   }
/*     */   
/*     */   public Collection<ItemStack> getDisplayStacks() {
/* 115 */     return this.displayStacks;
/*     */   }
/*     */   
/*     */   public Collection<ItemStack> getSearchTabStacks() {
/* 119 */     return this.searchTabStacks;
/*     */   }
/*     */   
/*     */   public boolean contains(ItemStack stack) {
/* 123 */     return this.searchTabStacks.contains(stack);
/*     */   }
/*     */   public static class Builder { private static final ItemGroup.EntryCollector EMPTY_ENTRIES = (displayContext, entries) -> {
/*     */       
/*     */       }; private final ItemGroup.Row row; private final int column; private Text displayName; private Supplier<ItemStack> iconSupplier; private ItemGroup.EntryCollector entryCollector; private boolean scrollbar; private boolean renderName; private boolean special; private ItemGroup.Type type;
/*     */     private Identifier texture;
/*     */     
/*     */     public Builder(ItemGroup.Row row, int column) {
/* 131 */       this.displayName = (Text)Text.empty(); this.iconSupplier = (() -> ItemStack.EMPTY); this.entryCollector = EMPTY_ENTRIES; this.scrollbar = true; this.renderName = true; this.special = false; this.type = ItemGroup.Type.CATEGORY; this.texture = ItemGroup.ITEMS;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 140 */       this.row = row;
/* 141 */       this.column = column;
/*     */     }
/*     */     
/*     */     public Builder displayName(Text displayName) {
/* 145 */       this.displayName = displayName;
/* 146 */       return this;
/*     */     }
/*     */     
/*     */     public Builder icon(Supplier<ItemStack> iconSupplier) {
/* 150 */       this.iconSupplier = iconSupplier;
/* 151 */       return this;
/*     */     }
/*     */     
/*     */     public Builder entries(ItemGroup.EntryCollector entryCollector) {
/* 155 */       this.entryCollector = entryCollector;
/* 156 */       return this;
/*     */     }
/*     */     
/*     */     public Builder special() {
/* 160 */       this.special = true;
/* 161 */       return this;
/*     */     }
/*     */     
/*     */     public Builder noRenderedName() {
/* 165 */       this.renderName = false;
/* 166 */       return this;
/*     */     }
/*     */     
/*     */     public Builder noScrollbar() {
/* 170 */       this.scrollbar = false;
/* 171 */       return this;
/*     */     }
/*     */     
/*     */     protected Builder type(ItemGroup.Type type) {
/* 175 */       this.type = type;
/* 176 */       return this;
/*     */     }
/*     */     
/*     */     public Builder texture(Identifier texture) {
/* 180 */       this.texture = texture;
/* 181 */       return this;
/*     */     }
/*     */     
/*     */     public ItemGroup build() {
/* 185 */       if ((this.type == ItemGroup.Type.HOTBAR || this.type == ItemGroup.Type.INVENTORY) && this.entryCollector != EMPTY_ENTRIES) {
/* 186 */         throw new IllegalStateException("Special tabs can't have display items");
/*     */       }
/* 188 */       ItemGroup itemGroup = new ItemGroup(this.row, this.column, this.type, this.displayName, this.iconSupplier, this.entryCollector);
/* 189 */       itemGroup.special = this.special;
/* 190 */       itemGroup.renderName = this.renderName;
/* 191 */       itemGroup.scrollbar = this.scrollbar;
/* 192 */       itemGroup.texture = this.texture;
/* 193 */       return itemGroup;
/*     */     } }
/*     */   
/*     */   public static final class DisplayContext extends Record {
/*     */     final FeatureSet enabledFeatures;
/*     */     private final boolean hasPermissions;
/*     */     private final RegistryWrapper.WrapperLookup lookup;
/*     */     
/* 201 */     public boolean doesNotMatch(FeatureSet enabledFeatures, boolean hasPermissions, RegistryWrapper.WrapperLookup registries) { return (!this.enabledFeatures.equals(enabledFeatures) || this.hasPermissions != hasPermissions || this.lookup != registries); }
/*     */     public DisplayContext(FeatureSet featureSet, boolean bl, RegistryWrapper.WrapperLookup wrapperLookup) { this.enabledFeatures = featureSet; this.hasPermissions = bl;
/*     */       this.lookup = wrapperLookup; }
/*     */     public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/item/ItemGroup$DisplayContext;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/item/ItemGroup$DisplayContext; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/ItemGroup$DisplayContext;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/item/ItemGroup$DisplayContext; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/item/ItemGroup$DisplayContext;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/item/ItemGroup$DisplayContext;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public FeatureSet enabledFeatures() { return this.enabledFeatures; } public boolean hasPermissions() { return this.hasPermissions; } public RegistryWrapper.WrapperLookup lookup() { return this.lookup; }
/*     */   } public static interface Entries
/*     */   {
/* 209 */     default void add(ItemStack stack) { add(stack, ItemGroup.StackVisibility.PARENT_AND_SEARCH_TABS); }
/*     */ 
/*     */     
/*     */     default void add(ItemConvertible item, ItemGroup.StackVisibility visibility) {
/* 213 */       add(new ItemStack(item), visibility);
/*     */     }
/*     */     
/*     */     default void add(ItemConvertible item) {
/* 217 */       add(new ItemStack(item), ItemGroup.StackVisibility.PARENT_AND_SEARCH_TABS);
/*     */     }
/*     */     
/*     */     default void addAll(Collection<ItemStack> stacks, ItemGroup.StackVisibility visibility) {
/* 221 */       stacks.forEach(stack -> add(stack, stackVisibility));
/*     */     }
/*     */     
/*     */     default void addAll(Collection<ItemStack> stacks) {
/* 225 */       addAll(stacks, ItemGroup.StackVisibility.PARENT_AND_SEARCH_TABS);
/*     */     }
/*     */     
/*     */     void add(ItemStack param1ItemStack, ItemGroup.StackVisibility param1StackVisibility); }
/*     */   
/*     */   private static class EntriesImpl implements Entries { public final Collection<ItemStack> parentTabStacks;
/*     */     public final Set<ItemStack> searchTabStacks;
/*     */     private final ItemGroup group;
/*     */     private final FeatureSet enabledFeatures;
/*     */     
/*     */     public EntriesImpl(ItemGroup group, FeatureSet enabledFeatures) {
/* 236 */       this.parentTabStacks = ItemStackSet.create(); this.searchTabStacks = ItemStackSet.create(); this.group = group;
/* 237 */       this.enabledFeatures = enabledFeatures;
/*     */     }
/*     */ 
/*     */     
/*     */     public void add(ItemStack stack, ItemGroup.StackVisibility visibility) {
/* 242 */       if (stack.getCount() != 1) {
/* 243 */         throw new IllegalArgumentException("Stack size must be exactly 1");
/*     */       }
/* 245 */       boolean bl = (this.parentTabStacks.contains(stack) && visibility != ItemGroup.StackVisibility.SEARCH_TAB_ONLY);
/* 246 */       if (bl)
/*     */       {
/*     */         
/* 249 */         throw new IllegalStateException("Accidentally adding the same item stack twice " + stack.toHoverableText().getString() + " to a Creative Mode Tab: " + this.group
/*     */             
/* 251 */             .getDisplayName().getString());
/*     */       }
/*     */       
/* 254 */       if (stack.getItem().isEnabled(this.enabledFeatures))
/* 255 */         switch (visibility.ordinal()) {
/*     */           case 0:
/* 257 */             this.parentTabStacks.add(stack);
/* 258 */             this.searchTabStacks.add(stack);
/*     */             break;
/*     */           case 1:
/* 261 */             this.parentTabStacks.add(stack);
/*     */             break;
/*     */           case 2:
/* 264 */             this.searchTabStacks.add(stack);
/*     */             break;
/*     */         }  
/*     */     } }
/*     */ 
/*     */   
/*     */   public enum Row {
/*     */     TOP, BOTTOM;
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface EntryCollector {
/*     */     void accept(ItemGroup.DisplayContext param1DisplayContext, ItemGroup.Entries param1Entries);
/*     */   }
/*     */   
/*     */   public enum Type {
/*     */     CATEGORY, INVENTORY, HOTBAR, SEARCH;
/*     */   }
/*     */   
/*     */   public enum StackVisibility {
/*     */     PARENT_AND_SEARCH_TABS, PARENT_TAB_ONLY, SEARCH_TAB_ONLY;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ItemGroup.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */