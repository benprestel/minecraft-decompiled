/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.ContainerComponent;
/*     */ import net.minecraft.inventory.LootableInventory;
/*     */ import net.minecraft.inventory.SingleStackInventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DecoratedPotBlockEntity
/*     */   extends BlockEntity
/*     */   implements LootableInventory, SingleStackInventory.SingleStackBlockEntityInventory
/*     */ {
/*     */   public static final String SHERDS_NBT_KEY = "sherds";
/*     */   public static final String ITEM_NBT_KEY = "item";
/*     */   public static final int field_46660 = 1;
/*     */   public long lastWobbleTime;
/*     */   
/*     */   public DecoratedPotBlockEntity(BlockPos pos, BlockState state) {
/*  39 */     super(BlockEntityType.DECORATED_POT, pos, state); this.stack = ItemStack.EMPTY;
/*  40 */     this.sherds = Sherds.DEFAULT;
/*     */   } @Nullable
/*     */   public WobbleType lastWobbleType; private Sherds sherds; private ItemStack stack; @Nullable
/*     */   protected RegistryKey<LootTable> lootTableId; protected long lootTableSeed;
/*     */   protected void writeData(WriteView view) {
/*  45 */     super.writeData(view);
/*  46 */     if (!this.sherds.equals(Sherds.DEFAULT)) {
/*  47 */       view.put("sherds", Sherds.CODEC, this.sherds);
/*     */     }
/*     */     
/*  50 */     if (!writeLootTable(view) && !this.stack.isEmpty()) {
/*  51 */       view.put("item", ItemStack.CODEC, this.stack);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/*  57 */     super.readData(view);
/*  58 */     this.sherds = view.read("sherds", Sherds.CODEC).orElse(Sherds.DEFAULT);
/*  59 */     if (!readLootTable(view)) {
/*  60 */       this.stack = view.read("item", ItemStack.CODEC).orElse(ItemStack.EMPTY);
/*     */     } else {
/*  62 */       this.stack = ItemStack.EMPTY;
/*     */     } 
/*     */   }
/*     */   
/*     */   public BlockEntityUpdateS2CPacket toUpdatePacket() {
/*  67 */     return BlockEntityUpdateS2CPacket.create(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/*  72 */     return createComponentlessNbt(registries);
/*     */   }
/*     */   
/*     */   public Direction getHorizontalFacing() {
/*  76 */     return (Direction)getCachedState().get((Property)Properties.HORIZONTAL_FACING);
/*     */   }
/*     */   
/*     */   public Sherds getSherds() {
/*  80 */     return this.sherds;
/*     */   }
/*     */   
/*     */   public static ItemStack getStackWith(Sherds sherds) {
/*  84 */     ItemStack itemStack = Items.DECORATED_POT.getDefaultStack();
/*  85 */     itemStack.set(DataComponentTypes.POT_DECORATIONS, sherds);
/*  86 */     return itemStack;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public RegistryKey<LootTable> getLootTable() {
/*  92 */     return this.lootTableId;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLootTable(@Nullable RegistryKey<LootTable> lootTable) {
/*  97 */     this.lootTableId = lootTable;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getLootTableSeed() {
/* 102 */     return this.lootTableSeed;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setLootTableSeed(long lootTableSeed) {
/* 107 */     this.lootTableSeed = lootTableSeed;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addComponents(ComponentMap.Builder builder) {
/* 112 */     super.addComponents(builder);
/* 113 */     builder.add(DataComponentTypes.POT_DECORATIONS, this.sherds);
/* 114 */     builder.add(DataComponentTypes.CONTAINER, ContainerComponent.fromStacks(List.of(this.stack)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readComponents(ComponentsAccess components) {
/* 119 */     super.readComponents(components);
/* 120 */     this.sherds = (Sherds)components.getOrDefault(DataComponentTypes.POT_DECORATIONS, Sherds.DEFAULT);
/* 121 */     this.stack = ((ContainerComponent)components.getOrDefault(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT)).copyFirstStack();
/*     */   }
/*     */ 
/*     */   
/*     */   public void removeFromCopiedStackData(WriteView view) {
/* 126 */     super.removeFromCopiedStackData(view);
/* 127 */     view.remove("sherds");
/* 128 */     view.remove("item");
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getStack() {
/* 133 */     generateLoot(null);
/* 134 */     return this.stack;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack decreaseStack(int count) {
/* 139 */     generateLoot(null);
/* 140 */     ItemStack itemStack = this.stack.split(count);
/* 141 */     if (this.stack.isEmpty()) {
/* 142 */       this.stack = ItemStack.EMPTY;
/*     */     }
/*     */     
/* 145 */     return itemStack;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStack(ItemStack stack) {
/* 150 */     generateLoot(null);
/* 151 */     this.stack = stack;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity asBlockEntity() {
/* 156 */     return this;
/*     */   }
/*     */   
/*     */   public void wobble(WobbleType wobbleType) {
/* 160 */     if (this.world == null || this.world.isClient())
/* 161 */       return;  this.world.addSyncedBlockEvent(getPos(), getCachedState().getBlock(), 1, wobbleType.ordinal());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean onSyncedBlockEvent(int type, int data) {
/* 167 */     if (this.world != null && type == 1 && data >= 0 && data < (WobbleType.values()).length) {
/* 168 */       this.lastWobbleTime = this.world.getTime();
/* 169 */       this.lastWobbleType = WobbleType.values()[data];
/* 170 */       return true;
/*     */     } 
/* 172 */     return super.onSyncedBlockEvent(type, data);
/*     */   }
/*     */ 
/*     */   
/*     */   public enum WobbleType
/*     */   {
/*     */     POSITIVE(7),
/*     */     NEGATIVE(10);
/*     */     public final int lengthInTicks;
/*     */     
/*     */     WobbleType(int lengthInTicks) {
/* 183 */       this.lengthInTicks = lengthInTicks;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\DecoratedPotBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */