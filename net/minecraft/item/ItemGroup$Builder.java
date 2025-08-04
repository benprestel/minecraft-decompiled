/*     */ package net.minecraft.item;
/*     */ 
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.text.Text;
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
/*     */ public class Builder
/*     */ {
/*     */   private static final ItemGroup.EntryCollector EMPTY_ENTRIES = (displayContext, entries) -> {
/*     */     
/*     */     };
/*     */   private final ItemGroup.Row row;
/*     */   private final int column;
/*     */   private Text displayName;
/*     */   private Supplier<ItemStack> iconSupplier;
/*     */   private ItemGroup.EntryCollector entryCollector;
/*     */   private boolean scrollbar;
/*     */   private boolean renderName;
/*     */   private boolean special;
/*     */   private ItemGroup.Type type;
/*     */   private Identifier texture;
/*     */   
/*     */   public Builder(ItemGroup.Row row, int column) {
/* 131 */     this.displayName = (Text)Text.empty(); this.iconSupplier = (() -> ItemStack.EMPTY); this.entryCollector = EMPTY_ENTRIES; this.scrollbar = true; this.renderName = true; this.special = false; this.type = ItemGroup.Type.CATEGORY; this.texture = ItemGroup.ITEMS;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 140 */     this.row = row;
/* 141 */     this.column = column;
/*     */   }
/*     */   
/*     */   public Builder displayName(Text displayName) {
/* 145 */     this.displayName = displayName;
/* 146 */     return this;
/*     */   }
/*     */   
/*     */   public Builder icon(Supplier<ItemStack> iconSupplier) {
/* 150 */     this.iconSupplier = iconSupplier;
/* 151 */     return this;
/*     */   }
/*     */   
/*     */   public Builder entries(ItemGroup.EntryCollector entryCollector) {
/* 155 */     this.entryCollector = entryCollector;
/* 156 */     return this;
/*     */   }
/*     */   
/*     */   public Builder special() {
/* 160 */     this.special = true;
/* 161 */     return this;
/*     */   }
/*     */   
/*     */   public Builder noRenderedName() {
/* 165 */     this.renderName = false;
/* 166 */     return this;
/*     */   }
/*     */   
/*     */   public Builder noScrollbar() {
/* 170 */     this.scrollbar = false;
/* 171 */     return this;
/*     */   }
/*     */   
/*     */   protected Builder type(ItemGroup.Type type) {
/* 175 */     this.type = type;
/* 176 */     return this;
/*     */   }
/*     */   
/*     */   public Builder texture(Identifier texture) {
/* 180 */     this.texture = texture;
/* 181 */     return this;
/*     */   }
/*     */   
/*     */   public ItemGroup build() {
/* 185 */     if ((this.type == ItemGroup.Type.HOTBAR || this.type == ItemGroup.Type.INVENTORY) && this.entryCollector != EMPTY_ENTRIES) {
/* 186 */       throw new IllegalStateException("Special tabs can't have display items");
/*     */     }
/* 188 */     ItemGroup itemGroup = new ItemGroup(this.row, this.column, this.type, this.displayName, this.iconSupplier, this.entryCollector);
/* 189 */     itemGroup.special = this.special;
/* 190 */     itemGroup.renderName = this.renderName;
/* 191 */     itemGroup.scrollbar = this.scrollbar;
/* 192 */     itemGroup.texture = this.texture;
/* 193 */     return itemGroup;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ItemGroup$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */