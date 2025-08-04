/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.LecternBlock;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.WritableBookContentComponent;
/*     */ import net.minecraft.component.type.WrittenBookContentComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.screen.LecternScreenHandler;
/*     */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*     */ import net.minecraft.screen.PropertyDelegate;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.server.command.CommandOutput;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Clearable;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec2f;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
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
/*     */ public class LecternBlockEntity
/*     */   extends BlockEntity
/*     */   implements Clearable, NamedScreenHandlerFactory
/*     */ {
/*     */   public static final int field_31348 = 0;
/*     */   public static final int field_31349 = 1;
/*     */   public static final int field_31350 = 0;
/*     */   public static final int field_31351 = 1;
/*     */   private final Inventory inventory;
/*     */   private final PropertyDelegate propertyDelegate;
/*     */   ItemStack book;
/*     */   int currentPage;
/*     */   private int pageCount;
/*     */   
/*     */   public LecternBlockEntity(BlockPos pos, BlockState state) {
/* 129 */     super(BlockEntityType.LECTERN, pos, state); this.inventory = new Inventory(this) { public int size() { return 1; } public boolean isEmpty() { return this.field_17391.book.isEmpty(); } public ItemStack getStack(int slot) { return (slot == 0) ? this.field_17391.book : ItemStack.EMPTY; } public ItemStack removeStack(int slot, int amount) { if (slot == 0) { ItemStack itemStack = this.field_17391.book.split(amount); if (this.field_17391.book.isEmpty()) this.field_17391.onBookRemoved();  return itemStack; }  return ItemStack.EMPTY; } public ItemStack removeStack(int slot) { if (slot == 0) { ItemStack itemStack = this.field_17391.book; this.field_17391.book = ItemStack.EMPTY; this.field_17391.onBookRemoved(); return itemStack; }  return ItemStack.EMPTY; } public void setStack(int slot, ItemStack stack) {} public int getMaxCountPerStack() { return 1; } public void markDirty() { this.field_17391.markDirty(); } public boolean canPlayerUse(PlayerEntity player) { return (Inventory.canPlayerUse(this.field_17391, player) && this.field_17391.hasBook()); } public boolean isValid(int slot, ItemStack stack) { return false; } public void clear() {} }; this.propertyDelegate = new PropertyDelegate(this) { public int get(int index) { return (index == 0) ? this.field_17392.currentPage : 0; } public void set(int index, int value) { if (index == 0) this.field_17392.setCurrentPage(value);  } public int size() { return 1; } }; this.book = ItemStack.EMPTY;
/*     */   }
/*     */   
/*     */   public ItemStack getBook() {
/* 133 */     return this.book;
/*     */   }
/*     */   
/*     */   public boolean hasBook() {
/* 137 */     return (this.book.contains(DataComponentTypes.WRITABLE_BOOK_CONTENT) || this.book.contains(DataComponentTypes.WRITTEN_BOOK_CONTENT));
/*     */   }
/*     */   
/*     */   public void setBook(ItemStack book) {
/* 141 */     setBook(book, (PlayerEntity)null);
/*     */   }
/*     */   
/*     */   void onBookRemoved() {
/* 145 */     this.currentPage = 0;
/* 146 */     this.pageCount = 0;
/* 147 */     LecternBlock.setHasBook(null, getWorld(), getPos(), getCachedState(), false);
/*     */   }
/*     */   
/*     */   public void setBook(ItemStack book, @Nullable PlayerEntity player) {
/* 151 */     this.book = resolveBook(book, player);
/* 152 */     this.currentPage = 0;
/* 153 */     this.pageCount = getPageCount(this.book);
/* 154 */     markDirty();
/*     */   }
/*     */   
/*     */   void setCurrentPage(int currentPage) {
/* 158 */     int i = MathHelper.clamp(currentPage, 0, this.pageCount - 1);
/* 159 */     if (i != this.currentPage) {
/* 160 */       this.currentPage = i;
/* 161 */       markDirty();
/* 162 */       LecternBlock.setPowered(getWorld(), getPos(), getCachedState());
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getCurrentPage() {
/* 167 */     return this.currentPage;
/*     */   }
/*     */   
/*     */   public int getComparatorOutput() {
/* 171 */     float f = (this.pageCount > 1) ? (getCurrentPage() / (this.pageCount - 1.0F)) : 1.0F;
/* 172 */     return MathHelper.floor(f * 14.0F) + (hasBook() ? 1 : 0);
/*     */   }
/*     */   
/*     */   private ItemStack resolveBook(ItemStack book, @Nullable PlayerEntity player) {
/* 176 */     World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 177 */       WrittenBookContentComponent.resolveInStack(book, getCommandSource(player, serverWorld), player); }
/*     */ 
/*     */     
/* 180 */     return book;
/*     */   }
/*     */   
/*     */   private ServerCommandSource getCommandSource(@Nullable PlayerEntity player, ServerWorld world) {
/*     */     String string;
/*     */     Text text;
/* 186 */     if (player == null) {
/* 187 */       string = "Lectern";
/* 188 */       MutableText mutableText = Text.literal("Lectern");
/*     */     } else {
/* 190 */       string = player.getName().getString();
/* 191 */       text = player.getDisplayName();
/*     */     } 
/*     */     
/* 194 */     Vec3d vec3d = Vec3d.ofCenter((Vec3i)this.pos);
/* 195 */     return new ServerCommandSource(CommandOutput.DUMMY, vec3d, Vec2f.ZERO, world, 2, string, text, world.getServer(), (Entity)player);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/* 200 */     super.readData(view);
/* 201 */     this.book = view.read("Book", ItemStack.CODEC).map(itemStack -> resolveBook(itemStack, (PlayerEntity)null)).orElse(ItemStack.EMPTY);
/* 202 */     this.pageCount = getPageCount(this.book);
/* 203 */     this.currentPage = MathHelper.clamp(view.getInt("Page", 0), 0, this.pageCount - 1);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/* 208 */     super.writeData(view);
/* 209 */     if (!getBook().isEmpty()) {
/* 210 */       view.put("Book", ItemStack.CODEC, getBook());
/* 211 */       view.putInt("Page", this.currentPage);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 217 */     setBook(ItemStack.EMPTY);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBlockReplaced(BlockPos pos, BlockState oldState) {
/* 222 */     if (((Boolean)oldState.get((Property)LecternBlock.HAS_BOOK)).booleanValue() && this.world != null) {
/* 223 */       Direction direction = (Direction)oldState.get((Property)LecternBlock.FACING);
/* 224 */       ItemStack itemStack = getBook().copy();
/* 225 */       float f = 0.25F * direction.getOffsetX();
/* 226 */       float g = 0.25F * direction.getOffsetZ();
/* 227 */       ItemEntity itemEntity = new ItemEntity(this.world, pos.getX() + 0.5D + f, (pos.getY() + 1), pos.getZ() + 0.5D + g, itemStack);
/* 228 */       itemEntity.setToDefaultPickupDelay();
/* 229 */       this.world.spawnEntity((Entity)itemEntity);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public ScreenHandler createMenu(int i, PlayerInventory playerInventory, PlayerEntity playerEntity) {
/* 235 */     return (ScreenHandler)new LecternScreenHandler(i, this.inventory, this.propertyDelegate);
/*     */   }
/*     */ 
/*     */   
/*     */   public Text getDisplayName() {
/* 240 */     return (Text)Text.translatable("container.lectern");
/*     */   }
/*     */   
/*     */   private static int getPageCount(ItemStack stack) {
/* 244 */     WrittenBookContentComponent writtenBookContentComponent = (WrittenBookContentComponent)stack.get(DataComponentTypes.WRITTEN_BOOK_CONTENT);
/* 245 */     if (writtenBookContentComponent != null) {
/* 246 */       return writtenBookContentComponent.pages().size();
/*     */     }
/* 248 */     WritableBookContentComponent writableBookContentComponent = (WritableBookContentComponent)stack.get(DataComponentTypes.WRITABLE_BOOK_CONTENT);
/* 249 */     return (writableBookContentComponent != null) ? writableBookContentComponent.pages().size() : 0;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\LecternBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */