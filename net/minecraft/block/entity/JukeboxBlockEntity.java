/*     */ package net.minecraft.block.entity;
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.jukebox.JukeboxManager;
/*     */ import net.minecraft.block.jukebox.JukeboxSong;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.inventory.Inventory;
/*     */ import net.minecraft.inventory.SingleStackInventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ 
/*     */ public class JukeboxBlockEntity extends BlockEntity implements SingleStackInventory.SingleStackBlockEntityInventory {
/*     */   public static final String RECORD_ITEM_NBT_KEY = "RecordItem";
/*     */   public static final String TICKS_SINCE_SONG_STARTED_NBT_KEY = "ticks_since_song_started";
/*     */   
/*     */   public JukeboxBlockEntity(BlockPos pos, BlockState state) {
/*  30 */     super(BlockEntityType.JUKEBOX, pos, state); this.recordStack = ItemStack.EMPTY; this.manager = new JukeboxManager(this::onManagerChange, getPos());
/*     */   }
/*     */   private ItemStack recordStack; private final JukeboxManager manager;
/*     */   public JukeboxManager getManager() {
/*  34 */     return this.manager;
/*     */   }
/*     */   
/*     */   public void onManagerChange() {
/*  38 */     this.world.updateNeighbors(getPos(), getCachedState().getBlock());
/*  39 */     markDirty();
/*     */   }
/*     */   
/*     */   private void onRecordStackChanged(boolean hasRecord) {
/*  43 */     if (this.world == null || this.world.getBlockState(getPos()) != getCachedState())
/*  44 */       return;  this.world.setBlockState(getPos(), (BlockState)getCachedState().with((Property)JukeboxBlock.HAS_RECORD, Boolean.valueOf(hasRecord)), 2);
/*  45 */     this.world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_CHANGE, getPos(), GameEvent.Emitter.of(getCachedState()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void dropRecord() {
/*  50 */     if (this.world == null || this.world.isClient)
/*  51 */       return;  BlockPos blockPos = getPos();
/*  52 */     ItemStack itemStack = getStack();
/*  53 */     if (itemStack.isEmpty())
/*  54 */       return;  emptyStack();
/*  55 */     Vec3d vec3d = Vec3d.add((Vec3i)blockPos, 0.5D, 1.01D, 0.5D).addRandom(this.world.random, 0.7F);
/*  56 */     ItemStack itemStack2 = itemStack.copy();
/*  57 */     ItemEntity itemEntity = new ItemEntity(this.world, vec3d.getX(), vec3d.getY(), vec3d.getZ(), itemStack2);
/*  58 */     itemEntity.setToDefaultPickupDelay();
/*  59 */     this.world.spawnEntity((Entity)itemEntity);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void tick(World world, BlockPos pos, BlockState state, JukeboxBlockEntity blockEntity) {
/*  65 */     blockEntity.manager.tick((WorldAccess)world, state);
/*     */   }
/*     */   
/*     */   public int getComparatorOutput() {
/*  69 */     return ((Integer)JukeboxSong.getSongEntryFromStack((RegistryWrapper.WrapperLookup)this.world.getRegistryManager(), this.recordStack).map(RegistryEntry::value).map(JukeboxSong::comparatorOutput).orElse(Integer.valueOf(0))).intValue();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/*  77 */     super.readData(view);
/*  78 */     ItemStack itemStack = view.read("RecordItem", ItemStack.CODEC).orElse(ItemStack.EMPTY);
/*  79 */     if (!this.recordStack.isEmpty() && !ItemStack.areItemsAndComponentsEqual(itemStack, this.recordStack)) {
/*  80 */       this.manager.stopPlaying((WorldAccess)this.world, getCachedState());
/*     */     }
/*     */     
/*  83 */     this.recordStack = itemStack;
/*  84 */     view.getOptionalLong("ticks_since_song_started").ifPresent(ticksSinceSongStarted -> JukeboxSong.getSongEntryFromStack(readView.getRegistries(), this.recordStack).ifPresent(()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/*  93 */     super.writeData(view);
/*  94 */     if (!getStack().isEmpty()) {
/*  95 */       view.put("RecordItem", ItemStack.CODEC, getStack());
/*     */     }
/*     */     
/*  98 */     if (this.manager.getSong() != null) {
/*  99 */       view.putLong("ticks_since_song_started", this.manager.getTicksSinceSongStarted());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getStack() {
/* 105 */     return this.recordStack;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack decreaseStack(int count) {
/* 110 */     ItemStack itemStack = this.recordStack;
/* 111 */     setStack(ItemStack.EMPTY);
/* 112 */     return itemStack;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStack(ItemStack stack) {
/* 117 */     this.recordStack = stack;
/* 118 */     boolean bl = !this.recordStack.isEmpty();
/* 119 */     Optional<RegistryEntry<JukeboxSong>> optional = JukeboxSong.getSongEntryFromStack((RegistryWrapper.WrapperLookup)this.world.getRegistryManager(), this.recordStack);
/* 120 */     onRecordStackChanged(bl);
/* 121 */     if (bl && optional.isPresent()) {
/* 122 */       this.manager.startPlaying((WorldAccess)this.world, optional.get());
/*     */     } else {
/* 124 */       this.manager.stopPlaying((WorldAccess)this.world, getCachedState());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxCountPerStack() {
/* 130 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity asBlockEntity() {
/* 135 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isValid(int slot, ItemStack stack) {
/* 140 */     return (stack.contains(DataComponentTypes.JUKEBOX_PLAYABLE) && getStack(slot).isEmpty());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canTransferTo(Inventory hopperInventory, int slot, ItemStack stack) {
/* 145 */     return hopperInventory.containsAny(ItemStack::isEmpty);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBlockReplaced(BlockPos pos, BlockState oldState) {
/* 150 */     dropRecord();
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public void setDisc(ItemStack stack) {
/* 155 */     this.recordStack = stack;
/* 156 */     JukeboxSong.getSongEntryFromStack((RegistryWrapper.WrapperLookup)this.world.getRegistryManager(), stack).ifPresent(song -> this.manager.setValues(song, 0L));
/* 157 */     this.world.updateNeighbors(getPos(), getCachedState().getBlock());
/* 158 */     markDirty();
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public void reloadDisc() {
/* 163 */     JukeboxSong.getSongEntryFromStack((RegistryWrapper.WrapperLookup)this.world.getRegistryManager(), getStack()).ifPresent(song -> this.manager.startPlaying((WorldAccess)this.world, song));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\JukeboxBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */