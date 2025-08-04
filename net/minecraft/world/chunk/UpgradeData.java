/*     */ package net.minecraft.world.chunk;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import it.unimi.dsi.fastutil.ints.IntArrays;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectSet;
/*     */ import java.util.EnumSet;
/*     */ import java.util.IdentityHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.ChestBlock;
/*     */ import net.minecraft.block.HorizontalFacingBlock;
/*     */ import net.minecraft.block.StemBlock;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.ChestBlockEntity;
/*     */ import net.minecraft.block.enums.ChestType;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.EightWayDirection;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.EmptyBlockView;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import net.minecraft.world.tick.Tick;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class UpgradeData {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final UpgradeData NO_UPGRADE_DATA = new UpgradeData((HeightLimitView)EmptyBlockView.INSTANCE);
/*     */   private static final String INDICES_KEY = "Indices";
/*     */   private static final EightWayDirection[] EIGHT_WAYS = EightWayDirection.values();
/*     */   private static final Codec<List<Tick<Block>>> BLOCK_TICKS_CODEC = Tick.createCodec(Registries.BLOCK.getCodec().orElse(Blocks.AIR)).listOf();
/*     */   private static final Codec<List<Tick<Fluid>>> FLUID_TICKS_CODEC = Tick.createCodec(Registries.FLUID.getCodec().orElse(Fluids.EMPTY)).listOf();
/*     */   
/*     */   private UpgradeData(HeightLimitView world) {
/*  56 */     this.sidesToUpgrade = EnumSet.noneOf(EightWayDirection.class); this.blockTicks = Lists.newArrayList(); this.fluidTicks = Lists.newArrayList(); this.centerIndicesToUpgrade = new int[world.countVerticalSections()][];
/*     */   }
/*     */   private final EnumSet<EightWayDirection> sidesToUpgrade; private final List<Tick<Block>> blockTicks; private final List<Tick<Fluid>> fluidTicks; private final int[][] centerIndicesToUpgrade; static final Map<Block, Logic> BLOCK_TO_LOGIC = new IdentityHashMap<>(); static final Set<Logic> CALLBACK_LOGICS = Sets.newHashSet();
/*     */   public UpgradeData(NbtCompound nbt, HeightLimitView world) {
/*  60 */     this(world);
/*  61 */     nbt.getCompound("Indices").ifPresent(indices -> {
/*     */           for (int i = 0; i < this.centerIndicesToUpgrade.length; i++) {
/*     */             this.centerIndicesToUpgrade[i] = indices.getIntArray(String.valueOf(i)).orElse(null);
/*     */           }
/*     */         });
/*  66 */     int i = nbt.getInt("Sides", 0);
/*     */     
/*  68 */     for (EightWayDirection eightWayDirection : EightWayDirection.values()) {
/*  69 */       if ((i & 1 << eightWayDirection.ordinal()) != 0) {
/*  70 */         this.sidesToUpgrade.add(eightWayDirection);
/*     */       }
/*     */     } 
/*     */     
/*  74 */     Objects.requireNonNull(this.blockTicks); nbt.get("neighbor_block_ticks", BLOCK_TICKS_CODEC).ifPresent(this.blockTicks::addAll);
/*  75 */     Objects.requireNonNull(this.fluidTicks); nbt.get("neighbor_fluid_ticks", FLUID_TICKS_CODEC).ifPresent(this.fluidTicks::addAll);
/*     */   }
/*     */   
/*     */   private UpgradeData(UpgradeData data) {
/*  79 */     this.sidesToUpgrade = EnumSet.noneOf(EightWayDirection.class); this.blockTicks = Lists.newArrayList(); this.fluidTicks = Lists.newArrayList(); this.sidesToUpgrade.addAll(data.sidesToUpgrade);
/*  80 */     this.blockTicks.addAll(data.blockTicks);
/*  81 */     this.fluidTicks.addAll(data.fluidTicks);
/*  82 */     this.centerIndicesToUpgrade = new int[data.centerIndicesToUpgrade.length][];
/*     */     
/*  84 */     for (int i = 0; i < data.centerIndicesToUpgrade.length; i++) {
/*  85 */       int[] is = data.centerIndicesToUpgrade[i];
/*  86 */       this.centerIndicesToUpgrade[i] = (is != null) ? IntArrays.copy(is) : null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void upgrade(WorldChunk chunk) {
/*  91 */     upgradeCenter(chunk);
/*     */     
/*  93 */     for (EightWayDirection eightWayDirection : EIGHT_WAYS) {
/*  94 */       upgradeSide(chunk, eightWayDirection);
/*     */     }
/*     */     
/*  97 */     World world = chunk.getWorld();
/*  98 */     this.blockTicks.forEach(tick -> {
/*     */           Block block = (tick.type() == Blocks.AIR) ? world.getBlockState(tick.pos()).getBlock() : (Block)tick.type();
/*     */           world.scheduleBlockTick(tick.pos(), block, tick.delay(), tick.priority());
/*     */         });
/* 102 */     this.fluidTicks.forEach(tick -> {
/*     */           Fluid fluid = (tick.type() == Fluids.EMPTY) ? world.getFluidState(tick.pos()).getFluid() : (Fluid)tick.type();
/*     */           world.scheduleFluidTick(tick.pos(), fluid, tick.delay(), tick.priority());
/*     */         });
/* 106 */     CALLBACK_LOGICS.forEach(logic -> logic.postUpdate((WorldAccess)world));
/*     */   }
/*     */   
/*     */   private static void upgradeSide(WorldChunk chunk, EightWayDirection side) {
/* 110 */     World world = chunk.getWorld();
/* 111 */     if (!(chunk.getUpgradeData()).sidesToUpgrade.remove(side))
/* 112 */       return;  Set<Direction> set = side.getDirections();
/* 113 */     int i = 0;
/* 114 */     int j = 15;
/* 115 */     boolean bl = set.contains(Direction.EAST);
/* 116 */     boolean bl2 = set.contains(Direction.WEST);
/* 117 */     boolean bl3 = set.contains(Direction.SOUTH);
/* 118 */     boolean bl4 = set.contains(Direction.NORTH);
/* 119 */     boolean bl5 = (set.size() == 1);
/* 120 */     ChunkPos chunkPos = chunk.getPos();
/* 121 */     int k = chunkPos.getStartX() + ((bl5 && (bl4 || bl3)) ? 1 : (bl2 ? 0 : 15));
/* 122 */     int l = chunkPos.getStartX() + ((bl5 && (bl4 || bl3)) ? 14 : (bl2 ? 0 : 15));
/* 123 */     int m = chunkPos.getStartZ() + ((bl5 && (bl || bl2)) ? 1 : (bl4 ? 0 : 15));
/* 124 */     int n = chunkPos.getStartZ() + ((bl5 && (bl || bl2)) ? 14 : (bl4 ? 0 : 15));
/* 125 */     Direction[] directions = Direction.values();
/* 126 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 128 */     for (BlockPos blockPos : BlockPos.iterate(k, world.getBottomY(), m, l, world.getTopYInclusive(), n)) {
/* 129 */       BlockState blockState = world.getBlockState(blockPos);
/* 130 */       BlockState blockState2 = blockState;
/*     */       
/* 132 */       for (Direction direction : directions) {
/* 133 */         mutable.set((Vec3i)blockPos, direction);
/* 134 */         blockState2 = applyAdjacentBlock(blockState2, direction, (WorldAccess)world, blockPos, (BlockPos)mutable);
/*     */       } 
/*     */       
/* 137 */       Block.replace(blockState, blockState2, (WorldAccess)world, blockPos, 18);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static BlockState applyAdjacentBlock(BlockState oldState, Direction dir, WorldAccess world, BlockPos currentPos, BlockPos otherPos) {
/* 143 */     return ((Logic)BLOCK_TO_LOGIC.getOrDefault(oldState.getBlock(), BuiltinLogic.DEFAULT)).getUpdatedState(oldState, dir, world.getBlockState(otherPos), world, currentPos, otherPos);
/*     */   }
/*     */ 
/*     */   
/*     */   private void upgradeCenter(WorldChunk chunk) {
/* 148 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 149 */     BlockPos.Mutable mutable2 = new BlockPos.Mutable();
/* 150 */     ChunkPos chunkPos = chunk.getPos();
/* 151 */     World world = chunk.getWorld();
/*     */     int i;
/* 153 */     for (i = 0; i < this.centerIndicesToUpgrade.length; i++) {
/* 154 */       ChunkSection chunkSection = chunk.getSection(i);
/* 155 */       int[] is = this.centerIndicesToUpgrade[i];
/* 156 */       this.centerIndicesToUpgrade[i] = null;
/* 157 */       if (is != null && is.length > 0) {
/* 158 */         Direction[] directions = Direction.values();
/* 159 */         PalettedContainer<BlockState> palettedContainer = chunkSection.getBlockStateContainer();
/* 160 */         int j = chunk.sectionIndexToCoord(i);
/* 161 */         int k = ChunkSectionPos.getBlockCoord(j);
/*     */         
/* 163 */         for (int l : is) {
/* 164 */           int m = l & 0xF;
/* 165 */           int n = l >> 8 & 0xF;
/* 166 */           int o = l >> 4 & 0xF;
/* 167 */           mutable.set(chunkPos.getStartX() + m, k + n, chunkPos.getStartZ() + o);
/* 168 */           BlockState blockState = palettedContainer.get(l);
/* 169 */           BlockState blockState2 = blockState;
/*     */           
/* 171 */           for (Direction direction : directions) {
/* 172 */             mutable2.set((Vec3i)mutable, direction);
/* 173 */             if (ChunkSectionPos.getSectionCoord(mutable.getX()) == chunkPos.x && ChunkSectionPos.getSectionCoord(mutable.getZ()) == chunkPos.z) {
/* 174 */               blockState2 = applyAdjacentBlock(blockState2, direction, (WorldAccess)world, (BlockPos)mutable, (BlockPos)mutable2);
/*     */             }
/*     */           } 
/*     */           
/* 178 */           Block.replace(blockState, blockState2, (WorldAccess)world, (BlockPos)mutable, 18);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 183 */     for (i = 0; i < this.centerIndicesToUpgrade.length; i++) {
/* 184 */       if (this.centerIndicesToUpgrade[i] != null) {
/* 185 */         LOGGER.warn("Discarding update data for section {} for chunk ({} {})", new Object[] { Integer.valueOf(world.sectionIndexToCoord(i)), Integer.valueOf(chunkPos.x), Integer.valueOf(chunkPos.z) });
/*     */       }
/*     */       
/* 188 */       this.centerIndicesToUpgrade[i] = null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isDone() {
/* 193 */     for (int[] is : this.centerIndicesToUpgrade) {
/* 194 */       if (is != null) {
/* 195 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 199 */     return this.sidesToUpgrade.isEmpty();
/*     */   }
/*     */   
/*     */   public NbtCompound toNbt() {
/* 203 */     NbtCompound nbtCompound = new NbtCompound();
/* 204 */     NbtCompound nbtCompound2 = new NbtCompound();
/*     */     int i;
/* 206 */     for (i = 0; i < this.centerIndicesToUpgrade.length; i++) {
/* 207 */       String string = String.valueOf(i);
/* 208 */       if (this.centerIndicesToUpgrade[i] != null && (this.centerIndicesToUpgrade[i]).length != 0) {
/* 209 */         nbtCompound2.putIntArray(string, this.centerIndicesToUpgrade[i]);
/*     */       }
/*     */     } 
/*     */     
/* 213 */     if (!nbtCompound2.isEmpty()) {
/* 214 */       nbtCompound.put("Indices", (NbtElement)nbtCompound2);
/*     */     }
/*     */     
/* 217 */     i = 0;
/*     */     
/* 219 */     for (EightWayDirection eightWayDirection : this.sidesToUpgrade) {
/* 220 */       i |= 1 << eightWayDirection.ordinal();
/*     */     }
/*     */     
/* 223 */     nbtCompound.putByte("Sides", (byte)i);
/* 224 */     if (!this.blockTicks.isEmpty()) {
/* 225 */       nbtCompound.put("neighbor_block_ticks", BLOCK_TICKS_CODEC, this.blockTicks);
/*     */     }
/*     */     
/* 228 */     if (!this.fluidTicks.isEmpty()) {
/* 229 */       nbtCompound.put("neighbor_fluid_ticks", FLUID_TICKS_CODEC, this.fluidTicks);
/*     */     }
/*     */     
/* 232 */     return nbtCompound;
/*     */   }
/*     */   
/*     */   public UpgradeData copy() {
/* 236 */     if (this == NO_UPGRADE_DATA) return NO_UPGRADE_DATA;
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
/* 431 */     return new UpgradeData(this);
/*     */   }
/*     */   
/*     */   private enum BuiltinLogic implements Logic {
/*     */     BLACKLIST((String)new Block[] { 
/*     */         Blocks.OBSERVER, Blocks.NETHER_PORTAL, Blocks.WHITE_CONCRETE_POWDER, Blocks.ORANGE_CONCRETE_POWDER, Blocks.MAGENTA_CONCRETE_POWDER, Blocks.LIGHT_BLUE_CONCRETE_POWDER, Blocks.YELLOW_CONCRETE_POWDER, Blocks.LIME_CONCRETE_POWDER, Blocks.PINK_CONCRETE_POWDER, Blocks.GRAY_CONCRETE_POWDER, 
/*     */         Blocks.LIGHT_GRAY_CONCRETE_POWDER, Blocks.CYAN_CONCRETE_POWDER, Blocks.PURPLE_CONCRETE_POWDER, Blocks.BLUE_CONCRETE_POWDER, Blocks.BROWN_CONCRETE_POWDER, Blocks.GREEN_CONCRETE_POWDER, Blocks.RED_CONCRETE_POWDER, Blocks.BLACK_CONCRETE_POWDER, Blocks.ANVIL, Blocks.CHIPPED_ANVIL, 
/*     */         Blocks.DAMAGED_ANVIL, Blocks.DRAGON_EGG, Blocks.GRAVEL, Blocks.SAND, Blocks.RED_SAND, Blocks.OAK_SIGN, Blocks.SPRUCE_SIGN, Blocks.BIRCH_SIGN, Blocks.ACACIA_SIGN, Blocks.CHERRY_SIGN, 
/*     */         Blocks.JUNGLE_SIGN, Blocks.DARK_OAK_SIGN, Blocks.PALE_OAK_SIGN, Blocks.OAK_WALL_SIGN, Blocks.SPRUCE_WALL_SIGN, Blocks.BIRCH_WALL_SIGN, Blocks.ACACIA_WALL_SIGN, Blocks.JUNGLE_WALL_SIGN, Blocks.DARK_OAK_WALL_SIGN, Blocks.PALE_OAK_WALL_SIGN, 
/*     */         Blocks.OAK_HANGING_SIGN, Blocks.SPRUCE_HANGING_SIGN, Blocks.BIRCH_HANGING_SIGN, Blocks.ACACIA_HANGING_SIGN, Blocks.JUNGLE_HANGING_SIGN, Blocks.DARK_OAK_HANGING_SIGN, Blocks.PALE_OAK_HANGING_SIGN, Blocks.OAK_WALL_HANGING_SIGN, Blocks.SPRUCE_WALL_HANGING_SIGN, Blocks.BIRCH_WALL_HANGING_SIGN, 
/*     */         Blocks.ACACIA_WALL_HANGING_SIGN, Blocks.JUNGLE_WALL_HANGING_SIGN, Blocks.DARK_OAK_WALL_HANGING_SIGN, Blocks.PALE_OAK_WALL_HANGING_SIGN }) {
/*     */       public BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos) {
/*     */         return oldState;
/*     */       }
/*     */     },
/*     */     DEFAULT((String)new Block[0]) {
/*     */       public BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos) {
/*     */         return oldState.getStateForNeighborUpdate((WorldView)world, (ScheduledTickView)world, currentPos, direction, otherPos, world.getBlockState(otherPos), world.getRandom());
/*     */       }
/*     */     },
/*     */     CHEST((String)new Block[] { Blocks.CHEST, Blocks.TRAPPED_CHEST }) {
/*     */       public BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos) {
/*     */         if (otherState.isOf(oldState.getBlock()) && direction.getAxis().isHorizontal())
/*     */           if (oldState.get((Property)ChestBlock.CHEST_TYPE) == ChestType.SINGLE && otherState.get((Property)ChestBlock.CHEST_TYPE) == ChestType.SINGLE) {
/*     */             Direction direction2 = (Direction)oldState.get((Property)ChestBlock.FACING);
/*     */             if (direction.getAxis() != direction2.getAxis() && direction2 == otherState.get((Property)ChestBlock.FACING)) {
/*     */               ChestType chestType = (direction == direction2.rotateYClockwise()) ? ChestType.LEFT : ChestType.RIGHT;
/*     */               world.setBlockState(otherPos, (BlockState)otherState.with((Property)ChestBlock.CHEST_TYPE, (Comparable)chestType.getOpposite()), 18);
/*     */               if (direction2 == Direction.NORTH || direction2 == Direction.EAST) {
/*     */                 BlockEntity blockEntity = world.getBlockEntity(currentPos);
/*     */                 BlockEntity blockEntity2 = world.getBlockEntity(otherPos);
/*     */                 if (blockEntity instanceof ChestBlockEntity && blockEntity2 instanceof ChestBlockEntity)
/*     */                   ChestBlockEntity.copyInventory((ChestBlockEntity)blockEntity, (ChestBlockEntity)blockEntity2); 
/*     */               } 
/*     */               return (BlockState)oldState.with((Property)ChestBlock.CHEST_TYPE, (Comparable)chestType);
/*     */             } 
/*     */           }  
/*     */         return oldState;
/*     */       }
/*     */     },
/*     */     LEAVES(true, new Block[] { Blocks.ACACIA_LEAVES, Blocks.CHERRY_LEAVES, Blocks.BIRCH_LEAVES, Blocks.PALE_OAK_LEAVES, Blocks.DARK_OAK_LEAVES, Blocks.JUNGLE_LEAVES, Blocks.OAK_LEAVES, Blocks.SPRUCE_LEAVES }) {
/*     */       private final ThreadLocal<List<ObjectSet<BlockPos>>> distanceToPositions = ThreadLocal.withInitial(() -> Lists.newArrayListWithCapacity(7));
/*     */       
/*     */       public BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos) {
/*     */         BlockState blockState = oldState.getStateForNeighborUpdate((WorldView)world, (ScheduledTickView)world, currentPos, direction, otherPos, world.getBlockState(otherPos), world.getRandom());
/*     */         if (oldState != blockState) {
/*     */           int i = ((Integer)blockState.get((Property)Properties.DISTANCE_1_7)).intValue();
/*     */           List<ObjectSet<BlockPos>> list = this.distanceToPositions.get();
/*     */           if (list.isEmpty())
/*     */             for (int j = 0; j < 7; j++)
/*     */               list.add(new ObjectOpenHashSet());  
/*     */           ((ObjectSet)list.get(i)).add(currentPos.toImmutable());
/*     */         } 
/*     */         return oldState;
/*     */       }
/*     */       
/*     */       public void postUpdate(WorldAccess world) {
/*     */         BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */         List<ObjectSet<BlockPos>> list = this.distanceToPositions.get();
/*     */         for (int i = 2; i < list.size(); i++) {
/*     */           int j = i - 1;
/*     */           ObjectSet<BlockPos> objectSet = list.get(j);
/*     */           ObjectSet<BlockPos> objectSet2 = list.get(i);
/*     */           for (ObjectIterator<BlockPos> objectIterator = objectSet.iterator(); objectIterator.hasNext(); ) {
/*     */             BlockPos blockPos = objectIterator.next();
/*     */             BlockState blockState = world.getBlockState(blockPos);
/*     */             if (((Integer)blockState.get((Property)Properties.DISTANCE_1_7)).intValue() < j)
/*     */               continue; 
/*     */             world.setBlockState(blockPos, (BlockState)blockState.with((Property)Properties.DISTANCE_1_7, Integer.valueOf(j)), 18);
/*     */             if (i != 7)
/*     */               for (Direction direction : DIRECTIONS) {
/*     */                 mutable.set((Vec3i)blockPos, direction);
/*     */                 BlockState blockState2 = world.getBlockState((BlockPos)mutable);
/*     */                 if (blockState2.contains((Property)Properties.DISTANCE_1_7) && ((Integer)blockState.get((Property)Properties.DISTANCE_1_7)).intValue() > i)
/*     */                   objectSet2.add(mutable.toImmutable()); 
/*     */               }  
/*     */           } 
/*     */         } 
/*     */         list.clear();
/*     */       }
/*     */     },
/*     */     STEM_BLOCK((String)new Block[] { Blocks.MELON_STEM, Blocks.PUMPKIN_STEM }) {
/*     */       public BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos) {
/*     */         if (((Integer)oldState.get((Property)StemBlock.AGE)).intValue() == 7) {
/*     */           Block block = oldState.isOf(Blocks.PUMPKIN_STEM) ? Blocks.PUMPKIN : Blocks.MELON;
/*     */           if (otherState.isOf(block))
/*     */             return (BlockState)(oldState.isOf(Blocks.PUMPKIN_STEM) ? Blocks.ATTACHED_PUMPKIN_STEM : Blocks.ATTACHED_MELON_STEM).getDefaultState().with((Property)HorizontalFacingBlock.FACING, (Comparable)direction); 
/*     */         } 
/*     */         return oldState;
/*     */       }
/*     */     };
/*     */     
/*     */     public static final Direction[] DIRECTIONS = Direction.values();
/*     */     
/*     */     BuiltinLogic(boolean addCallback, Block... blocks) {
/*     */       for (Block block : blocks)
/*     */         UpgradeData.BLOCK_TO_LOGIC.put(block, this); 
/*     */       if (addCallback)
/*     */         UpgradeData.CALLBACK_LOGICS.add(this); 
/*     */     }
/*     */     
/*     */     static {
/*     */     
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos) {
/*     */       return oldState;
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos) {
/*     */       return oldState.getStateForNeighborUpdate((WorldView)world, (ScheduledTickView)world, currentPos, direction, otherPos, world.getBlockState(otherPos), world.getRandom());
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos) {
/*     */       if (otherState.isOf(oldState.getBlock()) && direction.getAxis().isHorizontal())
/*     */         if (oldState.get((Property)ChestBlock.CHEST_TYPE) == ChestType.SINGLE && otherState.get((Property)ChestBlock.CHEST_TYPE) == ChestType.SINGLE) {
/*     */           Direction direction2 = (Direction)oldState.get((Property)ChestBlock.FACING);
/*     */           if (direction.getAxis() != direction2.getAxis() && direction2 == otherState.get((Property)ChestBlock.FACING)) {
/*     */             ChestType chestType = (direction == direction2.rotateYClockwise()) ? ChestType.LEFT : ChestType.RIGHT;
/*     */             world.setBlockState(otherPos, (BlockState)otherState.with((Property)ChestBlock.CHEST_TYPE, (Comparable)chestType.getOpposite()), 18);
/*     */             if (direction2 == Direction.NORTH || direction2 == Direction.EAST) {
/*     */               BlockEntity blockEntity = world.getBlockEntity(currentPos);
/*     */               BlockEntity blockEntity2 = world.getBlockEntity(otherPos);
/*     */               if (blockEntity instanceof ChestBlockEntity && blockEntity2 instanceof ChestBlockEntity)
/*     */                 ChestBlockEntity.copyInventory((ChestBlockEntity)blockEntity, (ChestBlockEntity)blockEntity2); 
/*     */             } 
/*     */             return (BlockState)oldState.with((Property)ChestBlock.CHEST_TYPE, (Comparable)chestType);
/*     */           } 
/*     */         }  
/*     */       return oldState;
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     private final ThreadLocal<List<ObjectSet<BlockPos>>> distanceToPositions;
/*     */     
/*     */     null(boolean bl, Block... blocks) {
/*     */       this.distanceToPositions = ThreadLocal.withInitial(() -> Lists.newArrayListWithCapacity(7));
/*     */     }
/*     */     
/*     */     public BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos) {
/*     */       BlockState blockState = oldState.getStateForNeighborUpdate((WorldView)world, (ScheduledTickView)world, currentPos, direction, otherPos, world.getBlockState(otherPos), world.getRandom());
/*     */       if (oldState != blockState) {
/*     */         int i = ((Integer)blockState.get((Property)Properties.DISTANCE_1_7)).intValue();
/*     */         List<ObjectSet<BlockPos>> list = this.distanceToPositions.get();
/*     */         if (list.isEmpty())
/*     */           for (int j = 0; j < 7; j++)
/*     */             list.add(new ObjectOpenHashSet());  
/*     */         ((ObjectSet)list.get(i)).add(currentPos.toImmutable());
/*     */       } 
/*     */       return oldState;
/*     */     }
/*     */     
/*     */     public void postUpdate(WorldAccess world) {
/*     */       BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */       List<ObjectSet<BlockPos>> list = this.distanceToPositions.get();
/*     */       for (int i = 2; i < list.size(); i++) {
/*     */         int j = i - 1;
/*     */         ObjectSet<BlockPos> objectSet = list.get(j);
/*     */         ObjectSet<BlockPos> objectSet2 = list.get(i);
/*     */         for (ObjectIterator<BlockPos> objectIterator = objectSet.iterator(); objectIterator.hasNext(); ) {
/*     */           BlockPos blockPos = objectIterator.next();
/*     */           BlockState blockState = world.getBlockState(blockPos);
/*     */           if (((Integer)blockState.get((Property)Properties.DISTANCE_1_7)).intValue() < j)
/*     */             continue; 
/*     */           world.setBlockState(blockPos, (BlockState)blockState.with((Property)Properties.DISTANCE_1_7, Integer.valueOf(j)), 18);
/*     */           if (i != 7)
/*     */             for (Direction direction : DIRECTIONS) {
/*     */               mutable.set((Vec3i)blockPos, direction);
/*     */               BlockState blockState2 = world.getBlockState((BlockPos)mutable);
/*     */               if (blockState2.contains((Property)Properties.DISTANCE_1_7) && ((Integer)blockState.get((Property)Properties.DISTANCE_1_7)).intValue() > i)
/*     */                 objectSet2.add(mutable.toImmutable()); 
/*     */             }  
/*     */         } 
/*     */       } 
/*     */       list.clear();
/*     */     }
/*     */   }
/*     */   
/*     */   enum null {
/*     */     public BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos) {
/*     */       if (((Integer)oldState.get((Property)StemBlock.AGE)).intValue() == 7) {
/*     */         Block block = oldState.isOf(Blocks.PUMPKIN_STEM) ? Blocks.PUMPKIN : Blocks.MELON;
/*     */         if (otherState.isOf(block))
/*     */           return (BlockState)(oldState.isOf(Blocks.PUMPKIN_STEM) ? Blocks.ATTACHED_PUMPKIN_STEM : Blocks.ATTACHED_MELON_STEM).getDefaultState().with((Property)HorizontalFacingBlock.FACING, (Comparable)direction); 
/*     */       } 
/*     */       return oldState;
/*     */     }
/*     */   }
/*     */   
/*     */   public static interface Logic {
/*     */     BlockState getUpdatedState(BlockState param1BlockState1, Direction param1Direction, BlockState param1BlockState2, WorldAccess param1WorldAccess, BlockPos param1BlockPos1, BlockPos param1BlockPos2);
/*     */     
/*     */     default void postUpdate(WorldAccess world) {}
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\UpgradeData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */