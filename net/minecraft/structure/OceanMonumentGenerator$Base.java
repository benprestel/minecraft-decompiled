/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectListIterator;
/*     */ import java.util.List;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Base
/*     */   extends OceanMonumentGenerator.Piece
/*     */ {
/*     */   private static final int SIZE_X = 58;
/*     */   private static final int SIZE_Y = 22;
/*     */   private static final int SIZE_Z = 58;
/*     */   public static final int BIOME_CHECK_RADIUS = 29;
/*     */   private static final int field_31605 = 61;
/*     */   private OceanMonumentGenerator.PieceSetting entryPieceSetting;
/*     */   private OceanMonumentGenerator.PieceSetting coreRoomPieceSetting;
/*     */   private final List<OceanMonumentGenerator.Piece> children;
/*     */   
/*     */   public Base(Random random, int x, int z, Direction orientation) {
/*  40 */     super(StructurePieceType.OCEAN_MONUMENT_BASE, orientation, 0, createBox(x, 39, z, orientation, 58, 23, 58)); this.children = Lists.newArrayList();
/*  41 */     setOrientation(orientation);
/*  42 */     List<OceanMonumentGenerator.PieceSetting> list = setupPieces(random);
/*  43 */     this.entryPieceSetting.used = true;
/*  44 */     this.children.add(new OceanMonumentGenerator.Entry(orientation, this.entryPieceSetting));
/*  45 */     this.children.add(new OceanMonumentGenerator.CoreRoom(orientation, this.coreRoomPieceSetting));
/*  46 */     List<OceanMonumentGenerator.PieceFactory> list2 = Lists.newArrayList();
/*  47 */     list2.add(new OceanMonumentGenerator.DoubleXYRoomFactory());
/*  48 */     list2.add(new OceanMonumentGenerator.DoubleYZRoomFactory());
/*  49 */     list2.add(new OceanMonumentGenerator.DoubleZRoomFactory());
/*  50 */     list2.add(new OceanMonumentGenerator.DoubleXRoomFactory());
/*  51 */     list2.add(new OceanMonumentGenerator.DoubleYRoomFactory());
/*  52 */     list2.add(new OceanMonumentGenerator.SimpleRoomTopFactory());
/*  53 */     list2.add(new OceanMonumentGenerator.SimpleRoomFactory());
/*     */     
/*  55 */     for (OceanMonumentGenerator.PieceSetting pieceSetting : list) {
/*  56 */       if (!pieceSetting.used && !pieceSetting.isAboveLevelThree()) {
/*  57 */         for (OceanMonumentGenerator.PieceFactory pieceFactory : list2) {
/*  58 */           if (pieceFactory.canGenerate(pieceSetting)) {
/*  59 */             this.children.add(pieceFactory.generate(orientation, pieceSetting, random));
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  66 */     BlockPos.Mutable mutable = offsetPos(9, 0, 22);
/*     */     
/*  68 */     for (OceanMonumentGenerator.Piece piece : this.children) {
/*  69 */       piece.getBoundingBox().move((Vec3i)mutable);
/*     */     }
/*     */     
/*  72 */     BlockBox blockBox = BlockBox.create((Vec3i)offsetPos(1, 1, 1), (Vec3i)offsetPos(23, 8, 21));
/*  73 */     BlockBox blockBox2 = BlockBox.create((Vec3i)offsetPos(34, 1, 1), (Vec3i)offsetPos(56, 8, 21));
/*  74 */     BlockBox blockBox3 = BlockBox.create((Vec3i)offsetPos(22, 13, 22), (Vec3i)offsetPos(35, 17, 35));
/*  75 */     int i = random.nextInt();
/*  76 */     this.children.add(new OceanMonumentGenerator.WingRoom(orientation, blockBox, i++));
/*  77 */     this.children.add(new OceanMonumentGenerator.WingRoom(orientation, blockBox2, i++));
/*  78 */     this.children.add(new OceanMonumentGenerator.Penthouse(orientation, blockBox3));
/*     */   }
/*     */   
/*     */   public Base(NbtCompound nbt) {
/*  82 */     super(StructurePieceType.OCEAN_MONUMENT_BASE, nbt); this.children = Lists.newArrayList();
/*     */   }
/*     */   
/*     */   private List<OceanMonumentGenerator.PieceSetting> setupPieces(Random random) {
/*  86 */     OceanMonumentGenerator.PieceSetting[] pieceSettings = new OceanMonumentGenerator.PieceSetting[75];
/*     */     int i;
/*  88 */     for (i = 0; i < 5; i++) {
/*  89 */       for (int j = 0; j < 4; j++) {
/*  90 */         int k = 0;
/*  91 */         int l = getIndex(i, 0, j);
/*  92 */         pieceSettings[l] = new OceanMonumentGenerator.PieceSetting(l);
/*     */       } 
/*     */     } 
/*     */     
/*  96 */     for (i = 0; i < 5; i++) {
/*  97 */       for (int j = 0; j < 4; j++) {
/*  98 */         int k = 1;
/*  99 */         int l = getIndex(i, 1, j);
/* 100 */         pieceSettings[l] = new OceanMonumentGenerator.PieceSetting(l);
/*     */       } 
/*     */     } 
/*     */     
/* 104 */     for (i = 1; i < 4; i++) {
/* 105 */       for (int j = 0; j < 2; j++) {
/* 106 */         int k = 2;
/* 107 */         int l = getIndex(i, 2, j);
/* 108 */         pieceSettings[l] = new OceanMonumentGenerator.PieceSetting(l);
/*     */       } 
/*     */     } 
/*     */     
/* 112 */     this.entryPieceSetting = pieceSettings[TWO_ZERO_ZERO_INDEX];
/*     */     
/* 114 */     for (i = 0; i < 5; i++) {
/* 115 */       for (int j = 0; j < 5; j++) {
/* 116 */         for (int k = 0; k < 3; k++) {
/* 117 */           int l = getIndex(i, k, j);
/* 118 */           if (pieceSettings[l] != null) {
/* 119 */             for (Direction direction : Direction.values()) {
/* 120 */               int m = i + direction.getOffsetX();
/* 121 */               int n = k + direction.getOffsetY();
/* 122 */               int o = j + direction.getOffsetZ();
/* 123 */               if (m >= 0 && m < 5 && o >= 0 && o < 5 && n >= 0 && n < 3) {
/* 124 */                 int p = getIndex(m, n, o);
/* 125 */                 if (pieceSettings[p] != null) {
/* 126 */                   if (o == j) {
/* 127 */                     pieceSettings[l].setNeighbor(direction, pieceSettings[p]);
/*     */                   } else {
/* 129 */                     pieceSettings[l].setNeighbor(direction.getOpposite(), pieceSettings[p]);
/*     */                   } 
/*     */                 }
/*     */               } 
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 139 */     OceanMonumentGenerator.PieceSetting pieceSetting = new OceanMonumentGenerator.PieceSetting(1003);
/* 140 */     OceanMonumentGenerator.PieceSetting pieceSetting2 = new OceanMonumentGenerator.PieceSetting(1001);
/* 141 */     OceanMonumentGenerator.PieceSetting pieceSetting3 = new OceanMonumentGenerator.PieceSetting(1002);
/* 142 */     pieceSettings[TWO_TWO_ZERO_INDEX].setNeighbor(Direction.UP, pieceSetting);
/* 143 */     pieceSettings[ZERO_ONE_ZERO_INDEX].setNeighbor(Direction.SOUTH, pieceSetting2);
/* 144 */     pieceSettings[FOUR_ONE_ZERO_INDEX].setNeighbor(Direction.SOUTH, pieceSetting3);
/* 145 */     pieceSetting.used = true;
/* 146 */     pieceSetting2.used = true;
/* 147 */     pieceSetting3.used = true;
/* 148 */     this.entryPieceSetting.entrance = true;
/* 149 */     this.coreRoomPieceSetting = pieceSettings[getIndex(random.nextInt(4), 0, 2)];
/* 150 */     this.coreRoomPieceSetting.used = true;
/* 151 */     (this.coreRoomPieceSetting.neighbors[Direction.EAST.getIndex()]).used = true;
/* 152 */     (this.coreRoomPieceSetting.neighbors[Direction.NORTH.getIndex()]).used = true;
/* 153 */     ((this.coreRoomPieceSetting.neighbors[Direction.EAST.getIndex()]).neighbors[Direction.NORTH.getIndex()]).used = true;
/* 154 */     (this.coreRoomPieceSetting.neighbors[Direction.UP.getIndex()]).used = true;
/* 155 */     ((this.coreRoomPieceSetting.neighbors[Direction.EAST.getIndex()]).neighbors[Direction.UP.getIndex()]).used = true;
/* 156 */     ((this.coreRoomPieceSetting.neighbors[Direction.NORTH.getIndex()]).neighbors[Direction.UP.getIndex()]).used = true;
/* 157 */     (((this.coreRoomPieceSetting.neighbors[Direction.EAST.getIndex()]).neighbors[Direction.NORTH.getIndex()]).neighbors[Direction.UP.getIndex()]).used = true;
/* 158 */     ObjectArrayList<OceanMonumentGenerator.PieceSetting> objectArrayList = new ObjectArrayList();
/*     */     
/* 160 */     for (OceanMonumentGenerator.PieceSetting pieceSetting4 : pieceSettings) {
/* 161 */       if (pieceSetting4 != null) {
/* 162 */         pieceSetting4.checkNeighborStates();
/* 163 */         objectArrayList.add(pieceSetting4);
/*     */       } 
/*     */     } 
/*     */     
/* 167 */     pieceSetting.checkNeighborStates();
/* 168 */     Util.shuffle((List)objectArrayList, random);
/* 169 */     int q = 1;
/*     */     
/* 171 */     for (ObjectListIterator<OceanMonumentGenerator.PieceSetting> objectListIterator = objectArrayList.iterator(); objectListIterator.hasNext(); ) { OceanMonumentGenerator.PieceSetting pieceSetting5 = objectListIterator.next();
/* 172 */       int r = 0;
/* 173 */       int m = 0;
/*     */       
/* 175 */       while (r < 2 && m < 5) {
/* 176 */         m++;
/* 177 */         int n = random.nextInt(6);
/* 178 */         if (pieceSetting5.neighborPresences[n]) {
/* 179 */           int o = Direction.byIndex(n).getOpposite().getIndex();
/* 180 */           pieceSetting5.neighborPresences[n] = false;
/* 181 */           (pieceSetting5.neighbors[n]).neighborPresences[o] = false;
/* 182 */           if (pieceSetting5.hasEntranceConnection(q++) && pieceSetting5.neighbors[n].hasEntranceConnection(q++)) {
/* 183 */             r++; continue;
/*     */           } 
/* 185 */           pieceSetting5.neighborPresences[n] = true;
/* 186 */           (pieceSetting5.neighbors[n]).neighborPresences[o] = true;
/*     */         } 
/*     */       }  }
/*     */ 
/*     */ 
/*     */     
/* 192 */     objectArrayList.add(pieceSetting);
/* 193 */     objectArrayList.add(pieceSetting2);
/* 194 */     objectArrayList.add(pieceSetting3);
/* 195 */     return (List<OceanMonumentGenerator.PieceSetting>)objectArrayList;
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
/* 208 */     int i = Math.max(world.getSeaLevel(), 64) - this.boundingBox.getMinY();
/* 209 */     setAirAndWater(world, chunkBox, 0, 0, 0, 58, i, 58);
/* 210 */     generateWing(false, 0, world, random, chunkBox);
/* 211 */     generateWing(true, 33, world, random, chunkBox);
/* 212 */     generateEntranceArches(world, random, chunkBox);
/* 213 */     generateEntranceWall(world, random, chunkBox);
/* 214 */     generateRoof(world, random, chunkBox);
/* 215 */     generateLevelOne(world, random, chunkBox);
/* 216 */     generateLevelTwo(world, random, chunkBox);
/* 217 */     generateLevelThree(world, random, chunkBox);
/*     */     int j;
/* 219 */     for (j = 0; j < 7; j++) {
/* 220 */       for (int k = 0; k < 7; ) {
/*     */ 
/*     */         
/* 223 */         if (k == 0 && j == 3) {
/* 224 */           k = 6;
/*     */         }
/*     */         
/* 227 */         int l = j * 9;
/* 228 */         int m = k * 9;
/*     */         
/* 230 */         for (int n = 0; n < 4; n++) {
/* 231 */           for (int o = 0; o < 4; o++) {
/* 232 */             addBlock(world, PRISMARINE_BRICKS, l + n, 0, m + o, chunkBox);
/* 233 */             fillDownwards(world, PRISMARINE_BRICKS, l + n, -1, m + o, chunkBox);
/*     */           } 
/*     */         } 
/*     */         
/* 237 */         if (j == 0 || j == 6) {
/*     */ 
/*     */           
/* 240 */           k++; continue;
/*     */         } 
/*     */         k += 6;
/*     */       } 
/*     */     } 
/* 245 */     for (j = 0; j < 5; j++) {
/* 246 */       setAirAndWater(world, chunkBox, -1 - j, 0 + j * 2, -1 - j, -1 - j, 23, 58 + j);
/* 247 */       setAirAndWater(world, chunkBox, 58 + j, 0 + j * 2, -1 - j, 58 + j, 23, 58 + j);
/* 248 */       setAirAndWater(world, chunkBox, 0 - j, 0 + j * 2, -1 - j, 57 + j, 23, -1 - j);
/* 249 */       setAirAndWater(world, chunkBox, 0 - j, 0 + j * 2, 58 + j, 57 + j, 23, 58 + j);
/*     */     } 
/*     */     
/* 252 */     for (OceanMonumentGenerator.Piece piece : this.children) {
/* 253 */       if (piece.getBoundingBox().intersects(chunkBox)) {
/* 254 */         piece.generate(world, structureAccessor, chunkGenerator, random, chunkBox, chunkPos, pivot);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private void generateWing(boolean side, int start, StructureWorldAccess world, Random random, BlockBox box) {
/* 260 */     int i = 24;
/* 261 */     if (boxIntersects(box, start, 0, start + 23, 20)) {
/* 262 */       fillWithOutline(world, box, start + 0, 0, 0, start + 24, 0, 20, PRISMARINE, PRISMARINE, false);
/* 263 */       setAirAndWater(world, box, start + 0, 1, 0, start + 24, 10, 20);
/*     */       int j;
/* 265 */       for (j = 0; j < 4; j++) {
/* 266 */         fillWithOutline(world, box, start + j, j + 1, j, start + j, j + 1, 20, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 267 */         fillWithOutline(world, box, start + j + 7, j + 5, j + 7, start + j + 7, j + 5, 20, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 268 */         fillWithOutline(world, box, start + 17 - j, j + 5, j + 7, start + 17 - j, j + 5, 20, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 269 */         fillWithOutline(world, box, start + 24 - j, j + 1, j, start + 24 - j, j + 1, 20, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 270 */         fillWithOutline(world, box, start + j + 1, j + 1, j, start + 23 - j, j + 1, j, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 271 */         fillWithOutline(world, box, start + j + 8, j + 5, j + 7, start + 16 - j, j + 5, j + 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*     */       } 
/*     */       
/* 274 */       fillWithOutline(world, box, start + 4, 4, 4, start + 6, 4, 20, PRISMARINE, PRISMARINE, false);
/* 275 */       fillWithOutline(world, box, start + 7, 4, 4, start + 17, 4, 6, PRISMARINE, PRISMARINE, false);
/* 276 */       fillWithOutline(world, box, start + 18, 4, 4, start + 20, 4, 20, PRISMARINE, PRISMARINE, false);
/* 277 */       fillWithOutline(world, box, start + 11, 8, 11, start + 13, 8, 20, PRISMARINE, PRISMARINE, false);
/* 278 */       addBlock(world, ALSO_PRISMARINE_BRICKS, start + 12, 9, 12, box);
/* 279 */       addBlock(world, ALSO_PRISMARINE_BRICKS, start + 12, 9, 15, box);
/* 280 */       addBlock(world, ALSO_PRISMARINE_BRICKS, start + 12, 9, 18, box);
/* 281 */       j = start + (side ? 19 : 5);
/* 282 */       int k = start + (side ? 5 : 19);
/*     */       int l;
/* 284 */       for (l = 20; l >= 5; l -= 3) {
/* 285 */         addBlock(world, ALSO_PRISMARINE_BRICKS, j, 5, l, box);
/*     */       }
/*     */       
/* 288 */       for (l = 19; l >= 7; l -= 3) {
/* 289 */         addBlock(world, ALSO_PRISMARINE_BRICKS, k, 5, l, box);
/*     */       }
/*     */       
/* 292 */       for (l = 0; l < 4; l++) {
/* 293 */         int m = side ? (start + 24 - 17 - l * 3) : (start + 17 - l * 3);
/* 294 */         addBlock(world, ALSO_PRISMARINE_BRICKS, m, 5, 5, box);
/*     */       } 
/*     */       
/* 297 */       addBlock(world, ALSO_PRISMARINE_BRICKS, k, 5, 5, box);
/* 298 */       fillWithOutline(world, box, start + 11, 1, 12, start + 13, 7, 12, PRISMARINE, PRISMARINE, false);
/* 299 */       fillWithOutline(world, box, start + 12, 1, 11, start + 12, 7, 13, PRISMARINE, PRISMARINE, false);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void generateEntranceArches(StructureWorldAccess world, Random random, BlockBox box) {
/* 304 */     if (boxIntersects(box, 22, 5, 35, 17)) {
/* 305 */       setAirAndWater(world, box, 25, 0, 0, 32, 8, 20);
/*     */       
/* 307 */       for (int i = 0; i < 4; i++) {
/* 308 */         fillWithOutline(world, box, 24, 2, 5 + i * 4, 24, 4, 5 + i * 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 309 */         fillWithOutline(world, box, 22, 4, 5 + i * 4, 23, 4, 5 + i * 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 310 */         addBlock(world, PRISMARINE_BRICKS, 25, 5, 5 + i * 4, box);
/* 311 */         addBlock(world, PRISMARINE_BRICKS, 26, 6, 5 + i * 4, box);
/* 312 */         addBlock(world, SEA_LANTERN, 26, 5, 5 + i * 4, box);
/* 313 */         fillWithOutline(world, box, 33, 2, 5 + i * 4, 33, 4, 5 + i * 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 314 */         fillWithOutline(world, box, 34, 4, 5 + i * 4, 35, 4, 5 + i * 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 315 */         addBlock(world, PRISMARINE_BRICKS, 32, 5, 5 + i * 4, box);
/* 316 */         addBlock(world, PRISMARINE_BRICKS, 31, 6, 5 + i * 4, box);
/* 317 */         addBlock(world, SEA_LANTERN, 31, 5, 5 + i * 4, box);
/* 318 */         fillWithOutline(world, box, 27, 6, 5 + i * 4, 30, 6, 5 + i * 4, PRISMARINE, PRISMARINE, false);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void generateEntranceWall(StructureWorldAccess world, Random random, BlockBox box) {
/* 324 */     if (boxIntersects(box, 15, 20, 42, 21)) {
/* 325 */       fillWithOutline(world, box, 15, 0, 21, 42, 0, 21, PRISMARINE, PRISMARINE, false);
/* 326 */       setAirAndWater(world, box, 26, 1, 21, 31, 3, 21);
/* 327 */       fillWithOutline(world, box, 21, 12, 21, 36, 12, 21, PRISMARINE, PRISMARINE, false);
/* 328 */       fillWithOutline(world, box, 17, 11, 21, 40, 11, 21, PRISMARINE, PRISMARINE, false);
/* 329 */       fillWithOutline(world, box, 16, 10, 21, 41, 10, 21, PRISMARINE, PRISMARINE, false);
/* 330 */       fillWithOutline(world, box, 15, 7, 21, 42, 9, 21, PRISMARINE, PRISMARINE, false);
/* 331 */       fillWithOutline(world, box, 16, 6, 21, 41, 6, 21, PRISMARINE, PRISMARINE, false);
/* 332 */       fillWithOutline(world, box, 17, 5, 21, 40, 5, 21, PRISMARINE, PRISMARINE, false);
/* 333 */       fillWithOutline(world, box, 21, 4, 21, 36, 4, 21, PRISMARINE, PRISMARINE, false);
/* 334 */       fillWithOutline(world, box, 22, 3, 21, 26, 3, 21, PRISMARINE, PRISMARINE, false);
/* 335 */       fillWithOutline(world, box, 31, 3, 21, 35, 3, 21, PRISMARINE, PRISMARINE, false);
/* 336 */       fillWithOutline(world, box, 23, 2, 21, 25, 2, 21, PRISMARINE, PRISMARINE, false);
/* 337 */       fillWithOutline(world, box, 32, 2, 21, 34, 2, 21, PRISMARINE, PRISMARINE, false);
/* 338 */       fillWithOutline(world, box, 28, 4, 20, 29, 4, 21, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 339 */       addBlock(world, PRISMARINE_BRICKS, 27, 3, 21, box);
/* 340 */       addBlock(world, PRISMARINE_BRICKS, 30, 3, 21, box);
/* 341 */       addBlock(world, PRISMARINE_BRICKS, 26, 2, 21, box);
/* 342 */       addBlock(world, PRISMARINE_BRICKS, 31, 2, 21, box);
/* 343 */       addBlock(world, PRISMARINE_BRICKS, 25, 1, 21, box);
/* 344 */       addBlock(world, PRISMARINE_BRICKS, 32, 1, 21, box);
/*     */       int i;
/* 346 */       for (i = 0; i < 7; i++) {
/* 347 */         addBlock(world, DARK_PRISMARINE, 28 - i, 6 + i, 21, box);
/* 348 */         addBlock(world, DARK_PRISMARINE, 29 + i, 6 + i, 21, box);
/*     */       } 
/*     */       
/* 351 */       for (i = 0; i < 4; i++) {
/* 352 */         addBlock(world, DARK_PRISMARINE, 28 - i, 9 + i, 21, box);
/* 353 */         addBlock(world, DARK_PRISMARINE, 29 + i, 9 + i, 21, box);
/*     */       } 
/*     */       
/* 356 */       addBlock(world, DARK_PRISMARINE, 28, 12, 21, box);
/* 357 */       addBlock(world, DARK_PRISMARINE, 29, 12, 21, box);
/*     */       
/* 359 */       for (i = 0; i < 3; i++) {
/* 360 */         addBlock(world, DARK_PRISMARINE, 22 - i * 2, 8, 21, box);
/* 361 */         addBlock(world, DARK_PRISMARINE, 22 - i * 2, 9, 21, box);
/* 362 */         addBlock(world, DARK_PRISMARINE, 35 + i * 2, 8, 21, box);
/* 363 */         addBlock(world, DARK_PRISMARINE, 35 + i * 2, 9, 21, box);
/*     */       } 
/*     */       
/* 366 */       setAirAndWater(world, box, 15, 13, 21, 42, 15, 21);
/* 367 */       setAirAndWater(world, box, 15, 1, 21, 15, 6, 21);
/* 368 */       setAirAndWater(world, box, 16, 1, 21, 16, 5, 21);
/* 369 */       setAirAndWater(world, box, 17, 1, 21, 20, 4, 21);
/* 370 */       setAirAndWater(world, box, 21, 1, 21, 21, 3, 21);
/* 371 */       setAirAndWater(world, box, 22, 1, 21, 22, 2, 21);
/* 372 */       setAirAndWater(world, box, 23, 1, 21, 24, 1, 21);
/* 373 */       setAirAndWater(world, box, 42, 1, 21, 42, 6, 21);
/* 374 */       setAirAndWater(world, box, 41, 1, 21, 41, 5, 21);
/* 375 */       setAirAndWater(world, box, 37, 1, 21, 40, 4, 21);
/* 376 */       setAirAndWater(world, box, 36, 1, 21, 36, 3, 21);
/* 377 */       setAirAndWater(world, box, 33, 1, 21, 34, 1, 21);
/* 378 */       setAirAndWater(world, box, 35, 1, 21, 35, 2, 21);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void generateRoof(StructureWorldAccess world, Random random, BlockBox box) {
/* 383 */     if (boxIntersects(box, 21, 21, 36, 36)) {
/* 384 */       fillWithOutline(world, box, 21, 0, 22, 36, 0, 36, PRISMARINE, PRISMARINE, false);
/* 385 */       setAirAndWater(world, box, 21, 1, 22, 36, 23, 36);
/*     */       
/* 387 */       for (int i = 0; i < 4; i++) {
/* 388 */         fillWithOutline(world, box, 21 + i, 13 + i, 21 + i, 36 - i, 13 + i, 21 + i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 389 */         fillWithOutline(world, box, 21 + i, 13 + i, 36 - i, 36 - i, 13 + i, 36 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 390 */         fillWithOutline(world, box, 21 + i, 13 + i, 22 + i, 21 + i, 13 + i, 35 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 391 */         fillWithOutline(world, box, 36 - i, 13 + i, 22 + i, 36 - i, 13 + i, 35 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*     */       } 
/*     */       
/* 394 */       fillWithOutline(world, box, 25, 16, 25, 32, 16, 32, PRISMARINE, PRISMARINE, false);
/* 395 */       fillWithOutline(world, box, 25, 17, 25, 25, 19, 25, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 396 */       fillWithOutline(world, box, 32, 17, 25, 32, 19, 25, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 397 */       fillWithOutline(world, box, 25, 17, 32, 25, 19, 32, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 398 */       fillWithOutline(world, box, 32, 17, 32, 32, 19, 32, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 399 */       addBlock(world, PRISMARINE_BRICKS, 26, 20, 26, box);
/* 400 */       addBlock(world, PRISMARINE_BRICKS, 27, 21, 27, box);
/* 401 */       addBlock(world, SEA_LANTERN, 27, 20, 27, box);
/* 402 */       addBlock(world, PRISMARINE_BRICKS, 26, 20, 31, box);
/* 403 */       addBlock(world, PRISMARINE_BRICKS, 27, 21, 30, box);
/* 404 */       addBlock(world, SEA_LANTERN, 27, 20, 30, box);
/* 405 */       addBlock(world, PRISMARINE_BRICKS, 31, 20, 31, box);
/* 406 */       addBlock(world, PRISMARINE_BRICKS, 30, 21, 30, box);
/* 407 */       addBlock(world, SEA_LANTERN, 30, 20, 30, box);
/* 408 */       addBlock(world, PRISMARINE_BRICKS, 31, 20, 26, box);
/* 409 */       addBlock(world, PRISMARINE_BRICKS, 30, 21, 27, box);
/* 410 */       addBlock(world, SEA_LANTERN, 30, 20, 27, box);
/* 411 */       fillWithOutline(world, box, 28, 21, 27, 29, 21, 27, PRISMARINE, PRISMARINE, false);
/* 412 */       fillWithOutline(world, box, 27, 21, 28, 27, 21, 29, PRISMARINE, PRISMARINE, false);
/* 413 */       fillWithOutline(world, box, 28, 21, 30, 29, 21, 30, PRISMARINE, PRISMARINE, false);
/* 414 */       fillWithOutline(world, box, 30, 21, 28, 30, 21, 29, PRISMARINE, PRISMARINE, false);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void generateLevelOne(StructureWorldAccess world, Random random, BlockBox box) {
/* 419 */     if (boxIntersects(box, 0, 21, 6, 58)) {
/* 420 */       fillWithOutline(world, box, 0, 0, 21, 6, 0, 57, PRISMARINE, PRISMARINE, false);
/* 421 */       setAirAndWater(world, box, 0, 1, 21, 6, 7, 57);
/* 422 */       fillWithOutline(world, box, 4, 4, 21, 6, 4, 53, PRISMARINE, PRISMARINE, false);
/*     */       int i;
/* 424 */       for (i = 0; i < 4; i++) {
/* 425 */         fillWithOutline(world, box, i, i + 1, 21, i, i + 1, 57 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*     */       }
/*     */       
/* 428 */       for (i = 23; i < 53; i += 3) {
/* 429 */         addBlock(world, ALSO_PRISMARINE_BRICKS, 5, 5, i, box);
/*     */       }
/*     */       
/* 432 */       addBlock(world, ALSO_PRISMARINE_BRICKS, 5, 5, 52, box);
/*     */       
/* 434 */       for (i = 0; i < 4; i++) {
/* 435 */         fillWithOutline(world, box, i, i + 1, 21, i, i + 1, 57 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*     */       }
/*     */       
/* 438 */       fillWithOutline(world, box, 4, 1, 52, 6, 3, 52, PRISMARINE, PRISMARINE, false);
/* 439 */       fillWithOutline(world, box, 5, 1, 51, 5, 3, 53, PRISMARINE, PRISMARINE, false);
/*     */     } 
/*     */     
/* 442 */     if (boxIntersects(box, 51, 21, 58, 58)) {
/* 443 */       fillWithOutline(world, box, 51, 0, 21, 57, 0, 57, PRISMARINE, PRISMARINE, false);
/* 444 */       setAirAndWater(world, box, 51, 1, 21, 57, 7, 57);
/* 445 */       fillWithOutline(world, box, 51, 4, 21, 53, 4, 53, PRISMARINE, PRISMARINE, false);
/*     */       int i;
/* 447 */       for (i = 0; i < 4; i++) {
/* 448 */         fillWithOutline(world, box, 57 - i, i + 1, 21, 57 - i, i + 1, 57 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*     */       }
/*     */       
/* 451 */       for (i = 23; i < 53; i += 3) {
/* 452 */         addBlock(world, ALSO_PRISMARINE_BRICKS, 52, 5, i, box);
/*     */       }
/*     */       
/* 455 */       addBlock(world, ALSO_PRISMARINE_BRICKS, 52, 5, 52, box);
/* 456 */       fillWithOutline(world, box, 51, 1, 52, 53, 3, 52, PRISMARINE, PRISMARINE, false);
/* 457 */       fillWithOutline(world, box, 52, 1, 51, 52, 3, 53, PRISMARINE, PRISMARINE, false);
/*     */     } 
/*     */     
/* 460 */     if (boxIntersects(box, 0, 51, 57, 57)) {
/* 461 */       fillWithOutline(world, box, 7, 0, 51, 50, 0, 57, PRISMARINE, PRISMARINE, false);
/* 462 */       setAirAndWater(world, box, 7, 1, 51, 50, 10, 57);
/*     */       
/* 464 */       for (int i = 0; i < 4; i++) {
/* 465 */         fillWithOutline(world, box, i + 1, i + 1, 57 - i, 56 - i, i + 1, 57 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private void generateLevelTwo(StructureWorldAccess world, Random random, BlockBox box) {
/* 471 */     if (boxIntersects(box, 7, 21, 13, 50)) {
/* 472 */       fillWithOutline(world, box, 7, 0, 21, 13, 0, 50, PRISMARINE, PRISMARINE, false);
/* 473 */       setAirAndWater(world, box, 7, 1, 21, 13, 10, 50);
/* 474 */       fillWithOutline(world, box, 11, 8, 21, 13, 8, 53, PRISMARINE, PRISMARINE, false);
/*     */       int i;
/* 476 */       for (i = 0; i < 4; i++) {
/* 477 */         fillWithOutline(world, box, i + 7, i + 5, 21, i + 7, i + 5, 54, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*     */       }
/*     */       
/* 480 */       for (i = 21; i <= 45; i += 3) {
/* 481 */         addBlock(world, ALSO_PRISMARINE_BRICKS, 12, 9, i, box);
/*     */       }
/*     */     } 
/*     */     
/* 485 */     if (boxIntersects(box, 44, 21, 50, 54)) {
/* 486 */       fillWithOutline(world, box, 44, 0, 21, 50, 0, 50, PRISMARINE, PRISMARINE, false);
/* 487 */       setAirAndWater(world, box, 44, 1, 21, 50, 10, 50);
/* 488 */       fillWithOutline(world, box, 44, 8, 21, 46, 8, 53, PRISMARINE, PRISMARINE, false);
/*     */       int i;
/* 490 */       for (i = 0; i < 4; i++) {
/* 491 */         fillWithOutline(world, box, 50 - i, i + 5, 21, 50 - i, i + 5, 54, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*     */       }
/*     */       
/* 494 */       for (i = 21; i <= 45; i += 3) {
/* 495 */         addBlock(world, ALSO_PRISMARINE_BRICKS, 45, 9, i, box);
/*     */       }
/*     */     } 
/*     */     
/* 499 */     if (boxIntersects(box, 8, 44, 49, 54)) {
/* 500 */       fillWithOutline(world, box, 14, 0, 44, 43, 0, 50, PRISMARINE, PRISMARINE, false);
/* 501 */       setAirAndWater(world, box, 14, 1, 44, 43, 10, 50);
/*     */       int i;
/* 503 */       for (i = 12; i <= 45; i += 3) {
/* 504 */         addBlock(world, ALSO_PRISMARINE_BRICKS, i, 9, 45, box);
/* 505 */         addBlock(world, ALSO_PRISMARINE_BRICKS, i, 9, 52, box);
/* 506 */         if (i == 12 || i == 18 || i == 24 || i == 33 || i == 39 || i == 45) {
/* 507 */           addBlock(world, ALSO_PRISMARINE_BRICKS, i, 9, 47, box);
/* 508 */           addBlock(world, ALSO_PRISMARINE_BRICKS, i, 9, 50, box);
/* 509 */           addBlock(world, ALSO_PRISMARINE_BRICKS, i, 10, 45, box);
/* 510 */           addBlock(world, ALSO_PRISMARINE_BRICKS, i, 10, 46, box);
/* 511 */           addBlock(world, ALSO_PRISMARINE_BRICKS, i, 10, 51, box);
/* 512 */           addBlock(world, ALSO_PRISMARINE_BRICKS, i, 10, 52, box);
/* 513 */           addBlock(world, ALSO_PRISMARINE_BRICKS, i, 11, 47, box);
/* 514 */           addBlock(world, ALSO_PRISMARINE_BRICKS, i, 11, 50, box);
/* 515 */           addBlock(world, ALSO_PRISMARINE_BRICKS, i, 12, 48, box);
/* 516 */           addBlock(world, ALSO_PRISMARINE_BRICKS, i, 12, 49, box);
/*     */         } 
/*     */       } 
/*     */       
/* 520 */       for (i = 0; i < 3; i++) {
/* 521 */         fillWithOutline(world, box, 8 + i, 5 + i, 54, 49 - i, 5 + i, 54, PRISMARINE, PRISMARINE, false);
/*     */       }
/*     */       
/* 524 */       fillWithOutline(world, box, 11, 8, 54, 46, 8, 54, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 525 */       fillWithOutline(world, box, 14, 8, 44, 43, 8, 53, PRISMARINE, PRISMARINE, false);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void generateLevelThree(StructureWorldAccess world, Random random, BlockBox box) {
/* 530 */     if (boxIntersects(box, 14, 21, 20, 43)) {
/* 531 */       fillWithOutline(world, box, 14, 0, 21, 20, 0, 43, PRISMARINE, PRISMARINE, false);
/* 532 */       setAirAndWater(world, box, 14, 1, 22, 20, 14, 43);
/* 533 */       fillWithOutline(world, box, 18, 12, 22, 20, 12, 39, PRISMARINE, PRISMARINE, false);
/* 534 */       fillWithOutline(world, box, 18, 12, 21, 20, 12, 21, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*     */       int i;
/* 536 */       for (i = 0; i < 4; i++) {
/* 537 */         fillWithOutline(world, box, i + 14, i + 9, 21, i + 14, i + 9, 43 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*     */       }
/*     */       
/* 540 */       for (i = 23; i <= 39; i += 3) {
/* 541 */         addBlock(world, ALSO_PRISMARINE_BRICKS, 19, 13, i, box);
/*     */       }
/*     */     } 
/*     */     
/* 545 */     if (boxIntersects(box, 37, 21, 43, 43)) {
/* 546 */       fillWithOutline(world, box, 37, 0, 21, 43, 0, 43, PRISMARINE, PRISMARINE, false);
/* 547 */       setAirAndWater(world, box, 37, 1, 22, 43, 14, 43);
/* 548 */       fillWithOutline(world, box, 37, 12, 22, 39, 12, 39, PRISMARINE, PRISMARINE, false);
/* 549 */       fillWithOutline(world, box, 37, 12, 21, 39, 12, 21, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*     */       int i;
/* 551 */       for (i = 0; i < 4; i++) {
/* 552 */         fillWithOutline(world, box, 43 - i, i + 9, 21, 43 - i, i + 9, 43 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*     */       }
/*     */       
/* 555 */       for (i = 23; i <= 39; i += 3) {
/* 556 */         addBlock(world, ALSO_PRISMARINE_BRICKS, 38, 13, i, box);
/*     */       }
/*     */     } 
/*     */     
/* 560 */     if (boxIntersects(box, 15, 37, 42, 43)) {
/* 561 */       fillWithOutline(world, box, 21, 0, 37, 36, 0, 43, PRISMARINE, PRISMARINE, false);
/* 562 */       setAirAndWater(world, box, 21, 1, 37, 36, 14, 43);
/* 563 */       fillWithOutline(world, box, 21, 12, 37, 36, 12, 39, PRISMARINE, PRISMARINE, false);
/*     */       int i;
/* 565 */       for (i = 0; i < 4; i++) {
/* 566 */         fillWithOutline(world, box, 15 + i, i + 9, 43 - i, 42 - i, i + 9, 43 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*     */       }
/*     */       
/* 569 */       for (i = 21; i <= 36; i += 3)
/* 570 */         addBlock(world, ALSO_PRISMARINE_BRICKS, i, 13, 38, box); 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\OceanMonumentGenerator$Base.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */