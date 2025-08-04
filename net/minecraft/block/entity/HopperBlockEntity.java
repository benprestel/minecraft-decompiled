/*     */ package net.minecraft.block.entity;
/*     */ import java.util.List;
/*     */ import java.util.function.BooleanSupplier;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.ChestBlock;
/*     */ import net.minecraft.block.HopperBlock;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.Inventories;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.SidedInventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.screen.HopperScreenHandler;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class HopperBlockEntity extends LootableContainerBlockEntity implements Hopper {
/*     */   public static final int TRANSFER_COOLDOWN = 8;
/*     */   public static final int INVENTORY_SIZE = 5;
/*     */   private static final int[][] AVAILABLE_SLOTS_CACHE = new int[54][];
/*     */   private static final int DEFAULT_TRANSFER_COOLDOWN = -1;
/*     */   private DefaultedList<ItemStack> inventory;
/*     */   private int transferCooldown;
/*     */   private long lastTickTime;
/*     */   private Direction facing;
/*     */   
/*     */   public HopperBlockEntity(BlockPos pos, BlockState state) {
/*  42 */     super(BlockEntityType.HOPPER, pos, state); this.inventory = DefaultedList.ofSize(5, ItemStack.EMPTY); this.transferCooldown = -1;
/*  43 */     this.facing = (Direction)state.get((Property)HopperBlock.FACING);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/*  48 */     super.readData(view);
/*  49 */     this.inventory = DefaultedList.ofSize(size(), ItemStack.EMPTY);
/*  50 */     if (!readLootTable(view)) {
/*  51 */       Inventories.readData(view, this.inventory);
/*     */     }
/*     */     
/*  54 */     this.transferCooldown = view.getInt("TransferCooldown", -1);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/*  59 */     super.writeData(view);
/*  60 */     if (!writeLootTable(view)) {
/*  61 */       Inventories.writeData(view, this.inventory);
/*     */     }
/*     */     
/*  64 */     view.putInt("TransferCooldown", this.transferCooldown);
/*     */   }
/*     */ 
/*     */   
/*     */   public int size() {
/*  69 */     return this.inventory.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack removeStack(int slot, int amount) {
/*  74 */     generateLoot(null);
/*  75 */     return Inventories.splitStack((List)getHeldStacks(), slot, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStack(int slot, ItemStack stack) {
/*  80 */     generateLoot(null);
/*  81 */     getHeldStacks().set(slot, stack);
/*  82 */     stack.capCount(getMaxCount(stack));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCachedState(BlockState state) {
/*  87 */     super.setCachedState(state);
/*  88 */     this.facing = (Direction)state.get((Property)HopperBlock.FACING);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Text getContainerName() {
/*  93 */     return (Text)Text.translatable("container.hopper");
/*     */   }
/*     */   
/*     */   public static void serverTick(World world, BlockPos pos, BlockState state, HopperBlockEntity blockEntity) {
/*  97 */     blockEntity.transferCooldown--;
/*  98 */     blockEntity.lastTickTime = world.getTime();
/*  99 */     if (!blockEntity.needsCooldown()) {
/* 100 */       blockEntity.setTransferCooldown(0);
/* 101 */       insertAndExtract(world, pos, state, blockEntity, () -> extract(world, hopperBlockEntity));
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean insertAndExtract(World world, BlockPos pos, BlockState state, HopperBlockEntity blockEntity, BooleanSupplier booleanSupplier) {
/* 106 */     if (world.isClient) {
/* 107 */       return false;
/*     */     }
/* 109 */     if (!blockEntity.needsCooldown() && ((Boolean)state.get((Property)HopperBlock.ENABLED)).booleanValue()) {
/* 110 */       boolean bl = false;
/* 111 */       if (!blockEntity.isEmpty()) {
/* 112 */         bl = insert(world, pos, blockEntity);
/*     */       }
/*     */       
/* 115 */       if (!blockEntity.isFull()) {
/* 116 */         bl |= booleanSupplier.getAsBoolean();
/*     */       }
/*     */       
/* 119 */       if (bl) {
/* 120 */         blockEntity.setTransferCooldown(8);
/* 121 */         markDirty(world, pos, state);
/* 122 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 126 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isFull() {
/* 131 */     for (ItemStack itemStack : this.inventory) {
/* 132 */       if (itemStack.isEmpty() || itemStack.getCount() != itemStack.getMaxCount()) {
/* 133 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 137 */     return true;
/*     */   }
/*     */   
/*     */   private static boolean insert(World world, BlockPos pos, HopperBlockEntity blockEntity) {
/* 141 */     Inventory inventory = getOutputInventory(world, pos, blockEntity);
/* 142 */     if (inventory == null) {
/* 143 */       return false;
/*     */     }
/* 145 */     Direction direction = blockEntity.facing.getOpposite();
/* 146 */     if (isInventoryFull(inventory, direction)) {
/* 147 */       return false;
/*     */     }
/* 149 */     for (int i = 0; i < blockEntity.size(); i++) {
/* 150 */       ItemStack itemStack = blockEntity.getStack(i);
/* 151 */       if (!itemStack.isEmpty()) {
/* 152 */         int j = itemStack.getCount();
/* 153 */         ItemStack itemStack2 = transfer(blockEntity, inventory, blockEntity.removeStack(i, 1), direction);
/* 154 */         if (itemStack2.isEmpty()) {
/* 155 */           inventory.markDirty();
/* 156 */           return true;
/*     */         } 
/*     */         
/* 159 */         itemStack.setCount(j);
/* 160 */         if (j == 1) {
/* 161 */           blockEntity.setStack(i, itemStack);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 166 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int[] getAvailableSlots(Inventory inventory, Direction side) {
/* 172 */     if (inventory instanceof SidedInventory) { SidedInventory sidedInventory = (SidedInventory)inventory;
/* 173 */       return sidedInventory.getAvailableSlots(side); }
/*     */     
/* 175 */     int i = inventory.size();
/* 176 */     if (i < AVAILABLE_SLOTS_CACHE.length) {
/* 177 */       int[] is = AVAILABLE_SLOTS_CACHE[i];
/* 178 */       if (is != null) {
/* 179 */         return is;
/*     */       }
/* 181 */       int[] js = indexArray(i);
/* 182 */       AVAILABLE_SLOTS_CACHE[i] = js;
/* 183 */       return js;
/*     */     } 
/*     */     
/* 186 */     return indexArray(i);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int[] indexArray(int size) {
/* 192 */     int[] is = new int[size];
/*     */ 
/*     */ 
/*     */     
/* 196 */     for (int i = 0; i < is.length; ) { is[i] = i; i++; }
/*     */ 
/*     */     
/* 199 */     return is;
/*     */   }
/*     */   
/*     */   private static boolean isInventoryFull(Inventory inventory, Direction direction) {
/* 203 */     int[] is = getAvailableSlots(inventory, direction);
/*     */     
/* 205 */     for (int i : is) {
/* 206 */       ItemStack itemStack = inventory.getStack(i);
/* 207 */       if (itemStack.getCount() < itemStack.getMaxCount()) {
/* 208 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 212 */     return true;
/*     */   }
/*     */   
/*     */   public static boolean extract(World world, Hopper hopper) {
/* 216 */     BlockPos blockPos = BlockPos.ofFloored(hopper.getHopperX(), hopper.getHopperY() + 1.0D, hopper.getHopperZ());
/* 217 */     BlockState blockState = world.getBlockState(blockPos);
/* 218 */     Inventory inventory = getInputInventory(world, hopper, blockPos, blockState);
/* 219 */     if (inventory != null) {
/* 220 */       Direction direction = Direction.DOWN;
/*     */       
/* 222 */       for (int i : getAvailableSlots(inventory, direction)) {
/* 223 */         if (extract(hopper, inventory, i, direction)) {
/* 224 */           return true;
/*     */         }
/*     */       } 
/*     */       
/* 228 */       return false;
/*     */     } 
/* 230 */     boolean bl = (hopper.canBlockFromAbove() && blockState.isFullCube((BlockView)world, blockPos) && !blockState.isIn(BlockTags.DOES_NOT_BLOCK_HOPPERS));
/* 231 */     if (!bl) {
/* 232 */       for (ItemEntity itemEntity : getInputItemEntities(world, hopper)) {
/* 233 */         if (extract(hopper, itemEntity)) {
/* 234 */           return true;
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 239 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean extract(Hopper hopper, Inventory inventory, int slot, Direction side) {
/* 244 */     ItemStack itemStack = inventory.getStack(slot);
/* 245 */     if (!itemStack.isEmpty() && canExtract(hopper, inventory, itemStack, slot, side)) {
/* 246 */       int i = itemStack.getCount();
/* 247 */       ItemStack itemStack2 = transfer(inventory, hopper, inventory.removeStack(slot, 1), (Direction)null);
/* 248 */       if (itemStack2.isEmpty()) {
/* 249 */         inventory.markDirty();
/* 250 */         return true;
/*     */       } 
/*     */       
/* 253 */       itemStack.setCount(i);
/* 254 */       if (i == 1) {
/* 255 */         inventory.setStack(slot, itemStack);
/*     */       }
/*     */     } 
/*     */     
/* 259 */     return false;
/*     */   }
/*     */   
/*     */   public static boolean extract(Inventory inventory, ItemEntity itemEntity) {
/* 263 */     boolean bl = false;
/* 264 */     ItemStack itemStack = itemEntity.getStack().copy();
/* 265 */     ItemStack itemStack2 = transfer((Inventory)null, inventory, itemStack, (Direction)null);
/* 266 */     if (itemStack2.isEmpty()) {
/* 267 */       bl = true;
/* 268 */       itemEntity.setStack(ItemStack.EMPTY);
/* 269 */       itemEntity.discard();
/*     */     } else {
/* 271 */       itemEntity.setStack(itemStack2);
/*     */     } 
/*     */     
/* 274 */     return bl;
/*     */   }
/*     */   
/*     */   public static ItemStack transfer(@Nullable Inventory from, Inventory to, ItemStack stack, @Nullable Direction side) {
/* 278 */     if (to instanceof SidedInventory) { SidedInventory sidedInventory = (SidedInventory)to; if (side != null)
/* 279 */       { int[] is = sidedInventory.getAvailableSlots(side);
/*     */         
/* 281 */         for (int k = 0; k < is.length && !stack.isEmpty(); k++) {
/* 282 */           stack = transfer(from, to, stack, is[k], side);
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 292 */         return stack; }  }  int j = to.size(); for (int i = 0; i < j && !stack.isEmpty(); i++) stack = transfer(from, to, stack, i, side);  return stack;
/*     */   }
/*     */   
/*     */   private static boolean canInsert(Inventory inventory, ItemStack stack, int slot, @Nullable Direction side) {
/* 296 */     if (!inventory.isValid(slot, stack)) return false;  if (inventory instanceof SidedInventory) { SidedInventory sidedInventory = (SidedInventory)inventory; if (sidedInventory.canInsert(slot, stack, side)); return false; }
/*     */   
/*     */   }
/*     */   private static boolean canExtract(Inventory hopperInventory, Inventory fromInventory, ItemStack stack, int slot, Direction facing) {
/* 300 */     if (!fromInventory.canTransferTo(hopperInventory, slot, stack))
/* 301 */       return false; 
/* 302 */     if (fromInventory instanceof SidedInventory) { SidedInventory sidedInventory = (SidedInventory)fromInventory; if (sidedInventory.canExtract(slot, stack, facing)); return false; }
/*     */   
/*     */   }
/*     */   private static ItemStack transfer(@Nullable Inventory from, Inventory to, ItemStack stack, int slot, @Nullable Direction side) {
/* 306 */     ItemStack itemStack = to.getStack(slot);
/* 307 */     if (canInsert(to, stack, slot, side)) {
/* 308 */       boolean bl = false;
/* 309 */       boolean bl2 = to.isEmpty();
/* 310 */       if (itemStack.isEmpty()) {
/* 311 */         to.setStack(slot, stack);
/* 312 */         stack = ItemStack.EMPTY;
/* 313 */         bl = true;
/* 314 */       } else if (canMergeItems(itemStack, stack)) {
/* 315 */         int i = stack.getMaxCount() - itemStack.getCount();
/* 316 */         int j = Math.min(stack.getCount(), i);
/* 317 */         stack.decrement(j);
/* 318 */         itemStack.increment(j);
/* 319 */         bl = (j > 0);
/*     */       } 
/*     */       
/* 322 */       if (bl) {
/* 323 */         if (bl2 && to instanceof HopperBlockEntity) { HopperBlockEntity hopperBlockEntity = (HopperBlockEntity)to; if (!hopperBlockEntity.isDisabled()) {
/* 324 */             int j = 0;
/* 325 */             if (from instanceof HopperBlockEntity) { HopperBlockEntity hopperBlockEntity2 = (HopperBlockEntity)from; if (hopperBlockEntity.lastTickTime >= hopperBlockEntity2.lastTickTime) {
/* 326 */                 j = 1;
/*     */               } }
/*     */             
/* 329 */             hopperBlockEntity.setTransferCooldown(8 - j);
/*     */           }  }
/*     */         
/* 332 */         to.markDirty();
/*     */       } 
/*     */     } 
/*     */     
/* 336 */     return stack;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static Inventory getOutputInventory(World world, BlockPos pos, HopperBlockEntity blockEntity) {
/* 341 */     return getInventoryAt(world, pos.offset(blockEntity.facing));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static Inventory getInputInventory(World world, Hopper hopper, BlockPos pos, BlockState state) {
/* 346 */     return getInventoryAt(world, pos, state, hopper.getHopperX(), hopper.getHopperY() + 1.0D, hopper.getHopperZ());
/*     */   }
/*     */   
/*     */   public static List<ItemEntity> getInputItemEntities(World world, Hopper hopper) {
/* 350 */     Box box = hopper.getInputAreaShape().offset(hopper.getHopperX() - 0.5D, hopper.getHopperY() - 0.5D, hopper.getHopperZ() - 0.5D);
/* 351 */     return world.getEntitiesByClass(ItemEntity.class, box, EntityPredicates.VALID_ENTITY);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static Inventory getInventoryAt(World world, BlockPos pos) {
/* 356 */     return getInventoryAt(world, pos, world.getBlockState(pos), pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static Inventory getInventoryAt(World world, BlockPos pos, BlockState state, double x, double y, double z) {
/* 361 */     Inventory inventory = getBlockInventoryAt(world, pos, state);
/* 362 */     if (inventory == null) {
/* 363 */       inventory = getEntityInventoryAt(world, x, y, z);
/*     */     }
/*     */     
/* 366 */     return inventory;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static Inventory getBlockInventoryAt(World world, BlockPos pos, BlockState state) {
/* 371 */     Block block = state.getBlock();
/* 372 */     if (block instanceof InventoryProvider)
/* 373 */       return (Inventory)((InventoryProvider)block).getInventory(state, (WorldAccess)world, pos); 
/* 374 */     if (state.hasBlockEntity()) { BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof Inventory) { Inventory inventory = (Inventory)blockEntity;
/* 375 */         if (inventory instanceof ChestBlockEntity && block instanceof ChestBlock) {
/* 376 */           inventory = ChestBlock.getInventory((ChestBlock)block, state, world, pos, true);
/*     */         }
/*     */         
/* 379 */         return inventory; }
/*     */        }
/* 381 */      return null;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static Inventory getEntityInventoryAt(World world, double x, double y, double z) {
/* 387 */     List<Entity> list = world.getOtherEntities((Entity)null, new Box(x - 0.5D, y - 0.5D, z - 0.5D, x + 0.5D, y + 0.5D, z + 0.5D), EntityPredicates.VALID_INVENTORIES);
/* 388 */     return !list.isEmpty() ? (Inventory)list.get(world.random.nextInt(list.size())) : null;
/*     */   }
/*     */   
/*     */   private static boolean canMergeItems(ItemStack first, ItemStack second) {
/* 392 */     return (first.getCount() <= first.getMaxCount() && ItemStack.areItemsAndComponentsEqual(first, second));
/*     */   }
/*     */ 
/*     */   
/*     */   public double getHopperX() {
/* 397 */     return this.pos.getX() + 0.5D;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getHopperY() {
/* 402 */     return this.pos.getY() + 0.5D;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getHopperZ() {
/* 407 */     return this.pos.getZ() + 0.5D;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBlockFromAbove() {
/* 412 */     return true;
/*     */   }
/*     */   
/*     */   private void setTransferCooldown(int transferCooldown) {
/* 416 */     this.transferCooldown = transferCooldown;
/*     */   }
/*     */   
/*     */   private boolean needsCooldown() {
/* 420 */     return (this.transferCooldown > 0);
/*     */   }
/*     */   
/*     */   private boolean isDisabled() {
/* 424 */     return (this.transferCooldown > 8);
/*     */   }
/*     */ 
/*     */   
/*     */   protected DefaultedList<ItemStack> getHeldStacks() {
/* 429 */     return this.inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setHeldStacks(DefaultedList<ItemStack> inventory) {
/* 434 */     this.inventory = inventory;
/*     */   }
/*     */   
/*     */   public static void onEntityCollided(World world, BlockPos pos, BlockState state, Entity entity, HopperBlockEntity blockEntity) {
/* 438 */     if (entity instanceof ItemEntity) { ItemEntity itemEntity = (ItemEntity)entity; if (!itemEntity.getStack().isEmpty())
/*     */       {
/* 440 */         if (entity.getBoundingBox().offset(-pos.getX(), -pos.getY(), -pos.getZ()).intersects(blockEntity.getInputAreaShape()))
/* 441 */           insertAndExtract(world, pos, state, blockEntity, () -> extract(hopperBlockEntity, itemEntity)); 
/*     */       } }
/*     */   
/*     */   }
/*     */   
/*     */   protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) {
/* 447 */     return (ScreenHandler)new HopperScreenHandler(syncId, playerInventory, this);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\HopperBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */