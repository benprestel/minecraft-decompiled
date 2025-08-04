/*     */ package net.minecraft.structure;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.LeverBlock;
/*     */ import net.minecraft.block.PistonBlock;
/*     */ import net.minecraft.block.RedstoneWireBlock;
/*     */ import net.minecraft.block.RepeaterBlock;
/*     */ import net.minecraft.block.StairsBlock;
/*     */ import net.minecraft.block.TripwireBlock;
/*     */ import net.minecraft.block.TripwireHookBlock;
/*     */ import net.minecraft.block.VineBlock;
/*     */ import net.minecraft.block.enums.BlockFace;
/*     */ import net.minecraft.block.enums.WireConnection;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ 
/*     */ public class JungleTempleGenerator extends ShiftableStructurePiece {
/*     */   public static final int field_34727 = 12;
/*     */   public static final int DEPTH = 15;
/*     */   private boolean placedMainChest;
/*     */   private boolean placedHiddenChest;
/*     */   private boolean placedTrap1;
/*     */   private boolean placedTrap2;
/*     */   
/*     */   public JungleTempleGenerator(Random random, int x, int z) {
/*  36 */     super(StructurePieceType.JUNGLE_TEMPLE, x, 64, z, 12, 10, 15, getRandomHorizontalDirection(random));
/*     */   }
/*     */   
/*     */   public JungleTempleGenerator(NbtCompound nbt) {
/*  40 */     super(StructurePieceType.JUNGLE_TEMPLE, nbt);
/*  41 */     this.placedMainChest = nbt.getBoolean("placedMainChest", false);
/*  42 */     this.placedHiddenChest = nbt.getBoolean("placedHiddenChest", false);
/*  43 */     this.placedTrap1 = nbt.getBoolean("placedTrap1", false);
/*  44 */     this.placedTrap2 = nbt.getBoolean("placedTrap2", false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  49 */     super.writeNbt(context, nbt);
/*  50 */     nbt.putBoolean("placedMainChest", this.placedMainChest);
/*  51 */     nbt.putBoolean("placedHiddenChest", this.placedHiddenChest);
/*  52 */     nbt.putBoolean("placedTrap1", this.placedTrap1);
/*  53 */     nbt.putBoolean("placedTrap2", this.placedTrap2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*  66 */     if (!adjustToAverageHeight((WorldAccess)world, chunkBox, 0))
/*  67 */       return;  fillWithOutline(world, chunkBox, 0, -4, 0, this.width - 1, 0, this.depth - 1, false, random, COBBLESTONE_RANDOMIZER);
/*  68 */     fillWithOutline(world, chunkBox, 2, 1, 2, 9, 2, 2, false, random, COBBLESTONE_RANDOMIZER);
/*  69 */     fillWithOutline(world, chunkBox, 2, 1, 12, 9, 2, 12, false, random, COBBLESTONE_RANDOMIZER);
/*  70 */     fillWithOutline(world, chunkBox, 2, 1, 3, 2, 2, 11, false, random, COBBLESTONE_RANDOMIZER);
/*  71 */     fillWithOutline(world, chunkBox, 9, 1, 3, 9, 2, 11, false, random, COBBLESTONE_RANDOMIZER);
/*  72 */     fillWithOutline(world, chunkBox, 1, 3, 1, 10, 6, 1, false, random, COBBLESTONE_RANDOMIZER);
/*  73 */     fillWithOutline(world, chunkBox, 1, 3, 13, 10, 6, 13, false, random, COBBLESTONE_RANDOMIZER);
/*  74 */     fillWithOutline(world, chunkBox, 1, 3, 2, 1, 6, 12, false, random, COBBLESTONE_RANDOMIZER);
/*  75 */     fillWithOutline(world, chunkBox, 10, 3, 2, 10, 6, 12, false, random, COBBLESTONE_RANDOMIZER);
/*  76 */     fillWithOutline(world, chunkBox, 2, 3, 2, 9, 3, 12, false, random, COBBLESTONE_RANDOMIZER);
/*  77 */     fillWithOutline(world, chunkBox, 2, 6, 2, 9, 6, 12, false, random, COBBLESTONE_RANDOMIZER);
/*  78 */     fillWithOutline(world, chunkBox, 3, 7, 3, 8, 7, 11, false, random, COBBLESTONE_RANDOMIZER);
/*  79 */     fillWithOutline(world, chunkBox, 4, 8, 4, 7, 8, 10, false, random, COBBLESTONE_RANDOMIZER);
/*  80 */     fill(world, chunkBox, 3, 1, 3, 8, 2, 11);
/*  81 */     fill(world, chunkBox, 4, 3, 6, 7, 3, 9);
/*  82 */     fill(world, chunkBox, 2, 4, 2, 9, 5, 12);
/*  83 */     fill(world, chunkBox, 4, 6, 5, 7, 6, 9);
/*  84 */     fill(world, chunkBox, 5, 7, 6, 6, 7, 8);
/*  85 */     fill(world, chunkBox, 5, 1, 2, 6, 2, 2);
/*  86 */     fill(world, chunkBox, 5, 2, 12, 6, 2, 12);
/*  87 */     fill(world, chunkBox, 5, 5, 1, 6, 5, 1);
/*  88 */     fill(world, chunkBox, 5, 5, 13, 6, 5, 13);
/*  89 */     addBlock(world, Blocks.AIR.getDefaultState(), 1, 5, 5, chunkBox);
/*  90 */     addBlock(world, Blocks.AIR.getDefaultState(), 10, 5, 5, chunkBox);
/*  91 */     addBlock(world, Blocks.AIR.getDefaultState(), 1, 5, 9, chunkBox);
/*  92 */     addBlock(world, Blocks.AIR.getDefaultState(), 10, 5, 9, chunkBox);
/*     */     int i;
/*  94 */     for (i = 0; i <= 14; i += 14) {
/*  95 */       fillWithOutline(world, chunkBox, 2, 4, i, 2, 5, i, false, random, COBBLESTONE_RANDOMIZER);
/*  96 */       fillWithOutline(world, chunkBox, 4, 4, i, 4, 5, i, false, random, COBBLESTONE_RANDOMIZER);
/*  97 */       fillWithOutline(world, chunkBox, 7, 4, i, 7, 5, i, false, random, COBBLESTONE_RANDOMIZER);
/*  98 */       fillWithOutline(world, chunkBox, 9, 4, i, 9, 5, i, false, random, COBBLESTONE_RANDOMIZER);
/*     */     } 
/*     */     
/* 101 */     fillWithOutline(world, chunkBox, 5, 6, 0, 6, 6, 0, false, random, COBBLESTONE_RANDOMIZER);
/*     */     
/* 103 */     for (i = 0; i <= 11; i += 11) {
/* 104 */       for (int j = 2; j <= 12; j += 2) {
/* 105 */         fillWithOutline(world, chunkBox, i, 4, j, i, 5, j, false, random, COBBLESTONE_RANDOMIZER);
/*     */       }
/*     */       
/* 108 */       fillWithOutline(world, chunkBox, i, 6, 5, i, 6, 5, false, random, COBBLESTONE_RANDOMIZER);
/* 109 */       fillWithOutline(world, chunkBox, i, 6, 9, i, 6, 9, false, random, COBBLESTONE_RANDOMIZER);
/*     */     } 
/*     */     
/* 112 */     fillWithOutline(world, chunkBox, 2, 7, 2, 2, 9, 2, false, random, COBBLESTONE_RANDOMIZER);
/* 113 */     fillWithOutline(world, chunkBox, 9, 7, 2, 9, 9, 2, false, random, COBBLESTONE_RANDOMIZER);
/* 114 */     fillWithOutline(world, chunkBox, 2, 7, 12, 2, 9, 12, false, random, COBBLESTONE_RANDOMIZER);
/* 115 */     fillWithOutline(world, chunkBox, 9, 7, 12, 9, 9, 12, false, random, COBBLESTONE_RANDOMIZER);
/* 116 */     fillWithOutline(world, chunkBox, 4, 9, 4, 4, 9, 4, false, random, COBBLESTONE_RANDOMIZER);
/* 117 */     fillWithOutline(world, chunkBox, 7, 9, 4, 7, 9, 4, false, random, COBBLESTONE_RANDOMIZER);
/* 118 */     fillWithOutline(world, chunkBox, 4, 9, 10, 4, 9, 10, false, random, COBBLESTONE_RANDOMIZER);
/* 119 */     fillWithOutline(world, chunkBox, 7, 9, 10, 7, 9, 10, false, random, COBBLESTONE_RANDOMIZER);
/* 120 */     fillWithOutline(world, chunkBox, 5, 9, 7, 6, 9, 7, false, random, COBBLESTONE_RANDOMIZER);
/* 121 */     BlockState blockState = (BlockState)Blocks.COBBLESTONE_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)Direction.EAST);
/* 122 */     BlockState blockState2 = (BlockState)Blocks.COBBLESTONE_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)Direction.WEST);
/* 123 */     BlockState blockState3 = (BlockState)Blocks.COBBLESTONE_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)Direction.SOUTH);
/* 124 */     BlockState blockState4 = (BlockState)Blocks.COBBLESTONE_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)Direction.NORTH);
/* 125 */     addBlock(world, blockState4, 5, 9, 6, chunkBox);
/* 126 */     addBlock(world, blockState4, 6, 9, 6, chunkBox);
/* 127 */     addBlock(world, blockState3, 5, 9, 8, chunkBox);
/* 128 */     addBlock(world, blockState3, 6, 9, 8, chunkBox);
/* 129 */     addBlock(world, blockState4, 4, 0, 0, chunkBox);
/* 130 */     addBlock(world, blockState4, 5, 0, 0, chunkBox);
/* 131 */     addBlock(world, blockState4, 6, 0, 0, chunkBox);
/* 132 */     addBlock(world, blockState4, 7, 0, 0, chunkBox);
/* 133 */     addBlock(world, blockState4, 4, 1, 8, chunkBox);
/* 134 */     addBlock(world, blockState4, 4, 2, 9, chunkBox);
/* 135 */     addBlock(world, blockState4, 4, 3, 10, chunkBox);
/* 136 */     addBlock(world, blockState4, 7, 1, 8, chunkBox);
/* 137 */     addBlock(world, blockState4, 7, 2, 9, chunkBox);
/* 138 */     addBlock(world, blockState4, 7, 3, 10, chunkBox);
/* 139 */     fillWithOutline(world, chunkBox, 4, 1, 9, 4, 1, 9, false, random, COBBLESTONE_RANDOMIZER);
/* 140 */     fillWithOutline(world, chunkBox, 7, 1, 9, 7, 1, 9, false, random, COBBLESTONE_RANDOMIZER);
/* 141 */     fillWithOutline(world, chunkBox, 4, 1, 10, 7, 2, 10, false, random, COBBLESTONE_RANDOMIZER);
/* 142 */     fillWithOutline(world, chunkBox, 5, 4, 5, 6, 4, 5, false, random, COBBLESTONE_RANDOMIZER);
/* 143 */     addBlock(world, blockState, 4, 4, 5, chunkBox);
/* 144 */     addBlock(world, blockState2, 7, 4, 5, chunkBox);
/*     */     int k;
/* 146 */     for (k = 0; k < 4; k++) {
/* 147 */       addBlock(world, blockState3, 5, 0 - k, 6 + k, chunkBox);
/* 148 */       addBlock(world, blockState3, 6, 0 - k, 6 + k, chunkBox);
/* 149 */       fill(world, chunkBox, 5, 0 - k, 7 + k, 6, 0 - k, 9 + k);
/*     */     } 
/*     */     
/* 152 */     fill(world, chunkBox, 1, -3, 12, 10, -1, 13);
/* 153 */     fill(world, chunkBox, 1, -3, 1, 3, -1, 13);
/* 154 */     fill(world, chunkBox, 1, -3, 1, 9, -1, 5);
/*     */     
/* 156 */     for (k = 1; k <= 13; k += 2) {
/* 157 */       fillWithOutline(world, chunkBox, 1, -3, k, 1, -2, k, false, random, COBBLESTONE_RANDOMIZER);
/*     */     }
/*     */     
/* 160 */     for (k = 2; k <= 12; k += 2) {
/* 161 */       fillWithOutline(world, chunkBox, 1, -1, k, 3, -1, k, false, random, COBBLESTONE_RANDOMIZER);
/*     */     }
/*     */     
/* 164 */     fillWithOutline(world, chunkBox, 2, -2, 1, 5, -2, 1, false, random, COBBLESTONE_RANDOMIZER);
/* 165 */     fillWithOutline(world, chunkBox, 7, -2, 1, 9, -2, 1, false, random, COBBLESTONE_RANDOMIZER);
/* 166 */     fillWithOutline(world, chunkBox, 6, -3, 1, 6, -3, 1, false, random, COBBLESTONE_RANDOMIZER);
/* 167 */     fillWithOutline(world, chunkBox, 6, -1, 1, 6, -1, 1, false, random, COBBLESTONE_RANDOMIZER);
/* 168 */     addBlock(world, (BlockState)((BlockState)Blocks.TRIPWIRE_HOOK.getDefaultState().with((Property)TripwireHookBlock.FACING, (Comparable)Direction.EAST)).with((Property)TripwireHookBlock.ATTACHED, Boolean.valueOf(true)), 1, -3, 8, chunkBox);
/*     */ 
/*     */     
/* 171 */     addBlock(world, (BlockState)((BlockState)Blocks.TRIPWIRE_HOOK.getDefaultState().with((Property)TripwireHookBlock.FACING, (Comparable)Direction.WEST)).with((Property)TripwireHookBlock.ATTACHED, Boolean.valueOf(true)), 4, -3, 8, chunkBox);
/*     */ 
/*     */     
/* 174 */     addBlock(world, (BlockState)((BlockState)((BlockState)Blocks.TRIPWIRE.getDefaultState().with((Property)TripwireBlock.EAST, Boolean.valueOf(true))).with((Property)TripwireBlock.WEST, Boolean.valueOf(true))).with((Property)TripwireBlock.ATTACHED, Boolean.valueOf(true)), 2, -3, 8, chunkBox);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 182 */     addBlock(world, (BlockState)((BlockState)((BlockState)Blocks.TRIPWIRE.getDefaultState().with((Property)TripwireBlock.EAST, Boolean.valueOf(true))).with((Property)TripwireBlock.WEST, Boolean.valueOf(true))).with((Property)TripwireBlock.ATTACHED, Boolean.valueOf(true)), 3, -3, 8, chunkBox);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 190 */     BlockState blockState5 = (BlockState)((BlockState)Blocks.REDSTONE_WIRE.getDefaultState().with((Property)RedstoneWireBlock.WIRE_CONNECTION_NORTH, (Comparable)WireConnection.SIDE)).with((Property)RedstoneWireBlock.WIRE_CONNECTION_SOUTH, (Comparable)WireConnection.SIDE);
/*     */ 
/*     */ 
/*     */     
/* 194 */     addBlock(world, blockState5, 5, -3, 7, chunkBox);
/* 195 */     addBlock(world, blockState5, 5, -3, 6, chunkBox);
/* 196 */     addBlock(world, blockState5, 5, -3, 5, chunkBox);
/* 197 */     addBlock(world, blockState5, 5, -3, 4, chunkBox);
/* 198 */     addBlock(world, blockState5, 5, -3, 3, chunkBox);
/* 199 */     addBlock(world, blockState5, 5, -3, 2, chunkBox);
/* 200 */     addBlock(world, (BlockState)((BlockState)Blocks.REDSTONE_WIRE.getDefaultState().with((Property)RedstoneWireBlock.WIRE_CONNECTION_NORTH, (Comparable)WireConnection.SIDE)).with((Property)RedstoneWireBlock.WIRE_CONNECTION_WEST, (Comparable)WireConnection.SIDE), 5, -3, 1, chunkBox);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 211 */     addBlock(world, (BlockState)((BlockState)Blocks.REDSTONE_WIRE.getDefaultState().with((Property)RedstoneWireBlock.WIRE_CONNECTION_EAST, (Comparable)WireConnection.SIDE)).with((Property)RedstoneWireBlock.WIRE_CONNECTION_WEST, (Comparable)WireConnection.SIDE), 4, -3, 1, chunkBox);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 222 */     addBlock(world, Blocks.MOSSY_COBBLESTONE.getDefaultState(), 3, -3, 1, chunkBox);
/* 223 */     if (!this.placedTrap1) {
/* 224 */       this.placedTrap1 = addDispenser(world, chunkBox, random, 3, -2, 1, Direction.NORTH, LootTables.JUNGLE_TEMPLE_DISPENSER_CHEST);
/*     */     }
/*     */     
/* 227 */     addBlock(world, (BlockState)Blocks.VINE.getDefaultState().with((Property)VineBlock.SOUTH, Boolean.valueOf(true)), 3, -2, 2, chunkBox);
/* 228 */     addBlock(world, (BlockState)((BlockState)Blocks.TRIPWIRE_HOOK.getDefaultState().with((Property)TripwireHookBlock.FACING, (Comparable)Direction.NORTH)).with((Property)TripwireHookBlock.ATTACHED, Boolean.valueOf(true)), 7, -3, 1, chunkBox);
/*     */ 
/*     */     
/* 231 */     addBlock(world, (BlockState)((BlockState)Blocks.TRIPWIRE_HOOK.getDefaultState().with((Property)TripwireHookBlock.FACING, (Comparable)Direction.SOUTH)).with((Property)TripwireHookBlock.ATTACHED, Boolean.valueOf(true)), 7, -3, 5, chunkBox);
/*     */ 
/*     */     
/* 234 */     addBlock(world, (BlockState)((BlockState)((BlockState)Blocks.TRIPWIRE.getDefaultState().with((Property)TripwireBlock.NORTH, Boolean.valueOf(true))).with((Property)TripwireBlock.SOUTH, Boolean.valueOf(true))).with((Property)TripwireBlock.ATTACHED, Boolean.valueOf(true)), 7, -3, 2, chunkBox);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 242 */     addBlock(world, (BlockState)((BlockState)((BlockState)Blocks.TRIPWIRE.getDefaultState().with((Property)TripwireBlock.NORTH, Boolean.valueOf(true))).with((Property)TripwireBlock.SOUTH, Boolean.valueOf(true))).with((Property)TripwireBlock.ATTACHED, Boolean.valueOf(true)), 7, -3, 3, chunkBox);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 250 */     addBlock(world, (BlockState)((BlockState)((BlockState)Blocks.TRIPWIRE.getDefaultState().with((Property)TripwireBlock.NORTH, Boolean.valueOf(true))).with((Property)TripwireBlock.SOUTH, Boolean.valueOf(true))).with((Property)TripwireBlock.ATTACHED, Boolean.valueOf(true)), 7, -3, 4, chunkBox);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 258 */     addBlock(world, (BlockState)((BlockState)Blocks.REDSTONE_WIRE.getDefaultState().with((Property)RedstoneWireBlock.WIRE_CONNECTION_EAST, (Comparable)WireConnection.SIDE)).with((Property)RedstoneWireBlock.WIRE_CONNECTION_WEST, (Comparable)WireConnection.SIDE), 8, -3, 6, chunkBox);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 269 */     addBlock(world, (BlockState)((BlockState)Blocks.REDSTONE_WIRE.getDefaultState().with((Property)RedstoneWireBlock.WIRE_CONNECTION_WEST, (Comparable)WireConnection.SIDE)).with((Property)RedstoneWireBlock.WIRE_CONNECTION_SOUTH, (Comparable)WireConnection.SIDE), 9, -3, 6, chunkBox);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 280 */     addBlock(world, (BlockState)((BlockState)Blocks.REDSTONE_WIRE.getDefaultState().with((Property)RedstoneWireBlock.WIRE_CONNECTION_NORTH, (Comparable)WireConnection.SIDE)).with((Property)RedstoneWireBlock.WIRE_CONNECTION_SOUTH, (Comparable)WireConnection.UP), 9, -3, 5, chunkBox);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 291 */     addBlock(world, Blocks.MOSSY_COBBLESTONE.getDefaultState(), 9, -3, 4, chunkBox);
/* 292 */     addBlock(world, blockState5, 9, -2, 4, chunkBox);
/* 293 */     if (!this.placedTrap2) {
/* 294 */       this.placedTrap2 = addDispenser(world, chunkBox, random, 9, -2, 3, Direction.WEST, LootTables.JUNGLE_TEMPLE_DISPENSER_CHEST);
/*     */     }
/*     */     
/* 297 */     addBlock(world, (BlockState)Blocks.VINE.getDefaultState().with((Property)VineBlock.EAST, Boolean.valueOf(true)), 8, -1, 3, chunkBox);
/* 298 */     addBlock(world, (BlockState)Blocks.VINE.getDefaultState().with((Property)VineBlock.EAST, Boolean.valueOf(true)), 8, -2, 3, chunkBox);
/* 299 */     if (!this.placedMainChest) {
/* 300 */       this.placedMainChest = addChest(world, chunkBox, random, 8, -3, 3, LootTables.JUNGLE_TEMPLE_CHEST);
/*     */     }
/*     */     
/* 303 */     addBlock(world, Blocks.MOSSY_COBBLESTONE.getDefaultState(), 9, -3, 2, chunkBox);
/* 304 */     addBlock(world, Blocks.MOSSY_COBBLESTONE.getDefaultState(), 8, -3, 1, chunkBox);
/* 305 */     addBlock(world, Blocks.MOSSY_COBBLESTONE.getDefaultState(), 4, -3, 5, chunkBox);
/* 306 */     addBlock(world, Blocks.MOSSY_COBBLESTONE.getDefaultState(), 5, -2, 5, chunkBox);
/* 307 */     addBlock(world, Blocks.MOSSY_COBBLESTONE.getDefaultState(), 5, -1, 5, chunkBox);
/* 308 */     addBlock(world, Blocks.MOSSY_COBBLESTONE.getDefaultState(), 6, -3, 5, chunkBox);
/* 309 */     addBlock(world, Blocks.MOSSY_COBBLESTONE.getDefaultState(), 7, -2, 5, chunkBox);
/* 310 */     addBlock(world, Blocks.MOSSY_COBBLESTONE.getDefaultState(), 7, -1, 5, chunkBox);
/* 311 */     addBlock(world, Blocks.MOSSY_COBBLESTONE.getDefaultState(), 8, -3, 5, chunkBox);
/* 312 */     fillWithOutline(world, chunkBox, 9, -1, 1, 9, -1, 5, false, random, COBBLESTONE_RANDOMIZER);
/* 313 */     fill(world, chunkBox, 8, -3, 8, 10, -1, 10);
/* 314 */     addBlock(world, Blocks.CHISELED_STONE_BRICKS.getDefaultState(), 8, -2, 11, chunkBox);
/* 315 */     addBlock(world, Blocks.CHISELED_STONE_BRICKS.getDefaultState(), 9, -2, 11, chunkBox);
/* 316 */     addBlock(world, Blocks.CHISELED_STONE_BRICKS.getDefaultState(), 10, -2, 11, chunkBox);
/* 317 */     BlockState blockState6 = (BlockState)((BlockState)Blocks.LEVER.getDefaultState().with((Property)LeverBlock.FACING, (Comparable)Direction.NORTH)).with((Property)LeverBlock.FACE, (Comparable)BlockFace.WALL);
/* 318 */     addBlock(world, blockState6, 8, -2, 12, chunkBox);
/* 319 */     addBlock(world, blockState6, 9, -2, 12, chunkBox);
/* 320 */     addBlock(world, blockState6, 10, -2, 12, chunkBox);
/* 321 */     fillWithOutline(world, chunkBox, 8, -3, 8, 8, -3, 10, false, random, COBBLESTONE_RANDOMIZER);
/* 322 */     fillWithOutline(world, chunkBox, 10, -3, 8, 10, -3, 10, false, random, COBBLESTONE_RANDOMIZER);
/* 323 */     addBlock(world, Blocks.MOSSY_COBBLESTONE.getDefaultState(), 10, -2, 9, chunkBox);
/* 324 */     addBlock(world, blockState5, 8, -2, 9, chunkBox);
/* 325 */     addBlock(world, blockState5, 8, -2, 10, chunkBox);
/* 326 */     addBlock(world, (BlockState)((BlockState)((BlockState)((BlockState)Blocks.REDSTONE_WIRE.getDefaultState().with((Property)RedstoneWireBlock.WIRE_CONNECTION_NORTH, (Comparable)WireConnection.SIDE)).with((Property)RedstoneWireBlock.WIRE_CONNECTION_SOUTH, (Comparable)WireConnection.SIDE)).with((Property)RedstoneWireBlock.WIRE_CONNECTION_EAST, (Comparable)WireConnection.SIDE)).with((Property)RedstoneWireBlock.WIRE_CONNECTION_WEST, (Comparable)WireConnection.SIDE), 10, -1, 9, chunkBox);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 339 */     addBlock(world, (BlockState)Blocks.STICKY_PISTON.getDefaultState().with((Property)PistonBlock.FACING, (Comparable)Direction.UP), 9, -2, 8, chunkBox);
/* 340 */     addBlock(world, (BlockState)Blocks.STICKY_PISTON.getDefaultState().with((Property)PistonBlock.FACING, (Comparable)Direction.WEST), 10, -2, 8, chunkBox);
/* 341 */     addBlock(world, (BlockState)Blocks.STICKY_PISTON.getDefaultState().with((Property)PistonBlock.FACING, (Comparable)Direction.WEST), 10, -1, 8, chunkBox);
/* 342 */     addBlock(world, (BlockState)Blocks.REPEATER.getDefaultState().with((Property)RepeaterBlock.FACING, (Comparable)Direction.NORTH), 10, -2, 10, chunkBox);
/* 343 */     if (!this.placedHiddenChest) {
/* 344 */       this.placedHiddenChest = addChest(world, chunkBox, random, 9, -3, 10, LootTables.JUNGLE_TEMPLE_CHEST);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class CobblestoneRandomizer
/*     */     extends StructurePiece.BlockRandomizer
/*     */   {
/*     */     public void setBlock(Random random, int x, int y, int z, boolean placeBlock) {
/* 352 */       if (random.nextFloat() < 0.4F) {
/* 353 */         this.block = Blocks.COBBLESTONE.getDefaultState();
/*     */       } else {
/* 355 */         this.block = Blocks.MOSSY_COBBLESTONE.getDefaultState();
/*     */       } 
/* 357 */     } } private static final CobblestoneRandomizer COBBLESTONE_RANDOMIZER = new CobblestoneRandomizer();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\JungleTempleGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */