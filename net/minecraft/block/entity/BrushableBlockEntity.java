/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.BrushableBlock;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootContextTypes;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BrushableBlockEntity
/*     */   extends BlockEntity
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final String LOOT_TABLE_NBT_KEY = "LootTable";
/*     */   private static final String LOOT_TABLE_SEED_NBT_KEY = "LootTableSeed";
/*     */   private static final String HIT_DIRECTION_NBT_KEY = "hit_direction";
/*     */   private static final String ITEM_NBT_KEY = "item";
/*     */   private static final int field_42806 = 10;
/*     */   private static final int field_42807 = 40;
/*     */   
/*     */   public BrushableBlockEntity(BlockPos pos, BlockState state) {
/*  58 */     super(BlockEntityType.BRUSHABLE_BLOCK, pos, state); this.item = ItemStack.EMPTY;
/*     */   } private static final int field_42808 = 10; private int brushesCount; private long nextDustTime; private long nextBrushTime; private ItemStack item; @Nullable
/*     */   private Direction hitDirection; @Nullable
/*     */   private RegistryKey<LootTable> lootTable; private long lootTableSeed; public boolean brush(long worldTime, ServerWorld world, LivingEntity brusher, Direction hitDirection, ItemStack brush) {
/*  62 */     if (this.hitDirection == null) {
/*  63 */       this.hitDirection = hitDirection;
/*     */     }
/*     */     
/*  66 */     this.nextDustTime = worldTime + 40L;
/*  67 */     if (worldTime < this.nextBrushTime) {
/*  68 */       return false;
/*     */     }
/*  70 */     this.nextBrushTime = worldTime + 10L;
/*  71 */     generateItem(world, brusher, brush);
/*  72 */     int i = getDustedLevel();
/*  73 */     if (++this.brushesCount >= 10) {
/*  74 */       finishBrushing(world, brusher, brush);
/*  75 */       return true;
/*     */     } 
/*  77 */     world.scheduleBlockTick(getPos(), getCachedState().getBlock(), 2);
/*  78 */     int j = getDustedLevel();
/*  79 */     if (i != j) {
/*  80 */       BlockState blockState = getCachedState();
/*  81 */       BlockState blockState2 = (BlockState)blockState.with((Property)Properties.DUSTED, Integer.valueOf(j));
/*  82 */       world.setBlockState(getPos(), blockState2, 3);
/*     */     } 
/*     */     
/*  85 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void generateItem(ServerWorld world, LivingEntity brusher, ItemStack brush) {
/*  91 */     if (this.lootTable == null)
/*  92 */       return;  LootTable lootTable = world.getServer().getReloadableRegistries().getLootTable(this.lootTable);
/*  93 */     if (brusher instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)brusher;
/*  94 */       Criteria.PLAYER_GENERATES_CONTAINER_LOOT.trigger(serverPlayerEntity, this.lootTable); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 102 */     LootWorldContext lootWorldContext = (new LootWorldContext.Builder(world)).add(LootContextParameters.ORIGIN, Vec3d.ofCenter((Vec3i)this.pos)).luck(brusher.getLuck()).add(LootContextParameters.THIS_ENTITY, brusher).add(LootContextParameters.TOOL, brush).build(LootContextTypes.ARCHAEOLOGY);
/* 103 */     ObjectArrayList<ItemStack> objectArrayList = lootTable.generateLoot(lootWorldContext, this.lootTableSeed);
/*     */     
/* 105 */     switch (objectArrayList.size()) { case 0: 
/*     */       case 1:
/*     */       
/*     */       default:
/* 109 */         LOGGER.warn("Expected max 1 loot from loot table {}, but got {}", this.lootTable.getValue(), Integer.valueOf(objectArrayList.size())); break; }
/* 110 */      this.item = (ItemStack)objectArrayList.getFirst();
/*     */ 
/*     */     
/* 113 */     this.lootTable = null;
/* 114 */     markDirty();
/*     */   }
/*     */   
/*     */   private void finishBrushing(ServerWorld world, LivingEntity brusher, ItemStack brush) {
/*     */     Block block2;
/* 119 */     spawnItem(world, brusher, brush);
/* 120 */     BlockState blockState = getCachedState();
/* 121 */     world.syncWorldEvent(3008, getPos(), Block.getRawIdFromState(blockState));
/*     */     
/* 123 */     Block block = getCachedState().getBlock(); if (block instanceof BrushableBlock) { BrushableBlock brushableBlock = (BrushableBlock)block;
/* 124 */       block2 = brushableBlock.getBaseBlock(); }
/*     */     else
/* 126 */     { block2 = Blocks.AIR; }
/*     */ 
/*     */     
/* 129 */     world.setBlockState(this.pos, block2.getDefaultState(), 3);
/*     */   }
/*     */   
/*     */   private void spawnItem(ServerWorld world, LivingEntity brusher, ItemStack brush) {
/* 133 */     generateItem(world, brusher, brush);
/* 134 */     if (!this.item.isEmpty()) {
/* 135 */       double d = EntityType.ITEM.getWidth();
/* 136 */       double e = 1.0D - d;
/* 137 */       double f = d / 2.0D;
/* 138 */       Direction direction = Objects.<Direction>requireNonNullElse(this.hitDirection, Direction.UP);
/* 139 */       BlockPos blockPos = this.pos.offset(direction, 1);
/* 140 */       double g = blockPos.getX() + 0.5D * e + f;
/* 141 */       double h = blockPos.getY() + 0.5D + (EntityType.ITEM.getHeight() / 2.0F);
/* 142 */       double i = blockPos.getZ() + 0.5D * e + f;
/* 143 */       ItemEntity itemEntity = new ItemEntity((World)world, g, h, i, this.item.split(world.random.nextInt(21) + 10));
/* 144 */       itemEntity.setVelocity(Vec3d.ZERO);
/* 145 */       world.spawnEntity((Entity)itemEntity);
/* 146 */       this.item = ItemStack.EMPTY;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void scheduledTick(ServerWorld world) {
/* 151 */     if (this.brushesCount != 0 && world.getTime() >= this.nextDustTime) {
/* 152 */       int i = getDustedLevel();
/* 153 */       this.brushesCount = Math.max(0, this.brushesCount - 2);
/* 154 */       int j = getDustedLevel();
/* 155 */       if (i != j) {
/* 156 */         world.setBlockState(getPos(), (BlockState)getCachedState().with((Property)Properties.DUSTED, Integer.valueOf(j)), 3);
/*     */       }
/*     */       
/* 159 */       int k = 4;
/* 160 */       this.nextDustTime = world.getTime() + 4L;
/*     */     } 
/*     */     
/* 163 */     if (this.brushesCount == 0) {
/* 164 */       this.hitDirection = null;
/* 165 */       this.nextDustTime = 0L;
/* 166 */       this.nextBrushTime = 0L;
/*     */     } else {
/* 168 */       world.scheduleBlockTick(getPos(), getCachedState().getBlock(), 2);
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean readLootTableFromData(ReadView view) {
/* 173 */     this.lootTable = view.read("LootTable", LootTable.TABLE_KEY).orElse(null);
/* 174 */     this.lootTableSeed = view.getLong("LootTableSeed", 0L);
/* 175 */     return (this.lootTable != null);
/*     */   }
/*     */   
/*     */   private boolean writeLootTableToData(WriteView view) {
/* 179 */     if (this.lootTable == null) {
/* 180 */       return false;
/*     */     }
/* 182 */     view.put("LootTable", LootTable.TABLE_KEY, this.lootTable);
/* 183 */     if (this.lootTableSeed != 0L) {
/* 184 */       view.putLong("LootTableSeed", this.lootTableSeed);
/*     */     }
/*     */     
/* 187 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/* 193 */     NbtCompound nbtCompound = super.toInitialChunkDataNbt(registries);
/* 194 */     nbtCompound.putNullable("hit_direction", Direction.INDEX_CODEC, this.hitDirection);
/* 195 */     if (!this.item.isEmpty()) {
/* 196 */       RegistryOps<NbtElement> registryOps = registries.getOps((DynamicOps)NbtOps.INSTANCE);
/* 197 */       nbtCompound.put("item", ItemStack.CODEC, (DynamicOps)registryOps, this.item);
/*     */     } 
/*     */     
/* 200 */     return nbtCompound;
/*     */   }
/*     */   
/*     */   public BlockEntityUpdateS2CPacket toUpdatePacket() {
/* 204 */     return BlockEntityUpdateS2CPacket.create(this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readData(ReadView view) {
/* 209 */     super.readData(view);
/* 210 */     if (!readLootTableFromData(view)) {
/* 211 */       this.item = view.read("item", ItemStack.CODEC).orElse(ItemStack.EMPTY);
/*     */     } else {
/* 213 */       this.item = ItemStack.EMPTY;
/*     */     } 
/*     */     
/* 216 */     this.hitDirection = view.read("hit_direction", Direction.INDEX_CODEC).orElse(null);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/* 221 */     super.writeData(view);
/* 222 */     if (!writeLootTableToData(view) && !this.item.isEmpty()) {
/* 223 */       view.put("item", ItemStack.CODEC, this.item);
/*     */     }
/*     */   }
/*     */   
/*     */   public void setLootTable(RegistryKey<LootTable> lootTable, long seed) {
/* 228 */     this.lootTable = lootTable;
/* 229 */     this.lootTableSeed = seed;
/*     */   }
/*     */   
/*     */   private int getDustedLevel() {
/* 233 */     if (this.brushesCount == 0)
/* 234 */       return 0; 
/* 235 */     if (this.brushesCount < 3) {
/* 236 */       return 1;
/*     */     }
/* 238 */     return (this.brushesCount < 6) ? 2 : 3;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Direction getHitDirection() {
/* 244 */     return this.hitDirection;
/*     */   }
/*     */   
/*     */   public ItemStack getItem() {
/* 248 */     return this.item;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BrushableBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */