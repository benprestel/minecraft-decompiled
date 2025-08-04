/*     */ package net.minecraft.block.entity;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.ShulkerBoxBlock;
/*     */ import net.minecraft.block.piston.PistonBehavior;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.mob.ShulkerEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.player.PlayerInventory;
/*     */ import net.minecraft.inventory.Inventories;
/*     */ import net.minecraft.inventory.SidedInventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.screen.ShulkerBoxScreenHandler;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.collection.DefaultedList;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ShulkerBoxBlockEntity extends LootableContainerBlockEntity implements SidedInventory {
/*     */   public static final int field_31354 = 9;
/*     */   public static final int field_31355 = 3;
/*     */   public static final int INVENTORY_SIZE = 27;
/*     */   public static final int field_31357 = 1;
/*     */   public static final int field_31358 = 10;
/*     */   public static final float field_31359 = 0.5F;
/*     */   public static final float field_31360 = 270.0F;
/*     */   private static final int[] AVAILABLE_SLOTS = IntStream.range(0, 27).toArray();
/*     */   private DefaultedList<ItemStack> inventory;
/*     */   private int viewerCount;
/*     */   private AnimationStage animationStage;
/*     */   private float animationProgress;
/*     */   private float lastAnimationProgress;
/*     */   @Nullable
/*     */   private final DyeColor cachedColor;
/*     */   
/*     */   public ShulkerBoxBlockEntity(@Nullable DyeColor color, BlockPos pos, BlockState state) {
/*  53 */     super(BlockEntityType.SHULKER_BOX, pos, state); this.inventory = DefaultedList.ofSize(27, ItemStack.EMPTY); this.animationStage = AnimationStage.CLOSED;
/*  54 */     this.cachedColor = color;
/*     */   }
/*     */   
/*     */   public ShulkerBoxBlockEntity(BlockPos pos, BlockState state) {
/*  58 */     super(BlockEntityType.SHULKER_BOX, pos, state); this.inventory = DefaultedList.ofSize(27, ItemStack.EMPTY); this.animationStage = AnimationStage.CLOSED;
/*  59 */     Block block = state.getBlock(); ShulkerBoxBlock shulkerBoxBlock = (ShulkerBoxBlock)block; this.cachedColor = (block instanceof ShulkerBoxBlock) ? shulkerBoxBlock.getColor() : null;
/*     */   }
/*     */   
/*     */   public static void tick(World world, BlockPos pos, BlockState state, ShulkerBoxBlockEntity blockEntity) {
/*  63 */     blockEntity.updateAnimation(world, pos, state);
/*     */   }
/*     */   
/*     */   private void updateAnimation(World world, BlockPos pos, BlockState state) {
/*  67 */     this.lastAnimationProgress = this.animationProgress;
/*  68 */     switch (this.animationStage.ordinal()) {
/*     */       case 0:
/*  70 */         this.animationProgress = 0.0F;
/*     */         break;
/*     */       case 1:
/*  73 */         this.animationProgress += 0.1F;
/*  74 */         if (this.lastAnimationProgress == 0.0F) {
/*  75 */           updateNeighborStates(world, pos, state);
/*     */         }
/*     */         
/*  78 */         if (this.animationProgress >= 1.0F) {
/*  79 */           this.animationStage = AnimationStage.OPENED;
/*  80 */           this.animationProgress = 1.0F;
/*  81 */           updateNeighborStates(world, pos, state);
/*     */         } 
/*     */         
/*  84 */         pushEntities(world, pos, state);
/*     */         break;
/*     */ 
/*     */ 
/*     */       
/*     */       case 3:
/*  90 */         this.animationProgress -= 0.1F;
/*  91 */         if (this.lastAnimationProgress == 1.0F) {
/*  92 */           updateNeighborStates(world, pos, state);
/*     */         }
/*     */         
/*  95 */         if (this.animationProgress <= 0.0F) {
/*  96 */           this.animationStage = AnimationStage.CLOSED;
/*  97 */           this.animationProgress = 0.0F;
/*  98 */           updateNeighborStates(world, pos, state);
/*     */         } 
/*     */         break;
/*     */       case 2:
/*     */         this.animationProgress = 1.0F;
/*     */         break;
/* 104 */     }  } public AnimationStage getAnimationStage() { return this.animationStage; }
/*     */ 
/*     */   
/*     */   public Box getBoundingBox(BlockState state) {
/* 108 */     Vec3d vec3d = new Vec3d(0.5D, 0.0D, 0.5D);
/* 109 */     return ShulkerEntity.calculateBoundingBox(1.0F, (Direction)state.get((Property)ShulkerBoxBlock.FACING), 0.5F * getAnimationProgress(1.0F), vec3d);
/*     */   }
/*     */   
/*     */   private void pushEntities(World world, BlockPos pos, BlockState state) {
/* 113 */     if (!(state.getBlock() instanceof ShulkerBoxBlock))
/* 114 */       return;  Direction direction = (Direction)state.get((Property)ShulkerBoxBlock.FACING);
/* 115 */     Box box = ShulkerEntity.calculateBoundingBox(1.0F, direction, this.lastAnimationProgress, this.animationProgress, pos.toBottomCenterPos());
/* 116 */     List<Entity> list = world.getOtherEntities(null, box);
/* 117 */     if (list.isEmpty())
/* 118 */       return;  for (Entity entity : list) {
/* 119 */       if (entity.getPistonBehavior() == PistonBehavior.IGNORE)
/* 120 */         continue;  entity.move(MovementType.SHULKER_BOX, new Vec3d((box
/*     */ 
/*     */             
/* 123 */             .getLengthX() + 0.01D) * direction.getOffsetX(), (box
/* 124 */             .getLengthY() + 0.01D) * direction.getOffsetY(), (box
/* 125 */             .getLengthZ() + 0.01D) * direction.getOffsetZ()));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int size() {
/* 136 */     return this.inventory.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean onSyncedBlockEvent(int type, int data) {
/* 141 */     if (type == 1) {
/* 142 */       this.viewerCount = data;
/* 143 */       if (data == 0) {
/* 144 */         this.animationStage = AnimationStage.CLOSING;
/*     */       }
/*     */       
/* 147 */       if (data == 1) {
/* 148 */         this.animationStage = AnimationStage.OPENING;
/*     */       }
/*     */       
/* 151 */       return true;
/*     */     } 
/* 153 */     return super.onSyncedBlockEvent(type, data);
/*     */   }
/*     */ 
/*     */   
/*     */   private static void updateNeighborStates(World world, BlockPos pos, BlockState state) {
/* 158 */     state.updateNeighbors((WorldAccess)world, pos, 3);
/* 159 */     world.updateNeighbors(pos, state.getBlock());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onBlockReplaced(BlockPos pos, BlockState oldState) {}
/*     */ 
/*     */   
/*     */   public void onOpen(PlayerEntity player) {
/* 168 */     if (!this.removed && !player.isSpectator()) {
/* 169 */       if (this.viewerCount < 0) {
/* 170 */         this.viewerCount = 0;
/*     */       }
/*     */       
/* 173 */       this.viewerCount++;
/* 174 */       this.world.addSyncedBlockEvent(this.pos, getCachedState().getBlock(), 1, this.viewerCount);
/* 175 */       if (this.viewerCount == 1) {
/* 176 */         this.world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.CONTAINER_OPEN, this.pos);
/* 177 */         this.world.playSound(null, this.pos, SoundEvents.BLOCK_SHULKER_BOX_OPEN, SoundCategory.BLOCKS, 0.5F, this.world.random.nextFloat() * 0.1F + 0.9F);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onClose(PlayerEntity player) {
/* 184 */     if (!this.removed && !player.isSpectator()) {
/* 185 */       this.viewerCount--;
/* 186 */       this.world.addSyncedBlockEvent(this.pos, getCachedState().getBlock(), 1, this.viewerCount);
/* 187 */       if (this.viewerCount <= 0) {
/* 188 */         this.world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.CONTAINER_CLOSE, this.pos);
/* 189 */         this.world.playSound(null, this.pos, SoundEvents.BLOCK_SHULKER_BOX_CLOSE, SoundCategory.BLOCKS, 0.5F, this.world.random.nextFloat() * 0.1F + 0.9F);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected Text getContainerName() {
/* 196 */     return (Text)Text.translatable("container.shulkerBox");
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/* 201 */     super.readData(view);
/* 202 */     readInventoryNbt(view);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/* 207 */     super.writeData(view);
/* 208 */     if (!writeLootTable(view)) {
/* 209 */       Inventories.writeData(view, this.inventory, false);
/*     */     }
/*     */   }
/*     */   
/*     */   public void readInventoryNbt(ReadView readView) {
/* 214 */     this.inventory = DefaultedList.ofSize(size(), ItemStack.EMPTY);
/* 215 */     if (!readLootTable(readView)) {
/* 216 */       Inventories.readData(readView, this.inventory);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected DefaultedList<ItemStack> getHeldStacks() {
/* 222 */     return this.inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setHeldStacks(DefaultedList<ItemStack> inventory) {
/* 227 */     this.inventory = inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   public int[] getAvailableSlots(Direction side) {
/* 232 */     return AVAILABLE_SLOTS;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canInsert(int slot, ItemStack stack, @Nullable Direction dir) {
/* 237 */     return !(Block.getBlockFromItem(stack.getItem()) instanceof ShulkerBoxBlock);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canExtract(int slot, ItemStack stack, Direction dir) {
/* 242 */     return true;
/*     */   }
/*     */   
/*     */   public float getAnimationProgress(float tickProgress) {
/* 246 */     return MathHelper.lerp(tickProgress, this.lastAnimationProgress, this.animationProgress);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public DyeColor getColor() {
/* 251 */     return this.cachedColor;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) {
/* 256 */     return (ScreenHandler)new ShulkerBoxScreenHandler(syncId, playerInventory, this);
/*     */   }
/*     */   
/*     */   public boolean suffocates() {
/* 260 */     return (this.animationStage == AnimationStage.CLOSED);
/*     */   }
/*     */   
/*     */   public enum AnimationStage {
/*     */     CLOSED, OPENING, OPENED, CLOSING;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\ShulkerBoxBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */