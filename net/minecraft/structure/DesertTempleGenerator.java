/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.StairsBlock;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockRotation;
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
/*     */ public class DesertTempleGenerator
/*     */   extends ShiftableStructurePiece {
/*     */   public static final int WIDTH = 21;
/*     */   public static final int DEPTH = 21;
/*     */   
/*     */   public DesertTempleGenerator(Random random, int x, int z) {
/*  28 */     super(StructurePieceType.DESERT_TEMPLE, x, 64, z, 21, 15, 21, getRandomHorizontalDirection(random)); this.hasPlacedChest = new boolean[4]; this.potentialSuspiciousSandPositions = new ArrayList<>(); this.basementMarkerPos = BlockPos.ORIGIN;
/*     */   }
/*     */   private final boolean[] hasPlacedChest; private final List<BlockPos> potentialSuspiciousSandPositions; private BlockPos basementMarkerPos;
/*     */   public DesertTempleGenerator(NbtCompound nbt) {
/*  32 */     super(StructurePieceType.DESERT_TEMPLE, nbt); this.hasPlacedChest = new boolean[4]; this.potentialSuspiciousSandPositions = new ArrayList<>(); this.basementMarkerPos = BlockPos.ORIGIN;
/*  33 */     this.hasPlacedChest[0] = nbt.getBoolean("hasPlacedChest0", false);
/*  34 */     this.hasPlacedChest[1] = nbt.getBoolean("hasPlacedChest1", false);
/*  35 */     this.hasPlacedChest[2] = nbt.getBoolean("hasPlacedChest2", false);
/*  36 */     this.hasPlacedChest[3] = nbt.getBoolean("hasPlacedChest3", false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeNbt(StructureContext context, NbtCompound nbt) {
/*  41 */     super.writeNbt(context, nbt);
/*  42 */     nbt.putBoolean("hasPlacedChest0", this.hasPlacedChest[0]);
/*  43 */     nbt.putBoolean("hasPlacedChest1", this.hasPlacedChest[1]);
/*  44 */     nbt.putBoolean("hasPlacedChest2", this.hasPlacedChest[2]);
/*  45 */     nbt.putBoolean("hasPlacedChest3", this.hasPlacedChest[3]);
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
/*  58 */     if (!adjustToMinHeight((WorldAccess)world, -random.nextInt(3)))
/*  59 */       return;  fillWithOutline(world, chunkBox, 0, -4, 0, this.width - 1, 0, this.depth - 1, Blocks.SANDSTONE.getDefaultState(), Blocks.SANDSTONE.getDefaultState(), false);
/*     */     
/*     */     int i;
/*     */     
/*  63 */     for (i = 1; i <= 9; i++) {
/*  64 */       fillWithOutline(world, chunkBox, i, i, i, this.width - 1 - i, i, this.depth - 1 - i, Blocks.SANDSTONE.getDefaultState(), Blocks.SANDSTONE.getDefaultState(), false);
/*     */ 
/*     */       
/*  67 */       fillWithOutline(world, chunkBox, i + 1, i, i + 1, this.width - 2 - i, i, this.depth - 2 - i, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  72 */     for (i = 0; i < this.width; i++) {
/*  73 */       for (int j = 0; j < this.depth; j++) {
/*  74 */         int k = -5;
/*  75 */         fillDownwards(world, Blocks.SANDSTONE.getDefaultState(), i, -5, j, chunkBox);
/*     */       } 
/*     */     } 
/*     */     
/*  79 */     BlockState blockState = (BlockState)Blocks.SANDSTONE_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)Direction.NORTH);
/*  80 */     BlockState blockState2 = (BlockState)Blocks.SANDSTONE_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)Direction.SOUTH);
/*  81 */     BlockState blockState3 = (BlockState)Blocks.SANDSTONE_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)Direction.EAST);
/*  82 */     BlockState blockState4 = (BlockState)Blocks.SANDSTONE_STAIRS.getDefaultState().with((Property)StairsBlock.FACING, (Comparable)Direction.WEST);
/*  83 */     fillWithOutline(world, chunkBox, 0, 0, 0, 4, 9, 4, Blocks.SANDSTONE.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  84 */     fillWithOutline(world, chunkBox, 1, 10, 1, 3, 10, 3, Blocks.SANDSTONE.getDefaultState(), Blocks.SANDSTONE.getDefaultState(), false);
/*  85 */     addBlock(world, blockState, 2, 10, 0, chunkBox);
/*  86 */     addBlock(world, blockState2, 2, 10, 4, chunkBox);
/*  87 */     addBlock(world, blockState3, 0, 10, 2, chunkBox);
/*  88 */     addBlock(world, blockState4, 4, 10, 2, chunkBox);
/*  89 */     fillWithOutline(world, chunkBox, this.width - 5, 0, 0, this.width - 1, 9, 4, Blocks.SANDSTONE.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  90 */     fillWithOutline(world, chunkBox, this.width - 4, 10, 1, this.width - 2, 10, 3, Blocks.SANDSTONE.getDefaultState(), Blocks.SANDSTONE.getDefaultState(), false);
/*     */ 
/*     */     
/*  93 */     addBlock(world, blockState, this.width - 3, 10, 0, chunkBox);
/*  94 */     addBlock(world, blockState2, this.width - 3, 10, 4, chunkBox);
/*  95 */     addBlock(world, blockState3, this.width - 5, 10, 2, chunkBox);
/*  96 */     addBlock(world, blockState4, this.width - 1, 10, 2, chunkBox);
/*  97 */     fillWithOutline(world, chunkBox, 8, 0, 0, 12, 4, 4, Blocks.SANDSTONE.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  98 */     fillWithOutline(world, chunkBox, 9, 1, 0, 11, 3, 4, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*  99 */     addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), 9, 1, 1, chunkBox);
/* 100 */     addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), 9, 2, 1, chunkBox);
/* 101 */     addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), 9, 3, 1, chunkBox);
/* 102 */     addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), 10, 3, 1, chunkBox);
/* 103 */     addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), 11, 3, 1, chunkBox);
/* 104 */     addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), 11, 2, 1, chunkBox);
/* 105 */     addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), 11, 1, 1, chunkBox);
/* 106 */     fillWithOutline(world, chunkBox, 4, 1, 1, 8, 3, 3, Blocks.SANDSTONE.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/* 107 */     fillWithOutline(world, chunkBox, 4, 1, 2, 8, 2, 2, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/* 108 */     fillWithOutline(world, chunkBox, 12, 1, 1, 16, 3, 3, Blocks.SANDSTONE.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/* 109 */     fillWithOutline(world, chunkBox, 12, 1, 2, 16, 2, 2, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/* 110 */     fillWithOutline(world, chunkBox, 5, 4, 5, this.width - 6, 4, this.depth - 6, Blocks.SANDSTONE.getDefaultState(), Blocks.SANDSTONE.getDefaultState(), false);
/*     */ 
/*     */     
/* 113 */     fillWithOutline(world, chunkBox, 9, 4, 9, 11, 4, 11, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/* 114 */     fillWithOutline(world, chunkBox, 8, 1, 8, 8, 3, 8, Blocks.CUT_SANDSTONE.getDefaultState(), Blocks.CUT_SANDSTONE.getDefaultState(), false);
/* 115 */     fillWithOutline(world, chunkBox, 12, 1, 8, 12, 3, 8, Blocks.CUT_SANDSTONE.getDefaultState(), Blocks.CUT_SANDSTONE.getDefaultState(), false);
/* 116 */     fillWithOutline(world, chunkBox, 8, 1, 12, 8, 3, 12, Blocks.CUT_SANDSTONE.getDefaultState(), Blocks.CUT_SANDSTONE.getDefaultState(), false);
/* 117 */     fillWithOutline(world, chunkBox, 12, 1, 12, 12, 3, 12, Blocks.CUT_SANDSTONE.getDefaultState(), Blocks.CUT_SANDSTONE.getDefaultState(), false);
/* 118 */     fillWithOutline(world, chunkBox, 1, 1, 5, 4, 4, 11, Blocks.SANDSTONE.getDefaultState(), Blocks.SANDSTONE.getDefaultState(), false);
/* 119 */     fillWithOutline(world, chunkBox, this.width - 5, 1, 5, this.width - 2, 4, 11, Blocks.SANDSTONE.getDefaultState(), Blocks.SANDSTONE.getDefaultState(), false);
/*     */ 
/*     */     
/* 122 */     fillWithOutline(world, chunkBox, 6, 7, 9, 6, 7, 11, Blocks.SANDSTONE.getDefaultState(), Blocks.SANDSTONE.getDefaultState(), false);
/* 123 */     fillWithOutline(world, chunkBox, this.width - 7, 7, 9, this.width - 7, 7, 11, Blocks.SANDSTONE.getDefaultState(), Blocks.SANDSTONE.getDefaultState(), false);
/*     */ 
/*     */     
/* 126 */     fillWithOutline(world, chunkBox, 5, 5, 9, 5, 7, 11, Blocks.CUT_SANDSTONE.getDefaultState(), Blocks.CUT_SANDSTONE.getDefaultState(), false);
/* 127 */     fillWithOutline(world, chunkBox, this.width - 6, 5, 9, this.width - 6, 7, 11, Blocks.CUT_SANDSTONE.getDefaultState(), Blocks.CUT_SANDSTONE.getDefaultState(), false);
/*     */ 
/*     */     
/* 130 */     addBlock(world, Blocks.AIR.getDefaultState(), 5, 5, 10, chunkBox);
/* 131 */     addBlock(world, Blocks.AIR.getDefaultState(), 5, 6, 10, chunkBox);
/* 132 */     addBlock(world, Blocks.AIR.getDefaultState(), 6, 6, 10, chunkBox);
/* 133 */     addBlock(world, Blocks.AIR.getDefaultState(), this.width - 6, 5, 10, chunkBox);
/* 134 */     addBlock(world, Blocks.AIR.getDefaultState(), this.width - 6, 6, 10, chunkBox);
/* 135 */     addBlock(world, Blocks.AIR.getDefaultState(), this.width - 7, 6, 10, chunkBox);
/* 136 */     fillWithOutline(world, chunkBox, 2, 4, 4, 2, 6, 4, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/* 137 */     fillWithOutline(world, chunkBox, this.width - 3, 4, 4, this.width - 3, 6, 4, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/* 138 */     addBlock(world, blockState, 2, 4, 5, chunkBox);
/* 139 */     addBlock(world, blockState, 2, 3, 4, chunkBox);
/* 140 */     addBlock(world, blockState, this.width - 3, 4, 5, chunkBox);
/* 141 */     addBlock(world, blockState, this.width - 3, 3, 4, chunkBox);
/* 142 */     fillWithOutline(world, chunkBox, 1, 1, 3, 2, 2, 3, Blocks.SANDSTONE.getDefaultState(), Blocks.SANDSTONE.getDefaultState(), false);
/* 143 */     fillWithOutline(world, chunkBox, this.width - 3, 1, 3, this.width - 2, 2, 3, Blocks.SANDSTONE.getDefaultState(), Blocks.SANDSTONE.getDefaultState(), false);
/*     */ 
/*     */     
/* 146 */     addBlock(world, Blocks.SANDSTONE.getDefaultState(), 1, 1, 2, chunkBox);
/* 147 */     addBlock(world, Blocks.SANDSTONE.getDefaultState(), this.width - 2, 1, 2, chunkBox);
/* 148 */     addBlock(world, Blocks.SANDSTONE_SLAB.getDefaultState(), 1, 2, 2, chunkBox);
/* 149 */     addBlock(world, Blocks.SANDSTONE_SLAB.getDefaultState(), this.width - 2, 2, 2, chunkBox);
/* 150 */     addBlock(world, blockState4, 2, 1, 2, chunkBox);
/* 151 */     addBlock(world, blockState3, this.width - 3, 1, 2, chunkBox);
/* 152 */     fillWithOutline(world, chunkBox, 4, 3, 5, 4, 3, 17, Blocks.SANDSTONE.getDefaultState(), Blocks.SANDSTONE.getDefaultState(), false);
/* 153 */     fillWithOutline(world, chunkBox, this.width - 5, 3, 5, this.width - 5, 3, 17, Blocks.SANDSTONE.getDefaultState(), Blocks.SANDSTONE.getDefaultState(), false);
/*     */ 
/*     */     
/* 156 */     fillWithOutline(world, chunkBox, 3, 1, 5, 4, 2, 16, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/* 157 */     fillWithOutline(world, chunkBox, this.width - 6, 1, 5, this.width - 5, 2, 16, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/*     */     int l;
/* 159 */     for (l = 5; l <= 17; l += 2) {
/* 160 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), 4, 1, l, chunkBox);
/* 161 */       addBlock(world, Blocks.CHISELED_SANDSTONE.getDefaultState(), 4, 2, l, chunkBox);
/* 162 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), this.width - 5, 1, l, chunkBox);
/* 163 */       addBlock(world, Blocks.CHISELED_SANDSTONE.getDefaultState(), this.width - 5, 2, l, chunkBox);
/*     */     } 
/*     */     
/* 166 */     addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), 10, 0, 7, chunkBox);
/* 167 */     addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), 10, 0, 8, chunkBox);
/* 168 */     addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), 9, 0, 9, chunkBox);
/* 169 */     addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), 11, 0, 9, chunkBox);
/* 170 */     addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), 8, 0, 10, chunkBox);
/* 171 */     addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), 12, 0, 10, chunkBox);
/* 172 */     addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), 7, 0, 10, chunkBox);
/* 173 */     addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), 13, 0, 10, chunkBox);
/* 174 */     addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), 9, 0, 11, chunkBox);
/* 175 */     addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), 11, 0, 11, chunkBox);
/* 176 */     addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), 10, 0, 12, chunkBox);
/* 177 */     addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), 10, 0, 13, chunkBox);
/* 178 */     addBlock(world, Blocks.BLUE_TERRACOTTA.getDefaultState(), 10, 0, 10, chunkBox);
/*     */     
/* 180 */     for (l = 0; l <= this.width - 1; l += this.width - 1) {
/* 181 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l, 2, 1, chunkBox);
/* 182 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l, 2, 2, chunkBox);
/* 183 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l, 2, 3, chunkBox);
/* 184 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l, 3, 1, chunkBox);
/* 185 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l, 3, 2, chunkBox);
/* 186 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l, 3, 3, chunkBox);
/* 187 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l, 4, 1, chunkBox);
/* 188 */       addBlock(world, Blocks.CHISELED_SANDSTONE.getDefaultState(), l, 4, 2, chunkBox);
/* 189 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l, 4, 3, chunkBox);
/* 190 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l, 5, 1, chunkBox);
/* 191 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l, 5, 2, chunkBox);
/* 192 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l, 5, 3, chunkBox);
/* 193 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l, 6, 1, chunkBox);
/* 194 */       addBlock(world, Blocks.CHISELED_SANDSTONE.getDefaultState(), l, 6, 2, chunkBox);
/* 195 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l, 6, 3, chunkBox);
/* 196 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l, 7, 1, chunkBox);
/* 197 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l, 7, 2, chunkBox);
/* 198 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l, 7, 3, chunkBox);
/* 199 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l, 8, 1, chunkBox);
/* 200 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l, 8, 2, chunkBox);
/* 201 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l, 8, 3, chunkBox);
/*     */     } 
/*     */     
/* 204 */     for (l = 2; l <= this.width - 3; l += this.width - 3 - 2) {
/* 205 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l - 1, 2, 0, chunkBox);
/* 206 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l, 2, 0, chunkBox);
/* 207 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l + 1, 2, 0, chunkBox);
/* 208 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l - 1, 3, 0, chunkBox);
/* 209 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l, 3, 0, chunkBox);
/* 210 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l + 1, 3, 0, chunkBox);
/* 211 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l - 1, 4, 0, chunkBox);
/* 212 */       addBlock(world, Blocks.CHISELED_SANDSTONE.getDefaultState(), l, 4, 0, chunkBox);
/* 213 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l + 1, 4, 0, chunkBox);
/* 214 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l - 1, 5, 0, chunkBox);
/* 215 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l, 5, 0, chunkBox);
/* 216 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l + 1, 5, 0, chunkBox);
/* 217 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l - 1, 6, 0, chunkBox);
/* 218 */       addBlock(world, Blocks.CHISELED_SANDSTONE.getDefaultState(), l, 6, 0, chunkBox);
/* 219 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l + 1, 6, 0, chunkBox);
/* 220 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l - 1, 7, 0, chunkBox);
/* 221 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l, 7, 0, chunkBox);
/* 222 */       addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), l + 1, 7, 0, chunkBox);
/* 223 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l - 1, 8, 0, chunkBox);
/* 224 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l, 8, 0, chunkBox);
/* 225 */       addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), l + 1, 8, 0, chunkBox);
/*     */     } 
/*     */     
/* 228 */     fillWithOutline(world, chunkBox, 8, 4, 0, 12, 6, 0, Blocks.CUT_SANDSTONE.getDefaultState(), Blocks.CUT_SANDSTONE.getDefaultState(), false);
/* 229 */     addBlock(world, Blocks.AIR.getDefaultState(), 8, 6, 0, chunkBox);
/* 230 */     addBlock(world, Blocks.AIR.getDefaultState(), 12, 6, 0, chunkBox);
/* 231 */     addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), 9, 5, 0, chunkBox);
/* 232 */     addBlock(world, Blocks.CHISELED_SANDSTONE.getDefaultState(), 10, 5, 0, chunkBox);
/* 233 */     addBlock(world, Blocks.ORANGE_TERRACOTTA.getDefaultState(), 11, 5, 0, chunkBox);
/* 234 */     fillWithOutline(world, chunkBox, 8, -14, 8, 12, -11, 12, Blocks.CUT_SANDSTONE.getDefaultState(), Blocks.CUT_SANDSTONE.getDefaultState(), false);
/* 235 */     fillWithOutline(world, chunkBox, 8, -10, 8, 12, -10, 12, Blocks.CHISELED_SANDSTONE.getDefaultState(), Blocks.CHISELED_SANDSTONE.getDefaultState(), false);
/*     */ 
/*     */     
/* 238 */     fillWithOutline(world, chunkBox, 8, -9, 8, 12, -9, 12, Blocks.CUT_SANDSTONE.getDefaultState(), Blocks.CUT_SANDSTONE.getDefaultState(), false);
/* 239 */     fillWithOutline(world, chunkBox, 8, -8, 8, 12, -1, 12, Blocks.SANDSTONE.getDefaultState(), Blocks.SANDSTONE.getDefaultState(), false);
/* 240 */     fillWithOutline(world, chunkBox, 9, -11, 9, 11, -1, 11, Blocks.AIR.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/* 241 */     addBlock(world, Blocks.STONE_PRESSURE_PLATE.getDefaultState(), 10, -11, 10, chunkBox);
/* 242 */     fillWithOutline(world, chunkBox, 9, -13, 9, 11, -13, 11, Blocks.TNT.getDefaultState(), Blocks.AIR.getDefaultState(), false);
/* 243 */     addBlock(world, Blocks.AIR.getDefaultState(), 8, -11, 10, chunkBox);
/* 244 */     addBlock(world, Blocks.AIR.getDefaultState(), 8, -10, 10, chunkBox);
/* 245 */     addBlock(world, Blocks.CHISELED_SANDSTONE.getDefaultState(), 7, -10, 10, chunkBox);
/* 246 */     addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), 7, -11, 10, chunkBox);
/* 247 */     addBlock(world, Blocks.AIR.getDefaultState(), 12, -11, 10, chunkBox);
/* 248 */     addBlock(world, Blocks.AIR.getDefaultState(), 12, -10, 10, chunkBox);
/* 249 */     addBlock(world, Blocks.CHISELED_SANDSTONE.getDefaultState(), 13, -10, 10, chunkBox);
/* 250 */     addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), 13, -11, 10, chunkBox);
/* 251 */     addBlock(world, Blocks.AIR.getDefaultState(), 10, -11, 8, chunkBox);
/* 252 */     addBlock(world, Blocks.AIR.getDefaultState(), 10, -10, 8, chunkBox);
/* 253 */     addBlock(world, Blocks.CHISELED_SANDSTONE.getDefaultState(), 10, -10, 7, chunkBox);
/* 254 */     addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), 10, -11, 7, chunkBox);
/* 255 */     addBlock(world, Blocks.AIR.getDefaultState(), 10, -11, 12, chunkBox);
/* 256 */     addBlock(world, Blocks.AIR.getDefaultState(), 10, -10, 12, chunkBox);
/* 257 */     addBlock(world, Blocks.CHISELED_SANDSTONE.getDefaultState(), 10, -10, 13, chunkBox);
/* 258 */     addBlock(world, Blocks.CUT_SANDSTONE.getDefaultState(), 10, -11, 13, chunkBox);
/*     */     
/* 260 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 261 */       if (!this.hasPlacedChest[direction.getHorizontalQuarterTurns()]) {
/* 262 */         int m = direction.getOffsetX() * 2;
/* 263 */         int n = direction.getOffsetZ() * 2;
/* 264 */         this.hasPlacedChest[direction.getHorizontalQuarterTurns()] = addChest(world, chunkBox, random, 10 + m, -11, 10 + n, LootTables.DESERT_PYRAMID_CHEST);
/*     */       } 
/*     */     } 
/*     */     
/* 268 */     generateBasement(world, chunkBox);
/*     */   }
/*     */ 
/*     */   
/*     */   private void generateBasement(StructureWorldAccess world, BlockBox chunkBox) {
/* 273 */     BlockPos blockPos = new BlockPos(16, -4, 13);
/* 274 */     generateBasementStairs(blockPos, world, chunkBox);
/* 275 */     generateSuspiciousSandRoom(blockPos, world, chunkBox);
/*     */   }
/*     */   
/*     */   private void generateBasementStairs(BlockPos pos, StructureWorldAccess world, BlockBox chunkBox) {
/* 279 */     int i = pos.getX();
/* 280 */     int j = pos.getY();
/* 281 */     int k = pos.getZ();
/* 282 */     BlockState blockState = Blocks.SANDSTONE_STAIRS.getDefaultState();
/* 283 */     addBlock(world, blockState.rotate(BlockRotation.COUNTERCLOCKWISE_90), 13, -1, 17, chunkBox);
/* 284 */     addBlock(world, blockState.rotate(BlockRotation.COUNTERCLOCKWISE_90), 14, -2, 17, chunkBox);
/* 285 */     addBlock(world, blockState.rotate(BlockRotation.COUNTERCLOCKWISE_90), 15, -3, 17, chunkBox);
/* 286 */     BlockState blockState2 = Blocks.SAND.getDefaultState();
/* 287 */     BlockState blockState3 = Blocks.SANDSTONE.getDefaultState();
/* 288 */     boolean bl = world.getRandom().nextBoolean();
/* 289 */     addBlock(world, blockState2, i - 4, j + 4, k + 4, chunkBox);
/* 290 */     addBlock(world, blockState2, i - 3, j + 4, k + 4, chunkBox);
/* 291 */     addBlock(world, blockState2, i - 2, j + 4, k + 4, chunkBox);
/* 292 */     addBlock(world, blockState2, i - 1, j + 4, k + 4, chunkBox);
/* 293 */     addBlock(world, blockState2, i, j + 4, k + 4, chunkBox);
/* 294 */     addBlock(world, blockState2, i - 2, j + 3, k + 4, chunkBox);
/* 295 */     addBlock(world, bl ? blockState2 : blockState3, i - 1, j + 3, k + 4, chunkBox);
/* 296 */     addBlock(world, !bl ? blockState2 : blockState3, i, j + 3, k + 4, chunkBox);
/* 297 */     addBlock(world, blockState2, i - 1, j + 2, k + 4, chunkBox);
/* 298 */     addBlock(world, blockState3, i, j + 2, k + 4, chunkBox);
/* 299 */     addBlock(world, blockState2, i, j + 1, k + 4, chunkBox);
/*     */   }
/*     */   
/*     */   private void generateSuspiciousSandRoom(BlockPos pos, StructureWorldAccess world, BlockBox chunkBox) {
/* 303 */     int i = pos.getX();
/* 304 */     int j = pos.getY();
/* 305 */     int k = pos.getZ();
/* 306 */     BlockState blockState = Blocks.CUT_SANDSTONE.getDefaultState();
/* 307 */     BlockState blockState2 = Blocks.CHISELED_SANDSTONE.getDefaultState();
/* 308 */     fillWithOutline(world, chunkBox, i - 3, j + 1, k - 3, i - 3, j + 1, k + 2, blockState, blockState, true);
/* 309 */     fillWithOutline(world, chunkBox, i + 3, j + 1, k - 3, i + 3, j + 1, k + 2, blockState, blockState, true);
/* 310 */     fillWithOutline(world, chunkBox, i - 3, j + 1, k - 3, i + 3, j + 1, k - 2, blockState, blockState, true);
/* 311 */     fillWithOutline(world, chunkBox, i - 3, j + 1, k + 3, i + 3, j + 1, k + 3, blockState, blockState, true);
/* 312 */     fillWithOutline(world, chunkBox, i - 3, j + 2, k - 3, i - 3, j + 2, k + 2, blockState2, blockState2, true);
/* 313 */     fillWithOutline(world, chunkBox, i + 3, j + 2, k - 3, i + 3, j + 2, k + 2, blockState2, blockState2, true);
/* 314 */     fillWithOutline(world, chunkBox, i - 3, j + 2, k - 3, i + 3, j + 2, k - 2, blockState2, blockState2, true);
/* 315 */     fillWithOutline(world, chunkBox, i - 3, j + 2, k + 3, i + 3, j + 2, k + 3, blockState2, blockState2, true);
/* 316 */     fillWithOutline(world, chunkBox, i - 3, -1, k - 3, i - 3, -1, k + 2, blockState, blockState, true);
/* 317 */     fillWithOutline(world, chunkBox, i + 3, -1, k - 3, i + 3, -1, k + 2, blockState, blockState, true);
/* 318 */     fillWithOutline(world, chunkBox, i - 3, -1, k - 3, i + 3, -1, k - 2, blockState, blockState, true);
/* 319 */     fillWithOutline(world, chunkBox, i - 3, -1, k + 3, i + 3, -1, k + 3, blockState, blockState, true);
/* 320 */     addPotentialSuspiciousSandArea(i - 2, j + 1, k - 2, i + 2, j + 3, k + 2);
/* 321 */     generateBasementRoof(world, chunkBox, i - 2, j + 4, k - 2, i + 2, k + 2);
/* 322 */     BlockState blockState3 = Blocks.ORANGE_TERRACOTTA.getDefaultState();
/* 323 */     BlockState blockState4 = Blocks.BLUE_TERRACOTTA.getDefaultState();
/* 324 */     addBlock(world, blockState4, i, j, k, chunkBox);
/* 325 */     addBlock(world, blockState3, i + 1, j, k - 1, chunkBox);
/* 326 */     addBlock(world, blockState3, i + 1, j, k + 1, chunkBox);
/* 327 */     addBlock(world, blockState3, i - 1, j, k - 1, chunkBox);
/* 328 */     addBlock(world, blockState3, i - 1, j, k + 1, chunkBox);
/* 329 */     addBlock(world, blockState3, i + 2, j, k, chunkBox);
/* 330 */     addBlock(world, blockState3, i - 2, j, k, chunkBox);
/* 331 */     addBlock(world, blockState3, i, j, k + 2, chunkBox);
/* 332 */     addBlock(world, blockState3, i, j, k - 2, chunkBox);
/* 333 */     addBlock(world, blockState3, i + 3, j, k, chunkBox);
/* 334 */     addPotentialSuspiciousSandPosition(i + 3, j + 1, k);
/* 335 */     addPotentialSuspiciousSandPosition(i + 3, j + 2, k);
/* 336 */     addBlock(world, blockState, i + 4, j + 1, k, chunkBox);
/* 337 */     addBlock(world, blockState2, i + 4, j + 2, k, chunkBox);
/* 338 */     addBlock(world, blockState3, i - 3, j, k, chunkBox);
/* 339 */     addPotentialSuspiciousSandPosition(i - 3, j + 1, k);
/* 340 */     addPotentialSuspiciousSandPosition(i - 3, j + 2, k);
/* 341 */     addBlock(world, blockState, i - 4, j + 1, k, chunkBox);
/* 342 */     addBlock(world, blockState2, i - 4, j + 2, k, chunkBox);
/* 343 */     addBlock(world, blockState3, i, j, k + 3, chunkBox);
/* 344 */     addPotentialSuspiciousSandPosition(i, j + 1, k + 3);
/* 345 */     addPotentialSuspiciousSandPosition(i, j + 2, k + 3);
/* 346 */     addBlock(world, blockState3, i, j, k - 3, chunkBox);
/* 347 */     addPotentialSuspiciousSandPosition(i, j + 1, k - 3);
/* 348 */     addPotentialSuspiciousSandPosition(i, j + 2, k - 3);
/* 349 */     addBlock(world, blockState, i, j + 1, k - 4, chunkBox);
/* 350 */     addBlock(world, blockState2, i, -2, k - 4, chunkBox);
/*     */   }
/*     */   
/*     */   private void addPotentialSuspiciousSandPosition(int x, int y, int z) {
/* 354 */     BlockPos.Mutable mutable = offsetPos(x, y, z);
/* 355 */     this.potentialSuspiciousSandPositions.add(mutable);
/*     */   }
/*     */   
/*     */   private void addPotentialSuspiciousSandArea(int startX, int startY, int startZ, int endX, int endY, int endZ) {
/* 359 */     for (int i = startY; i <= endY; i++) {
/* 360 */       for (int j = startX; j <= endX; j++) {
/* 361 */         for (int k = startZ; k <= endZ; k++) {
/* 362 */           addPotentialSuspiciousSandPosition(j, i, k);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void addSandOrSandstone(StructureWorldAccess world, int x, int y, int z, BlockBox chunkBox) {
/* 369 */     if (world.getRandom().nextFloat() < 0.33F) {
/* 370 */       BlockState blockState = Blocks.SANDSTONE.getDefaultState();
/* 371 */       addBlock(world, blockState, x, y, z, chunkBox);
/*     */     } else {
/* 373 */       BlockState blockState = Blocks.SAND.getDefaultState();
/* 374 */       addBlock(world, blockState, x, y, z, chunkBox);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void generateBasementRoof(StructureWorldAccess world, BlockBox chunkBox, int startX, int y, int startZ, int endX, int endZ) {
/* 379 */     for (int i = startX; i <= endX; i++) {
/* 380 */       for (int m = startZ; m <= endZ; m++) {
/* 381 */         addSandOrSandstone(world, i, y, m, chunkBox);
/*     */       }
/*     */     } 
/*     */     
/* 385 */     Random random = Random.create(world.getSeed()).nextSplitter().split((BlockPos)offsetPos(startX, y, startZ));
/* 386 */     int j = random.nextBetween(startX, endX);
/* 387 */     int k = random.nextBetween(startZ, endZ);
/* 388 */     this.basementMarkerPos = new BlockPos(applyXTransform(j, k), applyYTransform(y), applyZTransform(j, k));
/*     */   }
/*     */   
/*     */   public List<BlockPos> getPotentialSuspiciousSandPositions() {
/* 392 */     return this.potentialSuspiciousSandPositions;
/*     */   }
/*     */   
/*     */   public BlockPos getBasementMarkerPos() {
/* 396 */     return this.basementMarkerPos;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\DesertTempleGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */