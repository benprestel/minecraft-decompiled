/*      */ package net.minecraft.structure;
/*      */ 
/*      */ import com.google.common.collect.ImmutableSet;
/*      */ import com.google.common.collect.Lists;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectListIterator;
/*      */ import java.util.List;
/*      */ import java.util.Set;
/*      */ import net.minecraft.block.Block;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.SpawnReason;
/*      */ import net.minecraft.entity.mob.ElderGuardianEntity;
/*      */ import net.minecraft.nbt.NbtCompound;
/*      */ import net.minecraft.util.Util;
/*      */ import net.minecraft.util.math.BlockBox;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.ChunkPos;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.Vec3i;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import net.minecraft.world.BlockView;
/*      */ import net.minecraft.world.ServerWorldAccess;
/*      */ import net.minecraft.world.StructureWorldAccess;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.gen.StructureAccessor;
/*      */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*      */ 
/*      */ public class OceanMonumentGenerator {
/*      */   public static class Base
/*      */     extends Piece {
/*      */     private static final int SIZE_X = 58;
/*      */     private static final int SIZE_Y = 22;
/*      */     private static final int SIZE_Z = 58;
/*      */     public static final int BIOME_CHECK_RADIUS = 29;
/*      */     
/*      */     public Base(Random random, int x, int z, Direction orientation) {
/*   40 */       super(StructurePieceType.OCEAN_MONUMENT_BASE, orientation, 0, createBox(x, 39, z, orientation, 58, 23, 58)); this.children = Lists.newArrayList();
/*   41 */       setOrientation(orientation);
/*   42 */       List<OceanMonumentGenerator.PieceSetting> list = setupPieces(random);
/*   43 */       this.entryPieceSetting.used = true;
/*   44 */       this.children.add(new OceanMonumentGenerator.Entry(orientation, this.entryPieceSetting));
/*   45 */       this.children.add(new OceanMonumentGenerator.CoreRoom(orientation, this.coreRoomPieceSetting));
/*   46 */       List<OceanMonumentGenerator.PieceFactory> list2 = Lists.newArrayList();
/*   47 */       list2.add(new OceanMonumentGenerator.DoubleXYRoomFactory());
/*   48 */       list2.add(new OceanMonumentGenerator.DoubleYZRoomFactory());
/*   49 */       list2.add(new OceanMonumentGenerator.DoubleZRoomFactory());
/*   50 */       list2.add(new OceanMonumentGenerator.DoubleXRoomFactory());
/*   51 */       list2.add(new OceanMonumentGenerator.DoubleYRoomFactory());
/*   52 */       list2.add(new OceanMonumentGenerator.SimpleRoomTopFactory());
/*   53 */       list2.add(new OceanMonumentGenerator.SimpleRoomFactory());
/*      */       
/*   55 */       for (OceanMonumentGenerator.PieceSetting pieceSetting : list) {
/*   56 */         if (!pieceSetting.used && !pieceSetting.isAboveLevelThree()) {
/*   57 */           for (OceanMonumentGenerator.PieceFactory pieceFactory : list2) {
/*   58 */             if (pieceFactory.canGenerate(pieceSetting)) {
/*   59 */               this.children.add(pieceFactory.generate(orientation, pieceSetting, random));
/*      */             }
/*      */           } 
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/*   66 */       BlockPos.Mutable mutable = offsetPos(9, 0, 22);
/*      */       
/*   68 */       for (OceanMonumentGenerator.Piece piece : this.children) {
/*   69 */         piece.getBoundingBox().move((Vec3i)mutable);
/*      */       }
/*      */       
/*   72 */       BlockBox blockBox = BlockBox.create((Vec3i)offsetPos(1, 1, 1), (Vec3i)offsetPos(23, 8, 21));
/*   73 */       BlockBox blockBox2 = BlockBox.create((Vec3i)offsetPos(34, 1, 1), (Vec3i)offsetPos(56, 8, 21));
/*   74 */       BlockBox blockBox3 = BlockBox.create((Vec3i)offsetPos(22, 13, 22), (Vec3i)offsetPos(35, 17, 35));
/*   75 */       int i = random.nextInt();
/*   76 */       this.children.add(new OceanMonumentGenerator.WingRoom(orientation, blockBox, i++));
/*   77 */       this.children.add(new OceanMonumentGenerator.WingRoom(orientation, blockBox2, i++));
/*   78 */       this.children.add(new OceanMonumentGenerator.Penthouse(orientation, blockBox3));
/*      */     }
/*      */     private static final int field_31605 = 61; private OceanMonumentGenerator.PieceSetting entryPieceSetting; private OceanMonumentGenerator.PieceSetting coreRoomPieceSetting; private final List<OceanMonumentGenerator.Piece> children;
/*      */     public Base(NbtCompound nbt) {
/*   82 */       super(StructurePieceType.OCEAN_MONUMENT_BASE, nbt); this.children = Lists.newArrayList();
/*      */     }
/*      */     
/*      */     private List<OceanMonumentGenerator.PieceSetting> setupPieces(Random random) {
/*   86 */       OceanMonumentGenerator.PieceSetting[] pieceSettings = new OceanMonumentGenerator.PieceSetting[75];
/*      */       int i;
/*   88 */       for (i = 0; i < 5; i++) {
/*   89 */         for (int j = 0; j < 4; j++) {
/*   90 */           int k = 0;
/*   91 */           int l = getIndex(i, 0, j);
/*   92 */           pieceSettings[l] = new OceanMonumentGenerator.PieceSetting(l);
/*      */         } 
/*      */       } 
/*      */       
/*   96 */       for (i = 0; i < 5; i++) {
/*   97 */         for (int j = 0; j < 4; j++) {
/*   98 */           int k = 1;
/*   99 */           int l = getIndex(i, 1, j);
/*  100 */           pieceSettings[l] = new OceanMonumentGenerator.PieceSetting(l);
/*      */         } 
/*      */       } 
/*      */       
/*  104 */       for (i = 1; i < 4; i++) {
/*  105 */         for (int j = 0; j < 2; j++) {
/*  106 */           int k = 2;
/*  107 */           int l = getIndex(i, 2, j);
/*  108 */           pieceSettings[l] = new OceanMonumentGenerator.PieceSetting(l);
/*      */         } 
/*      */       } 
/*      */       
/*  112 */       this.entryPieceSetting = pieceSettings[TWO_ZERO_ZERO_INDEX];
/*      */       
/*  114 */       for (i = 0; i < 5; i++) {
/*  115 */         for (int j = 0; j < 5; j++) {
/*  116 */           for (int k = 0; k < 3; k++) {
/*  117 */             int l = getIndex(i, k, j);
/*  118 */             if (pieceSettings[l] != null) {
/*  119 */               for (Direction direction : Direction.values()) {
/*  120 */                 int m = i + direction.getOffsetX();
/*  121 */                 int n = k + direction.getOffsetY();
/*  122 */                 int o = j + direction.getOffsetZ();
/*  123 */                 if (m >= 0 && m < 5 && o >= 0 && o < 5 && n >= 0 && n < 3) {
/*  124 */                   int p = getIndex(m, n, o);
/*  125 */                   if (pieceSettings[p] != null) {
/*  126 */                     if (o == j) {
/*  127 */                       pieceSettings[l].setNeighbor(direction, pieceSettings[p]);
/*      */                     } else {
/*  129 */                       pieceSettings[l].setNeighbor(direction.getOpposite(), pieceSettings[p]);
/*      */                     } 
/*      */                   }
/*      */                 } 
/*      */               } 
/*      */             }
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       
/*  139 */       OceanMonumentGenerator.PieceSetting pieceSetting = new OceanMonumentGenerator.PieceSetting(1003);
/*  140 */       OceanMonumentGenerator.PieceSetting pieceSetting2 = new OceanMonumentGenerator.PieceSetting(1001);
/*  141 */       OceanMonumentGenerator.PieceSetting pieceSetting3 = new OceanMonumentGenerator.PieceSetting(1002);
/*  142 */       pieceSettings[TWO_TWO_ZERO_INDEX].setNeighbor(Direction.UP, pieceSetting);
/*  143 */       pieceSettings[ZERO_ONE_ZERO_INDEX].setNeighbor(Direction.SOUTH, pieceSetting2);
/*  144 */       pieceSettings[FOUR_ONE_ZERO_INDEX].setNeighbor(Direction.SOUTH, pieceSetting3);
/*  145 */       pieceSetting.used = true;
/*  146 */       pieceSetting2.used = true;
/*  147 */       pieceSetting3.used = true;
/*  148 */       this.entryPieceSetting.entrance = true;
/*  149 */       this.coreRoomPieceSetting = pieceSettings[getIndex(random.nextInt(4), 0, 2)];
/*  150 */       this.coreRoomPieceSetting.used = true;
/*  151 */       (this.coreRoomPieceSetting.neighbors[Direction.EAST.getIndex()]).used = true;
/*  152 */       (this.coreRoomPieceSetting.neighbors[Direction.NORTH.getIndex()]).used = true;
/*  153 */       ((this.coreRoomPieceSetting.neighbors[Direction.EAST.getIndex()]).neighbors[Direction.NORTH.getIndex()]).used = true;
/*  154 */       (this.coreRoomPieceSetting.neighbors[Direction.UP.getIndex()]).used = true;
/*  155 */       ((this.coreRoomPieceSetting.neighbors[Direction.EAST.getIndex()]).neighbors[Direction.UP.getIndex()]).used = true;
/*  156 */       ((this.coreRoomPieceSetting.neighbors[Direction.NORTH.getIndex()]).neighbors[Direction.UP.getIndex()]).used = true;
/*  157 */       (((this.coreRoomPieceSetting.neighbors[Direction.EAST.getIndex()]).neighbors[Direction.NORTH.getIndex()]).neighbors[Direction.UP.getIndex()]).used = true;
/*  158 */       ObjectArrayList<OceanMonumentGenerator.PieceSetting> objectArrayList = new ObjectArrayList();
/*      */       
/*  160 */       for (OceanMonumentGenerator.PieceSetting pieceSetting4 : pieceSettings) {
/*  161 */         if (pieceSetting4 != null) {
/*  162 */           pieceSetting4.checkNeighborStates();
/*  163 */           objectArrayList.add(pieceSetting4);
/*      */         } 
/*      */       } 
/*      */       
/*  167 */       pieceSetting.checkNeighborStates();
/*  168 */       Util.shuffle((List)objectArrayList, random);
/*  169 */       int q = 1;
/*      */       
/*  171 */       for (ObjectListIterator<OceanMonumentGenerator.PieceSetting> objectListIterator = objectArrayList.iterator(); objectListIterator.hasNext(); ) { OceanMonumentGenerator.PieceSetting pieceSetting5 = objectListIterator.next();
/*  172 */         int r = 0;
/*  173 */         int m = 0;
/*      */         
/*  175 */         while (r < 2 && m < 5) {
/*  176 */           m++;
/*  177 */           int n = random.nextInt(6);
/*  178 */           if (pieceSetting5.neighborPresences[n]) {
/*  179 */             int o = Direction.byIndex(n).getOpposite().getIndex();
/*  180 */             pieceSetting5.neighborPresences[n] = false;
/*  181 */             (pieceSetting5.neighbors[n]).neighborPresences[o] = false;
/*  182 */             if (pieceSetting5.hasEntranceConnection(q++) && pieceSetting5.neighbors[n].hasEntranceConnection(q++)) {
/*  183 */               r++; continue;
/*      */             } 
/*  185 */             pieceSetting5.neighborPresences[n] = true;
/*  186 */             (pieceSetting5.neighbors[n]).neighborPresences[o] = true;
/*      */           } 
/*      */         }  }
/*      */ 
/*      */ 
/*      */       
/*  192 */       objectArrayList.add(pieceSetting);
/*  193 */       objectArrayList.add(pieceSetting2);
/*  194 */       objectArrayList.add(pieceSetting3);
/*  195 */       return (List<OceanMonumentGenerator.PieceSetting>)objectArrayList;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*  208 */       int i = Math.max(world.getSeaLevel(), 64) - this.boundingBox.getMinY();
/*  209 */       setAirAndWater(world, chunkBox, 0, 0, 0, 58, i, 58);
/*  210 */       generateWing(false, 0, world, random, chunkBox);
/*  211 */       generateWing(true, 33, world, random, chunkBox);
/*  212 */       generateEntranceArches(world, random, chunkBox);
/*  213 */       generateEntranceWall(world, random, chunkBox);
/*  214 */       generateRoof(world, random, chunkBox);
/*  215 */       generateLevelOne(world, random, chunkBox);
/*  216 */       generateLevelTwo(world, random, chunkBox);
/*  217 */       generateLevelThree(world, random, chunkBox);
/*      */       int j;
/*  219 */       for (j = 0; j < 7; j++) {
/*  220 */         for (int k = 0; k < 7; ) {
/*      */ 
/*      */           
/*  223 */           if (k == 0 && j == 3) {
/*  224 */             k = 6;
/*      */           }
/*      */           
/*  227 */           int l = j * 9;
/*  228 */           int m = k * 9;
/*      */           
/*  230 */           for (int n = 0; n < 4; n++) {
/*  231 */             for (int o = 0; o < 4; o++) {
/*  232 */               addBlock(world, PRISMARINE_BRICKS, l + n, 0, m + o, chunkBox);
/*  233 */               fillDownwards(world, PRISMARINE_BRICKS, l + n, -1, m + o, chunkBox);
/*      */             } 
/*      */           } 
/*      */           
/*  237 */           if (j == 0 || j == 6) {
/*      */ 
/*      */             
/*  240 */             k++; continue;
/*      */           } 
/*      */           k += 6;
/*      */         } 
/*      */       } 
/*  245 */       for (j = 0; j < 5; j++) {
/*  246 */         setAirAndWater(world, chunkBox, -1 - j, 0 + j * 2, -1 - j, -1 - j, 23, 58 + j);
/*  247 */         setAirAndWater(world, chunkBox, 58 + j, 0 + j * 2, -1 - j, 58 + j, 23, 58 + j);
/*  248 */         setAirAndWater(world, chunkBox, 0 - j, 0 + j * 2, -1 - j, 57 + j, 23, -1 - j);
/*  249 */         setAirAndWater(world, chunkBox, 0 - j, 0 + j * 2, 58 + j, 57 + j, 23, 58 + j);
/*      */       } 
/*      */       
/*  252 */       for (OceanMonumentGenerator.Piece piece : this.children) {
/*  253 */         if (piece.getBoundingBox().intersects(chunkBox)) {
/*  254 */           piece.generate(world, structureAccessor, chunkGenerator, random, chunkBox, chunkPos, pivot);
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/*      */     private void generateWing(boolean side, int start, StructureWorldAccess world, Random random, BlockBox box) {
/*  260 */       int i = 24;
/*  261 */       if (boxIntersects(box, start, 0, start + 23, 20)) {
/*  262 */         fillWithOutline(world, box, start + 0, 0, 0, start + 24, 0, 20, PRISMARINE, PRISMARINE, false);
/*  263 */         setAirAndWater(world, box, start + 0, 1, 0, start + 24, 10, 20);
/*      */         int j;
/*  265 */         for (j = 0; j < 4; j++) {
/*  266 */           fillWithOutline(world, box, start + j, j + 1, j, start + j, j + 1, 20, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  267 */           fillWithOutline(world, box, start + j + 7, j + 5, j + 7, start + j + 7, j + 5, 20, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  268 */           fillWithOutline(world, box, start + 17 - j, j + 5, j + 7, start + 17 - j, j + 5, 20, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  269 */           fillWithOutline(world, box, start + 24 - j, j + 1, j, start + 24 - j, j + 1, 20, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  270 */           fillWithOutline(world, box, start + j + 1, j + 1, j, start + 23 - j, j + 1, j, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  271 */           fillWithOutline(world, box, start + j + 8, j + 5, j + 7, start + 16 - j, j + 5, j + 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } 
/*      */         
/*  274 */         fillWithOutline(world, box, start + 4, 4, 4, start + 6, 4, 20, PRISMARINE, PRISMARINE, false);
/*  275 */         fillWithOutline(world, box, start + 7, 4, 4, start + 17, 4, 6, PRISMARINE, PRISMARINE, false);
/*  276 */         fillWithOutline(world, box, start + 18, 4, 4, start + 20, 4, 20, PRISMARINE, PRISMARINE, false);
/*  277 */         fillWithOutline(world, box, start + 11, 8, 11, start + 13, 8, 20, PRISMARINE, PRISMARINE, false);
/*  278 */         addBlock(world, ALSO_PRISMARINE_BRICKS, start + 12, 9, 12, box);
/*  279 */         addBlock(world, ALSO_PRISMARINE_BRICKS, start + 12, 9, 15, box);
/*  280 */         addBlock(world, ALSO_PRISMARINE_BRICKS, start + 12, 9, 18, box);
/*  281 */         j = start + (side ? 19 : 5);
/*  282 */         int k = start + (side ? 5 : 19);
/*      */         int l;
/*  284 */         for (l = 20; l >= 5; l -= 3) {
/*  285 */           addBlock(world, ALSO_PRISMARINE_BRICKS, j, 5, l, box);
/*      */         }
/*      */         
/*  288 */         for (l = 19; l >= 7; l -= 3) {
/*  289 */           addBlock(world, ALSO_PRISMARINE_BRICKS, k, 5, l, box);
/*      */         }
/*      */         
/*  292 */         for (l = 0; l < 4; l++) {
/*  293 */           int m = side ? (start + 24 - 17 - l * 3) : (start + 17 - l * 3);
/*  294 */           addBlock(world, ALSO_PRISMARINE_BRICKS, m, 5, 5, box);
/*      */         } 
/*      */         
/*  297 */         addBlock(world, ALSO_PRISMARINE_BRICKS, k, 5, 5, box);
/*  298 */         fillWithOutline(world, box, start + 11, 1, 12, start + 13, 7, 12, PRISMARINE, PRISMARINE, false);
/*  299 */         fillWithOutline(world, box, start + 12, 1, 11, start + 12, 7, 13, PRISMARINE, PRISMARINE, false);
/*      */       } 
/*      */     }
/*      */     
/*      */     private void generateEntranceArches(StructureWorldAccess world, Random random, BlockBox box) {
/*  304 */       if (boxIntersects(box, 22, 5, 35, 17)) {
/*  305 */         setAirAndWater(world, box, 25, 0, 0, 32, 8, 20);
/*      */         
/*  307 */         for (int i = 0; i < 4; i++) {
/*  308 */           fillWithOutline(world, box, 24, 2, 5 + i * 4, 24, 4, 5 + i * 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  309 */           fillWithOutline(world, box, 22, 4, 5 + i * 4, 23, 4, 5 + i * 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  310 */           addBlock(world, PRISMARINE_BRICKS, 25, 5, 5 + i * 4, box);
/*  311 */           addBlock(world, PRISMARINE_BRICKS, 26, 6, 5 + i * 4, box);
/*  312 */           addBlock(world, SEA_LANTERN, 26, 5, 5 + i * 4, box);
/*  313 */           fillWithOutline(world, box, 33, 2, 5 + i * 4, 33, 4, 5 + i * 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  314 */           fillWithOutline(world, box, 34, 4, 5 + i * 4, 35, 4, 5 + i * 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  315 */           addBlock(world, PRISMARINE_BRICKS, 32, 5, 5 + i * 4, box);
/*  316 */           addBlock(world, PRISMARINE_BRICKS, 31, 6, 5 + i * 4, box);
/*  317 */           addBlock(world, SEA_LANTERN, 31, 5, 5 + i * 4, box);
/*  318 */           fillWithOutline(world, box, 27, 6, 5 + i * 4, 30, 6, 5 + i * 4, PRISMARINE, PRISMARINE, false);
/*      */         } 
/*      */       } 
/*      */     }
/*      */     
/*      */     private void generateEntranceWall(StructureWorldAccess world, Random random, BlockBox box) {
/*  324 */       if (boxIntersects(box, 15, 20, 42, 21)) {
/*  325 */         fillWithOutline(world, box, 15, 0, 21, 42, 0, 21, PRISMARINE, PRISMARINE, false);
/*  326 */         setAirAndWater(world, box, 26, 1, 21, 31, 3, 21);
/*  327 */         fillWithOutline(world, box, 21, 12, 21, 36, 12, 21, PRISMARINE, PRISMARINE, false);
/*  328 */         fillWithOutline(world, box, 17, 11, 21, 40, 11, 21, PRISMARINE, PRISMARINE, false);
/*  329 */         fillWithOutline(world, box, 16, 10, 21, 41, 10, 21, PRISMARINE, PRISMARINE, false);
/*  330 */         fillWithOutline(world, box, 15, 7, 21, 42, 9, 21, PRISMARINE, PRISMARINE, false);
/*  331 */         fillWithOutline(world, box, 16, 6, 21, 41, 6, 21, PRISMARINE, PRISMARINE, false);
/*  332 */         fillWithOutline(world, box, 17, 5, 21, 40, 5, 21, PRISMARINE, PRISMARINE, false);
/*  333 */         fillWithOutline(world, box, 21, 4, 21, 36, 4, 21, PRISMARINE, PRISMARINE, false);
/*  334 */         fillWithOutline(world, box, 22, 3, 21, 26, 3, 21, PRISMARINE, PRISMARINE, false);
/*  335 */         fillWithOutline(world, box, 31, 3, 21, 35, 3, 21, PRISMARINE, PRISMARINE, false);
/*  336 */         fillWithOutline(world, box, 23, 2, 21, 25, 2, 21, PRISMARINE, PRISMARINE, false);
/*  337 */         fillWithOutline(world, box, 32, 2, 21, 34, 2, 21, PRISMARINE, PRISMARINE, false);
/*  338 */         fillWithOutline(world, box, 28, 4, 20, 29, 4, 21, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  339 */         addBlock(world, PRISMARINE_BRICKS, 27, 3, 21, box);
/*  340 */         addBlock(world, PRISMARINE_BRICKS, 30, 3, 21, box);
/*  341 */         addBlock(world, PRISMARINE_BRICKS, 26, 2, 21, box);
/*  342 */         addBlock(world, PRISMARINE_BRICKS, 31, 2, 21, box);
/*  343 */         addBlock(world, PRISMARINE_BRICKS, 25, 1, 21, box);
/*  344 */         addBlock(world, PRISMARINE_BRICKS, 32, 1, 21, box);
/*      */         int i;
/*  346 */         for (i = 0; i < 7; i++) {
/*  347 */           addBlock(world, DARK_PRISMARINE, 28 - i, 6 + i, 21, box);
/*  348 */           addBlock(world, DARK_PRISMARINE, 29 + i, 6 + i, 21, box);
/*      */         } 
/*      */         
/*  351 */         for (i = 0; i < 4; i++) {
/*  352 */           addBlock(world, DARK_PRISMARINE, 28 - i, 9 + i, 21, box);
/*  353 */           addBlock(world, DARK_PRISMARINE, 29 + i, 9 + i, 21, box);
/*      */         } 
/*      */         
/*  356 */         addBlock(world, DARK_PRISMARINE, 28, 12, 21, box);
/*  357 */         addBlock(world, DARK_PRISMARINE, 29, 12, 21, box);
/*      */         
/*  359 */         for (i = 0; i < 3; i++) {
/*  360 */           addBlock(world, DARK_PRISMARINE, 22 - i * 2, 8, 21, box);
/*  361 */           addBlock(world, DARK_PRISMARINE, 22 - i * 2, 9, 21, box);
/*  362 */           addBlock(world, DARK_PRISMARINE, 35 + i * 2, 8, 21, box);
/*  363 */           addBlock(world, DARK_PRISMARINE, 35 + i * 2, 9, 21, box);
/*      */         } 
/*      */         
/*  366 */         setAirAndWater(world, box, 15, 13, 21, 42, 15, 21);
/*  367 */         setAirAndWater(world, box, 15, 1, 21, 15, 6, 21);
/*  368 */         setAirAndWater(world, box, 16, 1, 21, 16, 5, 21);
/*  369 */         setAirAndWater(world, box, 17, 1, 21, 20, 4, 21);
/*  370 */         setAirAndWater(world, box, 21, 1, 21, 21, 3, 21);
/*  371 */         setAirAndWater(world, box, 22, 1, 21, 22, 2, 21);
/*  372 */         setAirAndWater(world, box, 23, 1, 21, 24, 1, 21);
/*  373 */         setAirAndWater(world, box, 42, 1, 21, 42, 6, 21);
/*  374 */         setAirAndWater(world, box, 41, 1, 21, 41, 5, 21);
/*  375 */         setAirAndWater(world, box, 37, 1, 21, 40, 4, 21);
/*  376 */         setAirAndWater(world, box, 36, 1, 21, 36, 3, 21);
/*  377 */         setAirAndWater(world, box, 33, 1, 21, 34, 1, 21);
/*  378 */         setAirAndWater(world, box, 35, 1, 21, 35, 2, 21);
/*      */       } 
/*      */     }
/*      */     
/*      */     private void generateRoof(StructureWorldAccess world, Random random, BlockBox box) {
/*  383 */       if (boxIntersects(box, 21, 21, 36, 36)) {
/*  384 */         fillWithOutline(world, box, 21, 0, 22, 36, 0, 36, PRISMARINE, PRISMARINE, false);
/*  385 */         setAirAndWater(world, box, 21, 1, 22, 36, 23, 36);
/*      */         
/*  387 */         for (int i = 0; i < 4; i++) {
/*  388 */           fillWithOutline(world, box, 21 + i, 13 + i, 21 + i, 36 - i, 13 + i, 21 + i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  389 */           fillWithOutline(world, box, 21 + i, 13 + i, 36 - i, 36 - i, 13 + i, 36 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  390 */           fillWithOutline(world, box, 21 + i, 13 + i, 22 + i, 21 + i, 13 + i, 35 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  391 */           fillWithOutline(world, box, 36 - i, 13 + i, 22 + i, 36 - i, 13 + i, 35 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } 
/*      */         
/*  394 */         fillWithOutline(world, box, 25, 16, 25, 32, 16, 32, PRISMARINE, PRISMARINE, false);
/*  395 */         fillWithOutline(world, box, 25, 17, 25, 25, 19, 25, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  396 */         fillWithOutline(world, box, 32, 17, 25, 32, 19, 25, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  397 */         fillWithOutline(world, box, 25, 17, 32, 25, 19, 32, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  398 */         fillWithOutline(world, box, 32, 17, 32, 32, 19, 32, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  399 */         addBlock(world, PRISMARINE_BRICKS, 26, 20, 26, box);
/*  400 */         addBlock(world, PRISMARINE_BRICKS, 27, 21, 27, box);
/*  401 */         addBlock(world, SEA_LANTERN, 27, 20, 27, box);
/*  402 */         addBlock(world, PRISMARINE_BRICKS, 26, 20, 31, box);
/*  403 */         addBlock(world, PRISMARINE_BRICKS, 27, 21, 30, box);
/*  404 */         addBlock(world, SEA_LANTERN, 27, 20, 30, box);
/*  405 */         addBlock(world, PRISMARINE_BRICKS, 31, 20, 31, box);
/*  406 */         addBlock(world, PRISMARINE_BRICKS, 30, 21, 30, box);
/*  407 */         addBlock(world, SEA_LANTERN, 30, 20, 30, box);
/*  408 */         addBlock(world, PRISMARINE_BRICKS, 31, 20, 26, box);
/*  409 */         addBlock(world, PRISMARINE_BRICKS, 30, 21, 27, box);
/*  410 */         addBlock(world, SEA_LANTERN, 30, 20, 27, box);
/*  411 */         fillWithOutline(world, box, 28, 21, 27, 29, 21, 27, PRISMARINE, PRISMARINE, false);
/*  412 */         fillWithOutline(world, box, 27, 21, 28, 27, 21, 29, PRISMARINE, PRISMARINE, false);
/*  413 */         fillWithOutline(world, box, 28, 21, 30, 29, 21, 30, PRISMARINE, PRISMARINE, false);
/*  414 */         fillWithOutline(world, box, 30, 21, 28, 30, 21, 29, PRISMARINE, PRISMARINE, false);
/*      */       } 
/*      */     }
/*      */     
/*      */     private void generateLevelOne(StructureWorldAccess world, Random random, BlockBox box) {
/*  419 */       if (boxIntersects(box, 0, 21, 6, 58)) {
/*  420 */         fillWithOutline(world, box, 0, 0, 21, 6, 0, 57, PRISMARINE, PRISMARINE, false);
/*  421 */         setAirAndWater(world, box, 0, 1, 21, 6, 7, 57);
/*  422 */         fillWithOutline(world, box, 4, 4, 21, 6, 4, 53, PRISMARINE, PRISMARINE, false);
/*      */         int i;
/*  424 */         for (i = 0; i < 4; i++) {
/*  425 */           fillWithOutline(world, box, i, i + 1, 21, i, i + 1, 57 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         }
/*      */         
/*  428 */         for (i = 23; i < 53; i += 3) {
/*  429 */           addBlock(world, ALSO_PRISMARINE_BRICKS, 5, 5, i, box);
/*      */         }
/*      */         
/*  432 */         addBlock(world, ALSO_PRISMARINE_BRICKS, 5, 5, 52, box);
/*      */         
/*  434 */         for (i = 0; i < 4; i++) {
/*  435 */           fillWithOutline(world, box, i, i + 1, 21, i, i + 1, 57 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         }
/*      */         
/*  438 */         fillWithOutline(world, box, 4, 1, 52, 6, 3, 52, PRISMARINE, PRISMARINE, false);
/*  439 */         fillWithOutline(world, box, 5, 1, 51, 5, 3, 53, PRISMARINE, PRISMARINE, false);
/*      */       } 
/*      */       
/*  442 */       if (boxIntersects(box, 51, 21, 58, 58)) {
/*  443 */         fillWithOutline(world, box, 51, 0, 21, 57, 0, 57, PRISMARINE, PRISMARINE, false);
/*  444 */         setAirAndWater(world, box, 51, 1, 21, 57, 7, 57);
/*  445 */         fillWithOutline(world, box, 51, 4, 21, 53, 4, 53, PRISMARINE, PRISMARINE, false);
/*      */         int i;
/*  447 */         for (i = 0; i < 4; i++) {
/*  448 */           fillWithOutline(world, box, 57 - i, i + 1, 21, 57 - i, i + 1, 57 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         }
/*      */         
/*  451 */         for (i = 23; i < 53; i += 3) {
/*  452 */           addBlock(world, ALSO_PRISMARINE_BRICKS, 52, 5, i, box);
/*      */         }
/*      */         
/*  455 */         addBlock(world, ALSO_PRISMARINE_BRICKS, 52, 5, 52, box);
/*  456 */         fillWithOutline(world, box, 51, 1, 52, 53, 3, 52, PRISMARINE, PRISMARINE, false);
/*  457 */         fillWithOutline(world, box, 52, 1, 51, 52, 3, 53, PRISMARINE, PRISMARINE, false);
/*      */       } 
/*      */       
/*  460 */       if (boxIntersects(box, 0, 51, 57, 57)) {
/*  461 */         fillWithOutline(world, box, 7, 0, 51, 50, 0, 57, PRISMARINE, PRISMARINE, false);
/*  462 */         setAirAndWater(world, box, 7, 1, 51, 50, 10, 57);
/*      */         
/*  464 */         for (int i = 0; i < 4; i++) {
/*  465 */           fillWithOutline(world, box, i + 1, i + 1, 57 - i, 56 - i, i + 1, 57 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/*      */     private void generateLevelTwo(StructureWorldAccess world, Random random, BlockBox box) {
/*  471 */       if (boxIntersects(box, 7, 21, 13, 50)) {
/*  472 */         fillWithOutline(world, box, 7, 0, 21, 13, 0, 50, PRISMARINE, PRISMARINE, false);
/*  473 */         setAirAndWater(world, box, 7, 1, 21, 13, 10, 50);
/*  474 */         fillWithOutline(world, box, 11, 8, 21, 13, 8, 53, PRISMARINE, PRISMARINE, false);
/*      */         int i;
/*  476 */         for (i = 0; i < 4; i++) {
/*  477 */           fillWithOutline(world, box, i + 7, i + 5, 21, i + 7, i + 5, 54, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         }
/*      */         
/*  480 */         for (i = 21; i <= 45; i += 3) {
/*  481 */           addBlock(world, ALSO_PRISMARINE_BRICKS, 12, 9, i, box);
/*      */         }
/*      */       } 
/*      */       
/*  485 */       if (boxIntersects(box, 44, 21, 50, 54)) {
/*  486 */         fillWithOutline(world, box, 44, 0, 21, 50, 0, 50, PRISMARINE, PRISMARINE, false);
/*  487 */         setAirAndWater(world, box, 44, 1, 21, 50, 10, 50);
/*  488 */         fillWithOutline(world, box, 44, 8, 21, 46, 8, 53, PRISMARINE, PRISMARINE, false);
/*      */         int i;
/*  490 */         for (i = 0; i < 4; i++) {
/*  491 */           fillWithOutline(world, box, 50 - i, i + 5, 21, 50 - i, i + 5, 54, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         }
/*      */         
/*  494 */         for (i = 21; i <= 45; i += 3) {
/*  495 */           addBlock(world, ALSO_PRISMARINE_BRICKS, 45, 9, i, box);
/*      */         }
/*      */       } 
/*      */       
/*  499 */       if (boxIntersects(box, 8, 44, 49, 54)) {
/*  500 */         fillWithOutline(world, box, 14, 0, 44, 43, 0, 50, PRISMARINE, PRISMARINE, false);
/*  501 */         setAirAndWater(world, box, 14, 1, 44, 43, 10, 50);
/*      */         int i;
/*  503 */         for (i = 12; i <= 45; i += 3) {
/*  504 */           addBlock(world, ALSO_PRISMARINE_BRICKS, i, 9, 45, box);
/*  505 */           addBlock(world, ALSO_PRISMARINE_BRICKS, i, 9, 52, box);
/*  506 */           if (i == 12 || i == 18 || i == 24 || i == 33 || i == 39 || i == 45) {
/*  507 */             addBlock(world, ALSO_PRISMARINE_BRICKS, i, 9, 47, box);
/*  508 */             addBlock(world, ALSO_PRISMARINE_BRICKS, i, 9, 50, box);
/*  509 */             addBlock(world, ALSO_PRISMARINE_BRICKS, i, 10, 45, box);
/*  510 */             addBlock(world, ALSO_PRISMARINE_BRICKS, i, 10, 46, box);
/*  511 */             addBlock(world, ALSO_PRISMARINE_BRICKS, i, 10, 51, box);
/*  512 */             addBlock(world, ALSO_PRISMARINE_BRICKS, i, 10, 52, box);
/*  513 */             addBlock(world, ALSO_PRISMARINE_BRICKS, i, 11, 47, box);
/*  514 */             addBlock(world, ALSO_PRISMARINE_BRICKS, i, 11, 50, box);
/*  515 */             addBlock(world, ALSO_PRISMARINE_BRICKS, i, 12, 48, box);
/*  516 */             addBlock(world, ALSO_PRISMARINE_BRICKS, i, 12, 49, box);
/*      */           } 
/*      */         } 
/*      */         
/*  520 */         for (i = 0; i < 3; i++) {
/*  521 */           fillWithOutline(world, box, 8 + i, 5 + i, 54, 49 - i, 5 + i, 54, PRISMARINE, PRISMARINE, false);
/*      */         }
/*      */         
/*  524 */         fillWithOutline(world, box, 11, 8, 54, 46, 8, 54, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  525 */         fillWithOutline(world, box, 14, 8, 44, 43, 8, 53, PRISMARINE, PRISMARINE, false);
/*      */       } 
/*      */     }
/*      */     
/*      */     private void generateLevelThree(StructureWorldAccess world, Random random, BlockBox box) {
/*  530 */       if (boxIntersects(box, 14, 21, 20, 43)) {
/*  531 */         fillWithOutline(world, box, 14, 0, 21, 20, 0, 43, PRISMARINE, PRISMARINE, false);
/*  532 */         setAirAndWater(world, box, 14, 1, 22, 20, 14, 43);
/*  533 */         fillWithOutline(world, box, 18, 12, 22, 20, 12, 39, PRISMARINE, PRISMARINE, false);
/*  534 */         fillWithOutline(world, box, 18, 12, 21, 20, 12, 21, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         int i;
/*  536 */         for (i = 0; i < 4; i++) {
/*  537 */           fillWithOutline(world, box, i + 14, i + 9, 21, i + 14, i + 9, 43 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         }
/*      */         
/*  540 */         for (i = 23; i <= 39; i += 3) {
/*  541 */           addBlock(world, ALSO_PRISMARINE_BRICKS, 19, 13, i, box);
/*      */         }
/*      */       } 
/*      */       
/*  545 */       if (boxIntersects(box, 37, 21, 43, 43)) {
/*  546 */         fillWithOutline(world, box, 37, 0, 21, 43, 0, 43, PRISMARINE, PRISMARINE, false);
/*  547 */         setAirAndWater(world, box, 37, 1, 22, 43, 14, 43);
/*  548 */         fillWithOutline(world, box, 37, 12, 22, 39, 12, 39, PRISMARINE, PRISMARINE, false);
/*  549 */         fillWithOutline(world, box, 37, 12, 21, 39, 12, 21, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         int i;
/*  551 */         for (i = 0; i < 4; i++) {
/*  552 */           fillWithOutline(world, box, 43 - i, i + 9, 21, 43 - i, i + 9, 43 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         }
/*      */         
/*  555 */         for (i = 23; i <= 39; i += 3) {
/*  556 */           addBlock(world, ALSO_PRISMARINE_BRICKS, 38, 13, i, box);
/*      */         }
/*      */       } 
/*      */       
/*  560 */       if (boxIntersects(box, 15, 37, 42, 43)) {
/*  561 */         fillWithOutline(world, box, 21, 0, 37, 36, 0, 43, PRISMARINE, PRISMARINE, false);
/*  562 */         setAirAndWater(world, box, 21, 1, 37, 36, 14, 43);
/*  563 */         fillWithOutline(world, box, 21, 12, 37, 36, 12, 39, PRISMARINE, PRISMARINE, false);
/*      */         int i;
/*  565 */         for (i = 0; i < 4; i++) {
/*  566 */           fillWithOutline(world, box, 15 + i, i + 9, 43 - i, 42 - i, i + 9, 43 - i, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         }
/*      */         
/*  569 */         for (i = 21; i <= 36; i += 3)
/*  570 */           addBlock(world, ALSO_PRISMARINE_BRICKS, i, 13, 38, box); 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public static class CoreRoom
/*      */     extends Piece {
/*      */     public CoreRoom(Direction orientation, OceanMonumentGenerator.PieceSetting setting) {
/*  578 */       super(StructurePieceType.OCEAN_MONUMENT_CORE_ROOM, 1, orientation, setting, 2, 2, 2);
/*      */     }
/*      */     
/*      */     public CoreRoom(NbtCompound nbt) {
/*  582 */       super(StructurePieceType.OCEAN_MONUMENT_CORE_ROOM, nbt);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*  595 */       fillArea(world, chunkBox, 1, 8, 0, 14, 8, 14, PRISMARINE);
/*  596 */       int i = 7;
/*  597 */       BlockState blockState = PRISMARINE_BRICKS;
/*  598 */       fillWithOutline(world, chunkBox, 0, 7, 0, 0, 7, 15, blockState, blockState, false);
/*  599 */       fillWithOutline(world, chunkBox, 15, 7, 0, 15, 7, 15, blockState, blockState, false);
/*  600 */       fillWithOutline(world, chunkBox, 1, 7, 0, 15, 7, 0, blockState, blockState, false);
/*  601 */       fillWithOutline(world, chunkBox, 1, 7, 15, 14, 7, 15, blockState, blockState, false);
/*      */       
/*  603 */       for (i = 1; i <= 6; i++) {
/*  604 */         blockState = PRISMARINE_BRICKS;
/*  605 */         if (i == 2 || i == 6) {
/*  606 */           blockState = PRISMARINE;
/*      */         }
/*      */         
/*  609 */         for (int j = 0; j <= 15; j += 15) {
/*  610 */           fillWithOutline(world, chunkBox, j, i, 0, j, i, 1, blockState, blockState, false);
/*  611 */           fillWithOutline(world, chunkBox, j, i, 6, j, i, 9, blockState, blockState, false);
/*  612 */           fillWithOutline(world, chunkBox, j, i, 14, j, i, 15, blockState, blockState, false);
/*      */         } 
/*      */         
/*  615 */         fillWithOutline(world, chunkBox, 1, i, 0, 1, i, 0, blockState, blockState, false);
/*  616 */         fillWithOutline(world, chunkBox, 6, i, 0, 9, i, 0, blockState, blockState, false);
/*  617 */         fillWithOutline(world, chunkBox, 14, i, 0, 14, i, 0, blockState, blockState, false);
/*  618 */         fillWithOutline(world, chunkBox, 1, i, 15, 14, i, 15, blockState, blockState, false);
/*      */       } 
/*      */       
/*  621 */       fillWithOutline(world, chunkBox, 6, 3, 6, 9, 6, 9, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*  622 */       fillWithOutline(world, chunkBox, 7, 4, 7, 8, 5, 8, Blocks.GOLD_BLOCK.getDefaultState(), Blocks.GOLD_BLOCK.getDefaultState(), false);
/*      */       
/*  624 */       for (i = 3; i <= 6; i += 3) {
/*  625 */         for (int k = 6; k <= 9; k += 3) {
/*  626 */           addBlock(world, SEA_LANTERN, k, i, 6, chunkBox);
/*  627 */           addBlock(world, SEA_LANTERN, k, i, 9, chunkBox);
/*      */         } 
/*      */       } 
/*      */       
/*  631 */       fillWithOutline(world, chunkBox, 5, 1, 6, 5, 2, 6, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  632 */       fillWithOutline(world, chunkBox, 5, 1, 9, 5, 2, 9, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  633 */       fillWithOutline(world, chunkBox, 10, 1, 6, 10, 2, 6, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  634 */       fillWithOutline(world, chunkBox, 10, 1, 9, 10, 2, 9, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  635 */       fillWithOutline(world, chunkBox, 6, 1, 5, 6, 2, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  636 */       fillWithOutline(world, chunkBox, 9, 1, 5, 9, 2, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  637 */       fillWithOutline(world, chunkBox, 6, 1, 10, 6, 2, 10, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  638 */       fillWithOutline(world, chunkBox, 9, 1, 10, 9, 2, 10, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  639 */       fillWithOutline(world, chunkBox, 5, 2, 5, 5, 6, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  640 */       fillWithOutline(world, chunkBox, 5, 2, 10, 5, 6, 10, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  641 */       fillWithOutline(world, chunkBox, 10, 2, 5, 10, 6, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  642 */       fillWithOutline(world, chunkBox, 10, 2, 10, 10, 6, 10, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  643 */       fillWithOutline(world, chunkBox, 5, 7, 1, 5, 7, 6, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  644 */       fillWithOutline(world, chunkBox, 10, 7, 1, 10, 7, 6, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  645 */       fillWithOutline(world, chunkBox, 5, 7, 9, 5, 7, 14, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  646 */       fillWithOutline(world, chunkBox, 10, 7, 9, 10, 7, 14, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  647 */       fillWithOutline(world, chunkBox, 1, 7, 5, 6, 7, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  648 */       fillWithOutline(world, chunkBox, 1, 7, 10, 6, 7, 10, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  649 */       fillWithOutline(world, chunkBox, 9, 7, 5, 14, 7, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  650 */       fillWithOutline(world, chunkBox, 9, 7, 10, 14, 7, 10, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  651 */       fillWithOutline(world, chunkBox, 2, 1, 2, 2, 1, 3, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  652 */       fillWithOutline(world, chunkBox, 3, 1, 2, 3, 1, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  653 */       fillWithOutline(world, chunkBox, 13, 1, 2, 13, 1, 3, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  654 */       fillWithOutline(world, chunkBox, 12, 1, 2, 12, 1, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  655 */       fillWithOutline(world, chunkBox, 2, 1, 12, 2, 1, 13, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  656 */       fillWithOutline(world, chunkBox, 3, 1, 13, 3, 1, 13, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  657 */       fillWithOutline(world, chunkBox, 13, 1, 12, 13, 1, 13, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  658 */       fillWithOutline(world, chunkBox, 12, 1, 13, 12, 1, 13, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class DoubleXRoom extends Piece {
/*      */     public DoubleXRoom(Direction orientation, OceanMonumentGenerator.PieceSetting setting) {
/*  664 */       super(StructurePieceType.OCEAN_MONUMENT_DOUBLE_X_ROOM, 1, orientation, setting, 2, 1, 1);
/*      */     }
/*      */     
/*      */     public DoubleXRoom(NbtCompound nbt) {
/*  668 */       super(StructurePieceType.OCEAN_MONUMENT_DOUBLE_X_ROOM, nbt);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*  681 */       OceanMonumentGenerator.PieceSetting pieceSetting = this.setting.neighbors[Direction.EAST.getIndex()];
/*  682 */       OceanMonumentGenerator.PieceSetting pieceSetting2 = this.setting;
/*  683 */       if (this.setting.roomIndex / 25 > 0) {
/*  684 */         generateVerticalConnection(world, chunkBox, 8, 0, pieceSetting.neighborPresences[Direction.DOWN.getIndex()]);
/*  685 */         generateVerticalConnection(world, chunkBox, 0, 0, pieceSetting2.neighborPresences[Direction.DOWN.getIndex()]);
/*      */       } 
/*      */       
/*  688 */       if (pieceSetting2.neighbors[Direction.UP.getIndex()] == null) {
/*  689 */         fillArea(world, chunkBox, 1, 4, 1, 7, 4, 6, PRISMARINE);
/*      */       }
/*      */       
/*  692 */       if (pieceSetting.neighbors[Direction.UP.getIndex()] == null) {
/*  693 */         fillArea(world, chunkBox, 8, 4, 1, 14, 4, 6, PRISMARINE);
/*      */       }
/*      */       
/*  696 */       fillWithOutline(world, chunkBox, 0, 3, 0, 0, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  697 */       fillWithOutline(world, chunkBox, 15, 3, 0, 15, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  698 */       fillWithOutline(world, chunkBox, 1, 3, 0, 15, 3, 0, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  699 */       fillWithOutline(world, chunkBox, 1, 3, 7, 14, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  700 */       fillWithOutline(world, chunkBox, 0, 2, 0, 0, 2, 7, PRISMARINE, PRISMARINE, false);
/*  701 */       fillWithOutline(world, chunkBox, 15, 2, 0, 15, 2, 7, PRISMARINE, PRISMARINE, false);
/*  702 */       fillWithOutline(world, chunkBox, 1, 2, 0, 15, 2, 0, PRISMARINE, PRISMARINE, false);
/*  703 */       fillWithOutline(world, chunkBox, 1, 2, 7, 14, 2, 7, PRISMARINE, PRISMARINE, false);
/*  704 */       fillWithOutline(world, chunkBox, 0, 1, 0, 0, 1, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  705 */       fillWithOutline(world, chunkBox, 15, 1, 0, 15, 1, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  706 */       fillWithOutline(world, chunkBox, 1, 1, 0, 15, 1, 0, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  707 */       fillWithOutline(world, chunkBox, 1, 1, 7, 14, 1, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  708 */       fillWithOutline(world, chunkBox, 5, 1, 0, 10, 1, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  709 */       fillWithOutline(world, chunkBox, 6, 2, 0, 9, 2, 3, PRISMARINE, PRISMARINE, false);
/*  710 */       fillWithOutline(world, chunkBox, 5, 3, 0, 10, 3, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  711 */       addBlock(world, SEA_LANTERN, 6, 2, 3, chunkBox);
/*  712 */       addBlock(world, SEA_LANTERN, 9, 2, 3, chunkBox);
/*  713 */       if (pieceSetting2.neighborPresences[Direction.SOUTH.getIndex()]) {
/*  714 */         setAirAndWater(world, chunkBox, 3, 1, 0, 4, 2, 0);
/*      */       }
/*      */       
/*  717 */       if (pieceSetting2.neighborPresences[Direction.NORTH.getIndex()]) {
/*  718 */         setAirAndWater(world, chunkBox, 3, 1, 7, 4, 2, 7);
/*      */       }
/*      */       
/*  721 */       if (pieceSetting2.neighborPresences[Direction.WEST.getIndex()]) {
/*  722 */         setAirAndWater(world, chunkBox, 0, 1, 3, 0, 2, 4);
/*      */       }
/*      */       
/*  725 */       if (pieceSetting.neighborPresences[Direction.SOUTH.getIndex()]) {
/*  726 */         setAirAndWater(world, chunkBox, 11, 1, 0, 12, 2, 0);
/*      */       }
/*      */       
/*  729 */       if (pieceSetting.neighborPresences[Direction.NORTH.getIndex()]) {
/*  730 */         setAirAndWater(world, chunkBox, 11, 1, 7, 12, 2, 7);
/*      */       }
/*      */       
/*  733 */       if (pieceSetting.neighborPresences[Direction.EAST.getIndex()])
/*  734 */         setAirAndWater(world, chunkBox, 15, 1, 3, 15, 2, 4); 
/*      */     }
/*      */   }
/*      */   
/*      */   private static class DoubleXRoomFactory
/*      */     implements PieceFactory
/*      */   {
/*      */     public boolean canGenerate(OceanMonumentGenerator.PieceSetting setting) {
/*  742 */       return (setting.neighborPresences[Direction.EAST.getIndex()] && !(setting.neighbors[Direction.EAST.getIndex()]).used);
/*      */     }
/*      */ 
/*      */     
/*      */     public OceanMonumentGenerator.Piece generate(Direction direction, OceanMonumentGenerator.PieceSetting setting, Random random) {
/*  747 */       setting.used = true;
/*  748 */       (setting.neighbors[Direction.EAST.getIndex()]).used = true;
/*  749 */       return new OceanMonumentGenerator.DoubleXRoom(direction, setting);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class DoubleXYRoom extends Piece {
/*      */     public DoubleXYRoom(Direction orientation, OceanMonumentGenerator.PieceSetting setting) {
/*  755 */       super(StructurePieceType.OCEAN_MONUMENT_DOUBLE_X_Y_ROOM, 1, orientation, setting, 2, 2, 1);
/*      */     }
/*      */     
/*      */     public DoubleXYRoom(NbtCompound nbt) {
/*  759 */       super(StructurePieceType.OCEAN_MONUMENT_DOUBLE_X_Y_ROOM, nbt);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*  772 */       OceanMonumentGenerator.PieceSetting pieceSetting = this.setting.neighbors[Direction.EAST.getIndex()];
/*  773 */       OceanMonumentGenerator.PieceSetting pieceSetting2 = this.setting;
/*  774 */       OceanMonumentGenerator.PieceSetting pieceSetting3 = pieceSetting2.neighbors[Direction.UP.getIndex()];
/*  775 */       OceanMonumentGenerator.PieceSetting pieceSetting4 = pieceSetting.neighbors[Direction.UP.getIndex()];
/*  776 */       if (this.setting.roomIndex / 25 > 0) {
/*  777 */         generateVerticalConnection(world, chunkBox, 8, 0, pieceSetting.neighborPresences[Direction.DOWN.getIndex()]);
/*  778 */         generateVerticalConnection(world, chunkBox, 0, 0, pieceSetting2.neighborPresences[Direction.DOWN.getIndex()]);
/*      */       } 
/*      */       
/*  781 */       if (pieceSetting3.neighbors[Direction.UP.getIndex()] == null) {
/*  782 */         fillArea(world, chunkBox, 1, 8, 1, 7, 8, 6, PRISMARINE);
/*      */       }
/*      */       
/*  785 */       if (pieceSetting4.neighbors[Direction.UP.getIndex()] == null) {
/*  786 */         fillArea(world, chunkBox, 8, 8, 1, 14, 8, 6, PRISMARINE);
/*      */       }
/*      */       
/*  789 */       for (int i = 1; i <= 7; i++) {
/*  790 */         BlockState blockState = PRISMARINE_BRICKS;
/*  791 */         if (i == 2 || i == 6) {
/*  792 */           blockState = PRISMARINE;
/*      */         }
/*      */         
/*  795 */         fillWithOutline(world, chunkBox, 0, i, 0, 0, i, 7, blockState, blockState, false);
/*  796 */         fillWithOutline(world, chunkBox, 15, i, 0, 15, i, 7, blockState, blockState, false);
/*  797 */         fillWithOutline(world, chunkBox, 1, i, 0, 15, i, 0, blockState, blockState, false);
/*  798 */         fillWithOutline(world, chunkBox, 1, i, 7, 14, i, 7, blockState, blockState, false);
/*      */       } 
/*      */       
/*  801 */       fillWithOutline(world, chunkBox, 2, 1, 3, 2, 7, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  802 */       fillWithOutline(world, chunkBox, 3, 1, 2, 4, 7, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  803 */       fillWithOutline(world, chunkBox, 3, 1, 5, 4, 7, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  804 */       fillWithOutline(world, chunkBox, 13, 1, 3, 13, 7, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  805 */       fillWithOutline(world, chunkBox, 11, 1, 2, 12, 7, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  806 */       fillWithOutline(world, chunkBox, 11, 1, 5, 12, 7, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  807 */       fillWithOutline(world, chunkBox, 5, 1, 3, 5, 3, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  808 */       fillWithOutline(world, chunkBox, 10, 1, 3, 10, 3, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  809 */       fillWithOutline(world, chunkBox, 5, 7, 2, 10, 7, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  810 */       fillWithOutline(world, chunkBox, 5, 5, 2, 5, 7, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  811 */       fillWithOutline(world, chunkBox, 10, 5, 2, 10, 7, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  812 */       fillWithOutline(world, chunkBox, 5, 5, 5, 5, 7, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  813 */       fillWithOutline(world, chunkBox, 10, 5, 5, 10, 7, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  814 */       addBlock(world, PRISMARINE_BRICKS, 6, 6, 2, chunkBox);
/*  815 */       addBlock(world, PRISMARINE_BRICKS, 9, 6, 2, chunkBox);
/*  816 */       addBlock(world, PRISMARINE_BRICKS, 6, 6, 5, chunkBox);
/*  817 */       addBlock(world, PRISMARINE_BRICKS, 9, 6, 5, chunkBox);
/*  818 */       fillWithOutline(world, chunkBox, 5, 4, 3, 6, 4, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  819 */       fillWithOutline(world, chunkBox, 9, 4, 3, 10, 4, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  820 */       addBlock(world, SEA_LANTERN, 5, 4, 2, chunkBox);
/*  821 */       addBlock(world, SEA_LANTERN, 5, 4, 5, chunkBox);
/*  822 */       addBlock(world, SEA_LANTERN, 10, 4, 2, chunkBox);
/*  823 */       addBlock(world, SEA_LANTERN, 10, 4, 5, chunkBox);
/*  824 */       if (pieceSetting2.neighborPresences[Direction.SOUTH.getIndex()]) {
/*  825 */         setAirAndWater(world, chunkBox, 3, 1, 0, 4, 2, 0);
/*      */       }
/*      */       
/*  828 */       if (pieceSetting2.neighborPresences[Direction.NORTH.getIndex()]) {
/*  829 */         setAirAndWater(world, chunkBox, 3, 1, 7, 4, 2, 7);
/*      */       }
/*      */       
/*  832 */       if (pieceSetting2.neighborPresences[Direction.WEST.getIndex()]) {
/*  833 */         setAirAndWater(world, chunkBox, 0, 1, 3, 0, 2, 4);
/*      */       }
/*      */       
/*  836 */       if (pieceSetting.neighborPresences[Direction.SOUTH.getIndex()]) {
/*  837 */         setAirAndWater(world, chunkBox, 11, 1, 0, 12, 2, 0);
/*      */       }
/*      */       
/*  840 */       if (pieceSetting.neighborPresences[Direction.NORTH.getIndex()]) {
/*  841 */         setAirAndWater(world, chunkBox, 11, 1, 7, 12, 2, 7);
/*      */       }
/*      */       
/*  844 */       if (pieceSetting.neighborPresences[Direction.EAST.getIndex()]) {
/*  845 */         setAirAndWater(world, chunkBox, 15, 1, 3, 15, 2, 4);
/*      */       }
/*      */       
/*  848 */       if (pieceSetting3.neighborPresences[Direction.SOUTH.getIndex()]) {
/*  849 */         setAirAndWater(world, chunkBox, 3, 5, 0, 4, 6, 0);
/*      */       }
/*      */       
/*  852 */       if (pieceSetting3.neighborPresences[Direction.NORTH.getIndex()]) {
/*  853 */         setAirAndWater(world, chunkBox, 3, 5, 7, 4, 6, 7);
/*      */       }
/*      */       
/*  856 */       if (pieceSetting3.neighborPresences[Direction.WEST.getIndex()]) {
/*  857 */         setAirAndWater(world, chunkBox, 0, 5, 3, 0, 6, 4);
/*      */       }
/*      */       
/*  860 */       if (pieceSetting4.neighborPresences[Direction.SOUTH.getIndex()]) {
/*  861 */         setAirAndWater(world, chunkBox, 11, 5, 0, 12, 6, 0);
/*      */       }
/*      */       
/*  864 */       if (pieceSetting4.neighborPresences[Direction.NORTH.getIndex()]) {
/*  865 */         setAirAndWater(world, chunkBox, 11, 5, 7, 12, 6, 7);
/*      */       }
/*      */       
/*  868 */       if (pieceSetting4.neighborPresences[Direction.EAST.getIndex()])
/*  869 */         setAirAndWater(world, chunkBox, 15, 5, 3, 15, 6, 4); 
/*      */     }
/*      */   }
/*      */   
/*      */   private static class DoubleXYRoomFactory
/*      */     implements PieceFactory
/*      */   {
/*      */     public boolean canGenerate(OceanMonumentGenerator.PieceSetting setting) {
/*  877 */       if (setting.neighborPresences[Direction.EAST.getIndex()] && !(setting.neighbors[Direction.EAST.getIndex()]).used)
/*      */       {
/*  879 */         if (setting.neighborPresences[Direction.UP.getIndex()] && !(setting.neighbors[Direction.UP.getIndex()]).used) {
/*      */           
/*  881 */           OceanMonumentGenerator.PieceSetting pieceSetting = setting.neighbors[Direction.EAST.getIndex()];
/*  882 */           return (pieceSetting.neighborPresences[Direction.UP.getIndex()] && !(pieceSetting.neighbors[Direction.UP.getIndex()]).used);
/*      */         }  } 
/*  884 */       return false;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public OceanMonumentGenerator.Piece generate(Direction direction, OceanMonumentGenerator.PieceSetting setting, Random random) {
/*  890 */       setting.used = true;
/*  891 */       (setting.neighbors[Direction.EAST.getIndex()]).used = true;
/*  892 */       (setting.neighbors[Direction.UP.getIndex()]).used = true;
/*  893 */       ((setting.neighbors[Direction.EAST.getIndex()]).neighbors[Direction.UP.getIndex()]).used = true;
/*  894 */       return new OceanMonumentGenerator.DoubleXYRoom(direction, setting);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class DoubleYRoom extends Piece {
/*      */     public DoubleYRoom(Direction orientation, OceanMonumentGenerator.PieceSetting setting) {
/*  900 */       super(StructurePieceType.OCEAN_MONUMENT_DOUBLE_Y_ROOM, 1, orientation, setting, 1, 2, 1);
/*      */     }
/*      */     
/*      */     public DoubleYRoom(NbtCompound nbt) {
/*  904 */       super(StructurePieceType.OCEAN_MONUMENT_DOUBLE_Y_ROOM, nbt);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*  917 */       if (this.setting.roomIndex / 25 > 0) {
/*  918 */         generateVerticalConnection(world, chunkBox, 0, 0, this.setting.neighborPresences[Direction.DOWN.getIndex()]);
/*      */       }
/*      */       
/*  921 */       OceanMonumentGenerator.PieceSetting pieceSetting = this.setting.neighbors[Direction.UP.getIndex()];
/*  922 */       if (pieceSetting.neighbors[Direction.UP.getIndex()] == null) {
/*  923 */         fillArea(world, chunkBox, 1, 8, 1, 6, 8, 6, PRISMARINE);
/*      */       }
/*      */       
/*  926 */       fillWithOutline(world, chunkBox, 0, 4, 0, 0, 4, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  927 */       fillWithOutline(world, chunkBox, 7, 4, 0, 7, 4, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  928 */       fillWithOutline(world, chunkBox, 1, 4, 0, 6, 4, 0, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  929 */       fillWithOutline(world, chunkBox, 1, 4, 7, 6, 4, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  930 */       fillWithOutline(world, chunkBox, 2, 4, 1, 2, 4, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  931 */       fillWithOutline(world, chunkBox, 1, 4, 2, 1, 4, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  932 */       fillWithOutline(world, chunkBox, 5, 4, 1, 5, 4, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  933 */       fillWithOutline(world, chunkBox, 6, 4, 2, 6, 4, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  934 */       fillWithOutline(world, chunkBox, 2, 4, 5, 2, 4, 6, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  935 */       fillWithOutline(world, chunkBox, 1, 4, 5, 1, 4, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  936 */       fillWithOutline(world, chunkBox, 5, 4, 5, 5, 4, 6, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  937 */       fillWithOutline(world, chunkBox, 6, 4, 5, 6, 4, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  938 */       OceanMonumentGenerator.PieceSetting pieceSetting2 = this.setting;
/*      */       
/*  940 */       for (int i = 1; i <= 5; i += 4) {
/*  941 */         int j = 0;
/*  942 */         if (pieceSetting2.neighborPresences[Direction.SOUTH.getIndex()]) {
/*  943 */           fillWithOutline(world, chunkBox, 2, i, j, 2, i + 2, j, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  944 */           fillWithOutline(world, chunkBox, 5, i, j, 5, i + 2, j, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  945 */           fillWithOutline(world, chunkBox, 3, i + 2, j, 4, i + 2, j, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } else {
/*  947 */           fillWithOutline(world, chunkBox, 0, i, j, 7, i + 2, j, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  948 */           fillWithOutline(world, chunkBox, 0, i + 1, j, 7, i + 1, j, PRISMARINE, PRISMARINE, false);
/*      */         } 
/*      */         
/*  951 */         j = 7;
/*  952 */         if (pieceSetting2.neighborPresences[Direction.NORTH.getIndex()]) {
/*  953 */           fillWithOutline(world, chunkBox, 2, i, j, 2, i + 2, j, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  954 */           fillWithOutline(world, chunkBox, 5, i, j, 5, i + 2, j, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  955 */           fillWithOutline(world, chunkBox, 3, i + 2, j, 4, i + 2, j, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } else {
/*  957 */           fillWithOutline(world, chunkBox, 0, i, j, 7, i + 2, j, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  958 */           fillWithOutline(world, chunkBox, 0, i + 1, j, 7, i + 1, j, PRISMARINE, PRISMARINE, false);
/*      */         } 
/*      */         
/*  961 */         int k = 0;
/*  962 */         if (pieceSetting2.neighborPresences[Direction.WEST.getIndex()]) {
/*  963 */           fillWithOutline(world, chunkBox, k, i, 2, k, i + 2, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  964 */           fillWithOutline(world, chunkBox, k, i, 5, k, i + 2, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  965 */           fillWithOutline(world, chunkBox, k, i + 2, 3, k, i + 2, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } else {
/*  967 */           fillWithOutline(world, chunkBox, k, i, 0, k, i + 2, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  968 */           fillWithOutline(world, chunkBox, k, i + 1, 0, k, i + 1, 7, PRISMARINE, PRISMARINE, false);
/*      */         } 
/*      */         
/*  971 */         k = 7;
/*  972 */         if (pieceSetting2.neighborPresences[Direction.EAST.getIndex()]) {
/*  973 */           fillWithOutline(world, chunkBox, k, i, 2, k, i + 2, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  974 */           fillWithOutline(world, chunkBox, k, i, 5, k, i + 2, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  975 */           fillWithOutline(world, chunkBox, k, i + 2, 3, k, i + 2, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } else {
/*  977 */           fillWithOutline(world, chunkBox, k, i, 0, k, i + 2, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*  978 */           fillWithOutline(world, chunkBox, k, i + 1, 0, k, i + 1, 7, PRISMARINE, PRISMARINE, false);
/*      */         } 
/*      */         
/*  981 */         pieceSetting2 = pieceSetting;
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   private static class DoubleYRoomFactory
/*      */     implements PieceFactory {
/*      */     public boolean canGenerate(OceanMonumentGenerator.PieceSetting setting) {
/*  989 */       return (setting.neighborPresences[Direction.UP.getIndex()] && !(setting.neighbors[Direction.UP.getIndex()]).used);
/*      */     }
/*      */ 
/*      */     
/*      */     public OceanMonumentGenerator.Piece generate(Direction direction, OceanMonumentGenerator.PieceSetting setting, Random random) {
/*  994 */       setting.used = true;
/*  995 */       (setting.neighbors[Direction.UP.getIndex()]).used = true;
/*  996 */       return new OceanMonumentGenerator.DoubleYRoom(direction, setting);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class DoubleYZRoom extends Piece {
/*      */     public DoubleYZRoom(Direction orientation, OceanMonumentGenerator.PieceSetting setting) {
/* 1002 */       super(StructurePieceType.OCEAN_MONUMENT_DOUBLE_Y_Z_ROOM, 1, orientation, setting, 1, 2, 2);
/*      */     }
/*      */     
/*      */     public DoubleYZRoom(NbtCompound nbt) {
/* 1006 */       super(StructurePieceType.OCEAN_MONUMENT_DOUBLE_Y_Z_ROOM, nbt);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/* 1019 */       OceanMonumentGenerator.PieceSetting pieceSetting = this.setting.neighbors[Direction.NORTH.getIndex()];
/* 1020 */       OceanMonumentGenerator.PieceSetting pieceSetting2 = this.setting;
/* 1021 */       OceanMonumentGenerator.PieceSetting pieceSetting3 = pieceSetting.neighbors[Direction.UP.getIndex()];
/* 1022 */       OceanMonumentGenerator.PieceSetting pieceSetting4 = pieceSetting2.neighbors[Direction.UP.getIndex()];
/* 1023 */       if (this.setting.roomIndex / 25 > 0) {
/* 1024 */         generateVerticalConnection(world, chunkBox, 0, 8, pieceSetting.neighborPresences[Direction.DOWN.getIndex()]);
/* 1025 */         generateVerticalConnection(world, chunkBox, 0, 0, pieceSetting2.neighborPresences[Direction.DOWN.getIndex()]);
/*      */       } 
/*      */       
/* 1028 */       if (pieceSetting4.neighbors[Direction.UP.getIndex()] == null) {
/* 1029 */         fillArea(world, chunkBox, 1, 8, 1, 6, 8, 7, PRISMARINE);
/*      */       }
/*      */       
/* 1032 */       if (pieceSetting3.neighbors[Direction.UP.getIndex()] == null) {
/* 1033 */         fillArea(world, chunkBox, 1, 8, 8, 6, 8, 14, PRISMARINE);
/*      */       }
/*      */       int i;
/* 1036 */       for (i = 1; i <= 7; i++) {
/* 1037 */         BlockState blockState = PRISMARINE_BRICKS;
/* 1038 */         if (i == 2 || i == 6) {
/* 1039 */           blockState = PRISMARINE;
/*      */         }
/*      */         
/* 1042 */         fillWithOutline(world, chunkBox, 0, i, 0, 0, i, 15, blockState, blockState, false);
/* 1043 */         fillWithOutline(world, chunkBox, 7, i, 0, 7, i, 15, blockState, blockState, false);
/* 1044 */         fillWithOutline(world, chunkBox, 1, i, 0, 6, i, 0, blockState, blockState, false);
/* 1045 */         fillWithOutline(world, chunkBox, 1, i, 15, 6, i, 15, blockState, blockState, false);
/*      */       } 
/*      */       
/* 1048 */       for (i = 1; i <= 7; i++) {
/* 1049 */         BlockState blockState = DARK_PRISMARINE;
/* 1050 */         if (i == 2 || i == 6) {
/* 1051 */           blockState = SEA_LANTERN;
/*      */         }
/*      */         
/* 1054 */         fillWithOutline(world, chunkBox, 3, i, 7, 4, i, 8, blockState, blockState, false);
/*      */       } 
/*      */       
/* 1057 */       if (pieceSetting2.neighborPresences[Direction.SOUTH.getIndex()]) {
/* 1058 */         setAirAndWater(world, chunkBox, 3, 1, 0, 4, 2, 0);
/*      */       }
/*      */       
/* 1061 */       if (pieceSetting2.neighborPresences[Direction.EAST.getIndex()]) {
/* 1062 */         setAirAndWater(world, chunkBox, 7, 1, 3, 7, 2, 4);
/*      */       }
/*      */       
/* 1065 */       if (pieceSetting2.neighborPresences[Direction.WEST.getIndex()]) {
/* 1066 */         setAirAndWater(world, chunkBox, 0, 1, 3, 0, 2, 4);
/*      */       }
/*      */       
/* 1069 */       if (pieceSetting.neighborPresences[Direction.NORTH.getIndex()]) {
/* 1070 */         setAirAndWater(world, chunkBox, 3, 1, 15, 4, 2, 15);
/*      */       }
/*      */       
/* 1073 */       if (pieceSetting.neighborPresences[Direction.WEST.getIndex()]) {
/* 1074 */         setAirAndWater(world, chunkBox, 0, 1, 11, 0, 2, 12);
/*      */       }
/*      */       
/* 1077 */       if (pieceSetting.neighborPresences[Direction.EAST.getIndex()]) {
/* 1078 */         setAirAndWater(world, chunkBox, 7, 1, 11, 7, 2, 12);
/*      */       }
/*      */       
/* 1081 */       if (pieceSetting4.neighborPresences[Direction.SOUTH.getIndex()]) {
/* 1082 */         setAirAndWater(world, chunkBox, 3, 5, 0, 4, 6, 0);
/*      */       }
/*      */       
/* 1085 */       if (pieceSetting4.neighborPresences[Direction.EAST.getIndex()]) {
/* 1086 */         setAirAndWater(world, chunkBox, 7, 5, 3, 7, 6, 4);
/* 1087 */         fillWithOutline(world, chunkBox, 5, 4, 2, 6, 4, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 1088 */         fillWithOutline(world, chunkBox, 6, 1, 2, 6, 3, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 1089 */         fillWithOutline(world, chunkBox, 6, 1, 5, 6, 3, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       } 
/*      */       
/* 1092 */       if (pieceSetting4.neighborPresences[Direction.WEST.getIndex()]) {
/* 1093 */         setAirAndWater(world, chunkBox, 0, 5, 3, 0, 6, 4);
/* 1094 */         fillWithOutline(world, chunkBox, 1, 4, 2, 2, 4, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 1095 */         fillWithOutline(world, chunkBox, 1, 1, 2, 1, 3, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 1096 */         fillWithOutline(world, chunkBox, 1, 1, 5, 1, 3, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       } 
/*      */       
/* 1099 */       if (pieceSetting3.neighborPresences[Direction.NORTH.getIndex()]) {
/* 1100 */         setAirAndWater(world, chunkBox, 3, 5, 15, 4, 6, 15);
/*      */       }
/*      */       
/* 1103 */       if (pieceSetting3.neighborPresences[Direction.WEST.getIndex()]) {
/* 1104 */         setAirAndWater(world, chunkBox, 0, 5, 11, 0, 6, 12);
/* 1105 */         fillWithOutline(world, chunkBox, 1, 4, 10, 2, 4, 13, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 1106 */         fillWithOutline(world, chunkBox, 1, 1, 10, 1, 3, 10, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 1107 */         fillWithOutline(world, chunkBox, 1, 1, 13, 1, 3, 13, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       } 
/*      */       
/* 1110 */       if (pieceSetting3.neighborPresences[Direction.EAST.getIndex()]) {
/* 1111 */         setAirAndWater(world, chunkBox, 7, 5, 11, 7, 6, 12);
/* 1112 */         fillWithOutline(world, chunkBox, 5, 4, 10, 6, 4, 13, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 1113 */         fillWithOutline(world, chunkBox, 6, 1, 10, 6, 3, 10, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/* 1114 */         fillWithOutline(world, chunkBox, 6, 1, 13, 6, 3, 13, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   private static class DoubleYZRoomFactory
/*      */     implements PieceFactory {
/*      */     public boolean canGenerate(OceanMonumentGenerator.PieceSetting setting) {
/* 1122 */       if (setting.neighborPresences[Direction.NORTH.getIndex()] && !(setting.neighbors[Direction.NORTH.getIndex()]).used)
/*      */       {
/* 1124 */         if (setting.neighborPresences[Direction.UP.getIndex()] && !(setting.neighbors[Direction.UP.getIndex()]).used) {
/*      */           
/* 1126 */           OceanMonumentGenerator.PieceSetting pieceSetting = setting.neighbors[Direction.NORTH.getIndex()];
/* 1127 */           return (pieceSetting.neighborPresences[Direction.UP.getIndex()] && !(pieceSetting.neighbors[Direction.UP.getIndex()]).used);
/*      */         }  } 
/* 1129 */       return false;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public OceanMonumentGenerator.Piece generate(Direction direction, OceanMonumentGenerator.PieceSetting setting, Random random) {
/* 1135 */       setting.used = true;
/* 1136 */       (setting.neighbors[Direction.NORTH.getIndex()]).used = true;
/* 1137 */       (setting.neighbors[Direction.UP.getIndex()]).used = true;
/* 1138 */       ((setting.neighbors[Direction.NORTH.getIndex()]).neighbors[Direction.UP.getIndex()]).used = true;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1947 */       return new OceanMonumentGenerator.DoubleYZRoom(direction, setting);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class DoubleZRoom extends Piece {
/*      */     public DoubleZRoom(Direction orientation, OceanMonumentGenerator.PieceSetting setting) {
/*      */       super(StructurePieceType.OCEAN_MONUMENT_DOUBLE_Z_ROOM, 1, orientation, setting, 1, 1, 2);
/*      */     }
/*      */     
/*      */     public DoubleZRoom(NbtCompound nbt) {
/*      */       super(StructurePieceType.OCEAN_MONUMENT_DOUBLE_Z_ROOM, nbt);
/*      */     }
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*      */       OceanMonumentGenerator.PieceSetting pieceSetting = this.setting.neighbors[Direction.NORTH.getIndex()];
/*      */       OceanMonumentGenerator.PieceSetting pieceSetting2 = this.setting;
/*      */       if (this.setting.roomIndex / 25 > 0) {
/*      */         generateVerticalConnection(world, chunkBox, 0, 8, pieceSetting.neighborPresences[Direction.DOWN.getIndex()]);
/*      */         generateVerticalConnection(world, chunkBox, 0, 0, pieceSetting2.neighborPresences[Direction.DOWN.getIndex()]);
/*      */       } 
/*      */       if (pieceSetting2.neighbors[Direction.UP.getIndex()] == null)
/*      */         fillArea(world, chunkBox, 1, 4, 1, 6, 4, 7, PRISMARINE); 
/*      */       if (pieceSetting.neighbors[Direction.UP.getIndex()] == null)
/*      */         fillArea(world, chunkBox, 1, 4, 8, 6, 4, 14, PRISMARINE); 
/*      */       fillWithOutline(world, chunkBox, 0, 3, 0, 0, 3, 15, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 7, 3, 0, 7, 3, 15, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 1, 3, 0, 7, 3, 0, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 1, 3, 15, 6, 3, 15, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 0, 2, 0, 0, 2, 15, PRISMARINE, PRISMARINE, false);
/*      */       fillWithOutline(world, chunkBox, 7, 2, 0, 7, 2, 15, PRISMARINE, PRISMARINE, false);
/*      */       fillWithOutline(world, chunkBox, 1, 2, 0, 7, 2, 0, PRISMARINE, PRISMARINE, false);
/*      */       fillWithOutline(world, chunkBox, 1, 2, 15, 6, 2, 15, PRISMARINE, PRISMARINE, false);
/*      */       fillWithOutline(world, chunkBox, 0, 1, 0, 0, 1, 15, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 7, 1, 0, 7, 1, 15, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 1, 1, 0, 7, 1, 0, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 1, 1, 15, 6, 1, 15, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 1, 1, 1, 1, 1, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 6, 1, 1, 6, 1, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 1, 3, 1, 1, 3, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 6, 3, 1, 6, 3, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 1, 1, 13, 1, 1, 14, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 6, 1, 13, 6, 1, 14, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 1, 3, 13, 1, 3, 14, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 6, 3, 13, 6, 3, 14, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 2, 1, 6, 2, 3, 6, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 5, 1, 6, 5, 3, 6, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 2, 1, 9, 2, 3, 9, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 5, 1, 9, 5, 3, 9, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 3, 2, 6, 4, 2, 6, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 3, 2, 9, 4, 2, 9, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 2, 2, 7, 2, 2, 8, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 5, 2, 7, 5, 2, 8, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       addBlock(world, SEA_LANTERN, 2, 2, 5, chunkBox);
/*      */       addBlock(world, SEA_LANTERN, 5, 2, 5, chunkBox);
/*      */       addBlock(world, SEA_LANTERN, 2, 2, 10, chunkBox);
/*      */       addBlock(world, SEA_LANTERN, 5, 2, 10, chunkBox);
/*      */       addBlock(world, PRISMARINE_BRICKS, 2, 3, 5, chunkBox);
/*      */       addBlock(world, PRISMARINE_BRICKS, 5, 3, 5, chunkBox);
/*      */       addBlock(world, PRISMARINE_BRICKS, 2, 3, 10, chunkBox);
/*      */       addBlock(world, PRISMARINE_BRICKS, 5, 3, 10, chunkBox);
/*      */       if (pieceSetting2.neighborPresences[Direction.SOUTH.getIndex()])
/*      */         setAirAndWater(world, chunkBox, 3, 1, 0, 4, 2, 0); 
/*      */       if (pieceSetting2.neighborPresences[Direction.EAST.getIndex()])
/*      */         setAirAndWater(world, chunkBox, 7, 1, 3, 7, 2, 4); 
/*      */       if (pieceSetting2.neighborPresences[Direction.WEST.getIndex()])
/*      */         setAirAndWater(world, chunkBox, 0, 1, 3, 0, 2, 4); 
/*      */       if (pieceSetting.neighborPresences[Direction.NORTH.getIndex()])
/*      */         setAirAndWater(world, chunkBox, 3, 1, 15, 4, 2, 15); 
/*      */       if (pieceSetting.neighborPresences[Direction.WEST.getIndex()])
/*      */         setAirAndWater(world, chunkBox, 0, 1, 11, 0, 2, 12); 
/*      */       if (pieceSetting.neighborPresences[Direction.EAST.getIndex()])
/*      */         setAirAndWater(world, chunkBox, 7, 1, 11, 7, 2, 12); 
/*      */     }
/*      */   }
/*      */   
/*      */   private static class DoubleZRoomFactory implements PieceFactory {
/*      */     public boolean canGenerate(OceanMonumentGenerator.PieceSetting setting) {
/*      */       return (setting.neighborPresences[Direction.NORTH.getIndex()] && !(setting.neighbors[Direction.NORTH.getIndex()]).used);
/*      */     }
/*      */     
/*      */     public OceanMonumentGenerator.Piece generate(Direction direction, OceanMonumentGenerator.PieceSetting setting, Random random) {
/*      */       OceanMonumentGenerator.PieceSetting pieceSetting = setting;
/*      */       if (!setting.neighborPresences[Direction.NORTH.getIndex()] || (setting.neighbors[Direction.NORTH.getIndex()]).used)
/*      */         pieceSetting = setting.neighbors[Direction.SOUTH.getIndex()]; 
/*      */       pieceSetting.used = true;
/*      */       (pieceSetting.neighbors[Direction.NORTH.getIndex()]).used = true;
/*      */       return new OceanMonumentGenerator.DoubleZRoom(direction, pieceSetting);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class Entry extends Piece {
/*      */     public Entry(Direction orientation, OceanMonumentGenerator.PieceSetting setting) {
/*      */       super(StructurePieceType.OCEAN_MONUMENT_ENTRY_ROOM, 1, orientation, setting, 1, 1, 1);
/*      */     }
/*      */     
/*      */     public Entry(NbtCompound nbt) {
/*      */       super(StructurePieceType.OCEAN_MONUMENT_ENTRY_ROOM, nbt);
/*      */     }
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*      */       fillWithOutline(world, chunkBox, 0, 3, 0, 2, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 5, 3, 0, 7, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 0, 2, 0, 1, 2, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 6, 2, 0, 7, 2, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 0, 1, 0, 0, 1, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 7, 1, 0, 7, 1, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 0, 1, 7, 7, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 1, 1, 0, 2, 3, 0, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 5, 1, 0, 6, 3, 0, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       if (this.setting.neighborPresences[Direction.NORTH.getIndex()])
/*      */         setAirAndWater(world, chunkBox, 3, 1, 7, 4, 2, 7); 
/*      */       if (this.setting.neighborPresences[Direction.WEST.getIndex()])
/*      */         setAirAndWater(world, chunkBox, 0, 1, 3, 1, 2, 4); 
/*      */       if (this.setting.neighborPresences[Direction.EAST.getIndex()])
/*      */         setAirAndWater(world, chunkBox, 6, 1, 3, 7, 2, 4); 
/*      */     }
/*      */   }
/*      */   
/*      */   public static class Penthouse extends Piece {
/*      */     public Penthouse(Direction orientation, BlockBox box) {
/*      */       super(StructurePieceType.OCEAN_MONUMENT_PENTHOUSE, orientation, 1, box);
/*      */     }
/*      */     
/*      */     public Penthouse(NbtCompound nbt) {
/*      */       super(StructurePieceType.OCEAN_MONUMENT_PENTHOUSE, nbt);
/*      */     }
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*      */       fillWithOutline(world, chunkBox, 2, -1, 2, 11, -1, 11, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 0, -1, 0, 1, -1, 11, PRISMARINE, PRISMARINE, false);
/*      */       fillWithOutline(world, chunkBox, 12, -1, 0, 13, -1, 11, PRISMARINE, PRISMARINE, false);
/*      */       fillWithOutline(world, chunkBox, 2, -1, 0, 11, -1, 1, PRISMARINE, PRISMARINE, false);
/*      */       fillWithOutline(world, chunkBox, 2, -1, 12, 11, -1, 13, PRISMARINE, PRISMARINE, false);
/*      */       fillWithOutline(world, chunkBox, 0, 0, 0, 0, 0, 13, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 13, 0, 0, 13, 0, 13, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 1, 0, 0, 12, 0, 0, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 1, 0, 13, 12, 0, 13, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       int i;
/*      */       for (i = 2; i <= 11; i += 3) {
/*      */         addBlock(world, SEA_LANTERN, 0, 0, i, chunkBox);
/*      */         addBlock(world, SEA_LANTERN, 13, 0, i, chunkBox);
/*      */         addBlock(world, SEA_LANTERN, i, 0, 0, chunkBox);
/*      */       } 
/*      */       fillWithOutline(world, chunkBox, 2, 0, 3, 4, 0, 9, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 9, 0, 3, 11, 0, 9, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 4, 0, 9, 9, 0, 11, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       addBlock(world, PRISMARINE_BRICKS, 5, 0, 8, chunkBox);
/*      */       addBlock(world, PRISMARINE_BRICKS, 8, 0, 8, chunkBox);
/*      */       addBlock(world, PRISMARINE_BRICKS, 10, 0, 10, chunkBox);
/*      */       addBlock(world, PRISMARINE_BRICKS, 3, 0, 10, chunkBox);
/*      */       fillWithOutline(world, chunkBox, 3, 0, 3, 3, 0, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */       fillWithOutline(world, chunkBox, 10, 0, 3, 10, 0, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */       fillWithOutline(world, chunkBox, 6, 0, 10, 7, 0, 10, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */       i = 3;
/*      */       for (int j = 0; j < 2; j++) {
/*      */         for (int k = 2; k <= 8; k += 3)
/*      */           fillWithOutline(world, chunkBox, i, 0, k, i, 2, k, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false); 
/*      */         i = 10;
/*      */       } 
/*      */       fillWithOutline(world, chunkBox, 5, 0, 10, 5, 2, 10, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 8, 0, 10, 8, 2, 10, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 6, -1, 7, 7, -1, 8, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */       setAirAndWater(world, chunkBox, 6, -1, 3, 7, -1, 4);
/*      */       spawnElderGuardian(world, chunkBox, 6, 1, 6);
/*      */     }
/*      */   }
/*      */   
/*      */   protected static abstract class Piece extends StructurePiece {
/*      */     protected static final BlockState PRISMARINE = Blocks.PRISMARINE.getDefaultState();
/*      */     protected static final BlockState PRISMARINE_BRICKS = Blocks.PRISMARINE_BRICKS.getDefaultState();
/*      */     protected static final BlockState DARK_PRISMARINE = Blocks.DARK_PRISMARINE.getDefaultState();
/*      */     protected static final BlockState ALSO_PRISMARINE_BRICKS = PRISMARINE_BRICKS;
/*      */     protected static final BlockState SEA_LANTERN = Blocks.SEA_LANTERN.getDefaultState();
/*      */     protected static final boolean field_31607 = true;
/*      */     protected static final BlockState WATER = Blocks.WATER.getDefaultState();
/*      */     protected static final Set<Block> ICE_BLOCKS = (Set<Block>)ImmutableSet.builder().add(Blocks.ICE).add(Blocks.PACKED_ICE).add(Blocks.BLUE_ICE).add(WATER.getBlock()).build();
/*      */     protected static final int BASE_SIZE_X = 8;
/*      */     protected static final int BASE_SIZE_Z = 8;
/*      */     protected static final int BASE_SIZE_Y = 4;
/*      */     protected static final int PIECE_GRID_SIZE_X = 5;
/*      */     protected static final int PIECE_GRID_SIZE_Z = 5;
/*      */     protected static final int PIECE_GRID_SIZE_Y = 3;
/*      */     protected static final int LEVEL_TWO_INDEX_BOUND = 25;
/*      */     protected static final int LEVEL_THREE_INDEX_BOUND = 75;
/*      */     protected static final int TWO_ZERO_ZERO_INDEX = getIndex(2, 0, 0);
/*      */     protected static final int TWO_TWO_ZERO_INDEX = getIndex(2, 2, 0);
/*      */     protected static final int ZERO_ONE_ZERO_INDEX = getIndex(0, 1, 0);
/*      */     protected static final int FOUR_ONE_ZERO_INDEX = getIndex(4, 1, 0);
/*      */     protected static final int WING_ROOM_A = 1001;
/*      */     protected static final int WING_ROOM_B = 1002;
/*      */     protected static final int CORE_ROOM = 1003;
/*      */     protected OceanMonumentGenerator.PieceSetting setting;
/*      */     
/*      */     protected static int getIndex(int x, int y, int z) {
/*      */       return y * 25 + z * 5 + x;
/*      */     }
/*      */     
/*      */     public Piece(StructurePieceType type, Direction orientation, int length, BlockBox box) {
/*      */       super(type, length, box);
/*      */       setOrientation(orientation);
/*      */     }
/*      */     
/*      */     protected Piece(StructurePieceType type, int length, Direction orientation, OceanMonumentGenerator.PieceSetting setting, int x, int y, int z) {
/*      */       super(type, length, createBox(orientation, setting, x, y, z));
/*      */       setOrientation(orientation);
/*      */       this.setting = setting;
/*      */     }
/*      */     
/*      */     private static BlockBox createBox(Direction orientation, OceanMonumentGenerator.PieceSetting setting, int x, int y, int z) {
/*      */       int i = setting.roomIndex;
/*      */       int j = i % 5;
/*      */       int k = i / 5 % 5;
/*      */       int l = i / 25;
/*      */       BlockBox blockBox = createBox(0, 0, 0, orientation, x * 8, y * 4, z * 8);
/*      */       switch (OceanMonumentGenerator.null.field_14467[orientation.ordinal()]) {
/*      */         case 1:
/*      */           blockBox.move(j * 8, l * 4, -(k + z) * 8 + 1);
/*      */           return blockBox;
/*      */         case 2:
/*      */           blockBox.move(j * 8, l * 4, k * 8);
/*      */           return blockBox;
/*      */         case 3:
/*      */           blockBox.move(-(k + z) * 8 + 1, l * 4, j * 8);
/*      */           return blockBox;
/*      */       } 
/*      */       blockBox.move(k * 8, l * 4, j * 8);
/*      */       return blockBox;
/*      */     }
/*      */     
/*      */     public Piece(StructurePieceType structurePieceType, NbtCompound nbtCompound) {
/*      */       super(structurePieceType, nbtCompound);
/*      */     }
/*      */     
/*      */     protected void writeNbt(StructureContext context, NbtCompound nbt) {}
/*      */     
/*      */     protected void setAirAndWater(StructureWorldAccess world, BlockBox box, int x, int y, int z, int width, int height, int depth) {
/*      */       for (int i = y; i <= height; i++) {
/*      */         for (int j = x; j <= width; j++) {
/*      */           for (int k = z; k <= depth; k++) {
/*      */             BlockState blockState = getBlockAt((BlockView)world, j, i, k, box);
/*      */             if (!ICE_BLOCKS.contains(blockState.getBlock()))
/*      */               if (applyYTransform(i) >= world.getSeaLevel() && blockState != WATER) {
/*      */                 addBlock(world, Blocks.AIR.getDefaultState(), j, i, k, box);
/*      */               } else {
/*      */                 addBlock(world, WATER, j, i, k, box);
/*      */               }  
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     }
/*      */     
/*      */     protected void generateVerticalConnection(StructureWorldAccess world, BlockBox box, int x, int z, boolean neighbor) {
/*      */       if (neighbor) {
/*      */         fillWithOutline(world, box, x + 0, 0, z + 0, x + 2, 0, z + 8 - 1, PRISMARINE, PRISMARINE, false);
/*      */         fillWithOutline(world, box, x + 5, 0, z + 0, x + 8 - 1, 0, z + 8 - 1, PRISMARINE, PRISMARINE, false);
/*      */         fillWithOutline(world, box, x + 3, 0, z + 0, x + 4, 0, z + 2, PRISMARINE, PRISMARINE, false);
/*      */         fillWithOutline(world, box, x + 3, 0, z + 5, x + 4, 0, z + 8 - 1, PRISMARINE, PRISMARINE, false);
/*      */         fillWithOutline(world, box, x + 3, 0, z + 2, x + 4, 0, z + 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, box, x + 3, 0, z + 5, x + 4, 0, z + 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, box, x + 2, 0, z + 3, x + 2, 0, z + 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, box, x + 5, 0, z + 3, x + 5, 0, z + 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       } else {
/*      */         fillWithOutline(world, box, x + 0, 0, z + 0, x + 8 - 1, 0, z + 8 - 1, PRISMARINE, PRISMARINE, false);
/*      */       } 
/*      */     }
/*      */     
/*      */     protected void fillArea(StructureWorldAccess world, BlockBox box, int x, int y, int z, int width, int height, int depth, BlockState state) {
/*      */       for (int i = y; i <= height; i++) {
/*      */         for (int j = x; j <= width; j++) {
/*      */           for (int k = z; k <= depth; k++) {
/*      */             if (getBlockAt((BlockView)world, j, i, k, box) == WATER)
/*      */               addBlock(world, state, j, i, k, box); 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     }
/*      */     
/*      */     protected boolean boxIntersects(BlockBox box, int x1, int z1, int x2, int z2) {
/*      */       int i = applyXTransform(x1, z1);
/*      */       int j = applyZTransform(x1, z1);
/*      */       int k = applyXTransform(x2, z2);
/*      */       int l = applyZTransform(x2, z2);
/*      */       return box.intersectsXZ(Math.min(i, k), Math.min(j, l), Math.max(i, k), Math.max(j, l));
/*      */     }
/*      */     
/*      */     protected void spawnElderGuardian(StructureWorldAccess world, BlockBox box, int x, int y, int z) {
/*      */       BlockPos.Mutable mutable = offsetPos(x, y, z);
/*      */       if (box.contains((Vec3i)mutable)) {
/*      */         ElderGuardianEntity elderGuardianEntity = (ElderGuardianEntity)EntityType.ELDER_GUARDIAN.create((World)world.toServerWorld(), SpawnReason.STRUCTURE);
/*      */         if (elderGuardianEntity != null) {
/*      */           elderGuardianEntity.heal(elderGuardianEntity.getMaxHealth());
/*      */           elderGuardianEntity.refreshPositionAndAngles(mutable.getX() + 0.5D, mutable.getY(), mutable.getZ() + 0.5D, 0.0F, 0.0F);
/*      */           elderGuardianEntity.initialize((ServerWorldAccess)world, world.getLocalDifficulty(elderGuardianEntity.getBlockPos()), SpawnReason.STRUCTURE, null);
/*      */           world.spawnEntityAndPassengers((Entity)elderGuardianEntity);
/*      */         } 
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   private static class PieceSetting {
/*      */     final int roomIndex;
/*      */     final PieceSetting[] neighbors;
/*      */     final boolean[] neighborPresences;
/*      */     boolean used;
/*      */     boolean entrance;
/*      */     private int entranceDistance;
/*      */     
/*      */     public PieceSetting(int index) {
/*      */       this.neighbors = new PieceSetting[6];
/*      */       this.neighborPresences = new boolean[6];
/*      */       this.roomIndex = index;
/*      */     }
/*      */     
/*      */     public void setNeighbor(Direction orientation, PieceSetting setting) {
/*      */       this.neighbors[orientation.getIndex()] = setting;
/*      */       setting.neighbors[orientation.getOpposite().getIndex()] = this;
/*      */     }
/*      */     
/*      */     public void checkNeighborStates() {
/*      */       for (int i = 0; i < 6; i++)
/*      */         this.neighborPresences[i] = (this.neighbors[i] != null); 
/*      */     }
/*      */     
/*      */     public boolean hasEntranceConnection(int distance) {
/*      */       if (this.entrance)
/*      */         return true; 
/*      */       this.entranceDistance = distance;
/*      */       for (int i = 0; i < 6; i++) {
/*      */         if (this.neighbors[i] != null && this.neighborPresences[i])
/*      */           if ((this.neighbors[i]).entranceDistance != distance && this.neighbors[i].hasEntranceConnection(distance))
/*      */             return true;  
/*      */       } 
/*      */       return false;
/*      */     }
/*      */     
/*      */     public boolean isAboveLevelThree() {
/*      */       return (this.roomIndex >= 75);
/*      */     }
/*      */     
/*      */     public int countNeighbors() {
/*      */       int i = 0;
/*      */       for (int j = 0; j < 6; j++) {
/*      */         if (this.neighborPresences[j])
/*      */           i++; 
/*      */       } 
/*      */       return i;
/*      */     }
/*      */   }
/*      */   
/*      */   public static class SimpleRoom extends Piece {
/*      */     private int roomType;
/*      */     
/*      */     public SimpleRoom(Direction orientation, OceanMonumentGenerator.PieceSetting setting, Random random) {
/*      */       super(StructurePieceType.OCEAN_MONUMENT_SIMPLE_ROOM, 1, orientation, setting, 1, 1, 1);
/*      */       this.roomType = random.nextInt(3);
/*      */     }
/*      */     
/*      */     public SimpleRoom(NbtCompound nbt) {
/*      */       super(StructurePieceType.OCEAN_MONUMENT_SIMPLE_ROOM, nbt);
/*      */     }
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*      */       if (this.setting.roomIndex / 25 > 0)
/*      */         generateVerticalConnection(world, chunkBox, 0, 0, this.setting.neighborPresences[Direction.DOWN.getIndex()]); 
/*      */       if (this.setting.neighbors[Direction.UP.getIndex()] == null)
/*      */         fillArea(world, chunkBox, 1, 4, 1, 6, 4, 6, PRISMARINE); 
/*      */       boolean bl = (this.roomType != 0 && random.nextBoolean() && !this.setting.neighborPresences[Direction.DOWN.getIndex()] && !this.setting.neighborPresences[Direction.UP.getIndex()] && this.setting.countNeighbors() > 1);
/*      */       if (this.roomType == 0) {
/*      */         fillWithOutline(world, chunkBox, 0, 1, 0, 2, 1, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 0, 3, 0, 2, 3, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 0, 2, 0, 0, 2, 2, PRISMARINE, PRISMARINE, false);
/*      */         fillWithOutline(world, chunkBox, 1, 2, 0, 2, 2, 0, PRISMARINE, PRISMARINE, false);
/*      */         addBlock(world, SEA_LANTERN, 1, 2, 1, chunkBox);
/*      */         fillWithOutline(world, chunkBox, 5, 1, 0, 7, 1, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 5, 3, 0, 7, 3, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 7, 2, 0, 7, 2, 2, PRISMARINE, PRISMARINE, false);
/*      */         fillWithOutline(world, chunkBox, 5, 2, 0, 6, 2, 0, PRISMARINE, PRISMARINE, false);
/*      */         addBlock(world, SEA_LANTERN, 6, 2, 1, chunkBox);
/*      */         fillWithOutline(world, chunkBox, 0, 1, 5, 2, 1, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 0, 3, 5, 2, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 0, 2, 5, 0, 2, 7, PRISMARINE, PRISMARINE, false);
/*      */         fillWithOutline(world, chunkBox, 1, 2, 7, 2, 2, 7, PRISMARINE, PRISMARINE, false);
/*      */         addBlock(world, SEA_LANTERN, 1, 2, 6, chunkBox);
/*      */         fillWithOutline(world, chunkBox, 5, 1, 5, 7, 1, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 5, 3, 5, 7, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 7, 2, 5, 7, 2, 7, PRISMARINE, PRISMARINE, false);
/*      */         fillWithOutline(world, chunkBox, 5, 2, 7, 6, 2, 7, PRISMARINE, PRISMARINE, false);
/*      */         addBlock(world, SEA_LANTERN, 6, 2, 6, chunkBox);
/*      */         if (this.setting.neighborPresences[Direction.SOUTH.getIndex()]) {
/*      */           fillWithOutline(world, chunkBox, 3, 3, 0, 4, 3, 0, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } else {
/*      */           fillWithOutline(world, chunkBox, 3, 3, 0, 4, 3, 1, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */           fillWithOutline(world, chunkBox, 3, 2, 0, 4, 2, 0, PRISMARINE, PRISMARINE, false);
/*      */           fillWithOutline(world, chunkBox, 3, 1, 0, 4, 1, 1, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } 
/*      */         if (this.setting.neighborPresences[Direction.NORTH.getIndex()]) {
/*      */           fillWithOutline(world, chunkBox, 3, 3, 7, 4, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } else {
/*      */           fillWithOutline(world, chunkBox, 3, 3, 6, 4, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */           fillWithOutline(world, chunkBox, 3, 2, 7, 4, 2, 7, PRISMARINE, PRISMARINE, false);
/*      */           fillWithOutline(world, chunkBox, 3, 1, 6, 4, 1, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } 
/*      */         if (this.setting.neighborPresences[Direction.WEST.getIndex()]) {
/*      */           fillWithOutline(world, chunkBox, 0, 3, 3, 0, 3, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } else {
/*      */           fillWithOutline(world, chunkBox, 0, 3, 3, 1, 3, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */           fillWithOutline(world, chunkBox, 0, 2, 3, 0, 2, 4, PRISMARINE, PRISMARINE, false);
/*      */           fillWithOutline(world, chunkBox, 0, 1, 3, 1, 1, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } 
/*      */         if (this.setting.neighborPresences[Direction.EAST.getIndex()]) {
/*      */           fillWithOutline(world, chunkBox, 7, 3, 3, 7, 3, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } else {
/*      */           fillWithOutline(world, chunkBox, 6, 3, 3, 7, 3, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */           fillWithOutline(world, chunkBox, 7, 2, 3, 7, 2, 4, PRISMARINE, PRISMARINE, false);
/*      */           fillWithOutline(world, chunkBox, 6, 1, 3, 7, 1, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } 
/*      */       } else if (this.roomType == 1) {
/*      */         fillWithOutline(world, chunkBox, 2, 1, 2, 2, 3, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 2, 1, 5, 2, 3, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 5, 1, 5, 5, 3, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 5, 1, 2, 5, 3, 2, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         addBlock(world, SEA_LANTERN, 2, 2, 2, chunkBox);
/*      */         addBlock(world, SEA_LANTERN, 2, 2, 5, chunkBox);
/*      */         addBlock(world, SEA_LANTERN, 5, 2, 5, chunkBox);
/*      */         addBlock(world, SEA_LANTERN, 5, 2, 2, chunkBox);
/*      */         fillWithOutline(world, chunkBox, 0, 1, 0, 1, 3, 0, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 0, 1, 1, 0, 3, 1, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 0, 1, 7, 1, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 0, 1, 6, 0, 3, 6, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 6, 1, 7, 7, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 7, 1, 6, 7, 3, 6, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 6, 1, 0, 7, 3, 0, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 7, 1, 1, 7, 3, 1, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         addBlock(world, PRISMARINE, 1, 2, 0, chunkBox);
/*      */         addBlock(world, PRISMARINE, 0, 2, 1, chunkBox);
/*      */         addBlock(world, PRISMARINE, 1, 2, 7, chunkBox);
/*      */         addBlock(world, PRISMARINE, 0, 2, 6, chunkBox);
/*      */         addBlock(world, PRISMARINE, 6, 2, 7, chunkBox);
/*      */         addBlock(world, PRISMARINE, 7, 2, 6, chunkBox);
/*      */         addBlock(world, PRISMARINE, 6, 2, 0, chunkBox);
/*      */         addBlock(world, PRISMARINE, 7, 2, 1, chunkBox);
/*      */         if (!this.setting.neighborPresences[Direction.SOUTH.getIndex()]) {
/*      */           fillWithOutline(world, chunkBox, 1, 3, 0, 6, 3, 0, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */           fillWithOutline(world, chunkBox, 1, 2, 0, 6, 2, 0, PRISMARINE, PRISMARINE, false);
/*      */           fillWithOutline(world, chunkBox, 1, 1, 0, 6, 1, 0, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } 
/*      */         if (!this.setting.neighborPresences[Direction.NORTH.getIndex()]) {
/*      */           fillWithOutline(world, chunkBox, 1, 3, 7, 6, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */           fillWithOutline(world, chunkBox, 1, 2, 7, 6, 2, 7, PRISMARINE, PRISMARINE, false);
/*      */           fillWithOutline(world, chunkBox, 1, 1, 7, 6, 1, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } 
/*      */         if (!this.setting.neighborPresences[Direction.WEST.getIndex()]) {
/*      */           fillWithOutline(world, chunkBox, 0, 3, 1, 0, 3, 6, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */           fillWithOutline(world, chunkBox, 0, 2, 1, 0, 2, 6, PRISMARINE, PRISMARINE, false);
/*      */           fillWithOutline(world, chunkBox, 0, 1, 1, 0, 1, 6, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } 
/*      */         if (!this.setting.neighborPresences[Direction.EAST.getIndex()]) {
/*      */           fillWithOutline(world, chunkBox, 7, 3, 1, 7, 3, 6, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */           fillWithOutline(world, chunkBox, 7, 2, 1, 7, 2, 6, PRISMARINE, PRISMARINE, false);
/*      */           fillWithOutline(world, chunkBox, 7, 1, 1, 7, 1, 6, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         } 
/*      */       } else if (this.roomType == 2) {
/*      */         fillWithOutline(world, chunkBox, 0, 1, 0, 0, 1, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 7, 1, 0, 7, 1, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 1, 1, 0, 6, 1, 0, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 1, 1, 7, 6, 1, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 0, 2, 0, 0, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */         fillWithOutline(world, chunkBox, 7, 2, 0, 7, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */         fillWithOutline(world, chunkBox, 1, 2, 0, 6, 2, 0, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */         fillWithOutline(world, chunkBox, 1, 2, 7, 6, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */         fillWithOutline(world, chunkBox, 0, 3, 0, 0, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 7, 3, 0, 7, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 1, 3, 0, 6, 3, 0, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 1, 3, 7, 6, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 0, 1, 3, 0, 2, 4, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */         fillWithOutline(world, chunkBox, 7, 1, 3, 7, 2, 4, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */         fillWithOutline(world, chunkBox, 3, 1, 0, 4, 2, 0, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */         fillWithOutline(world, chunkBox, 3, 1, 7, 4, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */         if (this.setting.neighborPresences[Direction.SOUTH.getIndex()])
/*      */           setAirAndWater(world, chunkBox, 3, 1, 0, 4, 2, 0); 
/*      */         if (this.setting.neighborPresences[Direction.NORTH.getIndex()])
/*      */           setAirAndWater(world, chunkBox, 3, 1, 7, 4, 2, 7); 
/*      */         if (this.setting.neighborPresences[Direction.WEST.getIndex()])
/*      */           setAirAndWater(world, chunkBox, 0, 1, 3, 0, 2, 4); 
/*      */         if (this.setting.neighborPresences[Direction.EAST.getIndex()])
/*      */           setAirAndWater(world, chunkBox, 7, 1, 3, 7, 2, 4); 
/*      */       } 
/*      */       if (bl) {
/*      */         fillWithOutline(world, chunkBox, 3, 1, 3, 4, 1, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 3, 2, 3, 4, 2, 4, PRISMARINE, PRISMARINE, false);
/*      */         fillWithOutline(world, chunkBox, 3, 3, 3, 4, 3, 4, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   private static class SimpleRoomFactory implements PieceFactory {
/*      */     public boolean canGenerate(OceanMonumentGenerator.PieceSetting setting) {
/*      */       return true;
/*      */     }
/*      */     
/*      */     public OceanMonumentGenerator.Piece generate(Direction direction, OceanMonumentGenerator.PieceSetting setting, Random random) {
/*      */       setting.used = true;
/*      */       return new OceanMonumentGenerator.SimpleRoom(direction, setting, random);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class SimpleRoomTop extends Piece {
/*      */     public SimpleRoomTop(Direction orientation, OceanMonumentGenerator.PieceSetting setting) {
/*      */       super(StructurePieceType.OCEAN_MONUMENT_SIMPLE_TOP_ROOM, 1, orientation, setting, 1, 1, 1);
/*      */     }
/*      */     
/*      */     public SimpleRoomTop(NbtCompound nbt) {
/*      */       super(StructurePieceType.OCEAN_MONUMENT_SIMPLE_TOP_ROOM, nbt);
/*      */     }
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*      */       if (this.setting.roomIndex / 25 > 0)
/*      */         generateVerticalConnection(world, chunkBox, 0, 0, this.setting.neighborPresences[Direction.DOWN.getIndex()]); 
/*      */       if (this.setting.neighbors[Direction.UP.getIndex()] == null)
/*      */         fillArea(world, chunkBox, 1, 4, 1, 6, 4, 6, PRISMARINE); 
/*      */       for (int i = 1; i <= 6; i++) {
/*      */         for (int j = 1; j <= 6; j++) {
/*      */           if (random.nextInt(3) != 0) {
/*      */             int k = 2 + ((random.nextInt(4) == 0) ? 0 : 1);
/*      */             BlockState blockState = Blocks.WET_SPONGE.getDefaultState();
/*      */             fillWithOutline(world, chunkBox, i, k, j, i, 3, j, blockState, blockState, false);
/*      */           } 
/*      */         } 
/*      */       } 
/*      */       fillWithOutline(world, chunkBox, 0, 1, 0, 0, 1, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 7, 1, 0, 7, 1, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 1, 1, 0, 6, 1, 0, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 1, 1, 7, 6, 1, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 0, 2, 0, 0, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */       fillWithOutline(world, chunkBox, 7, 2, 0, 7, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */       fillWithOutline(world, chunkBox, 1, 2, 0, 6, 2, 0, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */       fillWithOutline(world, chunkBox, 1, 2, 7, 6, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */       fillWithOutline(world, chunkBox, 0, 3, 0, 0, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 7, 3, 0, 7, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 1, 3, 0, 6, 3, 0, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 1, 3, 7, 6, 3, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */       fillWithOutline(world, chunkBox, 0, 1, 3, 0, 2, 4, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */       fillWithOutline(world, chunkBox, 7, 1, 3, 7, 2, 4, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */       fillWithOutline(world, chunkBox, 3, 1, 0, 4, 2, 0, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */       fillWithOutline(world, chunkBox, 3, 1, 7, 4, 2, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */       if (this.setting.neighborPresences[Direction.SOUTH.getIndex()])
/*      */         setAirAndWater(world, chunkBox, 3, 1, 0, 4, 2, 0); 
/*      */     }
/*      */   }
/*      */   
/*      */   private static class SimpleRoomTopFactory implements PieceFactory {
/*      */     public boolean canGenerate(OceanMonumentGenerator.PieceSetting setting) {
/*      */       return (!setting.neighborPresences[Direction.WEST.getIndex()] && !setting.neighborPresences[Direction.EAST.getIndex()] && !setting.neighborPresences[Direction.NORTH.getIndex()] && !setting.neighborPresences[Direction.SOUTH.getIndex()] && !setting.neighborPresences[Direction.UP.getIndex()]);
/*      */     }
/*      */     
/*      */     public OceanMonumentGenerator.Piece generate(Direction direction, OceanMonumentGenerator.PieceSetting setting, Random random) {
/*      */       setting.used = true;
/*      */       return new OceanMonumentGenerator.SimpleRoomTop(direction, setting);
/*      */     }
/*      */   }
/*      */   
/*      */   public static class WingRoom extends Piece {
/*      */     private int roomType;
/*      */     
/*      */     public WingRoom(Direction orientation, BlockBox box, int wing) {
/*      */       super(StructurePieceType.OCEAN_MONUMENT_WING_ROOM, orientation, 1, box);
/*      */       this.roomType = wing & 0x1;
/*      */     }
/*      */     
/*      */     public WingRoom(NbtCompound nbt) {
/*      */       super(StructurePieceType.OCEAN_MONUMENT_WING_ROOM, nbt);
/*      */     }
/*      */     
/*      */     public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) {
/*      */       if (this.roomType == 0) {
/*      */         int i;
/*      */         for (i = 0; i < 4; i++)
/*      */           fillWithOutline(world, chunkBox, 10 - i, 3 - i, 20 - i, 12 + i, 3 - i, 20, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false); 
/*      */         fillWithOutline(world, chunkBox, 7, 0, 6, 15, 0, 16, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 6, 0, 6, 6, 3, 20, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 16, 0, 6, 16, 3, 20, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 7, 1, 7, 7, 1, 20, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 15, 1, 7, 15, 1, 20, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 7, 1, 6, 9, 3, 6, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 13, 1, 6, 15, 3, 6, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 8, 1, 7, 9, 1, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 13, 1, 7, 14, 1, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 9, 0, 5, 13, 0, 5, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 10, 0, 7, 12, 0, 7, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */         fillWithOutline(world, chunkBox, 8, 0, 10, 8, 0, 12, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */         fillWithOutline(world, chunkBox, 14, 0, 10, 14, 0, 12, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */         for (i = 18; i >= 7; i -= 3) {
/*      */           addBlock(world, SEA_LANTERN, 6, 3, i, chunkBox);
/*      */           addBlock(world, SEA_LANTERN, 16, 3, i, chunkBox);
/*      */         } 
/*      */         addBlock(world, SEA_LANTERN, 10, 0, 10, chunkBox);
/*      */         addBlock(world, SEA_LANTERN, 12, 0, 10, chunkBox);
/*      */         addBlock(world, SEA_LANTERN, 10, 0, 12, chunkBox);
/*      */         addBlock(world, SEA_LANTERN, 12, 0, 12, chunkBox);
/*      */         addBlock(world, SEA_LANTERN, 8, 3, 6, chunkBox);
/*      */         addBlock(world, SEA_LANTERN, 14, 3, 6, chunkBox);
/*      */         addBlock(world, PRISMARINE_BRICKS, 4, 2, 4, chunkBox);
/*      */         addBlock(world, SEA_LANTERN, 4, 1, 4, chunkBox);
/*      */         addBlock(world, PRISMARINE_BRICKS, 4, 0, 4, chunkBox);
/*      */         addBlock(world, PRISMARINE_BRICKS, 18, 2, 4, chunkBox);
/*      */         addBlock(world, SEA_LANTERN, 18, 1, 4, chunkBox);
/*      */         addBlock(world, PRISMARINE_BRICKS, 18, 0, 4, chunkBox);
/*      */         addBlock(world, PRISMARINE_BRICKS, 4, 2, 18, chunkBox);
/*      */         addBlock(world, SEA_LANTERN, 4, 1, 18, chunkBox);
/*      */         addBlock(world, PRISMARINE_BRICKS, 4, 0, 18, chunkBox);
/*      */         addBlock(world, PRISMARINE_BRICKS, 18, 2, 18, chunkBox);
/*      */         addBlock(world, SEA_LANTERN, 18, 1, 18, chunkBox);
/*      */         addBlock(world, PRISMARINE_BRICKS, 18, 0, 18, chunkBox);
/*      */         addBlock(world, PRISMARINE_BRICKS, 9, 7, 20, chunkBox);
/*      */         addBlock(world, PRISMARINE_BRICKS, 13, 7, 20, chunkBox);
/*      */         fillWithOutline(world, chunkBox, 6, 0, 21, 7, 4, 21, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 15, 0, 21, 16, 4, 21, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         spawnElderGuardian(world, chunkBox, 11, 2, 16);
/*      */       } else if (this.roomType == 1) {
/*      */         fillWithOutline(world, chunkBox, 9, 3, 18, 13, 3, 20, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 9, 0, 18, 9, 2, 18, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         fillWithOutline(world, chunkBox, 13, 0, 18, 13, 2, 18, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         int i = 9;
/*      */         int j = 20;
/*      */         int k = 5;
/*      */         int l;
/*      */         for (l = 0; l < 2; l++) {
/*      */           addBlock(world, PRISMARINE_BRICKS, i, 6, 20, chunkBox);
/*      */           addBlock(world, SEA_LANTERN, i, 5, 20, chunkBox);
/*      */           addBlock(world, PRISMARINE_BRICKS, i, 4, 20, chunkBox);
/*      */           i = 13;
/*      */         } 
/*      */         fillWithOutline(world, chunkBox, 7, 3, 7, 15, 3, 14, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */         i = 10;
/*      */         for (l = 0; l < 2; l++) {
/*      */           fillWithOutline(world, chunkBox, i, 0, 10, i, 6, 10, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */           fillWithOutline(world, chunkBox, i, 0, 12, i, 6, 12, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */           addBlock(world, SEA_LANTERN, i, 0, 10, chunkBox);
/*      */           addBlock(world, SEA_LANTERN, i, 0, 12, chunkBox);
/*      */           addBlock(world, SEA_LANTERN, i, 4, 10, chunkBox);
/*      */           addBlock(world, SEA_LANTERN, i, 4, 12, chunkBox);
/*      */           i = 12;
/*      */         } 
/*      */         i = 8;
/*      */         for (l = 0; l < 2; l++) {
/*      */           fillWithOutline(world, chunkBox, i, 0, 7, i, 2, 7, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */           fillWithOutline(world, chunkBox, i, 0, 14, i, 2, 14, PRISMARINE_BRICKS, PRISMARINE_BRICKS, false);
/*      */           i = 14;
/*      */         } 
/*      */         fillWithOutline(world, chunkBox, 8, 3, 8, 8, 3, 13, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */         fillWithOutline(world, chunkBox, 14, 3, 8, 14, 3, 13, DARK_PRISMARINE, DARK_PRISMARINE, false);
/*      */         spawnElderGuardian(world, chunkBox, 11, 5, 13);
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   private static interface PieceFactory {
/*      */     boolean canGenerate(OceanMonumentGenerator.PieceSetting param1PieceSetting);
/*      */     
/*      */     OceanMonumentGenerator.Piece generate(Direction param1Direction, OceanMonumentGenerator.PieceSetting param1PieceSetting, Random param1Random);
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\OceanMonumentGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */